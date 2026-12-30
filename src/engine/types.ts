export type MovementType =
  | 'static'
  | 'ball'
  | 'eight_dir'
  | 'platform'
  | 'spaceship'
  | 'pinball'
  | 'race'
  | 'mouse'
  | 'path'
  | 'bullet';

export type ObjectKind =
  | 'active'
  | 'backdrop'
  | 'counter'
  | 'score'
  | 'lives'
  | 'string';

export type SpriteShape =
  | 'rect'
  | 'circle'
  | 'ship'
  | 'diamond'
  | 'paddle'
  | 'gem'
  | 'asteroid';

export interface PathNode {
  x: number;
  y: number;
}

export interface MovementConfig {
  type: MovementType;
  speed: number; // 0..100 Fusion scale
  maxSpeed: number;
  acceleration: number;
  deceleration: number;
  gravity: number;
  rotationSpeed: number;
  bounceOnEdges: boolean;
  wrapEdges: boolean;
  jumpStrength: number;
  initialDir: number; // 0..31 (0=E, 8=N, 16=W, 24=S)
  pathNodes?: PathNode[];
}

export interface ObjectTemplate {
  id: string;
  name: string;
  kind: ObjectKind;
  shape: SpriteShape;
  width: number;
  height: number;
  color: string;
  accentColor?: string;
  solid?: boolean;
  text?: string;
  layer: number;
  movement: MovementConfig;
  initialValues?: number[];
  initialStrings?: string[];
  initialFlags?: boolean[];
}

export interface PlacedObject {
  templateId: string;
  x: number;
  y: number;
  dir?: number;
  speed?: number;
  value?: number;
  text?: string;
  tag?: string;
}

export interface CObject {
  uid: number;
  templateId: string;
  name: string;
  kind: ObjectKind;
  shape: SpriteShape;
  x: number;
  y: number;
  prevX: number;
  prevY: number;
  width: number;
  height: number;
  color: string;
  accentColor: string;
  solid: boolean;
  layer: number;
  dir: number; // 0..31 Fusion 32-direction angle
  angle: number; // degrees for rendering/rotation
  scaleX: number;
  scaleY: number;
  alpha: number; // 0..1
  visible: boolean;
  speed: number;
  vx: number;
  vy: number;
  stopped: boolean;
  onGround: boolean;
  pathIndex: number;
  pathForward: boolean;
  movement: MovementConfig;
  values: number[]; // Alterable Values A..Z
  strings: string[]; // Alterable Strings A..J
  flags: boolean[]; // Flags 0..31
  value: number; // Counter value
  text: string; // String display
  destroyed: boolean;
  destroyAfter?: number; // seconds
  hitFlash: number;
}

export type ConditionType =
  | 'always'
  | 'start_of_frame'
  | 'every_ms'
  | 'collision'
  | 'overlap'
  | 'out_of_bounds'
  | 'compare_x'
  | 'compare_y'
  | 'compare_val'
  | 'compare_score'
  | 'compare_lives'
  | 'key_pressed'
  | 'click_object'
  | 'no_more_objects'
  | 'flag_set';

export type CompareOp = '==' | '!=' | '>' | '>=' | '<' | '<=';

export interface ConditionDef {
  id: string;
  type: ConditionType;
  negate?: boolean;
  objectA?: string; // templateId
  objectB?: string; // templateId
  ms?: number;
  key?: string;
  op?: CompareOp;
  valueIndex?: number;
  threshold?: number;
  flagIndex?: number;
}

export type ActionType =
  | 'bounce'
  | 'stop'
  | 'start'
  | 'destroy'
  | 'set_pos'
  | 'set_speed'
  | 'set_dir'
  | 'look_at'
  | 'add_score'
  | 'set_score'
  | 'add_lives'
  | 'set_lives'
  | 'add_val'
  | 'set_val'
  | 'add_global_val'
  | 'set_global_val'
  | 'set_flag'
  | 'toggle_flag'
  | 'create_object'
  | 'shoot_object'
  | 'screen_shake'
  | 'screen_zoom'
  | 'play_sample'
  | 'next_frame'
  | 'prev_frame'
  | 'restart_frame'
  | 'go_to_frame'
  | 'set_bg_color';

export interface ActionDef {
  id: string;
  type: ActionType;
  target?: string; // templateId or 'selected'
  other?: string; // templateId for look_at / create relative to
  x?: number;
  y?: number;
  amount?: number;
  valueIndex?: number;
  flagIndex?: number;
  flagValue?: boolean;
  sample?: 'hit' | 'coin' | 'jump' | 'laser' | 'explode' | 'bounce' | 'win';
  color?: string;
  frameIndex?: number;
  duration?: number;
  zoom?: number;
}

export interface EventRule {
  id: string;
  name: string;
  group: string;
  enabled: boolean;
  conditions: ConditionDef[];
  actions: ActionDef[];
  lastTriggeredAt?: number;
  triggerCount?: number;
}

export interface FrameDef {
  id: string;
  name: string;
  description: string;
  width: number;
  height: number;
  bgColor: string;
  gridColor: string;
  controlsHint: string;
  templates: ObjectTemplate[];
  placements: PlacedObject[];
  events: EventRule[];
}

export interface AppDef {
  name: string;
  author: string;
  windowWidth: number;
  windowHeight: number;
  frameRate: number;
  initialScore: number;
  initialLives: number;
  globalValues: number[];
  globalStrings: string[];
  frames: FrameDef[];
}

export interface CCNChunkInfo {
  offset: number;
  id: number;
  name: string;
  flags: number;
  size: number;
}

export interface CCNReport {
  fileName: string;
  fileSize: number;
  magic: string;
  unicode: boolean;
  runtimeVersion: number;
  runtimeSubVersion: number;
  valid: boolean;
  error?: string;
  appName?: string;
  windowWidth?: number;
  windowHeight?: number;
  initialScore?: number;
  initialLives?: number;
  frameCount?: number;
  frameRate?: number;
  borderColor?: string;
  chunks: CCNChunkInfo[];
  counts: {
    frames: number;
    images: number;
    fonts: number;
    sounds: number;
    music: number;
    extensions: number;
    embeddedFiles: number;
    globalValues: number;
    globalStrings: number;
  };
}

export interface RuntimeEventLog {
  id: number;
  time: number;
  ruleName: string;
  summary: string;
}

export interface RuntimeSnapshot {
  running: boolean;
  paused: boolean;
  frameIndex: number;
  frameName: string;
  frameCount: number;
  score: number;
  lives: number;
  elapsedMs: number;
  loopCount: number;
  objectCount: number;
  fps: number;
  zoom: number;
  muted: boolean;
  globalValues: number[];
  globalStrings: string[];
  objects: CObject[];
  events: EventRule[];
  recentLogs: RuntimeEventLog[];
}
