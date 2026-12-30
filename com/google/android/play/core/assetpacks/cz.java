package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: com.google.android.play:asset-delivery@@2.3.0 */
/* JADX INFO: loaded from: classes.dex */
final class cz extends RuntimeException {
    final int a;

    cz(String str) {
        super(str);
        this.a = -1;
    }

    cz(String str, int i) {
        super(str);
        this.a = i;
    }

    cz(String str, Exception exc) {
        super(str, exc);
        this.a = -1;
    }

    cz(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
