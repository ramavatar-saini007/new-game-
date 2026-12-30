package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_VARGLONAMED extends CExp {
    short number;

    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceValue(rhPtr.rhApp.getGlobalValueAt(this.number));
    }
}
