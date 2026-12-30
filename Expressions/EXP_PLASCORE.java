package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_PLASCORE extends CExpOi {
    @Override // Expressions.CExpOi, Expressions.CExp
    public void evaluate(CRun rhPtr) {
        int[] scores = rhPtr.rhApp.getScores();
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(scores[this.oi]);
    }
}
