package Conditions;

import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_INT;
import Params.PARAM_TIME;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_TIMEREQUALS extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        int time;
        if (this.evtParams[0].code == 22) {
            time = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        } else {
            time = ((PARAM_TIME) this.evtParams[0]).timer;
        }
        PARAM_INT param2 = (PARAM_INT) this.evtParams[1];
        if (rhPtr.rhTimer < time) {
            return false;
        }
        if (param2.value == rhPtr.rhLoopCount) {
            param2.value = rhPtr.rhLoopCount + 1;
            return false;
        }
        param2.value = rhPtr.rhLoopCount + 1;
        return true;
    }
}
