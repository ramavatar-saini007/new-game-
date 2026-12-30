package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_PLAYXLEFT extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        int r = rhPtr.rhWindowX;
        if ((rhPtr.rh3Scrolling & 1) != 0) {
            r = rhPtr.rh3DisplayX;
        }
        if (r < 0) {
            r = 0;
        }
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(r);
    }
}
