package Conditions;

import Expressions.CValue;
import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_COMPAREGDBL_GT extends CCnd {
    double value;
    int varNum;

    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        CValue gValue = rhPtr.rhApp.getGlobalValueAt(this.varNum);
        return gValue.greaterThan(this.value);
    }
}
