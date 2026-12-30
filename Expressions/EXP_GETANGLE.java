package Expressions;

import Objects.CObject;
import RunLoop.CRun;
import RunLoop.CRunMBase;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_GETANGLE extends CExpOi {
    @Override // Expressions.CExpOi, Expressions.CExp
    public void evaluate(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ExpressionObjects(this.oiList);
        if (pHo == null) {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceDouble(0.0d);
            return;
        }
        double angle = pHo.roc.rcAngle;
        CRunMBase pMovement = null;
        if (rhPtr.rh4Box2DObject.booleanValue()) {
            pMovement = rhPtr.GetMBase(pHo);
        }
        if (pMovement != null) {
            angle = pMovement.getAngle();
            if (angle == 1.2345678806304932d) {
                angle = pHo.roc.rcAngle;
            }
        }
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceDouble(angle);
    }
}
