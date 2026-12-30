package Actions;

import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTFORCEANIM extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int ani;
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        if (this.evtParams[0].code == 10) {
            ani = ((PARAM_SHORT) this.evtParams[0]).value;
        } else {
            ani = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        }
        if (pHo.roa == null) {
            return;
        }
        if (ani < 0) {
            ani = 0;
        }
        pHo.roa.animation_Force(ani);
        pHo.roc.rcChanged = true;
    }
}
