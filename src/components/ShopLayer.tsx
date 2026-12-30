import React, { useEffect, useState } from 'react';
import { Check, Coins, CreditCard, Lock, PlayCircle } from 'lucide-react';
import { TopNav } from './TopNav';
import { CHARACTERS, type AppScreenState, type CharacterDef, type PlayerProfile } from '../game/store';
import type { InAppProduct } from '../billing/playBilling';
import type { Lang, Translations } from '../i18n/translations';
import { CharacterPreview } from './CharacterPreview';

interface ShopLayerProps {
  profile: PlayerProfile;
  products: InAppProduct[];
  notice: string;
  lang: Lang;
  t: Translations;
  onNavigate: (next: AppScreenState) => void;
  onChangeLang: (lang: Lang) => void;
  onSelectCharacter: (id: string) => void;
  onBuyCharacterCoins: (character: CharacterDef) => void;
  onBuyProduct: (product: InAppProduct) => void;
  onUnlockByAd: (characterId: string) => void;
  onEarnAdCoins: () => void;
}

export const ShopLayer: React.FC<ShopLayerProps> = ({
  profile,
  products,
  notice,
  lang,
  t,
  onNavigate,
  onChangeLang,
  onSelectCharacter,
  onBuyCharacterCoins,
  onBuyProduct,
  onUnlockByAd,
  onEarnAdCoins,
}) => {
  const [adModal, setAdModal] = useState<{
    mode: 'unlock' | 'coins';
    character?: CharacterDef;
    secondsLeft: number;
  } | null>(null);

  useEffect(() => {
    if (!adModal || adModal.secondsLeft <= 0) return;
    const timer = setTimeout(() => {
      setAdModal((prev) => (prev ? { ...prev, secondsLeft: prev.secondsLeft - 1 } : null));
    }, 1000);
    return () => clearTimeout(timer);
  }, [adModal]);

  const finishAd = () => {
    if (!adModal) return;
    if (adModal.mode === 'unlock' && adModal.character) {
      onUnlockByAd(adModal.character.id);
    } else {
      onEarnAdCoins();
    }
    setAdModal(null);
  };

  return (
    <div className="flex h-screen w-screen flex-col overflow-hidden bg-[#10131a] text-[#ece8df]">
      <TopNav
        screen="SHOP"
        lang={lang}
        t={t}
        onNavigate={onNavigate}
        onChangeLang={onChangeLang}
      />

      <main className="mx-auto flex w-full max-w-5xl flex-1 flex-col gap-6 overflow-y-auto px-5 py-8 sm:px-8">
        <div className="flex flex-col justify-between gap-4 border-b border-[#232836] pb-5 sm:flex-row sm:items-end">
          <div>
            <h1 className="text-2xl font-bold tracking-tight text-[#ece8df] sm:text-3xl">
              {t.shopTitle}
            </h1>
            <p className="mt-1 text-xs text-[#9ea5b4]">{t.shopSubtitle}</p>
          </div>
          <div className="flex items-center gap-3">
            <button
              onClick={() => onNavigate('WALLET')}
              className="flex items-center gap-1.5 rounded-lg border border-[#2d3345] bg-[#161a24] px-3.5 py-2 font-mono text-xs font-semibold tabular-nums text-amber-300 transition hover:border-amber-500/40"
            >
              <Coins className="h-4 w-4" />
              {profile.coins}
            </button>
            <button
              onClick={() => setAdModal({ mode: 'coins', secondsLeft: 3 })}
              className="flex items-center gap-1.5 rounded-lg border border-amber-500/40 bg-amber-500/10 px-3.5 py-2 text-xs font-medium text-amber-300 transition hover:bg-amber-500/20 whitespace-nowrap"
            >
              <PlayCircle className="h-4 w-4" />
              {t.watchAdCoins}
            </button>
          </div>
        </div>

        {notice && (
          <div className="rounded-lg border border-amber-500/35 bg-amber-500/10 px-4 py-2.5 text-xs font-medium text-amber-200">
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
                className={`flex flex-col justify-between gap-4 rounded-xl border p-5 transition ${
                  selected
                    ? 'border-amber-400 bg-[#1a1f2c]'
                    : 'border-[#262c3d] bg-[#161a24]'
                }`}
              >
                <div className="flex flex-col items-center text-center">
                  <div className="relative flex h-24 w-24 items-center justify-center rounded-xl border border-[#2d3345] bg-[#10131a]">
                    <div className={unlocked ? '' : 'opacity-45'}>
                      <CharacterPreview character={ch} size={62} />
                    </div>
                    {!unlocked && (
                      <div className="absolute inset-0 flex items-center justify-center">
                        <Lock className="h-6 w-6 text-amber-300" />
                      </div>
                    )}
                  </div>
                  <h2 className="mt-3 text-sm font-semibold text-[#ece8df]">
                    {t.charNames[ch.id] ?? ch.nameEn}
                  </h2>
                  <p className="mt-0.5 text-xs text-[#9ea5b4]">
                    {unlocked ? t.unlocked : ch.unlockMethod === 'ad' ? t.watchAdUnlock : `${ch.priceCoins} ${t.coins}${iapProduct ? ` / ${iapProduct.formattedPrice}` : ''}`}
                  </p>
                </div>

                {unlocked ? (
                  <button
                    onClick={() => onSelectCharacter(ch.id)}
                    disabled={selected}
                    className={`flex w-full items-center justify-center gap-1.5 rounded-lg py-2 text-xs font-semibold transition ${
                      selected
                        ? 'bg-emerald-500/20 text-emerald-300'
                        : 'bg-[#252b3b] text-[#ece8df] hover:bg-[#323a4f]'
                    }`}
                  >
                    {selected && <Check className="h-3.5 w-3.5" />}
                    {selected ? t.selected : t.select}
                  </button>
                ) : ch.unlockMethod === 'ad' ? (
                  <button
                    onClick={() => setAdModal({ mode: 'unlock', character: ch, secondsLeft: 3 })}
                    className="flex w-full items-center justify-center gap-1.5 rounded-lg bg-amber-500 py-2 text-xs font-semibold text-[#14171f] transition hover:bg-amber-400"
                  >
                    <PlayCircle className="h-3.5 w-3.5" />
                    {t.watchAdUnlock}
                  </button>
                ) : (
                  <div className="flex flex-col gap-2">
                    <button
                      onClick={() => onBuyCharacterCoins(ch)}
                      className="flex w-full items-center justify-center gap-1.5 rounded-lg bg-[#252b3b] py-2 text-xs font-semibold text-[#ece8df] transition hover:bg-[#323a4f]"
                    >
                      <Coins className="h-3.5 w-3.5 text-amber-300" />
                      {ch.priceCoins} {t.buyWithCoins}
                    </button>
                    {iapProduct && (
                      <button
                        onClick={() => onBuyProduct(iapProduct)}
                        className="flex w-full items-center justify-center gap-1.5 rounded-lg bg-amber-500 py-2 text-xs font-semibold text-[#14171f] transition hover:bg-amber-400"
                      >
                        <CreditCard className="h-3.5 w-3.5" />
                        {t.buyNow} · {iapProduct.formattedPrice}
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
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/80 p-4 backdrop-blur-xs">
          <div className="w-full max-w-sm space-y-4 rounded-xl border border-[#323a4f] bg-[#161a24] p-6 text-center">
            <PlayCircle className="mx-auto h-10 w-10 text-amber-400" />
            <h2 className="text-base font-semibold text-[#ece8df]">{t.adModalTitle}</h2>
            <p className="text-xs text-[#9ea5b4]">
              {adModal.mode === 'unlock' ? t.adModalUnlockDesc : t.adModalCoinsDesc}
            </p>
            <div className="font-mono text-3xl font-bold tabular-nums text-amber-300">
              {adModal.secondsLeft > 0 ? `${adModal.secondsLeft}s` : t.adReady}
            </div>
            <div className="flex gap-2">
              <button
                onClick={() => setAdModal(null)}
                className="flex-1 rounded-lg border border-[#323a4f] py-2 text-xs font-medium text-[#c6cad4] hover:bg-[#232836]"
              >
                {t.cancel}
              </button>
              <button
                disabled={adModal.secondsLeft > 0}
                onClick={finishAd}
                className="flex-1 rounded-lg bg-amber-500 py-2 text-xs font-semibold text-[#14171f] transition hover:bg-amber-400 disabled:opacity-40"
              >
                {t.claimReward}
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};
