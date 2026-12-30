package Actions;

import Expressions.CValue;
import Objects.CCounter;
import Objects.CObject;
import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_CSETVALUE extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        CValue pValue = rhPtr.get_EventExpressionAny_WithoutNewValue((CParamExpression) this.evtParams[0]);
        CCounter pCounter = (CCounter) pHo;
        pCounter.cpt_Change(pValue);
    }
}
