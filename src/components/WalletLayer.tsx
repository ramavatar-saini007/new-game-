import React from 'react';
import { Check, Coins, CreditCard, Lock, RefreshCw } from 'lucide-react';
import { TopNav } from './TopNav';
import {
  type BillingPurchase,
  type InAppProduct,
} from '../billing/playBilling';
import type { AppScreenState, PlayerProfile } from '../game/store';
import type { Translations } from '../i18n/translations';
import { LEVELS } from '../game/levels';
import { useOrientationLock } from '../utils/orientation';

interface WalletLayerProps {
  profile: PlayerProfile;
  products: InAppProduct[];
  history: BillingPurchase[];
  isNativeBridge: boolean;
  notice: string;
  t: Translations;
  onNavigate: (next: AppScreenState) => void;
  onBuyProduct: (product: InAppProduct) => void;
  onRestorePurchases: () => void;
}

export const WalletLayer: React.FC<WalletLayerProps> = ({
  profile,
  products,
  history,
  isNativeBridge,
  notice,
  t,
  onNavigate,
  onBuyProduct,
  onRestorePurchases,
}) => {
  useOrientationLock('portrait');
  const walletProducts = products.filter(
    (p) => p.grantsCoins || p.unlocksAllLevels
  );

  return (
    <div className="arcade-grid-bg flex h-full w-full flex-col overflow-hidden text-[#f4f0ff]">
      <TopNav screen="WALLET" t={t} onNavigate={onNavigate} />

      <main
        className="mx-auto flex min-h-0 w-full max-w-5xl flex-1 flex-col gap-5 overflow-y-auto pt-4 sm:gap-8 sm:py-8 md:pb-8"
        style={{
          paddingLeft: 'max(14px, env(safe-area-inset-left))',
          paddingRight: 'max(14px, env(safe-area-inset-right))',
          paddingBottom: 'calc(6rem + env(safe-area-inset-bottom, 0px))',
        }}
      >
        {/* Balance Header */}
        <div className="flex flex-col justify-between gap-4 border-b-[3px] border-[#4c2d8a] pb-6 sm:flex-row sm:items-end">
          <div className="min-w-0 space-y-1.5">
            {isNativeBridge && (
              <p className="font-body text-xs font-bold text-[#39ff14]">
                {t.billingModeNative}
              </p>
            )}
            <h1 className="font-pixel text-xl font-bold text-[#39ff14] drop-shadow-[3px_3px_0_#ff2e54] sm:text-2xl">
              {t.walletTitle}
            </h1>
            <p className="font-body max-w-xl text-xs font-semibold leading-relaxed text-[#d8b4fe]">
              {isNativeBridge ? t.coinEarnRule : t.billingAndroidNote}
            </p>
          </div>

          <div className="flex flex-wrap items-center gap-3">
            <div className="arcade-card-neon rounded-xl px-5 py-3">
              <div className="font-body text-[11px] font-bold text-[#a9ff99]">
                {t.walletBalance}
              </div>
              <div className="font-pixel mt-1 flex items-center gap-2 text-lg font-bold tabular-nums text-[#39ff14]">
                <Coins className="h-5 w-5" />
                <span>{profile.coins}</span>
              </div>
            </div>
            <button
              onClick={onRestorePurchases}
              className="arcade-btn-purple flex min-h-[48px] items-center gap-2 rounded-xl px-5 py-3.5 text-sm font-bold whitespace-nowrap"
            >
              <RefreshCw className="h-4 w-4 text-[#39ff14]" />
              <span className="font-body">{t.walletRestore}</span>
            </button>
          </div>
        </div>

        {notice && (
          <div className="animate-pop-in rounded-xl border-[3px] border-[#39ff14] bg-[#132917] px-4 py-3 text-xs font-bold text-[#b8ffab]">
            {notice}
          </div>
        )}

        {/* In-App Products Grid */}
        <section className="space-y-4">
          <h2 className="font-body text-sm font-bold text-white">{t.walletPacksTitle}</h2>
          <div className="grid grid-cols-1 gap-4 sm:grid-cols-3">
            {walletProducts.map((p) => {
              const ownedAllLevels =
                Boolean(p.unlocksAllLevels) && profile.unlockedLevels >= LEVELS.length;

              return (
                <div
                  key={p.productId}
                  className={`${
                    p.unlocksAllLevels ? 'arcade-card-red' : 'arcade-card'
                  } flex flex-col justify-between gap-5 rounded-2xl p-5`}
                >
                  <div className="space-y-2">
                    <div className="flex items-center justify-between gap-2">
                      <span className="truncate font-mono text-[11px] font-bold text-[#c4b5fd]">
                        {p.productId}
                      </span>
                      {p.unlocksAllLevels ? (
                        <Lock className="h-5 w-5 shrink-0 text-[#ff2e54]" />
                      ) : (
                        <Coins className="h-5 w-5 shrink-0 text-[#39ff14]" />
                      )}
                    </div>
                    <h3 className="font-body text-base font-bold text-white">{p.title}</h3>
                    <p className="font-body text-xs leading-relaxed text-[#d8b4fe]">{p.desc}</p>
                  </div>

                  {ownedAllLevels ? (
                    <div className="flex items-center justify-center gap-1.5 rounded-xl border-[3px] border-[#39ff14] bg-[#0e061e] py-3 text-xs font-bold text-[#39ff14]">
                      <Check className="h-4 w-4" />
                      <span className="font-body">{t.unlocked}</span>
                    </div>
                  ) : (
                    <button
                      onClick={() => onBuyProduct(p)}
                      className={`${
                        p.unlocksAllLevels ? 'arcade-btn-red' : 'arcade-btn-green'
                      } flex min-h-[48px] w-full items-center justify-center gap-2 rounded-xl px-4 py-3.5 text-sm font-extrabold`}
                    >
                      <CreditCard className="h-4 w-4" />
                      <span className="font-body">
                        {p.formattedPrice ? `${t.buyNow} · ${p.formattedPrice}` : t.buyNow}
                      </span>
                    </button>
                  )}
                </div>
              );
            })}
          </div>
        </section>

        {/* Transaction History */}
        <section className="space-y-3">
          <h2 className="font-body text-sm font-bold text-white">{t.walletHistoryTitle}</h2>
          <div className="arcade-card overflow-x-auto rounded-2xl">
            {history.length === 0 ? (
              <div className="font-body px-5 py-8 text-center text-xs font-semibold text-[#c4b5fd]">
                {t.walletNoHistory}
              </div>
            ) : (
              <table className="w-full min-w-[420px] text-left text-xs">
                <thead className="border-b-[3px] border-[#4c2d8a] text-[#c4b5fd]">
                  <tr>
                    <th className="px-4 py-3 font-bold">Order ID</th>
                    <th className="px-4 py-3 font-bold">Product</th>
                    <th className="px-4 py-3 font-bold">Status</th>
                    <th className="px-4 py-3 text-right font-bold">Ack</th>
                  </tr>
                </thead>
                <tbody className="divide-y-2 divide-[#2d1757] font-mono tabular-nums text-[#f4f0ff]">
                  {history.map((item) => (
                    <tr key={`${item.orderId}-${item.purchaseTime}`}>
                      <td className="px-4 py-3 text-[#d8b4fe]">{item.orderId}</td>
                      <td className="px-4 py-3">{item.productId}</td>
                      <td
                        className={`px-4 py-3 font-bold ${
                          item.responseCode === 'OK'
                            ? 'text-[#39ff14]'
                            : item.responseCode === 'PENDING'
                            ? 'text-amber-300'
                            : 'text-[#ff2e54]'
                        }`}
                      >
                        {item.responseCode}
                      </td>
                      <td className="px-4 py-3 text-right text-[#d8b4fe]">
                        {item.acknowledged ? 'ACK' : '—'}
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            )}
          </div>
        </section>
      </main>
    </div>
  );
};
