import React from 'react';
import { Coins, CreditCard, RefreshCw, Check, Lock } from 'lucide-react';
import { TopNav } from './TopNav';
import {
  type BillingPurchase,
  type InAppProduct,
} from '../billing/playBilling';
import type { AppScreenState, PlayerProfile } from '../game/store';
import type { Lang, Translations } from '../i18n/translations';
import { LEVELS } from '../game/levels';

interface WalletLayerProps {
  profile: PlayerProfile;
  products: InAppProduct[];
  history: BillingPurchase[];
  isNativeBridge: boolean;
  notice: string;
  lang: Lang;
  t: Translations;
  onNavigate: (next: AppScreenState) => void;
  onChangeLang: (lang: Lang) => void;
  onBuyProduct: (product: InAppProduct) => void;
  onRestorePurchases: () => void;
}

export const WalletLayer: React.FC<WalletLayerProps> = ({
  profile,
  products,
  history,
  isNativeBridge,
  notice,
  lang,
  t,
  onNavigate,
  onChangeLang,
  onBuyProduct,
  onRestorePurchases,
}) => {
  const walletProducts = products.filter(
    (p) => p.grantsCoins || p.unlocksAllLevels
  );

  const getProductLabel = (p: InAppProduct) => ({
    title: lang === 'hi' ? p.titleHi : lang === 'hinglish' ? p.titleHinglish : p.titleEn,
    desc: lang === 'hi' ? p.descHi : lang === 'hinglish' ? p.descHinglish : p.descEn,
  });

  return (
    <div className="flex h-screen w-screen flex-col overflow-hidden bg-[#10131a] text-[#ece8df]">
      <TopNav
        screen="WALLET"
        lang={lang}
        t={t}
        onNavigate={onNavigate}
        onChangeLang={onChangeLang}
      />

      <main className="mx-auto flex w-full max-w-5xl flex-1 flex-col gap-8 overflow-y-auto px-5 py-8 sm:px-8">
        {/* Balance Header */}
        <div className="flex flex-col justify-between gap-4 border-b border-[#232836] pb-6 sm:flex-row sm:items-end">
          <div className="space-y-1.5">
            <p className="text-xs font-medium text-amber-400">
              {isNativeBridge ? t.billingModeNative : t.billingModeSandbox}
            </p>
            <h1 className="text-2xl font-bold tracking-tight text-[#ece8df] sm:text-3xl">
              {t.walletTitle}
            </h1>
            <p className="max-w-xl text-xs leading-relaxed text-[#9ea5b4]">
              {t.walletSandboxNote}
            </p>
          </div>

          <div className="flex items-center gap-4">
            <div className="rounded-xl border border-[#282e3f] bg-[#161a24] px-5 py-3">
              <div className="text-[11px] text-[#9ea5b4]">{t.walletBalance}</div>
              <div className="mt-0.5 flex items-center gap-2 font-mono text-2xl font-bold tabular-nums text-amber-300">
                <Coins className="h-5 w-5" />
                {profile.coins}
              </div>
            </div>
            <button
              onClick={onRestorePurchases}
              className="flex items-center gap-2 rounded-lg border border-[#323a4f] bg-[#171b26] px-4 py-2.5 text-xs font-medium text-[#d6d9e0] transition hover:border-amber-500/40 whitespace-nowrap"
            >
              <RefreshCw className="h-3.5 w-3.5" />
              {t.walletRestore}
            </button>
          </div>
        </div>

        {notice && (
          <div className="rounded-lg border border-amber-500/35 bg-amber-500/10 px-4 py-2.5 text-xs font-medium text-amber-200">
            {notice}
          </div>
        )}

        {/* In-App Products Grid */}
        <section className="space-y-4">
          <h2 className="text-sm font-semibold text-[#ece8df]">{t.walletPacksTitle}</h2>
          <div className="grid grid-cols-1 gap-4 sm:grid-cols-3">
            {walletProducts.map((p) => {
              const { title, desc } = getProductLabel(p);
              const ownedAllLevels =
                Boolean(p.unlocksAllLevels) && profile.unlockedLevels >= LEVELS.length;

              return (
                <div
                  key={p.productId}
                  className="flex flex-col justify-between gap-5 rounded-xl border border-[#262c3d] bg-[#161a24] p-5"
                >
                  <div className="space-y-2">
                    <div className="flex items-center justify-between">
                      <span className="font-mono text-[11px] text-[#8f96a6]">{p.productId}</span>
                      {p.unlocksAllLevels ? (
                        <Lock className="h-4 w-4 text-amber-400" />
                      ) : (
                        <Coins className="h-4 w-4 text-amber-400" />
                      )}
                    </div>
                    <h3 className="text-base font-semibold text-[#ece8df]">{title}</h3>
                    <p className="text-xs leading-relaxed text-[#9ea5b4]">{desc}</p>
                  </div>

                  {ownedAllLevels ? (
                    <div className="flex items-center justify-center gap-1.5 rounded-lg bg-emerald-500/15 py-2.5 text-xs font-semibold text-emerald-300">
                      <Check className="h-3.5 w-3.5" />
                      {t.unlocked}
                    </div>
                  ) : (
                    <button
                      onClick={() => onBuyProduct(p)}
                      className="flex w-full items-center justify-center gap-2 rounded-lg bg-amber-500 py-2.5 text-xs font-semibold text-[#14171f] transition hover:bg-amber-400"
                    >
                      <CreditCard className="h-3.5 w-3.5" />
                      <span>
                        {t.buyNow} · {p.formattedPrice}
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
          <h2 className="text-sm font-semibold text-[#ece8df]">{t.walletHistoryTitle}</h2>
          <div className="overflow-x-auto rounded-xl border border-[#262c3d] bg-[#161a24]">
            {history.length === 0 ? (
              <div className="px-5 py-8 text-center text-xs text-[#8f96a6]">
                {t.walletNoHistory}
              </div>
            ) : (
              <table className="w-full text-left text-xs">
                <thead className="border-b border-[#232836] text-[#8f96a6]">
                  <tr>
                    <th className="px-4 py-2.5 font-medium">Order ID</th>
                    <th className="px-4 py-2.5 font-medium">Product</th>
                    <th className="px-4 py-2.5 font-medium">Status</th>
                    <th className="px-4 py-2.5 text-right font-medium">Ack</th>
                  </tr>
                </thead>
                <tbody className="divide-y divide-[#1f2432] font-mono tabular-nums text-[#d6d9e0]">
                  {history.map((item) => (
                    <tr key={`${item.orderId}-${item.purchaseTime}`}>
                      <td className="px-4 py-2.5 text-[#9ea5b4]">{item.orderId}</td>
                      <td className="px-4 py-2.5">{item.productId}</td>
                      <td
                        className={`px-4 py-2.5 font-semibold ${
                          item.responseCode === 'OK'
                            ? 'text-emerald-400'
                            : item.responseCode === 'PENDING'
                            ? 'text-amber-300'
                            : 'text-rose-400'
                        }`}
                      >
                        {item.responseCode}
                      </td>
                      <td className="px-4 py-2.5 text-right text-[#9ea5b4]">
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
