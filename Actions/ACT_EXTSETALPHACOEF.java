package Actions;

import Objects.CObject;
import OpenGL.GLRenderer;
import Params.CParamExpression;
import RunLoop.CRun;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTSETALPHACOEF extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        int alpha = 255 - rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        if (alpha < 0) {
            alpha = 0;
        }
        if (alpha > 255) {
            alpha = 255;
        }
        int rgbaCoeff = ViewCompat.MEASURED_SIZE_MASK;
        if ((pHo.ros.rsEffect & 4096) != 0) {
            rgbaCoeff = pHo.ros.rsEffectParam;
        }
        int alphaPart = alpha << 24;
        int rgbPart = 16777215 & rgbaCoeff;
        if ((pHo.ros.rsEffect & GLRenderer.BOP_MASK) == 13) {
            if (pHo.hoEffect != null) {
                pHo.hoEffect.setRGBA(alphaPart | rgbPart);
            }
        } else if ((pHo.ros.rsEffect & GLRenderer.BOP_MASK) == 1) {
            pHo.ros.rsEffect = 4096;
        } else {
            pHo.ros.rsEffect = 4096 | (pHo.ros.rsEffect & GLRenderer.BOP_MASK);
        }
        pHo.ros.rsEffectParam = alphaPart | rgbPart;
        pHo.roc.rcChanged = true;
        if (pHo.roc.rcSprite != null) {
            rhPtr.rhApp.run.spriteGen.modifSpriteEffect(pHo.roc.rcSprite, pHo.ros.rsEffect, pHo.ros.rsEffectParam, pHo.ros.rsEffectShader);
        }
    }
}
