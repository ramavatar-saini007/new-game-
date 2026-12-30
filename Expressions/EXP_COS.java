package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_COS extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4CurToken++;
        double value = rhPtr.get_ExpressionDouble();
        double temp = Math.cos(value / 57.29577951308232d);
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceDouble(temp);
    }
}
