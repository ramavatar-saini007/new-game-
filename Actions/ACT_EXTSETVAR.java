package Actions;

import Expressions.CValue;
import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTSETVAR extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int num;
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        if (this.evtParams[0].code == 53) {
            num = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        } else {
            num = ((PARAM_SHORT) this.evtParams[0]).value;
        }
        if (num >= 0 && pHo.rov != null) {
            CValue pValue2 = rhPtr.get_EventExpressionAny_WithoutNewValue((CParamExpression) this.evtParams[1]);
            if (num >= pHo.rov.rvNumberOfValues && !pHo.rov.extendValues(num + 10)) {
                return;
            }
            pHo.rov.getValue(num).forceValue(pValue2);
        }
    }
}
