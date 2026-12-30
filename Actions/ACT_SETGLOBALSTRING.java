package Actions;

import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SETGLOBALSTRING extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int num;
        if (this.evtParams[0].code == 59) {
            num = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]) - 1;
        } else {
            num = ((PARAM_SHORT) this.evtParams[0]).value;
        }
        String string = rhPtr.get_EventExpressionString((CParamExpression) this.evtParams[1]);
        rhPtr.rhApp.setGlobalStringAt(num, string);
    }
}
