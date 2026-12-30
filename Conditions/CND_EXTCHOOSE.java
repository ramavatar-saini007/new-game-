package Conditions;

import Objects.CObject;
import Params.CParam;
import Params.PARAM_MULTIPLEVAR;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTCHOOSE extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        rhPtr.rhEvtProg.count_ObjectsFromOiList(this.evtOiList, -1);
        if (rhPtr.rhEvtProg.evtNSelectedObjects == 0) {
            return false;
        }
        int rnd = rhPtr.random((short) rhPtr.rhEvtProg.evtNSelectedObjects);
        CObject pHo = rhPtr.rhEvtProg.count_ObjectsFromOiList(this.evtOiList, rnd);
        if (this.evtNParams > 0) {
            CParam p = this.evtParams[0];
            if (p.code == 68 && !((PARAM_MULTIPLEVAR) p).evaluate(pHo)) {
                return false;
            }
        }
        rhPtr.rhEvtProg.evt_ForceOneObject(this.evtOiList, pHo);
        return true;
    }
}
