import React from 'react';
import { Award, Calendar, Coins, Flame, Grid2X2, Play, ShoppingBag, User, Wallet } from 'lucide-react';
import { TopNav } from './TopNav';
import {
  getCharacterById,
  type AppScreenState,
  type PlayerProfile,
} from '../game/store';
import { LEVELS } from '../game/levels';
import type { Translations } from '../i18n/translations';
import { CharacterPreview } from './CharacterPreview';
import { useOrientationLock } from '../utils/orientation';

interface LobbyLayerProps {
  profile: PlayerProfile;
  dailyAvailable: boolean;
  dailyWon: boolean;
  t: Translations;
  onNavigate: (next: AppScreenState) => void;
  onPlayLatest: () => void;
  onPlayDaily: () => void;
}

// Each tile in the animated Bewafa Floor under the big Lobby title
const FLOOR_TILES: Array<{ style: 'green' | 'red'; anim: string; delay: string }> = [
  { style: 'green', anim: '', delay: '0s' },
  { style: 'red', anim: 'animate-floor-a', delay: '0s' },
  { style: 'green', anim: 'animate-floor-slide', delay: '0.3s' },
  { style: 'green', anim: '', delay: '0s' },
  { style: 'red', anim: 'animate-floor-b', delay: '0.6s' },
  { style: 'green', anim: 'animate-floor-a', delay: '1.1s' },
  { style: 'red', anim: '', delay: '0s' },
  { style: 'green', anim: 'animate-floor-b', delay: '1.4s' },
  { style: 'red', anim: 'animate-floor-slide', delay: '0.9s' },
  { style: 'green', anim: '', delay: '0s' },
];

export const LobbyLayer: React.FC<LobbyLayerProps> = ({
  profile,
  dailyAvailable,
  dailyWon,
  t,
  onNavigate,
  onPlayLatest,
  onPlayDaily,
}) => {
  useOrientationLock('portrait');
  const hero = getCharacterById(profile.selectedCharacter);
  const nextLevelIdx = Math.min(profile.unlockedLevels - 1, LEVELS.length - 1);

  return (
    <div className="arcade-grid-bg flex h-full w-full flex-col overflow-hidden text-[#f4f0ff]">
      <TopNav screen="LOBBY" t={t} onNavigate={onNavigate} />

      <main
        className="mx-auto flex min-h-0 w-full max-w-5xl flex-1 flex-col overflow-y-auto pt-3 md:pb-8"
        style={{
          paddingLeft: 'max(14px, env(safe-area-inset-left))',
          paddingRight: 'max(14px, env(safe-area-inset-right))',
          paddingBottom: 'calc(6rem + env(safe-area-inset-bottom, 0px))',
        }}
      >
        <div className="my-auto flex w-full flex-col gap-4 sm:gap-6">
          {/* Big Animated Bewafa Floor Hero */}
          <div className="arcade-card-neon relative overflow-hidden rounded-2xl px-4 pt-5 pb-4 sm:px-10 sm:pt-10 sm:pb-8">
            <div className="flex flex-col items-center justify-between gap-4 sm:flex-row sm:gap-6">
              <div className="flex-1 space-y-2.5 text-center sm:space-y-3 sm:text-left">
                <p className="font-body text-xs font-bold leading-normal text-[#ff2e54] sm:text-sm">
                  {t.lobbyTagline} · {t.worldsLabel}
                </p>
                <h1 className="font-pixel animate-title-hop text-2xl font-bold leading-tight text-[#39ff14] drop-shadow-[4px_4px_0_#ff2e54] text-balance sm:text-5xl sm:leading-snug">
                  {t.brand}
                </h1>
                <p className="font-body mx-auto max-w-lg text-xs leading-relaxed text-[#e9d5ff] sm:mx-0 sm:text-sm">
                  {t.lobbySubtitle}
                </p>
              </div>

              <button
                onClick={() => onNavigate('PROFILE')}
                className="flex shrink-0 flex-col items-center gap-1.5 rounded-xl border-[3px] border-[#ff2e54] bg-[#0e061e] px-5 py-3 transition hover:border-[#39ff14] sm:gap-2 sm:px-6 sm:py-4"
              >
                <div className="animate-float">
                  <CharacterPreview character={hero} size={64} />
                </div>
                <div className="font-body text-center leading-normal">
                  <div className="text-xs font-bold text-white sm:text-sm">{profile.name}</div>
                  <div className="text-[11px] font-semibold text-[#39ff14] sm:text-xs">
                    {t.charNames[hero.id] ?? hero.nameEn}
                  </div>
                </div>
              </button>
            </div>

            {/* Sliding & Falling Betraying Pixel Floor Strip */}
            <div
              className="mt-4 grid grid-cols-10 gap-1 overflow-visible pb-4 sm:mt-8 sm:gap-1.5 sm:pb-6"
              aria-hidden="true"
            >
              {FLOOR_TILES.map((tile, i) => (
                <div
                  key={i}
                  style={{ animationDelay: tile.delay }}
                  className={`h-6 rounded-sm sm:h-9 ${
                    tile.style === 'green' ? 'pixel-tile-green' : 'pixel-tile-red'
                  } ${tile.anim}`}
                />
              ))}
            </div>

            {/* Primary Play, Daily Challenge & Coins CTA Row */}
            <div className="flex flex-wrap items-center justify-center gap-2.5 sm:justify-start sm:gap-3">
              <button
                onClick={onPlayLatest}
                className="arcade-btn-green flex min-h-[52px] items-center gap-2.5 rounded-xl px-6 py-3.5 text-sm font-extrabold whitespace-nowrap sm:px-7 sm:py-4 sm:text-base"
              >
                <Play className="h-5 w-5 fill-current" />
                <span className="font-pixel text-xs leading-normal sm:text-sm">
                  {t.play} · L{nextLevelIdx + 1}
                </span>
              </button>
              <button
                disabled={!dailyAvailable}
                onClick={onPlayDaily}
                className={`flex min-h-[52px] items-center gap-2 rounded-xl border-[3px] px-5 py-3.5 text-xs font-extrabold whitespace-nowrap transition sm:px-6 sm:py-4 sm:text-sm ${
                  dailyAvailable
                    ? 'border-[#ffe600] bg-[#ffe600] text-[#140829] shadow-[0_4px_0_#9b8200] hover:-translate-y-0.5 active:translate-y-0.5'
                    : 'cursor-not-allowed border-[#4c2d8a] bg-[#160b2c] text-[#c4b5fd] opacity-80'
                }`}
              >
                <Calendar className="h-4 w-4" />
                <span className="font-body inline-flex items-center gap-1.5 leading-normal">
                  {dailyAvailable ? (
                    <>
                      <span>{t.dailyTitle}</span>
                      {profile.dailyStreak > 0 && (
                        <span className="inline-flex items-center gap-0.5 text-xs font-extrabold">
                          <Flame className="h-3.5 w-3.5" />
                          {profile.dailyStreak}
                        </span>
                      )}
                    </>
                  ) : dailyWon ? (
                    <>
                      <Award className="h-3.5 w-3.5 text-[#39ff14]" />
                      <span>{t.dailyWonToday}</span>
                    </>
                  ) : (
                    <span>{t.dailyPlayedToday}</span>
                  )}
                </span>
              </button>
              <button
                onClick={() => onNavigate('WALLET')}
                className="arcade-btn-red flex min-h-[52px] items-center gap-2 rounded-xl px-5 py-3.5 font-mono text-sm font-bold tabular-nums whitespace-nowrap sm:px-6 sm:py-4"
              >
                <Coins className="h-4 w-4" />
                <span>{profile.coins}</span>
              </button>
            </div>
          </div>

          {/* 4 Chunky Pixel Navigation Tiles */}
          <div className="grid grid-cols-2 gap-2.5 sm:grid-cols-4 sm:gap-4">
            <LobbyCard
              icon={<Grid2X2 className="h-5 w-5 text-[#39ff14] sm:h-6 sm:w-6" />}
              title={t.navLevels}
              meta={`${profile.unlockedLevels}/${LEVELS.length} ${t.unlocked}`}
              onClick={() => onNavigate('LEVEL_SELECT')}
            />
            <LobbyCard
              icon={<ShoppingBag className="h-5 w-5 text-[#ff2e54] sm:h-6 sm:w-6" />}
              title={t.navShop}
              meta={`${profile.unlockedCharacters.length}/4 ${t.unlocked}`}
              onClick={() => onNavigate('SHOP')}
            />
            <LobbyCard
              icon={<Wallet className="h-5 w-5 text-[#39ff14] sm:h-6 sm:w-6" />}
              title={t.navWallet}
              meta={`${profile.coins} ${t.coins}`}
              onClick={() => onNavigate('WALLET')}
            />
            <LobbyCard
              icon={<User className="h-5 w-5 text-[#ff2e54] sm:h-6 sm:w-6" />}
              title={t.navProfile}
              meta={`${profile.totalDeaths} ${t.deaths} · ${profile.totalClears} ${t.clears}`}
              onClick={() => onNavigate('PROFILE')}
            />
          </div>

          <p className="font-body text-center text-xs font-semibold leading-normal text-[#c4b5fd]">
            {t.lobbyUnlockHint}
          </p>
        </div>
      </main>
    </div>
  );
};

const LobbyCard: React.FC<{
  icon: React.ReactNode;
  title: string;
  meta: string;
  onClick: () => void;
}> = ({ icon, title, meta, onClick }) => (
  <button
    onClick={onClick}
    className="arcade-card flex flex-col items-start gap-2.5 rounded-xl p-4 text-left transition duration-100 hover:-translate-y-1 hover:border-[#39ff14] sm:p-5"
  >
    <div className="flex h-11 w-11 items-center justify-center rounded-lg border-2 border-[#4c2d8a] bg-[#0e061e]">
      {icon}
    </div>
    <div className="w-full min-w-0">
      <div className="font-body truncate text-sm font-bold text-white">{title}</div>
      <div className="font-mono mt-0.5 truncate text-[11px] tabular-nums text-[#c4b5fd]">
        {meta}
      </div>
    </div>
  </button>
);
