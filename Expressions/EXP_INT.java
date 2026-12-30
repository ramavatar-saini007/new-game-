package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_INT extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4CurToken++;
        double value = rhPtr.get_ExpressionDouble();
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt((int) value);
    }
}
