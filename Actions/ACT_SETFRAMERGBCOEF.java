package Actions;

import Application.CRunFrame;
import OpenGL.GLRenderer;
import Params.CParamExpression;
import RunLoop.CRun;
import Services.CServices;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SETFRAMERGBCOEF extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int newRGB = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        CRunFrame frame = rhPtr.rhFrame;
        int cVal = CServices.swapRGB(newRGB);
        int effect = frame.effect & GLRenderer.BOP_MASK;
        if (effect == 13) {
            if (frame.effectEx != null) {
                int RGBA = frame.effectEx.getRGBA();
                frame.effectEx.setRGBA(((-16777216) & RGBA) | cVal);
                return;
            }
            return;
        }
        if (effect == 1) {
            int blendCoef = CServices.SemiTranspToAlpha(frame.effectParam) << 24;
            frame.effect = 4096;
            frame.effectParam = blendCoef | cVal;
            if (frame.effectParam == -1) {
                frame.effect = 0;
                frame.effectParam = 0;
                return;
            }
            return;
        }
        int dwBlendCoef = frame.effectParam & ViewCompat.MEASURED_STATE_MASK;
        if ((frame.effect & 4096) == 0) {
            dwBlendCoef = ViewCompat.MEASURED_STATE_MASK;
            frame.effect |= 4096;
        }
        frame.effectParam = dwBlendCoef | cVal;
        if (frame.effectParam == -1 && effect == 0) {
            frame.effect = 0;
            frame.effectParam = 0;
        }
    }
}
