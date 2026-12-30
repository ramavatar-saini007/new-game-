package Actions;

import Events.CQualToOiList;
import Params.CCreate;
import Params.CPositionInfo;
import RunLoop.CRun;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_QASK extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        if (this.evtOiList >= 0) {
            qstCreate(rhPtr, this.evtOi);
            return;
        }
        if (this.evtOiList != -1) {
            CQualToOiList qoil = rhPtr.rhEvtProg.qualToOiList[this.evtOiList & ShortCompanionObject.MAX_VALUE];
            for (int qoi = 0; qoi < qoil.qoiList.length && qoil.qoiList[qoi] >= 0; qoi += 2) {
                qstCreate(rhPtr, qoil.qoiList[qoi]);
            }
        }
    }

    void qstCreate(CRun rhPtr, short oi) {
        CCreate c = (CCreate) this.evtParams[0];
        CPositionInfo info = new CPositionInfo();
        if (c.read_Position(rhPtr, 16, info)) {
            rhPtr.f_CreateObject(c.cdpHFII, oi, info.x, info.y, info.dir, (short) 0, rhPtr.rhFrame.nLayers - 1, -1);
        }
    }
}
