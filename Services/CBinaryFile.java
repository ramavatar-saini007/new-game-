package Services;

import kotlin.UByte;

/* JADX INFO: loaded from: classes7.dex */
public class CBinaryFile {
    public boolean bUnicode;
    public byte[] data;
    public int pointer = 0;

    public CBinaryFile(byte[] array, boolean unicode) {
        this.data = array;
        this.bUnicode = unicode;
    }

    public void setUnicode(boolean unicode) {
        this.bUnicode = unicode;
    }

    public void read(byte[] b) {
        int size = b.length;
        if (this.pointer + size <= this.data.length) {
            for (int n = 0; n < size; n++) {
                b[n] = this.data[this.pointer + n];
            }
            this.pointer += size;
            return;
        }
        for (int n2 = 0; n2 < size; n2++) {
            b[n2] = 0;
        }
    }

    public void skipBytes(int n) {
        if (this.pointer + n <= this.data.length) {
            this.pointer += n;
        }
    }

    public int getFilePointer() {
        return this.pointer;
    }

    public void seek(int pos) {
        if (pos <= this.data.length) {
            this.pointer = pos;
        }
    }

    public byte readByte() {
        if (this.pointer + 1 <= this.data.length) {
            byte[] bArr = this.data;
            int i = this.pointer;
            this.pointer = i + 1;
            return bArr[i];
        }
        return (byte) 0;
    }

    public short readShort() {
        if (this.pointer + 2 <= this.data.length) {
            byte[] bArr = this.data;
            int i = this.pointer;
            this.pointer = i + 1;
            int b1 = bArr[i] & UByte.MAX_VALUE;
            byte[] bArr2 = this.data;
            int i2 = this.pointer;
            this.pointer = i2 + 1;
            int b2 = bArr2[i2] & UByte.MAX_VALUE;
            return (short) ((b2 * 256) + b1);
        }
        return (short) 0;
    }

    public int readUnsignedShort() {
        if (this.pointer + 2 <= this.data.length) {
            byte[] bArr = this.data;
            int i = this.pointer;
            this.pointer = i + 1;
            int b1 = bArr[i] & UByte.MAX_VALUE;
            byte[] bArr2 = this.data;
            int i2 = this.pointer;
            this.pointer = i2 + 1;
            int b2 = bArr2[i2] & UByte.MAX_VALUE;
            return (b2 * 256) + b1;
        }
        return 0;
    }

    public int readImageHandle() {
        int handle = readUnsignedShort();
        if (handle == 65535) {
            return -1;
        }
        return handle;
    }

    public int readInt() {
        if (this.pointer + 4 <= this.data.length) {
            byte[] bArr = this.data;
            int i = this.pointer;
            this.pointer = i + 1;
            int b1 = bArr[i] & UByte.MAX_VALUE;
            byte[] bArr2 = this.data;
            int i2 = this.pointer;
            this.pointer = i2 + 1;
            int b2 = bArr2[i2] & UByte.MAX_VALUE;
            byte[] bArr3 = this.data;
            int i3 = this.pointer;
            this.pointer = i3 + 1;
            int b3 = bArr3[i3] & UByte.MAX_VALUE;
            byte[] bArr4 = this.data;
            int i4 = this.pointer;
            this.pointer = i4 + 1;
            int b4 = bArr4[i4] & UByte.MAX_VALUE;
            return (16777216 * b4) + (65536 * b3) + (b2 * 256) + b1;
        }
        return 0;
    }

    public float readFloat() {
        byte[] bArr = this.data;
        int i = this.pointer;
        this.pointer = i + 1;
        int b1 = bArr[i] & UByte.MAX_VALUE;
        byte[] bArr2 = this.data;
        int i2 = this.pointer;
        this.pointer = i2 + 1;
        int b2 = bArr2[i2] & UByte.MAX_VALUE;
        byte[] bArr3 = this.data;
        int i3 = this.pointer;
        this.pointer = i3 + 1;
        int b3 = bArr3[i3] & UByte.MAX_VALUE;
        byte[] bArr4 = this.data;
        int i4 = this.pointer;
        this.pointer = i4 + 1;
        int b4 = bArr4[i4] & UByte.MAX_VALUE;
        int total = (16777216 * b4) + (65536 * b3) + (b2 * 256) + b1;
        return (float) (((double) total) / 65536.0d);
    }

    public int readColor() {
        if (this.pointer + 4 <= this.data.length) {
            byte[] bArr = this.data;
            int i = this.pointer;
            this.pointer = i + 1;
            int b1 = bArr[i] & UByte.MAX_VALUE;
            byte[] bArr2 = this.data;
            int i2 = this.pointer;
            this.pointer = i2 + 1;
            int b2 = bArr2[i2] & UByte.MAX_VALUE;
            byte[] bArr3 = this.data;
            int i3 = this.pointer;
            this.pointer = i3 + 1;
            int b3 = bArr3[i3] & UByte.MAX_VALUE;
            this.pointer++;
            return (65536 * b1) + (b2 * 256) + b3;
        }
        return 0;
    }

    public char readChar() {
        if (this.pointer + 2 <= this.data.length) {
            byte[] bArr = this.data;
            int i = this.pointer;
            this.pointer = i + 1;
            int b1 = bArr[i] & UByte.MAX_VALUE;
            byte[] bArr2 = this.data;
            int i2 = this.pointer;
            this.pointer = i2 + 1;
            int b2 = bArr2[i2] & UByte.MAX_VALUE;
            return (char) ((b2 * 256) + b1);
        }
        return (char) 0;
    }

    public void readChar(char[] b) {
        if (this.pointer + (b.length * 2) <= this.data.length) {
            for (int n = 0; n < b.length; n++) {
                byte[] bArr = this.data;
                int i = this.pointer;
                this.pointer = i + 1;
                int b1 = bArr[i] & UByte.MAX_VALUE;
                byte[] bArr2 = this.data;
                int i2 = this.pointer;
                this.pointer = i2 + 1;
                int b2 = bArr2[i2] & UByte.MAX_VALUE;
                b[n] = (char) ((b2 * 256) + b1);
            }
        }
    }

    public String readString(int size) {
        if (!this.bUnicode) {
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
            try {
                return new String(bb, CFile.charset);
            } catch (Exception e) {
                return "";
            }
        }
        char[] b2 = new char[size];
        readChar(b2);
        int n2 = 0;
        while (n2 < size && b2[n2] != 0) {
            n2++;
        }
        char[] bb2 = new char[n2];
        for (int m2 = 0; m2 < n2; m2++) {
            bb2[m2] = b2[m2];
        }
        return new String(bb2);
    }

    public String readString() {
        char b;
        byte b2;
        int debut = getFilePointer();
        if (!this.bUnicode) {
            do {
                b2 = readByte();
            } while (b2 != 0);
            int end = getFilePointer();
            seek(debut);
            if ((end - debut) - 1 > 0) {
                byte[] c = new byte[(end - debut) - 1];
                read(c);
                skipBytes(1);
                try {
                    return new String(c, CFile.charset);
                } catch (Exception e) {
                    return "";
                }
            }
            skipBytes(1);
            return "";
        }
        do {
            b = readChar();
        } while (b != 0);
        int end2 = getFilePointer();
        seek(debut);
        if ((end2 - debut) - 2 > 0) {
            int l = ((end2 - debut) - 2) / 2;
            char[] c2 = new char[l];
            readChar(c2);
            skipBytes(2);
            return new String(c2);
        }
        skipBytes(2);
        return "";
    }

    public CFontInfo readLogFont() {
        CFontInfo info = new CFontInfo();
        info.lfHeight = readInt();
        if (info.lfHeight < 0) {
            info.lfHeight = -info.lfHeight;
        }
        skipBytes(12);
        info.lfWeight = readInt();
        info.lfItalic = readByte();
        info.lfUnderline = readByte();
        info.lfStrikeOut = readByte();
        skipBytes(5);
        info.lfFaceName = readString(32);
        return info;
    }

    public CFontInfo readLogFont16() {
        CFontInfo info = new CFontInfo();
        info.lfHeight = readShort();
        if (info.lfHeight < 0) {
            info.lfHeight = -info.lfHeight;
        }
        skipBytes(6);
        info.lfWeight = readShort();
        info.lfItalic = readByte();
        info.lfUnderline = readByte();
        info.lfStrikeOut = readByte();
        skipBytes(5);
        boolean oldUnicode = this.bUnicode;
        this.bUnicode = false;
        info.lfFaceName = readString(32);
        this.bUnicode = oldUnicode;
        return info;
    }

    public void skipString() {
        char b;
        byte b2;
        if (!this.bUnicode) {
            do {
                b2 = readByte();
            } while (b2 != 0);
        } else {
            do {
                b = readChar();
            } while (b != 0);
        }
    }
}
