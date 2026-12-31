# Bewafa Floor

**Bewafa Floor** is a 2D pixel-art rage-bait platformer built with React, TypeScript, Vite, and Tailwind CSS. Navigate 80 single-jump trap levels across 4 color-themed worlds where floors flip, doors run away, spikes bounce, and ceilings drop on your head.

## Features

- **80 Levels Across 4 Worlds**: Liar Bazaar (1–20), Lava Town (21–40), Frost Manor (41–60), and Haunted Fort (61–80), each split into Easy, Medium, and Hard tiers.
- **Single-Jump Precision**: Strictly one jump per landing with coyote time and instant zero-wait respawn.
- **Daily Challenge**: Deterministic daily trap room playable once per day for a badge and streak count.
- **3-Star Ratings**: Best 1–3 star rating per level saved offline based on deaths and clear time.
- **Share Cards**: Share your level number, death count, and sarcastic taunt on WhatsApp after clearing a level or finishing the game.
- **Offline Ready**: All pixel and monospace fonts (`Press Start 2P`, `Silkscreen`, `JetBrains Mono`) are bundled locally.
- **Google Play Billing Ready**: Purchases and localized prices are sourced strictly from `window.AndroidPlayBilling` inside the Android app wrapper. Resetting progress keeps and restores confirmed purchases.
- **Mobile Landscape Controls**: Touch-friendly left/right movement pad, large jump button, and portrait rotate prompt.

## Run Locally

**Prerequisites:** Node.js 18+

1. Install dependencies:
   ```bash
   npm install
   ```
2. Start the development server:
   ```bash
   npm run dev
   ```
3. Build for production:
   ```bash
   npm run build
   ```
4. Type-check:
   ```bash
   npm run lint
   ```

## Android Play Billing Bridge

Inside an Android WebView/TWA wrapper, expose `window.AndroidPlayBilling` with:

- `queryProductsJson(): string` — returns JSON array of live product details (`productId`, `formattedPrice`, `priceAmountMicros`, `currency`, optional `title`/`desc`) from Google Play BillingClient.
- `launchBillingFlow(productId: string): void` — opens the native Google Play purchase sheet.
- `restorePurchases(): void` — re-queries owned non-consumable purchases from Google Play.

Invoke `window.onPlayBillingUpdated({ responseCode, productId, purchaseToken, orderId })` when Google Play confirms or cancels a purchase, and optionally `window.onPlayBillingProductsUpdated(products)` when fresh prices arrive.

In a regular web browser without `window.AndroidPlayBilling`, purchases display `"Purchases are available in the Android app"`.
