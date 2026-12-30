package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_RIGHT extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4CurToken++;
        String string = rhPtr.get_ExpressionString();
        rhPtr.rh4CurToken++;
        int pos = rhPtr.get_ExpressionInt();
        if (pos < 0) {
            pos = 0;
        }
        if (pos > string.length()) {
            pos = string.length();
        }
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceString(string.substring(string.length() - pos, string.length()));
    }
}
