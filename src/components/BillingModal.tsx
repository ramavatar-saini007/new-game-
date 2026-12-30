import React from 'react';
import { CreditCard, X } from 'lucide-react';
import type { BillingResponseCode, InAppProduct } from '../billing/playBilling';
import type { Translations } from '../i18n/translations';

interface BillingModalProps {
  product: InAppProduct | null;
  t: Translations;
  onRespond: (code: BillingResponseCode) => void;
  onClose: () => void;
}

export const BillingModal: React.FC<BillingModalProps> = ({
  product,
  t,
  onRespond,
  onClose,
}) => {
  if (!product) return null;

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-[#090314]/88 p-4 backdrop-blur-sm">
      <div className="arcade-card-neon animate-pop-in w-full max-w-md rounded-2xl p-6 shadow-2xl">
        <div className="flex items-start justify-between gap-4">
          <div className="flex items-center gap-3">
            <div className="flex h-10 w-10 items-center justify-center rounded-xl border-[3px] border-[#39ff14] bg-[#0e061e] text-[#39ff14]">
              <CreditCard className="h-5 w-5" />
            </div>
            <div>
              <h2 className="font-body text-sm font-bold text-white">{t.billingConfirmTitle}</h2>
              <p className="font-mono text-[11px] text-[#c4b5fd]">{product.productId}</p>
            </div>
          </div>
          <button
            onClick={onClose}
            className="rounded-lg border-2 border-[#4c2d8a] p-1 text-[#d8b4fe] transition hover:border-[#ff2e54] hover:text-white"
            aria-label="Close"
          >
            <X className="h-4 w-4" />
          </button>
        </div>

        <div className="mt-5 flex items-center justify-between gap-3 rounded-xl border-[3px] border-[#4c2d8a] bg-[#0e061e] px-4 py-3.5">
          <div className="min-w-0">
            <div className="font-body truncate text-sm font-bold text-white">{product.title}</div>
            <div className="font-body mt-0.5 text-xs text-[#d8b4fe]">{product.desc}</div>
          </div>
          <div className="font-pixel shrink-0 text-sm font-bold tabular-nums text-[#39ff14]">
            {product.formattedPrice}
          </div>
        </div>

        <p className="font-body mt-4 text-xs leading-relaxed text-[#d8b4fe]">
          {t.billingConfirmDesc}
        </p>

        <div className="mt-5 grid grid-cols-1 gap-2.5 sm:grid-cols-2">
          <button
            onClick={() => onRespond('OK')}
            className="arcade-btn-green rounded-xl px-4 py-3 text-xs font-extrabold"
          >
            <span className="font-body">{t.billingPay} (OK)</span>
          </button>
          <button
            onClick={() => onRespond('USER_CANCELED')}
            className="arcade-btn-purple rounded-xl px-4 py-3 text-xs font-bold"
          >
            <span className="font-body">{t.billingCancel}</span>
          </button>
          <button
            onClick={() => onRespond('PENDING')}
            className="rounded-xl border-[3px] border-[#4c2d8a] bg-[#14082b] px-4 py-2.5 text-xs font-bold text-amber-300 transition hover:border-amber-300"
          >
            Test Pending
          </button>
          <button
            onClick={() => onRespond('ERROR')}
            className="arcade-btn-red rounded-xl px-4 py-2.5 text-xs font-bold"
          >
            Test Error
          </button>
        </div>
      </div>
    </div>
  );
};
