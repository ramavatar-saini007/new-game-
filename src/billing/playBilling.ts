// Google Play Billing Library Bridge & Sandbox Adapter
// Connects to window.AndroidPlayBilling (native Kotlin BillingClient) when inside
// an Android WebView/TWA wrapper, and falls back to a local sandbox in browsers.

export type BillingResponseCode = 'OK' | 'USER_CANCELED' | 'PENDING' | 'ERROR';
export type ProductType = 'inapp_non_consumable' | 'inapp_consumable';

export interface InAppProduct {
  productId: string;
  type: ProductType;
  titleHi: string;
  titleHinglish: string;
  titleEn: string;
  descHi: string;
  descHinglish: string;
  descEn: string;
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
    titleHi: '250 कॉइन्स पैक',
    titleHinglish: '250 Coins Pack',
    titleEn: '250 Coins Pack',
    descHi: 'कैरेक्टर अनलॉक करने के लिए छोटे कॉइन पैक।',
    descHinglish: 'Characters unlock karne ke liye starter coin pack.',
    descEn: 'Starter coin bundle for character unlocks.',
    formattedPrice: '₹29',
    priceAmountMicros: 29_000_000,
    currency: 'INR',
    grantsCoins: 250,
  },
  {
    productId: 'coins_pack_large',
    type: 'inapp_consumable',
    titleHi: '750 कॉइन्स पैक',
    titleHinglish: '750 Coins Pack',
    titleEn: '750 Coins Pack',
    descHi: 'सभी प्रीमियम कैरेक्टर्स के लिए सबसे बढ़िया कॉइन बंडल।',
    descHinglish: 'Best value coin bundle sabhi characters ke liye.',
    descEn: 'Best value coin bundle for the full roster.',
    formattedPrice: '₹79',
    priceAmountMicros: 79_000_000,
    currency: 'INR',
    grantsCoins: 750,
  },
  {
    productId: 'char_scout',
    type: 'inapp_non_consumable',
    titleHi: 'फ़ॉरेस्ट स्काउट',
    titleHinglish: 'Forest Scout',
    titleEn: 'Forest Scout',
    descHi: 'सीधे फ़ॉरेस्ट स्काउट कैरेक्टर को अनलॉक करें।',
    descHinglish: 'Direct Forest Scout character unlock karo.',
    descEn: 'Permanently unlock the Forest Scout hero.',
    formattedPrice: '₹49',
    priceAmountMicros: 49_000_000,
    currency: 'INR',
    unlocksCharacterId: 'scout',
  },
  {
    productId: 'char_champion',
    type: 'inapp_non_consumable',
    titleHi: 'गोल्डन चैंपियन',
    titleHinglish: 'Golden Champion',
    titleEn: 'Golden Champion',
    descHi: 'गोल्डन चैंपियन कैरेक्टर स्थायी रूप से अनलॉक करें।',
    descHinglish: 'Golden Champion hamesha ke liye unlock karo.',
    descEn: 'Permanently unlock the Golden Champion hero.',
    formattedPrice: '₹99',
    priceAmountMicros: 99_000_000,
    currency: 'INR',
    unlocksCharacterId: 'champion',
  },
  {
    productId: 'unlock_all_levels',
    type: 'inapp_non_consumable',
    titleHi: 'सभी लेवल अनलॉक',
    titleHinglish: 'Unlock All Levels',
    titleEn: 'Unlock All Levels',
    descHi: 'बिना इंतज़ार के चारों स्तर तुरंत खोलें।',
    descHinglish: 'Bina wait kiye saare 4 levels turant kholo.',
    descEn: 'Instantly unlock all 4 rage-bait stages.',
    formattedPrice: '₹149',
    priceAmountMicros: 149_000_000,
    currency: 'INR',
    unlocksAllLevels: true,
  },
];

const HISTORY_KEY = 'pixel_bait_billing_history_v1';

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

  // Called in native mode directly; in browser sandbox mode the UI shows a confirmation sheet
  // that invokes simulatePurchaseResponse(productId, responseCode).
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
