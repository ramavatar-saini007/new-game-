import React, { useEffect, useRef, useState } from 'react';
import {
  Play,
  Pause,
  RotateCcw,
  Volume2,
  VolumeX,
  Plus,
  Trash2,
  FileArchive,
  Layers,
  Zap,
  SlidersHorizontal,
  ChevronLeft,
  ChevronRight,
  ZoomIn,
  ZoomOut,
} from 'lucide-react';
import { CCNInspectorModal } from './components/CCNInspectorModal';
import { DEFAULT_APP } from './engine/demoFrames';
import { FusionRuntimeEngine } from './engine/runtime';
import type { CObject, RuntimeSnapshot } from './engine/types';

type TabKey = 'objects' | 'events' | 'globals';

export default function App() {
  const canvasRef = useRef<HTMLCanvasElement | null>(null);
  const engineRef = useRef<FusionRuntimeEngine | null>(null);
  const [snap, setSnap] = useState<RuntimeSnapshot | null>(null);
  const [activeTab, setActiveTab] = useState<TabKey>('objects');
  const [ccnOpen, setCcnOpen] = useState(false);

  useEffect(() => {
    const engine = new FusionRuntimeEngine(DEFAULT_APP, (next) => {
      setSnap(next);
    });
    engineRef.current = engine;

    if (canvasRef.current) {
      engine.attachCanvas(canvasRef.current);
    }
    engine.start();

    const onKeyDown = (e: KeyboardEvent) => {
      if (e.target instanceof HTMLInputElement || e.target instanceof HTMLTextAreaElement) return;
      if (['ArrowUp', 'ArrowDown', 'ArrowLeft', 'ArrowRight', 'Space'].includes(e.code)) {
        e.preventDefault();
      }
      engine.setKeyDown(e.code);
    };
    const onKeyUp = (e: KeyboardEvent) => {
      engine.setKeyUp(e.code);
    };
    const onBlur = () => engine.clearKeys();

    window.addEventListener('keydown', onKeyDown, { passive: false });
    window.addEventListener('keyup', onKeyUp);
    window.addEventListener('blur', onBlur);

    return () => {
      window.removeEventListener('keydown', onKeyDown);
      window.removeEventListener('keyup', onKeyUp);
      window.removeEventListener('blur', onBlur);
      engine.stop();
    };
  }, []);

  const engine = engineRef.current;
  const frames = engine?.getFrames() ?? DEFAULT_APP.frames;
  const currentFrame = frames[snap?.frameIndex ?? 0] ?? DEFAULT_APP.frames[0];
  const selectedObj: CObject | null =
    snap?.objects.find((o) => o.uid === engine?.selectedUid) ?? null;

  const getCanvasCoords = (e: React.MouseEvent<HTMLCanvasElement>) => {
    const canvas = canvasRef.current;
    if (!canvas) return { x: 0, y: 0 };
    const rect = canvas.getBoundingClientRect();
    return {
      x: ((e.clientX - rect.left) / rect.width) * canvas.width,
      y: ((e.clientY - rect.top) / rect.height) * canvas.height,
    };
  };

  return (
    <div className="flex h-screen flex-col overflow-hidden bg-[#121417] text-[#e6e9ef]">
      {/* Top Toolbar */}
      <header className="flex h-12 shrink-0 items-center justify-between border-b border-slate-800/90 bg-[#171a20] px-4">
        <div className="flex items-center gap-3">
          <div className="flex h-7 w-7 items-center justify-center rounded-md bg-sky-500/15 text-sky-400">
            <Layers className="h-4 w-4" />
          </div>
          <div>
            <div className="text-sm font-semibold tracking-tight text-slate-100">Fusion Web Runtime</div>
          </div>
          <div className="mx-1 h-4 w-px bg-slate-800" />
          <div className="flex items-center gap-1">
            <button
              onClick={() => engine?.loadFrame((snap?.frameIndex ?? 0) - 1, false)}
              className="rounded p-1 text-slate-400 transition hover:bg-slate-800 hover:text-slate-100"
              title="Previous Frame"
            >
              <ChevronLeft className="h-4 w-4" />
            </button>
            <select
              value={snap?.frameIndex ?? 0}
              onChange={(e) => engine?.loadFrame(Number(e.target.value), false)}
              className="rounded border border-slate-700/80 bg-slate-900 px-2 py-1 text-xs font-medium text-slate-200 focus:border-sky-500 focus:outline-none"
            >
              {frames.map((f, idx) => (
                <option key={f.id} value={idx}>
                  Frame {idx + 1}: {f.name}
                </option>
              ))}
            </select>
            <button
              onClick={() => engine?.loadFrame((snap?.frameIndex ?? 0) + 1, false)}
              className="rounded p-1 text-slate-400 transition hover:bg-slate-800 hover:text-slate-100"
              title="Next Frame"
            >
              <ChevronRight className="h-4 w-4" />
            </button>
          </div>
        </div>

        <div className="flex items-center gap-1.5">
          <button
            onClick={() => engine?.setPaused(!(snap?.paused ?? false))}
            className={`flex items-center gap-1.5 rounded-md px-2.5 py-1 text-xs font-medium transition ${
              snap?.paused
                ? 'bg-emerald-500/20 text-emerald-300 hover:bg-emerald-500/30'
                : 'bg-slate-800 text-slate-200 hover:bg-slate-700'
            }`}
          >
            {snap?.paused ? <Play className="h-3.5 w-3.5" /> : <Pause className="h-3.5 w-3.5" />}
            {snap?.paused ? 'Resume' : 'Pause'}
          </button>
          <button
            onClick={() => engine?.loadFrame(snap?.frameIndex ?? 0, true)}
            className="flex items-center gap-1.5 rounded-md bg-slate-800 px-2.5 py-1 text-xs font-medium text-slate-200 transition hover:bg-slate-700"
            title="Restart Frame"
          >
            <RotateCcw className="h-3.5 w-3.5" />
            Restart
          </button>
          <div className="mx-1 h-4 w-px bg-slate-800" />
          <button
            onClick={() => engine?.setTargetZoom((snap?.zoom ?? 1) - 0.15)}
            className="rounded p-1.5 text-slate-400 transition hover:bg-slate-800 hover:text-slate-100"
            title="Zoom Out"
          >
            <ZoomOut className="h-3.5 w-3.5" />
          </button>
          <button
            onClick={() => engine?.setTargetZoom(1)}
            className="rounded px-1.5 py-1 font-mono text-[11px] text-slate-300 hover:bg-slate-800"
            title="Reset Zoom"
          >
            {Math.round((snap?.zoom ?? 1) * 100)}%
          </button>
          <button
            onClick={() => engine?.setTargetZoom((snap?.zoom ?? 1) + 0.15)}
            className="rounded p-1.5 text-slate-400 transition hover:bg-slate-800 hover:text-slate-100"
            title="Zoom In"
          >
            <ZoomIn className="h-3.5 w-3.5" />
          </button>
          <button
            onClick={() => engine?.toggleMute()}
            className="rounded p-1.5 text-slate-400 transition hover:bg-slate-800 hover:text-slate-100"
            title={snap?.muted ? 'Unmute Audio' : 'Mute Audio'}
          >
            {snap?.muted ? <VolumeX className="h-3.5 w-3.5 text-rose-400" /> : <Volume2 className="h-3.5 w-3.5" />}
          </button>
          <div className="mx-1 h-4 w-px bg-slate-800" />
          <button
            onClick={() => setCcnOpen(true)}
            className="flex items-center gap-1.5 rounded-md border border-sky-500/30 bg-sky-500/10 px-2.5 py-1 text-xs font-medium text-sky-300 transition hover:bg-sky-500/20"
          >
            <FileArchive className="h-3.5 w-3.5" />
            Inspect .ccn
          </button>
        </div>
      </header>

      {/* Main Split Workspace */}
      <div className="flex min-h-0 flex-1 overflow-hidden">
        {/* Runtime Canvas Viewport */}
        <main className="flex min-w-0 flex-1 flex-col bg-[#0d0f13]">
          <div className="flex min-h-0 flex-1 items-center justify-center p-4">
            <div className="relative flex max-h-full max-w-full flex-col overflow-hidden rounded-lg border border-slate-700/70 shadow-2xl">
              <canvas
                ref={canvasRef}
                width={800}
                height={480}
                onMouseMove={(e) => {
                  const pt = getCanvasCoords(e);
                  engine?.setPointer(pt.x, pt.y);
                }}
                onMouseDown={(e) => {
                  const pt = getCanvasCoords(e);
                  engine?.setPointer(pt.x, pt.y, true);
                  engine?.handleCanvasClick(pt.x, pt.y);
                }}
                onMouseUp={() => engine?.setPointer(0, 0, false)}
                className="block max-h-[calc(100vh-170px)] w-auto max-w-full cursor-crosshair bg-[#0f1620]"
              />
            </div>
          </div>

          {/* Bottom Controls Bar */}
          <div className="flex h-10 shrink-0 items-center justify-between border-t border-slate-800/80 bg-[#14171c] px-4 text-xs text-slate-400">
            <span>{currentFrame.controlsHint}</span>
            <div className="flex items-center gap-2">
              <span className="text-slate-500">Spawn:</span>
              {currentFrame.templates.slice(0, 4).map((tpl) => (
                <button
                  key={tpl.id}
                  onClick={() => engine?.spawnTemplateById(tpl.id)}
                  className="flex items-center gap-1 rounded border border-slate-700/80 bg-slate-800/70 px-2 py-0.5 text-[11px] font-medium text-slate-200 transition hover:border-slate-500 hover:bg-slate-700"
                >
                  <Plus className="h-3 w-3 text-slate-400" />
                  {tpl.name}
                </button>
              ))}
            </div>
          </div>
        </main>

        {/* Right Inspector Sidebar */}
        <aside className="flex w-80 shrink-0 flex-col border-l border-slate-800/90 bg-[#171a20]">
          {/* Tabs */}
          <div className="grid shrink-0 grid-cols-3 border-b border-slate-800 text-xs font-medium">
            <TabButton
              active={activeTab === 'objects'}
              onClick={() => setActiveTab('objects')}
              icon={<Layers className="h-3.5 w-3.5" />}
              label="Objects"
            />
            <TabButton
              active={activeTab === 'events'}
              onClick={() => setActiveTab('events')}
              icon={<Zap className="h-3.5 w-3.5" />}
              label="Events"
            />
            <TabButton
              active={activeTab === 'globals'}
              onClick={() => setActiveTab('globals')}
              icon={<SlidersHorizontal className="h-3.5 w-3.5" />}
              label="Globals"
            />
          </div>

          <div className="min-h-0 flex-1 overflow-y-auto p-3">
            {activeTab === 'objects' && (
              <div className="space-y-3">
                <div className="text-[11px] font-medium uppercase tracking-wider text-slate-500">
                  Active Instances ({snap?.objects.length ?? 0})
                </div>

                <div className="max-h-56 space-y-1 overflow-y-auto pr-0.5">
                  {snap?.objects.map((obj) => {
                    const isSelected = obj.uid === engine?.selectedUid;
                    return (
                      <button
                        key={obj.uid}
                        onClick={() => {
                          if (engine) {
                            engine.selectedUid = obj.uid;
                            setSnap({ ...snap });
                          }
                        }}
                        className={`flex w-full items-center justify-between rounded-md border px-2.5 py-1.5 text-left text-xs transition ${
                          isSelected
                            ? 'border-sky-500/50 bg-sky-500/10 text-sky-100'
                            : 'border-slate-800/80 bg-slate-900/40 text-slate-300 hover:border-slate-700'
                        }`}
                      >
                        <div className="flex items-center gap-2 overflow-hidden">
                          <span
                            className="h-2.5 w-2.5 shrink-0 rounded-full"
                            style={{ backgroundColor: obj.color }}
                          />
                          <span className="truncate font-medium">{obj.name}</span>
                          <span className="text-[10px] text-slate-500">#{obj.uid}</span>
                        </div>
                        <span className="shrink-0 font-mono text-[10px] text-slate-500">
                          {obj.movement.type}
                        </span>
                      </button>
                    );
                  })}
                </div>

                {selectedObj && (
                  <div className="space-y-3 rounded-lg border border-slate-800 bg-slate-900/50 p-3">
                    <div className="flex items-center justify-between">
                      <div className="flex items-center gap-2">
                        <span
                          className="h-3 w-3 rounded-sm"
                          style={{ backgroundColor: selectedObj.color }}
                        />
                        <span className="text-xs font-semibold text-slate-100">
                          {selectedObj.name} #{selectedObj.uid}
                        </span>
                      </div>
                      <button
                        onClick={() => engine?.destroyObjectByUid(selectedObj.uid)}
                        className="rounded p-1 text-slate-500 transition hover:bg-rose-500/15 hover:text-rose-400"
                        title="Destroy Instance"
                      >
                        <Trash2 className="h-3.5 w-3.5" />
                      </button>
                    </div>

                    <div className="grid grid-cols-2 gap-2 text-xs">
                      <label className="space-y-1">
                        <span className="text-[10px] uppercase tracking-wider text-slate-500">X</span>
                        <input
                          type="number"
                          value={Math.round(selectedObj.x)}
                          onChange={(e) => engine?.updateObject(selectedObj.uid, { x: Number(e.target.value) })}
                          className="w-full rounded border border-slate-700 bg-slate-950 px-2 py-1 font-mono text-xs text-slate-200 focus:border-sky-500 focus:outline-none"
                        />
                      </label>
                      <label className="space-y-1">
                        <span className="text-[10px] uppercase tracking-wider text-slate-500">Y</span>
                        <input
                          type="number"
                          value={Math.round(selectedObj.y)}
                          onChange={(e) => engine?.updateObject(selectedObj.uid, { y: Number(e.target.value) })}
                          className="w-full rounded border border-slate-700 bg-slate-950 px-2 py-1 font-mono text-xs text-slate-200 focus:border-sky-500 focus:outline-none"
                        />
                      </label>
                      <label className="space-y-1">
                        <span className="text-[10px] uppercase tracking-wider text-slate-500">Dir (0–31)</span>
                        <input
                          type="number"
                          min={0}
                          max={31}
                          value={Math.round(selectedObj.dir)}
                          onChange={(e) => engine?.updateObject(selectedObj.uid, { dir: Number(e.target.value) })}
                          className="w-full rounded border border-slate-700 bg-slate-950 px-2 py-1 font-mono text-xs text-slate-200 focus:border-sky-500 focus:outline-none"
                        />
                      </label>
                      <label className="space-y-1">
                        <span className="text-[10px] uppercase tracking-wider text-slate-500">Speed</span>
                        <input
                          type="number"
                          min={0}
                          max={100}
                          value={Math.round(selectedObj.speed)}
                          onChange={(e) => engine?.updateObject(selectedObj.uid, { speed: Number(e.target.value) })}
                          className="w-full rounded border border-slate-700 bg-slate-950 px-2 py-1 font-mono text-xs text-slate-200 focus:border-sky-500 focus:outline-none"
                        />
                      </label>
                    </div>

                    <div className="space-y-1.5 border-t border-slate-800 pt-2.5">
                      <div className="text-[10px] uppercase tracking-wider text-slate-500">
                        Alterable Values
                      </div>
                      <div className="grid grid-cols-2 gap-1.5">
                        {selectedObj.values.slice(0, 4).map((val, i) => (
                          <label key={i} className="flex items-center gap-1.5 text-[11px]">
                            <span className="w-4 font-mono text-slate-500">{String.fromCharCode(65 + i)}</span>
                            <input
                              type="number"
                              value={val}
                              onChange={(e) =>
                                engine?.updateObjectValue(selectedObj.uid, i, Number(e.target.value))
                              }
                              className="w-full rounded border border-slate-700/80 bg-slate-950 px-1.5 py-0.5 font-mono text-[11px] text-slate-200"
                            />
                          </label>
                        ))}
                      </div>
                    </div>

                    <div className="flex items-center gap-2 border-t border-slate-800 pt-2.5">
                      <button
                        onClick={() => engine?.updateObject(selectedObj.uid, { stopped: !selectedObj.stopped })}
                        className="flex-1 rounded border border-slate-700 bg-slate-800 py-1 text-[11px] font-medium text-slate-200 hover:bg-slate-700"
                      >
                        {selectedObj.stopped ? 'Start Movement' : 'Stop Movement'}
                      </button>
                      <button
                        onClick={() => engine?.updateObject(selectedObj.uid, { visible: !selectedObj.visible })}
                        className="flex-1 rounded border border-slate-700 bg-slate-800 py-1 text-[11px] font-medium text-slate-200 hover:bg-slate-700"
                      >
                        {selectedObj.visible ? 'Hide' : 'Show'}
                      </button>
                    </div>
                  </div>
                )}
              </div>
            )}

            {activeTab === 'events' && (
              <div className="space-y-2">
                <div className="text-[11px] font-medium uppercase tracking-wider text-slate-500">
                  Condition → Action Sheet
                </div>
                {snap?.events.map((ev) => {
                  const recentlyFired =
                    ev.lastTriggeredAt !== undefined && snap.elapsedMs - ev.lastTriggeredAt < 250;
                  return (
                    <div
                      key={ev.id}
                      className={`rounded-lg border p-2.5 transition ${
                        !ev.enabled
                          ? 'border-slate-800/60 bg-slate-900/20 opacity-50'
                          : recentlyFired
                          ? 'border-sky-500/50 bg-sky-500/10'
                          : 'border-slate-800 bg-slate-900/50'
                      }`}
                    >
                      <div className="flex items-start justify-between gap-2">
                        <label className="flex cursor-pointer items-start gap-2">
                          <input
                            type="checkbox"
                            checked={ev.enabled}
                            onChange={() => engine?.toggleEvent(ev.id)}
                            className="mt-0.5 accent-sky-500"
                          />
                          <div>
                            <div className="text-xs font-medium text-slate-200">{ev.name}</div>
                            <div className="mt-0.5 text-[10px] text-slate-500">
                              {ev.group} · {ev.triggerCount ?? 0} triggers
                            </div>
                          </div>
                        </label>
                      </div>
                    </div>
                  );
                })}
              </div>
            )}

            {activeTab === 'globals' && (
              <div className="space-y-4">
                <div className="grid grid-cols-2 gap-2">
                  <div className="rounded-lg border border-slate-800 bg-slate-900/50 p-2.5">
                    <div className="text-[10px] uppercase tracking-wider text-slate-500">Score</div>
                    <div className="mt-0.5 font-mono text-base font-semibold text-sky-300">
                      {snap?.score ?? 0}
                    </div>
                  </div>
                  <div className="rounded-lg border border-slate-800 bg-slate-900/50 p-2.5">
                    <div className="text-[10px] uppercase tracking-wider text-slate-500">Lives</div>
                    <div className="mt-0.5 font-mono text-base font-semibold text-rose-300">
                      {snap?.lives ?? 3}
                    </div>
                  </div>
                </div>

                <div className="space-y-2">
                  <div className="text-[11px] font-medium uppercase tracking-wider text-slate-500">
                    Global Values
                  </div>
                  <div className="grid grid-cols-2 gap-1.5">
                    {snap?.globalValues.map((val, idx) => (
                      <label
                        key={idx}
                        className="flex items-center justify-between gap-2 rounded border border-slate-800 bg-slate-900/40 px-2 py-1 text-xs"
                      >
                        <span className="font-mono text-[11px] text-slate-500">GV{idx}</span>
                        <input
                          type="number"
                          value={val}
                          onChange={(e) => engine?.updateGlobalValue(idx, Number(e.target.value))}
                          className="w-16 bg-transparent text-right font-mono text-xs text-slate-200 focus:outline-none"
                        />
                      </label>
                    ))}
                  </div>
                </div>

                <div className="space-y-2">
                  <div className="text-[11px] font-medium uppercase tracking-wider text-slate-500">
                    Recent Events
                  </div>
                  <div className="space-y-1 font-mono text-[11px]">
                    {snap?.recentLogs.slice(0, 8).map((log) => (
                      <div
                        key={log.id}
                        className="truncate rounded border border-slate-800/70 bg-slate-950/60 px-2 py-1 text-slate-400"
                        title={log.summary}
                      >
                        <span className="text-slate-600">{(log.time / 1000).toFixed(1)}s</span>{' '}
                        <span className="text-slate-300">{log.summary}</span>
                      </div>
                    ))}
                  </div>
                </div>
              </div>
            )}
          </div>
        </aside>
      </div>

      <CCNInspectorModal open={ccnOpen} onClose={() => setCcnOpen(false)} />
    </div>
  );
}

const TabButton: React.FC<{
  active: boolean;
  onClick: () => void;
  icon: React.ReactNode;
  label: string;
}> = ({ active, onClick, icon, label }) => (
  <button
    onClick={onClick}
    className={`flex items-center justify-center gap-1.5 border-b-2 py-2.5 transition ${
      active
        ? 'border-sky-400 bg-sky-500/5 text-sky-300'
        : 'border-transparent text-slate-400 hover:bg-slate-800/40 hover:text-slate-200'
    }`}
  >
    {icon}
    {label}
  </button>
);
