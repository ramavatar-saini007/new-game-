package Conditions;

import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTHIDDEN extends CCnd implements IEvaObject {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return evaObject(rhPtr, this);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        return evaObject(rhPtr, this);
    }

    @Override // Conditions.IEvaObject
    public boolean evaObjectRoutine(CObject hoPtr) {
        return (hoPtr.ros.rsFlags & 1) != 0;
    }
}
