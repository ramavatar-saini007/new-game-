package Actions;

import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_TIME;
import RunLoop.CRun;
import Sprites.CRSpr;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTDISPLAYDURING extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo != null && pHo.ros != null) {
            pHo.ros.obHide();
            CRSpr cRSpr = pHo.ros;
            cRSpr.rsFlags = (short) (cRSpr.rsFlags & (-33));
            if (this.evtParams[0].code == 2) {
                PARAM_TIME p = (PARAM_TIME) this.evtParams[0];
                pHo.ros.rsFlash = p.timer;
            } else {
                pHo.ros.rsFlash = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
            }
            pHo.ros.rsFlashCpt = pHo.ros.rsFlash;
        }
    }
}
