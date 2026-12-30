package Actions;

import Objects.CObject;
import Params.CPosition;
import Params.CPositionInfo;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTSETPOS extends CAct {
    private static CPositionInfo info = new CPositionInfo();

    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        CPosition position = (CPosition) this.evtParams[0];
        if (position.read_Position(rhPtr, 1, info)) {
            CRun.setXPosition(pHo, info.x);
            CRun.setYPosition(pHo, info.y);
            if (info.dir != -1) {
                CPositionInfo cPositionInfo = info;
                int dir = cPositionInfo.dir & 31;
                cPositionInfo.dir = dir;
                if (rhPtr.getDir(pHo) != dir) {
                    pHo.roc.rcDir = dir;
                    pHo.roc.rcChanged = true;
                    pHo.rom.rmMovement.setDir(dir);
                    if (pHo.hoType == 2) {
                        pHo.roa.animIn(0);
                    }
                }
            }
        }
    }
}
