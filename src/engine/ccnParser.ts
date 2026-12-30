import type { CCNChunkInfo, CCNReport } from './types';

// Chunk IDs ported directly from Application/CRunApp.java and Services/CChunk.java
const CHUNK_NAMES: Record<number, string> = {
  8739: 'APPHEADER',
  8740: 'APPNAME',
  8741: 'AUTHOR',
  8742: 'MENU',
  8743: 'EXTPATH',
  8745: 'OILIST',
  8747: 'FRAMEHANDLES',
  8748: 'EXTDATA',
  8749: 'ADDITIONAL_EXT',
  8750: 'EDITOR_FILENAME',
  8751: 'TARGET_FILENAME',
  8752: 'APPDOC',
  8753: 'OTHEREXTS',
  8754: 'GLOBALVALUES',
  8755: 'GLOBALSTRINGS',
  8756: 'EXTENSIONS',
  8757: 'EXTENSIONSTORAGE',
  8758: 'BINFILES',
  8760: 'EMBEDDEDFILES',
  8763: 'ABOUT',
  8764: 'COPYRIGHT',
  8767: 'OI_LIST_EX',
  8768: 'APPICON',
  8771: 'EFFECTBANK',
  8773: 'APPHEADER2',
  8774: 'CODEPAGE',
  8775: 'FRAMEOFFSET',
  8776: 'ADMOB',
  8779: 'ANDROID_MENU',
  8789: 'GLOBAL_OI_EFFECTS',
  13107: 'FRAME',
  17664: 'IMAGE_SHAPES',
  26214: 'IMAGEBANK',
  26215: 'FONTBANK',
  26216: 'SOUNDBANK',
  26217: 'MUSICBANK',
  32639: 'CHUNK_LAST',
};

class BinaryReader {
  private view: DataView;
  private bytes: Uint8Array;
  public pos = 0;
  public unicode = false;

  constructor(buffer: ArrayBuffer) {
    this.view = new DataView(buffer);
    this.bytes = new Uint8Array(buffer);
  }

  remaining(): number {
    return this.bytes.length - this.pos;
  }

  readBytes(len: number): Uint8Array {
    const out = this.bytes.slice(this.pos, this.pos + len);
    this.pos += len;
    return out;
  }

  readByte(): number {
    if (this.pos >= this.bytes.length) return 0;
    return this.view.getUint8(this.pos++);
  }

  readShort(): number {
    if (this.pos + 2 > this.bytes.length) return 0;
    const v = this.view.getInt16(this.pos, true);
    this.pos += 2;
    return v;
  }

  readUShort(): number {
    if (this.pos + 2 > this.bytes.length) return 0;
    const v = this.view.getUint16(this.pos, true);
    this.pos += 2;
    return v;
  }

  readInt(): number {
    if (this.pos + 4 > this.bytes.length) return 0;
    const v = this.view.getInt32(this.pos, true);
    this.pos += 4;
    return v;
  }

  skip(n: number): void {
    this.pos = Math.min(this.bytes.length, Math.max(0, this.pos + n));
  }

  readColorHex(): string {
    const r = this.readByte();
    const g = this.readByte();
    const b = this.readByte();
    this.readByte(); // reserved/alpha
    const toHex = (c: number) => c.toString(16).padStart(2, '0');
    return `#${toHex(r)}${toHex(g)}${toHex(b)}`;
  }

  readAString(maxBytes: number): string {
    const end = Math.min(this.bytes.length, this.pos + maxBytes);
    if (this.unicode) {
      const chars: number[] = [];
      while (this.pos + 1 < end) {
        const code = this.view.getUint16(this.pos, true);
        this.pos += 2;
        if (code === 0) break;
        chars.push(code);
      }
      return String.fromCharCode(...chars);
    } else {
      const chars: number[] = [];
      while (this.pos < end) {
        const code = this.bytes[this.pos++];
        if (code === 0) break;
        chars.push(code);
      }
      return String.fromCharCode(...chars);
    }
  }
}

export function parseCCNBuffer(fileName: string, buffer: ArrayBuffer): CCNReport {
  const reader = new BinaryReader(buffer);
  const report: CCNReport = {
    fileName,
    fileSize: buffer.byteLength,
    magic: '',
    unicode: false,
    runtimeVersion: 0,
    runtimeSubVersion: 0,
    valid: false,
    chunks: [],
    counts: {
      frames: 0,
      images: 0,
      fonts: 0,
      sounds: 0,
      music: 0,
      extensions: 0,
      embeddedFiles: 0,
      globalValues: 0,
      globalStrings: 0,
    },
  };

  if (buffer.byteLength < 16) {
    report.error = 'File is too small to be a valid Clickteam Fusion .ccn archive.';
    return report;
  }

  const magicBytes = reader.readBytes(4);
  const magic = String.fromCharCode(...magicBytes);
  report.magic = magic;

  // CRunApp.load(): PAME (80,65,77,69) = ANSI, PAMU (80,65,77,85) = Unicode
  if (magic === 'PAME') {
    report.unicode = false;
  } else if (magic === 'PAMU') {
    report.unicode = true;
  } else {
    report.error = `Unrecognized magic header "${magic}". Expected PAMU (Unicode) or PAME (ANSI).`;
    return report;
  }

  reader.unicode = report.unicode;
  report.runtimeVersion = reader.readShort();
  report.runtimeSubVersion = reader.readShort();
  reader.skip(4); // product version
  reader.skip(4); // build version

  if (report.runtimeVersion !== 770) {
    report.error = `Unsupported runtime version ${report.runtimeVersion} (expected 770). Parsing chunk table anyway.`;
  } else {
    report.valid = true;
  }

  const MAX_CHUNKS = 512;
  let guard = 0;

  while (reader.remaining() >= 8 && guard < MAX_CHUNKS) {
    guard++;
    const offset = reader.pos;
    const chID = reader.readUShort();
    const chFlags = reader.readUShort();
    const chSize = reader.readInt();

    const chunkInfo: CCNChunkInfo = {
      offset,
      id: chID,
      name: CHUNK_NAMES[chID] ?? `CHUNK_${chID}`,
      flags: chFlags,
      size: chSize,
    };
    report.chunks.push(chunkInfo);

    if (chID === 32639) break; // CHUNK_LAST
    if (chSize < 0 || chSize > reader.remaining()) {
      report.error = report.error ?? `Chunk ${chunkInfo.name} declares invalid size ${chSize} at offset ${offset}.`;
      break;
    }

    const posEnd = reader.pos + chSize;

    switch (chID) {
      case 8739: {
        // loadAppHeader()
        if (chSize >= 96) {
          reader.skip(4); // header size
          reader.skip(8); // gaFlags, gaNewFlags, gaMode, gaOtherFlags
          report.windowWidth = reader.readShort();
          report.windowHeight = reader.readShort();
          report.initialScore = reader.readInt();
          report.initialLives = reader.readInt();
          reader.skip(4 * 2); // pcCtrlType[4]
          reader.skip(4 * 8 * 2); // pcCtrlKeys[4][8]
          report.borderColor = reader.readColorHex();
          report.frameCount = reader.readInt();
          report.frameRate = reader.readInt();
        }
        break;
      }
      case 8740: {
        report.appName = reader.readAString(chSize);
        break;
      }
      case 8754: {
        if (chSize >= 2) {
          report.counts.globalValues = reader.readUShort();
        }
        break;
      }
      case 8755: {
        if (chSize >= 2) {
          report.counts.globalStrings = reader.readUShort();
        }
        break;
      }
      case 8756: {
        if (chSize >= 2) {
          report.counts.extensions = reader.readUShort();
        }
        break;
      }
      case 8760: {
        if (chSize >= 4) {
          report.counts.embeddedFiles = reader.readInt();
        }
        break;
      }
      case 13107: {
        report.counts.frames++;
        break;
      }
      case 26214: {
        if (chSize >= 4) report.counts.images = reader.readInt();
        break;
      }
      case 26215: {
        if (chSize >= 4) report.counts.fonts = reader.readInt();
        break;
      }
      case 26216: {
        if (chSize >= 4) report.counts.sounds = reader.readInt();
        break;
      }
      case 26217: {
        if (chSize >= 4) report.counts.music = reader.readInt();
        break;
      }
    }

    reader.pos = posEnd;
  }

  return report;
}

export function formatBytes(bytes: number): string {
  if (bytes < 1024) return `${bytes} B`;
  if (bytes < 1024 * 1024) return `${(bytes / 1024).toFixed(1)} KB`;
  return `${(bytes / (1024 * 1024)).toFixed(2)} MB`;
}
