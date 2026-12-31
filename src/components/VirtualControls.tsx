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

  const btnSizeStyle: React.CSSProperties = {
    width: 'clamp(48px, min(13.5vh, 10vw), 72px)',
    height: 'clamp(48px, min(13.5vh, 10vw), 72px)',
    flexShrink: 0,
  };

  return (
    <div
      className="game-lock pointer-events-none fixed inset-x-0 bottom-0 z-30 flex items-end justify-between"
      style={{
        paddingLeft: 'max(1vw, env(safe-area-inset-left))',
        paddingRight: 'max(1vw, env(safe-area-inset-right))',
        paddingBottom: 'max(1.5vh, env(safe-area-inset-bottom))',
      }}
    >
      {/* Left Corner: Semi-Transparent Responsive Left/Right Pad */}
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
        className="game-lock pointer-events-auto flex shrink-0 items-center"
        style={{ gap: 'max(4px, 0.7vw)' }}
        aria-label="Movement Controls"
      >
        <div
          style={btnSizeStyle}
          className={`flex items-center justify-center rounded-xl border-2 backdrop-blur-[2px] transition-transform duration-75 sm:border-[3px] ${
            dir === -1
              ? 'scale-95 border-white/90 bg-[#39ff14]/75 text-[#0b0417] shadow-[0_0_16px_rgba(57,255,20,0.65)]'
              : 'border-[#7c4dff]/70 bg-[#1a0c38]/45 text-[#f4f0ff]/85'
          }`}
        >
          <ChevronLeft className="h-[52%] w-[52%]" strokeWidth={3} />
        </div>
        <div
          style={btnSizeStyle}
          className={`flex items-center justify-center rounded-xl border-2 backdrop-blur-[2px] transition-transform duration-75 sm:border-[3px] ${
            dir === 1
              ? 'scale-95 border-white/90 bg-[#39ff14]/75 text-[#0b0417] shadow-[0_0_16px_rgba(57,255,20,0.65)]'
              : 'border-[#7c4dff]/70 bg-[#1a0c38]/45 text-[#f4f0ff]/85'
          }`}
        >
          <ChevronRight className="h-[52%] w-[52%]" strokeWidth={3} />
        </div>
      </div>

      {/* Right Corner: Semi-Transparent Responsive Jump Button */}
      <button
        type="button"
        data-game-control="jump"
        style={btnSizeStyle}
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
        className={`game-lock pointer-events-auto flex flex-col items-center justify-center rounded-xl border-2 backdrop-blur-[2px] transition-transform duration-75 sm:border-[3px] ${
          jumping
            ? 'scale-92 border-white/95 bg-[#ff2e54]/85 text-white shadow-[0_0_18px_rgba(255,46,84,0.75)]'
            : 'border-[#ffc2ce]/75 bg-[#ff2e54]/45 text-white/90'
        }`}
        aria-label="Jump Button"
      >
        <ArrowUp className="h-[46%] w-[46%]" strokeWidth={3} />
        <span className="font-pixel text-[8px] font-bold leading-none">{jumpLabel}</span>
      </button>
    </div>
  );
};
