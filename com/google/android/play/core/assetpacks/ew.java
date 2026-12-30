package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: com.google.android.play:asset-delivery@@2.3.0 */
/* JADX INFO: loaded from: classes.dex */
final class ew {
    private static final com.google.android.play.core.assetpacks.internal.o a = new com.google.android.play.core.assetpacks.internal.o("PatchSliceTaskHandler");
    private final bm b;
    private final com.google.android.play.core.assetpacks.internal.aq c;

    ew(bm bmVar, com.google.android.play.core.assetpacks.internal.aq aqVar) {
        this.b = bmVar;
        this.c = aqVar;
    }

    public final void a(ev evVar) {
        InputStream gZIPInputStream;
        bm bmVar = this.b;
        String str = evVar.l;
        int i = evVar.a;
        long j = evVar.b;
        File fileH = bmVar.h(str, i, j);
        File file = new File(bmVar.i(str, i, j), evVar.f);
        try {
            InputStream inputStream = evVar.h;
            switch (evVar.e) {
                case 2:
                    gZIPInputStream = new GZIPInputStream(inputStream, 8192);
                    break;
                default:
                    gZIPInputStream = inputStream;
                    break;
            }
            try {
                bp bpVar = new bp(fileH, file);
                File fileP = this.b.p(evVar.l, evVar.c, evVar.d, evVar.f);
                if (!fileP.exists()) {
                    fileP.mkdirs();
                }
                fd fdVar = new fd(this.b, evVar.l, evVar.c, evVar.d, evVar.f);
                com.google.android.play.core.assetpacks.internal.am.a(bpVar, gZIPInputStream, new dc(fileP, fdVar), evVar.g);
                fdVar.i(0);
                gZIPInputStream.close();
                a.d("Patching and extraction finished for slice %s of pack %s.", evVar.f, evVar.l);
                ((z) this.c.a()).g(evVar.k, evVar.l, evVar.f, 0);
                try {
                    evVar.h.close();
                } catch (IOException e) {
                    a.e("Could not close file for slice %s of pack %s.", evVar.f, evVar.l);
                }
            } catch (Throwable th) {
                try {
                    gZIPInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (IOException e2) {
            a.b("IOException during patching %s.", e2.getMessage());
            throw new cz(String.format("Error patching slice %s of pack %s.", evVar.f, evVar.l), e2, evVar.k);
        }
    }
}
