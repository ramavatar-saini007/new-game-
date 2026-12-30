package Conditions;

import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_INT;
import Params.PARAM_TIME;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EVERY2 extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        int time;
        int time2;
        PARAM_INT param2 = (PARAM_INT) this.evtParams[1];
        if (param2.value2 == 0) {
            if (this.evtParams[0].code == 22) {
                time2 = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
            } else {
                time2 = ((PARAM_TIME) this.evtParams[0]).timer;
            }
            param2.value = time2;
            param2.value2 = -1;
        } else {
            param2.value -= rhPtr.rhTimerDelta;
            if (param2.value <= 0) {
                if (this.evtParams[0].code == 22) {
                    time = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
                } else {
                    time = ((PARAM_TIME) this.evtParams[0]).timer;
                }
                param2.value += time;
                return true;
            }
        }
        return false;
    }
}
