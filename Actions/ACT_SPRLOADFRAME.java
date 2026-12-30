package Actions;

import Animations.CAnim;
import Animations.CAnimDir;
import Animations.CAnimHeader;
import OI.COI;
import OI.CObjectCommon;
import Objects.CActive;
import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_INT;
import Params.PARAM_SHORT;
import Params.PARAM_STRING;
import RunLoop.CRun;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SPRLOADFRAME extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        String filename;
        int nAnim;
        int nDir;
        CRun cRun = rhPtr;
        CObject pHo = cRun.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        pHo.roa.animIn(0);
        if (this.evtParams[0].code == 40) {
            filename = ((PARAM_STRING) this.evtParams[0]).string;
        } else {
            filename = cRun.get_EventExpressionString((CParamExpression) this.evtParams[0]);
        }
        if (this.evtParams[1].code == 10) {
            nAnim = ((PARAM_SHORT) this.evtParams[1]).value;
        } else {
            nAnim = cRun.get_EventExpressionInt((CParamExpression) this.evtParams[1]);
        }
        if (this.evtParams[2].code == 29) {
            nDir = cRun.get_Direction(((PARAM_INT) this.evtParams[2]).value);
        } else {
            nDir = cRun.get_EventExpressionInt((CParamExpression) this.evtParams[2]);
        }
        int nDir2 = nDir & 31;
        int nFrame = cRun.get_EventExpressionInt((CParamExpression) this.evtParams[3]);
        int xHS = cRun.get_EventExpressionInt((CParamExpression) this.evtParams[4]);
        int yHS = cRun.get_EventExpressionInt((CParamExpression) this.evtParams[5]);
        int xAP = cRun.get_EventExpressionInt((CParamExpression) this.evtParams[6]);
        int yAP = cRun.get_EventExpressionInt((CParamExpression) this.evtParams[7]);
        if (filename.length() == 0 || nDir2 < 0 || nDir2 >= 32) {
            return;
        }
        if (nFrame < 0) {
            return;
        }
        COI poi = cRun.rhApp.OIList.getOIFromHandle(pHo.hoOi);
        if ((2 & poi.oiLoadFlags) == 0) {
            poi.loadOnCall(cRun.rhApp);
        }
        CObjectCommon ocPtr = pHo.hoCommon;
        CAnimHeader ahPtr = ocPtr.ocAnimations;
        if (nAnim >= ahPtr.ahAnimMax || ahPtr.ahAnimExists[nAnim] == 0) {
            return;
        }
        CAnim anPtr = ahPtr.ahAnims[nAnim];
        if (anPtr.anDirs[nDir2] == null) {
            return;
        }
        CAnimDir adPtr = anPtr.anDirs[nDir2];
        if (nFrame >= adPtr.adNumberOfFrame) {
            return;
        }
        String filename2 = filename;
        int oldImage = adPtr.adFrames[nFrame];
        try {
            Bitmap img = BitmapFactory.decodeFile(filename2);
            int dwWidth = img.getWidth();
            int dwHeight = img.getHeight();
            if (dwWidth > 0 && dwHeight > 0) {
                if (xHS == 100000) {
                    xHS = dwWidth / 2;
                }
                if (xHS == 110000) {
                    xHS = dwWidth - 1;
                }
                if (yHS == 100000) {
                    yHS = dwHeight / 2;
                }
                if (yHS == 110000) {
                    yHS = dwHeight - 1;
                }
                if (xAP == 100000) {
                    xAP = dwWidth / 2;
                }
                if (xAP == 110000) {
                    xAP = dwWidth - 1;
                }
                if (yAP == 100000) {
                    yAP = dwHeight / 2;
                }
                if (yAP == 110000) {
                    yAP = dwHeight - 1;
                }
                int newImg = cRun.rhApp.imageBank.addImage(img, (short) xHS, (short) yHS, (short) xAP, (short) yAP, false);
                adPtr.adFrames[nFrame] = newImg;
                poi.oiLoadFlags |= 32;
                short numObject = pHo.hoOiList.oilObject;
                while (numObject >= 0) {
                    CAnimDir adPtr2 = adPtr;
                    CActive pHoObject = (CActive) cRun.rhObjectList[numObject];
                    if (pHoObject.roc.rcImage == oldImage) {
                        pHoObject.roc.rcImage = newImg;
                        pHoObject.roc.rcChanged = true;
                    }
                    numObject = pHoObject.hoNumNext;
                    cRun = rhPtr;
                    adPtr = adPtr2;
                    newImg = newImg;
                }
            }
        } catch (OutOfMemoryError e) {
        }
    }
}
