import React, { useRef, useState } from 'react';
import { FileArchive, Upload, X, AlertCircle, CheckCircle2 } from 'lucide-react';
import { formatBytes, parseCCNBuffer } from '../engine/ccnParser';
import type { CCNReport } from '../engine/types';

interface CCNInspectorModalProps {
  open: boolean;
  onClose: () => void;
}

export const CCNInspectorModal: React.FC<CCNInspectorModalProps> = ({ open, onClose }) => {
  const inputRef = useRef<HTMLInputElement>(null);
  const [report, setReport] = useState<CCNReport | null>(null);
  const [dragActive, setDragActive] = useState(false);

  if (!open) return null;

  const handleFile = async (file: File) => {
    const buffer = await file.arrayBuffer();
    setReport(parseCCNBuffer(file.name, buffer));
  };

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/70 p-4 backdrop-blur-xs">
      <div className="flex max-h-[85vh] w-full max-w-2xl flex-col overflow-hidden rounded-xl border border-slate-700/80 bg-[#171a20] shadow-2xl">
        <div className="flex items-center justify-between border-b border-slate-800 px-5 py-3.5">
          <div className="flex items-center gap-2.5">
            <FileArchive className="h-4 w-4 text-sky-400" />
            <h2 className="text-sm font-semibold text-slate-100">CCN Binary Inspector</h2>
          </div>
          <button
            onClick={onClose}
            className="rounded-md p-1 text-slate-400 transition hover:bg-slate-800 hover:text-slate-100"
          >
            <X className="h-4 w-4" />
          </button>
        </div>

        <div className="flex-1 space-y-4 overflow-y-auto p-5">
          <p className="text-xs leading-relaxed text-slate-400">
            The imported repository contained only the decompiled Clickteam Fusion 2.5 Android runtime without its binary{' '}
            <code className="rounded bg-slate-800 px-1.5 py-0.5 font-mono text-[11px] text-slate-200">
              application.ccn
            </code>{' '}
            asset. Upload an archive from{' '}
            <code className="rounded bg-slate-800 px-1.5 py-0.5 font-mono text-[11px] text-slate-200">
              res/raw/application.ccn
            </code>{' '}
            or{' '}
            <code className="rounded bg-slate-800 px-1.5 py-0.5 font-mono text-[11px] text-slate-200">
              assets/application.ccn
            </code>{' '}
            to parse its header and chunk table directly in the browser.
          </p>

          <div
            onDragOver={(e) => {
              e.preventDefault();
              setDragActive(true);
            }}
            onDragLeave={() => setDragActive(false)}
            onDrop={(e) => {
              e.preventDefault();
              setDragActive(false);
              const f = e.dataTransfer.files?.[0];
              if (f) handleFile(f);
            }}
            onClick={() => inputRef.current?.click()}
            className={`cursor-pointer rounded-lg border border-dashed px-6 py-8 text-center transition ${
              dragActive
                ? 'border-sky-400 bg-sky-500/10'
                : 'border-slate-700 bg-slate-900/50 hover:border-slate-500 hover:bg-slate-900'
            }`}
          >
            <input
              ref={inputRef}
              type="file"
              accept=".ccn,.dat,.bin"
              className="hidden"
              onChange={(e) => {
                const f = e.target.files?.[0];
                if (f) handleFile(f);
              }}
            />
            <Upload className="mx-auto mb-2 h-6 w-6 text-slate-400" />
            <div className="text-sm font-medium text-slate-200">Drop application.ccn here or click to browse</div>
            <div className="mt-1 text-xs text-slate-500">Supports PAMU (Unicode) and PAME (ANSI) archives</div>
          </div>

          {report && (
            <div className="space-y-4">
              <div
                className={`flex items-start gap-2.5 rounded-lg border px-3.5 py-2.5 text-xs ${
                  report.valid && !report.error
                    ? 'border-emerald-500/30 bg-emerald-500/10 text-emerald-200'
                    : 'border-amber-500/30 bg-amber-500/10 text-amber-200'
                }`}
              >
                {report.valid && !report.error ? (
                  <CheckCircle2 className="mt-0.5 h-4 w-4 shrink-0 text-emerald-400" />
                ) : (
                  <AlertCircle className="mt-0.5 h-4 w-4 shrink-0 text-amber-400" />
                )}
                <div>
                  <div className="font-semibold">
                    {report.fileName} ({formatBytes(report.fileSize)})
                  </div>
                  <div className="mt-0.5 opacity-90">
                    {report.error
                      ? report.error
                      : `Valid ${report.magic} (${report.unicode ? 'Unicode' : 'ANSI'}) archive · Runtime v${report.runtimeVersion}`}
                  </div>
                </div>
              </div>

              {report.chunks.length > 0 && (
                <>
                  <div className="grid grid-cols-2 gap-2 sm:grid-cols-4">
                    <Stat label="App Name" value={report.appName || '—'} />
                    <Stat
                      label="Window"
                      value={report.windowWidth ? `${report.windowWidth}×${report.windowHeight}` : '—'}
                    />
                    <Stat label="Frames" value={String(report.frameCount ?? report.counts.frames)} />
                    <Stat label="Images" value={String(report.counts.images)} />
                    <Stat label="Sounds" value={String(report.counts.sounds)} />
                    <Stat label="Extensions" value={String(report.counts.extensions)} />
                    <Stat label="Global Vals" value={String(report.counts.globalValues)} />
                    <Stat label="Chunks" value={String(report.chunks.length)} />
                  </div>

                  <div className="overflow-hidden rounded-lg border border-slate-800">
                    <div className="max-h-56 overflow-y-auto">
                      <table className="w-full text-left text-xs">
                        <thead className="sticky top-0 bg-slate-900 text-slate-400">
                          <tr>
                            <th className="px-3 py-2 font-medium">Offset</th>
                            <th className="px-3 py-2 font-medium">ID</th>
                            <th className="px-3 py-2 font-medium">Chunk</th>
                            <th className="px-3 py-2 text-right font-medium">Size</th>
                          </tr>
                        </thead>
                        <tbody className="divide-y divide-slate-800/70 font-mono text-[11px] text-slate-300">
                          {report.chunks.map((c, idx) => (
                            <tr key={`${c.offset}-${idx}`} className="hover:bg-slate-800/40">
                              <td className="px-3 py-1.5 text-slate-500">0x{c.offset.toString(16).padStart(6, '0')}</td>
                              <td className="px-3 py-1.5 text-sky-300">{c.id}</td>
                              <td className="px-3 py-1.5 text-slate-200">{c.name}</td>
                              <td className="px-3 py-1.5 text-right text-slate-400">{formatBytes(c.size)}</td>
                            </tr>
                          ))}
                        </tbody>
                      </table>
                    </div>
                  </div>
                </>
              )}
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

const Stat: React.FC<{ label: string; value: string }> = ({ label, value }) => (
  <div className="rounded-md border border-slate-800 bg-slate-900/60 px-2.5 py-2">
    <div className="text-[10px] uppercase tracking-wider text-slate-500">{label}</div>
    <div className="mt-0.5 truncate font-mono text-xs font-medium text-slate-200">{value}</div>
  </div>
);
