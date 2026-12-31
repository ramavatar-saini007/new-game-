export type AppScreenState = 'LOBBY' | 'PROFILE' | 'SHOP' | 'WALLET' | 'LEVEL_SELECT' | 'PLAYING' | 'VICTORY';

export type UnlockMethod = 'free' | 'coins';

export const TOTAL_LEVELS = 80;

export function getTodayDateKey(): string {
  const now = new Date();
  const y = now.getFullYear();
  const m = String(now.getMonth() + 1).padStart(2, '0');
  const d = String(now.getDate()).padStart(2, '0');
  return `${y}-${m}-${d}`;
}

export function getYesterdayDateKey(): string {
  const now = new Date();
  now.setDate(now.getDate() - 1);
  const y = now.getFullYear();
  const m = String(now.getMonth() + 1).padStart(2, '0');
  const d = String(now.getDate()).padStart(2, '0');
  return `${y}-${m}-${d}`;
}

export function computeLevelStars(deaths: number, elapsedSec: number): 1 | 2 | 3 {
  if (deaths === 0 && elapsedSec <= 25) return 3;
  if (deaths <= 3 && elapsedSec <= 45) return 2;
  return 1;
}

export interface CharacterDef {
  id: string;
  nameEn: string;
  bodyColor: string;
  shadowColor: string;
  scarfColor: string;
  bootColor: string;
  eyeColor: string;
  unlockMethod: UnlockMethod;
  priceCoins: number;
  productId?: string;
}

export interface PlayerProfile {
  name: string;
  coins: number;
  unlockedLevels: number; // highest 1-based level count unlocked (1..80)
  clearedLevels: number[];
  unlockedCharacters: string[];
  selectedCharacter: string;
  totalDeaths: number;
  totalClears: number;
  dailyPlayedDate: string; // YYYY-MM-DD when user spent today's 1 daily attempt
  dailyWonDate: string; // YYYY-MM-DD when user earned today's daily badge
  dailyStreak: number;
  dailyBadges: number;
  levelStars: Record<number, number>; // best 1..3 stars per 0-based level index
}

export const CHARACTERS: CharacterDef[] = [
  {
    id: 'classic',
    nameEn: 'Classic Hero',
    bodyColor: '#f2ede2',
    shadowColor: '#c8bfad',
    scarfColor: '#ff2e54',
    bootColor: '#262936',
    eyeColor: '#181a24',
    unlockMethod: 'free',
    priceCoins: 0,
  },
  {
    id: 'shadow',
    nameEn: 'Shadow Ninja',
    bodyColor: '#2a3147',
    shadowColor: '#181d2c',
    scarfColor: '#39ff14',
    bootColor: '#0c101b',
    eyeColor: '#39ff14',
    unlockMethod: 'coins',
    priceCoins: 200,
    productId: 'char_shadow',
  },
  {
    id: 'scout',
    nameEn: 'Forest Scout',
    bodyColor: '#34d399',
    shadowColor: '#059669',
    scarfColor: '#fef3c7',
    bootColor: '#3f2e21',
    eyeColor: '#0f172a',
    unlockMethod: 'coins',
    priceCoins: 500,
    productId: 'char_scout',
  },
  {
    id: 'champion',
    nameEn: 'Golden Champion',
    bodyColor: '#fbbf24',
    shadowColor: '#d97706',
    scarfColor: '#ff2e54',
    bootColor: '#451a03',
    eyeColor: '#1c1917',
    unlockMethod: 'coins',
    priceCoins: 1000,
    productId: 'char_champion',
  },
];

export const DEFAULT_PROFILE: PlayerProfile = {
  name: 'Player',
  coins: 0,
  unlockedLevels: 1,
  clearedLevels: [],
  unlockedCharacters: ['classic'],
  selectedCharacter: 'classic',
  totalDeaths: 0,
  totalClears: 0,
  dailyPlayedDate: '',
  dailyWonDate: '',
  dailyStreak: 0,
  dailyBadges: 0,
  levelStars: {},
};

const PROFILE_STORAGE_KEY = 'bewafa_floor_profile_v1';

export function loadProfile(): PlayerProfile {
  try {
    const raw = localStorage.getItem(PROFILE_STORAGE_KEY);
    if (!raw) return { ...DEFAULT_PROFILE };
    const parsed = JSON.parse(raw) as Partial<PlayerProfile>;
    const rawName = typeof parsed.name === 'string' ? parsed.name.trim() : '';
    const cleanName = !rawName || /[\u0900-\u097F]/.test(rawName) ? DEFAULT_PROFILE.name : rawName;
    return {
      name: cleanName,
      coins: typeof parsed.coins === 'number' && parsed.coins >= 0 ? parsed.coins : 0,
      unlockedLevels:
        typeof parsed.unlockedLevels === 'number'
          ? Math.max(1, Math.min(TOTAL_LEVELS, parsed.unlockedLevels))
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
      dailyPlayedDate: typeof parsed.dailyPlayedDate === 'string' ? parsed.dailyPlayedDate : '',
      dailyWonDate: typeof parsed.dailyWonDate === 'string' ? parsed.dailyWonDate : '',
      dailyStreak:
        typeof parsed.dailyStreak === 'number' && parsed.dailyStreak >= 0
          ? Math.floor(parsed.dailyStreak)
          : 0,
      dailyBadges:
        typeof parsed.dailyBadges === 'number' && parsed.dailyBadges >= 0
          ? Math.floor(parsed.dailyBadges)
          : 0,
      levelStars:
        parsed.levelStars && typeof parsed.levelStars === 'object'
          ? (parsed.levelStars as Record<number, number>)
          : {},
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
