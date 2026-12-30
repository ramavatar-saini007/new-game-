package Conditions;

import Expressions.CValue;
import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_COMPAREG extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        int num;
        if (this.evtParams[0].code == 52) {
            num = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]) - 1;
        } else {
            num = ((PARAM_SHORT) this.evtParams[0]).value;
        }
        CValue gValue = rhPtr.rhApp.getGlobalValueAt(num);
        CValue value = rhPtr.get_EventExpressionAny_WithoutNewValue((CParamExpression) this.evtParams[1]);
        short comp = ((CParamExpression) this.evtParams[1]).comparaison;
        return CRun.compareTo(gValue, value, comp);
    }
}
