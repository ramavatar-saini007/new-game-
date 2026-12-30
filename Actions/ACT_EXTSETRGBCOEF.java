package Actions;

import Objects.CObject;
import OpenGL.GLRenderer;
import Params.CParamExpression;
import RunLoop.CRun;
import Services.CServices;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTSETRGBCOEF extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        int argb = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        int effect = pHo.ros.rsEffect;
        int effectParam = pHo.ros.rsEffectParam;
        int rgbPart = CServices.swapRGB(16777215 & argb);
        int alphaPart = ViewCompat.MEASURED_STATE_MASK;
        if ((effect & 4096) != 0) {
            alphaPart = effectParam & ViewCompat.MEASURED_STATE_MASK;
        } else if ((effect & 13) != 0) {
            if (pHo.hoEffect != null) {
                alphaPart = pHo.hoEffect.getRGBA() & ViewCompat.MEASURED_STATE_MASK;
                pHo.hoEffect.setRGBA(alphaPart | rgbPart);
            }
        } else if (effectParam != -1) {
            alphaPart = CServices.SemiTranspToAlpha(effectParam) << 24;
        }
        pHo.ros.rsEffect = (pHo.ros.rsEffect & GLRenderer.BOP_MASK) | 4096;
        pHo.ros.rsEffectParam = alphaPart | rgbPart;
        pHo.roc.rcChanged = true;
        if (pHo.roc.rcSprite != null) {
            rhPtr.rhApp.run.spriteGen.modifSpriteEffect(pHo.roc.rcSprite, pHo.ros.rsEffect, pHo.ros.rsEffectParam, pHo.ros.rsEffectShader);
        }
    }
}
