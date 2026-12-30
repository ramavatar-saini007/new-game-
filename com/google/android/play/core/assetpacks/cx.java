package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import androidx.work.Data;
import androidx.work.ForegroundInfo;
import androidx.work.ListenableWorker;

/* JADX INFO: compiled from: com.google.android.play:asset-delivery@@2.3.0 */
/* JADX INFO: loaded from: classes.dex */
final class cx {
    private static final com.google.android.play.core.assetpacks.internal.o a = new com.google.android.play.core.assetpacks.internal.o("ExtractionWorker");
    private final dt b;
    private final da c;
    private final ep d;

    cx(dt dtVar, da daVar, ep epVar) {
        this.b = dtVar;
        this.c = daVar;
        this.d = epVar;
    }

    final ForegroundInfo a(Data data) {
        ep epVar = this.d;
        Bundle bundleA = cb.a(data);
        epVar.b(bundleA);
        return new ForegroundInfo(-1883842196, this.d.a(bundleA));
    }

    final ListenableWorker.Result b(Data data) throws Throwable {
        try {
            if (this.b.p(cb.b(data))) {
                this.c.a();
            }
            return ListenableWorker.Result.success();
        } catch (cz e) {
            a.b("Error while updating ExtractorSessionStoreView: %s", e.getMessage());
            return ListenableWorker.Result.failure();
        }
    }
}
