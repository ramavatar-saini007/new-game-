package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: com.google.android.play:asset-delivery@@2.3.0 */
/* JADX INFO: loaded from: classes.dex */
final class k extends ResultReceiver {
    final /* synthetic */ TaskCompletionSource a;
    final /* synthetic */ l b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    k(l lVar, Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.a = taskCompletionSource;
        this.b = lVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        switch (i) {
            case 1:
                this.a.trySetResult(-1);
                this.b.h.b(null);
                break;
            case 2:
                this.a.trySetResult(0);
                break;
            default:
                this.a.trySetException(new AssetPackException(-100));
                break;
        }
    }
}
