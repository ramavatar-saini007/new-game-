package Expressions;

import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_EXTVARSTRING extends CExpOi {
    public short number;

    @Override // Expressions.CExpOi, Expressions.CExp
    public void evaluate(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ExpressionObjects(this.oiList);
        if (pHo == null) {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceString("");
        } else {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceString(pHo.rov.getString(this.number));
        }
    }
}
