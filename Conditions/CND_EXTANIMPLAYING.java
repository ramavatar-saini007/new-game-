package Conditions;

import Objects.CObject;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTANIMPLAYING extends CCnd implements IEvaExpObject, IEvaObject {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        if (this.evtParams[0].code == 10) {
            return evaObject(rhPtr, this);
        }
        return evaExpObject(rhPtr, this);
    }

    @Override // Conditions.IEvaExpObject
    public boolean evaExpRoutine(CObject hoPtr, int value, short comp) {
        if (value != hoPtr.roa.raAnimOn) {
            return negaFALSE();
        }
        if (hoPtr.roa.raAnimNumberOfFrame != 0) {
            return negaTRUE();
        }
        return negaFALSE();
    }

    @Override // Conditions.IEvaObject
    public boolean evaObjectRoutine(CObject hoPtr) {
        short anim = ((PARAM_SHORT) this.evtParams[0]).value;
        if (anim != hoPtr.roa.raAnimOn) {
            return negaFALSE();
        }
        if (hoPtr.roa.raAnimNumberOfFrame != 0) {
            return negaTRUE();
        }
        return negaFALSE();
    }
}
