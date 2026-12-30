package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_ABS extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4CurToken++;
        double value = rhPtr.get_ExpressionDouble();
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceDouble(Math.abs(value));
    }
}
