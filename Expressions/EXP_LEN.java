package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_LEN extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4CurToken++;
        String pString = rhPtr.get_ExpressionString();
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(pString.length());
    }
}
