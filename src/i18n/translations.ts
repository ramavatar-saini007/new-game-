export interface Translations {
  brand: string;
  navLobby: string;
  navLevels: string;
  navShop: string;
  navWallet: string;
  navProfile: string;
  play: string;
  levelLabel: string;
  unlocked: string;
  locked: string;
  cleared: string;
  deaths: string;
  clears: string;
  coins: string;
  timeLabel: string;
  skipLevel: string;
  lobbyTagline: string;
  lobbySubtitle: string;
  lobbyUnlockHint: string;
  shopTitle: string;
  shopSubtitle: string;
  watchAdCoins: string;
  adCooldownLabel: string;
  selected: string;
  select: string;
  buyWithCoins: string;
  buyNow: string;
  walletTitle: string;
  walletBalance: string;
  walletPacksTitle: string;
  walletRestore: string;
  walletHistoryTitle: string;
  walletNoHistory: string;
  walletSandboxNote: string;
  billingModeNative: string;
  billingModeSandbox: string;
  billingConfirmTitle: string;
  billingConfirmDesc: string;
  billingPay: string;
  billingCancel: string;
  purchaseSuccess: string;
  purchaseCanceled: string;
  purchasePending: string;
  purchaseError: string;
  restoredCount: string;
  insufficientCoins: string;
  profileTitle: string;
  profileNameLabel: string;
  profileSave: string;
  profileSaved: string;
  profileReset: string;
  profileResetHint: string;
  profileActiveHero: string;
  levelSelectTitle: string;
  unlockPrevHint: string;
  adModalTitle: string;
  adModalCoinsDesc: string;
  adReady: string;
  claimReward: string;
  cancel: string;
  levelClearKicker: string;
  levelClearTitle: string;
  nextLevel: string;
  replayLevel: string;
  homeBtn: string;
  victoryKicker: string;
  victoryTitle: string;
  victorySubtitle: string;
  levelsClearedLabel: string;
  playAgain: string;
  backToLobby: string;
  rotateTitle: string;
  rotateDesc: string;
  rotateDismiss: string;
  charNames: Record<string, string>;
  taunts: string[];
  clearTauntsZero: string[];
  clearTauntsLow: string[];
  clearTauntsHigh: string[];
  jumpBtn: string;
  adRewardNotice: string;
  adCooldownNotice: string;
  coinEarnRule: string;
  worldsLabel: string;
  worldLabel: string;
  dailyTitle: string;
  dailySubtitle: string;
  dailyPlay: string;
  dailyPlayedToday: string;
  dailyWonToday: string;
  dailyRewardLabel: string;
  dailyRewardEarned: string;
  dailyLockNotice: string;
  shareWhatsApp: string;
  shareCardTag: string;
  reversedAlert: string;
}

export const TEXT: Translations = {
  brand: 'Bewafa Floor',
  navLobby: 'Lobby',
  navLevels: 'Levels',
  navShop: 'Shop',
  navWallet: 'Wallet',
  navProfile: 'Profile',
  play: 'Play',
  levelLabel: 'Level',
  unlocked: 'Unlocked',
  locked: 'Locked',
  cleared: 'Cleared',
  deaths: 'Deaths',
  clears: 'Wins',
  coins: 'Coins',
  timeLabel: 'Time',
  skipLevel: 'Skip Level',
  lobbyTagline: '2D Pixel Rage-Bait Platformer',
  lobbySubtitle:
    'The floor lies. Ceilings drop. Doors sprint away. One jump only — good luck pretending that helps.',
  lobbyUnlockHint:
    'Normal clears pay 0 coins. Earn coins via ads (+10), Daily Challenge (+25), or Wallet packs.',
  shopTitle: 'Character Shop',
  shopSubtitle:
    'Spend coins or Play Billing to look stylish while falling into spikes. Nothing premium is free.',
  watchAdCoins: 'Watch Ad (+10)',
  adCooldownLabel: 'Cooldown',
  selected: 'Equipped',
  select: 'Equip',
  buyWithCoins: 'Coins',
  buyNow: 'Buy',
  walletTitle: 'Wallet & Billing',
  walletBalance: 'Coin Balance',
  walletPacksTitle: 'In-App Products (Play Billing)',
  walletRestore: 'Restore Purchases',
  walletHistoryTitle: 'Purchase History',
  walletNoHistory: 'No receipts yet. Your impulse buys will appear here.',
  walletSandboxNote:
    'Uses a local Play Billing sandbox in browsers and hooks into native Android BillingClient in WebViews.',
  billingModeNative: 'Native Play Billing Connected',
  billingModeSandbox: 'Play Billing Sandbox Mode',
  billingConfirmTitle: 'Confirm Purchase',
  billingConfirmDesc:
    'Finish this test purchase? Pick a sandbox billing response below.',
  billingPay: 'Pay Now',
  billingCancel: 'Cancel',
  purchaseSuccess: 'Boom! Unlocked and ready to suffer in style.',
  purchaseCanceled: 'Purchase canceled. Wallet lives to fight another day.',
  purchasePending: 'Purchase pending confirmation.',
  purchaseError: 'Purchase failed. Blame the floor.',
  restoredCount: 'Purchases restored:',
  insufficientCoins: 'Not enough coins. Watch an ad (+10) or hit the Wallet.',
  profileTitle: 'Player Profile',
  profileNameLabel: 'Player Name',
  profileSave: 'Save',
  profileSaved: 'Saved!',
  profileReset: 'Reset Progress',
  profileResetHint: 'Wipe all levels, coins, and unlocked heroes',
  profileActiveHero: 'Active Hero',
  levelSelectTitle: 'Level Select',
  unlockPrevHint: 'Beat the previous trap room first',
  adModalTitle: 'Playing Rewarded Ad',
  adModalCoinsDesc: 'Stare politely at the countdown for +10 shiny coins.',
  adReady: 'Ready',
  claimReward: 'Claim +10 Coins',
  cancel: 'Cancel',
  levelClearKicker: 'Against All Odds',
  levelClearTitle: 'Level Clear!',
  nextLevel: 'Next Level',
  replayLevel: 'Replay',
  homeBtn: 'Home',
  victoryKicker: 'All 20 Levels Cleared!',
  victoryTitle: 'You Survived!',
  victorySubtitle:
    'You outsmarted 4 worlds of lying floors, runaway doors, and spiteful spikes.',
  levelsClearedLabel: 'Cleared',
  playAgain: 'Play Again',
  backToLobby: 'Home',
  rotateTitle: 'Rotate Your Phone',
  rotateDesc:
    'Bewafa Floor plays best sideways. Flip your phone for bigger buttons and fewer excuses.',
  rotateDismiss: 'Play anyway',
  charNames: {
    classic: 'Classic Hero',
    shadow: 'Shadow Ninja',
    scout: 'Forest Scout',
    champion: 'Golden Champion',
  },
  taunts: [
    "The floor wasn't your friend.",
    'Trust issues unlocked.',
    'Gravity won again. Shocking.',
    'Bold strategy. Zero survival.',
    'That ceiling liked your face.',
    'One job. One jump.',
    'Even the bricks laughed.',
    'Floor: 1 — You: 0.',
    'Nice dive. Wrong sport.',
    'Memory test failed.',
    "Surprise spike! You're welcome.",
    'The exit just ghosted you.',
  ],
  clearTauntsZero: [
    'Flawless? Who are you and what did you do with the player?',
    'Zero deaths. The floor is actually offended.',
    'Clean run. Suspiciously clean.',
  ],
  clearTauntsLow: [
    'Barely scratched. The floor will try harder next room.',
    'Only a few tragic mistakes. Progress!',
    "You survived. Don't let it go to your head.",
  ],
  clearTauntsHigh: [
    "The floor wasn't your friend — clearly.",
    'That was a tragedy in pixel art. Congrats!',
    'At least you finished. Eventually.',
    'Even the spikes got tired of winning.',
  ],
  jumpBtn: 'JUMP',
  adRewardNotice: '+10 coins collected!',
  adCooldownNotice: 'Hold on — ad cooldown active.',
  coinEarnRule: 'Coins: Ads (+10), Daily win (+25), or Coin Packs.',
  worldsLabel: '4 Worlds · 20 Levels',
  worldLabel: 'World',
  dailyTitle: 'Daily Challenge',
  dailySubtitle:
    'A fresh trap room every day. One shot daily — beat it for +25 Coins!',
  dailyPlay: 'Play Today',
  dailyPlayedToday: 'Done Today — Back Tomorrow',
  dailyWonToday: 'Won Today (+25)',
  dailyRewardLabel: '+25 Coin Reward',
  dailyRewardEarned: '+25 Daily Coins claimed!',
  dailyLockNotice: "You already used today's Daily Challenge. Come back tomorrow!",
  shareWhatsApp: 'Share on WhatsApp',
  shareCardTag: 'BRAG CARD',
  reversedAlert: '⇄ Reversed Floor!',
};

export function pickClearTaunt(deaths: number, seed: number): string {
  const pool =
    deaths === 0
      ? TEXT.clearTauntsZero
      : deaths <= 3
        ? TEXT.clearTauntsLow
        : TEXT.clearTauntsHigh;
  return pool[Math.abs(seed) % pool.length];
}

export function buildWhatsAppShareUrl(
  levelLabel: string,
  deaths: number,
  taunt: string,
  timeStr?: string,
  isVictory = false
): string {
  const deathWord = deaths === 1 ? 'death' : 'deaths';
  const msg = isVictory
    ? `Bewafa Floor — ALL 20 LEVELS CLEARED!\n${deaths} ${deathWord}${timeStr ? ` · ${timeStr}` : ''}\n"${taunt}"\nThink you can survive with fewer deaths?`
    : `Bewafa Floor — ${levelLabel}\n${deaths} ${deathWord}${timeStr ? ` · ${timeStr}` : ''}\n"${taunt}"\nCan you beat my run?`;
  return `https://wa.me/?text=${encodeURIComponent(msg)}`;
}
