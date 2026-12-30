export type GamePhase = 'TITLE_MENU' | 'PLAYING' | 'PAUSED' | 'DEAD' | 'LEVEL_CLEAR' | 'VICTORY';

export type TrapKind =
  | 'falling_ceiling'
  | 'vanishing_platform'
  | 'hidden_spike'
  | 'troll_goal'
  | 'reverse_floor'
  | 'fake_door'
  | 'bouncing_spike';

export type TrapState =
  | 'ARMED'
  | 'SHAKING'
  | 'FALLING'
  | 'LANDED'
  | 'SOLID'
  | 'CRACKING'
  | 'GONE'
  | 'HIDDEN'
  | 'POPPING'
  | 'EXPOSED'
  | 'IDLE'
  | 'DODGED'
  | 'BOUNCING';

export interface WorldTheme {
  id: number; // 0..3
  name: string;
  bg: string;
  masonry: string;
  brick: string;
  brickTop: string;
  brickTopHighlight: string;
  brickShadow: string;
  mortar: string;
  ceilingBody: string;
  ceilingTrim: string;
  danger: string;
  doorFrame: string;
  doorGlow: string;
  accentHex: string;
}

export interface TrapDef {
  id: string;
  kind: TrapKind;
  col: number;
  row: number;
  wCols?: number; // default 1
  hRows?: number; // default 1
  triggerCol?: number;
  triggerRow?: number;
  triggerW?: number;
  triggerH?: number;
  shakeDuration?: number;
  fallSpeed?: number;
  crumbleDelay?: number;
  spikeDir?: 'up' | 'down';
  // For troll_goal
  dodgeToCol?: number;
  dodgeToRow?: number;
  // For bouncing_spike
  hopHeight?: number; // pixels
  hopSpeed?: number; // cycles per second
  phaseOffset?: number; // radians
  label?: string;
}

export interface TrapRuntime {
  def: TrapDef;
  state: TrapState;
  x: number;
  y: number;
  w: number;
  h: number;
  vx: number;
  vy: number;
  timer: number;
  progress: number;
  startX: number;
  startY: number;
  targetX: number;
  targetY: number;
  hasTriggered: boolean;
  shakeOffsetX: number;
  shakeOffsetY: number;
}

export interface LevelDef {
  id: string;
  index: number;
  worldId: number; // 0..3
  title: string;
  hint: string;
  cols: number;
  rows: number;
  grid: string[]; // '#' brick, '=' stone cap, 'S' static spike, 'P' player spawn, 'G' goal
  traps: TrapDef[];
  isDaily?: boolean;
  dailyDate?: string;
}

export interface PlayerState {
  x: number;
  y: number;
  w: number;
  h: number;
  vx: number;
  vy: number;
  facing: 1 | -1;
  onGround: boolean;
  coyoteTimer: number;
  jumpBufferTimer: number;
  jumpCount: number;
  runCycle: number;
  squashX: number;
  squashY: number;
  blinkTimer: number;
  dead: boolean;
  deathSpin: number;
  deathReason: string;
}

export interface Particle {
  x: number;
  y: number;
  vx: number;
  vy: number;
  size: number;
  color: string;
  life: number;
  maxLife: number;
  gravity: number;
}

export interface PlatformerSnapshot {
  phase: GamePhase;
  levelIndex: number;
  levelCount: number;
  worldId: number;
  isDaily: boolean;
  levelTitle: string;
  levelHint: string;
  deaths: number;
  levelDeaths: number;
  elapsedSec: number;
  levelElapsedSec: number;
  isFinalLevel: boolean;
  controlsReversed: boolean;
  bestDeaths: number | null;
  muted: boolean;
  lastTaunt: string;
  activeTraps: Array<{
    id: string;
    kind: TrapKind;
    state: TrapState;
    label: string;
    col: number;
    row: number;
  }>;
  playerPos: {
    x: number;
    y: number;
    col: number;
    row: number;
    onGround: boolean;
    jumpCount: number;
    maxJumps: number;
  };
}
