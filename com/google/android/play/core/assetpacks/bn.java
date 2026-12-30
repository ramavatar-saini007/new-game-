package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: com.google.android.play:asset-delivery@@2.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class bn implements com.google.android.play.core.assetpacks.internal.as {
    private final com.google.android.play.core.assetpacks.internal.aw a;
    private final com.google.android.play.core.assetpacks.internal.aw b;

    public bn(com.google.android.play.core.assetpacks.internal.aw awVar, com.google.android.play.core.assetpacks.internal.aw awVar2) {
        this.a = awVar;
        this.b = awVar2;
    }

    @Override // com.google.android.play.core.assetpacks.internal.aw, com.google.android.play.core.assetpacks.internal.av
    public final /* bridge */ /* synthetic */ Object a() {
        return new bm(((u) this.a).b(), (et) this.b.a());
    }
}
