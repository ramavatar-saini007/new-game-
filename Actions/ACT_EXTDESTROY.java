package Actions;

import Objects.CObject;
import Objects.CText;
import RunLoop.CRun;
import Sprites.CRSpr;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTDESTROY extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        if (pHo.hoType == 3) {
            CText pText = (CText) pHo;
            if ((pText.rsHidden & 4) != 0) {
                pHo.ros.obHide();
                CRSpr cRSpr = pHo.ros;
                cRSpr.rsFlags = (short) (cRSpr.rsFlags & (-33));
                pHo.hoFlags = (short) (pHo.hoFlags | 8192);
                return;
            }
            pHo.hoFlags = (short) (pHo.hoFlags | 1);
            rhPtr.destroy_Add(pHo.hoNumber);
            return;
        }
        if ((pHo.hoFlags & 1) == 0) {
            pHo.hoFlags = (short) (pHo.hoFlags | 1);
            if ((pHo.hoOEFlags & 32) != 0 || (pHo.hoOEFlags & 512) != 0) {
                rhPtr.init_Disappear(pHo);
            } else {
                pHo.hoCallRoutine = false;
                rhPtr.destroy_Add(pHo.hoNumber);
            }
        }
    }
}
