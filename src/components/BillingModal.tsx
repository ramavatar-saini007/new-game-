import React from 'react';
import { CreditCard, X } from 'lucide-react';
import type { BillingResponseCode, InAppProduct } from '../billing/playBilling';
import type { Lang, Translations } from '../i18n/translations';

interface BillingModalProps {
  product: InAppProduct | null;
  lang: Lang;
  t: Translations;
  onRespond: (code: BillingResponseCode) => void;
  onClose: () => void;
}

export const BillingModal: React.FC<BillingModalProps> = ({
  product,
  lang,
  t,
  onRespond,
  onClose,
}) => {
  if (!product) return null;

  const title =
    lang === 'hi' ? product.titleHi : lang === 'hinglish' ? product.titleHinglish : product.titleEn;
  const desc =
    lang === 'hi' ? product.descHi : lang === 'hinglish' ? product.descHinglish : product.descEn;

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/75 p-4 backdrop-blur-xs">
      <div className="w-full max-w-md rounded-xl border border-[#2d3345] bg-[#161a24] p-6 shadow-2xl">
        <div className="flex items-start justify-between gap-4">
          <div className="flex items-center gap-2.5">
            <div className="flex h-9 w-9 items-center justify-center rounded-lg bg-amber-500/15 text-amber-400">
              <CreditCard className="h-4 w-4" />
            </div>
            <div>
              <h2 className="text-sm font-semibold text-[#ece8df]">{t.billingConfirmTitle}</h2>
              <p className="font-mono text-[11px] text-[#8f96a6]">{product.productId}</p>
            </div>
          </div>
          <button
            onClick={onClose}
            className="rounded p-1 text-[#8f96a6] transition hover:bg-[#232836] hover:text-[#ece8df]"
          >
            <X className="h-4 w-4" />
          </button>
        </div>

        <div className="mt-5 flex items-baseline justify-between rounded-lg border border-[#262c3d] bg-[#10131a] px-4 py-3">
          <div>
            <div className="text-sm font-semibold text-[#ece8df]">{title}</div>
            <div className="mt-0.5 text-xs text-[#9ea5b4]">{desc}</div>
          </div>
          <div className="ml-4 font-mono text-lg font-bold tabular-nums text-amber-300">
            {product.formattedPrice}
          </div>
        </div>

        <p className="mt-4 text-xs leading-relaxed text-[#9ea5b4]">{t.billingConfirmDesc}</p>

        <div className="mt-5 grid grid-cols-1 gap-2 sm:grid-cols-2">
          <button
            onClick={() => onRespond('OK')}
            className="rounded-lg bg-amber-500 px-4 py-2.5 text-xs font-semibold text-[#14171f] transition hover:bg-amber-400"
          >
            {t.billingPay} (OK)
          </button>
          <button
            onClick={() => onRespond('USER_CANCELED')}
            className="rounded-lg border border-[#323a4f] bg-[#1c2130] px-4 py-2.5 text-xs font-medium text-[#d6d9e0] transition hover:bg-[#252b3b]"
          >
            {t.billingCancel}
          </button>
          <button
            onClick={() => onRespond('PENDING')}
            className="rounded-lg border border-[#2d3345] bg-[#151822] px-4 py-2 text-xs font-medium text-[#a8adb8] transition hover:border-amber-500/40 hover:text-amber-200"
          >
            Test Pending
          </button>
          <button
            onClick={() => onRespond('ERROR')}
            className="rounded-lg border border-[#2d3345] bg-[#151822] px-4 py-2 text-xs font-medium text-[#a8adb8] transition hover:border-rose-500/40 hover:text-rose-300"
          >
            Test Error
          </button>
        </div>
      </div>
    </div>
  );
};
