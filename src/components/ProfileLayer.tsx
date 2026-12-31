import React, { useState } from 'react';
import { RotateCcw, Save } from 'lucide-react';
import { TopNav } from './TopNav';
import { getCharacterById, type AppScreenState, type PlayerProfile } from '../game/store';
import { LEVELS } from '../game/levels';
import type { Translations } from '../i18n/translations';
import { CharacterPreview } from './CharacterPreview';
import { useOrientationLock } from '../utils/orientation';

interface ProfileLayerProps {
  profile: PlayerProfile;
  t: Translations;
  onNavigate: (next: AppScreenState) => void;
  onRename: (name: string) => void;
  onResetProgress: () => void;
}

export const ProfileLayer: React.FC<ProfileLayerProps> = ({
  profile,
  t,
  onNavigate,
  onRename,
  onResetProgress,
}) => {
  useOrientationLock('portrait');
  const [nameInput, setNameInput] = useState(profile.name);
  const [savedMsg, setSavedMsg] = useState(false);
  const hero = getCharacterById(profile.selectedCharacter);

  const handleSave = (e: React.FormEvent) => {
    e.preventDefault();
    onRename(nameInput.trim() || 'Player');
    setSavedMsg(true);
    setTimeout(() => setSavedMsg(false), 1600);
  };

  return (
    <div className="arcade-grid-bg flex h-full w-full flex-col overflow-hidden text-[#f4f0ff]">
      <TopNav screen="PROFILE" t={t} onNavigate={onNavigate} />

      <main
        className="mx-auto flex min-h-0 w-full max-w-3xl flex-1 flex-col overflow-y-auto pt-4 md:pb-8"
        style={{
          paddingLeft: 'max(14px, env(safe-area-inset-left))',
          paddingRight: 'max(14px, env(safe-area-inset-right))',
          paddingBottom: 'calc(6rem + env(safe-area-inset-bottom, 0px))',
        }}
      >
        <div className="my-auto flex w-full flex-col gap-5 sm:gap-7">
          <div className="flex flex-col gap-1 border-b-[3px] border-[#4c2d8a] pb-4">
            <h1 className="font-pixel text-lg font-bold leading-normal text-[#39ff14] drop-shadow-[3px_3px_0_#ff2e54] sm:text-2xl">
              {t.profileTitle}
            </h1>
            <p className="font-body text-xs font-semibold leading-normal text-[#d8b4fe]">
              {t.profileActiveHero}: {t.charNames[hero.id] ?? hero.nameEn}
            </p>
          </div>

          <div className="arcade-card flex flex-col items-center gap-5 rounded-2xl p-5 sm:flex-row sm:gap-6 sm:p-8">
            <div className="flex h-24 w-24 shrink-0 items-center justify-center rounded-xl border-[3px] border-[#39ff14] bg-[#0e061e] sm:h-28 sm:w-28">
              <div className="animate-float">
                <CharacterPreview character={hero} size={72} />
              </div>
            </div>
            <form onSubmit={handleSave} className="w-full space-y-3">
              <label className="font-body block text-xs font-bold text-[#c4b5fd]">
                {t.profileNameLabel}
              </label>
              <div className="flex flex-col gap-2.5 sm:flex-row">
                <input
                  type="text"
                  maxLength={24}
                  value={nameInput}
                  onChange={(e) => setNameInput(e.target.value)}
                  className="font-body flex-1 rounded-xl border-[3px] border-[#4c2d8a] bg-[#0e061e] px-4 py-3 text-sm font-bold text-white focus:border-[#39ff14] focus:outline-none"
                />
                <button
                  type="submit"
                  className="arcade-btn-green flex min-h-[48px] items-center justify-center gap-2 rounded-xl px-6 py-3.5 text-sm font-extrabold whitespace-nowrap"
                >
                  <Save className="h-4 w-4" />
                  <span className="font-body">{savedMsg ? t.profileSaved : t.profileSave}</span>
                </button>
              </div>
            </form>
          </div>

          <div className="grid grid-cols-2 gap-3 sm:grid-cols-4 sm:gap-4">
            <Stat label={t.deaths} value={String(profile.totalDeaths)} accent="text-[#ff2e54]" />
            <Stat label={t.cleared} value={`${profile.clearedLevels.length}/${LEVELS.length}`} accent="text-[#39ff14]" />
            <Stat label={t.navLevels} value={`${profile.unlockedLevels}/${LEVELS.length}`} accent="text-[#d8b4fe]" />
            <Stat label={t.coins} value={String(profile.coins)} accent="text-[#39ff14]" />
          </div>

          <div className="flex flex-wrap items-center justify-between gap-3 border-t-[3px] border-[#4c2d8a] pt-5">
            <span className="font-body text-xs font-semibold text-[#c4b5fd]">
              {t.profileResetHint}
            </span>
            <button
              onClick={onResetProgress}
              className="arcade-btn-red flex min-h-[48px] items-center gap-2 rounded-xl px-6 py-3.5 text-sm font-extrabold"
            >
              <RotateCcw className="h-4 w-4" />
              <span className="font-body">{t.profileReset}</span>
            </button>
          </div>
        </div>
      </main>
    </div>
  );
};

const Stat: React.FC<{ label: string; value: string; accent: string }> = ({
  label,
  value,
  accent,
}) => (
  <div className="arcade-card rounded-xl p-4 text-center sm:p-5">
    <div className="font-body text-xs font-bold text-[#c4b5fd]">{label}</div>
    <div className={`font-pixel mt-2 text-lg font-bold tabular-nums ${accent}`}>
      {value}
    </div>
  </div>
);
