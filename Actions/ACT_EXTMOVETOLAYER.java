package Actions;

import Frame.CLayer;
import Objects.CObject;
import Params.CParamExpression;
import RunLoop.CRun;
import Sprites.CSprite;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTMOVETOLAYER extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int nLayer;
        CObject hoPtr = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (hoPtr != null && hoPtr.ros != null && (nLayer = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]) - 1) >= 0 && nLayer < rhPtr.rhFrame.nLayers && hoPtr.hoLayer != nLayer) {
            hoPtr.hoLayer = (short) nLayer;
            if (hoPtr.ros != null) {
                hoPtr.ros.rsLayer = (short) nLayer;
            }
            CLayer pLayer = rhPtr.rhFrame.layers[nLayer];
            pLayer.nZOrderMax++;
            CSprite pSpr = hoPtr.roc.rcSprite;
            if (pSpr != null) {
                rhPtr.spriteGen.setSpriteLayer(pSpr, nLayer);
                pSpr.sprZOrder = pLayer.nZOrderMax;
                if (hoPtr.ros != null) {
                    hoPtr.ros.rsZOrder = pSpr.sprZOrder;
                    if ((pLayer.dwOptions & 131088) != 16) {
                        rhPtr.spriteGen.activeSprite(pSpr, 1, null);
                        hoPtr.ros.obHide();
                    } else if ((hoPtr.ros.rsFlags & 32) != 0 && (1 & hoPtr.ros.rsFlags) != 0 && (pLayer.dwOptions & 131088) == 16) {
                        hoPtr.ros.obShow();
                    }
                }
            }
        }
    }
}
