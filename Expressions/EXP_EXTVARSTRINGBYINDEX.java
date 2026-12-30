package Expressions;

import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_EXTVARSTRINGBYINDEX extends CExpOi {
    @Override // Expressions.CExpOi, Expressions.CExp
    public void evaluate(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ExpressionObjects(this.oiList);
        rhPtr.rh4CurToken++;
        int number = rhPtr.get_ExpressionInt();
        if (pHo != null && pHo.rov != null && number >= 0 && number < pHo.rov.rvNumberOfStrings) {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceString(pHo.rov.getString(number));
        } else {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceString("");
        }
    }
}
