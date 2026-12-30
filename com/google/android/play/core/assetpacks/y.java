package com.google.android.play.core.assetpacks;

import androidx.work.WorkManager;

/* JADX INFO: compiled from: com.google.android.play:asset-delivery@@2.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class y implements com.google.android.play.core.assetpacks.internal.as {
    private final com.google.android.play.core.assetpacks.internal.aw a;

    public y(com.google.android.play.core.assetpacks.internal.aw awVar) {
        this.a = awVar;
    }

    @Override // com.google.android.play.core.assetpacks.internal.aw, com.google.android.play.core.assetpacks.internal.av
    public final /* bridge */ /* synthetic */ Object a() {
        WorkManager workManager = WorkManager.getInstance(((u) this.a).b());
        com.google.android.play.core.assetpacks.internal.ar.a(workManager);
        return workManager;
    }
}
