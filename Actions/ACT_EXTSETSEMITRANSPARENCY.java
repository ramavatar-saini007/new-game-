package Actions;

import Objects.CObject;
import OpenGL.GLRenderer;
import Params.CParamExpression;
import RunLoop.CRun;
import Services.CServices;
import androidx.core.internal.view.SupportMenu;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTSETSEMITRANSPARENCY extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        int val = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        if (val > 128) {
            val = 128;
        }
        if (val < 0) {
            val = 0;
        }
        if ((pHo.ros.rsEffect & GLRenderer.BOP_MASK) == 13 || (pHo.ros.rsEffect & 4096) != 0) {
            int alpha = CServices.SemiTranspToAlpha(val);
            pHo.ros.rsEffect = (pHo.ros.rsEffect & GLRenderer.BOP_MASK) | 4096;
            int rgbaCoeff = pHo.ros.rsEffectParam;
            int alphaPart = alpha << 24;
            int rgbPart = 16777215 & rgbaCoeff;
            pHo.ros.rsEffectParam = alphaPart | rgbPart;
        } else {
            pHo.ros.rsEffect &= SupportMenu.CATEGORY_MASK;
            pHo.ros.rsEffect |= 1;
            pHo.ros.rsEffectParam = val;
        }
        pHo.roc.rcChanged = true;
        if (pHo.roc.rcSprite != null) {
            rhPtr.rhApp.run.spriteGen.modifSpriteEffect(pHo.roc.rcSprite, pHo.ros.rsEffect, pHo.ros.rsEffectParam, pHo.ros.rsEffectShader);
        }
    }
}
