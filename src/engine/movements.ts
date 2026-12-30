import type { CObject } from './types';

// Fusion 32-direction trigonometry (0 = right, 8 = up, 16 = left, 24 = down)
export function dirToRad(dir: number): number {
  return ((dir % 32) * 2 * Math.PI) / 32;
}

export function radToDir(rad: number): number {
  let d = Math.round((rad * 32) / (2 * Math.PI));
  d = ((d % 32) + 32) % 32;
  return d;
}

export function fusionSpeedToPxPerSec(speed: number): number {
  return speed * 6.2;
}

export function vecToFusionDir(vx: number, vy: number): number {
  // Fusion Y is inverted in angle convention (dir 8 is up => negative vy)
  const rad = Math.atan2(-vy, vx);
  return radToDir(rad);
}

export function bounceObject(obj: CObject, surfaceNormalX = 0, surfaceNormalY = 0): void {
  if (surfaceNormalX !== 0 || surfaceNormalY !== 0) {
    const dot = obj.vx * surfaceNormalX + obj.vy * surfaceNormalY;
    if (dot < 0) {
      obj.vx -= 2 * dot * surfaceNormalX;
      obj.vy -= 2 * dot * surfaceNormalY;
    }
  } else {
    obj.vx = -obj.vx;
    obj.vy = -obj.vy;
  }
  if (Math.hypot(obj.vx, obj.vy) > 0.01) {
    obj.dir = vecToFusionDir(obj.vx, obj.vy);
  } else {
    obj.dir = (obj.dir + 16) % 32;
  }
}

export interface InputState {
  keys: Set<string>;
  mouseX: number;
  mouseY: number;
  mouseDown: boolean;
  fireJustPressed: boolean;
}

function overlapsAABB(a: CObject, b: CObject): boolean {
  return (
    Math.abs(a.x - b.x) < (a.width + b.width) / 2 &&
    Math.abs(a.y - b.y) < (a.height + b.height) / 2
  );
}

export function stepMovement(
  obj: CObject,
  dt: number,
  frameWidth: number,
  frameHeight: number,
  input: InputState,
  solids: CObject[],
  onEdgeBounce?: (obj: CObject) => void
): void {
  if (obj.destroyed || obj.stopped) return;

  obj.prevX = obj.x;
  obj.prevY = obj.y;

  const m = obj.movement;
  const maxPx = fusionSpeedToPxPerSec(m.maxSpeed || m.speed || 50);
  const left = input.keys.has('ArrowLeft') || input.keys.has('KeyA');
  const right = input.keys.has('ArrowRight') || input.keys.has('KeyD');
  const up = input.keys.has('ArrowUp') || input.keys.has('KeyW');
  const down = input.keys.has('ArrowDown') || input.keys.has('KeyS');
  const jump = input.keys.has('Space') || up;

  switch (m.type) {
    case 'static':
      break;

    case 'ball':
    case 'bullet': {
      const spd = fusionSpeedToPxPerSec(obj.speed);
      if (Math.hypot(obj.vx, obj.vy) < 0.01 && obj.speed > 0) {
        const rad = dirToRad(obj.dir);
        obj.vx = Math.cos(rad) * spd;
        obj.vy = -Math.sin(rad) * spd;
      }
      if (m.deceleration > 0) {
        const factor = Math.max(0, 1 - (m.deceleration / 100) * dt * 2.5);
        obj.vx *= factor;
        obj.vy *= factor;
        obj.speed = Math.hypot(obj.vx, obj.vy) / 6.2;
      }
      obj.x += obj.vx * dt;
      obj.y += obj.vy * dt;
      break;
    }

    case 'eight_dir': {
      let ix = (right ? 1 : 0) - (left ? 1 : 0);
      let iy = (down ? 1 : 0) - (up ? 1 : 0);
      if (ix !== 0 && iy !== 0) {
        ix *= Math.SQRT1_2;
        iy *= Math.SQRT1_2;
      }
      const accel = fusionSpeedToPxPerSec(m.acceleration || 80) * 4.5;
      const decel = fusionSpeedToPxPerSec(m.deceleration || 70) * 4.5;

      if (ix !== 0 || iy !== 0) {
        obj.vx += ix * accel * dt;
        obj.vy += iy * accel * dt;
        const mag = Math.hypot(obj.vx, obj.vy);
        if (mag > maxPx) {
          obj.vx = (obj.vx / mag) * maxPx;
          obj.vy = (obj.vy / mag) * maxPx;
        }
        obj.dir = vecToFusionDir(obj.vx, obj.vy);
      } else {
        const mag = Math.hypot(obj.vx, obj.vy);
        const drop = decel * dt;
        if (mag <= drop) {
          obj.vx = 0;
          obj.vy = 0;
        } else {
          obj.vx -= (obj.vx / mag) * drop;
          obj.vy -= (obj.vy / mag) * drop;
        }
      }
      obj.speed = Math.hypot(obj.vx, obj.vy) / 6.2;
      obj.x += obj.vx * dt;
      obj.y += obj.vy * dt;
      break;
    }

    case 'spaceship': {
      // Ported from Movements/CRunMvtspaceship.java
      const rotPerSec = ((m.rotationSpeed || 55) * 4.2); // degrees/s
      if (left) obj.angle -= rotPerSec * dt;
      if (right) obj.angle += rotPerSec * dt;
      obj.angle = ((obj.angle % 360) + 360) % 360;
      // Convert display angle (0=right, clockwise) to Fusion 32-dir (0=right, ccw)
      obj.dir = radToDir((-obj.angle * Math.PI) / 180);

      const rad = (obj.angle * Math.PI) / 180;
      if (up) {
        const thrust = (m.acceleration || 60) * 7.5;
        obj.vx += Math.cos(rad) * thrust * dt;
        obj.vy += Math.sin(rad) * thrust * dt;
      }
      if (m.gravity > 0) {
        obj.vy += m.gravity * 4.0 * dt;
      }
      if (m.deceleration > 0) {
        const drag = Math.max(0, 1 - (m.deceleration / 100) * dt * 1.8);
        obj.vx *= drag;
        obj.vy *= drag;
      }
      const mag = Math.hypot(obj.vx, obj.vy);
      if (maxPx > 0 && mag > maxPx) {
        obj.vx = (obj.vx / mag) * maxPx;
        obj.vy = (obj.vy / mag) * maxPx;
      }
      obj.speed = Math.hypot(obj.vx, obj.vy) / 6.2;
      obj.x += obj.vx * dt;
      obj.y += obj.vy * dt;
      break;
    }

    case 'race': {
      const steer = (m.rotationSpeed || 55) * 3.8;
      if (left) obj.angle -= steer * dt;
      if (right) obj.angle += steer * dt;
      obj.angle = ((obj.angle % 360) + 360) % 360;
      obj.dir = radToDir((-obj.angle * Math.PI) / 180);

      if (up) {
        obj.speed = Math.min(m.maxSpeed || 70, obj.speed + (m.acceleration || 50) * dt);
      } else if (down) {
        obj.speed = Math.max(-25, obj.speed - (m.acceleration || 50) * dt);
      } else {
        const dec = (m.deceleration || 35) * dt;
        if (Math.abs(obj.speed) <= dec) obj.speed = 0;
        else obj.speed -= Math.sign(obj.speed) * dec;
      }
      const rad = (obj.angle * Math.PI) / 180;
      obj.vx = Math.cos(rad) * fusionSpeedToPxPerSec(obj.speed);
      obj.vy = Math.sin(rad) * fusionSpeedToPxPerSec(obj.speed);
      obj.x += obj.vx * dt;
      obj.y += obj.vy * dt;
      break;
    }

    case 'pinball': {
      const grav = (m.gravity || 45) * 14;
      obj.vy += grav * dt;
      obj.x += obj.vx * dt;
      obj.y += obj.vy * dt;
      obj.speed = Math.hypot(obj.vx, obj.vy) / 6.2;
      obj.dir = vecToFusionDir(obj.vx, obj.vy);
      break;
    }

    case 'platform': {
      const moveX = (right ? 1 : 0) - (left ? 1 : 0);
      const targetVx = moveX * maxPx;
      const accel = moveX !== 0 ? maxPx * 10 : maxPx * 12;
      if (obj.vx < targetVx) obj.vx = Math.min(targetVx, obj.vx + accel * dt);
      else if (obj.vx > targetVx) obj.vx = Math.max(targetVx, obj.vx - accel * dt);

      if (jump && obj.onGround) {
        obj.vy = -(m.jumpStrength || 440);
        obj.onGround = false;
      }

      const grav = (m.gravity || 65) * 17;
      obj.vy = Math.min(760, obj.vy + grav * dt);

      // Horizontal move + solid resolution
      obj.x += obj.vx * dt;
      for (const solid of solids) {
        if (solid.uid === obj.uid || solid.destroyed) continue;
        if (overlapsAABB(obj, solid)) {
          if (obj.vx > 0) obj.x = solid.x - (solid.width + obj.width) / 2;
          else if (obj.vx < 0) obj.x = solid.x + (solid.width + obj.width) / 2;
          obj.vx = 0;
        }
      }

      // Vertical move + solid resolution
      obj.onGround = false;
      obj.y += obj.vy * dt;
      for (const solid of solids) {
        if (solid.uid === obj.uid || solid.destroyed) continue;
        if (overlapsAABB(obj, solid)) {
          if (obj.vy >= 0) {
            obj.y = solid.y - (solid.height + obj.height) / 2;
            obj.onGround = true;
            // Ride moving platforms
            obj.x += solid.x - solid.prevX;
          } else {
            obj.y = solid.y + (solid.height + obj.height) / 2;
          }
          obj.vy = 0;
        }
      }

      obj.speed = Math.hypot(obj.vx, obj.vy) / 6.2;
      if (Math.abs(obj.vx) > 2) {
        obj.dir = obj.vx > 0 ? 0 : 16;
      }
      break;
    }

    case 'mouse': {
      const clampedX = Math.max(obj.width / 2, Math.min(frameWidth - obj.width / 2, input.mouseX));
      const clampedY = Math.max(obj.height / 2, Math.min(frameHeight - obj.height / 2, input.mouseY));
      obj.vx = (clampedX - obj.x) / Math.max(dt, 0.008);
      obj.vy = (clampedY - obj.y) / Math.max(dt, 0.008);
      obj.x = clampedX;
      obj.y = clampedY;
      break;
    }

    case 'path': {
      const nodes = m.pathNodes;
      if (!nodes || nodes.length < 2) break;
      const target = nodes[obj.pathIndex % nodes.length];
      const dx = target.x - obj.x;
      const dy = target.y - obj.y;
      const dist = Math.hypot(dx, dy);
      const step = Math.max(20, fusionSpeedToPxPerSec(obj.speed || m.speed || 25)) * dt;
      if (dist <= step) {
        obj.x = target.x;
        obj.y = target.y;
        if (obj.pathForward) {
          if (obj.pathIndex >= nodes.length - 1) {
            obj.pathForward = false;
            obj.pathIndex = Math.max(0, nodes.length - 2);
          } else {
            obj.pathIndex++;
          }
        } else {
          if (obj.pathIndex <= 0) {
            obj.pathForward = true;
            obj.pathIndex = Math.min(nodes.length - 1, 1);
          } else {
            obj.pathIndex--;
          }
        }
      } else {
        obj.vx = (dx / dist) * (step / dt);
        obj.vy = (dy / dist) * (step / dt);
        obj.x += (dx / dist) * step;
        obj.y += (dy / dist) * step;
        obj.dir = vecToFusionDir(obj.vx, obj.vy);
      }
      break;
    }
  }

  // Edge handling
  const hw = obj.width / 2;
  const hh = obj.height / 2;

  if (m.wrapEdges) {
    if (obj.x < -hw) obj.x = frameWidth + hw;
    else if (obj.x > frameWidth + hw) obj.x = -hw;
    if (obj.y < -hh) obj.y = frameHeight + hh;
    else if (obj.y > frameHeight + hh) obj.y = -hh;
  } else if (m.bounceOnEdges) {
    let bounced = false;
    if (obj.x - hw < 0) {
      obj.x = hw;
      obj.vx = Math.abs(obj.vx);
      bounced = true;
    } else if (obj.x + hw > frameWidth) {
      obj.x = frameWidth - hw;
      obj.vx = -Math.abs(obj.vx);
      bounced = true;
    }
    if (obj.y - hh < 0) {
      obj.y = hh;
      obj.vy = Math.abs(obj.vy);
      bounced = true;
    } else if (obj.y + hh > frameHeight) {
      obj.y = frameHeight - hh;
      obj.vy = -Math.abs(obj.vy);
      if (m.type === 'platform') {
        obj.onGround = true;
        obj.vy = 0;
      } else {
        bounced = true;
      }
    }
    if (bounced) {
      obj.dir = vecToFusionDir(obj.vx, obj.vy);
      onEdgeBounce?.(obj);
    }
  } else if (m.type === 'eight_dir' || m.type === 'platform') {
    if (obj.x - hw < 0) {
      obj.x = hw;
      obj.vx = Math.max(0, obj.vx);
    } else if (obj.x + hw > frameWidth) {
      obj.x = frameWidth - hw;
      obj.vx = Math.min(0, obj.vx);
    }
    if (obj.y + hh > frameHeight && m.type === 'platform') {
      obj.y = frameHeight - hh;
      obj.vy = 0;
      obj.onGround = true;
    }
    if (obj.y - hh < 0) {
      obj.y = hh;
      obj.vy = Math.max(0, obj.vy);
    }
  }
}
