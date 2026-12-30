export type AppScreenState = 'LOBBY' | 'PROFILE' | 'SHOP' | 'WALLET' | 'LEVEL_SELECT' | 'PLAYING' | 'VICTORY';

export type UnlockMethod = 'free' | 'ad' | 'coins';

export interface CharacterDef {
  id: string;
  nameHi: string;
  nameEn: string;
  bodyColor: string;
  shadowColor: string;
  scarfColor: string;
  bootColor: string;
  eyeColor: string;
  unlockMethod: UnlockMethod;
  priceCoins: number;
  productId?: string;
  lockLabelHi: string;
}

export interface PlayerProfile {
  name: string;
  coins: number;
  unlockedLevels: number; // highest 1-based level count unlocked (1..4)
  clearedLevels: number[];
  unlockedCharacters: string[];
  selectedCharacter: string;
  totalDeaths: number;
  totalClears: number;
}

export const CHARACTERS: CharacterDef[] = [
  {
    id: 'classic',
    nameHi: 'क्लासिक हीरो',
    nameEn: 'Classic Hero',
    bodyColor: '#f2ede2',
    shadowColor: '#c8bfad',
    scarfColor: '#ef4444',
    bootColor: '#262936',
    eyeColor: '#181a24',
    unlockMethod: 'free',
    priceCoins: 0,
    lockLabelHi: 'अनलॉक',
  },
  {
    id: 'shadow',
    nameHi: 'शैडो निंजा',
    nameEn: 'Shadow Ninja',
    bodyColor: '#272c3a',
    shadowColor: '#181c26',
    scarfColor: '#f59e0b',
    bootColor: '#10131a',
    eyeColor: '#fde68a',
    unlockMethod: 'ad',
    priceCoins: 0,
    lockLabelHi: 'विज्ञापन से अनलॉक',
  },
  {
    id: 'scout',
    nameHi: 'फ़ॉरेस्ट स्काउट',
    nameEn: 'Forest Scout',
    bodyColor: '#34d399',
    shadowColor: '#059669',
    scarfColor: '#fef3c7',
    bootColor: '#3f2e21',
    eyeColor: '#0f172a',
    unlockMethod: 'coins',
    priceCoins: 150,
    productId: 'char_scout',
    lockLabelHi: '150 कॉइन्स / ₹49',
  },
  {
    id: 'champion',
    nameHi: 'गोल्डन चैंपियन',
    nameEn: 'Golden Champion',
    bodyColor: '#fbbf24',
    shadowColor: '#d97706',
    scarfColor: '#dc2626',
    bootColor: '#451a03',
    eyeColor: '#1c1917',
    unlockMethod: 'coins',
    priceCoins: 300,
    productId: 'char_champion',
    lockLabelHi: '300 कॉइन्स / ₹99',
  },
];

export const DEFAULT_PROFILE: PlayerProfile = {
  name: 'खिलाड़ी',
  coins: 150,
  unlockedLevels: 1,
  clearedLevels: [],
  unlockedCharacters: ['classic'],
  selectedCharacter: 'classic',
  totalDeaths: 0,
  totalClears: 0,
};

const PROFILE_STORAGE_KEY = 'pixel_bait_profile_v2';

export function loadProfile(): PlayerProfile {
  try {
    const raw = localStorage.getItem(PROFILE_STORAGE_KEY);
    if (!raw) return { ...DEFAULT_PROFILE };
    const parsed = JSON.parse(raw) as Partial<PlayerProfile>;
    return {
      name: typeof parsed.name === 'string' && parsed.name.trim() ? parsed.name : DEFAULT_PROFILE.name,
      coins: typeof parsed.coins === 'number' && parsed.coins >= 0 ? parsed.coins : DEFAULT_PROFILE.coins,
      unlockedLevels:
        typeof parsed.unlockedLevels === 'number'
          ? Math.max(1, Math.min(4, parsed.unlockedLevels))
          : DEFAULT_PROFILE.unlockedLevels,
      clearedLevels: Array.isArray(parsed.clearedLevels) ? parsed.clearedLevels : [],
      unlockedCharacters:
        Array.isArray(parsed.unlockedCharacters) && parsed.unlockedCharacters.length > 0
          ? Array.from(new Set(['classic', ...parsed.unlockedCharacters]))
          : ['classic'],
      selectedCharacter:
        typeof parsed.selectedCharacter === 'string' ? parsed.selectedCharacter : 'classic',
      totalDeaths: typeof parsed.totalDeaths === 'number' ? parsed.totalDeaths : 0,
      totalClears: typeof parsed.totalClears === 'number' ? parsed.totalClears : 0,
    };
  } catch {
    return { ...DEFAULT_PROFILE };
  }
}

export function saveProfile(profile: PlayerProfile): void {
  try {
    localStorage.setItem(PROFILE_STORAGE_KEY, JSON.stringify(profile));
  } catch {
    // ignore storage errors
  }
}

export function getCharacterById(id: string): CharacterDef {
  return CHARACTERS.find((c) => c.id === id) ?? CHARACTERS[0];
}
