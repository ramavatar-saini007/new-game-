import { retroAudio } from './audio';
import { GRID_COLS, GRID_ROWS, LEVELS, TAUNTS_EN, TILE_SIZE, WORLD_THEMES } from './levels';
import { getCharacterById, type CharacterDef } from './store';
import type {
  GamePhase,
  LevelDef,
  Particle,
  PlatformerSnapshot,
  PlayerState,
  TrapDef,
  TrapRuntime,
  WorldTheme,
} from './types';

const LOGICAL_W = GRID_COLS * TILE_SIZE; // 640
const LOGICAL_H = GRID_ROWS * TILE_SIZE; // 384

// Tuned platformer physics (verified reachable: maxH ≈ 2.78 tiles, flatReach ≈ 4.6 tiles)
const MOVE_SPEED = 215;
const GROUND_ACCEL = 2100;
const GROUND_FRICTION = 2400;
const AIR_ACCEL = 1500;
const AIR_DRAG = 500;
const GRAVITY = 1520;
const JUMP_VEL = -520;
const MAX_JUMPS = 1;
const COYOTE_TIME = 0.095;
const JUMP_BUFFER = 0.115;

const STORAGE_KEY_BEST = 'bewafa_floor_best_deaths_v1';

interface SolidBox {
  x: number;
  y: number;
  w: number;
  h: number;
  source?: 'tile' | 'ceiling' | 'platform';
}

function aabbOverlap(
  ax: number,
  ay: number,
  aw: number,
  ah: number,
  bx: number,
  by: number,
  bw: number,
  bh: number
): boolean {
  return ax < bx + bw && ax + aw > bx && ay < by + bh && ay + ah > by;
}

export class RageBaitEngine {
  private canvas: HTMLCanvasElement | null = null;
  private ctx: CanvasRenderingContext2D | null = null;
  private rafId: number | null = null;
  private lastTs = 0;
  private onSnapshot: (snap: PlatformerSnapshot) => void;
  private snapAccum = 0;

  public phase: GamePhase = 'TITLE_MENU';
  public levelIndex = 0;
  public deaths = 0;
  public levelDeaths = 0;
  public elapsedSec = 0;
  public levelElapsedSec = 0;
  public bestDeaths: number | null = null;
  public lastTaunt = '';

  private level: LevelDef = LEVELS[0];
  private worldTheme: WorldTheme = WORLD_THEMES[0];
  private customLevel: LevelDef | null = null;
  private controlsReversed = false;
  private animTime = 0;
  private solidTiles: SolidBox[] = [];
  private staticSpikes: Array<{ x: number; y: number; w: number; h: number }> = [];
  private spawnPos = { x: 64, y: 288 };
  private goalRect = { x: 576, y: 288, w: TILE_SIZE, h: TILE_SIZE };
  private traps: TrapRuntime[] = [];
  private particles: Particle[] = [];
  private player: PlayerState;

  private keys = new Set<string>();
  private virtualMoveX = 0; // -1..1 from virtual joystick/pad
  private jumpHeld = false;
  private jumpPressedQueued = false;
  private shakeTime = 0;
  private shakeMag = 0;
  private hitstopTimer = 0;
  private deathTimer = 0;
  private clearTimer = 0;
  private clearInputGuard = 0;
  private tauntTimer = 0;
  private activeCharacter: CharacterDef = getCharacterById('classic');
  private customTaunts: string[] = TAUNTS_EN;
  private onDeathCallback?: () => void;
  private onLevelClearCallback?: (
    levelIndex: number,
    levelDeaths: number,
    levelElapsedSec: number,
    isFinalLevel: boolean,
    isDaily: boolean
  ) => void;

  constructor(
    onSnapshot: (snap: PlatformerSnapshot) => void,
    hooks?: {
      onDeath?: () => void;
      onLevelClear?: (
        levelIndex: number,
        levelDeaths: number,
        levelElapsedSec: number,
        isFinalLevel: boolean,
        isDaily: boolean
      ) => void;
    }
  ) {
    this.onSnapshot = onSnapshot;
    this.onDeathCallback = hooks?.onDeath;
    this.onLevelClearCallback = hooks?.onLevelClear;
    try {
      const saved = localStorage.getItem(STORAGE_KEY_BEST);
      if (saved !== null) this.bestDeaths = Number(saved);
    } catch {
      this.bestDeaths = null;
    }
    this.player = this.createPlayer(64, 288);
    this.loadLevel(0, 'TITLE_MENU');
  }

  setTaunts(list: string[]): void {
    if (list.length > 0) this.customTaunts = list;
  }

  setCharacter(characterId: string): void {
    this.activeCharacter = getCharacterById(characterId);
    this.render();
  }

  setVirtualMoveX(axis: number): void {
    this.virtualMoveX = Math.max(-1, Math.min(1, axis));
  }

  pressVirtualJump(): void {
    if (!this.jumpHeld) this.jumpPressedQueued = true;
    this.jumpHeld = true;
  }

  releaseVirtualJump(): void {
    this.jumpHeld = this.keys.has('ArrowUp') || this.keys.has('KeyW') || this.keys.has('Space');
  }

  private createPlayer(x: number, y: number): PlayerState {
    return {
      x,
      y,
      w: 20,
      h: 26,
      vx: 0,
      vy: 0,
      facing: 1,
      onGround: false,
      coyoteTimer: 0,
      jumpBufferTimer: 0,
      jumpCount: 0,
      runCycle: 0,
      squashX: 1,
      squashY: 1,
      blinkTimer: 2.2,
      dead: false,
      deathSpin: 0,
      deathReason: '',
    };
  }

  attachCanvas(canvas: HTMLCanvasElement): void {
    this.canvas = canvas;
    canvas.width = LOGICAL_W;
    canvas.height = LOGICAL_H;
    this.ctx = canvas.getContext('2d');
    if (this.ctx) {
      this.ctx.imageSmoothingEnabled = false;
    }
    this.render();
  }

  handleResize(): void {
    if (!this.canvas) return;
    if (this.canvas.width !== LOGICAL_W || this.canvas.height !== LOGICAL_H) {
      this.canvas.width = LOGICAL_W;
      this.canvas.height = LOGICAL_H;
    }
    if (this.ctx) {
      this.ctx.imageSmoothingEnabled = false;
    }
    this.render();
  }

  startLoop(): void {
    if (this.rafId !== null) return;
    this.lastTs = performance.now();
    const tick = (now: number) => {
      const rawDt = (now - this.lastTs) / 1000;
      this.lastTs = now;
      const dt = Math.min(rawDt, 0.045);

      this.update(dt);
      this.render();

      this.snapAccum += rawDt;
      if (this.snapAccum >= 0.08) {
        this.snapAccum = 0;
        this.emitSnapshot();
      }

      this.rafId = requestAnimationFrame(tick);
    };
    this.rafId = requestAnimationFrame(tick);
    this.emitSnapshot();
  }

  stopLoop(): void {
    if (this.rafId !== null) {
      cancelAnimationFrame(this.rafId);
      this.rafId = null;
    }
  }

  startGame(levelIdx = 0): void {
    this.customLevel = null;
    this.deaths = 0;
    this.levelDeaths = 0;
    this.elapsedSec = 0;
    this.levelElapsedSec = 0;
    this.loadLevel(levelIdx, 'PLAYING');
  }

  selectLevel(levelIdx: number): void {
    this.customLevel = null;
    this.levelDeaths = 0;
    this.levelElapsedSec = 0;
    this.loadLevel(levelIdx, 'PLAYING');
  }

  startCustomLevel(level: LevelDef): void {
    this.customLevel = level;
    this.levelDeaths = 0;
    this.levelElapsedSec = 0;
    this.loadLevel(0, 'PLAYING');
  }

  restartLevel(): void {
    this.loadLevel(this.levelIndex, 'PLAYING');
  }

  replayCurrentLevel(): void {
    this.levelDeaths = 0;
    this.levelElapsedSec = 0;
    this.loadLevel(this.levelIndex, 'PLAYING');
  }

  nextLevel(): void {
    if (this.customLevel) return;
    if (this.levelIndex + 1 < LEVELS.length) {
      this.levelDeaths = 0;
      this.levelElapsedSec = 0;
      this.loadLevel(this.levelIndex + 1, 'PLAYING');
    } else {
      this.phase = 'VICTORY';
      this.emitSnapshot();
    }
  }

  restartAll(): void {
    this.customLevel = null;
    this.deaths = 0;
    this.levelDeaths = 0;
    this.elapsedSec = 0;
    this.levelElapsedSec = 0;
    this.loadLevel(0, 'PLAYING');
  }

  skipLevel(): void {
    if (this.customLevel) return;
    this.levelDeaths = 0;
    this.levelElapsedSec = 0;
    this.clearInputs();
    this.virtualMoveX = 0;
    if (this.levelIndex + 1 < LEVELS.length) {
      this.loadLevel(this.levelIndex + 1, 'PLAYING');
    } else {
      this.phase = 'VICTORY';
      this.emitSnapshot();
    }
  }

  toggleMute(): void {
    retroAudio.muted = !retroAudio.muted;
    this.emitSnapshot();
  }

  setTouchInput(control: 'left' | 'right' | 'jump', pressed: boolean): void {
    const code = control === 'left' ? 'ArrowLeft' : control === 'right' ? 'ArrowRight' : 'Space';
    if (pressed) this.keyDown(code);
    else this.keyUp(code);
  }

  keyDown(code: string): void {
    if (code === 'KeyR' && (this.phase === 'PLAYING' || this.phase === 'DEAD')) {
      this.restartLevel();
      return;
    }
    if (code === 'Enter' || code === 'Space') {
      if (this.phase === 'TITLE_MENU') {
        this.startGame(this.levelIndex);
        return;
      }
      if (this.phase === 'DEAD') {
        this.restartLevel();
        return;
      }
      if (this.phase === 'LEVEL_CLEAR' && this.clearInputGuard <= 0) {
        if (this.levelIndex + 1 < LEVELS.length) {
          this.nextLevel();
        }
        return;
      }
      if (this.phase === 'VICTORY') {
        this.restartAll();
        return;
      }
    }
    if (code === 'ArrowUp' || code === 'KeyW' || code === 'Space') {
      if (!this.jumpHeld) {
        this.jumpPressedQueued = true;
      }
      this.jumpHeld = true;
    }
    this.keys.add(code);
  }

  keyUp(code: string): void {
    this.keys.delete(code);
    if (
      code === 'ArrowUp' ||
      code === 'KeyW' ||
      code === 'Space'
    ) {
      this.jumpHeld =
        this.keys.has('ArrowUp') || this.keys.has('KeyW') || this.keys.has('Space');
    }
  }

  clearInputs(): void {
    this.keys.clear();
    this.jumpHeld = false;
    this.jumpPressedQueued = false;
  }

  private loadLevel(index: number, nextPhase: GamePhase, preserveEffects = false): void {
    if (this.customLevel) {
      this.levelIndex = -1;
      this.level = this.customLevel;
    } else {
      const safeIdx = ((index % LEVELS.length) + LEVELS.length) % LEVELS.length;
      this.levelIndex = safeIdx;
      this.level = LEVELS[safeIdx];
    }
    this.worldTheme = WORLD_THEMES[this.level.worldId] ?? WORLD_THEMES[0];
    this.controlsReversed = false;
    this.phase = nextPhase;
    this.solidTiles = [];
    this.staticSpikes = [];
    if (!preserveEffects) {
      this.particles = [];
      this.shakeTime = 0;
      this.shakeMag = 0;
    }
    this.traps = [];
    this.hitstopTimer = 0;
    this.deathTimer = 0;
    this.clearTimer = 0;
    this.jumpPressedQueued = false;

    for (let r = 0; r < this.level.rows; r++) {
      const rowStr = this.level.grid[r] ?? '';
      for (let c = 0; c < this.level.cols; c++) {
        const ch = rowStr[c] ?? '.';
        const x = c * TILE_SIZE;
        const y = r * TILE_SIZE;
        if (ch === '#' || ch === '=') {
          this.solidTiles.push({ x, y, w: TILE_SIZE, h: TILE_SIZE, source: 'tile' });
        } else if (ch === 'S') {
          this.staticSpikes.push({ x: x + 4, y: y + 12, w: TILE_SIZE - 8, h: TILE_SIZE - 12 });
        } else if (ch === 'P') {
          this.spawnPos = { x: x + 6, y: y + (TILE_SIZE - 26) };
        } else if (ch === 'G') {
          this.goalRect = { x, y, w: TILE_SIZE, h: TILE_SIZE };
        }
      }
    }

    for (const def of this.level.traps) {
      this.traps.push(this.initTrap(def));
    }

    this.player = this.createPlayer(this.spawnPos.x, this.spawnPos.y);
    this.emitSnapshot();
  }

  private initTrap(def: TrapDef): TrapRuntime {
    const w = (def.wCols ?? 1) * TILE_SIZE;
    const h = (def.hRows ?? 1) * TILE_SIZE;
    const x = def.col * TILE_SIZE;
    const y = def.row * TILE_SIZE;
    let initialState: TrapRuntime['state'] = 'ARMED';
    if (def.kind === 'vanishing_platform') initialState = 'SOLID';
    else if (def.kind === 'hidden_spike') initialState = 'HIDDEN';
    else if (def.kind === 'troll_goal' || def.kind === 'fake_door' || def.kind === 'reverse_floor') {
      initialState = 'IDLE';
    } else if (def.kind === 'bouncing_spike') {
      initialState = 'BOUNCING';
    }

    return {
      def,
      state: initialState,
      x,
      y,
      w,
      h,
      vx: 0,
      vy: 0,
      timer: 0,
      progress: 0,
      startX: x,
      startY: y,
      targetX: (def.dodgeToCol ?? def.col) * TILE_SIZE,
      targetY: (def.dodgeToRow ?? def.row) * TILE_SIZE,
      hasTriggered: false,
      shakeOffsetX: 0,
      shakeOffsetY: 0,
    };
  }

  private spawnBurst(x: number, y: number, color: string, count: number, speed = 170): void {
    for (let i = 0; i < count; i++) {
      const ang = Math.random() * Math.PI * 2;
      const spd = (0.3 + Math.random() * 0.85) * speed;
      this.particles.push({
        x,
        y,
        vx: Math.cos(ang) * spd,
        vy: Math.sin(ang) * spd - 65,
        size: 3 + Math.floor(Math.random() * 4),
        color,
        life: 0.35 + Math.random() * 0.35,
        maxLife: 0.7,
        gravity: 680,
      });
    }
  }

  private addShake(mag: number, duration: number): void {
    this.shakeMag = Math.max(this.shakeMag, mag);
    this.shakeTime = Math.max(this.shakeTime, duration);
  }

  private killPlayer(reason: string, customTaunt?: string): void {
    if (this.player.dead || this.phase !== 'PLAYING') return;
    const deathX = this.player.x + this.player.w / 2;
    const deathY = this.player.y + this.player.h / 2;
    this.player.dead = true;
    this.player.deathReason = reason;
    this.deaths++;
    this.levelDeaths++;
    this.onDeathCallback?.();
    this.lastTaunt =
      customTaunt ?? this.customTaunts[(this.deaths - 1) % this.customTaunts.length];
    this.tauntTimer = 2.6;
    retroAudio.die();
    // Big juicy red & world-accent pixel death burst preserved right across instant respawn
    this.spawnBurst(deathX, deathY, this.worldTheme.danger, 22, 260);
    this.spawnBurst(deathX, deathY, this.worldTheme.accentHex, 10, 190);
    this.spawnBurst(deathX, deathY, '#f4f0ff', 10, 210);
    // Hard instant screen shake
    this.addShake(14, 0.34);
    // ZERO-WAIT INSTANT RESPAWN back to start tile while shake, burst, and taunt play!
    this.loadLevel(this.levelIndex, 'PLAYING', true);
    this.emitSnapshot();
  }

  private update(dt: number): void {
    if (this.shakeTime > 0) {
      this.shakeTime = Math.max(0, this.shakeTime - dt);
      if (this.shakeTime === 0) this.shakeMag = 0;
    }
    if (this.tauntTimer > 0) {
      this.tauntTimer = Math.max(0, this.tauntTimer - dt);
    }

    // Update particles even during hitstop/death
    for (const pt of this.particles) {
      pt.life -= dt;
      pt.vy += pt.gravity * dt;
      pt.x += pt.vx * dt;
      pt.y += pt.vy * dt;
    }
    this.particles = this.particles.filter((p) => p.life > 0);

    if (this.hitstopTimer > 0) {
      this.hitstopTimer -= dt;
      return;
    }

    if (this.phase === 'DEAD') {
      this.player.vy += 1200 * dt;
      this.player.x += this.player.vx * dt;
      this.player.y += this.player.vy * dt;
      this.player.deathSpin += dt * 11;
      this.deathTimer -= dt;
      if (this.deathTimer <= 0) {
        this.restartLevel();
      }
      return;
    }

    if (this.phase === 'LEVEL_CLEAR') {
      if (this.clearInputGuard > 0) {
        this.clearInputGuard = Math.max(0, this.clearInputGuard - dt);
      }
      // Auto-advance to Victory screen after a brief celebratory burst ONLY on the final level.
      // For levels 1..3, remain in LEVEL_CLEAR so the popup stays visible until the player chooses Next/Replay/Home.
      if (this.levelIndex + 1 >= LEVELS.length) {
        this.clearTimer -= dt;
        if (this.clearTimer <= 0) {
          this.phase = 'VICTORY';
          if (this.bestDeaths === null || this.deaths < this.bestDeaths) {
            this.bestDeaths = this.deaths;
            try {
              localStorage.setItem(STORAGE_KEY_BEST, String(this.deaths));
            } catch {
              // ignore storage error
            }
          }
          this.emitSnapshot();
        }
      }
      return;
    }

    if (this.phase !== 'PLAYING') {
      // Gentle idle blink on title screen
      this.player.blinkTimer -= dt;
      if (this.player.blinkTimer < -0.15) this.player.blinkTimer = 2.4 + Math.random() * 1.5;
      return;
    }

    this.elapsedSec += dt;
    this.levelElapsedSec += dt;
    this.animTime += dt;

    // 1. Update traps & gather dynamic solids
    this.updateTraps(dt);

    const dynamicSolids: SolidBox[] = [...this.solidTiles];
    for (const tr of this.traps) {
      if (tr.def.kind === 'vanishing_platform' && (tr.state === 'SOLID' || tr.state === 'CRACKING')) {
        dynamicSolids.push({ x: tr.x, y: tr.y, w: tr.w, h: tr.h, source: 'platform' });
      }
      if (tr.def.kind === 'falling_ceiling') {
        dynamicSolids.push({ x: tr.x, y: tr.y, w: tr.w, h: tr.h, source: 'ceiling' });
      }
    }

    // 2. Player movement (coyote time + jump buffer + reverse_floor flip)
    const p = this.player;
    this.controlsReversed = this.traps.some(
      (tr) =>
        tr.def.kind === 'reverse_floor' &&
        aabbOverlap(p.x, p.y, p.w, p.h, tr.x, tr.y, tr.w, tr.h)
    );

    const left = this.keys.has('ArrowLeft') || this.keys.has('KeyA');
    const right = this.keys.has('ArrowRight') || this.keys.has('KeyD');
    const keyDir = (right ? 1 : 0) - (left ? 1 : 0);
    const rawMoveDir = keyDir !== 0 ? keyDir : this.virtualMoveX;
    const moveDir = this.controlsReversed ? -rawMoveDir : rawMoveDir;

    if (moveDir !== 0) p.facing = moveDir > 0 ? 1 : -1;

    const accel = p.onGround ? GROUND_ACCEL : AIR_ACCEL;
    const decel = p.onGround ? GROUND_FRICTION : AIR_DRAG;
    if (moveDir !== 0) {
      p.vx += moveDir * accel * dt;
      if (Math.abs(p.vx) > MOVE_SPEED) p.vx = Math.sign(p.vx) * MOVE_SPEED;
    } else {
      const drop = decel * dt;
      if (Math.abs(p.vx) <= drop) p.vx = 0;
      else p.vx -= Math.sign(p.vx) * drop;
    }

    if (p.onGround) {
      p.coyoteTimer = COYOTE_TIME;
      p.jumpCount = 0;
    } else {
      p.coyoteTimer = Math.max(0, p.coyoteTimer - dt);
    }

    if (this.jumpPressedQueued) {
      p.jumpBufferTimer = JUMP_BUFFER;
      this.jumpPressedQueued = false;
    } else {
      p.jumpBufferTimer = Math.max(0, p.jumpBufferTimer - dt);
    }

    if (p.jumpBufferTimer > 0) {
      // Strictly SINGLE JUMP: only allowed from ground or within coyote time
      if (p.coyoteTimer > 0 && p.jumpCount < MAX_JUMPS) {
        p.vy = JUMP_VEL;
        p.onGround = false;
        p.coyoteTimer = 0;
        p.jumpBufferTimer = 0;
        p.jumpCount = 1;
        p.squashX = 0.78;
        p.squashY = 1.24;
        retroAudio.jump();
        this.spawnBurst(p.x + p.w / 2, p.y + p.h, '#d6c7a9', 6, 85);
      }
    }

    // Variable jump cut when releasing jump early
    if (!this.jumpHeld && p.vy < -180) {
      p.vy *= 0.84;
    }

    p.vy = Math.min(760, p.vy + GRAVITY * dt);

    // Horizontal collision resolution
    p.x += p.vx * dt;
    for (const s of dynamicSolids) {
      if (aabbOverlap(p.x, p.y, p.w, p.h, s.x, s.y, s.w, s.h)) {
        if (p.vx > 0) p.x = s.x - p.w;
        else if (p.vx < 0) p.x = s.x + s.w;
        p.vx = 0;
      }
    }

    // Vertical collision resolution
    const wasOnGround = p.onGround;
    p.onGround = false;
    p.y += p.vy * dt;
    for (const s of dynamicSolids) {
      if (aabbOverlap(p.x, p.y, p.w, p.h, s.x, s.y, s.w, s.h)) {
        if (p.vy >= 0) {
          p.y = s.y - p.h;
          p.vy = 0;
          p.onGround = true;
          p.jumpCount = 0;
          if (!wasOnGround) {
            p.squashX = 1.22;
            p.squashY = 0.8;
            retroAudio.land();
          }
          // Trigger vanishing platform on landing!
          if (s.source === 'platform') {
            const vp = this.traps.find(
              (tr) => tr.def.kind === 'vanishing_platform' && tr.x === s.x && tr.y === s.y
            );
            if (vp && vp.state === 'SOLID') {
              vp.state = 'CRACKING';
              vp.timer = vp.def.crumbleDelay ?? 0.18;
              retroAudio.crumble();
            }
          }
        } else {
          p.y = s.y + s.h;
          p.vy = 0;
        }
      }
    }

    // Smooth squash & stretch recovery
    p.squashX += (1 - p.squashX) * Math.min(1, dt * 14);
    p.squashY += (1 - p.squashY) * Math.min(1, dt * 14);
    if (p.onGround && Math.abs(p.vx) > 20) p.runCycle += dt * 14;
    else p.runCycle = 0;

    p.blinkTimer -= dt;
    if (p.blinkTimer < -0.14) p.blinkTimer = 2.6 + Math.random() * 1.4;

    // 3. Pit fall death
    if (p.y > LOGICAL_H + 10) {
      this.killPlayer('Pit');
      return;
    }

    // 4. Hazard checks (static spikes + exposed/popping hidden spikes + falling ceiling crush)
    for (const sp of this.staticSpikes) {
      if (aabbOverlap(p.x + 2, p.y + 2, p.w - 4, p.h - 2, sp.x, sp.y, sp.w, sp.h)) {
        this.killPlayer('Spike');
        return;
      }
    }

    for (const tr of this.traps) {
      if (tr.def.kind === 'hidden_spike' && (tr.state === 'POPPING' || tr.state === 'EXPOSED')) {
        const height = tr.h * Math.max(0.45, tr.progress);
        const sy = tr.y + tr.h - height;
        if (aabbOverlap(p.x + 3, p.y + 2, p.w - 6, p.h - 2, tr.x + 5, sy + 4, tr.w - 10, height - 4)) {
          this.killPlayer(tr.def.label ?? 'Hidden Spike');
          return;
        }
      }
      if (tr.def.kind === 'bouncing_spike') {
        if (aabbOverlap(p.x + 4, p.y + 3, p.w - 8, p.h - 4, tr.x + 6, tr.y + 10, tr.w - 12, tr.h - 10)) {
          this.killPlayer(tr.def.label ?? 'Bouncing Spike');
          return;
        }
      }
      if (tr.def.kind === 'fake_door' && tr.state === 'IDLE') {
        if (aabbOverlap(p.x, p.y, p.w, p.h, tr.x + 4, tr.y + 2, tr.w - 8, tr.h - 2)) {
          retroAudio.trollHop();
          this.spawnBurst(tr.x + 16, tr.y + 16, '#ff2e54', 18, 220);
          this.killPlayer('Fake Door', "Plot twist! That door was fake.");
          return;
        }
      }
      if (tr.def.kind === 'falling_ceiling' && tr.state === 'FALLING') {
        if (aabbOverlap(p.x + 2, p.y + 2, p.w - 4, p.h - 4, tr.x + 2, tr.y + 2, tr.w - 4, tr.h)) {
          this.killPlayer(tr.def.label ?? 'Falling Ceiling');
          return;
        }
      }
    }

    // 5. Goal check
    if (
      aabbOverlap(
        p.x,
        p.y,
        p.w,
        p.h,
        this.goalRect.x + 4,
        this.goalRect.y + 2,
        this.goalRect.w - 8,
        this.goalRect.h - 2
      )
    ) {
      const isDaily = Boolean(this.customLevel?.isDaily);
      const isFinal = !isDaily && this.levelIndex + 1 >= LEVELS.length;
      this.phase = 'LEVEL_CLEAR';
      this.clearTimer = isFinal ? 0.55 : 0;
      this.clearInputGuard = 0.4;
      this.clearInputs();
      this.virtualMoveX = 0;
      this.onLevelClearCallback?.(
        this.levelIndex,
        this.levelDeaths,
        this.levelElapsedSec,
        isFinal,
        isDaily
      );
      retroAudio.win();
      this.spawnBurst(this.goalRect.x + 16, this.goalRect.y + 14, this.worldTheme.accentHex, 24, 220);
      this.spawnBurst(this.goalRect.x + 16, this.goalRect.y + 14, '#ffffff', 16, 190);
      this.emitSnapshot();
    }
  }

  private getTriggerRect(tr: TrapRuntime): SolidBox {
    const d = tr.def;
    return {
      x: (d.triggerCol ?? d.col) * TILE_SIZE,
      y: (d.triggerRow ?? d.row) * TILE_SIZE,
      w: (d.triggerW ?? 1) * TILE_SIZE,
      h: (d.triggerH ?? 1) * TILE_SIZE,
    };
  }

  private updateTraps(dt: number): void {
    const p = this.player;

    for (const tr of this.traps) {
      tr.shakeOffsetX = 0;
      tr.shakeOffsetY = 0;
      const trig = this.getTriggerRect(tr);
      const insideTrigger = aabbOverlap(p.x, p.y, p.w, p.h, trig.x, trig.y, trig.w, trig.h);

      if (tr.def.kind === 'falling_ceiling') {
        if (tr.state === 'ARMED' && insideTrigger) {
          tr.state = 'SHAKING';
          tr.timer = tr.def.shakeDuration ?? 0.16;
          tr.hasTriggered = true;
          this.spawnBurst(tr.x + tr.w / 2, tr.y + tr.h, '#c4ae88', 6, 65);
        } else if (tr.state === 'SHAKING') {
          tr.timer -= dt;
          tr.shakeOffsetX = (Math.random() - 0.5) * 4;
          tr.shakeOffsetY = (Math.random() - 0.5) * 2;
          if (tr.timer <= 0) {
            tr.state = 'FALLING';
            tr.vy = tr.def.fallSpeed ?? 660;
          }
        } else if (tr.state === 'FALLING') {
          tr.y += tr.vy * dt;
          for (const s of this.solidTiles) {
            if (aabbOverlap(tr.x + 1, tr.y, tr.w - 2, tr.h, s.x, s.y, s.w, s.h)) {
              tr.y = s.y - tr.h;
              tr.vy = 0;
              tr.state = 'LANDED';
              this.addShake(6, 0.18);
              retroAudio.slam();
              this.spawnBurst(tr.x + tr.w / 2, tr.y + tr.h, '#c4ae88', 12, 130);
              break;
            }
          }
          if (tr.y > LOGICAL_H + 64) tr.state = 'LANDED';
        }
      } else if (tr.def.kind === 'vanishing_platform') {
        if (tr.state === 'CRACKING') {
          tr.timer -= dt;
          tr.shakeOffsetX = (Math.random() - 0.5) * 5;
          if (tr.timer <= 0) {
            tr.state = 'GONE';
            tr.hasTriggered = true;
            this.spawnBurst(tr.x + tr.w / 2, tr.y + tr.h / 2, '#b97e53', 10, 110);
          }
        }
      } else if (tr.def.kind === 'hidden_spike') {
        if (tr.state === 'HIDDEN' && insideTrigger) {
          tr.state = 'POPPING';
          tr.hasTriggered = true;
          retroAudio.spikePop();
        } else if (tr.state === 'POPPING') {
          tr.progress = Math.min(1, tr.progress + dt * 11);
          if (tr.progress >= 1) tr.state = 'EXPOSED';
        }
      } else if (tr.def.kind === 'troll_goal') {
        if (tr.state === 'IDLE' && insideTrigger) {
          tr.state = 'DODGED';
          tr.hasTriggered = true;
          tr.progress = 0;
          retroAudio.trollHop();
          this.spawnBurst(this.goalRect.x + 16, this.goalRect.y + 16, this.worldTheme.accentHex, 8, 120);
        } else if (tr.state === 'DODGED' && tr.progress < 1) {
          tr.progress = Math.min(1, tr.progress + dt * 5.2);
          const ease = 1 - Math.pow(1 - tr.progress, 3);
          this.goalRect.x = tr.startX + (tr.targetX - tr.startX) * ease;
          this.goalRect.y = tr.startY + (tr.targetY - tr.startY) * ease;
        }
      } else if (tr.def.kind === 'bouncing_spike') {
        const amp = tr.def.hopHeight ?? 54;
        const speed = tr.def.hopSpeed ?? 0.9;
        const phase = tr.def.phaseOffset ?? 0;
        const hop = Math.abs(Math.sin(this.animTime * Math.PI * speed + phase));
        tr.y = tr.startY - hop * amp;
      }
    }
  }

  private render(): void {
    const ctx = this.ctx;
    if (!ctx) return;

    ctx.save();
    ctx.imageSmoothingEnabled = false;

    // Camera shake
    const sx = this.shakeTime > 0 ? (Math.random() - 0.5) * this.shakeMag * 2 : 0;
    const sy = this.shakeTime > 0 ? (Math.random() - 0.5) * this.shakeMag * 2 : 0;
    ctx.translate(Math.round(sx), Math.round(sy));

    const th = this.worldTheme;

    // 1. World-themed retro cave background
    ctx.fillStyle = th.bg;
    ctx.fillRect(-16, -16, LOGICAL_W + 32, LOGICAL_H + 32);

    // Subtle pixel masonry pattern
    ctx.fillStyle = th.masonry;
    for (let r = 0; r < GRID_ROWS; r++) {
      for (let c = 0; c < GRID_COLS; c++) {
        if ((r + c) % 3 === 0) {
          ctx.fillRect(c * TILE_SIZE + 2, r * TILE_SIZE + 4, TILE_SIZE - 4, TILE_SIZE - 8);
        }
      }
    }

    // 2. Solid brick tiles
    for (const tile of this.solidTiles) {
      this.drawBrickTile(ctx, tile.x, tile.y, tile.w, tile.h);
    }

    // 3. Static spikes
    for (const sp of this.staticSpikes) {
      this.drawSpikes(ctx, sp.x - 4, sp.y - 12, TILE_SIZE, TILE_SIZE, 1);
    }

    // 4. Traps
    for (const tr of this.traps) {
      if (tr.def.kind === 'reverse_floor') {
        this.drawReverseFloor(ctx, tr);
      } else if (tr.def.kind === 'falling_ceiling') {
        this.drawCeilingTile(
          ctx,
          Math.round(tr.x + tr.shakeOffsetX),
          Math.round(tr.y + tr.shakeOffsetY),
          tr.w,
          tr.h
        );
      } else if (tr.def.kind === 'vanishing_platform' && tr.state !== 'GONE') {
        this.drawVanishingPlatform(ctx, tr);
      } else if (tr.def.kind === 'hidden_spike' && tr.progress > 0) {
        this.drawSpikes(ctx, tr.x, tr.y, tr.w, tr.h, tr.progress);
      } else if (tr.def.kind === 'bouncing_spike') {
        this.drawSpikes(ctx, Math.round(tr.x), Math.round(tr.y), tr.w, tr.h, 1);
      } else if (tr.def.kind === 'fake_door') {
        this.drawFakeDoor(ctx, Math.round(tr.x), Math.round(tr.y));
      }
    }

    // 5. Real Goal Door
    this.drawGoalDoor(ctx, Math.round(this.goalRect.x), Math.round(this.goalRect.y));

    // 6. Player Sprite
    this.drawPlayer(ctx, this.player);

    // 7. Particles
    for (const pt of this.particles) {
      ctx.globalAlpha = Math.max(0, pt.life / pt.maxLife);
      ctx.fillStyle = pt.color;
      ctx.fillRect(Math.round(pt.x), Math.round(pt.y), pt.size, pt.size);
    }
    ctx.globalAlpha = 1;

    // 8. Reverse Controls Active Indicator inside canvas
    if (this.controlsReversed && !this.tauntTimer) {
      ctx.save();
      ctx.font = '700 12px "Silkscreen", sans-serif';
      const label = '⇄ REVERSED FLOOR!';
      const tw = ctx.measureText(label).width;
      const bw = tw + 24;
      const bx = Math.round((LOGICAL_W - bw) / 2);
      ctx.fillStyle = th.bg;
      ctx.fillRect(bx, 40, bw, 26);
      ctx.strokeStyle = '#e879f9';
      ctx.lineWidth = 2;
      ctx.strokeRect(bx, 40, bw, 26);
      ctx.fillStyle = '#f0abfc';
      ctx.textAlign = 'center';
      ctx.textBaseline = 'middle';
      ctx.fillText(label, LOGICAL_W / 2, 53);
      ctx.restore();
    }

    // 9. Chunky Funny Taunt Banner on death (visible while playing after instant respawn)
    if (this.tauntTimer > 0 && this.lastTaunt) {
      ctx.save();
      ctx.font = '700 13px "Noto Sans Devanagari", "Silkscreen", sans-serif';
      const tw = ctx.measureText(this.lastTaunt).width;
      const bw = Math.min(LOGICAL_W - 24, tw + 28);
      const bx = Math.round((LOGICAL_W - bw) / 2);
      const by = 40;
      ctx.fillStyle = '#0a0414';
      ctx.fillRect(bx + 3, by + 3, bw, 30);
      ctx.fillStyle = th.bg;
      ctx.fillRect(bx, by, bw, 30);
      ctx.strokeStyle = th.danger;
      ctx.lineWidth = 3;
      ctx.strokeRect(bx, by, bw, 30);
      ctx.fillStyle = th.accentHex;
      ctx.textAlign = 'center';
      ctx.textBaseline = 'middle';
      ctx.fillText(this.lastTaunt, LOGICAL_W / 2, by + 15, bw - 14);
      ctx.restore();
    }

    ctx.restore();
  }

  private drawReverseFloor(ctx: CanvasRenderingContext2D, tr: TrapRuntime): void {
    const x = Math.round(tr.x);
    const y = Math.round(tr.y + tr.h - 6);
    const pulse = 0.55 + Math.sin(this.animTime * 6) * 0.25;
    ctx.save();
    ctx.globalAlpha = pulse;
    ctx.fillStyle = '#d946ef';
    ctx.fillRect(x, y, tr.w, 6);
    ctx.fillStyle = '#fdf4ff';
    for (let cx = x + 6; cx < x + tr.w - 6; cx += 16) {
      ctx.fillRect(cx, y + 2, 6, 2);
    }
    ctx.restore();
  }

  private drawFakeDoor(ctx: CanvasRenderingContext2D, x: number, y: number): void {
    const th = this.worldTheme;
    // Intentionally nearly identical to real door — tiny sneaky red wink dot betrays it!
    ctx.fillStyle = th.doorFrame;
    ctx.fillRect(x + 2, y - 4, TILE_SIZE - 4, TILE_SIZE + 4);
    ctx.fillStyle = th.doorGlow;
    ctx.fillRect(x + 5, y - 1, TILE_SIZE - 10, TILE_SIZE + 1);
    ctx.fillStyle = th.bg;
    ctx.fillRect(x + 9, y + 4, TILE_SIZE - 18, TILE_SIZE - 4);
    ctx.fillStyle = '#ffffff';
    ctx.fillRect(x + 19, y + 18, 3, 3);
    // Tiny mischievous red eye pixel at top
    ctx.fillStyle = th.danger;
    ctx.fillRect(x + 14, y - 10, 4, 4);
  }

  private drawBrickTile(
    ctx: CanvasRenderingContext2D,
    x: number,
    y: number,
    w: number,
    h: number
  ): void {
    const th = this.worldTheme;
    ctx.fillStyle = th.brick;
    ctx.fillRect(x, y, w, h);

    ctx.fillStyle = th.brickTop;
    ctx.fillRect(x, y, w, 4);
    ctx.fillStyle = th.brickTopHighlight;
    ctx.fillRect(x, y, w, 1);

    ctx.fillStyle = th.brickShadow;
    ctx.fillRect(x, y + h - 4, w, 4);
    ctx.fillRect(x + w - 3, y + 4, 3, h - 4);

    ctx.fillStyle = th.mortar;
    ctx.fillRect(x, y + Math.floor(h / 2) - 1, w, 2);
    for (let bx = 16; bx < w; bx += 32) {
      ctx.fillRect(x + bx, y + 4, 2, Math.floor(h / 2) - 5);
    }
    for (let bx = 0; bx < w; bx += 32) {
      ctx.fillRect(x + bx + 6, y + Math.floor(h / 2) + 1, 2, Math.floor(h / 2) - 5);
    }
  }

  private drawCeilingTile(
    ctx: CanvasRenderingContext2D,
    x: number,
    y: number,
    w: number,
    h: number
  ): void {
    const th = this.worldTheme;
    ctx.fillStyle = th.ceilingBody;
    ctx.fillRect(x, y, w, h);

    ctx.fillStyle = th.ceilingTrim;
    ctx.fillRect(x, y + h - 4, w, 4);

    ctx.fillStyle = th.mortar;
    ctx.fillRect(x, y + Math.floor(h / 2) - 1, w, 2);
    for (let bx = 16; bx < w; bx += 32) {
      ctx.fillRect(x + bx, y + 3, 2, Math.floor(h / 2) - 4);
    }
  }

  private drawVanishingPlatform(ctx: CanvasRenderingContext2D, tr: TrapRuntime): void {
    const th = this.worldTheme;
    const x = Math.round(tr.x + tr.shakeOffsetX);
    const y = Math.round(tr.y);
    ctx.fillStyle = tr.state === 'CRACKING' ? '#7f1d45' : th.brick;
    ctx.fillRect(x, y, tr.w, tr.h);

    ctx.fillStyle = tr.state === 'CRACKING' ? th.danger : th.brickTop;
    ctx.fillRect(x, y, tr.w, 4);
    ctx.fillStyle = th.brickShadow;
    ctx.fillRect(x, y + tr.h - 4, tr.w, 4);

    if (tr.state === 'CRACKING') {
      ctx.fillStyle = th.bg;
      ctx.fillRect(x + Math.floor(tr.w * 0.25), y + 4, 3, 10);
      ctx.fillRect(x + Math.floor(tr.w * 0.28), y + 12, 3, 9);
      ctx.fillRect(x + Math.floor(tr.w * 0.68), y + 2, 3, 12);
      ctx.fillRect(x + Math.floor(tr.w * 0.64), y + 12, 3, 8);
    }
  }

  private drawSpikes(
    ctx: CanvasRenderingContext2D,
    x: number,
    y: number,
    w: number,
    h: number,
    progress: number
  ): void {
    const spikeH = Math.round(24 * progress);
    const baseY = y + h;
    const count = 3;
    const sw = w / count;

    for (let i = 0; i < count; i++) {
      const sx = x + i * sw;
      ctx.fillStyle = '#e2e8f0';
      ctx.beginPath();
      ctx.moveTo(sx + 1, baseY);
      ctx.lineTo(sx + sw / 2, baseY - spikeH);
      ctx.lineTo(sx + sw - 1, baseY);
      ctx.closePath();
      ctx.fill();

      ctx.fillStyle = '#ffffff';
      ctx.fillRect(Math.round(sx + sw / 2 - 1), Math.round(baseY - spikeH + 2), 2, Math.max(2, spikeH - 6));
      ctx.fillStyle = '#64748b';
      ctx.fillRect(Math.round(sx + sw - 3), Math.round(baseY - 4), 2, 4);

      if (progress > 0.3) {
        ctx.fillStyle = this.worldTheme.danger;
        ctx.fillRect(Math.round(sx + sw / 2 - 2), Math.round(baseY - spikeH), 4, 6);
      }
    }
  }

  private drawGoalDoor(ctx: CanvasRenderingContext2D, x: number, y: number): void {
    const th = this.worldTheme;
    ctx.fillStyle = th.doorFrame;
    ctx.fillRect(x + 2, y - 4, TILE_SIZE - 4, TILE_SIZE + 4);
    ctx.fillStyle = th.doorGlow;
    ctx.fillRect(x + 5, y - 1, TILE_SIZE - 10, TILE_SIZE + 1);
    ctx.fillStyle = th.bg;
    ctx.fillRect(x + 9, y + 4, TILE_SIZE - 18, TILE_SIZE - 4);
    ctx.fillStyle = '#ffffff';
    ctx.fillRect(x + 19, y + 18, 3, 3);
    ctx.fillStyle = th.doorGlow;
    ctx.fillRect(x + 14, y - 10, 4, 4);
  }

  private drawPlayer(ctx: CanvasRenderingContext2D, p: PlayerState): void {
    ctx.save();
    const cx = p.x + p.w / 2;
    const cy = p.y + p.h;
    ctx.translate(Math.round(cx), Math.round(cy));
    if (p.dead) {
      ctx.translate(0, -p.h / 2);
      ctx.rotate(p.deathSpin);
      ctx.translate(0, p.h / 2);
    }
    ctx.scale(p.squashX, p.squashY);

    // Flowing scarf tail
    const ch = this.activeCharacter;
    ctx.fillStyle = ch.scarfColor;
    const tailX = p.facing === 1 ? -p.w / 2 - 6 : p.w / 2;
    const wave = Math.sin(p.runCycle * 1.4) * 2;
    ctx.fillRect(tailX, -15 + wave, 7, 4);
    ctx.fillRect(tailX + (p.facing === 1 ? -3 : 3), -13 - wave, 5, 3);

    // Body (selected character palette)
    ctx.fillStyle = ch.bodyColor;
    ctx.fillRect(-p.w / 2, -p.h, p.w, p.h - 4);
    // Subtle underside shadow
    ctx.fillStyle = ch.shadowColor;
    ctx.fillRect(-p.w / 2, -8, p.w, 4);

    // Scarf collar
    ctx.fillStyle = ch.scarfColor;
    ctx.fillRect(-p.w / 2, -13, p.w, 4);

    // Boots / running legs
    ctx.fillStyle = ch.bootColor;
    const stride = Math.sin(p.runCycle) * 3;
    ctx.fillRect(-7 + stride, -4, 6, 4);
    ctx.fillRect(2 - stride, -4, 6, 4);

    // Expressive eyes
    const eyeShift = p.facing * 2;
    const blinking = p.blinkTimer < 0;
    ctx.fillStyle = ch.eyeColor;
    if (p.dead) {
      // X-eyes on death
      ctx.fillStyle = '#ef4444';
      ctx.fillRect(-5 + eyeShift, -21, 3, 3);
      ctx.fillRect(3 + eyeShift, -21, 3, 3);
    } else if (blinking) {
      ctx.fillRect(-5 + eyeShift, -19, 4, 2);
      ctx.fillRect(2 + eyeShift, -19, 4, 2);
    } else {
      ctx.fillRect(-5 + eyeShift, -21, 3, 5);
      ctx.fillRect(3 + eyeShift, -21, 3, 5);
    }

    ctx.restore();
  }

  private emitSnapshot(): void {
    this.onSnapshot({
      phase: this.phase,
      levelIndex: this.levelIndex,
      levelCount: LEVELS.length,
      worldId: this.level.worldId,
      isDaily: Boolean(this.customLevel?.isDaily),
      levelTitle: this.level.title,
      levelHint: this.level.hint,
      deaths: this.deaths,
      levelDeaths: this.levelDeaths,
      elapsedSec: this.elapsedSec,
      levelElapsedSec: this.levelElapsedSec,
      isFinalLevel: !this.customLevel && this.levelIndex + 1 >= LEVELS.length,
      controlsReversed: this.controlsReversed,
      bestDeaths: this.bestDeaths,
      muted: retroAudio.muted,
      lastTaunt: this.lastTaunt,
      activeTraps: this.traps.map((tr) => ({
        id: tr.def.id,
        kind: tr.def.kind,
        state: tr.state,
        label: tr.def.label ?? tr.def.kind,
        col: tr.def.col,
        row: tr.def.row,
      })),
      playerPos: {
        x: Math.round(this.player.x),
        y: Math.round(this.player.y),
        col: Math.floor((this.player.x + this.player.w / 2) / TILE_SIZE),
        row: Math.floor((this.player.y + this.player.h / 2) / TILE_SIZE),
        onGround: this.player.onGround,
        jumpCount: this.player.jumpCount,
        maxJumps: MAX_JUMPS,
      },
    });
  }
}
