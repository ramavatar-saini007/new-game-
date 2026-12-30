package Actions;

import Params.CParam;
import Params.CParamExpression;
import Params.PARAM_SAMPLE;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_RESUMESAMPLE extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int nSound;
        CParam p = this.evtParams[0];
        if (p.code == 45) {
            String name = rhPtr.get_EventExpressionString((CParamExpression) p);
            nSound = rhPtr.rhApp.soundBank.getSoundHandleFromName(name);
        } else {
            nSound = ((PARAM_SAMPLE) p).sndHandle;
        }
        if (nSound >= 0) {
            rhPtr.rhApp.soundPlayer.resume((short) nSound);
        }
    }
}
