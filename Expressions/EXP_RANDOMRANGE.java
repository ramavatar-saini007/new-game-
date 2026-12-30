package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_RANDOMRANGE extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4CurToken++;
        int minimum = rhPtr.getExpression().getInt();
        rhPtr.rh4CurToken++;
        int maximum = rhPtr.getExpression().getInt();
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(rhPtr.random((short) (((maximum - minimum) + 1) & 65535)) + minimum);
    }
}
