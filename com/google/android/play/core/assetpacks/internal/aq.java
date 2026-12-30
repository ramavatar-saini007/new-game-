package com.google.android.play.core.assetpacks.internal;

/* JADX INFO: compiled from: com.google.android.play:asset-delivery@@2.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class aq implements as {
    private static final Object a = new Object();
    private volatile as b;
    private volatile Object c = a;

    private aq(as asVar) {
        this.b = asVar;
    }

    public static as b(as asVar) {
        return asVar instanceof aq ? asVar : new aq(asVar);
    }

    public static aq c(as asVar) {
        return new aq(asVar);
    }

    private final synchronized Object d() {
        Object objA;
        objA = this.c;
        if (objA == a) {
            objA = this.b.a();
            Object obj = this.c;
            if (obj != a && obj != objA) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + objA + ". This is likely due to a circular dependency.");
            }
            this.c = objA;
            this.b = null;
        }
        return objA;
    }

    @Override // com.google.android.play.core.assetpacks.internal.aw, com.google.android.play.core.assetpacks.internal.av
    public final Object a() {
        Object obj = this.c;
        return obj == a ? d() : obj;
    }
}
