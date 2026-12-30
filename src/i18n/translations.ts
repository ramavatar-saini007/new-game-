export type Lang = 'hi' | 'hinglish' | 'en';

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
  jumps: string;
  skipLevel: string;
  lobbyTagline: string;
  lobbySubtitle: string;
  lobbyUnlockHint: string;
  shopTitle: string;
  shopSubtitle: string;
  watchAdCoins: string;
  watchAdUnlock: string;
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
  adModalUnlockDesc: string;
  adModalCoinsDesc: string;
  adReady: string;
  claimReward: string;
  cancel: string;
  victoryKicker: string;
  victoryTitle: string;
  playAgain: string;
  backToLobby: string;
  levelNames: Record<string, string>;
  levelHints: Record<string, string>;
  charNames: Record<string, string>;
  taunts: string[];
  jumpBtn: string;
}

export const TRANSLATIONS: Record<Lang, Translations> = {
  hi: {
    brand: 'Pixel Bait',
    navLobby: 'लॉबी',
    navLevels: 'लेवल',
    navShop: 'शॉप',
    navWallet: 'वॉलेट',
    navProfile: 'प्रोफ़ाइल',
    play: 'खेलें',
    levelLabel: 'स्तर',
    unlocked: 'अनलॉक',
    locked: 'लॉक',
    cleared: 'क्लियर',
    deaths: 'मौतें',
    clears: 'जीत',
    coins: 'कॉइन्स',
    jumps: 'जंप',
    skipLevel: 'Skip Level',
    lobbyTagline: '2D पिक्सेल रेज-बेट प्लेटफ़ॉर्मर',
    lobbySubtitle: 'अचानक गिरती छतें, ग़ायब होते प्लैटफ़ॉर्म और छुपे कांटे — हर कदम पर एक नया धोखा।',
    lobbyUnlockHint: 'अगले स्तर खोलने के लिए पिछला स्तर पार करें, वॉलेट से अनलॉक करें या 3 मौतों पर स्किप करें।',
    shopTitle: 'कैरेक्टर शॉप',
    shopSubtitle: 'विज्ञापन, कॉइन्स या इन-ऐप प्रोडक्ट्स से नए कैरेक्टर्स अनलॉक करें।',
    watchAdCoins: 'विज्ञापन देखें (+50 कॉइन्स)',
    watchAdUnlock: 'विज्ञापन से खोलें',
    selected: 'चुना हुआ',
    select: 'चुनें',
    buyWithCoins: 'कॉइन्स',
    buyNow: 'खरीदें',
    walletTitle: 'वॉलेट और परचेज़',
    walletBalance: 'उपलब्ध कॉइन्स',
    walletPacksTitle: 'इन-ऐप प्रोडक्ट्स (Play Billing)',
    walletRestore: 'परचेज़ रिस्टोर करें',
    walletHistoryTitle: 'लेन-देन इतिहास',
    walletNoHistory: 'अभी कोई लेन-देन नहीं है।',
    walletSandboxNote: 'ब्राउज़र में यह लोकल Google Play Billing सैंडबॉक्स ब्रिज पर चलता है; Android WebView में यही API नेटिव BillingClient से जुड़ता है।',
    billingModeNative: 'नेटिव Play Billing जुड़ा है',
    billingModeSandbox: 'Play Billing सैंडबॉक्स मोड',
    billingConfirmTitle: 'खरीद की पुष्टि करें',
    billingConfirmDesc: 'क्या आप यह इन-ऐप प्रोडक्ट खरीदना चाहते हैं? (सैंडबॉक्स टेस्ट रिस्पॉन्स चुनें)',
    billingPay: 'भुगतान करें',
    billingCancel: 'कैंसिल करें',
    purchaseSuccess: 'खरीद सफल हुई और आइटम अनलॉक हो गया!',
    purchaseCanceled: 'भुगतान यूज़र द्वारा रद्द किया गया।',
    purchasePending: 'भुगतान पेंडिंग है, पुष्टि की प्रतीक्षा करें।',
    purchaseError: 'खरीद पूरी नहीं हो सकी।',
    restoredCount: 'परचेज़ रिस्टोर हुए:',
    insufficientCoins: 'कॉइन्स कम हैं — वॉलेट या विज्ञापन से कॉइन्स जोड़ें।',
    profileTitle: 'खिलाड़ी प्रोफ़ाइल',
    profileNameLabel: 'खिलाड़ी का नाम',
    profileSave: 'सेव',
    profileSaved: 'सेव हो गया',
    profileReset: 'प्रोग्रेस रीसेट',
    profileResetHint: 'सभी स्तर, कॉइन्स और कैरेक्टर लॉक्स रीसेट करें',
    profileActiveHero: 'वर्तमान कैरेक्टर',
    levelSelectTitle: 'लेवल सिलेक्ट',
    unlockPrevHint: 'इसे खोलने के लिए पिछला स्तर पार करें',
    adModalTitle: 'डेमो विज्ञापन चल रहा है',
    adModalUnlockDesc: 'कैरेक्टर अनलॉक होने के लिए प्रतीक्षा करें।',
    adModalCoinsDesc: '+50 बोनस कॉइन्स पाने के लिए प्रतीक्षा करें।',
    adReady: 'तैयार',
    claimReward: 'इनाम लें',
    cancel: 'रद्द करें',
    victoryKicker: 'सभी 4 स्तर साफ़!',
    victoryTitle: 'आप जीत गए!',
    playAgain: 'फिर से खेलें',
    backToLobby: 'लॉबी',
    levelNames: {
      lvl_1: 'स्वागत जाल',
      lvl_2: 'ग़ायब पुल',
      lvl_3: 'गिरता आसमान',
      lvl_4: 'अंतिम धोखा',
    },
    levelHints: {
      lvl_1: 'पहला कदम ही हमेशा सुरक्षित नहीं होता।',
      lvl_2: 'रुके तो गिरे! दरवाज़े पर भी शक करना।',
      lvl_3: 'ऊपर देखो… और हर छलांग के बाद तुरंत हिलो।',
      lvl_4: 'सीढ़ियाँ, ग़ायब पत्थर, गिरती छत और भागता दरवाज़ा — सब एक साथ।',
    },
    charNames: {
      classic: 'क्लासिक हीरो',
      shadow: 'शैडो निंजा',
      scout: 'फ़ॉरेस्ट स्काउट',
      champion: 'गोल्डन चैंपियन',
    },
    taunts: [
      'ओह! ये वाला असली नहीं था!',
      'धोखा! नीचे देखकर चलिए।',
      'फिर से कोशिश करो, अब याद रहेगा!',
      'छत थोड़ी भारी थी क्या?',
      'यकीन नहीं करना था इस प्लैटफ़ॉर्म पर!',
      'बस थोड़ा-सा और… नहीं!',
      'ट्रैप 1 — खिलाड़ी 0',
    ],
    jumpBtn: 'JUMP',
  },
  hinglish: {
    brand: 'Pixel Bait',
    navLobby: 'Lobby',
    navLevels: 'Levels',
    navShop: 'Shop',
    navWallet: 'Wallet',
    navProfile: 'Profile',
    play: 'Khelo',
    levelLabel: 'Level',
    unlocked: 'Unlocked',
    locked: 'Locked',
    cleared: 'Cleared',
    deaths: 'Deaths',
    clears: 'Wins',
    coins: 'Coins',
    jumps: 'Jump',
    skipLevel: 'Skip Level',
    lobbyTagline: '2D Pixel Rage-Bait Platformer',
    lobbySubtitle: 'Achanak girne wali chhat, gayab platforms aur chhupe kaante — har kadam par naya dhokha.',
    lobbyUnlockHint: 'Agla level kholne ke liye pichhla clear karo, Wallet se unlock karo ya 3 deaths par Skip karo.',
    shopTitle: 'Character Shop',
    shopSubtitle: 'Ad, Coins ya In-App Products se naye characters unlock karo.',
    watchAdCoins: 'Ad Dekho (+50 Coins)',
    watchAdUnlock: 'Ad se Kholo',
    selected: 'Equipped',
    select: 'Select',
    buyWithCoins: 'Coins',
    buyNow: 'Buy',
    walletTitle: 'Wallet & Purchases',
    walletBalance: 'Coin Balance',
    walletPacksTitle: 'In-App Products (Play Billing)',
    walletRestore: 'Restore Purchases',
    walletHistoryTitle: 'Transaction History',
    walletNoHistory: 'Abhi koi purchase nahi hua.',
    walletSandboxNote: 'Browser mein ye local Play Billing Sandbox bridge par chalta hai; Android WebView mein yahi API native BillingClient se connect hota hai.',
    billingModeNative: 'Native Play Billing Connected',
    billingModeSandbox: 'Play Billing Sandbox Mode',
    billingConfirmTitle: 'Purchase Confirm Karo',
    billingConfirmDesc: 'Kya aap ye In-App Product lena chahte ho? (Sandbox test response chuno)',
    billingPay: 'Pay Now',
    billingCancel: 'Cancel',
    purchaseSuccess: 'Purchase successful! Item unlock ho gaya.',
    purchaseCanceled: 'Payment cancel ho gaya.',
    purchasePending: 'Payment pending hai, confirmation ka wait karo.',
    purchaseError: 'Purchase complete nahi ho saka.',
    restoredCount: 'Purchases restored:',
    insufficientCoins: 'Coins kam hain — Wallet ya Ad se coins lo.',
    profileTitle: 'Player Profile',
    profileNameLabel: 'Player Name',
    profileSave: 'Save',
    profileSaved: 'Saved',
    profileReset: 'Reset Progress',
    profileResetHint: 'Saare levels, coins aur character unlocks reset karein',
    profileActiveHero: 'Active Character',
    levelSelectTitle: 'Level Select',
    unlockPrevHint: 'Isse kholne ke liye pichhla level clear karo',
    adModalTitle: 'Demo Ad Chal Raha Hai',
    adModalUnlockDesc: 'Character unlock hone ke liye thoda wait karo.',
    adModalCoinsDesc: '+50 bonus coins pane ke liye thoda wait karo.',
    adReady: 'Ready',
    claimReward: 'Claim Reward',
    cancel: 'Cancel',
    victoryKicker: 'Saare 4 Levels Clear!',
    victoryTitle: 'Aap Jeet Gaye!',
    playAgain: 'Play Again',
    backToLobby: 'Lobby',
    levelNames: {
      lvl_1: 'Swagat Jaal',
      lvl_2: 'Gayab Pul',
      lvl_3: 'Girta Aasman',
      lvl_4: 'Antim Dhokha',
    },
    levelHints: {
      lvl_1: 'Pehla kadam hamesha safe nahi hota.',
      lvl_2: 'Ruke to gire! Darwaze par bhi shak karna.',
      lvl_3: 'Upar dekho… aur har jump ke baad turant hilo.',
      lvl_4: 'Seedhiyan, gayab patthar, girne wali chhat aur bhagta door.',
    },
    charNames: {
      classic: 'Classic Hero',
      shadow: 'Shadow Ninja',
      scout: 'Forest Scout',
      champion: 'Golden Champion',
    },
    taunts: [
      'Oh! Ye wala asli nahi tha!',
      'Dhokha! Neeche dekh ke chalo.',
      'Phir se try karo, ab yaad rahega!',
      'Chhat thodi bhaari thi kya?',
      'Is platform par bharosa nahi karna tha!',
      'Bas thoda sa aur… nahi!',
      'Trap 1 — Player 0',
    ],
    jumpBtn: 'JUMP',
  },
  en: {
    brand: 'Pixel Bait',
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
    jumps: 'Jump',
    skipLevel: 'Skip Level',
    lobbyTagline: '2D Pixel Rage-Bait Platformer',
    lobbySubtitle: 'Sudden falling ceilings, vanishing platforms, and hidden spikes — a new trap every step.',
    lobbyUnlockHint: 'Clear previous stages, unlock via Wallet, or skip after 3 deaths.',
    shopTitle: 'Character Shop',
    shopSubtitle: 'Unlock heroes via rewarded demo ads, earned coins, or Play Billing products.',
    watchAdCoins: 'Watch Ad (+50 Coins)',
    watchAdUnlock: 'Unlock via Ad',
    selected: 'Equipped',
    select: 'Select',
    buyWithCoins: 'Coins',
    buyNow: 'Buy',
    walletTitle: 'Wallet & Billing',
    walletBalance: 'Coin Balance',
    walletPacksTitle: 'In-App Products (Play Billing)',
    walletRestore: 'Restore Purchases',
    walletHistoryTitle: 'Purchase History',
    walletNoHistory: 'No purchases recorded yet.',
    walletSandboxNote: 'Runs on the local Play Billing sandbox bridge in browsers; binds directly to native Android BillingClient inside a WebView wrapper.',
    billingModeNative: 'Native Play Billing Connected',
    billingModeSandbox: 'Play Billing Sandbox Mode',
    billingConfirmTitle: 'Confirm Purchase',
    billingConfirmDesc: 'Complete this in-app product purchase? (Select a sandbox response)',
    billingPay: 'Complete Payment',
    billingCancel: 'Cancel',
    purchaseSuccess: 'Purchase acknowledged and item unlocked!',
    purchaseCanceled: 'Purchase canceled by user.',
    purchasePending: 'Purchase is pending confirmation.',
    purchaseError: 'Purchase failed. Please try again.',
    restoredCount: 'Purchases restored:',
    insufficientCoins: 'Not enough coins — earn more via Wallet or ads.',
    profileTitle: 'Player Profile',
    profileNameLabel: 'Player Name',
    profileSave: 'Save',
    profileSaved: 'Saved',
    profileReset: 'Reset Progress',
    profileResetHint: 'Reset all unlocked levels, coins, and characters',
    profileActiveHero: 'Equipped Character',
    levelSelectTitle: 'Level Select',
    unlockPrevHint: 'Clear the previous level to unlock',
    adModalTitle: 'Playing Demo Ad',
    adModalUnlockDesc: 'Wait to unlock your selected character.',
    adModalCoinsDesc: 'Wait to receive +50 bonus coins.',
    adReady: 'Ready',
    claimReward: 'Claim Reward',
    cancel: 'Cancel',
    victoryKicker: 'All 4 Levels Cleared!',
    victoryTitle: 'You Escaped!',
    playAgain: 'Play Again',
    backToLobby: 'Lobby',
    levelNames: {
      lvl_1: 'Welcome Trap',
      lvl_2: 'Vanishing Bridge',
      lvl_3: 'Falling Sky',
      lvl_4: 'Final Betrayal',
    },
    levelHints: {
      lvl_1: 'The first safe-looking step rarely is.',
      lvl_2: 'Keep moving! Even the goal door runs away.',
      lvl_3: 'Watch above… and clear every landing fast.',
      lvl_4: 'Stairs, crumbling stone, ambush slab, and runaway door.',
    },
    charNames: {
      classic: 'Classic Hero',
      shadow: 'Shadow Ninja',
      scout: 'Forest Scout',
      champion: 'Golden Champion',
    },
    taunts: [
      'Oh! That tile was fake!',
      'Gotcha! Watch your step.',
      'Try again — you will remember now!',
      'That ceiling felt a bit heavy?',
      'Never trust a floating bridge!',
      'So close… nope!',
      'Traps 1 — Player 0',
    ],
    jumpBtn: 'JUMP',
  },
};

const LANG_STORAGE_KEY = 'pixel_bait_lang_v1';

export function loadLanguage(): Lang {
  try {
    const raw = localStorage.getItem(LANG_STORAGE_KEY);
    if (raw === 'hi' || raw === 'hinglish' || raw === 'en') return raw;
  } catch {
    // ignore storage errors
  }
  return 'hi';
}

export function saveLanguage(lang: Lang): void {
  try {
    localStorage.setItem(LANG_STORAGE_KEY, lang);
  } catch {
    // ignore storage errors
  }
}
