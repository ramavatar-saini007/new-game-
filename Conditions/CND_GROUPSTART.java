package Conditions;

import Events.CEventGroup;
import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_GROUPSTART extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        CEventGroup pEvg = rhPtr.rhEvtProg.rhEventGroup;
        if ((pEvg.evgFlags & 1) != 0) {
            return negaFALSE();
        }
        pEvg.evgFlags = (short) (pEvg.evgFlags | 1);
        return negaTRUE();
    }
}
