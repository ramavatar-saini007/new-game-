package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_RANDOM extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4CurToken++;
        int num = rhPtr.get_ExpressionInt();
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(rhPtr.random((short) num));
    }
}
