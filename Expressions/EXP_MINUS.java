package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_MINUS extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        if (rhPtr.bOperande) {
            rhPtr.rh4CurToken++;
            rhPtr.rh4Tokens[rhPtr.rh4CurToken].evaluate(rhPtr);
            rhPtr.rh4Results[rhPtr.rh4PosPile].negate();
            return;
        }
        rhPtr.rh4Results[rhPtr.rh4PosPile].sub(rhPtr.getNextResult());
    }
}
