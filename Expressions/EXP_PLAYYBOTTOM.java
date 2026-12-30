package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_PLAYYBOTTOM extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        int r = rhPtr.rhWindowY;
        if ((rhPtr.rh3Scrolling & 1) != 0) {
            r = rhPtr.rh3DisplayY;
        }
        int r2 = r + rhPtr.rh3WindowSy;
        if (r2 > rhPtr.rhLevelSy) {
            r2 = rhPtr.rhLevelSy;
        }
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(r2);
    }
}
