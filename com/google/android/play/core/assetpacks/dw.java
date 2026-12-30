package com.google.android.play.core.assetpacks;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.play:asset-delivery@@2.3.0 */
/* JADX INFO: loaded from: classes.dex */
final class dw {
    private static final com.google.android.play.core.assetpacks.internal.o a = new com.google.android.play.core.assetpacks.internal.o("ExtractorTaskFinder");
    private final dt b;
    private final bm c;
    private final cf d;

    dw(dt dtVar, bm bmVar, cf cfVar) {
        this.b = dtVar;
        this.c = bmVar;
        this.d = cfVar;
    }

    private final boolean b(dq dqVar, dr drVar) {
        dp dpVar = dqVar.c;
        String str = dpVar.a;
        long j = dpVar.b;
        return new fd(this.c, str, dqVar.b, j, drVar.a).m();
    }

    private static boolean c(dr drVar) {
        int i = drVar.f;
        return i == 1 || i == 2;
    }

    final dv a() {
        int i;
        ey eyVar;
        dv dvVar;
        el elVar;
        int i2;
        ei eiVar;
        fg fgVar;
        char c;
        co coVar;
        ev evVar;
        int iA;
        try {
            this.b.j();
            ArrayList arrayList = new ArrayList();
            for (dq dqVar : this.b.i().values()) {
                if (bl.b(dqVar.c.d)) {
                    arrayList.add(dqVar);
                }
            }
            if (arrayList.isEmpty()) {
                dvVar = null;
            } else {
                Map mapT = this.c.t();
                Iterator it = arrayList.iterator();
                while (true) {
                    i = 0;
                    if (!it.hasNext()) {
                        eyVar = null;
                        break;
                    }
                    dq dqVar2 = (dq) it.next();
                    Long l = (Long) mapT.get(dqVar2.c.a);
                    if (l != null && dqVar2.c.b == l.longValue()) {
                        a.a("Found promote pack task for session %s with pack %s.", Integer.valueOf(dqVar2.a), dqVar2.c.a);
                        int i3 = dqVar2.a;
                        String str = dqVar2.c.a;
                        eyVar = new ey(i3, str, this.c.a(str), dqVar2.b, dqVar2.c.b);
                        break;
                    }
                }
                if (eyVar == null) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            elVar = null;
                            break;
                        }
                        dq dqVar3 = (dq) it2.next();
                        try {
                            bm bmVar = this.c;
                            dp dpVar = dqVar3.c;
                            if (bmVar.b(dpVar.a, dqVar3.b, dpVar.b) == dqVar3.c.f.size()) {
                                a.a("Found final move task for session %s with pack %s.", Integer.valueOf(dqVar3.a), dqVar3.c.a);
                                int i4 = dqVar3.a;
                                dp dpVar2 = dqVar3.c;
                                elVar = new el(i4, dpVar2.a, dqVar3.b, dpVar2.b, dpVar2.c);
                                break;
                            }
                        } catch (IOException e) {
                            throw new cz(String.format("Failed to check number of completed merges for session %s, pack %s", Integer.valueOf(dqVar3.a), dqVar3.c.a), e, dqVar3.a);
                        }
                    }
                    if (elVar == null) {
                        Iterator it3 = arrayList.iterator();
                        loop3: while (true) {
                            if (!it3.hasNext()) {
                                i2 = i;
                                eiVar = null;
                                break;
                            }
                            dq dqVar4 = (dq) it3.next();
                            dp dpVar3 = dqVar4.c;
                            if (bl.b(dpVar3.d)) {
                                Iterator it4 = dpVar3.f.iterator();
                                while (it4.hasNext()) {
                                    dr drVar = (dr) it4.next();
                                    bm bmVar2 = this.c;
                                    dp dpVar4 = dqVar4.c;
                                    i2 = i;
                                    Iterator it5 = it4;
                                    if (bmVar2.q(dpVar4.a, dqVar4.b, dpVar4.b, drVar.a).exists()) {
                                        com.google.android.play.core.assetpacks.internal.o oVar = a;
                                        Integer numValueOf = Integer.valueOf(dqVar4.a);
                                        String str2 = dqVar4.c.a;
                                        String str3 = drVar.a;
                                        Object[] objArr = new Object[3];
                                        objArr[i2] = numValueOf;
                                        objArr[1] = str2;
                                        objArr[2] = str3;
                                        oVar.a("Found merge task for session %s with pack %s and slice %s.", objArr);
                                        int i5 = dqVar4.a;
                                        dp dpVar5 = dqVar4.c;
                                        eiVar = new ei(i5, dpVar5.a, dqVar4.b, dpVar5.b, drVar.a);
                                        break loop3;
                                    }
                                    i = i2;
                                    it4 = it5;
                                }
                            }
                        }
                        if (eiVar == null) {
                            Iterator it6 = arrayList.iterator();
                            loop5: while (true) {
                                if (!it6.hasNext()) {
                                    fgVar = null;
                                    break;
                                }
                                dq dqVar5 = (dq) it6.next();
                                dp dpVar6 = dqVar5.c;
                                if (bl.b(dpVar6.d)) {
                                    for (dr drVar2 : dpVar6.f) {
                                        if (b(dqVar5, drVar2)) {
                                            bm bmVar3 = this.c;
                                            dp dpVar7 = dqVar5.c;
                                            if (bmVar3.p(dpVar7.a, dqVar5.b, dpVar7.b, drVar2.a).exists()) {
                                                com.google.android.play.core.assetpacks.internal.o oVar2 = a;
                                                Integer numValueOf2 = Integer.valueOf(dqVar5.a);
                                                String str4 = dqVar5.c.a;
                                                String str5 = drVar2.a;
                                                Object[] objArr2 = new Object[3];
                                                objArr2[i2] = numValueOf2;
                                                objArr2[1] = str4;
                                                objArr2[2] = str5;
                                                oVar2.a("Found verify task for session %s with pack %s and slice %s.", objArr2);
                                                int i6 = dqVar5.a;
                                                dp dpVar8 = dqVar5.c;
                                                fgVar = new fg(i6, dpVar8.a, dqVar5.b, dpVar8.b, drVar2.a, drVar2.b, drVar2.c);
                                                break loop5;
                                            }
                                        }
                                    }
                                }
                            }
                            if (fgVar == null) {
                                Iterator it7 = arrayList.iterator();
                                loop7: while (true) {
                                    char c2 = 4;
                                    if (!it7.hasNext()) {
                                        c = 3;
                                        coVar = null;
                                        break;
                                    }
                                    dq dqVar6 = (dq) it7.next();
                                    dp dpVar9 = dqVar6.c;
                                    if (bl.b(dpVar9.d)) {
                                        for (dr drVar3 : dpVar9.f) {
                                            if (c(drVar3)) {
                                                c2 = 4;
                                            } else {
                                                bm bmVar4 = this.c;
                                                dp dpVar10 = dqVar6.c;
                                                Iterator it8 = it7;
                                                try {
                                                    iA = new fd(bmVar4, dpVar10.a, dqVar6.b, dpVar10.b, drVar3.a).a();
                                                } catch (IOException e2) {
                                                    com.google.android.play.core.assetpacks.internal.o oVar3 = a;
                                                    Object[] objArr3 = new Object[1];
                                                    objArr3[i2] = e2;
                                                    oVar3.b("Slice checkpoint corrupt, restarting extraction. %s", objArr3);
                                                    iA = i2;
                                                }
                                                if (iA == -1) {
                                                    it7 = it8;
                                                    c2 = 4;
                                                } else {
                                                    if (((Cdo) drVar3.d.get(iA)).a) {
                                                        com.google.android.play.core.assetpacks.internal.o oVar4 = a;
                                                        Integer numValueOf3 = Integer.valueOf(drVar3.e);
                                                        Integer numValueOf4 = Integer.valueOf(dqVar6.a);
                                                        String str6 = dqVar6.c.a;
                                                        String str7 = drVar3.a;
                                                        Integer numValueOf5 = Integer.valueOf(iA);
                                                        c = 3;
                                                        Object[] objArr4 = new Object[5];
                                                        objArr4[i2] = numValueOf3;
                                                        objArr4[1] = numValueOf4;
                                                        objArr4[2] = str6;
                                                        objArr4[3] = str7;
                                                        objArr4[c2] = numValueOf5;
                                                        oVar4.a("Found extraction task using compression format %s for session %s, pack %s, slice %s, chunk %s.", objArr4);
                                                        InputStream inputStreamA = this.d.a(dqVar6.a, dqVar6.c.a, drVar3.a, iA);
                                                        int i7 = dqVar6.a;
                                                        dp dpVar11 = dqVar6.c;
                                                        String str8 = dpVar11.a;
                                                        int i8 = dqVar6.b;
                                                        long j = dpVar11.b;
                                                        String str9 = dpVar11.c;
                                                        String str10 = drVar3.a;
                                                        int i9 = drVar3.e;
                                                        int size = drVar3.d.size();
                                                        dp dpVar12 = dqVar6.c;
                                                        coVar = new co(i7, str8, i8, j, str9, str10, i9, iA, size, dpVar12.e, dpVar12.d, inputStreamA);
                                                        break loop7;
                                                    }
                                                    it7 = it8;
                                                    c2 = 4;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (coVar == null) {
                                    Iterator it9 = arrayList.iterator();
                                    loop9: while (true) {
                                        if (!it9.hasNext()) {
                                            evVar = null;
                                            break;
                                        }
                                        dq dqVar7 = (dq) it9.next();
                                        dp dpVar13 = dqVar7.c;
                                        if (bl.b(dpVar13.d)) {
                                            for (dr drVar4 : dpVar13.f) {
                                                if (c(drVar4)) {
                                                    if (!((Cdo) drVar4.d.get(i2)).a) {
                                                        i2 = 0;
                                                    } else {
                                                        if (!b(dqVar7, drVar4)) {
                                                            com.google.android.play.core.assetpacks.internal.o oVar5 = a;
                                                            Integer numValueOf6 = Integer.valueOf(drVar4.f);
                                                            Integer numValueOf7 = Integer.valueOf(dqVar7.a);
                                                            String str11 = dqVar7.c.a;
                                                            String str12 = drVar4.a;
                                                            Object[] objArr5 = new Object[4];
                                                            objArr5[0] = numValueOf6;
                                                            objArr5[1] = numValueOf7;
                                                            objArr5[2] = str11;
                                                            objArr5[c] = str12;
                                                            oVar5.a("Found patch slice task using patch format %s for session %s, pack %s, slice %s.", objArr5);
                                                            InputStream inputStreamA2 = this.d.a(dqVar7.a, dqVar7.c.a, drVar4.a, 0);
                                                            int i10 = dqVar7.a;
                                                            String str13 = dqVar7.c.a;
                                                            evVar = new ev(i10, str13, this.c.a(str13), this.c.c(dqVar7.c.a), dqVar7.b, dqVar7.c.b, drVar4.f, drVar4.a, drVar4.c, inputStreamA2);
                                                            break loop9;
                                                        }
                                                        i2 = 0;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (evVar != null) {
                                        this.b.l();
                                        return evVar;
                                    }
                                    dvVar = null;
                                } else {
                                    dvVar = coVar;
                                }
                            } else {
                                dvVar = fgVar;
                            }
                        } else {
                            dvVar = eiVar;
                        }
                    } else {
                        dvVar = elVar;
                    }
                } else {
                    dvVar = eyVar;
                }
            }
            this.b.l();
            return dvVar;
        } catch (Throwable th) {
            this.b.l();
            throw th;
        }
    }
}
