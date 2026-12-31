import React, { useState } from 'react';
import { Award, Calendar, Check, Flame, Lock, Play, Sparkles, Star } from 'lucide-react';
import { TopNav } from './TopNav';
import { LEVELS, WORLD_THEMES } from '../game/levels';
import { type AppScreenState, type PlayerProfile } from '../game/store';
import type { LevelDef } from '../game/types';
import type { Translations } from '../i18n/translations';
import { useOrientationLock } from '../utils/orientation';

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

const DIFFICULTY_TIERS: Array<{
  key: 'easy' | 'medium' | 'hard';
  label: string;
  accent: string;
  start: number;
  end: number;
}> = [
  { key: 'easy', label: 'Easy', accent: '#39ff14', start: 0, end: 5 },
  { key: 'medium', label: 'Medium', accent: '#ffe600', start: 5, end: 15 },
  { key: 'hard', label: 'Hard', accent: '#ff2e54', start: 15, end: 20 },
];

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
  useOrientationLock('portrait');
  const levelsPerWorld = Math.max(1, Math.floor(LEVELS.length / WORLD_THEMES.length));
  const defaultWorld = Math.min(
    WORLD_THEMES.length - 1,
    Math.floor(Math.max(0, profile.unlockedLevels - 1) / levelsPerWorld)
  );
  const [activeWorld, setActiveWorld] = useState(defaultWorld);

  const worldTheme = WORLD_THEMES[activeWorld] ?? WORLD_THEMES[0];
  const worldLevels = LEVELS.filter((lvl) => lvl.worldId === activeWorld);

  const renderLevelCard = (lvl: LevelDef) => {
    const idx = lvl.index;
    const unlocked = idx + 1 <= profile.unlockedLevels;
    const cleared = profile.clearedLevels.includes(idx);
    const stars = Math.min(3, Math.max(0, profile.levelStars[idx] ?? 0));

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
        className={`flex items-center justify-between gap-3 rounded-xl border-[3px] p-3 text-left transition duration-100 sm:p-3.5 ${
          unlocked ? 'hover:-translate-y-0.5' : 'cursor-not-allowed opacity-60'
        }`}
      >
        <div className="min-w-0 space-y-0.5">
          <div className="flex flex-wrap items-center gap-1.5 text-[11px] font-bold">
            <span
              className="font-pixel text-[10px]"
              style={{ color: worldTheme.accentHex }}
            >
              L{idx + 1}
            </span>
            {cleared && stars > 0 && (
              <span className="inline-flex items-center gap-0.5" aria-label={`${stars} out of 3 stars`}>
                {[1, 2, 3].map((n) => (
                  <Star
                    key={n}
                    className={`h-3 w-3 ${
                      n <= stars ? 'fill-[#ffe600] text-[#ffe600]' : 'text-[#4c2d8a]'
                    }`}
                  />
                ))}
              </span>
            )}
            {cleared && stars === 0 && (
              <span className="flex items-center gap-0.5 text-[#a9ff99]">
                <Check className="h-3 w-3" />
                {t.cleared}
              </span>
            )}
            {!unlocked && (
              <span className="flex items-center gap-0.5 text-[#ff9eb0]">
                <Lock className="h-3 w-3" />
                {t.locked}
              </span>
            )}
          </div>
          <div className="font-body truncate text-sm font-bold text-white">
            {lvl.title}
          </div>
          <div className="font-body line-clamp-1 text-[11px] text-[#e9d5ff]/85">
            {unlocked ? lvl.hint : t.unlockPrevHint}
          </div>
        </div>

        <div
          style={{
            backgroundColor: unlocked ? worldTheme.accentHex : '#0e061e',
            borderColor: unlocked ? worldTheme.accentHex : '#4c2d8a',
            color: unlocked ? '#120822' : '#8b6ec4',
          }}
          className="flex h-10 w-10 shrink-0 items-center justify-center rounded-lg border-2 sm:h-11 sm:w-11"
        >
          {unlocked ? (
            <Play className="h-4 w-4 fill-current" />
          ) : (
            <Lock className="h-4 w-4" />
          )}
        </div>
      </button>
    );
  };

  return (
    <div className="arcade-grid-bg flex h-full w-full flex-col overflow-hidden text-[#f4f0ff]">
      <TopNav screen="LEVEL_SELECT" t={t} onNavigate={onNavigate} />

      <main
        className="mx-auto flex min-h-0 w-full max-w-5xl flex-1 flex-col gap-4 overflow-y-auto pt-4 sm:gap-5 sm:py-6 md:pb-8"
        style={{
          paddingLeft: 'max(14px, env(safe-area-inset-left))',
          paddingRight: 'max(14px, env(safe-area-inset-right))',
          paddingBottom: 'calc(6rem + env(safe-area-inset-bottom, 0px))',
        }}
      >
        {/* Header */}
        <div className="flex flex-wrap items-end justify-between gap-x-4 gap-y-2 border-b-[3px] border-[#4c2d8a] pb-3">
          <div className="min-w-0">
            <h1 className="font-pixel text-base font-bold leading-normal text-[#39ff14] drop-shadow-[3px_3px_0_#ff2e54] sm:text-2xl">
              {t.levelSelectTitle}
            </h1>
            <p className="font-body mt-1 text-xs font-semibold leading-normal text-[#c4b5fd]">
              {t.worldsLabel} · {t.lobbyUnlockHint}
            </p>
          </div>
          <span className="font-pixel shrink-0 text-sm font-bold leading-normal tabular-nums text-[#ff2e54] sm:text-base">
            {profile.unlockedLevels}/{LEVELS.length}
          </span>
        </div>

        {/* Daily Challenge Card */}
        <div
          className={`flex flex-col justify-between gap-3 rounded-2xl border-[3px] p-4 sm:flex-row sm:items-center ${
            dailyAvailable
              ? 'border-[#ffe600] bg-gradient-to-r from-[#241603] via-[#1c0f38] to-[#140829] shadow-[0_0_24px_-8px_rgba(255,230,0,0.55)]'
              : 'border-[#4c2d8a] bg-[#160b2c]/85 opacity-85'
          }`}
        >
          <div className="flex items-start gap-3">
            <div
              className={`flex h-11 w-11 shrink-0 items-center justify-center rounded-xl border-[3px] ${
                dailyAvailable
                  ? 'border-[#ffe600] bg-[#2e1e04] text-[#ffe600]'
                  : 'border-[#4c2d8a] bg-[#0e061e] text-[#8b6ec4]'
              }`}
            >
              <Calendar className="h-5 w-5" />
            </div>
            <div className="min-w-0 space-y-0.5">
              <div className="flex flex-wrap items-center gap-2">
                <span className="font-pixel text-xs font-bold text-[#ffe600]">
                  {t.dailyTitle}
                </span>
                <span className="font-mono text-[11px] font-bold text-[#d8b4fe]">
                  {todayKey}
                </span>
                <span className="inline-flex items-center gap-1 rounded-md border border-[#ffe600]/60 bg-[#2a1d04] px-2 py-0.5 font-mono text-[10px] font-bold text-[#ffe600]">
                  <Award className="h-3 w-3" />
                  {profile.dailyBadges}
                </span>
                <span className="inline-flex items-center gap-1 rounded-md border border-[#ff9900]/60 bg-[#2a1304] px-2 py-0.5 font-mono text-[10px] font-bold text-[#ffb703]">
                  <Flame className="h-3 w-3" />
                  {profile.dailyStreak}
                </span>
              </div>
              <p className="font-body text-xs text-[#e9d5ff]">{t.dailySubtitle}</p>
            </div>
          </div>

          <button
            disabled={!dailyAvailable}
            onClick={onPlayDaily}
            className={`flex min-h-[48px] shrink-0 items-center justify-center gap-2 rounded-xl px-5 py-3.5 text-sm font-extrabold whitespace-nowrap transition ${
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

        {/* 4 Color-Coded World Tabs (20 levels each) */}
        <div className="grid grid-cols-2 gap-2 sm:grid-cols-4 sm:gap-3">
          {WORLD_THEMES.map((w) => {
            const selected = w.id === activeWorld;
            const list = LEVELS.filter((l) => l.worldId === w.id);
            const firstIdx = list[0]?.index ?? w.id * levelsPerWorld;
            const worldCleared = list.filter((l) =>
              profile.clearedLevels.includes(l.index)
            ).length;
            const worldUnlocked = profile.unlockedLevels > firstIdx;

            return (
              <button
                key={w.id}
                onClick={() => setActiveWorld(w.id)}
                style={{
                  borderColor: selected ? w.accentHex : '#4c2d8a',
                  backgroundColor: selected ? w.bg : '#150a2c',
                  boxShadow: selected ? `0 0 18px -6px ${w.accentHex}` : 'none',
                }}
                className="flex min-h-[54px] flex-col items-start justify-center rounded-xl border-[3px] px-3.5 py-3 text-left transition hover:-translate-y-0.5"
              >
                <div className="flex w-full items-center justify-between gap-1">
                  <span
                    className="font-pixel text-[10px] font-bold"
                    style={{ color: w.accentHex }}
                  >
                    W{w.id + 1}
                  </span>
                  <span className="font-mono text-[10px] font-bold tabular-nums text-[#d8b4fe]">
                    {worldUnlocked ? `${worldCleared}/${list.length}` : <Lock className="h-3 w-3" />}
                  </span>
                </div>
                <div className="font-body mt-1 w-full truncate text-xs font-bold text-white sm:text-sm">
                  {w.name}
                </div>
              </button>
            );
          })}
        </div>

        {/* Easy / Medium / Hard Sections for Active World (20 levels) */}
        <div className="space-y-5">
          {DIFFICULTY_TIERS.map((tier) => {
            const tierLevels = worldLevels.slice(tier.start, tier.end);
            if (tierLevels.length === 0) return null;
            const rangeStart = tierLevels[0].index + 1;
            const rangeEnd = tierLevels[tierLevels.length - 1].index + 1;

            return (
              <section key={tier.key} className="space-y-2.5">
                <div className="flex items-center justify-between border-b-2 border-[#321b60] pb-1.5">
                  <div className="flex items-center gap-2">
                    <span
                      className="h-2.5 w-2.5 rounded-xs"
                      style={{ backgroundColor: tier.accent }}
                    />
                    <h2
                      className="font-pixel text-[11px] font-bold"
                      style={{ color: tier.accent }}
                    >
                      {tier.label.toUpperCase()}
                    </h2>
                  </div>
                  <span className="font-mono text-[11px] font-bold tabular-nums text-[#c4b5fd]">
                    L{rangeStart}–L{rangeEnd}
                  </span>
                </div>

                <div className="grid grid-cols-1 gap-2.5 sm:grid-cols-2 lg:grid-cols-3">
                  {tierLevels.map(renderLevelCard)}
                </div>
              </section>
            );
          })}
        </div>
      </main>
    </div>
  );
};
