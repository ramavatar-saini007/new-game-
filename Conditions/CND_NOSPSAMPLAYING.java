package Conditions;

import Objects.CObject;
import Params.CParam;
import Params.CParamExpression;
import Params.PARAM_SAMPLE;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_NOSPSAMPLAYING extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        int nSound;
        CParam p = this.evtParams[0];
        boolean bPlaying = false;
        if (p.code == 45) {
            String name = rhPtr.get_EventExpressionString((CParamExpression) p);
            nSound = rhPtr.rhApp.soundBank.getSoundHandleFromName(name);
        } else {
            nSound = ((PARAM_SAMPLE) p).sndHandle;
        }
        if (nSound >= 0) {
            bPlaying = rhPtr.rhApp.soundPlayer.isSamplePlaying((short) nSound);
        }
        if (!bPlaying) {
            return negaTRUE();
        }
        return negaFALSE();
    }
}
