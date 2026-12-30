package Expressions;

import Application.CRunFrame;
import OpenGL.GLRenderer;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_FRAMEEFFECTPARAM extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        int index;
        CRunFrame frame = rhPtr.rhFrame;
        rhPtr.rh4CurToken++;
        String paramName = rhPtr.getExpression().getString();
        if (frame.effectEx == null || paramName == null) {
            rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(0);
            return;
        }
        if ((frame.effect & GLRenderer.BOP_MASK) == 13 && frame.effectEx != null && (index = frame.effectEx.getParamIndex(paramName)) != -1) {
            switch (frame.effectEx.getParamType(index)) {
                case 0:
                case 2:
                    rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(frame.effectEx.getParamInt(index));
                    break;
                case 1:
                    rhPtr.rh4Results[rhPtr.rh4PosPile].forceDouble(frame.effectEx.getParamFloat(index));
                    break;
            }
            return;
        }
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(0);
    }
}
