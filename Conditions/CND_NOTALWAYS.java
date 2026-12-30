package Conditions;

import Events.CEventGroup;
import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_NOTALWAYS extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        CEventGroup pEvg = rhPtr.rhEvtProg.rhEventGroup;
        if ((pEvg.evgFlags & 2) != 0) {
            return true;
        }
        if ((pEvg.evgFlags & 8) != 0) {
            return false;
        }
        pEvg.evgInhibit = -2;
        pEvg.evgFlags = (short) (pEvg.evgFlags | 2);
        return true;
    }
}
