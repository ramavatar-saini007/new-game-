package Actions;

import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SETSAMPLEMAINPAN extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        rhPtr.rhApp.soundPlayer.setPan(rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]) / 100.0f);
    }
}
