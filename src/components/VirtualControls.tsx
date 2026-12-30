import React, { useRef, useState } from 'react';
import { ArrowUp } from 'lucide-react';

interface VirtualControlsProps {
  onMoveX: (axis: number) => void;
  onJumpPress: () => void;
  onJumpRelease: () => void;
  jumpLabel?: string;
}

const MAX_RADIUS = 38;

export const VirtualControls: React.FC<VirtualControlsProps> = ({
  onMoveX,
  onJumpPress,
  onJumpRelease,
  jumpLabel = 'JUMP',
}) => {
  const padRef = useRef<HTMLDivElement | null>(null);
  const pointerIdRef = useRef<number | null>(null);
  const [knob, setKnob] = useState({ x: 0, y: 0 });
  const [jumping, setJumping] = useState(false);

  const updateFromClient = (clientX: number, clientY: number) => {
    const pad = padRef.current;
    if (!pad) return;
    const rect = pad.getBoundingClientRect();
    const cx = rect.left + rect.width / 2;
    const cy = rect.top + rect.height / 2;
    const dx = clientX - cx;
    const dy = clientY - cy;
    const dist = Math.hypot(dx, dy);
    const scale = dist > MAX_RADIUS ? MAX_RADIUS / dist : 1;
    const kx = dx * scale;
    const ky = dy * scale * 0.4; // gently flatten vertical travel
    setKnob({ x: kx, y: ky });

    const rawAxis = kx / MAX_RADIUS;
    // Small deadzone for clean stopping
    onMoveX(Math.abs(rawAxis) < 0.16 ? 0 : rawAxis > 0 ? 1 : -1);
  };

  const resetStick = () => {
    pointerIdRef.current = null;
    setKnob({ x: 0, y: 0 });
    onMoveX(0);
  };

  return (
    <div className="pointer-events-none fixed inset-x-0 bottom-0 z-30 flex items-end justify-between px-6 pb-6 sm:px-10 sm:pb-8">
      {/* Virtual Analog Joystick */}
      <div
        ref={padRef}
        onPointerDown={(e) => {
          pointerIdRef.current = e.pointerId;
          e.currentTarget.setPointerCapture(e.pointerId);
          updateFromClient(e.clientX, e.clientY);
        }}
        onPointerMove={(e) => {
          if (pointerIdRef.current !== e.pointerId) return;
          updateFromClient(e.clientX, e.clientY);
        }}
        onPointerUp={(e) => {
          if (pointerIdRef.current === e.pointerId) resetStick();
        }}
        onPointerCancel={(e) => {
          if (pointerIdRef.current === e.pointerId) resetStick();
        }}
        className="pointer-events-auto relative flex h-28 w-28 touch-none items-center justify-center rounded-full border-2 border-[#e6dfd1]/25 bg-[#161a24]/55 backdrop-blur-xs select-none"
        aria-label="Virtual Joystick"
      >
        <div
          style={{ transform: `translate(${knob.x}px, ${knob.y}px)` }}
          className="h-12 w-12 rounded-full border border-amber-200/60 bg-amber-500/80 shadow-lg transition-transform duration-75"
        />
      </div>

      {/* Virtual Jump Button */}
      <button
        type="button"
        onPointerDown={(e) => {
          e.preventDefault();
          setJumping(true);
          onJumpPress();
        }}
        onPointerUp={() => {
          setJumping(false);
          onJumpRelease();
        }}
        onPointerLeave={() => {
          if (jumping) {
            setJumping(false);
            onJumpRelease();
          }
        }}
        onPointerCancel={() => {
          setJumping(false);
          onJumpRelease();
        }}
        className={`pointer-events-auto flex h-22 w-22 touch-none flex-col items-center justify-center rounded-full border-2 font-semibold shadow-lg transition select-none ${
          jumping
            ? 'scale-95 border-amber-200 bg-amber-400 text-[#14171f]'
            : 'border-amber-300/60 bg-amber-500/85 text-[#14171f] backdrop-blur-xs'
        }`}
        aria-label="Jump Button"
      >
        <ArrowUp className="h-7 w-7" />
        <span className="text-[11px] font-bold">{jumpLabel}</span>
      </button>
    </div>
  );
};
