package Actions;

import Banks.CImage;
import Banks.IEnum;
import OI.COI;
import Objects.CObject;
import RunLoop.CRun;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: loaded from: classes10.dex */
public class CActReplaceColor implements IEnum {
    int dwMax;
    int mode;
    int[] pImages;
    CRun pRh;

    public void execute(CRun rhPtr, CObject pHo, int newColor, int oldColor) {
        short s;
        this.pRh = rhPtr;
        short oi = pHo.hoOi;
        COI poi = rhPtr.rhApp.OIList.getOIFromHandle(oi);
        if (poi != null) {
            this.dwMax = -1;
            this.mode = 0;
            IEnum iEnum = null;
            poi.enumElements(this, null);
            CObject pHoFirst = pHo;
            while (true) {
                s = Short.MIN_VALUE;
                if ((pHoFirst.hoNumPrev & Short.MIN_VALUE) != 0) {
                    break;
                } else {
                    pHoFirst = rhPtr.rhObjectList[pHoFirst.hoNumPrev & ShortCompanionObject.MAX_VALUE];
                }
            }
            while (true) {
                if (pHoFirst.roc.rcImage != -1 && pHoFirst.roc.rcImage > this.dwMax) {
                    this.dwMax = pHoFirst.roc.rcImage;
                }
                if (pHoFirst.roc.rcOldImage != -1 && pHoFirst.roc.rcOldImage > this.dwMax) {
                    this.dwMax = pHoFirst.roc.rcOldImage;
                }
                if ((pHoFirst.hoNumNext & s) != 0) {
                    break;
                }
                pHoFirst = rhPtr.rhObjectList[pHoFirst.hoNumNext];
                iEnum = iEnum;
                s = s;
            }
            this.pImages = new int[this.dwMax + 1];
            for (int n = 0; n < this.dwMax + 1; n++) {
                this.pImages[n] = -1;
            }
            this.mode = 1;
            poi.enumElements(this, iEnum);
            int i = 0;
            while (i <= this.dwMax) {
                if (this.pImages[i] != -1) {
                    CImage sourceImg = rhPtr.rhApp.imageBank.getImageFromHandle(i);
                    if (0 != 0) {
                        int newImg = rhPtr.rhApp.imageBank.addImage(null, (short) sourceImg.getXSpot(), (short) sourceImg.getYSpot(), (short) sourceImg.getXAP(), (short) sourceImg.getYAP(), sourceImg.getResampling());
                        this.pImages[i] = newImg;
                    }
                }
                i++;
                s = s;
            }
            short s2 = s;
            CObject pHoFirst2 = pHo;
            while ((pHoFirst2.hoNumPrev & s2) == 0) {
                pHoFirst2 = rhPtr.rhObjectList[pHoFirst2.hoNumPrev & ShortCompanionObject.MAX_VALUE];
            }
            while (true) {
                if (pHoFirst2.roc.rcImage != -1 && this.pImages[pHoFirst2.roc.rcImage] != -1) {
                    pHoFirst2.roc.rcImage = this.pImages[pHoFirst2.roc.rcImage];
                }
                if (pHoFirst2.roc.rcOldImage != -1 && this.pImages[pHoFirst2.roc.rcOldImage] != -1) {
                    pHoFirst2.roc.rcOldImage = this.pImages[pHoFirst2.roc.rcOldImage];
                }
                if (pHoFirst2.roc.rcSprite != null) {
                    rhPtr.spriteGen.modifSprite(pHoFirst2.roc.rcSprite, pHoFirst2.hoX - rhPtr.rhWindowX, pHoFirst2.hoY - rhPtr.rhWindowY, pHoFirst2.roc.rcImage);
                }
                if ((pHoFirst2.hoNumNext & s2) != 0) {
                    this.mode = 2;
                    poi.enumElements(this, null);
                    this.mode = 3;
                    poi.enumElements(this, null);
                    poi.oiLoadFlags |= 32;
                    pHo.roc.rcChanged = true;
                    return;
                }
                pHoFirst2 = rhPtr.rhObjectList[pHoFirst2.hoNumNext];
            }
        }
    }

    @Override // Banks.IEnum
    public int enumerate(int num) {
        switch (this.mode) {
            case 0:
                if (num > this.dwMax) {
                    this.dwMax = num;
                }
                return -1;
            case 1:
                this.pImages[num] = 1;
                return -1;
            case 2:
                return -1;
            case 3:
                this.pRh.rhApp.imageBank.getImageFromHandle(this.pImages[num]);
                return this.pImages[num];
            default:
                return -1;
        }
    }
}
