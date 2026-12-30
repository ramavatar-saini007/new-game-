package Conditions;

import Objects.CObject;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_MCLICK extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        short key = (short) rhPtr.rhEvtProg.rhCurParam0;
        return ((PARAM_SHORT) this.evtParams[0]).value == key;
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        return ((PARAM_SHORT) this.evtParams[0]).value == rhPtr.rhEvtProg.rh2CurrentClick;
    }
}
