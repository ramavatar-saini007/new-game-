package Conditions;

import Objects.CObject;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_JOYPUSHED extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        short s = rhPtr.rhPlayer[this.evtOi];
        PARAM_SHORT p = (PARAM_SHORT) this.evtParams[0];
        if (p.value == 0) {
            return s == 0 ? negaTRUE() : negaFALSE();
        }
        if (((short) (p.value & s)) != p.value) {
            return negaFALSE();
        }
        return negaTRUE();
    }
}
