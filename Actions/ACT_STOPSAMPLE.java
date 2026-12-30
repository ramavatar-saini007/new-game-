package Actions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_STOPSAMPLE extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        rhPtr.rhApp.soundPlayer.stopAllSounds();
    }
}
