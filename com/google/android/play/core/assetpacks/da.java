package com.google.android.play.core.assetpacks;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.play:asset-delivery@@2.3.0 */
/* JADX INFO: loaded from: classes.dex */
final class da {
    private static final com.google.android.play.core.assetpacks.internal.o a = new com.google.android.play.core.assetpacks.internal.o("ExtractorLooper");
    private final dt b;
    private final cp c;
    private final fh d;
    private final ej e;
    private final en f;
    private final ew g;
    private final fa h;
    private final dw i;
    private final AtomicBoolean j = new AtomicBoolean(false);
    private final com.google.android.play.core.assetpacks.internal.aq k;

    da(dt dtVar, com.google.android.play.core.assetpacks.internal.aq aqVar, cp cpVar, fh fhVar, ej ejVar, en enVar, ew ewVar, fa faVar, dw dwVar) {
        this.b = dtVar;
        this.k = aqVar;
        this.c = cpVar;
        this.d = fhVar;
        this.e = ejVar;
        this.f = enVar;
        this.g = ewVar;
        this.h = faVar;
        this.i = dwVar;
    }

    private final void b(int i, Exception exc) {
        try {
            this.b.m(i, 5);
            this.b.n(i);
        } catch (cz e) {
            a.b("Error during error handling: %s", exc.getMessage());
        }
    }

    final void a() throws Throwable {
        dv dvVarA;
        a.a("Run extractor loop", new Object[0]);
        if (!this.j.compareAndSet(false, true)) {
            a.e("runLoop already looping; return", new Object[0]);
            return;
        }
        while (true) {
            try {
                dvVarA = this.i.a();
            } catch (cz e) {
                a.b("Error while getting next extraction task: %s", e.getMessage());
                if (e.a >= 0) {
                    ((z) this.k.a()).i(e.a);
                    b(e.a, e);
                    dvVarA = null;
                } else {
                    dvVarA = null;
                }
            }
            if (dvVarA == null) {
                this.j.set(false);
                return;
            }
            try {
                if (dvVarA instanceof co) {
                    this.c.a((co) dvVarA);
                } else if (dvVarA instanceof fg) {
                    this.d.a((fg) dvVarA);
                } else if (dvVarA instanceof ei) {
                    this.e.a((ei) dvVarA);
                } else if (dvVarA instanceof el) {
                    this.f.b((el) dvVarA);
                } else if (dvVarA instanceof ev) {
                    this.g.a((ev) dvVarA);
                } else if (dvVarA instanceof ey) {
                    this.h.b((ey) dvVarA);
                } else {
                    a.b("Unknown task type: %s", dvVarA.getClass().getName());
                }
            } catch (Exception e2) {
                a.b("Error during extraction task: %s", e2.getMessage());
                ((z) this.k.a()).i(dvVarA.k);
                b(dvVarA.k, e2);
            }
        }
    }
}
