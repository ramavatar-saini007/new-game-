package Conditions;

import Objects.CObject;
import Params.CParam;
import Params.PARAM_MULTIPLEVAR;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTFLAGSET extends CCnd implements IEvaExpObject {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        CParam p = this.evtParams[0];
        if (p.code != 68) {
            return evaExpObject(rhPtr, this);
        }
        CObject pHo = rhPtr.rhEvtProg.evt_FirstObject(this.evtOiList);
        int cpt = rhPtr.rhEvtProg.evtNSelectedObjects;
        while (pHo != null) {
            if (!((PARAM_MULTIPLEVAR) p).evaluateNoGlobal(pHo)) {
                cpt--;
                rhPtr.rhEvtProg.evt_DeleteCurrentObject();
            }
            pHo = rhPtr.rhEvtProg.evt_NextObject();
        }
        return cpt != 0;
    }

    @Override // Conditions.IEvaExpObject
    public boolean evaExpRoutine(CObject hoPtr, int value, short comp) {
        return (hoPtr.rov == null || (hoPtr.rov.rvValueFlags & (1 << (value & 31))) == 0) ? false : true;
    }
}
