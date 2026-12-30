package Conditions;

import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_ONLOOP extends CCnd {
    boolean bDeterminedName = false;
    public String name;

    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        if (this.evtParams[0].code == 11) {
            int loopNumber = ((PARAM_SHORT) this.evtParams[0]).value - 1;
            if (rhPtr.rh4CurrentIndexedFastLoop != loopNumber) {
                return false;
            }
            rhPtr.rhEvtProg.rh2ActionOn = false;
            return true;
        }
        if (!this.bDeterminedName) {
            this.name = rhPtr.get_EventExpressionStringLowercase((CParamExpression) this.evtParams[0]);
        }
        if (!rhPtr.rh4CurrentFastLoop.equals(this.name)) {
            return false;
        }
        rhPtr.rhEvtProg.rh2ActionOn = false;
        return true;
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        return false;
    }
}
