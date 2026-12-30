package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_STR extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4CurToken++;
        CValue pValue = rhPtr.getExpression();
        switch (pValue.getType()) {
            case 0:
                rhPtr.rh4Results[rhPtr.rh4PosPile].forceStringFromInt(pValue.getInt());
                break;
            case 1:
                rhPtr.rh4Results[rhPtr.rh4PosPile].forceStringFromDouble(pValue.getDouble());
                break;
            default:
                rhPtr.rh4Results[rhPtr.rh4PosPile].forceString("");
                break;
        }
    }
}
