import React, { useEffect, useState } from 'react';
import { Smartphone } from 'lucide-react';
import type { Translations } from '../i18n/translations';

interface RotatePromptProps {
  t: Translations;
}

export const RotatePrompt: React.FC<RotatePromptProps> = ({ t }) => {
  const [isPortraitMobile, setIsPortraitMobile] = useState(false);
  const [dismissed, setDismissed] = useState(false);

  useEffect(() => {
    const mq = window.matchMedia('(orientation: portrait) and (max-width: 900px)');
    const update = () => {
      setIsPortraitMobile(mq.matches);
      if (!mq.matches) setDismissed(false);
    };
    update();
    mq.addEventListener?.('change', update);
    window.addEventListener('resize', update);
    return () => {
      mq.removeEventListener?.('change', update);
      window.removeEventListener('resize', update);
    };
  }, []);

  if (!isPortraitMobile || dismissed) return null;

  return (
    <div className="fixed inset-0 z-50 flex flex-col items-center justify-center bg-[#090314]/95 px-6 text-center backdrop-blur-sm">
      <div className="arcade-card-neon animate-pop-in flex w-full max-w-xs flex-col items-center gap-5 rounded-2xl p-8">
        <div className="flex h-20 w-20 items-center justify-center rounded-xl border-[3px] border-[#39ff14] bg-[#0e061e] text-[#39ff14]">
          <Smartphone className="h-10 w-10 animate-rotate-phone" />
        </div>
        <div className="space-y-2">
          <h2 className="font-pixel text-sm font-bold leading-relaxed text-[#39ff14]">
            {t.rotateTitle}
          </h2>
          <p className="font-body text-sm leading-relaxed text-[#e9d5ff]">{t.rotateDesc}</p>
        </div>
        <button
          onClick={() => setDismissed(true)}
          className="arcade-btn-purple w-full rounded-xl px-5 py-3 text-xs font-bold"
        >
          <span className="font-body">{t.rotateDismiss}</span>
        </button>
      </div>
    </div>
  );
};
