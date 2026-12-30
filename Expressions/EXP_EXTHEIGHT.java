package Expressions;

import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_EXTHEIGHT extends CExpOi {
    @Override // Expressions.CExpOi, Expressions.CExp
    public void evaluate(CRun rhPtr) {
        int x = 0;
        CObject pHo = rhPtr.rhEvtProg.get_ExpressionObjects(this.oiList);
        if (pHo != null) {
            x = pHo.hoImgHeight;
        }
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(x);
    }
}
