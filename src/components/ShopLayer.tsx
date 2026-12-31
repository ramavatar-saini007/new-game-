import React from 'react';
import { Check, Coins, CreditCard, Lock } from 'lucide-react';
import { TopNav } from './TopNav';
import {
  CHARACTERS,
  type AppScreenState,
  type CharacterDef,
  type PlayerProfile,
} from '../game/store';
import type { InAppProduct } from '../billing/playBilling';
import type { Translations } from '../i18n/translations';
import { CharacterPreview } from './CharacterPreview';
import { useOrientationLock } from '../utils/orientation';

interface ShopLayerProps {
  profile: PlayerProfile;
  products: InAppProduct[];
  notice: string;
  t: Translations;
  onNavigate: (next: AppScreenState) => void;
  onSelectCharacter: (id: string) => void;
  onBuyCharacterCoins: (character: CharacterDef) => void;
  onBuyProduct: (product: InAppProduct) => void;
}

export const ShopLayer: React.FC<ShopLayerProps> = ({
  profile,
  products,
  notice,
  t,
  onNavigate,
  onSelectCharacter,
  onBuyCharacterCoins,
  onBuyProduct,
}) => {
  useOrientationLock('portrait');
  return (
    <div className="arcade-grid-bg flex h-full w-full flex-col overflow-hidden text-[#f4f0ff]">
      <TopNav screen="SHOP" t={t} onNavigate={onNavigate} />

      <main
        className="mx-auto flex min-h-0 w-full max-w-5xl flex-1 flex-col gap-5 overflow-y-auto pt-4 sm:gap-6 sm:py-8 md:pb-8"
        style={{
          paddingLeft: 'max(14px, env(safe-area-inset-left))',
          paddingRight: 'max(14px, env(safe-area-inset-right))',
          paddingBottom: 'calc(6rem + env(safe-area-inset-bottom, 0px))',
        }}
      >
        <div className="flex flex-col justify-between gap-4 border-b-[3px] border-[#4c2d8a] pb-5 sm:flex-row sm:items-end">
          <div className="min-w-0">
            <h1 className="font-pixel text-xl font-bold text-[#39ff14] drop-shadow-[3px_3px_0_#ff2e54] sm:text-2xl">
              {t.shopTitle}
            </h1>
            <p className="font-body mt-1.5 text-xs font-semibold text-[#c4b5fd]">
              {t.shopSubtitle}
            </p>
          </div>
          <div className="flex flex-wrap items-center gap-2.5">
            <button
              onClick={() => onNavigate('WALLET')}
              className="arcade-btn-purple flex items-center gap-2 rounded-xl px-4 py-2.5 font-mono text-xs font-bold tabular-nums text-[#39ff14]"
            >
              <Coins className="h-4 w-4" />
              <span>{profile.coins}</span>
            </button>
          </div>
        </div>

        {notice && (
          <div className="animate-pop-in rounded-xl border-[3px] border-[#39ff14] bg-[#132917] px-4 py-3 text-xs font-bold text-[#b8ffab]">
            {notice}
          </div>
        )}

        <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-4">
          {CHARACTERS.map((ch) => {
            const unlocked = profile.unlockedCharacters.includes(ch.id);
            const selected = profile.selectedCharacter === ch.id;
            const iapProduct = ch.productId
              ? products.find((p) => p.productId === ch.productId)
              : undefined;
            const playPrice = iapProduct?.formattedPrice;

            return (
              <div
                key={ch.id}
                className={`flex flex-col justify-between gap-4 rounded-2xl p-5 transition ${
                  selected ? 'arcade-card-neon' : unlocked ? 'arcade-card' : 'arcade-card-red'
                }`}
              >
                <div className="flex flex-col items-center text-center">
                  <div className="relative flex h-24 w-24 items-center justify-center rounded-xl border-[3px] border-[#4c2d8a] bg-[#0e061e]">
                    <div className={unlocked ? 'animate-float' : 'opacity-40'}>
                      <CharacterPreview character={ch} size={64} />
                    </div>
                    {!unlocked && (
                      <div className="absolute inset-0 flex items-center justify-center">
                        <Lock className="h-7 w-7 text-[#ff2e54] drop-shadow-[0_0_8px_rgba(255,46,84,0.85)]" />
                      </div>
                    )}
                  </div>
                  <h2 className="font-body mt-3 text-base font-bold text-white">
                    {t.charNames[ch.id] ?? ch.nameEn}
                  </h2>
                  <p className="font-mono mt-0.5 text-xs font-bold tabular-nums text-[#d8b4fe]">
                    {unlocked
                      ? t.unlocked
                      : `${ch.priceCoins} ${t.coins}${playPrice ? ` · ${playPrice}` : ''}`}
                  </p>
                </div>

                {unlocked ? (
                  <button
                    onClick={() => onSelectCharacter(ch.id)}
                    disabled={selected}
                    className={`flex min-h-[48px] w-full items-center justify-center gap-2 rounded-xl px-4 py-3.5 text-sm font-bold transition ${
                      selected
                        ? 'border-[3px] border-[#39ff14] bg-[#0e061e] text-[#39ff14]'
                        : 'arcade-btn-green'
                    }`}
                  >
                    {selected && <Check className="h-4 w-4" />}
                    <span className="font-body">{selected ? t.selected : t.select}</span>
                  </button>
                ) : (
                  <div className="flex flex-col gap-3">
                    <button
                      onClick={() => onBuyCharacterCoins(ch)}
                      className="arcade-btn-purple flex min-h-[48px] w-full items-center justify-center gap-2 rounded-xl px-4 py-3.5 text-sm font-bold"
                    >
                      <Coins className="h-4 w-4 text-[#39ff14]" />
                      <span className="font-mono tabular-nums">
                        {ch.priceCoins} {t.buyWithCoins}
                      </span>
                    </button>
                    {iapProduct && (
                      <button
                        onClick={() => onBuyProduct(iapProduct)}
                        className="arcade-btn-red flex min-h-[48px] w-full items-center justify-center gap-2 rounded-xl px-4 py-3.5 text-sm font-extrabold"
                      >
                        <CreditCard className="h-4 w-4" />
                        <span className="font-body">
                          {playPrice ? `${t.buyNow} · ${playPrice}` : t.buyNow}
                        </span>
                      </button>
                    )}
                  </div>
                )}
              </div>
            );
          })}
        </div>
      </main>
    </div>
  );
};
