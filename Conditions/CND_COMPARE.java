package Conditions;

import Expressions.CValue;
import Objects.CObject;
import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_COMPARE extends CCnd {
    CValue tempValue = new CValue();

    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        this.tempValue.forceValue(rhPtr.get_EventExpressionAny_WithoutNewValue((CParamExpression) this.evtParams[0]));
        CParamExpression pp = (CParamExpression) this.evtParams[1];
        CValue value2 = rhPtr.get_EventExpressionAny_WithoutNewValue(pp);
        return CRun.compareTo(this.tempValue, value2, pp.comparaison);
    }
}
