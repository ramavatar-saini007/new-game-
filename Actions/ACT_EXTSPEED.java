package Actions;

import Objects.CObject;
import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTSPEED extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        int s = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        if (pHo.rom != null) {
            pHo.rom.rmMovement.setSpeed(s);
        }
    }
}
