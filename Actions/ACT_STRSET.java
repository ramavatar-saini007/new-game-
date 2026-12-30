package Actions;

import Objects.CObject;
import Objects.CText;
import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_STRSET extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int text;
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo != null) {
            if (this.evtParams[0].code == 31) {
                text = ((PARAM_SHORT) this.evtParams[0]).value;
            } else {
                text = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]) - 1;
            }
            CText pText = (CText) pHo;
            if (pText.txtChange(text)) {
                pHo.roc.rcChanged = true;
                pHo.display();
            }
        }
    }
}
