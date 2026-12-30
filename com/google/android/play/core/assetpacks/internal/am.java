package com.google.android.play.core.assetpacks.internal;

import androidx.recyclerview.widget.ItemTouchHelper;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.android.play:asset-delivery@@2.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class am {
    public static long a(an anVar, InputStream inputStream, OutputStream outputStream, long j) throws Throwable {
        OutputStream outputStream2;
        DataInputStream dataInputStream;
        byte[] bArr = new byte[16384];
        DataInputStream dataInputStream2 = new DataInputStream(new BufferedInputStream(inputStream, 4096));
        int i = dataInputStream2.readInt();
        if (i != -771763713) {
            throw new al("Unexpected magic=".concat(String.valueOf(String.format("%x", Integer.valueOf(i)))));
        }
        int i2 = dataInputStream2.read();
        if (i2 != 4) {
            throw new al("Unexpected version=" + i2);
        }
        long j2 = 0;
        while (true) {
            long j3 = j - j2;
            try {
                int unsignedShort = dataInputStream2.read();
                switch (unsignedShort) {
                    case -1:
                        throw new IOException("Patch file overrun");
                    case 0:
                        outputStream.flush();
                        return j2;
                    case 247:
                        dataInputStream = dataInputStream2;
                        outputStream2 = outputStream;
                        unsignedShort = dataInputStream.readUnsignedShort();
                        c(bArr, dataInputStream, outputStream2, unsignedShort, j3);
                        j2 += (long) unsignedShort;
                        dataInputStream2 = dataInputStream;
                        outputStream = outputStream2;
                        break;
                    case 248:
                        outputStream2 = outputStream;
                        unsignedShort = dataInputStream2.readInt();
                        dataInputStream = dataInputStream2;
                        c(bArr, dataInputStream, outputStream2, unsignedShort, j3);
                        j2 += (long) unsignedShort;
                        dataInputStream2 = dataInputStream;
                        outputStream = outputStream2;
                        break;
                    case 249:
                        outputStream2 = outputStream;
                        long unsignedShort2 = dataInputStream2.readUnsignedShort();
                        int i3 = dataInputStream2.read();
                        if (i3 == -1) {
                            throw new IOException("Unexpected end of patch");
                        }
                        b(bArr, anVar, outputStream2, unsignedShort2, i3, j3);
                        dataInputStream = dataInputStream2;
                        unsignedShort = i3;
                        j2 += (long) unsignedShort;
                        dataInputStream2 = dataInputStream;
                        outputStream = outputStream2;
                        break;
                        break;
                    case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                        an anVar2 = anVar;
                        outputStream2 = outputStream;
                        long unsignedShort3 = dataInputStream2.readUnsignedShort();
                        int unsignedShort4 = dataInputStream2.readUnsignedShort();
                        b(bArr, anVar2, outputStream2, unsignedShort3, unsignedShort4, j3);
                        anVar = anVar2;
                        dataInputStream = dataInputStream2;
                        unsignedShort = unsignedShort4;
                        j2 += (long) unsignedShort;
                        dataInputStream2 = dataInputStream;
                        outputStream = outputStream2;
                        break;
                    case 251:
                        an anVar3 = anVar;
                        outputStream2 = outputStream;
                        long unsignedShort5 = dataInputStream2.readUnsignedShort();
                        int i4 = dataInputStream2.readInt();
                        b(bArr, anVar3, outputStream2, unsignedShort5, i4, j3);
                        anVar = anVar3;
                        unsignedShort = i4;
                        dataInputStream = dataInputStream2;
                        j2 += (long) unsignedShort;
                        dataInputStream2 = dataInputStream;
                        outputStream = outputStream2;
                        break;
                    case 252:
                        outputStream2 = outputStream;
                        long j4 = dataInputStream2.readInt();
                        int i5 = dataInputStream2.read();
                        if (i5 == -1) {
                            throw new IOException("Unexpected end of patch");
                        }
                        an anVar4 = anVar;
                        b(bArr, anVar4, outputStream2, j4, i5, j3);
                        anVar = anVar4;
                        unsignedShort = i5;
                        dataInputStream = dataInputStream2;
                        j2 += (long) unsignedShort;
                        dataInputStream2 = dataInputStream;
                        outputStream = outputStream2;
                        break;
                        break;
                    case 253:
                        an anVar5 = anVar;
                        outputStream2 = outputStream;
                        long j5 = dataInputStream2.readInt();
                        int unsignedShort6 = dataInputStream2.readUnsignedShort();
                        b(bArr, anVar5, outputStream2, j5, unsignedShort6, j3);
                        anVar = anVar5;
                        dataInputStream = dataInputStream2;
                        unsignedShort = unsignedShort6;
                        j2 += (long) unsignedShort;
                        dataInputStream2 = dataInputStream;
                        outputStream = outputStream2;
                        break;
                    case 254:
                        an anVar6 = anVar;
                        outputStream2 = outputStream;
                        long j6 = dataInputStream2.readInt();
                        int i6 = dataInputStream2.readInt();
                        b(bArr, anVar6, outputStream2, j6, i6, j3);
                        anVar = anVar6;
                        unsignedShort = i6;
                        dataInputStream = dataInputStream2;
                        j2 += (long) unsignedShort;
                        dataInputStream2 = dataInputStream;
                        outputStream = outputStream2;
                        break;
                    case 255:
                        long j7 = dataInputStream2.readLong();
                        int i7 = dataInputStream2.readInt();
                        an anVar7 = anVar;
                        outputStream2 = outputStream;
                        b(bArr, anVar7, outputStream2, j7, i7, j3);
                        anVar = anVar7;
                        unsignedShort = i7;
                        dataInputStream = dataInputStream2;
                        j2 += (long) unsignedShort;
                        dataInputStream2 = dataInputStream;
                        outputStream = outputStream2;
                        break;
                    default:
                        dataInputStream = dataInputStream2;
                        outputStream2 = outputStream;
                        try {
                            c(bArr, dataInputStream, outputStream2, unsignedShort, j3);
                            j2 += (long) unsignedShort;
                            dataInputStream2 = dataInputStream;
                            outputStream = outputStream2;
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            outputStream2.flush();
                            throw th2;
                        }
                        break;
                }
            } catch (Throwable th3) {
                th = th3;
                outputStream2 = outputStream;
            }
        }
    }

    private static void b(byte[] bArr, an anVar, OutputStream outputStream, long j, int i, long j2) throws IOException {
        if (i < 0) {
            throw new IOException("copyLength negative");
        }
        if (j < 0) {
            throw new IOException("inputOffset negative");
        }
        long j3 = i;
        if (j3 > j2) {
            throw new IOException("Output length overrun");
        }
        try {
            InputStream inputStreamC = new ao(anVar, j, j3).c();
            while (i > 0) {
                try {
                    int iMin = Math.min(i, 16384);
                    int i2 = 0;
                    while (i2 < iMin) {
                        int i3 = inputStreamC.read(bArr, i2, iMin - i2);
                        if (i3 == -1) {
                            throw new IOException("truncated input stream");
                        }
                        i2 += i3;
                        throw new IOException("patch underrun", e);
                    }
                    outputStream.write(bArr, 0, iMin);
                    i -= iMin;
                } catch (Throwable th) {
                    try {
                        inputStreamC.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            inputStreamC.close();
        } catch (EOFException e) {
            throw new IOException("patch underrun", e);
        }
    }

    private static void c(byte[] bArr, DataInputStream dataInputStream, OutputStream outputStream, int i, long j) throws IOException {
        if (i < 0) {
            throw new IOException("copyLength negative");
        }
        if (i > j) {
            throw new IOException("Output length overrun");
        }
        while (i > 0) {
            try {
                int iMin = Math.min(i, 16384);
                dataInputStream.readFully(bArr, 0, iMin);
                outputStream.write(bArr, 0, iMin);
                i -= iMin;
            } catch (EOFException e) {
                throw new IOException("patch underrun");
            }
        }
    }
}
