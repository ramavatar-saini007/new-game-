package Actions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_PAUSEALLCHANNELS extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        rhPtr.rhApp.soundPlayer.pauseAllChannels();
    }
}
