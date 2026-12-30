import React, { useRef, useState } from 'react';
import { ArrowUp, ChevronLeft, ChevronRight } from 'lucide-react';

interface VirtualControlsProps {
  onMoveX: (axis: number) => void;
  onJumpPress: () => void;
  onJumpRelease: () => void;
  jumpLabel?: string;
}

export const VirtualControls: React.FC<VirtualControlsProps> = ({
  onMoveX,
  onJumpPress,
  onJumpRelease,
  jumpLabel = 'JUMP',
}) => {
  const padRef = useRef<HTMLDivElement | null>(null);
  const movePointerIdRef = useRef<number | null>(null);
  const jumpPointerIdRef = useRef<number | null>(null);
  const [dir, setDir] = useState<-1 | 0 | 1>(0);
  const [jumping, setJumping] = useState(false);

  const updateDirFromClient = (clientX: number) => {
    const pad = padRef.current;
    if (!pad) return;
    const rect = pad.getBoundingClientRect();
    const relX = (clientX - rect.left) / rect.width;
    const nextDir: -1 | 0 | 1 = relX < 0.46 ? -1 : relX > 0.54 ? 1 : 0;
    setDir(nextDir);
    onMoveX(nextDir);
  };

  const resetMove = () => {
    movePointerIdRef.current = null;
    setDir(0);
    onMoveX(0);
  };

  const releaseJump = () => {
    jumpPointerIdRef.current = null;
    setJumping(false);
    onJumpRelease();
  };

  return (
    <div
      className="game-lock pointer-events-none fixed inset-x-0 bottom-0 z-30 flex items-end justify-between"
      style={{
        paddingLeft: 'max(14px, env(safe-area-inset-left))',
        paddingRight: 'max(14px, env(safe-area-inset-right))',
        paddingBottom: 'max(14px, env(safe-area-inset-bottom))',
      }}
    >
      {/* Left Side: Chunky Sliding Left/Right Pixel Pad */}
      <div
        ref={padRef}
        onPointerDown={(e) => {
          e.preventDefault();
          movePointerIdRef.current = e.pointerId;
          e.currentTarget.setPointerCapture(e.pointerId);
          updateDirFromClient(e.clientX);
        }}
        onPointerMove={(e) => {
          if (movePointerIdRef.current !== e.pointerId) return;
          updateDirFromClient(e.clientX);
        }}
        onPointerUp={(e) => {
          if (movePointerIdRef.current === e.pointerId) resetMove();
        }}
        onPointerCancel={(e) => {
          if (movePointerIdRef.current === e.pointerId) resetMove();
        }}
        onContextMenu={(e) => e.preventDefault()}
        className="game-lock pointer-events-auto grid h-[74px] w-[164px] grid-cols-2 gap-2.5 sm:h-[82px] sm:w-[180px]"
        aria-label="Movement Controls"
      >
        <div
          className={`flex h-full items-center justify-center rounded-xl border-[3px] backdrop-blur-xs transition-transform duration-75 ${
            dir === -1
              ? 'scale-95 border-white bg-[#39ff14] text-[#0b0417] shadow-[0_0_24px_rgba(57,255,20,0.85)]'
              : 'border-[#7c4dff] bg-[#1a0c38]/80 text-[#f4f0ff]'
          }`}
        >
          <ChevronLeft className="h-9 w-9 sm:h-10 sm:w-10" strokeWidth={3} />
        </div>
        <div
          className={`flex h-full items-center justify-center rounded-xl border-[3px] backdrop-blur-xs transition-transform duration-75 ${
            dir === 1
              ? 'scale-95 border-white bg-[#39ff14] text-[#0b0417] shadow-[0_0_24px_rgba(57,255,20,0.85)]'
              : 'border-[#7c4dff] bg-[#1a0c38]/80 text-[#f4f0ff]'
          }`}
        >
          <ChevronRight className="h-9 w-9 sm:h-10 sm:w-10" strokeWidth={3} />
        </div>
      </div>

      {/* Right Side: Big Crimson Red / Neon Jump Button */}
      <button
        type="button"
        data-game-control="jump"
        onPointerDown={(e) => {
          e.preventDefault();
          jumpPointerIdRef.current = e.pointerId;
          e.currentTarget.setPointerCapture(e.pointerId);
          setJumping(true);
          onJumpPress();
        }}
        onPointerUp={(e) => {
          if (jumpPointerIdRef.current === e.pointerId) releaseJump();
        }}
        onPointerCancel={(e) => {
          if (jumpPointerIdRef.current === e.pointerId) releaseJump();
        }}
        onContextMenu={(e) => e.preventDefault()}
        className={`game-lock pointer-events-auto flex h-[86px] w-[86px] flex-col items-center justify-center rounded-xl border-[3px] backdrop-blur-xs transition-transform duration-75 sm:h-[94px] sm:w-[94px] ${
          jumping
            ? 'scale-92 border-white bg-[#ff2e54] text-white shadow-[0_0_28px_rgba(255,46,84,0.95)]'
            : 'border-[#ffc2ce] bg-[#ff2e54]/90 text-white shadow-[0_5px_0_#881337,0_10px_24px_-6px_rgba(255,46,84,0.7)]'
        }`}
        aria-label="Jump Button"
      >
        <ArrowUp className="h-8 w-8 sm:h-9 sm:w-9" strokeWidth={3} />
        <span className="font-pixel mt-0.5 text-[9px] font-bold">{jumpLabel}</span>
      </button>
    </div>
  );
};
