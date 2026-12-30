package Expressions;

import Objects.CExtension;
import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class CExpExtension extends CExpOi {
    @Override // Expressions.CExpOi, Expressions.CExp
    public void evaluate(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ExpressionObjects(this.oiList);
        if (pHo == null) {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(0);
            return;
        }
        CExtension pExt = (CExtension) pHo;
        int exp = ((short) (this.code >>> 16)) - 80;
        CValue result = pExt.expression(exp);
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceValue(result);
    }
}
