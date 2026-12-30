import React from 'react';
import { Check, Lock, Play } from 'lucide-react';
import { TopNav } from './TopNav';
import { LEVELS } from '../game/levels';
import type { AppScreenState, PlayerProfile } from '../game/store';
import type { Lang, Translations } from '../i18n/translations';

interface LevelSelectLayerProps {
  profile: PlayerProfile;
  lang: Lang;
  t: Translations;
  onNavigate: (next: AppScreenState) => void;
  onChangeLang: (lang: Lang) => void;
  onSelectLevel: (index: number) => void;
}

export const LevelSelectLayer: React.FC<LevelSelectLayerProps> = ({
  profile,
  lang,
  t,
  onNavigate,
  onChangeLang,
  onSelectLevel,
}) => {
  return (
    <div className="flex h-screen w-screen flex-col overflow-hidden bg-[#10131a] text-[#ece8df]">
      <TopNav
        screen="LEVEL_SELECT"
        lang={lang}
        t={t}
        onNavigate={onNavigate}
        onChangeLang={onChangeLang}
      />

      <main className="mx-auto flex w-full max-w-5xl flex-1 flex-col justify-center gap-6 overflow-y-auto px-5 py-8 sm:px-8">
        <div className="flex items-end justify-between border-b border-[#232836] pb-5">
          <div>
            <h1 className="text-2xl font-bold tracking-tight text-[#ece8df] sm:text-3xl">
              {t.levelSelectTitle}
            </h1>
            <p className="mt-1 text-xs text-[#9ea5b4]">{t.lobbyUnlockHint}</p>
          </div>
          <span className="font-mono text-sm font-semibold tabular-nums text-amber-300">
            {profile.unlockedLevels}/{LEVELS.length}
          </span>
        </div>

        <div className="grid grid-cols-1 gap-4 sm:grid-cols-2">
          {LEVELS.map((lvl, idx) => {
            const unlocked = idx + 1 <= profile.unlockedLevels;
            const cleared = profile.clearedLevels.includes(idx);

            return (
              <button
                key={lvl.id}
                disabled={!unlocked}
                onClick={() => unlocked && onSelectLevel(idx)}
                className={`flex items-center justify-between gap-4 rounded-xl border p-6 text-left transition ${
                  unlocked
                    ? 'border-[#2b3244] bg-[#161a24] hover:border-amber-400 hover:bg-[#1b202d]'
                    : 'cursor-not-allowed border-[#202533] bg-[#131620] opacity-55'
                }`}
              >
                <div className="space-y-1.5">
                  <div className="flex items-center gap-2 text-xs">
                    <span className="font-mono font-semibold tabular-nums text-amber-400">
                      {t.levelLabel} {idx + 1}
                    </span>
                    {cleared && (
                      <span className="flex items-center gap-1 font-medium text-emerald-400">
                        <Check className="h-3.5 w-3.5" />
                        {t.cleared}
                      </span>
                    )}
                    {!unlocked && (
                      <span className="flex items-center gap-1 text-[#9ea5b4]">
                        <Lock className="h-3 w-3" />
                        {t.locked}
                      </span>
                    )}
                  </div>
                  <div className="text-lg font-semibold text-[#ece8df]">
                    {t.levelNames[lvl.id] ?? lvl.titleEn}
                  </div>
                  <div className="text-xs text-[#9ea5b4]">
                    {unlocked ? (t.levelHints[lvl.id] ?? lvl.hintHi) : t.unlockPrevHint}
                  </div>
                </div>

                <div
                  className={`flex h-12 w-12 shrink-0 items-center justify-center rounded-xl ${
                    unlocked ? 'bg-amber-500 text-[#14171f]' : 'bg-[#1f2432] text-[#6b7280]'
                  }`}
                >
                  {unlocked ? <Play className="h-5 w-5 fill-current" /> : <Lock className="h-5 w-5" />}
                </div>
              </button>
            );
          })}
        </div>
      </main>
    </div>
  );
};
