package Actions;

import Application.CRunFrame;
import Expressions.CValue;
import OpenGL.GLRenderer;
import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SETFRAMEEFFECTPARAM extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int paramIndex;
        CRunFrame frame = rhPtr.rhFrame;
        if ((frame.effect & GLRenderer.BOP_MASK) == 13) {
            String paramName = rhPtr.get_EventExpressionString((CParamExpression) this.evtParams[0]);
            CValue paramValue = rhPtr.get_EventExpressionAny((CParamExpression) this.evtParams[1]);
            if (frame.effectEx != null && (paramIndex = frame.effectEx.getParamIndex(paramName)) != -1) {
                frame.effectEx.setParamValue(paramIndex, paramValue);
            }
        }
    }
}
