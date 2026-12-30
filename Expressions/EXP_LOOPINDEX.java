package Expressions;

import Actions.CLoop;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_LOOPINDEX extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        CLoop pLoop;
        rhPtr.rh4CurToken++;
        if (rhPtr.rh4Tokens[rhPtr.rh4CurToken].code == 65535) {
            pLoop = rhPtr.getFastLoop(((EXP_LONG) rhPtr.rh4Tokens[rhPtr.rh4CurToken]).getInt() - 1);
            rhPtr.rh4CurToken++;
        } else {
            String pMainName = rhPtr.get_ExpressionStringLowercase();
            pLoop = rhPtr.findFastLoop(pMainName);
        }
        if (pLoop != null) {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(pLoop.index);
        } else {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(0);
        }
    }
}
