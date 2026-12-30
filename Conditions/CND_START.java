package Conditions;

import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_START extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        if (rhPtr.rhLoopCount > 2) {
            return false;
        }
        return true;
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        if (rhPtr.rhLoopCount > 2) {
            return false;
        }
        return true;
    }
}
