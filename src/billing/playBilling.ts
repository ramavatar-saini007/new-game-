// Google Play Billing Library Bridge & Sandbox Adapter
// Connects to window.AndroidPlayBilling (native Kotlin BillingClient) when inside
// an Android WebView/TWA wrapper, and falls back to a local sandbox in browsers.

export type BillingResponseCode = 'OK' | 'USER_CANCELED' | 'PENDING' | 'ERROR';
export type ProductType = 'inapp_non_consumable' | 'inapp_consumable';

export interface InAppProduct {
  productId: string;
  type: ProductType;
  title: string;
  desc: string;
  formattedPrice: string;
  priceAmountMicros: number;
  currency: string;
  grantsCoins?: number;
  unlocksCharacterId?: string;
  unlocksAllLevels?: boolean;
}

export interface BillingPurchase {
  orderId: string;
  productId: string;
  purchaseToken: string;
  purchaseTime: number;
  responseCode: BillingResponseCode;
  acknowledged: boolean;
}

interface NativeAndroidPlayBilling {
  queryProductsJson?: () => string;
  launchBillingFlow?: (productId: string) => void;
  restorePurchases?: () => void;
}

declare global {
  interface Window {
    AndroidPlayBilling?: NativeAndroidPlayBilling;
    onPlayBillingUpdated?: (payload: {
      responseCode: BillingResponseCode;
      productId: string;
      purchaseToken?: string;
      orderId?: string;
    }) => void;
  }
}

export const IN_APP_PRODUCTS: InAppProduct[] = [
  {
    productId: 'coins_pack_small',
    type: 'inapp_consumable',
    title: '250 Coins Pack',
    desc: 'Starter coin stash for unlocking a new hero.',
    formattedPrice: '₹29',
    priceAmountMicros: 29_000_000,
    currency: 'INR',
    grantsCoins: 250,
  },
  {
    productId: 'coins_pack_large',
    type: 'inapp_consumable',
    title: '750 Coins Pack',
    desc: 'Best value bundle for the whole squad.',
    formattedPrice: '₹79',
    priceAmountMicros: 79_000_000,
    currency: 'INR',
    grantsCoins: 750,
  },
  {
    productId: 'char_shadow',
    type: 'inapp_non_consumable',
    title: 'Shadow Ninja',
    desc: 'Permanently unlock Shadow Ninja. Still dies to spikes.',
    formattedPrice: '₹39',
    priceAmountMicros: 39_000_000,
    currency: 'INR',
    unlocksCharacterId: 'shadow',
  },
  {
    productId: 'char_scout',
    type: 'inapp_non_consumable',
    title: 'Forest Scout',
    desc: 'Permanently unlock Forest Scout. Fresh green cape included.',
    formattedPrice: '₹79',
    priceAmountMicros: 79_000_000,
    currency: 'INR',
    unlocksCharacterId: 'scout',
  },
  {
    productId: 'char_champion',
    type: 'inapp_non_consumable',
    title: 'Golden Champion',
    desc: 'Permanently unlock Golden Champion. Shiny regrets only.',
    formattedPrice: '₹149',
    priceAmountMicros: 149_000_000,
    currency: 'INR',
    unlocksCharacterId: 'champion',
  },
  {
    productId: 'unlock_all_levels',
    type: 'inapp_non_consumable',
    title: 'Unlock All 20 Levels',
    desc: 'Skip the grind and unlock all 4 worlds right now.',
    formattedPrice: '₹149',
    priceAmountMicros: 149_000_000,
    currency: 'INR',
    unlocksAllLevels: true,
  },
];

const HISTORY_KEY = 'bewafa_floor_billing_history_v1';

export class PlayBillingService {
  private listeners = new Set<(purchase: BillingPurchase) => void>();
  public readonly isNativeBridge: boolean;
  private products: InAppProduct[] = IN_APP_PRODUCTS;

  constructor() {
    this.isNativeBridge = Boolean(
      typeof window !== 'undefined' && window.AndroidPlayBilling?.launchBillingFlow
    );

    if (typeof window !== 'undefined') {
      window.onPlayBillingUpdated = (payload) => {
        const purchase: BillingPurchase = {
          orderId: payload.orderId ?? `GPA.${Date.now()}`,
          productId: payload.productId,
          purchaseToken: payload.purchaseToken ?? `tok_${Math.random().toString(36).slice(2, 12)}`,
          purchaseTime: Date.now(),
          responseCode: payload.responseCode,
          acknowledged: payload.responseCode === 'OK',
        };
        this.recordPurchase(purchase);
        this.listeners.forEach((cb) => cb(purchase));
      };
    }
  }

  onPurchasesUpdated(listener: (purchase: BillingPurchase) => void): () => void {
    this.listeners.add(listener);
    return () => this.listeners.delete(listener);
  }

  queryProductDetails(): InAppProduct[] {
    if (this.isNativeBridge && window.AndroidPlayBilling?.queryProductsJson) {
      try {
        const raw = window.AndroidPlayBilling.queryProductsJson();
        const parsed = JSON.parse(raw) as InAppProduct[];
        if (Array.isArray(parsed) && parsed.length > 0) {
          this.products = parsed;
        }
      } catch {
        // fallback to default catalog
      }
    }
    return this.products;
  }

  getProduct(productId: string): InAppProduct | undefined {
    return this.products.find((p) => p.productId === productId);
  }

  launchNativeFlowIfAvailable(productId: string): boolean {
    if (this.isNativeBridge && window.AndroidPlayBilling?.launchBillingFlow) {
      window.AndroidPlayBilling.launchBillingFlow(productId);
      return true;
    }
    return false;
  }

  handlePurchaseResponse(productId: string, responseCode: BillingResponseCode): BillingPurchase {
    const purchase: BillingPurchase = {
      orderId: `GPA.${Math.floor(1000 + Math.random() * 9000)}-${Date.now().toString().slice(-6)}`,
      productId,
      purchaseToken: `sbx_${Math.random().toString(36).slice(2, 12)}`,
      purchaseTime: Date.now(),
      responseCode,
      acknowledged: responseCode === 'OK',
    };
    this.recordPurchase(purchase);
    this.listeners.forEach((cb) => cb(purchase));
    return purchase;
  }

  getHistory(): BillingPurchase[] {
    try {
      const raw = localStorage.getItem(HISTORY_KEY);
      if (!raw) return [];
      const parsed = JSON.parse(raw) as BillingPurchase[];
      return Array.isArray(parsed) ? parsed : [];
    } catch {
      return [];
    }
  }

  clearHistory(): void {
    try {
      localStorage.removeItem(HISTORY_KEY);
    } catch {
      // ignore
    }
  }

  restoreOwnedNonConsumables(): string[] {
    if (this.isNativeBridge && window.AndroidPlayBilling?.restorePurchases) {
      window.AndroidPlayBilling.restorePurchases();
    }
    const history = this.getHistory();
    const owned = new Set<string>();
    for (const p of history) {
      if (p.responseCode !== 'OK') continue;
      const meta = this.getProduct(p.productId);
      if (meta && meta.type === 'inapp_non_consumable') {
        owned.add(p.productId);
      }
    }
    return Array.from(owned);
  }

  private recordPurchase(purchase: BillingPurchase): void {
    const existing = this.getHistory();
    const next = [purchase, ...existing].slice(0, 20);
    try {
      localStorage.setItem(HISTORY_KEY, JSON.stringify(next));
    } catch {
      // ignore
    }
  }
}

export const playBilling = new PlayBillingService();
