package Actions;

import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_CDISPLAYX extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int x = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        rhPtr.setDisplay(x, 0, -1, 1);
    }
}
