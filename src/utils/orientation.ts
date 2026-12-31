// Official Capacitor Screen Orientation plugin integration
// Locks menus (Lobby, Levels, Shop, Wallet, Profile) to portrait and gameplay to landscape,
// with safe Web Screen Orientation API and fullscreen fallbacks when running in a browser.

import { useEffect } from 'react';
import { ScreenOrientation } from '@capacitor/screen-orientation';

export type OrientationMode = 'portrait' | 'landscape';

interface WebOrientationLockable {
  lock?: (orientation: string) => Promise<void>;
}

type FullscreenDiv = HTMLDivElement & {
  webkitRequestFullscreen?: () => Promise<void> | void;
};

type FullscreenDoc = Document & {
  webkitFullscreenElement?: Element | null;
  webkitExitFullscreen?: () => Promise<void> | void;
};

async function tryLockOrientation(mode: OrientationMode): Promise<boolean> {
  if (typeof window === 'undefined') return false;

  // 1. Primary: Official @capacitor/screen-orientation plugin
  try {
    await ScreenOrientation.lock({ orientation: mode });
    return true;
  } catch {
    // Fall through to standard Web Screen Orientation API on unsupported browsers
  }

  // 2. Fallback: Web Screen Orientation API
  try {
    const orient = window.screen?.orientation as WebOrientationLockable | undefined;
    if (orient?.lock) {
      await orient.lock(mode);
      return true;
    }
  } catch {
    // Unsupported or blocked (e.g. desktop browsers / iOS Safari)
  }

  return false;
}

export async function lockPortraitOrientation(): Promise<void> {
  if (typeof document !== 'undefined') {
    const doc = document as FullscreenDoc;
    try {
      if (doc.fullscreenElement || doc.webkitFullscreenElement) {
        if (doc.exitFullscreen) {
          await doc.exitFullscreen();
        } else if (doc.webkitExitFullscreen) {
          await doc.webkitExitFullscreen();
        }
      }
    } catch {
      // Ignore fullscreen exit errors
    }
  }

  await tryLockOrientation('portrait');
}

export async function lockLandscapeOrientation(
  rootEl?: HTMLDivElement | null
): Promise<boolean> {
  // Attempt fullscreen first so web browsers that require it can lock to landscape
  if (typeof document !== 'undefined' && rootEl) {
    const doc = document as FullscreenDoc;
    const el = rootEl as FullscreenDiv;
    try {
      if (!doc.fullscreenElement && !doc.webkitFullscreenElement) {
        if (el.requestFullscreen) {
          await el.requestFullscreen();
        } else if (el.webkitRequestFullscreen) {
          await el.webkitRequestFullscreen();
        }
      }
    } catch {
      // Fullscreen may be unsupported or declined; still attempt orientation lock below
    }
  }

  return tryLockOrientation('landscape');
}

export async function unlockOrientation(): Promise<void> {
  try {
    await ScreenOrientation.unlock();
  } catch {
    // Ignore if unsupported
  }
}

/**
 * Locks the screen orientation immediately when a screen component mounts.
 */
export function useOrientationLock(mode: OrientationMode): void {
  useEffect(() => {
    if (mode === 'portrait') {
      void lockPortraitOrientation();
    } else {
      void lockLandscapeOrientation();
    }
  }, [mode]);
}
