import React, { useEffect, useState } from 'react';
import { Check, Clock, Coins, CreditCard, Lock, PlayCircle } from 'lucide-react';
import { TopNav } from './TopNav';
import {
  AD_COIN_REWARD,
  AD_COOLDOWN_MS,
  CHARACTERS,
  type AppScreenState,
  type CharacterDef,
  type PlayerProfile,
} from '../game/store';
import type { InAppProduct } from '../billing/playBilling';
import type { Translations } from '../i18n/translations';
import { CharacterPreview } from './CharacterPreview';

interface ShopLayerProps {
  profile: PlayerProfile;
  products: InAppProduct[];
  notice: string;
  t: Translations;
  onNavigate: (next: AppScreenState) => void;
  onSelectCharacter: (id: string) => void;
  onBuyCharacterCoins: (character: CharacterDef) => void;
  onBuyProduct: (product: InAppProduct) => void;
  onEarnAdCoins: () => void;
}

function formatCooldown(ms: number): string {
  const totalSec = Math.max(0, Math.ceil(ms / 1000));
  const mins = Math.floor(totalSec / 60);
  const secs = totalSec % 60;
  return `${mins}:${String(secs).padStart(2, '0')}`;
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
  onEarnAdCoins,
}) => {
  const [adModal, setAdModal] = useState<{ secondsLeft: number } | null>(null);
  const [nowMs, setNowMs] = useState(() => Date.now());

  const cooldownRemainingMs = Math.max(
    0,
    profile.lastAdRewardAt + AD_COOLDOWN_MS - nowMs
  );
  const onCooldown = cooldownRemainingMs > 0;

  useEffect(() => {
    if (!onCooldown) return;
    const id = setInterval(() => setNowMs(Date.now()), 500);
    return () => clearInterval(id);
  }, [onCooldown]);

  useEffect(() => {
    if (!adModal || adModal.secondsLeft <= 0) return;
    const timer = setTimeout(() => {
      setAdModal((prev) => (prev ? { secondsLeft: prev.secondsLeft - 1 } : null));
    }, 1000);
    return () => clearTimeout(timer);
  }, [adModal]);

  const handleOpenAd = () => {
    if (onCooldown) return;
    setAdModal({ secondsLeft: 5 });
  };

  const finishAd = () => {
    if (!adModal || adModal.secondsLeft > 0) return;
    onEarnAdCoins();
    setNowMs(Date.now());
    setAdModal(null);
  };

  return (
    <div className="arcade-grid-bg flex h-full w-full flex-col overflow-hidden text-[#f4f0ff]">
      <TopNav screen="SHOP" t={t} onNavigate={onNavigate} />

      <main className="mx-auto flex w-full max-w-5xl flex-1 flex-col gap-5 overflow-y-auto px-4 pt-5 pb-20 sm:gap-6 sm:px-8 sm:py-8 md:pb-8">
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
            <button
              disabled={onCooldown}
              onClick={handleOpenAd}
              className={`flex items-center gap-2 rounded-xl px-4 py-2.5 text-xs font-bold whitespace-nowrap transition ${
                onCooldown
                  ? 'cursor-not-allowed border-[3px] border-[#3d236e] bg-[#160a2d] text-[#a78bfa]'
                  : 'arcade-btn-green'
              }`}
            >
              {onCooldown ? (
                <>
                  <Clock className="h-4 w-4" />
                  <span className="font-mono tabular-nums">
                    {t.adCooldownLabel} {formatCooldown(cooldownRemainingMs)}
                  </span>
                </>
              ) : (
                <>
                  <PlayCircle className="h-4 w-4" />
                  <span className="font-body">{t.watchAdCoins}</span>
                </>
              )}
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
                      : `${ch.priceCoins} ${t.coins}${iapProduct ? ` · ${iapProduct.formattedPrice}` : ''}`}
                  </p>
                </div>

                {unlocked ? (
                  <button
                    onClick={() => onSelectCharacter(ch.id)}
                    disabled={selected}
                    className={`flex w-full items-center justify-center gap-1.5 rounded-xl py-3 text-xs font-bold transition ${
                      selected
                        ? 'border-[3px] border-[#39ff14] bg-[#0e061e] text-[#39ff14]'
                        : 'arcade-btn-green'
                    }`}
                  >
                    {selected && <Check className="h-4 w-4" />}
                    <span className="font-body">{selected ? t.selected : t.select}</span>
                  </button>
                ) : (
                  <div className="flex flex-col gap-2.5">
                    <button
                      onClick={() => onBuyCharacterCoins(ch)}
                      className="arcade-btn-purple flex w-full items-center justify-center gap-1.5 rounded-xl py-3 text-xs font-bold"
                    >
                      <Coins className="h-4 w-4 text-[#39ff14]" />
                      <span className="font-mono tabular-nums">
                        {ch.priceCoins} {t.buyWithCoins}
                      </span>
                    </button>
                    {iapProduct && (
                      <button
                        onClick={() => onBuyProduct(iapProduct)}
                        className="arcade-btn-red flex w-full items-center justify-center gap-1.5 rounded-xl py-3 text-xs font-extrabold"
                      >
                        <CreditCard className="h-4 w-4" />
                        <span className="font-body">
                          {t.buyNow} · {iapProduct.formattedPrice}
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

      {adModal && (
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-[#090314]/88 p-4 backdrop-blur-sm">
          <div className="arcade-card-neon animate-pop-in w-full max-w-sm space-y-4 rounded-2xl p-6 text-center">
            <div className="mx-auto flex h-14 w-14 items-center justify-center rounded-xl border-[3px] border-[#39ff14] bg-[#0e061e] text-[#39ff14]">
              <PlayCircle className="h-8 w-8" />
            </div>
            <h2 className="font-pixel text-sm font-bold text-[#39ff14] sm:text-base">
              {t.adModalTitle}
            </h2>
            <p className="font-body text-xs font-semibold leading-relaxed text-[#e9d5ff]">
              {t.adModalCoinsDesc}
            </p>
            <div className="font-pixel text-3xl font-bold tabular-nums text-[#ff2e54]">
              {adModal.secondsLeft > 0 ? `${adModal.secondsLeft}s` : `+${AD_COIN_REWARD}`}
            </div>
            <div className="flex gap-2.5 pt-1">
              <button
                onClick={() => setAdModal(null)}
                className="arcade-btn-purple flex-1 rounded-xl py-3 text-xs font-bold"
              >
                <span className="font-body">{t.cancel}</span>
              </button>
              <button
                disabled={adModal.secondsLeft > 0}
                onClick={finishAd}
                className="arcade-btn-green flex-1 rounded-xl py-3 text-xs font-extrabold disabled:opacity-40"
              >
                <span className="font-body">{t.claimReward}</span>
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};
