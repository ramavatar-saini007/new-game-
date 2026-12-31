import React from 'react';
import {
  ArrowRight,
  Award,
  Clock,
  Flame,
  Home,
  RotateCcw,
  Share2,
  Skull,
  Star,
  Trophy,
} from 'lucide-react';
import { retroAudio } from '../game/audio';
import type { Translations } from '../i18n/translations';

interface LevelClearModalProps {
  levelNumber: number;
  levelName: string;
  levelDeaths: number;
  levelElapsedSec: number;
  stars: number;
  taunt: string;
  isDaily?: boolean;
  dailyBadgeEarned?: boolean;
  dailyStreak?: number;
  shareUrl: string;
  t: Translations;
  onNextLevel: () => void;
  onReplay: () => void;
  onHome: () => void;
}

export function formatTime(sec: number): string {
  const safe = Math.max(0, sec);
  const mins = Math.floor(safe / 60);
  const rem = safe % 60;
  const whole = Math.floor(rem);
  const tenths = Math.floor((rem - whole) * 10);
  return `${mins}:${String(whole).padStart(2, '0')}.${tenths}`;
}

export const LevelClearModal: React.FC<LevelClearModalProps> = ({
  levelNumber,
  levelName,
  levelDeaths,
  levelElapsedSec,
  stars,
  taunt,
  isDaily = false,
  dailyBadgeEarned = false,
  dailyStreak = 0,
  shareUrl,
  t,
  onNextLevel,
  onReplay,
  onHome,
}) => {
  const deathLabel = levelDeaths === 1 ? 'DEATH' : 'DEATHS';
  const levelBadge = isDaily ? 'DAILY' : `LEVEL ${String(levelNumber).padStart(2, '0')}`;

  return (
    <div className="fixed inset-0 z-40 flex items-center justify-center overflow-y-auto bg-[#090314]/90 p-3 backdrop-blur-sm sm:p-4">
      <div className="arcade-card-neon animate-pop-in my-auto w-full max-w-md rounded-2xl p-4 text-center sm:p-6">
        <div className="flex items-center justify-center gap-2">
          <Trophy className="h-5 w-5 text-[#39ff14]" />
          <h2 className="font-pixel text-base font-bold text-[#39ff14] drop-shadow-[2px_2px_0_#ff2e54] sm:text-xl">
            {t.levelClearTitle}
          </h2>
        </div>

        {/* 3-Star Rating Display for Regular Levels */}
        {!isDaily && (
          <div
            className="mt-2.5 flex items-center justify-center gap-2"
            aria-label={`${stars} out of 3 stars`}
          >
            {[1, 2, 3].map((n) => (
              <Star
                key={n}
                className={`h-7 w-7 transition sm:h-8 sm:w-8 ${
                  n <= stars
                    ? 'fill-[#ffe600] text-[#ffe600] drop-shadow-[0_0_10px_rgba(255,230,0,0.75)]'
                    : 'text-[#4c2d8a]'
                }`}
              />
            ))}
          </div>
        )}

        {/* Daily Challenge Badge & Streak Reward */}
        {isDaily && (
          <div className="mx-auto mt-2.5 inline-flex items-center gap-3 rounded-lg border-2 border-[#ffe600] bg-[#1e1603] px-3 py-1.5 text-xs font-bold text-[#ffe600]">
            <span className="inline-flex items-center gap-1">
              <Award className="h-4 w-4" />
              <span>{dailyBadgeEarned ? t.dailyRewardEarned : t.dailyWonToday}</span>
            </span>
            <span className="inline-flex items-center gap-1 text-[#ffb703]">
              <Flame className="h-4 w-4" />
              <span>{dailyStreak}</span>
            </span>
          </div>
        )}

        {/* Collectible Share Card */}
        <div className="arcade-grid-bg mt-3.5 overflow-hidden rounded-xl border-[3px] border-[#39ff14] bg-[#0b0419] p-4 text-left shadow-[0_0_24px_-8px_rgba(57,255,20,0.65)]">
          <div className="flex items-center justify-between gap-2 border-b-2 border-[#3b2170] pb-2.5">
            <span className="font-pixel text-xs font-bold text-[#39ff14] drop-shadow-[2px_2px_0_#ff2e54] sm:text-sm">
              {t.brand}
            </span>
            <span className="rounded-md border-2 border-[#ff2e54] bg-[#2a0918] px-2 py-0.5 font-pixel text-[10px] font-bold text-[#ff9eb0]">
              {levelBadge}
            </span>
          </div>

          <p className="mt-2 truncate text-xs font-bold text-[#d8b4fe]">{levelName}</p>

          <div className="mt-3 grid grid-cols-2 gap-2.5">
            <div className="rounded-lg border-2 border-[#ff2e54] bg-[#1a0814] px-3 py-2.5 text-center">
              <div className="flex items-center justify-center gap-1 text-[10px] font-bold text-[#ff9eb0]">
                <Skull className="h-3.5 w-3.5 text-[#ff2e54]" />
                <span>{deathLabel}</span>
              </div>
              <div className="font-pixel mt-1 text-xl font-bold tabular-nums text-white sm:text-2xl">
                {levelDeaths}
              </div>
            </div>

            <div className="rounded-lg border-2 border-[#39ff14] bg-[#0d1e12] px-3 py-2.5 text-center">
              <div className="flex items-center justify-center gap-1 text-[10px] font-bold text-[#a9ff99]">
                <Clock className="h-3.5 w-3.5 text-[#39ff14]" />
                <span>{t.timeLabel.toUpperCase()}</span>
              </div>
              <div className="font-pixel mt-1 text-base font-bold tabular-nums text-white sm:text-lg">
                {formatTime(levelElapsedSec)}
              </div>
            </div>
          </div>

          <p className="mt-3 rounded-lg border-2 border-[#4c2d8a] bg-[#14082b] px-3 py-2 text-center text-xs font-bold italic text-[#ffe600]">
            &ldquo;{taunt}&rdquo;
          </p>

          <a
            href={shareUrl}
            target="_blank"
            rel="noopener noreferrer"
            onClick={() => retroAudio.click()}
            className="mt-3 flex w-full items-center justify-center gap-2 rounded-lg border-[3px] border-[#25d366] bg-[#123d23] px-4 py-2.5 text-xs font-extrabold text-[#8cffb4] shadow-[0_3px_0_#0a2414] transition hover:-translate-y-0.5 hover:bg-[#1a5631] active:translate-y-0.5"
          >
            <Share2 className="h-4 w-4" />
            <span>{t.shareWhatsApp}</span>
          </a>
        </div>

        {/* Navigation Actions */}
        <div className="mt-4 flex flex-col gap-2.5">
          {!isDaily && (
            <button
              onClick={onNextLevel}
              className="arcade-btn-green flex w-full items-center justify-center gap-2 rounded-xl px-6 py-3 text-sm font-extrabold whitespace-nowrap"
            >
              <span className="font-pixel text-xs sm:text-sm">{t.nextLevel}</span>
              <ArrowRight className="h-5 w-5" />
            </button>
          )}

          <div className={isDaily ? 'grid grid-cols-1 gap-2.5' : 'grid grid-cols-2 gap-2.5'}>
            {!isDaily && (
              <button
                onClick={onReplay}
                className="arcade-btn-purple flex items-center justify-center gap-2 rounded-xl px-4 py-2.5 text-xs font-bold whitespace-nowrap"
              >
                <RotateCcw className="h-4 w-4 text-[#39ff14]" />
                <span>{t.replayLevel}</span>
              </button>
            )}
            <button
              onClick={onHome}
              className="arcade-btn-red flex items-center justify-center gap-2 rounded-xl px-4 py-2.5 text-xs font-bold whitespace-nowrap"
            >
              <Home className="h-4 w-4" />
              <span>{t.homeBtn}</span>
            </button>
          </div>
        </div>
      </div>
    </div>
  );
};
