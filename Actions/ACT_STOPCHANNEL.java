package Actions;

import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_STOPCHANNEL extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int channel = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        rhPtr.rhApp.soundPlayer.stopChannel(channel - 1);
    }
}
