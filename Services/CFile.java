package Services;

import Runtime.Log;
import Runtime.MMFRuntime;
import android.content.pm.PackageInfo;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class CFile {
    public static final String charset = "iso-8859-1";
    public static final String charsetU16 = "UTF-16LE";
    public static final String charsetU8 = "utf-8";
    public long ptr;

    private native void allocNative(String str, int i);

    private native void freeNative();

    public native void close();

    public native int getFilePointer();

    public native void loadAll();

    public native void mmap();

    public native int read(byte[] bArr, int i, int i2);

    public native short readAShort();

    public native byte readByte();

    public native int readUnsignedByte();

    public native boolean rooted();

    public native void seek(int i);

    public native void setUnicode(boolean z);

    public native int skipBytes(int i);

    public native boolean unicode();

    public CFile(String filename) {
        allocNative(filename, CServices.getTotalMegaRAM());
    }

    public void finalize() {
        if (this.ptr != 0) {
            freeNative();
            this.ptr = 0L;
        }
    }

    public CFile(int resourceID, boolean loadAll) {
        String filename = "mmf-res-" + resourceID;
        File checkfile = new File(MMFRuntime.inst.getFilesDir() + "/" + filename);
        deleteOldMMF(resourceID);
        if (!checkfile.exists()) {
            if (MMFRuntime.inst.assetsAvailable) {
                MMFRuntime.inst.inputAssetToFile("application.ccn", filename);
            } else if (!MMFRuntime.inst.obbAvailable) {
                MMFRuntime.inst.inputStreamToFile(MMFRuntime.inst.getResources().openRawResource(resourceID), filename);
            } else {
                MMFRuntime.inst.inputStreamToFile(MMFRuntime.inst.getInputStreamFromOBB("res/raw/application.ccn"), filename);
            }
        } else {
            try {
                PackageInfo packageInfo = MMFRuntime.inst.getPackageManager().getPackageInfo(MMFRuntime.inst.getPackageName(), 0);
                if (packageInfo.firstInstallTime > checkfile.lastModified() || packageInfo.lastUpdateTime > checkfile.lastModified()) {
                    if (MMFRuntime.inst.assetsAvailable) {
                        MMFRuntime.inst.inputAssetToFile("application.ccn", filename);
                    } else if (!MMFRuntime.inst.obbAvailable) {
                        MMFRuntime.inst.inputStreamToFile(MMFRuntime.inst.getResources().openRawResource(resourceID), filename);
                        Log.Log("Updating magical apk");
                    } else {
                        MMFRuntime.inst.inputStreamToFile(MMFRuntime.inst.getInputStreamFromOBB("res/raw/application.ccn"), filename);
                        Log.Log("Updating magical exp");
                    }
                }
            } catch (Throwable t) {
                Log.Log("Error retrieving package info: " + t);
            }
        }
        allocNative(MMFRuntime.inst.getFilesDir() + "/" + filename, CServices.getTotalMegaRAM());
        if (loadAll) {
            loadAll();
            Log.Log("About to delete file: " + filename);
            MMFRuntime.inst.deleteFile(filename);
        }
    }

    public void seek(long pos) {
        seek((int) pos);
    }

    public int readAUnsignedShort() {
        int b1 = readUnsignedByte();
        int b2 = readUnsignedByte();
        return (b2 * 256) + b1;
    }

    public int readImageHandle() {
        int handle = readAUnsignedShort();
        if (handle == 65535) {
            return -1;
        }
        return handle;
    }

    public class InputStream extends java.io.InputStream {
        protected CFile file;
        protected int mark;
        protected int markExpires;
        protected long streamBegin;
        protected long streamEnd;

        public InputStream() {
        }

        @Override // java.io.InputStream
        public int available() {
            try {
                return (int) (this.streamEnd - ((long) this.file.getFilePointer()));
            } catch (Exception e) {
                return -1;
            }
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public void mark(int readlimit) {
            this.mark = this.file.getFilePointer();
            this.markExpires = this.mark + readlimit;
        }

        @Override // java.io.InputStream
        public void reset() throws IOException {
            if (this.mark == -1 || this.file.getFilePointer() > this.markExpires) {
                throw new IOException();
            }
            this.file.seek(this.mark);
        }

        @Override // java.io.InputStream
        public long skip(long n) {
            return this.file.skipBytes((int) n);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.file.getFilePointer() >= this.streamEnd) {
                return -1;
            }
            return this.file.readUnsignedByte();
        }

        @Override // java.io.InputStream
        public int read(byte[] b) throws IOException {
            return read(b, 0, b.length);
        }

        @Override // java.io.InputStream
        public int read(byte[] b, int offset, int length) throws IOException {
            long fp = this.file.getFilePointer();
            if (((long) length) + fp > this.streamEnd) {
                length = (int) (this.streamEnd - fp);
            }
            if (length <= 0) {
                return -1;
            }
            return this.file.read(b, offset, length);
        }
    }

    public InputStream getInputStream(int size) {
        InputStream inputStream = new InputStream();
        try {
            inputStream.streamBegin = getFilePointer();
            inputStream.streamEnd = inputStream.streamBegin + ((long) size);
            inputStream.file = this;
            inputStream.mark = -1;
            inputStream.markExpires = Integer.MAX_VALUE;
            return inputStream;
        } catch (Exception e) {
            return null;
        }
    }

    public char readAChar() {
        return (char) readAShort();
    }

    public void readAChar(char[] b) {
        for (int n = 0; n < b.length; n++) {
            int b1 = readUnsignedByte();
            int b2 = readUnsignedByte();
            b[n] = (char) ((b2 * 256) + b1);
        }
    }

    public int readAInt() {
        int b1 = readUnsignedByte();
        int b2 = readUnsignedByte();
        int b3 = readUnsignedByte();
        int b4 = readUnsignedByte();
        return (16777216 * b4) + (65536 * b3) + (b2 * 256) + b1;
    }

    public int readAColor() {
        int b1 = readUnsignedByte();
        int b2 = readUnsignedByte();
        int b3 = readUnsignedByte();
        readUnsignedByte();
        return (65536 * b1) + (b2 * 256) + b3;
    }

    public float readAFloat() {
        int b1 = readUnsignedByte();
        int b2 = readUnsignedByte();
        int b3 = readUnsignedByte();
        int b4 = readUnsignedByte();
        int total = (16777216 * b4) + (65536 * b3) + (b2 * 256) + b1;
        return total / 65536.0f;
    }

    public double readADouble() {
        int b1 = readUnsignedByte();
        int b2 = readUnsignedByte();
        int b3 = readUnsignedByte();
        int b4 = readUnsignedByte();
        int b5 = readUnsignedByte();
        int b6 = readUnsignedByte();
        int b7 = readUnsignedByte();
        int b8 = readUnsignedByte();
        long total1 = (((long) b4) * 16777216) + (((long) b3) * 65536) + (((long) b2) * 256) + ((long) b1);
        long total2 = (((long) b8) * 16777216) + (((long) b7) * 65536) + (((long) b6) * 256) + ((long) b5);
        long total = (total2 << 32) | total1;
        double temp = total / 65536.0d;
        return temp / 65536.0d;
    }

    public String readAString(int size) {
        try {
            if (!unicode()) {
                byte[] b = new byte[size];
                read(b);
                int n = 0;
                while (n < size && b[n] != 0) {
                    n++;
                }
                byte[] bb = new byte[n];
                for (int m = 0; m < n; m++) {
                    bb[m] = b[m];
                }
                return new String(bb, charset);
            }
            char[] b2 = new char[size];
            readAChar(b2);
            int n2 = 0;
            while (n2 < size && b2[n2] != 0) {
                n2++;
            }
            char[] bb2 = new char[n2];
            for (int m2 = 0; m2 < n2; m2++) {
                bb2[m2] = b2[m2];
            }
            return new String(bb2);
        } catch (Throwable th) {
            return "";
        }
    }

    public String readAString() {
        char b;
        int b2;
        String ret = "";
        try {
            int debut = getFilePointer();
            if (!unicode()) {
                do {
                    b2 = readUnsignedByte();
                } while (b2 != 0);
                long end = getFilePointer();
                seek(debut);
                if (end > debut + 1) {
                    byte[] c = new byte[(int) ((end - ((long) debut)) - 1)];
                    read(c);
                    ret = new String(c, charset);
                }
                skipBytes(1);
            } else {
                do {
                    b = readAChar();
                } while (b != 0);
                long end2 = getFilePointer();
                seek(debut);
                if (end2 > debut + 2) {
                    int l = ((int) ((end2 - ((long) debut)) - 1)) / 2;
                    char[] c2 = new char[l];
                    readAChar(c2);
                    ret = new String(c2);
                }
                skipBytes(2);
            }
            return ret;
        } catch (Throwable th) {
            return "";
        }
    }

    public int read(byte[] dest) {
        return read(dest, 0, dest.length);
    }

    public int read(byte[] dest, int length) {
        return read(dest, 0, length);
    }

    public void deleteOldMMF(int resourceID) {
        String pathToScan = MMFRuntime.inst.getFilesDir().getAbsolutePath();
        File folderToScan = new File(pathToScan);
        File[] listOfFiles = folderToScan.listFiles();
        if (listOfFiles != null) {
            for (int i = 0; i < listOfFiles.length; i++) {
                if (listOfFiles[i].isFile()) {
                    String mmf_file = listOfFiles[i].getName();
                    if (mmf_file.startsWith("mmf-res") && !mmf_file.endsWith("-" + String.valueOf(resourceID))) {
                        MMFRuntime.inst.deleteFile(mmf_file);
                    }
                }
            }
        }
    }
}
