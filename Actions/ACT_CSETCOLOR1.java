package Actions;

import Objects.CCounter;
import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_COLOUR;
import RunLoop.CRun;
import Services.CServices;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_CSETCOLOR1 extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int color;
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        if (this.evtParams[0].code == 22) {
            int color2 = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
            color = CServices.swapRGB(color2);
        } else {
            color = ((PARAM_COLOUR) this.evtParams[0]).color;
        }
        ((CCounter) pHo).cpt_SetColor1(color);
    }
}
