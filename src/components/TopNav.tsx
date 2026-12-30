import React from 'react';
import type { AppScreenState } from '../game/store';
import type { Translations } from '../i18n/translations';

interface TopNavProps {
  screen: AppScreenState;
  t: Translations;
  onNavigate: (next: AppScreenState) => void;
}

const NAV_ITEMS: Array<{ key: AppScreenState; labelKey: keyof Translations }> = [
  { key: 'LOBBY', labelKey: 'navLobby' },
  { key: 'LEVEL_SELECT', labelKey: 'navLevels' },
  { key: 'SHOP', labelKey: 'navShop' },
  { key: 'WALLET', labelKey: 'navWallet' },
  { key: 'PROFILE', labelKey: 'navProfile' },
];

export const TopNav: React.FC<TopNavProps> = ({ screen, t, onNavigate }) => {
  return (
    <header className="flex h-15 shrink-0 items-center justify-between gap-4 border-b-[3px] border-[#4c2d8a] bg-[#14082b]/95 px-4 backdrop-blur-sm sm:gap-8 sm:px-6">
      <button
        onClick={() => onNavigate('LOBBY')}
        className="font-pixel shrink-0 whitespace-nowrap text-xs font-bold tracking-tight text-[#39ff14] drop-shadow-[2px_2px_0_#ff2e54] focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-[#39ff14] sm:text-sm"
      >
        {t.brand}
      </button>

      <nav className="hidden items-center gap-6 text-xs font-bold text-[#c4b5fd] md:flex">
        {NAV_ITEMS.map((item) => {
          const active = screen === item.key;
          return (
            <button
              key={item.key}
              onClick={() => onNavigate(item.key)}
              className={`font-body shrink-0 whitespace-nowrap transition-colors ${
                active
                  ? 'text-[#39ff14] underline decoration-[#ff2e54] decoration-[3px] underline-offset-8'
                  : 'hover:text-white'
              }`}
            >
              {t[item.labelKey] as string}
            </button>
          );
        })}
      </nav>
    </header>
  );
};
