import React, { useEffect, useMemo, useRef, useState } from 'react';
import {
  Home,
  RotateCcw,
  Volume2,
  VolumeX,
  FastForward,
  Maximize2,
  Minimize2,
  Grid2X2,
  ShoppingBag,
  Wallet,
  User,
} from 'lucide-react';
import { LobbyLayer } from './components/LobbyLayer';
import { ProfileLayer } from './components/ProfileLayer';
import { ShopLayer } from './components/ShopLayer';
import { WalletLayer } from './components/WalletLayer';
import { LevelSelectLayer } from './components/LevelSelectLayer';
import { BillingModal } from './components/BillingModal';
import { VirtualControls } from './components/VirtualControls';
import {
  playBilling,
  type BillingPurchase,
  type BillingResponseCode,
  type InAppProduct,
} from './billing/playBilling';
import {
  loadLanguage,
  saveLanguage,
  TRANSLATIONS,
  type Lang,
} from './i18n/translations';
import { RageBaitEngine } from './game/engine';
import { LEVELS } from './game/levels';
import {
  DEFAULT_PROFILE,
  loadProfile,
  saveProfile,
  type AppScreenState,
  type CharacterDef,
  type PlayerProfile,
} from './game/store';
import type { PlatformerSnapshot } from './game/types';

export default function App() {
  const rootRef = useRef<HTMLDivElement | null>(null);
  const canvasRef = useRef<HTMLCanvasElement | null>(null);
  const engineRef = useRef<RageBaitEngine | null>(null);
  const pendingLevelRef = useRef(0);

  const [screen, setScreen] = useState<AppScreenState>('LOBBY');
  const [lang, setLang] = useState<Lang>(() => loadLanguage());
  const [profile, setProfile] = useState<PlayerProfile>(() => loadProfile());
  const [snap, setSnap] = useState<PlatformerSnapshot | null>(null);
  const [isFullscreen, setIsFullscreen] = useState(false);

  const [products] = useState<InAppProduct[]>(() => playBilling.queryProductDetails());
  const [billingHistory, setBillingHistory] = useState<BillingPurchase[]>(() =>
    playBilling.getHistory()
  );
  const [pendingProduct, setPendingProduct] = useState<InAppProduct | null>(null);
  const [notice, setNotice] = useState('');

  const t = useMemo(() => TRANSLATIONS[lang], [lang]);

  const showNotice = (msg: string) => {
    setNotice(msg);
    setTimeout(() => setNotice(''), 2800);
  };

  // Persist language & sync localized in-canvas taunts
  useEffect(() => {
    saveLanguage(lang);
    engineRef.current?.setTaunts(t.taunts);
  }, [lang, t.taunts]);

  // Persist profile & sync active character skin
  useEffect(() => {
    saveProfile(profile);
    engineRef.current?.setCharacter(profile.selectedCharacter);
  }, [profile]);

  // Centralized Google Play Billing purchase response handler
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

    const engine = new RageBaitEngine(
      (next) => {
        setSnap(next);
        if (next.phase === 'VICTORY') {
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
        onLevelClear: (levelIdx) => {
          setProfile((prev) => {
            const alreadyCleared = prev.clearedLevels.includes(levelIdx);
            const nextCleared = alreadyCleared
              ? prev.clearedLevels
              : [...prev.clearedLevels, levelIdx];
            const nextUnlocked = Math.max(
              prev.unlockedLevels,
              Math.min(LEVELS.length, levelIdx + 2)
            );
            return {
              ...prev,
              coins: prev.coins + (alreadyCleared ? 40 : 100),
              clearedLevels: nextCleared,
              unlockedLevels: nextUnlocked,
              totalClears: prev.totalClears + 1,
            };
          });
        },
      }
    );

    engine.setCharacter(profile.selectedCharacter);
    engine.setTaunts(t.taunts);
    engineRef.current = engine;
    if (canvasRef.current) {
      engine.attachCanvas(canvasRef.current);
    }
    engine.selectLevel(pendingLevelRef.current);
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
  }, [screen]);

  useEffect(() => {
    const onFsChange = () => setIsFullscreen(Boolean(document.fullscreenElement));
    document.addEventListener('fullscreenchange', onFsChange);
    return () => document.removeEventListener('fullscreenchange', onFsChange);
  }, []);

  const launchLevel = (index: number) => {
    pendingLevelRef.current = Math.max(0, Math.min(LEVELS.length - 1, index));
    setScreen('PLAYING');
  };

  const handleSkipLevel = () => {
    const engine = engineRef.current;
    if (!engine) return;
    const currentIdx = snap?.levelIndex ?? 0;
    setProfile((prev) => ({
      ...prev,
      unlockedLevels: Math.max(prev.unlockedLevels, Math.min(LEVELS.length, currentIdx + 2)),
    }));
    engine.skipLevel();
  };

  const toggleFullscreen = () => {
    if (!document.fullscreenElement) {
      rootRef.current?.requestFullscreen?.().catch(() => {});
    } else {
      document.exitFullscreen?.().catch(() => {});
    }
  };

  const handleInitiatePurchase = (product: InAppProduct) => {
    const launchedNative = playBilling.launchNativeFlowIfAvailable(product.productId);
    if (!launchedNative) {
      setPendingProduct(product);
    }
  };

  const handleSandboxResponse = (code: BillingResponseCode) => {
    if (!pendingProduct) return;
    const productId = pendingProduct.productId;
    setPendingProduct(null);
    playBilling.handlePurchaseResponse(productId, code);
  };

  const handleRestorePurchases = () => {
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

  const handleUnlockByAd = (characterId: string) => {
    setProfile((prev) => ({
      ...prev,
      unlockedCharacters: Array.from(new Set([...prev.unlockedCharacters, characterId])),
      selectedCharacter: characterId,
    }));
    showNotice(t.purchaseSuccess);
  };

  const handleResetProgress = () => {
    playBilling.clearHistory();
    setBillingHistory([]);
    setProfile({ ...DEFAULT_PROFILE });
  };

  const showMobileBottomNav =
    screen === 'LOBBY' ||
    screen === 'LEVEL_SELECT' ||
    screen === 'SHOP' ||
    screen === 'WALLET' ||
    screen === 'PROFILE';

  return (
    <div ref={rootRef} className="flex h-screen w-screen flex-col overflow-hidden bg-[#10131a] text-[#ece8df]">
      <div className="flex min-h-0 flex-1 flex-col overflow-hidden">
        {screen === 'LOBBY' && (
          <LobbyLayer
            profile={profile}
            lang={lang}
            t={t}
            onNavigate={setScreen}
            onChangeLang={setLang}
            onPlayLatest={() => launchLevel(Math.min(profile.unlockedLevels - 1, LEVELS.length - 1))}
          />
        )}

        {screen === 'LEVEL_SELECT' && (
          <LevelSelectLayer
            profile={profile}
            lang={lang}
            t={t}
            onNavigate={setScreen}
            onChangeLang={setLang}
            onSelectLevel={launchLevel}
          />
        )}

        {screen === 'SHOP' && (
          <ShopLayer
            profile={profile}
            products={products}
            notice={notice}
            lang={lang}
            t={t}
            onNavigate={setScreen}
            onChangeLang={setLang}
            onSelectCharacter={(id) =>
              setProfile((prev) => ({ ...prev, selectedCharacter: id }))
            }
            onBuyCharacterCoins={handleBuyCharacterCoins}
            onBuyProduct={handleInitiatePurchase}
            onUnlockByAd={handleUnlockByAd}
            onEarnAdCoins={() => {
              setProfile((prev) => ({ ...prev, coins: prev.coins + 50 }));
              showNotice('+50 Coins!');
            }}
          />
        )}

        {screen === 'WALLET' && (
          <WalletLayer
            profile={profile}
            products={products}
            history={billingHistory}
            isNativeBridge={playBilling.isNativeBridge}
            notice={notice}
            lang={lang}
            t={t}
            onNavigate={setScreen}
            onChangeLang={setLang}
            onBuyProduct={handleInitiatePurchase}
            onRestorePurchases={handleRestorePurchases}
          />
        )}

        {screen === 'PROFILE' && (
          <ProfileLayer
            profile={profile}
            lang={lang}
            t={t}
            onNavigate={setScreen}
            onChangeLang={setLang}
            onRename={(name) => setProfile((prev) => ({ ...prev, name }))}
            onResetProgress={handleResetProgress}
          />
        )}

        {screen === 'PLAYING' && (
          <div className="relative flex h-full w-full flex-col overflow-hidden bg-[#10131a]">
            {/* Minimal Floating Gameplay HUD */}
            <div className="pointer-events-none fixed inset-x-0 top-0 z-20 flex items-center justify-between gap-2 px-4 py-3 sm:px-6">
              <div className="pointer-events-auto flex items-center gap-2.5 rounded-lg bg-[#10131a]/75 px-3 py-1.5 backdrop-blur-xs">
                <button
                  onClick={() => setScreen('LOBBY')}
                  className="rounded p-1 text-[#c6cad4] transition hover:bg-[#232836] hover:text-[#ece8df]"
                  aria-label="Lobby"
                >
                  <Home className="h-4 w-4" />
                </button>
                <span className="text-xs font-semibold text-[#ece8df] whitespace-nowrap">
                  {t.levelLabel} {(snap?.levelIndex ?? 0) + 1}
                </span>
                <span className="text-[#4a5164]" aria-hidden="true">
                  ·
                </span>
                {/* Multi-Tier Jump indicator */}
                <div className="flex items-center gap-1" title={`${t.jumps} ${snap?.playerPos.jumpCount ?? 0}/${snap?.playerPos.maxJumps ?? 3}`}>
                  {[0, 1, 2].map((tier) => {
                    const remaining =
                      (snap?.playerPos.maxJumps ?? 3) - (snap?.playerPos.jumpCount ?? 0);
                    return (
                      <span
                        key={tier}
                        className={`h-2 w-2 rounded-xs transition ${
                          tier < remaining ? 'bg-amber-400' : 'bg-[#323a4f]'
                        }`}
                      />
                    );
                  })}
                </div>
                <span className="text-[#4a5164]" aria-hidden="true">
                  ·
                </span>
                <span className="font-mono text-xs tabular-nums text-[#c6cad4]">
                  {t.deaths}{' '}
                  <strong className={(snap?.levelDeaths ?? 0) >= 3 ? 'text-amber-300' : 'text-[#ece8df]'}>
                    {snap?.levelDeaths ?? 0}
                  </strong>
                </span>
              </div>

              <div className="pointer-events-auto flex items-center gap-1.5 rounded-lg bg-[#10131a]/75 px-2 py-1.5 backdrop-blur-xs">
                {(snap?.levelDeaths ?? 0) >= 3 &&
                  (snap?.phase === 'PLAYING' || snap?.phase === 'DEAD') && (
                    <button
                      onClick={handleSkipLevel}
                      className="mr-1 flex items-center gap-1.5 rounded-md bg-amber-500 px-3 py-1 text-xs font-semibold text-[#14171f] transition hover:bg-amber-400 whitespace-nowrap"
                    >
                      <FastForward className="h-3.5 w-3.5" />
                      {t.skipLevel}
                    </button>
                  )}
                <button
                  onClick={() => engineRef.current?.toggleMute()}
                  className="rounded p-1.5 text-[#c6cad4] transition hover:bg-[#232836] hover:text-[#ece8df]"
                  aria-label="Toggle Sound"
                >
                  {snap?.muted ? <VolumeX className="h-4 w-4 text-rose-400" /> : <Volume2 className="h-4 w-4" />}
                </button>
                <button
                  onClick={() => engineRef.current?.restartLevel()}
                  className="rounded p-1.5 text-[#c6cad4] transition hover:bg-[#232836] hover:text-[#ece8df]"
                  aria-label="Restart"
                >
                  <RotateCcw className="h-4 w-4" />
                </button>
                <button
                  onClick={toggleFullscreen}
                  className="rounded p-1.5 text-[#c6cad4] transition hover:bg-[#232836] hover:text-[#ece8df]"
                  aria-label="Fullscreen"
                >
                  {isFullscreen ? <Minimize2 className="h-4 w-4" /> : <Maximize2 className="h-4 w-4" />}
                </button>
              </div>
            </div>

            <main className="flex h-full w-full items-center justify-center overflow-hidden bg-[#10131a] p-2">
              <canvas
                ref={canvasRef}
                width={640}
                height={384}
                className="pixelated block aspect-[5/3] h-auto max-h-full w-[min(100%,calc(100vh*5/3))] max-w-full select-none rounded-md bg-[#1b1f2c] shadow-2xl"
              />
            </main>

            <VirtualControls
              jumpLabel={t.jumpBtn}
              onMoveX={(axis) => engineRef.current?.setVirtualMoveX(axis)}
              onJumpPress={() => engineRef.current?.pressVirtualJump()}
              onJumpRelease={() => engineRef.current?.releaseVirtualJump()}
            />
          </div>
        )}

        {screen === 'VICTORY' && (
          <div className="flex h-full w-full flex-col items-center justify-center bg-[#10131a] px-6 text-center">
            <p className="text-xs font-medium text-amber-400">{t.victoryKicker}</p>
            <h1 className="mt-2 text-4xl font-bold text-[#ece8df] sm:text-5xl">{t.victoryTitle}</h1>
            <p className="mt-3 font-mono text-sm tabular-nums text-[#a8adb8]">
              {t.coins}: {profile.coins} · {t.deaths}: {profile.totalDeaths}
            </p>
            <div className="mt-8 flex flex-wrap items-center justify-center gap-3">
              <button
                onClick={() => launchLevel(0)}
                className="rounded-lg bg-amber-500 px-6 py-2.5 text-sm font-semibold text-[#14171f] transition hover:bg-amber-400"
              >
                {t.playAgain}
              </button>
              <button
                onClick={() => setScreen('LEVEL_SELECT')}
                className="rounded-lg border border-[#323a4f] bg-[#161a24] px-6 py-2.5 text-sm font-medium text-[#ece8df] transition hover:bg-[#1f2432]"
              >
                {t.navLevels}
              </button>
              <button
                onClick={() => setScreen('LOBBY')}
                className="rounded-lg border border-[#323a4f] bg-[#161a24] px-6 py-2.5 text-sm font-medium text-[#ece8df] transition hover:bg-[#1f2432]"
              >
                {t.backToLobby}
              </button>
            </div>
          </div>
        )}
      </div>

      {/* Compact Mobile Navigation Bar for Menu Screens */}
      {showMobileBottomNav && (
        <nav className="grid h-14 shrink-0 grid-cols-5 border-t border-[#232836] bg-[#151822] text-[10px] font-medium md:hidden">
          <MobileTab active={screen === 'LOBBY'} icon={<Home className="h-4 w-4" />} label={t.navLobby} onClick={() => setScreen('LOBBY')} />
          <MobileTab active={screen === 'LEVEL_SELECT'} icon={<Grid2X2 className="h-4 w-4" />} label={t.navLevels} onClick={() => setScreen('LEVEL_SELECT')} />
          <MobileTab active={screen === 'SHOP'} icon={<ShoppingBag className="h-4 w-4" />} label={t.navShop} onClick={() => setScreen('SHOP')} />
          <MobileTab active={screen === 'WALLET'} icon={<Wallet className="h-4 w-4" />} label={t.navWallet} onClick={() => setScreen('WALLET')} />
          <MobileTab active={screen === 'PROFILE'} icon={<User className="h-4 w-4" />} label={t.navProfile} onClick={() => setScreen('PROFILE')} />
        </nav>
      )}

      {/* Play Billing Sandbox Modal */}
      <BillingModal
        product={pendingProduct}
        lang={lang}
        t={t}
        onRespond={handleSandboxResponse}
        onClose={() => setPendingProduct(null)}
      />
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
    className={`flex flex-col items-center justify-center gap-0.5 transition ${
      active ? 'text-amber-400' : 'text-[#8f96a6]'
    }`}
  >
    {icon}
    <span className="truncate">{label}</span>
  </button>
);
