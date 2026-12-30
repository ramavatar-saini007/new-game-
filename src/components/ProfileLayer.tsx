import React, { useState } from 'react';
import { RotateCcw, Save } from 'lucide-react';
import { TopNav } from './TopNav';
import { getCharacterById, type AppScreenState, type PlayerProfile } from '../game/store';
import { LEVELS } from '../game/levels';
import type { Lang, Translations } from '../i18n/translations';
import { CharacterPreview } from './CharacterPreview';

interface ProfileLayerProps {
  profile: PlayerProfile;
  lang: Lang;
  t: Translations;
  onNavigate: (next: AppScreenState) => void;
  onChangeLang: (lang: Lang) => void;
  onRename: (name: string) => void;
  onResetProgress: () => void;
}

export const ProfileLayer: React.FC<ProfileLayerProps> = ({
  profile,
  lang,
  t,
  onNavigate,
  onChangeLang,
  onRename,
  onResetProgress,
}) => {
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
    <div className="flex h-screen w-screen flex-col overflow-hidden bg-[#10131a] text-[#ece8df]">
      <TopNav
        screen="PROFILE"
        lang={lang}
        t={t}
        onNavigate={onNavigate}
        onChangeLang={onChangeLang}
      />

      <main className="mx-auto flex w-full max-w-3xl flex-1 flex-col justify-center gap-8 overflow-y-auto px-5 py-8 sm:px-8">
        <div className="flex flex-col items-center gap-6 rounded-xl border border-[#262c3d] bg-[#161a24] p-6 sm:flex-row sm:p-8">
          <div className="flex h-24 w-24 shrink-0 items-center justify-center rounded-xl border border-[#2d3345] bg-[#10131a]">
            <CharacterPreview character={hero} size={64} />
          </div>
          <form onSubmit={handleSave} className="w-full space-y-3">
            <label className="block text-xs text-[#9ea5b4]">{t.profileNameLabel}</label>
            <div className="flex gap-2">
              <input
                type="text"
                maxLength={24}
                value={nameInput}
                onChange={(e) => setNameInput(e.target.value)}
                className="flex-1 rounded-lg border border-[#323a4f] bg-[#10131a] px-3 py-2 text-sm text-[#ece8df] focus:border-amber-400 focus:outline-none"
              />
              <button
                type="submit"
                className="flex items-center gap-1.5 rounded-lg bg-amber-500 px-4 py-2 text-xs font-semibold text-[#14171f] transition hover:bg-amber-400 whitespace-nowrap"
              >
                <Save className="h-3.5 w-3.5" />
                {savedMsg ? t.profileSaved : t.profileSave}
              </button>
            </div>
            <p className="text-xs text-[#8f96a6]">
              {t.profileActiveHero}: {t.charNames[hero.id] ?? hero.nameEn}
            </p>
          </form>
        </div>

        <div className="grid grid-cols-2 gap-3 sm:grid-cols-4">
          <Stat label={t.deaths} value={String(profile.totalDeaths)} />
          <Stat label={t.cleared} value={`${profile.clearedLevels.length}/${LEVELS.length}`} />
          <Stat label={t.navLevels} value={`${profile.unlockedLevels}/${LEVELS.length}`} />
          <Stat label={t.navShop} value={`${profile.unlockedCharacters.length}/4`} />
        </div>

        <div className="flex flex-wrap items-center justify-between gap-3 border-t border-[#232836] pt-6">
          <span className="text-xs text-[#8f96a6]">{t.profileResetHint}</span>
          <button
            onClick={onResetProgress}
            className="flex items-center gap-1.5 rounded-lg border border-rose-500/35 bg-rose-500/10 px-4 py-2 text-xs font-medium text-rose-300 transition hover:bg-rose-500/20"
          >
            <RotateCcw className="h-3.5 w-3.5" />
            {t.profileReset}
          </button>
        </div>
      </main>
    </div>
  );
};

const Stat: React.FC<{ label: string; value: string }> = ({ label, value }) => (
  <div className="rounded-xl border border-[#262c3d] bg-[#161a24] p-4">
    <div className="text-xs text-[#9ea5b4]">{label}</div>
    <div className="mt-1 font-mono text-xl font-semibold tabular-nums text-[#ece8df]">{value}</div>
  </div>
);
