package Conditions;

import Objects.CObject;
import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTISCOLBACK extends CCnd implements IEvaObject {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        return evaObject(rhPtr, this);
    }

    @Override // Conditions.IEvaObject
    public boolean evaObjectRoutine(CObject hoPtr) {
        int hox;
        int hoy;
        int hox2 = hoPtr.hoX;
        int hoy2 = hoPtr.hoY;
        if (this.evtNParams < 2) {
            hox = hox2;
            hoy = hoy2;
        } else {
            int hox3 = hoPtr.hoAdRunHeader.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
            int hoy3 = hoPtr.hoAdRunHeader.get_EventExpressionInt((CParamExpression) this.evtParams[1]);
            hox = hox3;
            hoy = hoy3;
        }
        if (hoPtr.hoAdRunHeader.colMask_TestObject_IXY(hoPtr, hoPtr.roc.rcImage, hoPtr.roc.rcAngle, hoPtr.roc.rcScaleX, hoPtr.roc.rcScaleY, hox, hoy, 0, 1) != 0) {
            return negaTRUE();
        }
        return negaFALSE();
    }
}
