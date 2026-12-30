package com.google.android.play.core.assetpacks;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.zip.ZipException;
import org.apache.commons.io.FileUtils;

/* JADX INFO: compiled from: com.google.android.play:asset-delivery@@2.3.0 */
/* JADX INFO: loaded from: classes.dex */
final class ce {
    /* JADX WARN: Multi-variable type inference failed */
    static AssetLocation a(String str, String str2) throws IOException {
        AssetLocation assetLocation;
        char c;
        char c2;
        int i;
        Long lValueOf;
        int i2;
        int i3 = 0;
        com.google.android.play.core.assetpacks.internal.aj.b(str != null, "Attempted to get file location from a null apk path.");
        com.google.android.play.core.assetpacks.internal.aj.b(str2 != null, String.format("Attempted to get file location in apk %s with a null file path.", str));
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        byte[] bArr = new byte[22];
        randomAccessFile.seek(randomAccessFile.length() - 22);
        randomAccessFile.readFully(bArr);
        cd cdVarB = cc.b(bArr, 0) == 1347093766 ? b(bArr) : null;
        if (cdVarB == null) {
            long length = randomAccessFile.length() - 22;
            assetLocation = null;
            c = 2;
            int iMin = (int) Math.min(FileUtils.ONE_KB, randomAccessFile.length());
            byte[] bArr2 = new byte[iMin];
            byte[] bArr3 = new byte[22];
            long jMax = length;
            while (true) {
                long j = length - 65536;
                long j2 = j < 0 ? 0L : j;
                long j3 = length;
                jMax = Math.max((jMax - ((long) iMin)) + 3, j2);
                randomAccessFile.seek(jMax);
                randomAccessFile.readFully(bArr2);
                int i4 = iMin - 4;
                while (true) {
                    if (i4 >= 0) {
                        switch (bArr2[i4]) {
                            case 5:
                                i2 = 2;
                                break;
                            case 6:
                                i2 = 3;
                                break;
                            case 75:
                                i2 = 1;
                                break;
                            case 80:
                                i2 = i3;
                                break;
                            default:
                                i2 = -1;
                                break;
                        }
                        if (i2 >= 0 && i4 >= i2) {
                            c2 = 3;
                            if (cc.b(bArr2, i4 - i2) == 1347093766) {
                                randomAccessFile.seek((jMax + ((long) i4)) - ((long) i2));
                                randomAccessFile.readFully(bArr3);
                                cdVarB = b(bArr3);
                            }
                        }
                        i4 -= 4;
                    } else {
                        if (jMax == j2) {
                            Object[] objArr = new Object[1];
                            objArr[i3] = str;
                            throw new ZipException(String.format("End Of Central Directory signature not found in APK %s", objArr));
                        }
                        length = j3;
                        i3 = i3;
                    }
                }
            }
        } else {
            i3 = 0;
            assetLocation = null;
            c = 2;
            c2 = 3;
        }
        byte[] bytes = str2.getBytes("UTF-8");
        byte[] bArr4 = new byte[46];
        byte[] bArr5 = new byte[str2.length()];
        long jA = cdVarB.a;
        int i5 = i3;
        while (true) {
            if (i5 < cdVarB.b) {
                randomAccessFile.seek(jA);
                randomAccessFile.readFully(bArr4);
                int iB = cc.b(bArr4, i3);
                if (iB != 1347092738) {
                    Integer numValueOf = Integer.valueOf(i5);
                    Integer numValueOf2 = Integer.valueOf(cdVarB.b);
                    Integer numValueOf3 = Integer.valueOf(iB);
                    Object[] objArr2 = new Object[6];
                    objArr2[0] = str2;
                    objArr2[1] = str;
                    objArr2[c] = numValueOf;
                    objArr2[c2] = numValueOf2;
                    objArr2[4] = numValueOf3;
                    objArr2[5] = 1347092738;
                    throw new ZipException(String.format("Missing central directory file header signature when looking for file %s in APK %s. Read %d entries out of %d. Found %d instead of the header signature %d.", objArr2));
                }
                i = 4;
                randomAccessFile.seek(jA + 28);
                int iA = cc.a(bArr4, 28);
                if (iA == str2.length()) {
                    randomAccessFile.seek(46 + jA);
                    randomAccessFile.read(bArr5);
                    if (Arrays.equals(bArr5, bytes)) {
                        lValueOf = Long.valueOf(cc.c(bArr4, 42));
                    }
                }
                jA += (long) (iA + 46 + cc.a(bArr4, 30) + cc.a(bArr4, 32));
                i5++;
                i3 = 0;
            } else {
                i = 4;
                lValueOf = assetLocation;
            }
        }
        if (lValueOf == 0) {
            return assetLocation;
        }
        long jLongValue = lValueOf.longValue();
        byte[] bArr6 = new byte[8];
        randomAccessFile.seek(22 + jLongValue);
        randomAccessFile.readFully(bArr6);
        return new bq(str, jLongValue + 30 + ((long) cc.a(bArr6, i)) + ((long) cc.a(bArr6, 6)), cc.c(bArr6, 0));
    }

    private static cd b(byte[] bArr) {
        int iA = cc.a(bArr, 10);
        return new cd(cc.c(bArr, 16), cc.c(bArr, 12), iA);
    }
}
