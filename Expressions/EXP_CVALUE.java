package Expressions;

import Objects.CCounter;
import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_CVALUE extends CExpOi {
    @Override // Expressions.CExpOi, Expressions.CExp
    public void evaluate(CRun rhPtr) {
        CObject hoPtr = rhPtr.rhEvtProg.get_ExpressionObjects(this.oiList);
        if (hoPtr == null) {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(0);
        } else {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceValue(((CCounter) hoPtr).cpt_GetValue());
        }
    }
}
