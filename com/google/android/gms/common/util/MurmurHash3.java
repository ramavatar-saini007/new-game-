package com.google.android.gms.common.util;

import androidx.collection.ScatterMapKt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class MurmurHash3 {
    private MurmurHash3() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int murmurhash3_x86_32(byte[] data, int offset, int len, int seed) {
        int i;
        int i2 = offset;
        while (true) {
            i = (len & (-4)) + offset;
            if (i2 >= i) {
                break;
            }
            int i3 = ((data[i2] & 255) | ((data[i2 + 1] & 255) << 8) | ((data[i2 + 2] & 255) << 16) | (data[i2 + 3] << 24)) * ScatterMapKt.MurmurHashC1;
            int i4 = seed ^ (((i3 >>> 17) | (i3 << 15)) * 461845907);
            seed = (((i4 >>> 19) | (i4 << 13)) * 5) - 430675100;
            i2 += 4;
        }
        int i5 = 0;
        switch (len & 3) {
            case 1:
                int i6 = ((data[i] & 255) | i5) * ScatterMapKt.MurmurHashC1;
                seed ^= ((i6 >>> 17) | (i6 << 15)) * 461845907;
                break;
            case 2:
                i5 |= (data[i + 1] & 255) << 8;
                int i7 = ((data[i] & 255) | i5) * ScatterMapKt.MurmurHashC1;
                seed ^= ((i7 >>> 17) | (i7 << 15)) * 461845907;
                break;
            case 3:
                i5 = (data[i + 2] & 255) << 16;
                i5 |= (data[i + 1] & 255) << 8;
                int i8 = ((data[i] & 255) | i5) * ScatterMapKt.MurmurHashC1;
                seed ^= ((i8 >>> 17) | (i8 << 15)) * 461845907;
                break;
        }
        int i9 = seed ^ len;
        int i10 = (i9 ^ (i9 >>> 16)) * (-2048144789);
        int i11 = (i10 ^ (i10 >>> 13)) * (-1028477387);
        return i11 ^ (i11 >>> 16);
    }
}
