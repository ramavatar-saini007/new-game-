import React, { useEffect, useState } from 'react';
import { Smartphone } from 'lucide-react';
import type { Translations } from '../i18n/translations';

interface RotatePromptProps {
  t: Translations;
}

const isPortraitViewport = (): boolean => {
  const vv = window.visualViewport;
  const w = vv?.width ?? window.innerWidth;
  const h = vv?.height ?? window.innerHeight;
  const portraitByRatio = h > w;
  const isCompactDevice = Math.min(w, h) <= 900 || w <= 900;
  return portraitByRatio && isCompactDevice;
};

export const RotatePrompt: React.FC<RotatePromptProps> = ({ t }) => {
  const [isPortraitMobile, setIsPortraitMobile] = useState<boolean>(() =>
    typeof window !== 'undefined' ? isPortraitViewport() : false
  );
  const [dismissed, setDismissed] = useState(false);

  useEffect(() => {
    const mq = window.matchMedia('(orientation: portrait)');
    const update = () => {
      const portrait = isPortraitViewport();
      setIsPortraitMobile(portrait);
      if (!portrait) setDismissed(false);
    };
    const onOrientation = () => {
      update();
      window.requestAnimationFrame(update);
      window.setTimeout(update, 120);
    };

    update();
    mq.addEventListener?.('change', update);
    window.addEventListener('resize', update);
    window.addEventListener('orientationchange', onOrientation);
    window.visualViewport?.addEventListener('resize', update);
    window.visualViewport?.addEventListener('scroll', update);
    return () => {
      mq.removeEventListener?.('change', update);
      window.removeEventListener('resize', update);
      window.removeEventListener('orientationchange', onOrientation);
      window.visualViewport?.removeEventListener('resize', update);
      window.visualViewport?.removeEventListener('scroll', update);
    };
  }, []);

  if (!isPortraitMobile || dismissed) return null;

  return (
    <div
      className="fixed inset-0 z-50 flex flex-col items-center justify-center overflow-y-auto bg-[#090314]/95 text-center backdrop-blur-sm"
      style={{
        paddingTop: 'max(16px, env(safe-area-inset-top))',
        paddingBottom: 'max(16px, env(safe-area-inset-bottom))',
        paddingLeft: 'max(16px, env(safe-area-inset-left))',
        paddingRight: 'max(16px, env(safe-area-inset-right))',
      }}
    >
      <div className="arcade-card-neon animate-pop-in flex w-full max-w-xs flex-col items-center gap-5 rounded-2xl p-6 sm:p-8">
        <div className="flex h-16 w-16 items-center justify-center rounded-xl border-[3px] border-[#39ff14] bg-[#0e061e] text-[#39ff14] sm:h-20 sm:w-20">
          <Smartphone className="h-9 w-9 animate-rotate-phone sm:h-10 sm:w-10" />
        </div>
        <div className="space-y-2">
          <h2 className="font-pixel text-sm font-bold leading-relaxed text-[#39ff14]">
            {t.rotateTitle}
          </h2>
          <p className="font-body text-sm leading-relaxed text-[#e9d5ff]">{t.rotateDesc}</p>
        </div>
        <button
          onClick={() => setDismissed(true)}
          className="arcade-btn-purple w-full rounded-xl px-5 py-3 text-xs font-bold leading-normal"
        >
          <span className="font-body">{t.rotateDismiss}</span>
        </button>
      </div>
    </div>
  );
};
