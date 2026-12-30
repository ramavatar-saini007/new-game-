package Conditions;

import Movements.CMoveExtension;
import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTSTOPPED extends CCnd implements IEvaObject {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return evaObject(rhPtr, this);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        return evaObject(rhPtr, this);
    }

    @Override // Conditions.IEvaObject
    public boolean evaObjectRoutine(CObject hoPtr) {
        if ((hoPtr.hoOEFlags & 16) != 0 && hoPtr.roc.rcMovementType == 14) {
            CMoveExtension mvPtr = (CMoveExtension) hoPtr.rom.rmMovement;
            return mvPtr.stopped() ? negaTRUE() : negaFALSE();
        }
        if (hoPtr.roc.rcSpeed == 0) {
            return negaTRUE();
        }
        return negaFALSE();
    }
}
