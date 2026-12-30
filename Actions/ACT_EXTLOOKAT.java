package Actions;

import Objects.CObject;
import Params.CPosition;
import Params.CPositionInfo;
import RunLoop.CRun;
import RunLoop.CRunMBase;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTLOOKAT extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        CPosition position = (CPosition) this.evtParams[0];
        CPositionInfo pInfo = new CPositionInfo();
        if (position.read_Position(rhPtr, 0, pInfo)) {
            int x = pInfo.x - pHo.hoX;
            int y = pInfo.y - pHo.hoY;
            CRunMBase pMovement = null;
            if (rhPtr.rh4Box2DObject.booleanValue()) {
                pMovement = rhPtr.GetMBase(pHo);
            }
            if (pMovement == null) {
                int dir = CRun.get_DirFromPente(x, y) & 31;
                if (rhPtr.getDir(pHo) != dir) {
                    pHo.roc.rcDir = dir;
                    pHo.roc.rcChanged = true;
                    pHo.rom.rmMovement.setDir(dir);
                    return;
                }
                return;
            }
            float angle = (float) ((Math.atan2(-y, x) * 180.0d) / 3.1415927410125732d);
            if (angle < 0.0f) {
                angle += 360.0f;
            }
            pMovement.setAngle(angle);
        }
    }
}
