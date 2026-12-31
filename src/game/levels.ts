import type { LevelDef, TrapDef, WorldTheme } from './types';

export const TILE_SIZE = 32;
export const GRID_COLS = 20;
export const GRID_ROWS = 12;

export const TAUNTS_EN = [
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
];

export const WORLD_THEMES: WorldTheme[] = [
  {
    id: 0,
    name: 'Liar Bazaar',
    bg: '#140829',
    masonry: '#1f0e3d',
    brick: '#351b63',
    brickTop: '#39ff14',
    brickTopHighlight: '#9eff8b',
    brickShadow: '#170933',
    mortar: '#200e42',
    ceilingBody: '#4e1342',
    ceilingTrim: '#ff2e54',
    danger: '#ff2e54',
    doorFrame: '#15803d',
    doorGlow: '#39ff14',
    accentHex: '#39ff14',
  },
  {
    id: 1,
    name: 'Lava Town',
    bg: '#1e0708',
    masonry: '#2e0d0f',
    brick: '#4d181b',
    brickTop: '#ff9900',
    brickTopHighlight: '#ffd280',
    brickShadow: '#24080a',
    mortar: '#330d10',
    ceilingBody: '#5e1a0c',
    ceilingTrim: '#ff2e54',
    danger: '#ff2e54',
    doorFrame: '#b45309',
    doorGlow: '#ffb703',
    accentHex: '#ff9900',
  },
  {
    id: 2,
    name: 'Frost Manor',
    bg: '#071724',
    masonry: '#0e2538',
    brick: '#173a54',
    brickTop: '#00e5ff',
    brickTopHighlight: '#9df4ff',
    brickShadow: '#091a29',
    mortar: '#0f283d',
    ceilingBody: '#2d1c4a',
    ceilingTrim: '#ff4d88',
    danger: '#ff4d88',
    doorFrame: '#0284c7',
    doorGlow: '#38f9ff',
    accentHex: '#00e5ff',
  },
  {
    id: 3,
    name: 'Haunted Fort',
    bg: '#091911',
    masonry: '#112a1d',
    brick: '#1d442f',
    brickTop: '#ffe600',
    brickTopHighlight: '#fff599',
    brickShadow: '#0b1e14',
    mortar: '#132d1f',
    ceilingBody: '#3b1530',
    ceilingTrim: '#ff2e54',
    danger: '#ff2e54',
    doorFrame: '#ca8a04',
    doorGlow: '#ffe600',
    accentHex: '#ffe600',
  },
];

// 16 verified 20x12 room templates (single-jump safe: climbs <= 2 tiles, unbridged gaps <= 3 tiles)
const GRID_FLAT_PIT = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#.P...............G#',
  '########...#########',
  '########...#########',
];

const GRID_DOUBLE_PIT = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#.P...............G#',
  '######..#####..#####',
  '######..#####..#####',
];

const GRID_BRIDGE = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#.P.............G..#',
  '####...........#####',
  '####...........#####',
];

const GRID_STAIRS_HIGH = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#.........###...G..#',
  '#.........###..###.#',
  '#..................#',
  '#...###............#',
  '#.P.###............#',
  '#######.........####',
  '#######.........####',
];

const GRID_TWIN_STEP = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#......###..###....#',
  '#..##..###..###....#',
  '#.P##.............G#',
  '#####..###..###..###',
  '#####..###..###..###',
];

const GRID_LOW_CEILING = [
  '####################',
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#.P...............G#',
  '######..#####..#####',
  '######..#####..#####',
];

const GRID_OPEN_FLOOR = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#.P...............G#',
  '####################',
  '####################',
];

const GRID_VALLEY_RUN = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#....##......##....#',
  '#.P..##......##...G#',
  '####################',
  '####################',
];

// --- 8 New Room Templates ---
const GRID_TRIPLE_HOP = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#.P...............G#',
  '#####..###..###..###',
  '#####..###..###..###',
];

const GRID_STEP_DOWN = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#.P................#',
  '#####..............#',
  '######..###........#',
  '######..###..###...#',
  '######..###..###..G#',
  '######..###..#######',
  '######..###..#######',
];

const GRID_MID_ARCH = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#.......######.....#',
  '#....###......###..#',
  '#.P..###......###.G#',
  '####################',
  '####################',
];

const GRID_TWO_PILLARS = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#.....##....##.....#',
  '#.P...##....##....G#',
  '####..###..###..####',
  '####..###..###..####',
];

const GRID_CANYON_RUN = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#.......####.......#',
  '#.P.....####......G#',
  '#####..######..#####',
  '#####..######..#####',
];

const GRID_BUNKER_HALL = [
  '####################',
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#...##...##...##...#',
  '#.P.##...##...##..G#',
  '####################',
  '####################',
];

const GRID_CLIFF_WALK = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#.......####..##...#',
  '#...##..####..##...#',
  '#.P.##..####..##..G#',
  '####################',
  '####################',
];

const GRID_GAUNTLET_PIT = [
  '####################',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#..................#',
  '#....##......##....#',
  '#.P..##......##...G#',
  '#######..##..#######',
  '#######..##..#######',
];

// Helpers to keep all 80 levels clean, readable, and strictly typed
const hSpike = (id: string, col: number, row: number, label: string, tw = 2.0): TrapDef => ({
  id,
  kind: 'hidden_spike',
  col,
  row,
  triggerCol: col - 1.1,
  triggerRow: row - 2,
  triggerW: tw,
  triggerH: 3.2,
  label,
});

const ceilSlab = (
  id: string,
  col: number,
  row: number,
  fallSpeed: number,
  shakeDuration: number,
  label: string,
  wCols = 2
): TrapDef => ({
  id,
  kind: 'falling_ceiling',
  col,
  row,
  wCols,
  hRows: 1,
  triggerCol: col - 1.1,
  triggerRow: row + 2,
  triggerW: wCols + 0.6,
  triggerH: 7,
  shakeDuration,
  fallSpeed,
  label,
});

const vPlat = (
  id: string,
  col: number,
  row: number,
  crumbleDelay: number,
  label: string,
  wCols = 2
): TrapDef => ({
  id,
  kind: 'vanishing_platform',
  col,
  row,
  wCols,
  hRows: 0.75,
  crumbleDelay,
  label,
});

const revZone = (id: string, col: number, row: number, wCols: number, label: string): TrapDef => ({
  id,
  kind: 'reverse_floor',
  col,
  row,
  wCols,
  hRows: 1,
  label,
});

const fakeDoor = (id: string, col: number, row: number, label: string): TrapDef => ({
  id,
  kind: 'fake_door',
  col,
  row,
  label,
});

const bSpike = (
  id: string,
  col: number,
  row: number,
  hopHeight: number,
  hopSpeed: number,
  phaseOffset: number,
  label: string
): TrapDef => ({
  id,
  kind: 'bouncing_spike',
  col,
  row,
  hopHeight,
  hopSpeed,
  phaseOffset,
  label,
});

const trollDoor = (
  id: string,
  col: number,
  row: number,
  dodgeToCol: number,
  dodgeToRow: number,
  label: string
): TrapDef => ({
  id,
  kind: 'troll_goal',
  col,
  row,
  triggerCol: col - 1.7,
  triggerRow: row - 2,
  triggerW: 2.2,
  triggerH: 3.2,
  dodgeToCol,
  dodgeToRow,
  label,
});

// Bridges for GRID_BRIDGE so single-jump reachability is always guaranteed (gap <= 3 tiles)
const bridgePlats = (prefix: string, delay: number): TrapDef[] => [
  vPlat(`${prefix}_b1`, 5, 10, delay, 'Bridge 1'),
  vPlat(`${prefix}_b2`, 8.5, 10, Math.max(0.16, delay - 0.02), 'Bridge 2'),
  vPlat(`${prefix}_b3`, 12, 10, Math.max(0.15, delay - 0.04), 'Bridge 3'),
];

interface RawLevelSpec {
  worldId: number;
  title: string;
  hint: string;
  grid: string[];
  traps: TrapDef[];
}

const RAW_LEVELS: RawLevelSpec[] = [
  // =========================================================================
  // WORLD 0: LIAR BAZAAR (Levels 1-20) — Purple / Neon Green
  // Easy: 1-5 | Medium: 6-15 | Hard: 16-20
  // =========================================================================
  // --- Easy (1-5) ---
  {
    worldId: 0,
    title: 'Welcome Trap',
    hint: 'Your first safe step is a lie.',
    grid: GRID_OPEN_FLOOR,
    traps: [hSpike('w0_1_s1', 9, 9, 'Intro Spike')],
  },
  {
    worldId: 0,
    title: 'Suspicious Floor',
    hint: 'Jump early. Thank me later.',
    grid: GRID_FLAT_PIT,
    traps: [
      { ...hSpike('w0_2_s1', 6, 9, 'First Spike', 2.0), triggerCol: 4.5 },
      vPlat('w0_2_vp1', 8.5, 10, 0.36, 'Weak Tile'),
    ],
  },
  {
    worldId: 0,
    title: 'Fake Door',
    hint: 'Not every exit wants you to win.',
    grid: GRID_OPEN_FLOOR,
    traps: [
      fakeDoor('w0_3_fd1', 9.5, 9, 'Decoy Door'),
      hSpike('w0_3_s1', 14.5, 9, 'Exit Spike'),
    ],
  },
  {
    worldId: 0,
    title: 'Left Is Right',
    hint: 'Step in the middle and forget how hands work.',
    grid: GRID_OPEN_FLOOR,
    traps: [
      revZone('w0_4_r1', 7, 9, 6, 'Flip Zone'),
      hSpike('w0_4_s1', 15, 9, 'Late Spike'),
    ],
  },
  {
    worldId: 0,
    title: 'Bouncing Spike',
    hint: 'Yes, the spikes can jump too.',
    grid: GRID_DOUBLE_PIT,
    traps: [
      bSpike('w0_5_b1', 9.5, 9, 44, 0.65, 0, 'Hopper'),
      vPlat('w0_5_vp1', 13, 10, 0.34, 'Trap Cover'),
    ],
  },
  // --- Medium (6-15) ---
  {
    worldId: 0,
    title: 'Shy Exit',
    hint: 'The door runs faster than your excuses.',
    grid: GRID_OPEN_FLOOR,
    traps: [
      hSpike('w0_6_s1', 6.5, 9, 'Early Fang'),
      trollDoor('w0_6_td1', 14.5, 9, 18, 9, 'Runaway Door'),
    ],
  },
  {
    worldId: 0,
    title: 'Falling Bargain',
    hint: 'Look up before buying this bridge.',
    grid: GRID_FLAT_PIT,
    traps: [
      vPlat('w0_7_vp1', 8.5, 10, 0.3, 'Sale Tile'),
      ceilSlab('w0_7_c1', 13, 1, 610, 0.25, 'Price Drop'),
      hSpike('w0_7_s1', 16, 9, 'Checkout Spike'),
    ],
  },
  {
    worldId: 0,
    title: 'Stall One Lie',
    hint: 'Shopkeeper says the floor is solid. Run.',
    grid: GRID_TRIPLE_HOP,
    traps: [
      hSpike('w0_8_s1', 8.5, 9, 'Stall Spike'),
      bSpike('w0_8_b1', 13, 9, 48, 0.72, 0.5, 'Market Hop'),
      ceilSlab('w0_8_c1', 16, 1, 620, 0.24, 'Awning Drop'),
    ],
  },
  {
    worldId: 0,
    title: 'Discount Bridge',
    hint: '50% off the structural integrity.',
    grid: GRID_BRIDGE,
    traps: [
      ...bridgePlats('w0_9', 0.3),
      ceilSlab('w0_9_c1', 8.5, 1, 620, 0.25, 'Middle Drop'),
    ],
  },
  {
    worldId: 0,
    title: 'Wrong Doorway',
    hint: 'Two doors. One is a joke.',
    grid: GRID_VALLEY_RUN,
    traps: [
      fakeDoor('w0_10_fd1', 9.5, 9, 'Shop Fake'),
      hSpike('w0_10_s1', 11.8, 9, 'Aisle Spike'),
      ceilSlab('w0_10_c1', 15.5, 1, 630, 0.24, 'Signboard Drop'),
    ],
  },
  {
    worldId: 0,
    title: 'Flip Market',
    hint: 'Controls got swapped during checkout.',
    grid: GRID_CANYON_RUN,
    traps: [
      revZone('w0_11_r1', 7, 8, 4.5, 'Mirror Stall'),
      hSpike('w0_11_s1', 9, 8, 'Altar Fang'),
      bSpike('w0_11_b1', 16, 9, 48, 0.75, 0.8, 'Exit Hop'),
    ],
  },
  {
    worldId: 0,
    title: 'Neon Hops',
    hint: 'Glows green. Hurts red.',
    grid: GRID_TWO_PILLARS,
    traps: [
      bSpike('w0_12_b1', 8.5, 9, 52, 0.75, 0, 'Neon Hop A'),
      bSpike('w0_12_b2', 14.5, 9, 48, 0.8, 1.4, 'Neon Hop B'),
      hSpike('w0_12_s1', 16.5, 9, 'Goal Bite'),
    ],
  },
  {
    worldId: 0,
    title: 'Mid Arch Scam',
    hint: 'Nice arch. Terrible roommate.',
    grid: GRID_MID_ARCH,
    traps: [
      ceilSlab('w0_13_c1', 8.5, 1, 640, 0.23, 'Arch Slab'),
      fakeDoor('w0_13_fd1', 10.5, 6, 'Arch Fake'),
      revZone('w0_13_r1', 12, 6, 3, 'Arch Flip'),
    ],
  },
  {
    worldId: 0,
    title: 'Bazaar Detour',
    hint: 'Go down the stairs carefully. Or do not.',
    grid: GRID_STEP_DOWN,
    traps: [
      vPlat('w0_14_vp1', 8, 7, 0.28, 'First Step'),
      bSpike('w0_14_b1', 13, 8, 48, 0.78, 0.4, 'Step Guard'),
      hSpike('w0_14_s1', 16.2, 9, 'Bottom Fang'),
    ],
  },
  {
    worldId: 0,
    title: 'Double Bluff',
    hint: 'Trust the first tile less than the second.',
    grid: GRID_GAUNTLET_PIT,
    traps: [
      revZone('w0_15_r1', 8, 9, 4, 'Pit Flip'),
      vPlat('w0_15_vp1', 11.5, 10, 0.28, 'Cover Tile'),
      ceilSlab('w0_15_c1', 14.8, 1, 650, 0.22, 'Trap Slam'),
      fakeDoor('w0_15_fd1', 16.2, 9, 'Last Lie'),
    ],
  },
  // --- Hard (16-20) ---
  {
    worldId: 0,
    title: 'Bazaar Rush',
    hint: 'No refunds. No second jumps.',
    grid: GRID_BUNKER_HALL,
    traps: [
      ceilSlab('w0_16_c1', 5, 2, 660, 0.21, 'Bunker 1'),
      bSpike('w0_16_b1', 11.5, 9, 54, 0.85, 0.2, 'Hall Hop'),
      ceilSlab('w0_16_c2', 13.5, 2, 680, 0.2, 'Bunker 2'),
      hSpike('w0_16_s1', 16.2, 9, 'Dash Fang'),
    ],
  },
  {
    worldId: 0,
    title: 'Cliff of Lies',
    hint: 'Climb high so gravity feels prouder.',
    grid: GRID_CLIFF_WALK,
    traps: [
      revZone('w0_17_r1', 7.5, 6, 4.5, 'Ridge Flip'),
      bSpike('w0_17_b1', 9.5, 6, 46, 0.88, 0, 'Ridge Hop'),
      ceilSlab('w0_17_c1', 13.5, 1, 680, 0.2, 'Cliff Drop'),
      fakeDoor('w0_17_fd1', 16, 9, 'Cliff Fake'),
    ],
  },
  {
    worldId: 0,
    title: 'Scammer Alley',
    hint: 'Even the floor has a side hustle.',
    grid: GRID_LOW_CEILING,
    traps: [
      revZone('w0_18_r1', 3.5, 9, 3, 'Alley Flip'),
      ceilSlab('w0_18_c1', 8.5, 2, 690, 0.2, 'Low Drop 1'),
      bSpike('w0_18_b1', 10, 9, 56, 0.9, 0.9, 'Alley Hop'),
      vPlat('w0_18_vp1', 13, 10, 0.22, 'Fake Step'),
      ceilSlab('w0_18_c2', 15, 2, 700, 0.19, 'Low Drop 2'),
    ],
  },
  {
    worldId: 0,
    title: 'Exit Scavenger',
    hint: 'The real door plays hide and seek.',
    grid: GRID_STAIRS_HIGH,
    traps: [
      vPlat('w0_19_vp1', 7, 7, 0.25, 'Air Bridge'),
      hSpike('w0_19_s1', 11, 4, 'Top Spike'),
      ceilSlab('w0_19_c1', 13, 1, 680, 0.2, 'Crown Drop'),
      trollDoor('w0_19_td1', 16, 5, 18, 9, 'Sly Door'),
      hSpike('w0_19_s2', 16, 9, 'Drop Bite'),
    ],
  },
  {
    worldId: 0,
    title: 'Bazaar Boss',
    hint: 'Beat World 1 and earn zero coins.',
    grid: GRID_BRIDGE,
    traps: [
      ...bridgePlats('w0_20', 0.24),
      ceilSlab('w0_20_c1', 8.5, 1, 680, 0.2, 'Boss Slab'),
      bSpike('w0_20_b1', 11.2, 9, 54, 0.92, 0.6, 'Boss Hop'),
      trollDoor('w0_20_td1', 16, 9, 18, 9, 'Boss Door'),
      hSpike('w0_20_s1', 16, 9, 'Door Fang'),
    ],
  },

  // =========================================================================
  // WORLD 1: LAVA TOWN (Levels 21-40) — Obsidian / Volcanic Orange
  // Easy: 21-25 | Medium: 26-35 | Hard: 36-40
  // =========================================================================
  // --- Easy (21-25) ---
  {
    worldId: 1,
    title: 'Hot Welcome',
    hint: 'Notice how the ceiling sweats? Move.',
    grid: GRID_OPEN_FLOOR,
    traps: [ceilSlab('w1_1_c1', 8, 1, 640, 0.24, 'Intro Slab')],
  },
  {
    worldId: 1,
    title: 'Ember Gate',
    hint: 'Hot floor, zero apologies.',
    grid: GRID_DOUBLE_PIT,
    traps: [
      ceilSlab('w1_2_c1', 4, 1, 650, 0.23, 'Heat Slab'),
      bSpike('w1_2_b1', 9.5, 9, 52, 0.72, 0.3, 'Lava Hop'),
    ],
  },
  {
    worldId: 1,
    title: 'Warm Tile',
    hint: 'Stand still and get roasted.',
    grid: GRID_FLAT_PIT,
    traps: [
      vPlat('w1_3_vp1', 8.5, 10, 0.3, 'Hot Crust'),
      ceilSlab('w1_3_c1', 12.5, 1, 660, 0.22, 'Ember Drop'),
      hSpike('w1_3_s1', 15.5, 9, 'Ash Fang'),
    ],
  },
  {
    worldId: 1,
    title: 'Flipped Heat',
    hint: 'Backwards brain meets bouncing metal.',
    grid: GRID_OPEN_FLOOR,
    traps: [
      revZone('w1_4_r1', 6.5, 9, 5, 'Heat Flip'),
      bSpike('w1_4_b1', 12.5, 9, 50, 0.74, 0, 'Ember Hop'),
    ],
  },
  {
    worldId: 1,
    title: 'Lava Decoy',
    hint: 'That door smells like burnt eyebrows.',
    grid: GRID_VALLEY_RUN,
    traps: [
      fakeDoor('w1_5_fd1', 9.5, 9, 'Fake Ember'),
      ceilSlab('w1_5_c1', 13, 1, 670, 0.22, 'Ash Slab'),
    ],
  },
  // --- Medium (26-35) ---
  {
    worldId: 1,
    title: 'Twin Lies',
    hint: 'Both tempting doors are terrible ideas.',
    grid: GRID_OPEN_FLOOR,
    traps: [
      fakeDoor('w1_6_fd1', 8, 9, 'Twin Fake 1'),
      bSpike('w1_6_b1', 11, 9, 56, 0.85, 0.8, 'Twin Guard'),
      fakeDoor('w1_6_fd2', 14, 9, 'Twin Fake 2'),
    ],
  },
  {
    worldId: 1,
    title: 'Falling Sky',
    hint: 'Duck? You cannot. Run faster.',
    grid: GRID_LOW_CEILING,
    traps: [
      ceilSlab('w1_7_c1', 4, 2, 680, 0.21, 'Sky 1'),
      hSpike('w1_7_s1', 8.5, 9, 'Land Spike'),
      ceilSlab('w1_7_c2', 10, 2, 700, 0.2, 'Sky 2'),
      ceilSlab('w1_7_c3', 15, 2, 710, 0.2, 'Sky 3'),
    ],
  },
  {
    worldId: 1,
    title: 'Magma Span',
    hint: 'Crispy bridges are my favorite.',
    grid: GRID_BRIDGE,
    traps: [
      ...bridgePlats('w1_8', 0.25),
      ceilSlab('w1_8_c1', 8.5, 1, 680, 0.21, 'Magma Drop'),
      hSpike('w1_8_s1', 15.5, 9, 'Shore Fang'),
    ],
  },
  {
    worldId: 1,
    title: 'Cinder Rhythm',
    hint: 'Hop, drop, try not to scream.',
    grid: GRID_TRIPLE_HOP,
    traps: [
      bSpike('w1_9_b1', 8.5, 9, 54, 0.82, 0, 'Cinder 1'),
      ceilSlab('w1_9_c1', 12, 1, 690, 0.2, 'Soot Slab'),
      bSpike('w1_9_b2', 14, 9, 52, 0.88, 1.5, 'Cinder 2'),
    ],
  },
  {
    worldId: 1,
    title: 'Smolder Steps',
    hint: 'Downhill never felt this dramatic.',
    grid: GRID_STEP_DOWN,
    traps: [
      ceilSlab('w1_10_c1', 6, 1, 680, 0.21, 'Top Slam'),
      vPlat('w1_10_vp1', 8, 7, 0.24, 'Ash Step'),
      bSpike('w1_10_b1', 13, 8, 52, 0.85, 0.4, 'Drop Hop'),
      fakeDoor('w1_10_fd1', 16, 9, 'False Relief'),
    ],
  },
  {
    worldId: 1,
    title: 'Volcano Arch',
    hint: 'Hot air rises. Ceilings fall.',
    grid: GRID_MID_ARCH,
    traps: [
      revZone('w1_11_r1', 7, 6, 4, 'Arch Heat'),
      ceilSlab('w1_11_c1', 10.5, 1, 700, 0.2, 'Arch Slam'),
      hSpike('w1_11_s1', 15.5, 9, 'Landing Spike'),
    ],
  },
  {
    worldId: 1,
    title: 'Twin Chimneys',
    hint: 'Don’t stop between the pillars.',
    grid: GRID_TWO_PILLARS,
    traps: [
      ceilSlab('w1_12_c1', 8.5, 1, 700, 0.2, 'Chimney 1'),
      bSpike('w1_12_b1', 10.2, 9, 58, 0.88, 0.5, 'Spark Hop'),
      ceilSlab('w1_12_c2', 14.5, 1, 710, 0.2, 'Chimney 2'),
    ],
  },
  {
    worldId: 1,
    title: 'Scorch Canyon',
    hint: 'Wide gap, zero empathy.',
    grid: GRID_CANYON_RUN,
    traps: [
      ceilSlab('w1_13_c1', 5, 1, 700, 0.2, 'Rim Drop'),
      revZone('w1_13_r1', 7, 8, 4.5, 'Heat Mirage'),
      bSpike('w1_13_b1', 10.5, 8, 50, 0.9, 1.1, 'Canyon Hop'),
      hSpike('w1_13_s1', 16, 9, 'Far Fang'),
    ],
  },
  {
    worldId: 1,
    title: 'Furnace Bunker',
    hint: 'Low roof. High blood pressure.',
    grid: GRID_BUNKER_HALL,
    traps: [
      ceilSlab('w1_14_c1', 5, 2, 700, 0.2, 'Furnace 1'),
      ceilSlab('w1_14_c2', 9.5, 2, 720, 0.19, 'Furnace 2'),
      bSpike('w1_14_b1', 14, 9, 56, 0.9, 0.2, 'Coal Hop'),
    ],
  },
  {
    worldId: 1,
    title: 'Lava Switchback',
    hint: 'Left, right, wait—reverse!',
    grid: GRID_CLIFF_WALK,
    traps: [
      revZone('w1_15_r1', 7.5, 6, 4.2, 'Switch Flip'),
      ceilSlab('w1_15_c1', 11.5, 1, 710, 0.2, 'Cliff Slam'),
      fakeDoor('w1_15_fd1', 15, 9, 'Steam Fake'),
      hSpike('w1_15_s1', 16.5, 9, 'Exit Ash'),
    ],
  },
  // --- Hard (36-40) ---
  {
    worldId: 1,
    title: 'Molten Gauntlet',
    hint: 'Everything is on fire metaphorically.',
    grid: GRID_GAUNTLET_PIT,
    traps: [
      revZone('w1_16_r1', 4, 9, 3, 'Start Flip'),
      ceilSlab('w1_16_c1', 8.5, 1, 720, 0.19, 'Lava Slam 1'),
      bSpike('w1_16_b1', 10, 9, 60, 0.95, 0.4, 'Molten Hop'),
      ceilSlab('w1_16_c2', 14.5, 1, 730, 0.18, 'Lava Slam 2'),
    ],
  },
  {
    worldId: 1,
    title: 'Rain of Slabs',
    hint: 'Bring an umbrella made of titanium.',
    grid: GRID_LOW_CEILING,
    traps: [
      ceilSlab('w1_17_c1', 3.5, 2, 720, 0.19, 'Rain 1'),
      ceilSlab('w1_17_c2', 7.5, 2, 730, 0.18, 'Rain 2'),
      bSpike('w1_17_b1', 10, 9, 58, 0.95, 1.0, 'Flare Hop'),
      vPlat('w1_17_vp1', 13, 10, 0.21, 'Brittle Ash'),
      ceilSlab('w1_17_c3', 15, 2, 740, 0.18, 'Rain 3'),
    ],
  },
  {
    worldId: 1,
    title: 'Ash Bridge',
    hint: 'The floor is literally crumbling.',
    grid: GRID_BRIDGE,
    traps: [
      ...bridgePlats('w1_18', 0.21),
      ceilSlab('w1_18_c1', 6, 1, 720, 0.19, 'Burn 1'),
      bSpike('w1_18_b1', 9.2, 9, 56, 0.96, 0.5, 'Mid Spark'),
      ceilSlab('w1_18_c2', 13, 1, 730, 0.18, 'Burn 2'),
    ],
  },
  {
    worldId: 1,
    title: 'Pyro Deception',
    hint: 'Hot doors are always fake.',
    grid: GRID_VALLEY_RUN,
    traps: [
      fakeDoor('w1_19_fd1', 7.5, 9, 'Pyro Fake 1'),
      bSpike('w1_19_b1', 9.8, 9, 64, 1.0, 0, 'Pyro Hop'),
      ceilSlab('w1_19_c1', 11.5, 1, 730, 0.18, 'Core Slab'),
      fakeDoor('w1_19_fd2', 14.5, 9, 'Pyro Fake 2'),
      hSpike('w1_19_s1', 16.2, 9, 'End Bite'),
    ],
  },
  {
    worldId: 1,
    title: 'Magma Finale',
    hint: 'Climb, jump, scream, repeat.',
    grid: GRID_STAIRS_HIGH,
    traps: [
      vPlat('w1_20_vp1', 7, 7, 0.22, 'Sky Bridge'),
      hSpike('w1_20_s1', 11, 4, 'High Spike'),
      ceilSlab('w1_20_c1', 13, 1, 730, 0.18, 'Ambush Slab'),
      trollDoor('w1_20_td1', 16, 5, 18, 9, 'Final Lava Door'),
      bSpike('w1_20_b1', 16, 9, 52, 0.95, 0.6, 'Exit Hop'),
    ],
  },

  // =========================================================================
  // WORLD 2: FROST MANOR (Levels 41-60) — Arctic / Electric Cyan
  // Easy: 41-45 | Medium: 46-55 | Hard: 56-60
  // =========================================================================
  // --- Easy (41-45) ---
  {
    worldId: 2,
    title: 'Cold Welcome',
    hint: 'Brain freeze now affects steering.',
    grid: GRID_OPEN_FLOOR,
    traps: [revZone('w2_1_r1', 6, 9, 6, 'Frost Flip')],
  },
  {
    worldId: 2,
    title: 'Frost Alley',
    hint: 'Cold tiles and reversed pride.',
    grid: GRID_FLAT_PIT,
    traps: [
      revZone('w2_2_r1', 3.5, 9, 4.5, 'Ice Flip A'),
      vPlat('w2_2_vp1', 8.5, 10, 0.28, 'Thin Ice'),
    ],
  },
  {
    worldId: 2,
    title: 'Crack Tile',
    hint: 'Ice snaps faster than your patience.',
    grid: GRID_DOUBLE_PIT,
    traps: [
      vPlat('w2_3_vp1', 6, 10, 0.26, 'Glass 1'),
      vPlat('w2_3_vp2', 13, 10, 0.25, 'Glass 2'),
      hSpike('w2_3_s1', 16, 9, 'Frost Fang'),
    ],
  },
  {
    worldId: 2,
    title: 'Chilly Hop',
    hint: 'Even icicles bounce now.',
    grid: GRID_OPEN_FLOOR,
    traps: [
      bSpike('w2_4_b1', 8.5, 9, 54, 0.82, 0, 'Ice Hop 1'),
      bSpike('w2_4_b2', 13.5, 9, 58, 0.88, 1.4, 'Ice Hop 2'),
    ],
  },
  {
    worldId: 2,
    title: 'Frozen Decoy',
    hint: 'Nice frosty door. Don’t touch it.',
    grid: GRID_VALLEY_RUN,
    traps: [
      fakeDoor('w2_5_fd1', 9.5, 9, 'Ice Fake'),
      revZone('w2_5_r1', 13, 9, 4, 'Chill Flip'),
    ],
  },
  // --- Medium (46-55) ---
  {
    worldId: 2,
    title: 'Spike Waltz',
    hint: 'Three hopping spikes, zero rhythm needed.',
    grid: GRID_OPEN_FLOOR,
    traps: [
      bSpike('w2_6_b1', 5.5, 9, 58, 0.9, 0, 'Waltz 1'),
      bSpike('w2_6_b2', 9.5, 9, 64, 1.0, 1.6, 'Waltz 2'),
      bSpike('w2_6_b3', 13.5, 9, 60, 1.05, 3.1, 'Waltz 3'),
    ],
  },
  {
    worldId: 2,
    title: 'Glass Bridge',
    hint: 'Hesitation is sponsored by gravity.',
    grid: GRID_BRIDGE,
    traps: [
      ...bridgePlats('w2_7', 0.21),
      bSpike('w2_7_b1', 9.2, 9, 54, 0.88, 0.8, 'Frost Fang'),
      ceilSlab('w2_7_c1', 15, 1, 720, 0.19, 'Ice Slab'),
    ],
  },
  {
    worldId: 2,
    title: 'Mirror Steps',
    hint: 'Stairs, lies, and a rude door.',
    grid: GRID_TWIN_STEP,
    traps: [
      revZone('w2_8_r1', 7, 6, 3.2, 'Step Flip'),
      fakeDoor('w2_8_fd1', 12.5, 6, 'Upper Fake'),
      ceilSlab('w2_8_c1', 10, 1, 720, 0.19, 'Haveli Drop'),
    ],
  },
  {
    worldId: 2,
    title: 'Slip Stream',
    hint: 'Keep running or become decor.',
    grid: GRID_TRIPLE_HOP,
    traps: [
      revZone('w2_9_r1', 3.5, 9, 3, 'Slip Flip'),
      bSpike('w2_9_b1', 9, 9, 58, 0.92, 0, 'Slip Hop'),
      vPlat('w2_9_vp1', 12, 10, 0.22, 'Snap Ice'),
    ],
  },
  {
    worldId: 2,
    title: 'Glacier Slide',
    hint: 'Down the steps into regret.',
    grid: GRID_STEP_DOWN,
    traps: [
      revZone('w2_10_r1', 2, 4, 3.5, 'Top Flip'),
      vPlat('w2_10_vp1', 8, 7, 0.21, 'Brittle Step'),
      bSpike('w2_10_b1', 13, 8, 56, 0.92, 0.5, 'Glacier Hop'),
      hSpike('w2_10_s1', 16.2, 9, 'Bottom Ice'),
    ],
  },
  {
    worldId: 2,
    title: 'Crystal Arch',
    hint: 'Pretty ceiling. Would be a shame if it fell.',
    grid: GRID_MID_ARCH,
    traps: [
      revZone('w2_11_r1', 7.5, 6, 3.5, 'Crystal Flip'),
      ceilSlab('w2_11_c1', 10, 1, 730, 0.19, 'Icicle Slab'),
      fakeDoor('w2_11_fd1', 14, 9, 'Crystal Fake'),
    ],
  },
  {
    worldId: 2,
    title: 'Two Snowmen',
    hint: 'Both pillars guard a surprise.',
    grid: GRID_TWO_PILLARS,
    traps: [
      bSpike('w2_12_b1', 8.5, 9, 60, 0.94, 0, 'Snow Hop 1'),
      revZone('w2_12_r1', 10, 9, 3, 'Snow Flip'),
      bSpike('w2_12_b2', 14.5, 9, 56, 0.98, 1.5, 'Snow Hop 2'),
    ],
  },
  {
    worldId: 2,
    title: 'Polar Gorge',
    hint: 'Cross fast before the ice blinks.',
    grid: GRID_CANYON_RUN,
    traps: [
      revZone('w2_13_r1', 7, 8, 4.5, 'Gorge Flip'),
      ceilSlab('w2_13_c1', 9.5, 1, 730, 0.19, 'Polar Drop'),
      bSpike('w2_13_b1', 15.5, 9, 58, 0.96, 0.7, 'Gorge Hop'),
    ],
  },
  {
    worldId: 2,
    title: 'Igloo Vault',
    hint: 'Low roof, reversed brain.',
    grid: GRID_BUNKER_HALL,
    traps: [
      revZone('w2_14_r1', 3.5, 9, 4, 'Vault Flip'),
      ceilSlab('w2_14_c1', 7.5, 2, 740, 0.18, 'Vault Drop 1'),
      ceilSlab('w2_14_c2', 13, 2, 740, 0.18, 'Vault Drop 2'),
      hSpike('w2_14_s1', 16.5, 9, 'Vault Fang'),
    ],
  },
  {
    worldId: 2,
    title: 'Permafrost Ridge',
    hint: 'Left is right and frost is rude.',
    grid: GRID_CLIFF_WALK,
    traps: [
      revZone('w2_15_r1', 7.5, 6, 4.2, 'Ridge Flip'),
      bSpike('w2_15_b1', 10, 6, 48, 0.95, 0.3, 'Ridge Spike'),
      fakeDoor('w2_15_fd1', 15.5, 9, 'Cold Fake'),
    ],
  },
  // --- Hard (56-60) ---
  {
    worldId: 2,
    title: 'Frostbite Pit',
    hint: 'Cold feet, fast exits.',
    grid: GRID_GAUNTLET_PIT,
    traps: [
      revZone('w2_16_r1', 3.5, 9, 3.5, 'Pit Flip 1'),
      ceilSlab('w2_16_c1', 8.5, 1, 740, 0.18, 'Ice Drop'),
      bSpike('w2_16_b1', 10, 9, 64, 1.0, 0.4, 'Frost Hop'),
      revZone('w2_16_r2', 13, 9, 3.5, 'Pit Flip 2'),
      hSpike('w2_16_s1', 16.2, 9, 'Snap Fang'),
    ],
  },
  {
    worldId: 2,
    title: 'Blizzard Trial',
    hint: 'Cool breeze. Hot rage.',
    grid: GRID_LOW_CEILING,
    traps: [
      revZone('w2_17_r1', 3.5, 9, 3, 'Storm Flip'),
      bSpike('w2_17_b1', 8.5, 9, 62, 1.0, 0, 'Ice Spike 1'),
      ceilSlab('w2_17_c1', 10.5, 2, 750, 0.18, 'Blizzard Drop'),
      vPlat('w2_17_vp1', 13, 10, 0.19, 'Crack Ice'),
      fakeDoor('w2_17_fd1', 15.5, 9, 'Decoy Gate'),
    ],
  },
  {
    worldId: 2,
    title: 'Shattered Span',
    hint: 'Blink and the bridge vanishes.',
    grid: GRID_BRIDGE,
    traps: [
      ...bridgePlats('w2_18', 0.18),
      revZone('w2_18_r1', 4.5, 9, 3, 'Span Flip'),
      bSpike('w2_18_b1', 9.2, 9, 60, 1.02, 0.8, 'Span Hop'),
      ceilSlab('w2_18_c1', 12.5, 1, 750, 0.18, 'Final Ice'),
    ],
  },
  {
    worldId: 2,
    title: 'Mirror Labyrinth',
    hint: 'Which door is real? Hint: not that one.',
    grid: GRID_TWIN_STEP,
    traps: [
      revZone('w2_19_r1', 2.5, 8, 3, 'Entry Flip'),
      fakeDoor('w2_19_fd1', 8, 6, 'Mirror 1'),
      ceilSlab('w2_19_c1', 10.5, 1, 750, 0.18, 'Mirror Drop'),
      fakeDoor('w2_19_fd2', 13, 6, 'Mirror 2'),
      bSpike('w2_19_b1', 15.5, 9, 58, 1.02, 0.3, 'Mirror Hop'),
    ],
  },
  {
    worldId: 2,
    title: 'Frost Boss',
    hint: 'Your reward is bragging rights and frostbite.',
    grid: GRID_STAIRS_HIGH,
    traps: [
      vPlat('w2_20_vp1', 7, 7, 0.19, 'Thin Air'),
      revZone('w2_20_r1', 10, 4, 3, 'Crown Flip'),
      bSpike('w2_20_b1', 11.2, 4, 48, 1.0, 0.5, 'Crown Hop'),
      ceilSlab('w2_20_c1', 13, 1, 750, 0.18, 'Glacier Drop'),
      trollDoor('w2_20_td1', 16, 5, 18, 9, 'Frost Exit'),
    ],
  },

  // =========================================================================
  // WORLD 3: HAUNTED FORT (Levels 61-80) — Haunted Emerald / Cursed Gold
  // Easy: 61-65 | Medium: 66-75 | Hard: 76-80
  // =========================================================================
  // --- Easy (61-65) ---
  {
    worldId: 3,
    title: 'Ghost Door',
    hint: 'Even the ghosts are bad hosts.',
    grid: GRID_OPEN_FLOOR,
    traps: [
      fakeDoor('w3_1_fd1', 8, 9, 'Ghost Door 1'),
      fakeDoor('w3_1_fd2', 12.5, 9, 'Ghost Door 2'),
    ],
  },
  {
    worldId: 3,
    title: 'Haunted Gate',
    hint: 'Pick a door. Wrong one.',
    grid: GRID_VALLEY_RUN,
    traps: [
      fakeDoor('w3_2_fd1', 7.5, 9, 'Gate Fake 1'),
      bSpike('w3_2_b1', 9.8, 9, 58, 0.9, 0.3, 'Ghost Hop'),
      fakeDoor('w3_2_fd2', 12, 9, 'Gate Fake 2'),
    ],
  },
  {
    worldId: 3,
    title: 'Cursed Step',
    hint: 'Mind the invisible welcome mat.',
    grid: GRID_FLAT_PIT,
    traps: [
      hSpike('w3_3_s1', 5, 9, 'Curse Fang'),
      vPlat('w3_3_vp1', 8.5, 10, 0.25, 'Hex Tile'),
      fakeDoor('w3_3_fd1', 14.5, 9, 'Hex Door'),
    ],
  },
  {
    worldId: 3,
    title: 'Phantom Run',
    hint: 'The exit definitely moved.',
    grid: GRID_DOUBLE_PIT,
    traps: [
      revZone('w3_4_r1', 8, 9, 4, 'Phantom Flip'),
      trollDoor('w3_4_td1', 15.5, 9, 18, 9, 'Shy Ghost'),
    ],
  },
  {
    worldId: 3,
    title: 'Spooky Hop',
    hint: 'Jump before the fort gets ideas.',
    grid: GRID_TRIPLE_HOP,
    traps: [
      bSpike('w3_5_b1', 8.5, 9, 60, 0.95, 0, 'Spirit 1'),
      ceilSlab('w3_5_c1', 12, 1, 720, 0.19, 'Crypt Slab'),
      hSpike('w3_5_s1', 16, 9, 'Gate Bite'),
    ],
  },
  // --- Medium (66-75) ---
  {
    worldId: 3,
    title: 'Cursed Floor',
    hint: 'Right is left. Logic has left the chat.',
    grid: GRID_OPEN_FLOOR,
    traps: [
      revZone('w3_6_r1', 4, 9, 5, 'Curse Zone 1'),
      bSpike('w3_6_b1', 10.5, 9, 64, 1.05, 0.5, 'Cursed Spike'),
      revZone('w3_6_r2', 12, 9, 5, 'Curse Zone 2'),
      hSpike('w3_6_s1', 15, 9, 'Hidden Curse'),
    ],
  },
  {
    worldId: 3,
    title: 'Illusion Span',
    hint: 'Falling slabs over a disappearing bridge. Fun.',
    grid: GRID_BRIDGE,
    traps: [
      ...bridgePlats('w3_7', 0.19),
      ceilSlab('w3_7_c1', 8.5, 1, 740, 0.18, 'Doom Slab'),
      bSpike('w3_7_b1', 12.6, 9, 58, 1.0, 1.2, 'Hex Hopper'),
      trollDoor('w3_7_td1', 16, 9, 18, 9, 'Phantom Exit'),
    ],
  },
  {
    worldId: 3,
    title: 'Crypt Stairs',
    hint: 'Every step groans louder than you.',
    grid: GRID_STEP_DOWN,
    traps: [
      fakeDoor('w3_8_fd1', 5, 4, 'Top Lie'),
      vPlat('w3_8_vp1', 8, 7, 0.2, 'Bone Step'),
      bSpike('w3_8_b1', 13, 8, 56, 1.0, 0.4, 'Crypt Hop'),
      ceilSlab('w3_8_c1', 15.5, 1, 740, 0.18, 'Crypt Drop'),
    ],
  },
  {
    worldId: 3,
    title: 'Specter Arch',
    hint: 'The arch is haunted. Obviously.',
    grid: GRID_MID_ARCH,
    traps: [
      revZone('w3_9_r1', 7, 6, 4.5, 'Specter Flip'),
      fakeDoor('w3_9_fd1', 10.5, 6, 'Arch Lie'),
      ceilSlab('w3_9_c1', 12.5, 1, 740, 0.18, 'Arch Slam'),
      hSpike('w3_9_s1', 16, 9, 'Arch Bite'),
    ],
  },
  {
    worldId: 3,
    title: 'Double Haunt',
    hint: 'Two pillars, zero safe plans.',
    grid: GRID_TWO_PILLARS,
    traps: [
      ceilSlab('w3_10_c1', 8, 1, 740, 0.18, 'Haunt 1'),
      bSpike('w3_10_b1', 10, 9, 64, 1.05, 0, 'Spirit Hop'),
      fakeDoor('w3_10_fd1', 13.5, 9, 'Spirit Door'),
      ceilSlab('w3_10_c2', 15, 1, 750, 0.18, 'Haunt 2'),
    ],
  },
  {
    worldId: 3,
    title: 'Wraith Canyon',
    hint: 'Don’t look down. Don’t look up either.',
    grid: GRID_CANYON_RUN,
    traps: [
      revZone('w3_11_r1', 7, 8, 4.5, 'Wraith Flip'),
      bSpike('w3_11_b1', 10, 8, 54, 1.04, 0.9, 'Wraith Hop'),
      ceilSlab('w3_11_c1', 14, 1, 750, 0.18, 'Wraith Slam'),
      hSpike('w3_11_s1', 16.5, 9, 'Wraith Bite'),
    ],
  },
  {
    worldId: 3,
    title: 'Poltergeist Hall',
    hint: 'The ceiling definitely hates visitors.',
    grid: GRID_BUNKER_HALL,
    traps: [
      ceilSlab('w3_12_c1', 5, 2, 740, 0.18, 'Ghost Drop 1'),
      revZone('w3_12_r1', 8, 9, 4, 'Hall Flip'),
      ceilSlab('w3_12_c2', 12, 2, 750, 0.17, 'Ghost Drop 2'),
      bSpike('w3_12_b1', 15, 9, 58, 1.05, 0.4, 'Hall Hop'),
    ],
  },
  {
    worldId: 3,
    title: 'Cursed Ridge',
    hint: 'Long walk for a fake exit.',
    grid: GRID_CLIFF_WALK,
    traps: [
      revZone('w3_13_r1', 7.5, 6, 4.2, 'Curse Flip'),
      bSpike('w3_13_b1', 9.5, 6, 50, 1.05, 0.2, 'Ridge Hop'),
      fakeDoor('w3_13_fd1', 14, 6, 'Ridge Fake'),
      ceilSlab('w3_13_c1', 16, 1, 750, 0.18, 'Final Drop'),
    ],
  },
  {
    worldId: 3,
    title: 'Citadel Trick',
    hint: 'Every trap sent its RSVP.',
    grid: GRID_DOUBLE_PIT,
    traps: [
      revZone('w3_14_r1', 3.5, 9, 2.4, 'Trick Flip'),
      ceilSlab('w3_14_c1', 4, 1, 750, 0.17, 'Gate Slab'),
      bSpike('w3_14_b1', 8.8, 9, 68, 1.12, 0, 'Citadel Hop 1'),
      fakeDoor('w3_14_fd1', 11.2, 9, 'Citadel Fake'),
      vPlat('w3_14_vp1', 13, 10, 0.19, 'Last Crack'),
    ],
  },
  {
    worldId: 3,
    title: 'Banshee Steps',
    hint: 'Jump like something is behind you.',
    grid: GRID_TWIN_STEP,
    traps: [
      revZone('w3_15_r1', 7, 6, 3.2, 'Step Curse'),
      bSpike('w3_15_b1', 10.5, 9, 60, 1.08, 0.6, 'Gap Hop'),
      fakeDoor('w3_15_fd1', 12.5, 6, 'Step Fake'),
      ceilSlab('w3_15_c1', 15, 1, 750, 0.17, 'Banshee Slab'),
    ],
  },
  // --- Hard (76-80) ---
  {
    worldId: 3,
    title: 'Haunted Gauntlet',
    hint: 'This room has zero chill.',
    grid: GRID_GAUNTLET_PIT,
    traps: [
      revZone('w3_16_r1', 3.5, 9, 3.5, 'Hex Flip 1'),
      ceilSlab('w3_16_c1', 8.5, 1, 750, 0.17, 'Hex Slam 1'),
      bSpike('w3_16_b1', 10, 9, 66, 1.1, 0.3, 'Hex Hop'),
      fakeDoor('w3_16_fd1', 14, 9, 'Hex Lie'),
      ceilSlab('w3_16_c2', 16, 1, 760, 0.17, 'Hex Slam 2'),
    ],
  },
  {
    worldId: 3,
    title: 'Nightmare Ceiling',
    hint: 'The roof is basically your floor now.',
    grid: GRID_LOW_CEILING,
    traps: [
      ceilSlab('w3_17_c1', 3.5, 2, 760, 0.17, 'Doom 1'),
      revZone('w3_17_r1', 7, 9, 4.5, 'Mind Flip'),
      ceilSlab('w3_17_c2', 9.5, 2, 760, 0.17, 'Doom 2'),
      vPlat('w3_17_vp1', 13, 10, 0.18, 'Ghost Ice'),
      bSpike('w3_17_b1', 16, 9, 62, 1.12, 0.8, 'Doom Hop'),
    ],
  },
  {
    worldId: 3,
    title: 'Ghostly Bridge',
    hint: 'Solid floors are out of budget.',
    grid: GRID_BRIDGE,
    traps: [
      ...bridgePlats('w3_18', 0.17),
      ceilSlab('w3_18_c1', 6, 1, 760, 0.17, 'Phantom Drop 1'),
      bSpike('w3_18_b1', 9.5, 9, 64, 1.12, 0.4, 'Phantom Hop'),
      fakeDoor('w3_18_fd1', 15.8, 9, 'Phantom Fake'),
      trollDoor('w3_18_td1', 16.5, 9, 18, 9, 'Phantom Door'),
    ],
  },
  {
    worldId: 3,
    title: 'Hall of Lies',
    hint: 'Three fake doors? Almost fair.',
    grid: GRID_OPEN_FLOOR,
    traps: [
      fakeDoor('w3_19_fd1', 5.5, 9, 'Lie 1'),
      revZone('w3_19_r1', 7, 9, 7, 'Lie Flip'),
      bSpike('w3_19_b1', 9, 9, 66, 1.14, 0, 'Lie Hop 1'),
      fakeDoor('w3_19_fd2', 11.5, 9, 'Lie 2'),
      bSpike('w3_19_b2', 14, 9, 64, 1.15, 1.6, 'Lie Hop 2'),
      fakeDoor('w3_19_fd3', 16, 9, 'Lie 3'),
    ],
  },
  {
    worldId: 3,
    title: 'Grand Betrayal',
    hint: 'Final exam. Nobody passed on try one.',
    grid: GRID_STAIRS_HIGH,
    traps: [
      hSpike('w3_20_s1', 4.5, 7, 'Stair Fang'),
      vPlat('w3_20_vp1', 7, 7, 0.2, 'Final Glass'),
      revZone('w3_20_r1', 10, 4, 3, 'Crown Flip'),
      bSpike('w3_20_b1', 11.2, 4, 50, 1.08, 0.4, 'High Hopper'),
      ceilSlab('w3_20_c1', 13, 1, 760, 0.17, 'Boss Ceiling'),
      trollDoor('w3_20_td1', 16, 5, 18, 9, 'Crown Door'),
      fakeDoor('w3_20_fd1', 16, 9, 'Decoy Landing'),
    ],
  },
];

export const LEVELS: LevelDef[] = RAW_LEVELS.map((spec, idx) => ({
  id: `lvl_${idx + 1}`,
  index: idx,
  worldId: spec.worldId,
  title: spec.title,
  hint: spec.hint,
  cols: GRID_COLS,
  rows: GRID_ROWS,
  grid: spec.grid,
  traps: spec.traps,
}));

// Deterministic hash for Daily Challenge seed (YYYY-MM-DD)
function hashString(str: string): number {
  let h = 2166136261;
  for (let i = 0; i < str.length; i++) {
    h ^= str.charCodeAt(i);
    h = Math.imul(h, 16777619);
  }
  return h >>> 0;
}

const DAILY_GRIDS = [
  GRID_FLAT_PIT,
  GRID_DOUBLE_PIT,
  GRID_OPEN_FLOOR,
  GRID_VALLEY_RUN,
  GRID_TRIPLE_HOP,
  GRID_CANYON_RUN,
];

export function generateDailyChallengeLevel(dateStr: string): LevelDef {
  const seed = hashString(`bewafa_daily_${dateStr}`);
  const worldId = seed % WORLD_THEMES.length;
  const grid = DAILY_GRIDS[(seed >>> 3) % DAILY_GRIDS.length];
  const revCol = 6 + ((seed >>> 5) % 4);
  const bsCol = 8.5 + ((seed >>> 7) % 3) * 0.8;
  const fakeCol = 11.5 + ((seed >>> 9) % 3);
  const ceilCol = 13 + ((seed >>> 11) % 2) * 1.2;

  const traps: TrapDef[] = [
    revZone(`daily_rev_${dateStr}`, revCol, 9, 3.5, 'Daily Flip'),
    bSpike(
      `daily_bs_${dateStr}`,
      bsCol,
      9,
      54 + (seed % 16),
      0.85 + ((seed >>> 4) % 4) * 0.08,
      (seed % 314) / 100,
      'Daily Hopper'
    ),
    fakeDoor(`daily_fd_${dateStr}`, fakeCol, 9, 'Daily Fake Door'),
    ceilSlab(
      `daily_ceil_${dateStr}`,
      ceilCol,
      1,
      660 + (seed % 70),
      0.2,
      'Daily Slab'
    ),
  ];

  if (grid === GRID_FLAT_PIT) {
    traps.push(vPlat(`daily_vp_${dateStr}`, 8.5, 10, 0.24, 'Daily Bridge'));
  } else if (grid === GRID_DOUBLE_PIT) {
    traps.push(vPlat(`daily_vp_${dateStr}`, 13, 10, 0.23, 'Daily Bridge'));
  }

  return {
    id: `daily_${dateStr}`,
    index: -1,
    worldId,
    title: `Daily Challenge (${dateStr})`,
    hint: '1 shot today. Win for a badge & streak!',
    cols: GRID_COLS,
    rows: GRID_ROWS,
    grid,
    traps,
    isDaily: true,
    dailyDate: dateStr,
  };
}
