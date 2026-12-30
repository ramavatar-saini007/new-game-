package Actions;

import Application.CRunFrame;
import Params.PARAM_SHORT;
import Params.PARAM_STRING;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SETFRAMEEFFECT extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CRunFrame frame = rhPtr.rhFrame;
        int effect = 0;
        frame.effectShader = -1;
        if (this.evtParams[0].code == 11) {
            effect = ((PARAM_SHORT) this.evtParams[0]).value;
        } else {
            String effectName = ((PARAM_STRING) this.evtParams[0]).string;
            if (effectName != null && !effectName.isEmpty()) {
                effect = rhPtr.rhApp.effectBank.getUniversalEffectIndex(effectName);
            }
        }
        if (effect >= 4096) {
            if (frame.checkOrCreateEffectIfNeeded(effect - 4096, frame.effectParam) != -1) {
                effect = 13;
                frame.effectShader = frame.effectEx.getIndexShader();
            } else {
                effect = 0;
            }
        }
        frame.effect &= -4096;
        frame.effect |= effect;
    }
}
