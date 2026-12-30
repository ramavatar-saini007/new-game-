package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_ROUND extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4CurToken++;
        double value = rhPtr.get_ExpressionDouble();
        double v = Math.floor(value);
        if (value - v > 0.5d) {
            v += 1.0d;
        }
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt((int) v);
    }
}
