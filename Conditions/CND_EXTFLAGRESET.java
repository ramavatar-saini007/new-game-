package Conditions;

import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTFLAGRESET extends CCnd implements IEvaExpObject {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return evaExpObject(rhPtr, this);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        return evaExpObject(rhPtr, this);
    }

    @Override // Conditions.IEvaExpObject
    public boolean evaExpRoutine(CObject hoPtr, int value, short comp) {
        return hoPtr.rov == null || (hoPtr.rov.rvValueFlags & (1 << (value & 31))) == 0;
    }
}
