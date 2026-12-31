// Google Play Billing Library Bridge
// Connects to window.AndroidPlayBilling (native Kotlin BillingClient) inside
// an Android WebView/TWA wrapper. No sandbox or hardcoded store prices exist.

export type BillingResponseCode = 'OK' | 'USER_CANCELED' | 'PENDING' | 'ERROR';
export type ProductType = 'inapp_non_consumable' | 'inapp_consumable';

export interface InAppProduct {
  productId: string;
  type: ProductType;
  title: string;
  desc: string;
  formattedPrice?: string;
  priceAmountMicros?: number;
  currency?: string;
  grantsCoins?: number;
  unlocksCharacterId?: string;
  unlocksAllLevels?: boolean;
}

interface NativeProductPricePayload {
  productId: string;
  title?: string;
  desc?: string;
  formattedPrice?: string;
  priceAmountMicros?: number;
  currency?: string;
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
    onPlayBillingProductsUpdated?: (products: NativeProductPricePayload[]) => void;
  }
}

// Catalog metadata only — actual prices must come from Google Play Billing
export const IN_APP_PRODUCTS: InAppProduct[] = [
  {
    productId: 'coins_pack_small',
    type: 'inapp_consumable',
    title: '250 Coins Pack',
    desc: 'Starter coin stash for unlocking a new hero.',
    grantsCoins: 250,
  },
  {
    productId: 'coins_pack_large',
    type: 'inapp_consumable',
    title: '750 Coins Pack',
    desc: 'Best value bundle for the whole squad.',
    grantsCoins: 750,
  },
  {
    productId: 'char_shadow',
    type: 'inapp_non_consumable',
    title: 'Shadow Ninja',
    desc: 'Permanently unlock Shadow Ninja. Still dies to spikes.',
    unlocksCharacterId: 'shadow',
  },
  {
    productId: 'char_scout',
    type: 'inapp_non_consumable',
    title: 'Forest Scout',
    desc: 'Permanently unlock Forest Scout. Fresh green cape included.',
    unlocksCharacterId: 'scout',
  },
  {
    productId: 'char_champion',
    type: 'inapp_non_consumable',
    title: 'Golden Champion',
    desc: 'Permanently unlock Golden Champion. Shiny regrets only.',
    unlocksCharacterId: 'champion',
  },
  {
    productId: 'unlock_all_levels',
    type: 'inapp_non_consumable',
    title: 'Unlock All 80 Levels',
    desc: 'Skip the grind and unlock all 80 levels across all 4 worlds right now.',
    unlocksAllLevels: true,
  },
];

const HISTORY_KEY = 'bewafa_floor_billing_history_v1';

export class PlayBillingService {
  private purchaseListeners = new Set<(purchase: BillingPurchase) => void>();
  private productListeners = new Set<(products: InAppProduct[]) => void>();
  public readonly isNativeBridge: boolean;
  private products: InAppProduct[] = IN_APP_PRODUCTS.map((p) => ({ ...p }));

  constructor() {
    this.isNativeBridge = Boolean(
      typeof window !== 'undefined' && window.AndroidPlayBilling?.launchBillingFlow
    );

    if (typeof window !== 'undefined') {
      // Purchases are ONLY granted when native AndroidPlayBilling invokes this callback
      window.onPlayBillingUpdated = (payload) => {
        if (!window.AndroidPlayBilling?.launchBillingFlow) return;
        const purchase: BillingPurchase = {
          orderId: payload.orderId ?? `GPA.${Date.now()}`,
          productId: payload.productId,
          purchaseToken: payload.purchaseToken ?? '',
          purchaseTime: Date.now(),
          responseCode: payload.responseCode,
          acknowledged: payload.responseCode === 'OK',
        };
        this.recordPurchase(purchase);
        this.purchaseListeners.forEach((cb) => cb(purchase));
      };

      // Allows native Android code to push fresh localized Play prices asynchronously
      window.onPlayBillingProductsUpdated = (nativeProducts) => {
        if (!Array.isArray(nativeProducts)) return;
        this.mergeNativeProducts(nativeProducts);
        this.productListeners.forEach((cb) => cb(this.products));
      };
    }
  }

  onPurchasesUpdated(listener: (purchase: BillingPurchase) => void): () => void {
    this.purchaseListeners.add(listener);
    return () => this.purchaseListeners.delete(listener);
  }

  onProductsUpdated(listener: (products: InAppProduct[]) => void): () => void {
    this.productListeners.add(listener);
    return () => this.productListeners.delete(listener);
  }

  queryProductDetails(): InAppProduct[] {
    if (this.isNativeBridge && window.AndroidPlayBilling?.queryProductsJson) {
      try {
        const raw = window.AndroidPlayBilling.queryProductsJson();
        const parsed = JSON.parse(raw) as NativeProductPricePayload[];
        if (Array.isArray(parsed) && parsed.length > 0) {
          this.mergeNativeProducts(parsed);
        }
      } catch {
        // leave prices unset if Google Play returned invalid data
      }
    }
    return this.products;
  }

  getProduct(productId: string): InAppProduct | undefined {
    return this.products.find((p) => p.productId === productId);
  }

  launchNativeFlow(productId: string): boolean {
    if (this.isNativeBridge && window.AndroidPlayBilling?.launchBillingFlow) {
      window.AndroidPlayBilling.launchBillingFlow(productId);
      return true;
    }
    return false;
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

  private mergeNativeProducts(nativeList: NativeProductPricePayload[]): void {
    const byId = new Map<string, NativeProductPricePayload>();
    for (const np of nativeList) {
      if (np && typeof np.productId === 'string') {
        byId.set(np.productId, np);
      }
    }
    this.products = IN_APP_PRODUCTS.map((base) => {
      const live = byId.get(base.productId);
      if (!live) return { ...base };
      return {
        ...base,
        title: live.title?.trim() || base.title,
        desc: live.desc?.trim() || base.desc,
        formattedPrice: live.formattedPrice,
        priceAmountMicros: live.priceAmountMicros,
        currency: live.currency,
      };
    });
  }

  private recordPurchase(purchase: BillingPurchase): void {
    const existing = this.getHistory();
    const next = [purchase, ...existing].slice(0, 50);
    try {
      localStorage.setItem(HISTORY_KEY, JSON.stringify(next));
    } catch {
      // ignore
    }
  }
}

export const playBilling = new PlayBillingService();
