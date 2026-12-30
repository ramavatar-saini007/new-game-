package Actions;

import Objects.CObject;
import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTCHGFLAG extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo != null && pHo.rov != null) {
            int number = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
            int mask = 1 << number;
            if ((pHo.rov.rvValueFlags & mask) != 0) {
                pHo.rov.rvValueFlags &= ~mask;
            } else {
                pHo.rov.rvValueFlags |= mask;
            }
        }
    }
}
