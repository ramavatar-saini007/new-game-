package Actions;

import Params.CParamExpression;
import Params.PARAM_COLOUR;
import RunLoop.CRun;
import Services.CServices;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SETFRAMEBDKCOLOR extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int color;
        if (this.evtParams[0].code == 24) {
            color = ((PARAM_COLOUR) this.evtParams[0]).color;
        } else {
            int color2 = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
            color = CServices.swapRGB(color2);
        }
        rhPtr.rhFrame.leBackground = color;
        rhPtr.ohRedrawLevel(false);
    }
}
