package Actions;

import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_INT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTFORCEDIR extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int ani;
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        if (this.evtParams[0].code == 29) {
            ani = rhPtr.get_Direction(((PARAM_INT) this.evtParams[0]).value);
        } else {
            ani = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        }
        pHo.roa.animDir_Force(ani);
        pHo.roc.rcChanged = true;
    }
}
