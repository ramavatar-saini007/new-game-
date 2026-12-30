package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_GAMLEVELNEW extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt((rhPtr.rhApp.currentFrame - rhPtr.rhApp.frameOffset) + 1);
    }
}
