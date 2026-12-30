package Actions;

import Application.CRunFrame;
import OpenGL.GLRenderer;
import Params.CParamExpression;
import RunLoop.CRun;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SETFRAMEALPHACOEF extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CRunFrame frame = rhPtr.rhFrame;
        int alpha = 255 - rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        if (alpha < 0) {
            alpha = 0;
        }
        if (alpha > 255) {
            alpha = 255;
        }
        int rgbaCoeff = ViewCompat.MEASURED_SIZE_MASK;
        if ((frame.effect & 4096) != 0) {
            rgbaCoeff = frame.effectParam;
        }
        int alphaPart = alpha << 24;
        int rgbPart = 16777215 & rgbaCoeff;
        if ((frame.effect & GLRenderer.BOP_MASK) == 13) {
            if (frame.effectEx != null) {
                frame.effectEx.setRGBA(alphaPart | rgbPart);
            }
        } else if ((frame.effect & GLRenderer.BOP_MASK) == 1) {
            frame.effect = 0;
        }
        frame.effect = (frame.effect & GLRenderer.BOP_MASK) | 4096;
        frame.effectParam = alphaPart | rgbPart;
    }
}
