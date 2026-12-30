package Actions;

import Params.CPosition;
import Params.CPositionInfo;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_CDISPLAY extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CPosition position = (CPosition) this.evtParams[0];
        CPositionInfo pInfo = new CPositionInfo();
        if (position.read_Position(rhPtr, 0, pInfo)) {
            rhPtr.setDisplay(pInfo.x, pInfo.y, pInfo.layer, 3);
        }
    }
}
