package RunLoop;

import Banks.CImage;
import Sprites.CMask;

/* JADX INFO: loaded from: classes11.dex */
public class CBackDrawPaste extends CBackDraw {
    public int effectShader;
    public int img;
    public int inkEffect;
    public int inkEffectParam;
    public short typeObst;
    public int x;
    public int y;

    @Override // RunLoop.CBackDraw
    public void execute(CRun rhPtr) {
        int x1Image;
        int x2Image;
        int y1Image;
        int y2Image;
        CImage ifo = rhPtr.rhApp.imageBank.getImageFromHandle(this.img);
        int xImage = this.x - rhPtr.rhWindowX;
        if (ifo != null) {
            int x1Image2 = xImage - ifo.getXSpot();
            int x2Image2 = xImage + ifo.getWidth();
            x1Image = x1Image2;
            x2Image = x2Image2;
        } else {
            x1Image = xImage;
            x2Image = xImage;
        }
        int x1Image3 = this.y;
        int yImage = x1Image3 - rhPtr.rhWindowY;
        if (ifo != null) {
            int y1Image2 = yImage - ifo.getYSpot();
            int y2Image2 = yImage + ifo.getHeight();
            y1Image = y1Image2;
            y2Image = y2Image2;
        } else {
            y1Image = yImage;
            y2Image = yImage;
        }
        if (ifo != null) {
            ifo.getResampling();
        }
        switch (this.typeObst) {
            case 0:
                CMask mask = rhPtr.rhApp.imageBank.getImageFromHandle(this.img).getMask(0, 0, 1.0d, 1.0d);
                if (rhPtr.rhFrame.colMask != null) {
                    rhPtr.rhFrame.colMask.orMask(mask, x1Image, y1Image, 3, 0);
                }
                rhPtr.y_Ladder_Sub(0, x1Image, y1Image, x2Image, y2Image);
                break;
            case 1:
                if (rhPtr.rhFrame.colMask != null) {
                    CMask mask2 = rhPtr.rhApp.imageBank.getImageFromHandle(this.img).getMask(0, 0, 1.0d, 1.0d);
                    rhPtr.rhFrame.colMask.orMask(mask2, x1Image, y1Image, 3, 3);
                }
                break;
            case 2:
                if (rhPtr.rhFrame.colMask != null) {
                    CMask mask3 = rhPtr.rhApp.imageBank.getImageFromHandle(this.img).getMask(0, 0, 1.0d, 1.0d);
                    rhPtr.rhFrame.colMask.orMask(mask3, x1Image, y1Image, 3, 0);
                    rhPtr.rhFrame.colMask.orPlatformMask(mask3, x1Image, y1Image);
                }
                break;
            case 3:
                rhPtr.y_Ladder_Add(0, x1Image, y1Image, x2Image, y2Image);
                if (rhPtr.rhFrame.colMask != null) {
                    int x1Image4 = x1Image;
                    int x1Image5 = y1Image;
                    int y1Image3 = x2Image;
                    rhPtr.rhFrame.colMask.fillRectangle(x1Image4, x1Image5, y1Image3, y2Image, 0);
                    y1Image = x1Image5;
                    x1Image = x1Image4;
                }
                break;
        }
        rhPtr.spriteGen.pasteSpriteEffect(this.img, x1Image, y1Image, 0, this.inkEffect, this.inkEffectParam, this.effectShader);
    }
}
