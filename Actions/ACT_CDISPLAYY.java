package Actions;

import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_CDISPLAYY extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int y = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        rhPtr.setDisplay(0, y, -1, 2);
    }
}
