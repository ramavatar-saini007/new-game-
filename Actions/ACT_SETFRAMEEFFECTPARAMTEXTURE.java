package Actions;

import Application.CEffectEx;
import Application.CRunApp;
import Application.CRunFrame;
import OpenGL.GLRenderer;
import Params.CParamExpression;
import Params.PARAM_STRING;
import RunLoop.CRun;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SETFRAMEEFFECTPARAMTEXTURE extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CEffectEx effect;
        String fileName;
        int paramIndex;
        CRunApp.HFile hfile;
        Bitmap img;
        CRunFrame frame = rhPtr.rhFrame;
        if ((frame.effect & GLRenderer.BOP_MASK) == 13 && (effect = frame.effectEx) != null) {
            String paramName = rhPtr.get_EventExpressionString((CParamExpression) this.evtParams[0]);
            if (this.evtParams[1].code == 45) {
                fileName = rhPtr.get_EventExpressionString((CParamExpression) this.evtParams[1]);
            } else {
                fileName = ((PARAM_STRING) this.evtParams[1]).string;
            }
            if (fileName != null && (paramIndex = effect.getParamIndex(paramName)) != -1 && (hfile = rhPtr.rhApp.openHFile(fileName)) != null && (img = BitmapFactory.decodeStream(hfile.stream)) != null) {
                int imgHandle = rhPtr.rhApp.imageBank.addImage(img, (short) 0, (short) 0, (short) 0, (short) 0, false);
                effect.setParamTexture(paramIndex, imgHandle);
            }
        }
    }
}
