import React, { useState } from 'react';
import { Calendar, Check, Coins, Lock, Play, Sparkles } from 'lucide-react';
import { TopNav } from './TopNav';
import { LEVELS, WORLD_THEMES } from '../game/levels';
import { DAILY_REWARD_COINS, type AppScreenState, type PlayerProfile } from '../game/store';
import type { Translations } from '../i18n/translations';

interface LevelSelectLayerProps {
  profile: PlayerProfile;
  dailyAvailable: boolean;
  dailyWon: boolean;
  todayKey: string;
  t: Translations;
  onNavigate: (next: AppScreenState) => void;
  onSelectLevel: (index: number) => void;
  onPlayDaily: () => void;
}

export const LevelSelectLayer: React.FC<LevelSelectLayerProps> = ({
  profile,
  dailyAvailable,
  dailyWon,
  todayKey,
  t,
  onNavigate,
  onSelectLevel,
  onPlayDaily,
}) => {
  const defaultWorld = Math.min(
    WORLD_THEMES.length - 1,
    Math.floor(Math.max(0, profile.unlockedLevels - 1) / 5)
  );
  const [activeWorld, setActiveWorld] = useState(defaultWorld);

  const worldTheme = WORLD_THEMES[activeWorld] ?? WORLD_THEMES[0];
  const worldLevels = LEVELS.filter((lvl) => lvl.worldId === activeWorld);

  return (
    <div className="arcade-grid-bg flex h-full w-full flex-col overflow-hidden text-[#f4f0ff]">
      <TopNav screen="LEVEL_SELECT" t={t} onNavigate={onNavigate} />

      <main className="mx-auto flex w-full max-w-5xl flex-1 flex-col gap-4 overflow-y-auto px-4 pt-4 pb-20 sm:gap-5 sm:px-8 sm:py-6 md:pb-8">
        {/* Header */}
        <div className="flex items-end justify-between gap-4 border-b-[3px] border-[#4c2d8a] pb-3">
          <div className="min-w-0">
            <h1 className="font-pixel text-lg font-bold text-[#39ff14] drop-shadow-[3px_3px_0_#ff2e54] sm:text-2xl">
              {t.levelSelectTitle}
            </h1>
            <p className="font-body mt-1 text-xs font-semibold text-[#c4b5fd]">
              {t.worldsLabel} · {t.lobbyUnlockHint}
            </p>
          </div>
          <span className="font-pixel shrink-0 text-sm font-bold tabular-nums text-[#ff2e54] sm:text-base">
            {profile.unlockedLevels}/{LEVELS.length}
          </span>
        </div>

        {/* Daily Challenge Card */}
        <div
          className={`flex flex-col justify-between gap-4 rounded-2xl border-[3px] p-4 sm:flex-row sm:items-center sm:p-5 ${
            dailyAvailable
              ? 'border-[#ffe600] bg-gradient-to-r from-[#241603] via-[#1c0f38] to-[#140829] shadow-[0_0_24px_-8px_rgba(255,230,0,0.55)]'
              : 'border-[#4c2d8a] bg-[#160b2c]/85 opacity-85'
          }`}
        >
          <div className="flex items-start gap-3.5">
            <div
              className={`flex h-12 w-12 shrink-0 items-center justify-center rounded-xl border-[3px] ${
                dailyAvailable
                  ? 'border-[#ffe600] bg-[#2e1e04] text-[#ffe600]'
                  : 'border-[#4c2d8a] bg-[#0e061e] text-[#8b6ec4]'
              }`}
            >
              <Calendar className="h-6 w-6" />
            </div>
            <div className="min-w-0 space-y-1">
              <div className="flex flex-wrap items-center gap-2">
                <span className="font-pixel text-xs font-bold text-[#ffe600] sm:text-sm">
                  {t.dailyTitle}
                </span>
                <span className="font-mono text-[11px] font-bold text-[#d8b4fe]">
                  {todayKey}
                </span>
                <span className="inline-flex items-center gap-1 rounded-md border border-[#ffe600]/60 bg-[#2a1d04] px-2 py-0.5 font-mono text-[10px] font-bold text-[#ffe600]">
                  <Coins className="h-3 w-3" />
                  +{DAILY_REWARD_COINS}
                </span>
              </div>
              <p className="font-body text-xs text-[#e9d5ff]">{t.dailySubtitle}</p>
            </div>
          </div>

          <button
            disabled={!dailyAvailable}
            onClick={onPlayDaily}
            className={`flex shrink-0 items-center justify-center gap-2 rounded-xl px-5 py-3 text-xs font-extrabold whitespace-nowrap transition sm:text-sm ${
              dailyAvailable
                ? 'border-[3px] border-[#ffe600] bg-[#ffe600] text-[#140829] shadow-[0_4px_0_#9b8200] hover:-translate-y-0.5 active:translate-y-0.5'
                : 'cursor-not-allowed border-[3px] border-[#4c2d8a] bg-[#0e061e] text-[#c4b5fd]'
            }`}
          >
            {dailyAvailable ? (
              <>
                <Sparkles className="h-4 w-4" />
                <span className="font-body">{t.dailyPlay}</span>
              </>
            ) : dailyWon ? (
              <>
                <Check className="h-4 w-4 text-[#39ff14]" />
                <span className="font-body">{t.dailyWonToday}</span>
              </>
            ) : (
              <>
                <Lock className="h-4 w-4" />
                <span className="font-body">{t.dailyPlayedToday}</span>
              </>
            )}
          </button>
        </div>

        {/* 4 Color-Coded World Tabs */}
        <div className="grid grid-cols-2 gap-2 sm:grid-cols-4 sm:gap-3">
          {WORLD_THEMES.map((w) => {
            const selected = w.id === activeWorld;
            const startIdx = w.id * 5;
            const worldCleared = LEVELS.slice(startIdx, startIdx + 5).filter((l) =>
              profile.clearedLevels.includes(l.index)
            ).length;
            const worldUnlocked = profile.unlockedLevels > startIdx;

            return (
              <button
                key={w.id}
                onClick={() => setActiveWorld(w.id)}
                style={{
                  borderColor: selected ? w.accentHex : '#4c2d8a',
                  backgroundColor: selected ? w.bg : '#150a2c',
                  boxShadow: selected ? `0 0 18px -6px ${w.accentHex}` : 'none',
                }}
                className="flex flex-col items-start rounded-xl border-[3px] px-3.5 py-2.5 text-left transition hover:-translate-y-0.5"
              >
                <div className="flex w-full items-center justify-between gap-1">
                  <span
                    className="font-pixel text-[10px] font-bold"
                    style={{ color: w.accentHex }}
                  >
                    W{w.id + 1}
                  </span>
                  <span className="font-mono text-[10px] font-bold tabular-nums text-[#d8b4fe]">
                    {worldUnlocked ? `${worldCleared}/5` : <Lock className="h-3 w-3" />}
                  </span>
                </div>
                <div className="font-body mt-1 w-full truncate text-xs font-bold text-white sm:text-sm">
                  {w.name}
                </div>
              </button>
            );
          })}
        </div>

        {/* 5 Levels in Active World */}
        <div className="grid grid-cols-1 gap-3 sm:grid-cols-2 sm:gap-4">
          {worldLevels.map((lvl) => {
            const idx = lvl.index;
            const unlocked = idx + 1 <= profile.unlockedLevels;
            const cleared = profile.clearedLevels.includes(idx);

            return (
              <button
                key={lvl.id}
                disabled={!unlocked}
                onClick={() => unlocked && onSelectLevel(idx)}
                style={{
                  borderColor: unlocked
                    ? cleared
                      ? worldTheme.accentHex
                      : '#4c2d8a'
                    : '#2e1a57',
                  backgroundColor: unlocked ? worldTheme.bg : '#130826',
                }}
                className={`flex items-center justify-between gap-4 rounded-2xl border-[3px] p-4 text-left transition duration-100 sm:p-5 ${
                  unlocked ? 'hover:-translate-y-0.5' : 'cursor-not-allowed opacity-60'
                }`}
              >
                <div className="min-w-0 space-y-1">
                  <div className="flex flex-wrap items-center gap-2 text-xs font-bold">
                    <span
                      className="font-pixel text-[11px]"
                      style={{ color: worldTheme.accentHex }}
                    >
                      {t.levelLabel} {idx + 1}
                    </span>
                    {cleared && (
                      <span className="font-body flex items-center gap-1 text-[#a9ff99]">
                        <span aria-hidden="true">·</span>
                        <Check className="h-3.5 w-3.5" />
                        {t.cleared}
                      </span>
                    )}
                    {!unlocked && (
                      <span className="font-body flex items-center gap-1 text-[#ff9eb0]">
                        <span aria-hidden="true">·</span>
                        <Lock className="h-3 w-3" />
                        {t.locked}
                      </span>
                    )}
                  </div>
                  <div className="font-body truncate text-base font-bold text-white sm:text-lg">
                    {lvl.title}
                  </div>
                  <div className="font-body text-xs leading-relaxed text-[#e9d5ff]/90">
                    {unlocked ? lvl.hint : t.unlockPrevHint}
                  </div>
                </div>

                <div
                  style={{
                    backgroundColor: unlocked ? worldTheme.accentHex : '#0e061e',
                    borderColor: unlocked ? worldTheme.accentHex : '#4c2d8a',
                    color: unlocked ? '#120822' : '#8b6ec4',
                  }}
                  className="flex h-12 w-12 shrink-0 items-center justify-center rounded-xl border-[3px] sm:h-14 sm:w-14"
                >
                  {unlocked ? (
                    <Play className="h-5 w-5 fill-current sm:h-6 sm:w-6" />
                  ) : (
                    <Lock className="h-5 w-5" />
                  )}
                </div>
              </button>
            );
          })}
        </div>
      </main>
    </div>
  );
};
