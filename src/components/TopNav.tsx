import React from 'react';
import type { AppScreenState } from '../game/store';
import type { Lang, Translations } from '../i18n/translations';

interface TopNavProps {
  screen: AppScreenState;
  lang: Lang;
  t: Translations;
  onNavigate: (next: AppScreenState) => void;
  onChangeLang: (lang: Lang) => void;
}

const NAV_ITEMS: Array<{ key: AppScreenState; labelKey: keyof Translations }> = [
  { key: 'LOBBY', labelKey: 'navLobby' },
  { key: 'LEVEL_SELECT', labelKey: 'navLevels' },
  { key: 'SHOP', labelKey: 'navShop' },
  { key: 'WALLET', labelKey: 'navWallet' },
  { key: 'PROFILE', labelKey: 'navProfile' },
];

const LANG_OPTIONS: Array<{ id: Lang; label: string }> = [
  { id: 'hi', label: 'हिंदी' },
  { id: 'hinglish', label: 'Hinglish' },
  { id: 'en', label: 'EN' },
];

export const TopNav: React.FC<TopNavProps> = ({
  screen,
  lang,
  t,
  onNavigate,
  onChangeLang,
}) => {
  return (
    <header className="flex h-14 shrink-0 items-center justify-between gap-4 border-b border-[#232836] bg-[#151822] px-4 sm:gap-8 sm:px-8">
      {/* Zone 1: Brand wordmark */}
      <button
        onClick={() => onNavigate('LOBBY')}
        className="text-base font-bold tracking-tight text-[#ece8df] whitespace-nowrap shrink-0 focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-amber-400 sm:text-lg"
      >
        {t.brand}
      </button>

      {/* Zone 2: Single-line navigation */}
      <nav className="hidden items-center gap-5 text-sm font-medium text-[#9ea5b4] md:flex">
        {NAV_ITEMS.map((item) => {
          const active = screen === item.key;
          return (
            <button
              key={item.key}
              onClick={() => onNavigate(item.key)}
              className={`transition-colors whitespace-nowrap shrink-0 ${
                active
                  ? 'text-[#ece8df] underline decoration-amber-400 decoration-2 underline-offset-8'
                  : 'hover:text-[#ece8df]'
              }`}
            >
              {t[item.labelKey] as string}
            </button>
          );
        })}
      </nav>

      {/* Zone 3: Language Switcher (Hindi / Hinglish / English) */}
      <div
        className="flex shrink-0 items-center gap-0.5 rounded-lg bg-[#1d2230] p-1"
        role="group"
        aria-label="Language"
      >
        {LANG_OPTIONS.map((opt) => (
          <button
            key={opt.id}
            onClick={() => onChangeLang(opt.id)}
            className={`rounded-md px-2.5 py-1 text-xs font-medium transition whitespace-nowrap shrink-0 ${
              lang === opt.id
                ? 'bg-amber-500 text-[#14171f]'
                : 'text-[#a8adb8] hover:text-[#ece8df]'
            }`}
          >
            {opt.label}
          </button>
        ))}
      </div>
    </header>
  );
};
