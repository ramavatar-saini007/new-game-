package Actions;

import Params.PARAM_CHILDEVENT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXECUTECHILDEVENTS extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        rhPtr.rhEvtProg.childEventParam = (PARAM_CHILDEVENT) this.evtParams[0];
    }
}
