package Conditions;

import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTCMPFRAME extends CCnd implements IEvaExpObject {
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
        return CRun.compareTer(hoPtr.roa.raAnimFrame, value, comp);
    }
}
