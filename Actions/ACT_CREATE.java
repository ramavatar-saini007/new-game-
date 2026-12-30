package Actions;

import Frame.CLayer;
import Objects.CObject;
import Params.CPositionInfo;
import Params.PARAM_CREATE;
import RunLoop.CRun;
import RunLoop.CRunMBase;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_CREATE extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        PARAM_CREATE pEvp = (PARAM_CREATE) this.evtParams[0];
        CPositionInfo pInfo = new CPositionInfo();
        if (!pEvp.read_Position(rhPtr, 17, pInfo)) {
            return;
        }
        if (pInfo.bRepeat) {
            this.evtFlags = (byte) (this.evtFlags | 1);
            rhPtr.rhEvtProg.rh2ActionLoop = true;
        } else {
            this.evtFlags = (byte) (this.evtFlags & (-2));
        }
        int number = rhPtr.f_CreateObject(pEvp.cdpHFII, pEvp.cdpOi, pInfo.x, pInfo.y, pInfo.dir, (short) 0, pInfo.layer, -1);
        if (number >= 0) {
            CObject pHo = rhPtr.rhObjectList[number];
            rhPtr.rhEvtProg.evt_AddCurrentObject(pHo);
            if (rhPtr.rh4Box2DObject.booleanValue()) {
                if (pHo.hoType >= 32 && (pHo.hoCommon.ocIdentifier == 1110591041 || pHo.hoCommon.ocIdentifier == 1110594637 || pHo.hoCommon.ocIdentifier == 1110874198 || pHo.hoCommon.ocIdentifier == 1110634490)) {
                    rhPtr.rh4Box2DBase.AddPhysicsAttractor(pHo);
                }
                CRunMBase mBase = rhPtr.GetMBase(pHo);
                if (mBase != null) {
                    mBase.CreateBody();
                } else if (rhPtr.rh4Box2DBase != null) {
                    rhPtr.rh4Box2DBase.rAddNormalObject(pHo);
                }
            }
            if (pInfo.layer != -1 && (pHo.hoOEFlags & 512) != 0) {
                CLayer pLayer = rhPtr.rhFrame.layers[pInfo.layer];
                if ((pLayer.dwOptions & 131088) != 16) {
                    pHo.ros.obHide();
                }
            }
        }
    }
}
