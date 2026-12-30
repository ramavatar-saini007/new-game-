package Actions;

import Expressions.CValue;
import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_ADDVARG extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int num;
        if (this.evtParams[0].code == 52) {
            num = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]) - 1;
        } else {
            num = ((PARAM_SHORT) this.evtParams[0]).value;
        }
        CValue value = rhPtr.get_EventExpressionAny_WithoutNewValue((CParamExpression) this.evtParams[1]);
        rhPtr.rhApp.getGlobalValueAt(num).add(value);
    }
}
