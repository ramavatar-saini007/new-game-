package Actions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_RESTARTLEVEL extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        rhPtr.rhQuit = CRun.LOOPEXIT_RESTART;
    }
}
