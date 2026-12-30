package Conditions;

import Events.CEventGroup;
import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTCOLBACK extends CCnd implements IEvaObject {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        if (compute_NoRepeat(hoPtr)) {
            rhPtr.rhEvtProg.evt_AddCurrentObject(hoPtr);
            return true;
        }
        CEventGroup pEvg = rhPtr.rhEvtProg.rhEventGroup;
        if ((pEvg.evgFlags & 2048) == 0) {
            return false;
        }
        rhPtr.rhEvtProg.rh3DoStop = true;
        return true;
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        return evaObject(rhPtr, this);
    }

    @Override // Conditions.IEvaObject
    public boolean evaObjectRoutine(CObject hoPtr) {
        if (hoPtr.hoAdRunHeader.colMask_TestObject_IXY(hoPtr, hoPtr.roc.rcImage, hoPtr.roc.rcAngle, hoPtr.roc.rcScaleX, hoPtr.roc.rcScaleY, hoPtr.hoX, hoPtr.hoY, 0, 1) != 0) {
            return negaTRUE();
        }
        return negaFALSE();
    }
}
