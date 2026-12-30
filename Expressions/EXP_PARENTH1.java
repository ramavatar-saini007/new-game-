package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_PARENTH1 extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4CurToken++;
        CValue value = rhPtr.getExpression();
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceValue(value);
    }
}
