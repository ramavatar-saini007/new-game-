package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_PLAYXRIGHT extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        int r = rhPtr.rhWindowX;
        if ((rhPtr.rh3Scrolling & 1) != 0) {
            r = rhPtr.rh3DisplayX;
        }
        int r2 = r + rhPtr.rh3WindowSx;
        if (r2 > rhPtr.rhLevelSx) {
            r2 = rhPtr.rhLevelSx;
        }
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(r2);
    }
}
