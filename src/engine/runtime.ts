import { audioPlayer } from './audio';
import { bounceObject, dirToRad, fusionSpeedToPxPerSec, stepMovement, type InputState } from './movements';
import type {
  ActionDef,
  AppDef,
  CObject,
  CompareOp,
  ConditionDef,
  EventRule,
  FrameDef,
  ObjectTemplate,
  RuntimeEventLog,
  RuntimeSnapshot,
} from './types';

function compareNumber(a: number, op: CompareOp, b: number): boolean {
  switch (op) {
    case '==':
      return a === b;
    case '!=':
      return a !== b;
    case '>':
      return a > b;
    case '>=':
      return a >= b;
    case '<':
      return a < b;
    case '<=':
      return a <= b;
  }
}

function rectsOverlap(a: CObject, b: CObject): boolean {
  return (
    Math.abs(a.x - b.x) < (a.width + b.width) / 2 &&
    Math.abs(a.y - b.y) < (a.height + b.height) / 2
  );
}

export class FusionRuntimeEngine {
  private app: AppDef;
  private canvas: HTMLCanvasElement | null = null;
  private ctx: CanvasRenderingContext2D | null = null;
  private rafId: number | null = null;
  private lastTimestamp = 0;
  private snapshotTick = 0;
  private onSnapshot: (snap: RuntimeSnapshot) => void;

  public running = true;
  public paused = false;
  public frameIndex = 0;
  public score = 0;
  public lives = 3;
  public globalValues: number[] = [];
  public globalStrings: string[] = [];
  public objects: CObject[] = [];
  public events: EventRule[] = [];
  public bgColor = '#0f1620';
  public elapsedMs = 0;
  public loopCount = 0;
  public selectedUid: number | null = null;

  private uidCounter = 1;
  private logCounter = 1;
  private recentLogs: RuntimeEventLog[] = [];
  private timerAccum = new Map<string, number>();
  private collisionCooldowns = new Map<string, number>();
  private keyCooldowns = new Map<string, number>();
  private clickedUids = new Set<number>();
  private frameStartPending = true;
  private pendingFrameChange: number | null = null;
  private fpsAccum = 0;
  private fpsFrames = 0;
  private currentFps = 60;

  // ScreenZoom / Shake state (ported from Extensions/CRunScreenZoom*)
  private shakeIntensity = 0;
  private shakeRemainingMs = 0;
  private zoomLevel = 1;
  private targetZoom = 1;

  private input: InputState = {
    keys: new Set(),
    mouseX: 0,
    mouseY: 0,
    mouseDown: false,
    fireJustPressed: false,
  };

  constructor(app: AppDef, onSnapshot: (snap: RuntimeSnapshot) => void) {
    this.app = structuredClone(app);
    this.onSnapshot = onSnapshot;
    this.score = this.app.initialScore;
    this.lives = this.app.initialLives;
    this.globalValues = [...this.app.globalValues];
    this.globalStrings = [...this.app.globalStrings];
    this.loadFrame(0, false);
  }

  get currentFrame(): FrameDef {
    return this.app.frames[this.frameIndex] ?? this.app.frames[0];
  }

  attachCanvas(canvas: HTMLCanvasElement): void {
    this.canvas = canvas;
    this.ctx = canvas.getContext('2d');
    this.render();
  }

  start(): void {
    if (this.rafId !== null) return;
    this.running = true;
    this.lastTimestamp = performance.now();
    const loop = (now: number) => {
      const rawDt = (now - this.lastTimestamp) / 1000;
      this.lastTimestamp = now;
      const dt = Math.min(rawDt, 0.05);

      this.fpsAccum += rawDt;
      this.fpsFrames++;
      if (this.fpsAccum >= 0.5) {
        this.currentFps = Math.round(this.fpsFrames / this.fpsAccum);
        this.fpsAccum = 0;
        this.fpsFrames = 0;
      }

      if (this.running && !this.paused) {
        this.step(dt);
      }
      this.render();

      this.snapshotTick += rawDt;
      if (this.snapshotTick >= 0.1) {
        this.snapshotTick = 0;
        this.emitSnapshot();
      }

      this.rafId = requestAnimationFrame(loop);
    };
    this.rafId = requestAnimationFrame(loop);
    this.emitSnapshot();
  }

  stop(): void {
    if (this.rafId !== null) {
      cancelAnimationFrame(this.rafId);
      this.rafId = null;
    }
    this.running = false;
  }

  setPaused(p: boolean): void {
    this.paused = p;
    this.emitSnapshot();
  }

  toggleMute(): void {
    audioPlayer.muted = !audioPlayer.muted;
    this.emitSnapshot();
  }

  setKeyDown(code: string): void {
    if (!this.input.keys.has(code) && code === 'Space') {
      this.input.fireJustPressed = true;
    }
    this.input.keys.add(code);
  }

  setKeyUp(code: string): void {
    this.input.keys.delete(code);
  }

  clearKeys(): void {
    this.input.keys.clear();
  }

  setPointer(x: number, y: number, down?: boolean): void {
    this.input.mouseX = x;
    this.input.mouseY = y;
    if (down !== undefined) this.input.mouseDown = down;
  }

  handleCanvasClick(x: number, y: number): CObject | null {
    // Hit test top-down
    const sorted = [...this.objects].filter((o) => !o.destroyed && o.visible).sort((a, b) => b.layer - a.layer);
    for (const obj of sorted) {
      if (Math.abs(x - obj.x) <= obj.width / 2 + 4 && Math.abs(y - obj.y) <= obj.height / 2 + 4) {
        this.selectedUid = obj.uid;
        this.clickedUids.add(obj.uid);
        this.emitSnapshot();
        return obj;
      }
    }
    this.selectedUid = null;
    this.emitSnapshot();
    return null;
  }

  loadFrame(index: number, resetScore = false): void {
    const safeIdx = ((index % this.app.frames.length) + this.app.frames.length) % this.app.frames.length;
    this.frameIndex = safeIdx;
    const frame = this.currentFrame;
    this.bgColor = frame.bgColor;
    this.objects = [];
    this.events = structuredClone(frame.events).map((ev) => ({
      ...ev,
      triggerCount: 0,
      lastTriggeredAt: undefined,
    }));
    this.timerAccum.clear();
    this.collisionCooldowns.clear();
    this.keyCooldowns.clear();
    this.clickedUids.clear();
    this.frameStartPending = true;
    this.pendingFrameChange = null;
    this.elapsedMs = 0;
    this.loopCount = 0;
    this.shakeIntensity = 0;
    this.shakeRemainingMs = 0;
    this.zoomLevel = 1;
    this.targetZoom = 1;

    if (resetScore) {
      this.score = this.app.initialScore;
      this.globalValues = [...this.app.globalValues];
    }
    this.lives = this.app.initialLives;

    for (const p of frame.placements) {
      const tpl = frame.templates.find((t) => t.id === p.templateId);
      if (tpl) {
        this.spawnObject(tpl, p.x, p.y, p.dir, p.speed, p.text);
      }
    }

    const activeFirst = this.objects.find((o) => o.kind === 'active');
    this.selectedUid = activeFirst ? activeFirst.uid : null;
    this.pushLog('Frame', `Loaded "${frame.name}" (${this.objects.length} objects)`);
    this.emitSnapshot();
  }

  spawnTemplateById(templateId: string, x?: number, y?: number): CObject | null {
    const tpl = this.currentFrame.templates.find((t) => t.id === templateId);
    if (!tpl) return null;
    const sx = x ?? 80 + Math.random() * (this.currentFrame.width - 160);
    const sy = y ?? 80 + Math.random() * (this.currentFrame.height - 160);
    const dir = Math.floor(Math.random() * 32);
    const obj = this.spawnObject(tpl, sx, sy, tpl.movement.type === 'ball' ? dir : tpl.movement.initialDir);
    this.pushLog('Create', `Created ${tpl.name} at (${Math.round(sx)}, ${Math.round(sy)})`);
    this.emitSnapshot();
    return obj;
  }

  private spawnObject(
    tpl: ObjectTemplate,
    x: number,
    y: number,
    overrideDir?: number,
    overrideSpeed?: number,
    overrideText?: string
  ): CObject {
    const dir = overrideDir ?? tpl.movement.initialDir ?? 0;
    const speed = overrideSpeed ?? tpl.movement.speed ?? 0;
    const rad = dirToRad(dir);
    const px = fusionSpeedToPxPerSec(speed);
    const obj: CObject = {
      uid: this.uidCounter++,
      templateId: tpl.id,
      name: tpl.name,
      kind: tpl.kind,
      shape: tpl.shape,
      x,
      y,
      prevX: x,
      prevY: y,
      width: tpl.width,
      height: tpl.height,
      color: tpl.color,
      accentColor: tpl.accentColor ?? '#ffffff',
      solid: Boolean(tpl.solid),
      layer: tpl.layer,
      dir,
      angle: (-dir * 360) / 32,
      scaleX: 1,
      scaleY: 1,
      alpha: 1,
      visible: true,
      speed,
      vx: tpl.movement.type === 'ball' || tpl.movement.type === 'bullet' ? Math.cos(rad) * px : 0,
      vy: tpl.movement.type === 'ball' || tpl.movement.type === 'bullet' ? -Math.sin(rad) * px : 0,
      stopped: false,
      onGround: false,
      pathIndex: 1,
      pathForward: true,
      movement: structuredClone(tpl.movement),
      values: tpl.initialValues ? [...tpl.initialValues] : [0, 0, 0, 0],
      strings: tpl.initialStrings ? [...tpl.initialStrings] : ['', '', '', ''],
      flags: tpl.initialFlags ? [...tpl.initialFlags] : [false, false, false, false],
      value: 0,
      text: overrideText ?? tpl.text ?? '',
      destroyed: false,
      destroyAfter: tpl.movement.type === 'bullet' ? 2.4 : undefined,
      hitFlash: 0,
    };
    this.objects.push(obj);
    return obj;
  }

  toggleEvent(eventId: string): void {
    const ev = this.events.find((e) => e.id === eventId);
    if (ev) {
      ev.enabled = !ev.enabled;
      this.pushLog('Event', `${ev.enabled ? 'Enabled' : 'Disabled'} "${ev.name}"`);
      this.emitSnapshot();
    }
  }

  updateObject(uid: number, patch: Partial<Pick<CObject, 'x' | 'y' | 'speed' | 'dir' | 'stopped' | 'visible' | 'alpha'>>): void {
    const obj = this.objects.find((o) => o.uid === uid);
    if (!obj) return;
    Object.assign(obj, patch);
    if (patch.dir !== undefined || patch.speed !== undefined) {
      const rad = dirToRad(obj.dir);
      const px = fusionSpeedToPxPerSec(obj.speed);
      if (obj.movement.type === 'ball' || obj.movement.type === 'bullet') {
        obj.vx = Math.cos(rad) * px;
        obj.vy = -Math.sin(rad) * px;
      }
      obj.angle = (-obj.dir * 360) / 32;
    }
    this.emitSnapshot();
  }

  updateObjectValue(uid: number, index: number, val: number): void {
    const obj = this.objects.find((o) => o.uid === uid);
    if (!obj) return;
    obj.values[index] = val;
    this.emitSnapshot();
  }

  toggleObjectFlag(uid: number, index: number): void {
    const obj = this.objects.find((o) => o.uid === uid);
    if (!obj) return;
    obj.flags[index] = !obj.flags[index];
    this.emitSnapshot();
  }

  destroyObjectByUid(uid: number): void {
    const obj = this.objects.find((o) => o.uid === uid);
    if (obj) {
      obj.destroyed = true;
      if (this.selectedUid === uid) this.selectedUid = null;
      this.emitSnapshot();
    }
  }

  updateGlobalValue(index: number, val: number): void {
    this.globalValues[index] = val;
    this.emitSnapshot();
  }

  triggerScreenShake(intensity = 6, durationMs = 180): void {
    this.shakeIntensity = Math.max(this.shakeIntensity, intensity);
    this.shakeRemainingMs = Math.max(this.shakeRemainingMs, durationMs);
  }

  setTargetZoom(zoom: number): void {
    this.targetZoom = Math.max(0.6, Math.min(1.6, zoom));
  }

  getTemplates(): ObjectTemplate[] {
    return this.currentFrame.templates;
  }

  getFrames(): FrameDef[] {
    return this.app.frames;
  }

  private pushLog(ruleName: string, summary: string): void {
    this.recentLogs.unshift({
      id: this.logCounter++,
      time: this.elapsedMs,
      ruleName,
      summary,
    });
    if (this.recentLogs.length > 24) {
      this.recentLogs.length = 24;
    }
  }

  private step(dt: number): void {
    const frame = this.currentFrame;
    this.elapsedMs += dt * 1000;
    this.loopCount++;

    // Decrement cooldowns
    for (const [k, v] of this.collisionCooldowns.entries()) {
      if (v - dt <= 0) this.collisionCooldowns.delete(k);
      else this.collisionCooldowns.set(k, v - dt);
    }
    for (const [k, v] of this.keyCooldowns.entries()) {
      if (v - dt <= 0) this.keyCooldowns.delete(k);
      else this.keyCooldowns.set(k, v - dt);
    }

    // Update shake & zoom animations
    if (this.shakeRemainingMs > 0) {
      this.shakeRemainingMs = Math.max(0, this.shakeRemainingMs - dt * 1000);
      if (this.shakeRemainingMs === 0) this.shakeIntensity = 0;
    }
    this.zoomLevel += (this.targetZoom - this.zoomLevel) * Math.min(1, dt * 6);

    // Move objects
    const solids = this.objects.filter((o) => o.solid && !o.destroyed);
    for (const obj of this.objects) {
      if (obj.destroyed) continue;
      if (obj.hitFlash > 0) obj.hitFlash = Math.max(0, obj.hitFlash - dt * 4);
      if (obj.destroyAfter !== undefined) {
        obj.destroyAfter -= dt;
        if (obj.destroyAfter <= 0) {
          obj.destroyed = true;
          continue;
        }
      }
      stepMovement(obj, dt, frame.width, frame.height, this.input, solids);
    }

    // Evaluate Event Loop (Conditions -> Actions)
    for (const rule of this.events) {
      if (!rule.enabled) continue;
      const scope = new Map<string, CObject[]>();
      let allTrue = true;

      for (const cnd of rule.conditions) {
        const res = this.evalCondition(cnd, dt, scope);
        const passed = cnd.negate ? !res : res;
        if (!passed) {
          allTrue = false;
          break;
        }
      }

      if (allTrue) {
        rule.triggerCount = (rule.triggerCount ?? 0) + 1;
        rule.lastTriggeredAt = this.elapsedMs;
        for (const act of rule.actions) {
          this.execAction(act, scope, rule.name);
        }
      }
    }

    this.frameStartPending = false;
    this.clickedUids.clear();
    this.input.fireJustPressed = false;

    // Remove destroyed objects
    this.objects = this.objects.filter((o) => !o.destroyed);

    if (this.pendingFrameChange !== null) {
      const next = this.pendingFrameChange;
      this.pendingFrameChange = null;
      this.loadFrame(next, false);
    }
  }

  private evalCondition(cnd: ConditionDef, dt: number, scope: Map<string, CObject[]>): boolean {
    switch (cnd.type) {
      case 'always':
        return true;

      case 'start_of_frame':
        return this.frameStartPending;

      case 'every_ms': {
        const interval = cnd.ms ?? 1000;
        const acc = (this.timerAccum.get(cnd.id) ?? 0) + dt * 1000;
        if (acc >= interval) {
          this.timerAccum.set(cnd.id, acc - interval);
          return true;
        }
        this.timerAccum.set(cnd.id, acc);
        return false;
      }

      case 'collision':
      case 'overlap': {
        const listA = this.objects.filter((o) => !o.destroyed && o.templateId === cnd.objectA);
        const listB = this.objects.filter((o) => !o.destroyed && o.templateId === cnd.objectB);
        const hitA: CObject[] = [];
        const hitB: CObject[] = [];

        for (const a of listA) {
          for (const b of listB) {
            if (a.uid === b.uid) continue;
            if (cnd.objectA === cnd.objectB && a.uid > b.uid) continue;
            if (rectsOverlap(a, b)) {
              const pairKey = `${cnd.id}:${Math.min(a.uid, b.uid)}:${Math.max(a.uid, b.uid)}`;
              if (cnd.type === 'collision' && this.collisionCooldowns.has(pairKey)) continue;
              if (cnd.type === 'collision') this.collisionCooldowns.set(pairKey, 0.22);
              if (!hitA.includes(a)) hitA.push(a);
              if (!hitB.includes(b)) hitB.push(b);
            }
          }
        }
        if (hitA.length > 0 || hitB.length > 0) {
          if (cnd.objectA) scope.set(cnd.objectA, hitA);
          if (cnd.objectB) scope.set(cnd.objectB, [...(scope.get(cnd.objectB) ?? []), ...hitB]);
          return true;
        }
        return false;
      }

      case 'out_of_bounds': {
        const frame = this.currentFrame;
        const hits = this.objects.filter(
          (o) =>
            !o.destroyed &&
            o.templateId === cnd.objectA &&
            (o.x < 0 || o.x > frame.width || o.y < 0 || o.y > frame.height)
        );
        if (hits.length > 0 && cnd.objectA) {
          scope.set(cnd.objectA, hits);
          return true;
        }
        return false;
      }

      case 'compare_x': {
        const hits = this.objects.filter(
          (o) =>
            !o.destroyed &&
            o.templateId === cnd.objectA &&
            compareNumber(o.x, cnd.op ?? '==', cnd.threshold ?? 0)
        );
        if (hits.length > 0 && cnd.objectA) {
          scope.set(cnd.objectA, hits);
          return true;
        }
        return false;
      }

      case 'compare_y': {
        const hits = this.objects.filter(
          (o) =>
            !o.destroyed &&
            o.templateId === cnd.objectA &&
            compareNumber(o.y, cnd.op ?? '==', cnd.threshold ?? 0)
        );
        if (hits.length > 0 && cnd.objectA) {
          scope.set(cnd.objectA, hits);
          return true;
        }
        return false;
      }

      case 'compare_val': {
        const idx = cnd.valueIndex ?? 0;
        const hits = this.objects.filter(
          (o) =>
            !o.destroyed &&
            o.templateId === cnd.objectA &&
            compareNumber(o.values[idx] ?? 0, cnd.op ?? '==', cnd.threshold ?? 0)
        );
        if (hits.length > 0 && cnd.objectA) {
          scope.set(cnd.objectA, hits);
          return true;
        }
        return false;
      }

      case 'compare_score':
        return compareNumber(this.score, cnd.op ?? '==', cnd.threshold ?? 0);

      case 'compare_lives':
        return compareNumber(this.lives, cnd.op ?? '==', cnd.threshold ?? 0);

      case 'key_pressed': {
        const key = cnd.key ?? 'Space';
        if (!this.input.keys.has(key)) return false;
        if (this.keyCooldowns.has(cnd.id)) return false;
        this.keyCooldowns.set(cnd.id, 0.2);
        return true;
      }

      case 'click_object': {
        const hits = this.objects.filter(
          (o) => !o.destroyed && o.templateId === cnd.objectA && this.clickedUids.has(o.uid)
        );
        if (hits.length > 0 && cnd.objectA) {
          scope.set(cnd.objectA, hits);
          return true;
        }
        return false;
      }

      case 'no_more_objects':
        return this.objects.filter((o) => !o.destroyed && o.templateId === cnd.objectA).length === 0;

      case 'flag_set': {
        const idx = cnd.flagIndex ?? 0;
        const hits = this.objects.filter(
          (o) => !o.destroyed && o.templateId === cnd.objectA && Boolean(o.flags[idx])
        );
        if (hits.length > 0 && cnd.objectA) {
          scope.set(cnd.objectA, hits);
          return true;
        }
        return false;
      }
    }
  }

  private getTargets(templateId: string | undefined, scope: Map<string, CObject[]>): CObject[] {
    if (!templateId) return [];
    const scoped = scope.get(templateId);
    if (scoped && scoped.length > 0) return scoped;
    return this.objects.filter((o) => !o.destroyed && o.templateId === templateId);
  }

  private execAction(act: ActionDef, scope: Map<string, CObject[]>, ruleName: string): void {
    switch (act.type) {
      case 'bounce': {
        for (const t of this.getTargets(act.target, scope)) {
          bounceObject(t);
          t.hitFlash = 0.8;
        }
        break;
      }
      case 'stop':
        for (const t of this.getTargets(act.target, scope)) t.stopped = true;
        break;
      case 'start':
        for (const t of this.getTargets(act.target, scope)) t.stopped = false;
        break;
      case 'destroy': {
        for (const t of this.getTargets(act.target, scope)) {
          t.destroyed = true;
          this.pushLog(ruleName, `Destroyed ${t.name}`);
        }
        break;
      }
      case 'set_pos':
        for (const t of this.getTargets(act.target, scope)) {
          if (act.x !== undefined) t.x = act.x;
          if (act.y !== undefined) t.y = act.y;
          t.vx = 0;
          t.vy = 0;
        }
        break;
      case 'set_speed':
        for (const t of this.getTargets(act.target, scope)) {
          t.speed = act.amount ?? 0;
          const rad = dirToRad(t.dir);
          t.vx = Math.cos(rad) * fusionSpeedToPxPerSec(t.speed);
          t.vy = -Math.sin(rad) * fusionSpeedToPxPerSec(t.speed);
        }
        break;
      case 'set_dir':
        for (const t of this.getTargets(act.target, scope)) {
          t.dir = ((act.amount ?? 0) % 32 + 32) % 32;
          t.angle = (-t.dir * 360) / 32;
        }
        break;
      case 'look_at': {
        const other = this.getTargets(act.other, scope)[0];
        if (!other) break;
        for (const t of this.getTargets(act.target, scope)) {
          const rad = Math.atan2(-(other.y - t.y), other.x - t.x);
          t.dir = ((Math.round((rad * 32) / (2 * Math.PI)) % 32) + 32) % 32;
        }
        break;
      }
      case 'add_score':
        this.score += act.amount ?? 0;
        this.pushLog(ruleName, `Score ${(act.amount ?? 0) >= 0 ? '+' : ''}${act.amount ?? 0} (${this.score})`);
        break;
      case 'set_score':
        this.score = act.amount ?? 0;
        break;
      case 'add_lives':
        this.lives = Math.max(0, this.lives + (act.amount ?? 0));
        this.pushLog(ruleName, `Lives ${(act.amount ?? 0) >= 0 ? '+' : ''}${act.amount ?? 0} (${this.lives})`);
        break;
      case 'set_lives':
        this.lives = Math.max(0, act.amount ?? 3);
        break;
      case 'add_val': {
        const idx = act.valueIndex ?? 0;
        for (const t of this.getTargets(act.target, scope)) {
          t.values[idx] = (t.values[idx] ?? 0) + (act.amount ?? 0);
        }
        break;
      }
      case 'set_val': {
        const idx = act.valueIndex ?? 0;
        for (const t of this.getTargets(act.target, scope)) {
          t.values[idx] = act.amount ?? 0;
        }
        break;
      }
      case 'add_global_val': {
        const idx = act.valueIndex ?? 0;
        this.globalValues[idx] = (this.globalValues[idx] ?? 0) + (act.amount ?? 0);
        break;
      }
      case 'set_global_val': {
        const idx = act.valueIndex ?? 0;
        this.globalValues[idx] = act.amount ?? 0;
        break;
      }
      case 'set_flag': {
        const idx = act.flagIndex ?? 0;
        for (const t of this.getTargets(act.target, scope)) t.flags[idx] = Boolean(act.flagValue);
        break;
      }
      case 'toggle_flag': {
        const idx = act.flagIndex ?? 0;
        for (const t of this.getTargets(act.target, scope)) t.flags[idx] = !t.flags[idx];
        break;
      }
      case 'create_object': {
        if (!act.target) break;
        const tpl = this.currentFrame.templates.find((t) => t.id === act.target);
        if (!tpl) break;
        // Cap auto-spawned objects for smooth performance
        const existingCount = this.objects.filter((o) => o.templateId === act.target && !o.destroyed).length;
        if (existingCount >= 18) break;
        const sx = act.x ?? 70 + Math.random() * (this.currentFrame.width - 140);
        const sy = act.y ?? 70 + Math.random() * (this.currentFrame.height - 140);
        const dir = tpl.movement.type === 'ball' ? Math.floor(Math.random() * 32) : tpl.movement.initialDir;
        this.spawnObject(tpl, sx, sy, dir);
        this.pushLog(ruleName, `Spawned ${tpl.name}`);
        break;
      }
      case 'shoot_object': {
        const shooter = this.getTargets(act.target, scope)[0];
        if (!shooter || !act.other) break;
        const projTpl = this.currentFrame.templates.find((t) => t.id === act.other);
        if (!projTpl) break;
        const dir = shooter.dir;
        const rad = dirToRad(dir);
        const ox = shooter.x + Math.cos(rad) * (shooter.width / 2 + 8);
        const oy = shooter.y - Math.sin(rad) * (shooter.height / 2 + 8);
        this.spawnObject(projTpl, ox, oy, dir, act.amount ?? projTpl.movement.speed);
        break;
      }
      case 'screen_shake':
        this.triggerScreenShake(act.amount ?? 6, act.duration ?? 180);
        break;
      case 'screen_zoom':
        this.setTargetZoom(act.zoom ?? 1);
        break;
      case 'play_sample':
        if (act.sample) audioPlayer.playSample(act.sample);
        break;
      case 'next_frame':
        this.pendingFrameChange = this.frameIndex + 1;
        break;
      case 'prev_frame':
        this.pendingFrameChange = this.frameIndex - 1;
        break;
      case 'restart_frame':
        this.pendingFrameChange = this.frameIndex;
        break;
      case 'go_to_frame':
        this.pendingFrameChange = act.frameIndex ?? 0;
        break;
      case 'set_bg_color':
        if (act.color) this.bgColor = act.color;
        break;
    }
  }

  private render(): void {
    const ctx = this.ctx;
    const canvas = this.canvas;
    if (!ctx || !canvas) return;
    const frame = this.currentFrame;
    const w = frame.width;
    const h = frame.height;

    if (canvas.width !== w || canvas.height !== h) {
      canvas.width = w;
      canvas.height = h;
    }

    ctx.save();
    // Background fill
    ctx.fillStyle = this.bgColor;
    ctx.fillRect(0, 0, w, h);

    // Apply CRunScreenZoom transform + shake
    const sx = this.shakeRemainingMs > 0 ? (Math.random() - 0.5) * this.shakeIntensity * 2 : 0;
    const sy = this.shakeRemainingMs > 0 ? (Math.random() - 0.5) * this.shakeIntensity * 2 : 0;
    ctx.translate(w / 2 + sx, h / 2 + sy);
    ctx.scale(this.zoomLevel, this.zoomLevel);
    ctx.translate(-w / 2, -h / 2);

    // Subtle frame grid
    ctx.strokeStyle = frame.gridColor;
    ctx.lineWidth = 1;
    ctx.beginPath();
    for (let x = 0; x <= w; x += 40) {
      ctx.moveTo(x + 0.5, 0);
      ctx.lineTo(x + 0.5, h);
    }
    for (let y = 0; y <= h; y += 40) {
      ctx.moveTo(0, y + 0.5);
      ctx.lineTo(w, y + 0.5);
    }
    ctx.stroke();

    // Draw path guides for path-movement objects
    for (const obj of this.objects) {
      if (obj.movement.type === 'path' && obj.movement.pathNodes && obj.movement.pathNodes.length >= 2) {
        ctx.save();
        ctx.strokeStyle = 'rgba(56, 189, 248, 0.25)';
        ctx.setLineDash([5, 5]);
        ctx.lineWidth = 1.5;
        ctx.beginPath();
        obj.movement.pathNodes.forEach((n, idx) => {
          if (idx === 0) ctx.moveTo(n.x, n.y);
          else ctx.lineTo(n.x, n.y);
        });
        ctx.stroke();
        ctx.restore();
      }
    }

    // Sort by layer (lower layers behind)
    const sorted = [...this.objects].filter((o) => !o.destroyed && o.visible).sort((a, b) => a.layer - b.layer);

    for (const obj of sorted) {
      this.drawObject(ctx, obj);
    }

    ctx.restore();

    // Crisp frame HUD overlay (Score / Lives / Frame)
    ctx.save();
    ctx.font = '600 12px ui-monospace, SFMono-Regular, Menlo, monospace';
    ctx.fillStyle = 'rgba(226, 232, 240, 0.85)';
    ctx.textBaseline = 'top';
    ctx.fillText(`SCORE ${String(this.score).padStart(5, '0')}`, 14, 12);

    ctx.fillStyle = 'rgba(248, 113, 113, 0.9)';
    ctx.fillText(`LIVES ${'●'.repeat(Math.max(0, Math.min(8, this.lives)))}`, 14, 30);

    ctx.textAlign = 'right';
    ctx.fillStyle = 'rgba(148, 163, 184, 0.8)';
    ctx.fillText(`F${this.frameIndex + 1} · ${frame.name.toUpperCase()}`, w - 14, 12);
    ctx.restore();
  }

  private drawObject(ctx: CanvasRenderingContext2D, obj: CObject): void {
    ctx.save();
    ctx.translate(obj.x, obj.y);
    ctx.globalAlpha = obj.alpha;

    const hw = obj.width / 2;
    const hh = obj.height / 2;
    const fill = obj.hitFlash > 0.2 ? '#ffffff' : obj.color;

    if (obj.shape === 'ship') {
      ctx.rotate((obj.angle * Math.PI) / 180);
      ctx.fillStyle = fill;
      ctx.strokeStyle = obj.accentColor;
      ctx.lineWidth = 2;
      ctx.beginPath();
      ctx.moveTo(hw + 2, 0);
      ctx.lineTo(-hw, -hh);
      ctx.lineTo(-hw * 0.55, 0);
      ctx.lineTo(-hw, hh);
      ctx.closePath();
      ctx.fill();
      ctx.stroke();

      // Thruster flame when moving
      if (this.input.keys.has('ArrowUp') || this.input.keys.has('KeyW')) {
        ctx.fillStyle = '#fb923c';
        ctx.beginPath();
        ctx.moveTo(-hw * 0.65, -5);
        ctx.lineTo(-hw - 10 - Math.random() * 6, 0);
        ctx.lineTo(-hw * 0.65, 5);
        ctx.closePath();
        ctx.fill();
      }
    } else if (obj.shape === 'circle') {
      ctx.fillStyle = fill;
      ctx.beginPath();
      ctx.arc(0, 0, hw, 0, Math.PI * 2);
      ctx.fill();
      ctx.strokeStyle = obj.accentColor;
      ctx.lineWidth = 1.5;
      ctx.stroke();

      // Highlight dot
      ctx.fillStyle = 'rgba(255,255,255,0.45)';
      ctx.beginPath();
      ctx.arc(-hw * 0.3, -hw * 0.3, hw * 0.22, 0, Math.PI * 2);
      ctx.fill();
    } else if (obj.shape === 'diamond') {
      ctx.fillStyle = fill;
      ctx.strokeStyle = obj.accentColor;
      ctx.lineWidth = 2;
      ctx.beginPath();
      ctx.moveTo(0, -hh);
      ctx.lineTo(hw, 0);
      ctx.lineTo(0, hh);
      ctx.lineTo(-hw, 0);
      ctx.closePath();
      ctx.fill();
      ctx.stroke();
    } else if (obj.shape === 'gem') {
      const pulse = 1 + Math.sin(this.elapsedMs * 0.006 + obj.uid) * 0.08;
      ctx.scale(pulse, pulse);
      ctx.fillStyle = fill;
      ctx.strokeStyle = obj.accentColor;
      ctx.lineWidth = 1.5;
      ctx.beginPath();
      ctx.moveTo(0, -hh);
      ctx.lineTo(hw * 0.85, -hh * 0.2);
      ctx.lineTo(hw * 0.5, hh);
      ctx.lineTo(-hw * 0.5, hh);
      ctx.lineTo(-hw * 0.85, -hh * 0.2);
      ctx.closePath();
      ctx.fill();
      ctx.stroke();
    } else if (obj.shape === 'asteroid') {
      ctx.rotate(this.elapsedMs * 0.0005 * (obj.uid % 2 === 0 ? 1 : -1));
      ctx.fillStyle = 'rgba(148,163,184,0.22)';
      ctx.strokeStyle = fill;
      ctx.lineWidth = 2;
      ctx.beginPath();
      const sides = 7;
      for (let i = 0; i < sides; i++) {
        const a = (i / sides) * Math.PI * 2;
        const r = hw * (0.82 + ((i * 3 + obj.uid) % 3) * 0.09);
        const px = Math.cos(a) * r;
        const py = Math.sin(a) * r;
        if (i === 0) ctx.moveTo(px, py);
        else ctx.lineTo(px, py);
      }
      ctx.closePath();
      ctx.fill();
      ctx.stroke();
    } else if (obj.shape === 'paddle') {
      ctx.fillStyle = fill;
      ctx.strokeStyle = obj.accentColor;
      ctx.lineWidth = 1.5;
      ctx.beginPath();
      ctx.roundRect(-hw, -hh, obj.width, obj.height, 6);
      ctx.fill();
      ctx.stroke();
    } else {
      if (obj.movement.type === 'bullet') {
        ctx.rotate((obj.angle * Math.PI) / 180);
      }
      ctx.fillStyle = fill;
      ctx.strokeStyle = obj.accentColor;
      ctx.lineWidth = 1.5;
      ctx.beginPath();
      ctx.roundRect(-hw, -hh, obj.width, obj.height, 3);
      ctx.fill();
      ctx.stroke();
    }

    // Selection bounding box in editor
    if (obj.uid === this.selectedUid) {
      ctx.setLineDash([4, 3]);
      ctx.strokeStyle = '#38bdf8';
      ctx.lineWidth = 1.5;
      ctx.strokeRect(-hw - 5, -hh - 5, obj.width + 10, obj.height + 10);
    }

    ctx.restore();
  }

  private emitSnapshot(): void {
    this.onSnapshot({
      running: this.running,
      paused: this.paused,
      frameIndex: this.frameIndex,
      frameName: this.currentFrame.name,
      frameCount: this.app.frames.length,
      score: this.score,
      lives: this.lives,
      elapsedMs: this.elapsedMs,
      loopCount: this.loopCount,
      objectCount: this.objects.length,
      fps: this.currentFps,
      zoom: this.zoomLevel,
      muted: audioPlayer.muted,
      globalValues: [...this.globalValues],
      globalStrings: [...this.globalStrings],
      objects: this.objects.map((o) => ({
        ...o,
        values: [...o.values],
        flags: [...o.flags],
      })),
      events: this.events.map((e) => ({ ...e })),
      recentLogs: [...this.recentLogs],
    });
  }
}
