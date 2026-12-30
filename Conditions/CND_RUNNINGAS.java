package Conditions;

import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_RUNNINGAS extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        int num;
        if (this.evtParams[0].code == 67) {
            num = ((PARAM_SHORT) this.evtParams[0]).value;
        } else {
            num = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        }
        if (num == 3) {
            return negaTRUE();
        }
        return negaFALSE();
    }
}
