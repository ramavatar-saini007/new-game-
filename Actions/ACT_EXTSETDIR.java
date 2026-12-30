package Actions;

import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_INT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTSETDIR extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int dir;
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        if (this.evtParams[0].code == 29) {
            dir = rhPtr.get_Direction(((PARAM_INT) this.evtParams[0]).value);
        } else {
            dir = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        }
        int dir2 = dir & 31;
        if (rhPtr.getDir(pHo) != dir2) {
            pHo.roc.rcDir = dir2;
            pHo.roc.rcChanged = true;
            pHo.rom.rmMovement.setDir(dir2);
            if (pHo.hoType == 2) {
                pHo.roa.animIn(0);
            }
        }
    }
}
