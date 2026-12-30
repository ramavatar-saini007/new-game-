package Conditions;

import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_LIVE extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        return compareCondition(rhPtr, 0, rhPtr.rhApp.getLives()[this.evtOi]);
    }
}
