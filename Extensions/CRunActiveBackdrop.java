package Extensions;

import Actions.CActExtension;
import Banks.CImage;
import Conditions.CCndExtension;
import Expressions.CValue;
import OpenGL.GLRenderer;
import RunLoop.CCreateObjectInfo;
import Runtime.MMFRuntime;
import Services.CBinaryFile;

/* JADX INFO: loaded from: classes13.dex */
public class CRunActiveBackdrop extends CRunExtension {
    private int currentImage;
    private CValue expRet = new CValue(0);
    private CImage image;
    private int[] imageList;
    private boolean visible;

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return 1;
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        this.ho.hoImgWidth = file.readInt();
        this.ho.hoImgHeight = file.readInt();
        this.imageList = new int[file.readUnsignedShort()];
        this.visible = file.readInt() != 0;
        for (int n = 0; n < this.imageList.length; n++) {
            this.imageList[n] = file.readImageHandle();
        }
        if (this.imageList.length > 0) {
            this.ho.loadImageList(this.imageList);
            this.currentImage = 0;
            this.image = this.ho.getImageBank().getImageFromHandle(this.imageList[this.currentImage]);
        } else {
            this.currentImage = -1;
        }
        return false;
    }

    @Override // Extensions.CRunExtension
    public void displayRunObject() {
        if (this.currentImage >= 0 && this.visible) {
            boolean useResampling = (MMFRuntime.inst.app.hdr2Options & 4096) != 0;
            int drawX = this.ho.hoX;
            int drawY = this.ho.hoY;
            int drawX2 = drawX - this.rh.rhWindowX;
            int drawY2 = drawY - this.rh.rhWindowY;
            if (this.image != null && !this.image.isEmpty()) {
                GLRenderer.inst.renderImage(this.image, useResampling, drawX2, drawY2, -1, -1, -1, 0, 0);
            }
        }
    }

    @Override // Extensions.CRunExtension
    public void pauseRunObject() {
        if (!MMFRuntime.inst.isScreenOn && this.image != null) {
            this.image.destroy();
            this.image = null;
        }
    }

    @Override // Extensions.CRunExtension
    public void continueRunObject() {
        if (this.visible && this.currentImage >= 0) {
            this.image = this.ho.getImageBank().getImageFromHandle(this.imageList[this.currentImage]);
        }
    }

    @Override // Extensions.CRunExtension
    public void getZoneInfos() {
        if (this.currentImage >= 0) {
            if (this.image != null) {
                this.ho.hoImgWidth = this.image.getWidth();
                this.ho.hoImgHeight = this.image.getHeight();
                return;
            }
            return;
        }
        this.ho.hoImgWidth = 1;
        this.ho.hoImgHeight = 1;
    }

    @Override // Extensions.CRunExtension
    public boolean condition(int num, CCndExtension cnd) {
        switch (num) {
            case 0:
                return this.visible;
            default:
                return false;
        }
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
        switch (num) {
            case 0:
                int nimage = act.getParamExpression(this.rh, 0);
                if (nimage >= 0 && nimage < this.imageList.length) {
                    this.currentImage = nimage;
                    this.image = null;
                    this.image = this.ho.getImageBank().getImageFromHandle(this.imageList[this.currentImage]);
                    this.ho.redisplay();
                    this.ho.modif();
                    break;
                }
                break;
            case 1:
                this.ho.hoX = act.getParamExpression(this.rh, 0);
                this.ho.redisplay();
                this.ho.modif();
                break;
            case 2:
                this.ho.hoY = act.getParamExpression(this.rh, 0);
                this.ho.redisplay();
                this.ho.modif();
                break;
            case 3:
                this.visible = true;
                break;
            case 4:
                this.visible = false;
                break;
        }
    }

    @Override // Extensions.CRunExtension
    public CValue expression(int num) {
        switch (num) {
            case 0:
                this.expRet.forceInt(this.currentImage);
                break;
            case 1:
                this.expRet.forceInt(this.ho.hoX);
                break;
            case 2:
                this.expRet.forceInt(this.ho.hoY);
                break;
        }
        return this.expRet;
    }
}
