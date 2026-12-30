package Actions;

import Params.CParam;
import Params.CParamExpression;
import Params.PARAM_SAMPLE;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_PLAYLOOPCHANNEL extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int nSound;
        boolean bPrio;
        CParam p = this.evtParams[0];
        int channel = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[1]);
        int nLoops = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[2]);
        if (p.code == 45) {
            String name = rhPtr.get_EventExpressionString((CParamExpression) p);
            nSound = rhPtr.rhApp.soundBank.getSoundHandleFromName(name);
            bPrio = false;
        } else {
            boolean bPrio2 = (((PARAM_SAMPLE) p).sndFlags & PARAM_SAMPLE.PSOUNDFLAG_UNINTERRUPTABLE) != 0;
            nSound = ((PARAM_SAMPLE) p).sndHandle;
            bPrio = bPrio2;
        }
        if (nSound >= 0) {
            rhPtr.rhApp.soundPlayer.play((short) nSound, nLoops, channel - 1, bPrio, -1, 0, 0);
        }
    }
}
