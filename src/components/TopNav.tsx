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
    <header
      className="flex shrink-0 flex-wrap items-center justify-between gap-x-3 gap-y-1 border-b-[3px] border-[#4c2d8a] bg-[#14082b]/95 backdrop-blur-sm sm:gap-x-6"
      style={{
        paddingTop: 'max(10px, env(safe-area-inset-top))',
        paddingBottom: '10px',
        paddingLeft: 'max(12px, env(safe-area-inset-left))',
        paddingRight: 'max(12px, env(safe-area-inset-right))',
      }}
    >
      <button
        onClick={() => onNavigate('LOBBY')}
        className="font-pixel min-w-0 shrink rounded-lg px-2 py-1.5 text-left text-xs font-bold leading-normal tracking-tight text-[#39ff14] drop-shadow-[2px_2px_0_#ff2e54] focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-[#39ff14] sm:text-sm"
      >
        {t.brand}
      </button>

      <nav className="hidden min-w-0 items-center gap-3 text-xs font-bold leading-normal text-[#c4b5fd] md:flex lg:gap-5">
        {NAV_ITEMS.map((item) => {
          const active = screen === item.key;
          return (
            <button
              key={item.key}
              onClick={() => onNavigate(item.key)}
              className={`font-body shrink-0 whitespace-nowrap rounded-lg px-2.5 py-2 leading-normal transition-colors ${
                active
                  ? 'text-[#39ff14] underline decoration-[#ff2e54] decoration-[3px] underline-offset-4'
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
