package Expressions;

import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_EXTVAR extends CExpOi {
    public short number;

    @Override // Expressions.CExpOi, Expressions.CExp
    public void evaluate(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ExpressionObjects(this.oiList);
        if (pHo == null) {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(0);
        } else if (pHo.rov == null) {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(0);
        } else {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceValue(pHo.rov.getValue(this.number));
        }
    }
}
