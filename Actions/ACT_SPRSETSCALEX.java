package Actions;

import Objects.CObject;
import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SPRSETSCALEX extends CAct {
    public boolean bResample;
    public boolean bResampleDetermined = false;

    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        float fScale = (float) rhPtr.get_EventExpressionDouble((CParamExpression) this.evtParams[0]);
        if (fScale < 0.0f) {
            fScale = 0.0f;
        }
        if (!this.bResampleDetermined) {
            this.bResample = false;
            if (rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[1]) != 0) {
                this.bResample = true;
            }
        }
        pHo.setScale(fScale, pHo.roc.rcScaleY, this.bResample);
    }
}
