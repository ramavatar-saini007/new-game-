package Actions;

import Objects.CObject;
import Params.CParamExpression;
import RunLoop.CRun;
import RunLoop.CRunMBase;
import Sprites.CRSpr;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SPRSETANGLE extends CAct {
    public boolean bAntiA;
    public boolean bAntiADetermined = false;

    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        float nAngle = ((float) rhPtr.get_EventExpressionDouble((CParamExpression) this.evtParams[0])) % 360.0f;
        if (nAngle < 0.0f) {
            nAngle += 360.0f;
        }
        CRunMBase pMovement = null;
        if (rhPtr.rh4Box2DObject.booleanValue()) {
            pMovement = rhPtr.GetMBase(pHo);
        }
        if (pMovement != null) {
            pMovement.setAngle(nAngle);
            return;
        }
        if (!this.bAntiADetermined) {
            this.bAntiA = false;
            if (rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[1]) != 0) {
                this.bAntiA = true;
            }
        }
        boolean bOldAntiA = false;
        if ((pHo.ros.rsFlags & 16) != 0) {
            bOldAntiA = true;
        }
        if (pHo.roc.rcAngle != nAngle || bOldAntiA != this.bAntiA) {
            pHo.roc.rcAngle = nAngle;
            CRSpr cRSpr = pHo.ros;
            cRSpr.rsFlags = (short) (cRSpr.rsFlags & (-17));
            if (this.bAntiA) {
                CRSpr cRSpr2 = pHo.ros;
                cRSpr2.rsFlags = (short) (cRSpr2.rsFlags | 16);
            }
            pHo.roc.rcChanged = true;
            pHo.updateImageInfo();
        }
    }
}
