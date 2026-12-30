package Conditions;

import Objects.CObject;
import Params.PARAM_INT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTFACING extends CCnd implements IEvaExpObject, IEvaObject {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        if (this.evtParams[0].code == 29) {
            return evaObject(rhPtr, this);
        }
        return evaExpObject(rhPtr, this);
    }

    @Override // Conditions.IEvaObject
    public boolean evaObjectRoutine(CObject hoPtr) {
        int mask = ((PARAM_INT) this.evtParams[0]).value;
        for (int dir = 0; dir < 32; dir++) {
            if (((1 << dir) & mask) != 0 && hoPtr.hoAdRunHeader.getDir(hoPtr) == dir) {
                return negaTRUE();
            }
        }
        return negaFALSE();
    }

    @Override // Conditions.IEvaExpObject
    public boolean evaExpRoutine(CObject hoPtr, int value, short comp) {
        if (hoPtr.hoAdRunHeader.getDir(hoPtr) == (value & 31)) {
            return negaTRUE();
        }
        return negaFALSE();
    }
}
