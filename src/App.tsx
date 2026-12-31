import React, { useEffect, useRef, useState } from 'react';
import {
  Clock,
  Grid2X2,
  Home,
  Maximize2,
  Minimize2,
  RotateCcw,
  Share2,
  ShoppingBag,
  SkipForward,
  Skull,
  Trophy,
  User,
  Volume2,
  VolumeX,
  Wallet,
} from 'lucide-react';
import { LobbyLayer } from './components/LobbyLayer';
import { ProfileLayer } from './components/ProfileLayer';
import { ShopLayer } from './components/ShopLayer';
import { WalletLayer } from './components/WalletLayer';
import { LevelSelectLayer } from './components/LevelSelectLayer';
import { VirtualControls } from './components/VirtualControls';
import { LevelClearModal, formatTime } from './components/LevelClearModal';
import { RotatePrompt } from './components/RotatePrompt';
import {
  playBilling,
  type BillingPurchase,
  type InAppProduct,
} from './billing/playBilling';
import { buildWhatsAppShareUrl, pickClearTaunt, TEXT } from './i18n/translations';
import { retroAudio } from './game/audio';
import { RageBaitEngine } from './game/engine';
import { generateDailyChallengeLevel, LEVELS, WORLD_THEMES } from './game/levels';
import {
  computeLevelStars,
  DEFAULT_PROFILE,
  getTodayDateKey,
  getYesterdayDateKey,
  loadProfile,
  saveProfile,
  type AppScreenState,
  type CharacterDef,
  type PlayerProfile,
} from './game/store';
import type { LevelDef, PlatformerSnapshot } from './game/types';
import { lockLandscapeOrientation, lockPortraitOrientation } from './utils/orientation';

interface LevelClearInfo {
  levelIndex: number;
  levelDeaths: number;
  levelElapsedSec: number;
  stars: number;
  taunt: string;
  isDaily: boolean;
  dailyBadgeEarned: boolean;
  dailyStreak: number;
}

interface VictoryStats {
  totalDeaths: number;
  totalTimeSec: number;
  levelsCleared: number;
  taunt: string;
}

export default function App() {
  const rootRef = useRef<HTMLDivElement | null>(null);
  const playMainRef = useRef<HTMLElement | null>(null);
  const canvasRef = useRef<HTMLCanvasElement | null>(null);
  const engineRef = useRef<RageBaitEngine | null>(null);
  const pendingLevelRef = useRef(0);
  const pendingDailyRef = useRef<LevelDef | null>(null);
  const selectedCharRef = useRef<string>('classic');
  const dailyWonDateRef = useRef<string>('');
  const dailyStreakRef = useRef<number>(0);

  const [screen, setScreen] = useState<AppScreenState>('LOBBY');
  const [profile, setProfile] = useState<PlayerProfile>(() => loadProfile());
  const [snap, setSnap] = useState<PlatformerSnapshot | null>(null);
  const [levelClearInfo, setLevelClearInfo] = useState<LevelClearInfo | null>(null);
  const [victoryStats, setVictoryStats] = useState<VictoryStats>({
    totalDeaths: 0,
    totalTimeSec: 0,
    levelsCleared: LEVELS.length,
    taunt: pickClearTaunt(0, 0),
  });
  const [isFullscreen, setIsFullscreen] = useState(false);
  const [canvasSize, setCanvasSize] = useState<{ width: number; height: number } | null>(null);

  const [products, setProducts] = useState<InAppProduct[]>(() =>
    playBilling.queryProductDetails()
  );
  const [billingHistory, setBillingHistory] = useState<BillingPurchase[]>(() =>
    playBilling.getHistory()
  );
  const [notice, setNotice] = useState('');

  const t = TEXT;
  selectedCharRef.current = profile.selectedCharacter;
  dailyWonDateRef.current = profile.dailyWonDate;
  dailyStreakRef.current = profile.dailyStreak;

  const showNotice = (msg: string) => {
    setNotice(msg);
    setTimeout(() => setNotice(''), 2800);
  };

  // Global 8-bit click sound on every interactive button press (skip gameplay jump pad)
  useEffect(() => {
    const onGlobalClick = (e: MouseEvent) => {
      const target = e.target as HTMLElement | null;
      const btn = target?.closest('button');
      if (!btn || btn.disabled) return;
      if (btn.dataset.gameControl === 'jump') return;
      retroAudio.click();
    };
    window.addEventListener('click', onGlobalClick, true);
    return () => window.removeEventListener('click', onGlobalClick, true);
  }, []);

  // Persist profile & sync active character skin
  useEffect(() => {
    saveProfile(profile);
    engineRef.current?.setCharacter(profile.selectedCharacter);
  }, [profile]);

  // Listen for live localized product prices pushed from Google Play Billing
  useEffect(() => {
    return playBilling.onProductsUpdated((nextProducts) => {
      setProducts([...nextProducts]);
    });
  }, []);

  // Centralized Google Play Billing purchase response handler (native AndroidPlayBilling only)
  useEffect(() => {
    const unsubscribe = playBilling.onPurchasesUpdated((purchase) => {
      setBillingHistory(playBilling.getHistory());

      if (purchase.responseCode === 'OK') {
        const meta = playBilling.getProduct(purchase.productId);
        if (meta) {
          setProfile((prev) => {
            const next = { ...prev };
            if (meta.grantsCoins) {
              next.coins += meta.grantsCoins;
            }
            if (meta.unlocksCharacterId) {
              next.unlockedCharacters = Array.from(
                new Set([...prev.unlockedCharacters, meta.unlocksCharacterId])
              );
              next.selectedCharacter = meta.unlocksCharacterId;
            }
            if (meta.unlocksAllLevels) {
              next.unlockedLevels = LEVELS.length;
            }
            return next;
          });
        }
        showNotice(t.purchaseSuccess);
      } else if (purchase.responseCode === 'USER_CANCELED') {
        showNotice(t.purchaseCanceled);
      } else if (purchase.responseCode === 'PENDING') {
        showNotice(t.purchasePending);
      } else {
        showNotice(t.purchaseError);
      }
    });
    return unsubscribe;
  }, [t]);

  // Mount game engine strictly while in PLAYING state
  useEffect(() => {
    if (screen !== 'PLAYING') {
      engineRef.current?.stopLoop();
      engineRef.current = null;
      return;
    }

    setLevelClearInfo(null);

    const engine = new RageBaitEngine(
      (next) => {
        setSnap(next);
        if (next.phase === 'PLAYING') {
          setLevelClearInfo(null);
        }
        if (next.phase === 'VICTORY') {
          setVictoryStats({
            totalDeaths: next.deaths,
            totalTimeSec: next.elapsedSec,
            levelsCleared: LEVELS.length,
            taunt: pickClearTaunt(next.deaths, next.deaths + Math.floor(next.elapsedSec)),
          });
          setLevelClearInfo(null);
          setScreen('VICTORY');
        }
      },
      {
        onDeath: () => {
          setProfile((prev) => ({
            ...prev,
            totalDeaths: prev.totalDeaths + 1,
          }));
        },
        onLevelClear: (levelIdx, levelDeaths, levelElapsedSec, isFinalLevel, isDaily) => {
          const today = getTodayDateKey();
          const yesterday = getYesterdayDateKey();
          const clearTaunt = pickClearTaunt(
            levelDeaths,
            levelIdx + levelDeaths + Math.floor(levelElapsedSec)
          );

          if (isDaily) {
            // Daily Challenge awards a badge and streak count (0 coins)
            const earnedBadge = dailyWonDateRef.current !== today;
            const nextStreak = earnedBadge
              ? dailyWonDateRef.current === yesterday
                ? dailyStreakRef.current + 1
                : 1
              : dailyStreakRef.current;
            dailyWonDateRef.current = today;
            dailyStreakRef.current = nextStreak;

            setProfile((prev) => {
              const alreadyWonToday = prev.dailyWonDate === today;
              const streak = alreadyWonToday
                ? prev.dailyStreak
                : prev.dailyWonDate === yesterday
                  ? prev.dailyStreak + 1
                  : 1;
              return {
                ...prev,
                dailyWonDate: today,
                dailyStreak: streak,
                dailyBadges: alreadyWonToday ? prev.dailyBadges : prev.dailyBadges + 1,
                totalClears: prev.totalClears + 1,
              };
            });
            setLevelClearInfo({
              levelIndex: 0,
              levelDeaths,
              levelElapsedSec,
              stars: 0,
              taunt: clearTaunt,
              isDaily: true,
              dailyBadgeEarned: earnedBadge,
              dailyStreak: nextStreak,
            });
            if (earnedBadge) {
              showNotice(t.dailyRewardEarned);
            }
            return;
          }

          // Regular level clears award 0 coins and save best 1..3 star rating offline
          const earnedStars = computeLevelStars(levelDeaths, levelElapsedSec);
          setProfile((prev) => {
            const alreadyCleared = prev.clearedLevels.includes(levelIdx);
            const nextCleared = alreadyCleared
              ? prev.clearedLevels
              : [...prev.clearedLevels, levelIdx];
            const nextUnlocked = Math.max(
              prev.unlockedLevels,
              Math.min(LEVELS.length, levelIdx + 2)
            );
            const bestStars = Math.max(prev.levelStars[levelIdx] ?? 0, earnedStars);
            return {
              ...prev,
              clearedLevels: nextCleared,
              unlockedLevels: nextUnlocked,
              levelStars: {
                ...prev.levelStars,
                [levelIdx]: bestStars,
              },
              totalClears: prev.totalClears + 1,
            };
          });

          if (!isFinalLevel) {
            setLevelClearInfo({
              levelIndex: levelIdx,
              levelDeaths,
              levelElapsedSec,
              stars: earnedStars,
              taunt: clearTaunt,
              isDaily: false,
              dailyBadgeEarned: false,
              dailyStreak: 0,
            });
          }
        },
      }
    );

    engine.setCharacter(selectedCharRef.current);
    engine.setTaunts(TEXT.taunts);
    engineRef.current = engine;
    if (canvasRef.current) {
      engine.attachCanvas(canvasRef.current);
    }
    if (pendingDailyRef.current) {
      engine.startCustomLevel(pendingDailyRef.current);
    } else {
      engine.selectLevel(pendingLevelRef.current);
    }
    engine.startLoop();

    const onKeyDown = (e: KeyboardEvent) => {
      if (e.target instanceof HTMLInputElement || e.target instanceof HTMLTextAreaElement) return;
      if (['ArrowUp', 'ArrowDown', 'ArrowLeft', 'ArrowRight', 'Space'].includes(e.code)) {
        e.preventDefault();
      }
      engine.keyDown(e.code);
    };
    const onKeyUp = (e: KeyboardEvent) => engine.keyUp(e.code);
    const onBlur = () => {
      engine.clearInputs();
      engine.setVirtualMoveX(0);
    };

    window.addEventListener('keydown', onKeyDown, { passive: false });
    window.addEventListener('keyup', onKeyUp);
    window.addEventListener('blur', onBlur);

    return () => {
      window.removeEventListener('keydown', onKeyDown);
      window.removeEventListener('keyup', onKeyUp);
      window.removeEventListener('blur', onBlur);
      engine.stopLoop();
      engineRef.current = null;
    };
  }, [screen, t.dailyRewardEarned]);

  useEffect(() => {
    const onFsChange = () => setIsFullscreen(Boolean(document.fullscreenElement));
    document.addEventListener('fullscreenchange', onFsChange);
    return () => document.removeEventListener('fullscreenchange', onFsChange);
  }, []);

  // Recalculate viewport height, canvas fit, and render on resize, orientationchange, and visualViewport changes
  useEffect(() => {
    const recalcLayout = () => {
      const vv = window.visualViewport;
      const vpH = Math.round(vv?.height ?? window.innerHeight);
      if (rootRef.current) {
        rootRef.current.style.setProperty('--vp-h', `${vpH}px`);
      }

      const mainEl = playMainRef.current;
      if (screen === 'PLAYING' && mainEl) {
        const cs = window.getComputedStyle(mainEl);
        const padX = parseFloat(cs.paddingLeft) + parseFloat(cs.paddingRight);
        const padY = parseFloat(cs.paddingTop) + parseFloat(cs.paddingBottom);
        const availW = Math.max(0, mainEl.clientWidth - padX);
        const availH = Math.max(0, mainEl.clientHeight - padY);
        const borderAllowance = 6; // 3px border on each side
        const maxW = Math.max(120, availW - borderAllowance);
        const maxH = Math.max(72, availH - borderAllowance);
        const ratio = 5 / 3;
        let width = maxW;
        let height = width / ratio;
        if (height > maxH) {
          height = maxH;
          width = height * ratio;
        }
        setCanvasSize({
          width: Math.floor(width),
          height: Math.floor(height),
        });
      }
      engineRef.current?.handleResize();
    };

    const onOrientationChange = () => {
      recalcLayout();
      window.requestAnimationFrame(recalcLayout);
      window.setTimeout(recalcLayout, 150);
    };

    recalcLayout();
    const ro =
      typeof ResizeObserver !== 'undefined' && playMainRef.current
        ? new ResizeObserver(recalcLayout)
        : null;
    if (ro && playMainRef.current) {
      ro.observe(playMainRef.current);
    }

    window.addEventListener('resize', recalcLayout);
    window.addEventListener('orientationchange', onOrientationChange);
    window.visualViewport?.addEventListener('resize', recalcLayout);
    window.visualViewport?.addEventListener('scroll', recalcLayout);

    return () => {
      ro?.disconnect();
      window.removeEventListener('resize', recalcLayout);
      window.removeEventListener('orientationchange', onOrientationChange);
      window.visualViewport?.removeEventListener('resize', recalcLayout);
      window.visualViewport?.removeEventListener('scroll', recalcLayout);
    };
  }, [screen, isFullscreen]);

  // Dynamically lock portrait for all menu screens (and victory return)
  useEffect(() => {
    const enforceScreenOrientation = () => {
      if (screen !== 'PLAYING') {
        void lockPortraitOrientation();
      }
    };
    enforceScreenOrientation();
    window.addEventListener('orientationchange', enforceScreenOrientation);
    document.addEventListener('visibilitychange', enforceScreenOrientation);
    return () => {
      window.removeEventListener('orientationchange', enforceScreenOrientation);
      document.removeEventListener('visibilitychange', enforceScreenOrientation);
    };
  }, [screen]);

  const requestLandscapeFullscreen = async () => {
    await lockLandscapeOrientation(rootRef.current);
  };

  const todayKey = getTodayDateKey();
  const dailyAvailable = profile.dailyPlayedDate !== todayKey;
  const dailyWon = profile.dailyWonDate === todayKey;

  const launchLevel = (index: number) => {
    pendingDailyRef.current = null;
    pendingLevelRef.current = Math.max(0, Math.min(LEVELS.length - 1, index));
    setLevelClearInfo(null);
    void lockLandscapeOrientation(rootRef.current);
    setScreen('PLAYING');
  };

  const handlePlayDaily = () => {
    if (!dailyAvailable) {
      showNotice(t.dailyLockNotice);
      return;
    }
    const dailyLvl = generateDailyChallengeLevel(todayKey);
    pendingDailyRef.current = dailyLvl;
    setProfile((prev) => ({
      ...prev,
      dailyPlayedDate: todayKey,
    }));
    setLevelClearInfo(null);
    void lockLandscapeOrientation(rootRef.current);
    setScreen('PLAYING');
  };

  const handleExitToLobby = () => {
    pendingDailyRef.current = null;
    setLevelClearInfo(null);
    void lockPortraitOrientation();
    setScreen('LOBBY');
  };

  const handleNextLevel = () => {
    setLevelClearInfo(null);
    engineRef.current?.nextLevel();
  };

  const handleReplayLevel = () => {
    setLevelClearInfo(null);
    engineRef.current?.replayCurrentLevel();
  };

  const handleSkipLevel = () => {
    if (!snap || snap.isDaily) return;
    const nextIdx = snap.levelIndex + 1;
    setLevelClearInfo(null);
    if (nextIdx < LEVELS.length) {
      setProfile((prev) => ({
        ...prev,
        unlockedLevels: Math.max(prev.unlockedLevels, Math.min(LEVELS.length, nextIdx + 1)),
      }));
    }
    engineRef.current?.skipLevel();
  };

  const toggleFullscreen = async () => {
    if (!document.fullscreenElement) {
      await requestLandscapeFullscreen();
    } else {
      document.exitFullscreen?.().catch(() => {});
    }
  };

  const handleInitiatePurchase = (product: InAppProduct) => {
    const launchedNative = playBilling.launchNativeFlow(product.productId);
    if (!launchedNative) {
      showNotice(t.purchasesAndroidOnly);
    }
  };

  const handleRestorePurchases = () => {
    if (!playBilling.isNativeBridge) {
      showNotice(t.purchasesAndroidOnly);
      return;
    }
    const owned = playBilling.restoreOwnedNonConsumables();
    if (owned.length > 0) {
      setProfile((prev) => {
        const nextChars = new Set(prev.unlockedCharacters);
        let nextLevels = prev.unlockedLevels;
        for (const id of owned) {
          const meta = playBilling.getProduct(id);
          if (meta?.unlocksCharacterId) nextChars.add(meta.unlocksCharacterId);
          if (meta?.unlocksAllLevels) nextLevels = LEVELS.length;
        }
        return {
          ...prev,
          unlockedCharacters: Array.from(nextChars),
          unlockedLevels: nextLevels,
        };
      });
    }
    showNotice(`${t.restoredCount} ${owned.length}`);
  };

  const handleBuyCharacterCoins = (ch: CharacterDef) => {
    if (profile.coins < ch.priceCoins) {
      showNotice(t.insufficientCoins);
      return;
    }
    setProfile((prev) => ({
      ...prev,
      coins: prev.coins - ch.priceCoins,
      unlockedCharacters: Array.from(new Set([...prev.unlockedCharacters, ch.id])),
      selectedCharacter: ch.id,
    }));
    showNotice(t.purchaseSuccess);
  };

  const handleResetProgress = () => {
    // Keep Google Play purchases and restore owned non-consumables
    const owned = playBilling.restoreOwnedNonConsumables();
    const nextChars = new Set<string>(DEFAULT_PROFILE.unlockedCharacters);
    let nextLevels = DEFAULT_PROFILE.unlockedLevels;
    for (const id of owned) {
      const meta = playBilling.getProduct(id);
      if (meta?.unlocksCharacterId) nextChars.add(meta.unlocksCharacterId);
      if (meta?.unlocksAllLevels) nextLevels = LEVELS.length;
    }
    setProfile({
      ...DEFAULT_PROFILE,
      clearedLevels: [],
      levelStars: {},
      unlockedCharacters: Array.from(nextChars),
      unlockedLevels: nextLevels,
    });
  };

  const showMobileBottomNav =
    screen === 'LOBBY' ||
    screen === 'LEVEL_SELECT' ||
    screen === 'SHOP' ||
    screen === 'WALLET' ||
    screen === 'PROFILE';

  const clearedLevelDef = levelClearInfo
    ? levelClearInfo.isDaily
      ? pendingDailyRef.current
      : LEVELS[levelClearInfo.levelIndex]
    : null;

  const activeWorldAccent =
    WORLD_THEMES[snap?.worldId ?? 0]?.accentHex ?? WORLD_THEMES[0].accentHex;

  const hudLevelLabel = snap?.isDaily
    ? t.dailyTitle
    : `Level ${(snap?.levelIndex ?? 0) + 1} · ${LEVELS[snap?.levelIndex ?? 0]?.title ?? ''}`;

  const hudTaunt =
    snap?.lastTaunt || TEXT.taunts[(snap?.levelDeaths ?? 0) % TEXT.taunts.length];

  const hudShareUrl = buildWhatsAppShareUrl(
    hudLevelLabel,
    snap?.levelDeaths ?? 0,
    hudTaunt,
    formatTime(snap?.levelElapsedSec ?? 0)
  );

  const clearedShareUrl = levelClearInfo
    ? buildWhatsAppShareUrl(
        levelClearInfo.isDaily
          ? `${t.dailyTitle} (${todayKey})`
          : `Level ${levelClearInfo.levelIndex + 1} · ${clearedLevelDef?.title ?? ''}`,
        levelClearInfo.levelDeaths,
        levelClearInfo.taunt,
        formatTime(levelClearInfo.levelElapsedSec)
      )
    : '';

  const victoryShareUrl = buildWhatsAppShareUrl(
    t.brand,
    victoryStats.totalDeaths,
    victoryStats.taunt,
    formatTime(victoryStats.totalTimeSec),
    true
  );

  return (
    <div
      ref={rootRef}
      style={{
        height: 'var(--vp-h, 100dvh)',
        maxWidth: '100vw',
        maxHeight: 'var(--vp-h, 100dvh)',
      }}
      className="game-root-bounds flex w-full flex-col overflow-hidden bg-[#0e061e] text-[#f4f0ff]"
    >
      <div className="flex min-h-0 min-w-0 flex-1 flex-col overflow-hidden">
        {screen === 'LOBBY' && (
          <LobbyLayer
            profile={profile}
            dailyAvailable={dailyAvailable}
            dailyWon={dailyWon}
            t={t}
            onNavigate={setScreen}
            onPlayLatest={() =>
              launchLevel(Math.min(profile.unlockedLevels - 1, LEVELS.length - 1))
            }
            onPlayDaily={handlePlayDaily}
          />
        )}

        {screen === 'LEVEL_SELECT' && (
          <LevelSelectLayer
            profile={profile}
            dailyAvailable={dailyAvailable}
            dailyWon={dailyWon}
            todayKey={todayKey}
            t={t}
            onNavigate={setScreen}
            onSelectLevel={launchLevel}
            onPlayDaily={handlePlayDaily}
          />
        )}

        {screen === 'SHOP' && (
          <ShopLayer
            profile={profile}
            products={products}
            notice={notice}
            t={t}
            onNavigate={setScreen}
            onSelectCharacter={(id) =>
              setProfile((prev) => ({ ...prev, selectedCharacter: id }))
            }
            onBuyCharacterCoins={handleBuyCharacterCoins}
            onBuyProduct={handleInitiatePurchase}
          />
        )}

        {screen === 'WALLET' && (
          <WalletLayer
            profile={profile}
            products={products}
            history={billingHistory}
            isNativeBridge={playBilling.isNativeBridge}
            notice={notice}
            t={t}
            onNavigate={setScreen}
            onBuyProduct={handleInitiatePurchase}
            onRestorePurchases={handleRestorePurchases}
          />
        )}

        {screen === 'PROFILE' && (
          <ProfileLayer
            profile={profile}
            t={t}
            onNavigate={setScreen}
            onRename={(name) => setProfile((prev) => ({ ...prev, name }))}
            onResetProgress={handleResetProgress}
          />
        )}

        {screen === 'PLAYING' && (
          <div
            className="game-lock game-root-bounds fixed inset-0 flex h-[100dvh] w-[100vw] flex-col overflow-hidden bg-[#0e061e]"
            style={{
              width: '100vw',
              height: 'var(--vp-h, 100vh)',
              maxWidth: '100vw',
              maxHeight: 'var(--vp-h, 100vh)',
              overflow: 'hidden',
            }}
          >
            {/* Compact In-Flow Pixel Gameplay HUD (scaled with vw/vh so items never squish or overlap) */}
            <header
              className="z-20 flex w-full shrink-0 flex-wrap items-center justify-between bg-[#0e061e]"
              style={{
                columnGap: 'clamp(6px, 1vw, 12px)',
                rowGap: 'clamp(2px, 0.8vh, 6px)',
                paddingTop: 'max(0.8vh, env(safe-area-inset-top))',
                paddingBottom: '0.8vh',
                paddingLeft: 'max(1vw, env(safe-area-inset-left))',
                paddingRight: 'max(1vw, env(safe-area-inset-right))',
              }}
            >
              <div
                className="flex shrink-0 items-center rounded-lg border-2 border-[#4c2d8a] bg-[#14082b]/95 leading-normal sm:rounded-xl sm:border-[3px]"
                style={{
                  gap: 'clamp(4px, 0.9vw, 8px)',
                  padding: 'clamp(3px, 0.8vh, 6px) clamp(6px, 1.2vw, 10px)',
                }}
              >
                <button
                  onClick={handleExitToLobby}
                  className="shrink-0 rounded-lg p-[clamp(4px,1vh,7px)] text-[#d8b4fe] transition hover:bg-[#2b1557] hover:text-[#39ff14]"
                  aria-label="Home"
                >
                  <Home className="h-[clamp(16px,4vh,20px)] w-[clamp(16px,4vh,20px)]" />
                </button>
                <span
                  style={{ color: snap?.isDaily ? '#ffe600' : activeWorldAccent }}
                  className="font-pixel shrink-0 text-[clamp(9px,2.5vh,12px)] font-bold leading-normal whitespace-nowrap"
                >
                  {snap?.isDaily ? 'DAILY' : `L${(snap?.levelIndex ?? 0) + 1}`}
                </span>
                {snap?.controlsReversed && (
                  <span className="shrink-0 rounded bg-[#ff2e54] px-1 py-0.5 font-mono text-[clamp(9px,2.3vh,11px)] font-bold leading-none text-white">
                    ⇄
                  </span>
                )}
                <span className="shrink-0 text-[#7c4dff]" aria-hidden="true">
                  ·
                </span>
                <span className="font-mono flex shrink-0 items-center gap-1 text-[clamp(10px,2.7vh,13px)] font-bold leading-normal tabular-nums text-[#ff2e54] whitespace-nowrap">
                  <Skull className="h-[clamp(12px,3vh,15px)] w-[clamp(12px,3vh,15px)] shrink-0" />
                  <span>{snap?.levelDeaths ?? 0}</span>
                </span>
                <span className="shrink-0 text-[#7c4dff]" aria-hidden="true">
                  ·
                </span>
                <span className="font-mono shrink-0 text-[clamp(10px,2.7vh,13px)] font-bold leading-normal tabular-nums text-[#f4f0ff] whitespace-nowrap">
                  {formatTime(snap?.levelElapsedSec ?? 0)}
                </span>
              </div>

              {/* Auto Skip Level Button (appears after 3 deaths in regular levels, never overlaps touch controls or canvas) */}
              {!snap?.isDaily &&
                !levelClearInfo &&
                (snap?.levelDeaths ?? 0) >= 3 &&
                (snap?.phase === 'PLAYING' || snap?.phase === 'DEAD') && (
                  <button
                    onClick={handleSkipLevel}
                    className="order-last mx-auto flex shrink-0 items-center gap-1.5 rounded-lg border-2 border-[#ffe600] bg-[#2e1e04] font-pixel text-[clamp(9px,2.3vh,11px)] font-bold leading-normal text-[#ffe600] whitespace-nowrap shadow-[0_2px_0_#9b8200] transition hover:bg-[#422b06] active:translate-y-0.5 sm:order-none sm:mx-0 sm:rounded-xl sm:border-[3px]"
                    style={{
                      padding: 'clamp(5px, 1.2vh, 8px) clamp(10px, 1.6vw, 14px)',
                    }}
                  >
                    <SkipForward className="h-[clamp(14px,3.5vh,18px)] w-[clamp(14px,3.5vh,18px)] shrink-0" />
                    <span>{t.skipLevelLabel.toUpperCase()}</span>
                  </button>
                )}

              <div
                className="flex shrink-0 items-center rounded-lg border-2 border-[#4c2d8a] bg-[#14082b]/95 leading-normal sm:rounded-xl sm:border-[3px]"
                style={{
                  gap: 'clamp(4px, 0.7vw, 8px)',
                  padding: 'clamp(3px, 0.8vh, 6px) clamp(6px, 1.1vw, 9px)',
                }}
              >
                {(snap?.levelDeaths ?? 0) >= 3 &&
                  (snap?.phase === 'PLAYING' || snap?.phase === 'DEAD') && (
                    <a
                      href={hudShareUrl}
                      target="_blank"
                      rel="noopener noreferrer"
                      onClick={() => retroAudio.click()}
                      aria-label={t.shareWhatsApp}
                      title={t.shareWhatsApp}
                      className="mr-0.5 flex shrink-0 items-center gap-1 rounded-lg border-2 border-[#25d366] bg-[#123d23] p-[clamp(4px,1vh,7px)] text-[10px] font-bold leading-none text-[#8cffb4] whitespace-nowrap transition hover:bg-[#1a5631]"
                    >
                      <Share2 className="h-[clamp(15px,3.6vh,18px)] w-[clamp(15px,3.6vh,18px)]" />
                    </a>
                  )}
                <button
                  onClick={() => engineRef.current?.toggleMute()}
                  className="shrink-0 rounded-lg p-[clamp(4px,1vh,7px)] text-[#d8b4fe] transition hover:bg-[#2b1557] hover:text-white"
                  aria-label="Toggle Sound"
                >
                  {snap?.muted ? (
                    <VolumeX className="h-[clamp(16px,4vh,20px)] w-[clamp(16px,4vh,20px)] text-[#ff2e54]" />
                  ) : (
                    <Volume2 className="h-[clamp(16px,4vh,20px)] w-[clamp(16px,4vh,20px)] text-[#39ff14]" />
                  )}
                </button>
                <button
                  onClick={() => engineRef.current?.restartLevel()}
                  className="shrink-0 rounded-lg p-[clamp(4px,1vh,7px)] text-[#d8b4fe] transition hover:bg-[#2b1557] hover:text-white"
                  aria-label="Restart"
                >
                  <RotateCcw className="h-[clamp(16px,4vh,20px)] w-[clamp(16px,4vh,20px)]" />
                </button>
                <button
                  onClick={toggleFullscreen}
                  className="shrink-0 rounded-lg p-[clamp(4px,1vh,7px)] text-[#d8b4fe] transition hover:bg-[#2b1557] hover:text-white"
                  aria-label="Fullscreen"
                >
                  {isFullscreen ? (
                    <Minimize2 className="h-[clamp(16px,4vh,20px)] w-[clamp(16px,4vh,20px)]" />
                  ) : (
                    <Maximize2 className="h-[clamp(16px,4vh,20px)] w-[clamp(16px,4vh,20px)]" />
                  )}
                </button>
              </div>
            </header>

            {/* Auto-Scaling Pixel Canvas Fitted Strictly Below Header */}
            <main
              ref={playMainRef}
              className="game-lock flex min-h-0 w-full flex-1 items-center justify-center overflow-hidden bg-[#0e061e]"
              style={{
                paddingLeft: 'max(4px, env(safe-area-inset-left))',
                paddingRight: 'max(4px, env(safe-area-inset-right))',
                paddingTop: '2px',
                paddingBottom: 'max(4px, env(safe-area-inset-bottom))',
              }}
            >
              <canvas
                ref={canvasRef}
                width={640}
                height={384}
                style={{
                  borderColor: activeWorldAccent,
                  width: canvasSize ? `${canvasSize.width}px` : undefined,
                  height: canvasSize ? `${canvasSize.height}px` : undefined,
                }}
                className="pixelated block aspect-[5/3] max-h-full max-w-full rounded-md border-[3px] bg-[#140829] shadow-[0_0_40px_-10px_rgba(57,255,20,0.3)]"
              />
            </main>

            {!levelClearInfo && (
              <VirtualControls
                jumpLabel={t.jumpBtn}
                onMoveX={(axis) => engineRef.current?.setVirtualMoveX(axis)}
                onJumpPress={() => engineRef.current?.pressVirtualJump()}
                onJumpRelease={() => engineRef.current?.releaseVirtualJump()}
              />
            )}

            {levelClearInfo && clearedLevelDef && (
              <LevelClearModal
                levelNumber={levelClearInfo.levelIndex + 1}
                levelName={
                  levelClearInfo.isDaily
                    ? `${t.dailyTitle} · ${todayKey}`
                    : clearedLevelDef.title
                }
                levelDeaths={levelClearInfo.levelDeaths}
                levelElapsedSec={levelClearInfo.levelElapsedSec}
                stars={levelClearInfo.stars}
                taunt={levelClearInfo.taunt}
                isDaily={levelClearInfo.isDaily}
                dailyBadgeEarned={levelClearInfo.dailyBadgeEarned}
                dailyStreak={levelClearInfo.dailyStreak}
                shareUrl={clearedShareUrl}
                t={t}
                onNextLevel={handleNextLevel}
                onReplay={handleReplayLevel}
                onHome={handleExitToLobby}
              />
            )}

            <RotatePrompt t={t} />
          </div>
        )}

        {screen === 'VICTORY' && (
          <div className="arcade-grid-bg flex h-full w-full flex-col items-center justify-center overflow-y-auto px-4 py-8 text-center">
            <div className="arcade-card-neon animate-pop-in w-full max-w-lg rounded-2xl p-6 sm:p-9">
              <div className="mx-auto flex h-16 w-16 animate-float items-center justify-center rounded-xl border-[3px] border-[#39ff14] bg-[#0e061e] text-[#39ff14] shadow-[0_0_32px_-4px_rgba(57,255,20,0.75)] sm:h-20 sm:w-20">
                <Trophy className="h-9 w-9 sm:h-10 sm:w-10" />
              </div>

              <p className="font-body mt-4 text-xs font-bold text-[#ff2e54] sm:text-sm">
                {t.victoryKicker}
              </p>
              <h1 className="font-pixel mt-2 text-2xl font-bold leading-snug text-[#39ff14] drop-shadow-[4px_4px_0_#ff2e54] sm:text-3xl">
                {t.victoryTitle}
              </h1>
              <p className="font-body mt-2 text-sm text-[#e9d5ff]">{t.victorySubtitle}</p>

              <div className="mt-5 grid grid-cols-3 gap-2.5 sm:gap-3">
                <div className="rounded-xl border-[3px] border-[#39ff14] bg-[#0e061e] p-3">
                  <div className="font-body flex items-center justify-center gap-1 text-[11px] font-bold text-[#a9ff99]">
                    <Trophy className="h-3.5 w-3.5 text-[#39ff14]" />
                    <span>{t.levelsClearedLabel}</span>
                  </div>
                  <div className="font-pixel mt-2 text-base font-bold tabular-nums text-white sm:text-lg">
                    {victoryStats.levelsCleared}/{LEVELS.length}
                  </div>
                </div>
                <div className="rounded-xl border-[3px] border-[#ff2e54] bg-[#0e061e] p-3">
                  <div className="font-body flex items-center justify-center gap-1 text-[11px] font-bold text-[#ff9eb0]">
                    <Skull className="h-3.5 w-3.5 text-[#ff2e54]" />
                    <span>{t.deaths}</span>
                  </div>
                  <div className="font-pixel mt-2 text-base font-bold tabular-nums text-white sm:text-lg">
                    {victoryStats.totalDeaths}
                  </div>
                </div>
                <div className="rounded-xl border-[3px] border-[#7c4dff] bg-[#0e061e] p-3">
                  <div className="font-body flex items-center justify-center gap-1 text-[11px] font-bold text-[#d8b4fe]">
                    <Clock className="h-3.5 w-3.5 text-[#d8b4fe]" />
                    <span>{t.timeLabel}</span>
                  </div>
                  <div className="font-pixel mt-2 text-sm font-bold tabular-nums text-white sm:text-base">
                    {formatTime(victoryStats.totalTimeSec)}
                  </div>
                </div>
              </div>

              <p className="mt-4 rounded-xl border-2 border-[#4c2d8a] bg-[#14082b] px-4 py-2.5 text-xs font-bold italic text-[#ffe600]">
                &ldquo;{victoryStats.taunt}&rdquo;
              </p>

              <div className="mt-5 flex flex-col gap-3">
                <button
                  onClick={() => launchLevel(0)}
                  className="arcade-btn-green w-full rounded-xl px-6 py-4 text-sm font-extrabold"
                >
                  <span className="font-pixel text-xs sm:text-sm">{t.playAgain}</span>
                </button>
                <a
                  href={victoryShareUrl}
                  target="_blank"
                  rel="noopener noreferrer"
                  onClick={() => retroAudio.click()}
                  className="flex w-full items-center justify-center gap-2 rounded-xl border-[3px] border-[#25d366] bg-[#123d23] px-5 py-3 text-sm font-bold text-[#8cffb4] shadow-[0_4px_0_#0a2414] transition hover:-translate-y-0.5 hover:bg-[#1a5631] active:translate-y-0.5"
                >
                  <Share2 className="h-4 w-4" />
                  <span className="font-body">{t.shareWhatsApp}</span>
                </a>
                <div className="grid grid-cols-2 gap-3">
                  <button
                    onClick={() => setScreen('LEVEL_SELECT')}
                    className="arcade-btn-purple rounded-xl px-4 py-3.5 text-sm font-bold"
                  >
                    <span className="font-body">{t.navLevels}</span>
                  </button>
                  <button
                    onClick={handleExitToLobby}
                    className="arcade-btn-red rounded-xl px-4 py-3.5 text-sm font-bold"
                  >
                    <span className="font-body">{t.backToLobby}</span>
                  </button>
                </div>
              </div>
            </div>
          </div>
        )}
      </div>

      {/* Chunky Mobile Bottom Navigation Bar */}
      {showMobileBottomNav && (
        <nav
          className="fixed inset-x-0 bottom-0 z-30 grid min-h-16 shrink-0 grid-cols-5 border-t-[3px] border-[#4c2d8a] bg-[#14082b]/95 pt-2 text-[10px] font-bold leading-normal backdrop-blur-sm md:hidden"
          style={{
            paddingBottom: 'calc(10px + env(safe-area-inset-bottom, 0px))',
            paddingLeft: 'env(safe-area-inset-left, 0px)',
            paddingRight: 'env(safe-area-inset-right, 0px)',
          }}
        >
          <MobileTab
            active={screen === 'LOBBY'}
            icon={<Home className="h-5 w-5" />}
            label={t.navLobby}
            onClick={() => setScreen('LOBBY')}
          />
          <MobileTab
            active={screen === 'LEVEL_SELECT'}
            icon={<Grid2X2 className="h-5 w-5" />}
            label={t.navLevels}
            onClick={() => setScreen('LEVEL_SELECT')}
          />
          <MobileTab
            active={screen === 'SHOP'}
            icon={<ShoppingBag className="h-5 w-5" />}
            label={t.navShop}
            onClick={() => setScreen('SHOP')}
          />
          <MobileTab
            active={screen === 'WALLET'}
            icon={<Wallet className="h-5 w-5" />}
            label={t.navWallet}
            onClick={() => setScreen('WALLET')}
          />
          <MobileTab
            active={screen === 'PROFILE'}
            icon={<User className="h-5 w-5" />}
            label={t.navProfile}
            onClick={() => setScreen('PROFILE')}
          />
        </nav>
      )}

      {/* Global Notice Toast */}
      {notice && (
        <div
          className="pointer-events-none fixed inset-x-0 z-50 flex justify-center px-4 md:bottom-6"
          style={{ bottom: 'calc(5.75rem + env(safe-area-inset-bottom, 0px))' }}
        >
          <div className="animate-pop-in rounded-xl border-[3px] border-[#39ff14] bg-[#132917]/95 px-4 py-2.5 text-center text-xs font-bold text-[#b8ffab] shadow-lg">
            {notice}
          </div>
        </div>
      )}
    </div>
  );
}

const MobileTab: React.FC<{
  active: boolean;
  icon: React.ReactNode;
  label: string;
  onClick: () => void;
}> = ({ active, icon, label, onClick }) => (
  <button
    onClick={onClick}
    className={`font-body flex min-h-[50px] flex-col items-center justify-center gap-1 rounded-lg px-1 py-2 transition ${
      active ? 'text-[#39ff14]' : 'text-[#c4b5fd]'
    }`}
  >
    {icon}
    <span className="max-w-full truncate px-1">{label}</span>
  </button>
);
