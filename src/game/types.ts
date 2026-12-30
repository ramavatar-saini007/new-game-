export type GamePhase = 'TITLE_MENU' | 'PLAYING' | 'PAUSED' | 'DEAD' | 'LEVEL_CLEAR' | 'VICTORY';

export type TrapKind =
  | 'falling_ceiling'
  | 'vanishing_platform'
  | 'hidden_spike'
  | 'troll_goal';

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
  | 'DODGED';

export interface TrapDef {
  id: string;
  kind: TrapKind;
  col: number;
  row: number;
  wCols?: number; // default 1
  hRows?: number; // default 1
  // Trigger rectangle in tile coordinates (optional; defaults vary by trap)
  triggerCol?: number;
  triggerRow?: number;
  triggerW?: number;
  triggerH?: number;
  shakeDuration?: number; // seconds
  fallSpeed?: number; // px/s
  crumbleDelay?: number; // seconds before disappearing
  spikeDir?: 'up' | 'down';
  // For troll_goal
  dodgeToCol?: number;
  dodgeToRow?: number;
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
  progress: number; // 0..1 for spike pop or dodge slide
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
  titleHi: string;
  titleEn: string;
  hintHi: string;
  cols: number;
  rows: number;
  grid: string[]; // '#' brick, '=' stone cap, 'S' static spike, 'P' player spawn, 'G' goal
  traps: TrapDef[];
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
  levelTitleHi: string;
  levelTitleEn: string;
  levelHintHi: string;
  deaths: number;
  levelDeaths: number;
  elapsedSec: number;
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
