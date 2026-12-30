package Expressions;

import Actions.CLoop;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_LOOPINDEXOPT extends CExp {
    public CLoop pLoop;

    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        CLoop pLoop1;
        if (this.pLoop != null) {
            rhPtr.rh4CurToken += 2;
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(this.pLoop.index);
            return;
        }
        rhPtr.rh4CurToken++;
        if (rhPtr.rh4Tokens[rhPtr.rh4CurToken].code == 65535) {
            pLoop1 = rhPtr.getFastLoop(((EXP_LONG) rhPtr.rh4Tokens[rhPtr.rh4CurToken]).getInt() - 1);
            rhPtr.rh4CurToken++;
        } else {
            String pMainName = rhPtr.get_ExpressionStringLowercase();
            pLoop1 = rhPtr.findFastLoop(pMainName);
        }
        if (pLoop1 != null) {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(pLoop1.index);
        } else {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(0);
        }
    }
}
