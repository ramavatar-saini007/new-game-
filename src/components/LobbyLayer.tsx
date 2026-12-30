import React from 'react';
import { Coins, Grid2X2, Play, ShoppingBag, User, Wallet } from 'lucide-react';
import { TopNav } from './TopNav';
import { getCharacterById, type AppScreenState, type PlayerProfile } from '../game/store';
import { LEVELS } from '../game/levels';
import type { Lang, Translations } from '../i18n/translations';
import { CharacterPreview } from './CharacterPreview';

interface LobbyLayerProps {
  profile: PlayerProfile;
  lang: Lang;
  t: Translations;
  onNavigate: (next: AppScreenState) => void;
  onChangeLang: (lang: Lang) => void;
  onPlayLatest: () => void;
}

export const LobbyLayer: React.FC<LobbyLayerProps> = ({
  profile,
  lang,
  t,
  onNavigate,
  onChangeLang,
  onPlayLatest,
}) => {
  const hero = getCharacterById(profile.selectedCharacter);
  const nextLevelIdx = Math.min(profile.unlockedLevels - 1, LEVELS.length - 1);

  return (
    <div className="flex h-screen w-screen flex-col overflow-hidden bg-[#10131a] text-[#ece8df]">
      <TopNav
        screen="LOBBY"
        lang={lang}
        t={t}
        onNavigate={onNavigate}
        onChangeLang={onChangeLang}
      />

      <main className="mx-auto flex w-full max-w-5xl flex-1 flex-col justify-center gap-8 overflow-y-auto px-5 py-8 sm:px-8">
        {/* Hero Split */}
        <div className="flex flex-col items-center justify-between gap-8 rounded-2xl border border-[#262c3d] bg-[#161a24] p-7 sm:flex-row sm:p-10">
          <div className="space-y-4 text-center sm:text-left">
            <p className="text-xs font-medium text-amber-400">{t.lobbyTagline}</p>
            <h1 className="text-3xl font-bold tracking-tight text-[#ece8df] text-balance sm:text-5xl">
              {t.brand}
            </h1>
            <p className="max-w-lg text-sm leading-relaxed text-[#a8adb8] sm:text-base">
              {t.lobbySubtitle}
            </p>
            <div className="flex flex-wrap items-center justify-center gap-3 pt-2 sm:justify-start">
              <button
                onClick={onPlayLatest}
                className="flex items-center gap-2.5 rounded-xl bg-amber-500 px-8 py-3 text-sm font-semibold text-[#14171f] shadow-lg transition hover:bg-amber-400 whitespace-nowrap"
              >
                <Play className="h-4 w-4 fill-current" />
                {t.play} ({t.levelLabel} {nextLevelIdx + 1})
              </button>
              <button
                onClick={() => onNavigate('WALLET')}
                className="flex items-center gap-2 rounded-xl border border-[#323a4f] bg-[#1d2230] px-5 py-3 font-mono text-sm font-semibold tabular-nums text-amber-300 transition hover:border-amber-500/40 whitespace-nowrap"
              >
                <Coins className="h-4 w-4" />
                {profile.coins}
              </button>
            </div>
          </div>

          <button
            onClick={() => onNavigate('PROFILE')}
            className="flex shrink-0 flex-col items-center gap-3 rounded-2xl border border-[#2d3345] bg-[#10131a] px-8 py-6 transition hover:border-amber-500/50"
          >
            <CharacterPreview character={hero} size={76} />
            <div className="text-center">
              <div className="text-sm font-semibold text-[#ece8df]">{profile.name}</div>
              <div className="mt-0.5 text-xs text-[#9ea5b4]">{t.charNames[hero.id] ?? hero.nameEn}</div>
            </div>
          </button>
        </div>

        {/* 4 Clean Screen Navigation Tiles */}
        <div className="grid grid-cols-2 gap-3 sm:grid-cols-4 sm:gap-4">
          <LobbyCard
            icon={<Grid2X2 className="h-5 w-5 text-amber-400" />}
            title={t.navLevels}
            meta={`${profile.unlockedLevels}/${LEVELS.length} ${t.unlocked}`}
            onClick={() => onNavigate('LEVEL_SELECT')}
          />
          <LobbyCard
            icon={<ShoppingBag className="h-5 w-5 text-amber-400" />}
            title={t.navShop}
            meta={`${profile.unlockedCharacters.length}/4 ${t.unlocked}`}
            onClick={() => onNavigate('SHOP')}
          />
          <LobbyCard
            icon={<Wallet className="h-5 w-5 text-amber-400" />}
            title={t.navWallet}
            meta={`${profile.coins} ${t.coins}`}
            onClick={() => onNavigate('WALLET')}
          />
          <LobbyCard
            icon={<User className="h-5 w-5 text-amber-400" />}
            title={t.navProfile}
            meta={`${profile.totalDeaths} ${t.deaths} · ${profile.totalClears} ${t.clears}`}
            onClick={() => onNavigate('PROFILE')}
          />
        </div>

        <p className="text-center text-xs text-[#8f96a6]">{t.lobbyUnlockHint}</p>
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
    className="flex flex-col items-start gap-2.5 rounded-xl border border-[#262c3d] bg-[#161a24] p-5 text-left transition hover:border-amber-500/50 hover:bg-[#1b202d]"
  >
    {icon}
    <div>
      <div className="text-sm font-semibold text-[#ece8df]">{title}</div>
      <div className="mt-0.5 font-mono text-[11px] tabular-nums text-[#9ea5b4]">{meta}</div>
    </div>
  </button>
);
