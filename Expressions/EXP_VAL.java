package Expressions;

import RunLoop.CRun;
import Services.CFuncVal;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_VAL extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4CurToken++;
        String s = rhPtr.get_ExpressionString();
        CFuncVal val = new CFuncVal();
        switch (val.parse(s)) {
            case 0:
                rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(val.intValue);
                break;
            case 1:
                rhPtr.rh4Results[rhPtr.rh4PosPile].forceDouble(val.doubleValue);
                break;
        }
    }
}
