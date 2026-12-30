package Actions;

import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_STOPLOOP extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CLoop pLoop;
        if (this.evtParams[0].code == 11) {
            pLoop = rhPtr.getFastLoop(((PARAM_SHORT) this.evtParams[0]).value - 1);
        } else {
            pLoop = rhPtr.findFastLoop(rhPtr.get_EventExpressionStringLowercase((CParamExpression) this.evtParams[0]));
        }
        if (pLoop == null) {
            return;
        }
        pLoop.flags = (short) (pLoop.flags | 1);
    }
}
