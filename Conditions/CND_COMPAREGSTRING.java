package Conditions;

import Expressions.CValue;
import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_COMPAREGSTRING extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        int num;
        if (this.evtParams[0].code == 59) {
            num = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]) - 1;
        } else {
            num = ((PARAM_SHORT) this.evtParams[0]).value;
        }
        String gString = rhPtr.rhApp.getGlobalStringAt(num);
        CValue value = rhPtr.get_EventExpressionAny_WithoutNewValue((CParamExpression) this.evtParams[1]);
        short comp = ((CParamExpression) this.evtParams[1]).comparaison;
        return CRun.compareStringToString(gString, value.getString(), comp);
    }
}
