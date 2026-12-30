package Sprites;

import Frame.CLayer;
import OI.CObjectCommon;
import Objects.CObject;
import OpenGL.GLRenderer;
import RunLoop.CCreateObjectInfo;
import RunLoop.CRun;
import Transitions.CTrans;

/* JADX INFO: loaded from: classes13.dex */
public class CRSpr {
    public static final short RSFLAG_HIDDEN = 1;
    public static final short RSFLAG_INACTIVE = 2;
    public static final short RSFLAG_ROTATE_ANTIA = 16;
    public static final short RSFLAG_SCALE_RESAMPLE = 8;
    public static final short RSFLAG_SLEEPING = 4;
    public static final short RSFLAG_VISIBLE = 32;
    public static final short SPRTYPE_OWNERDRAW = 1;
    public static final short SPRTYPE_QUICKDISPLAY = 2;
    public static final short SPRTYPE_TRUESPRITE = 0;
    public CObject hoPtr;
    public int rsBackColor;
    public int rsCreaFlags;
    public int rsEffect;
    public int rsEffectParam;
    public int rsEffectShader;
    public short rsFadeCreaFlags;
    public short rsFlags;
    public int rsFlash;
    public int rsFlashCpt;
    public short rsLayer;
    public short rsSpriteType;
    public CTrans rsTrans = null;
    public int rsZOrder;
    public CSpriteGen spriteGen;

    public void init1(CObject ho, CObjectCommon ocPtr, CCreateObjectInfo cobPtr) {
        this.hoPtr = ho;
        this.spriteGen = ho.hoAdRunHeader.spriteGen;
        this.rsLayer = (short) cobPtr.cobLayer;
        this.rsZOrder = cobPtr.cobZOrder;
        this.rsFlags = (short) 0;
        this.rsCreaFlags = 1;
        if ((this.hoPtr.hoLimitFlags & 256) == 0) {
            this.rsCreaFlags &= -2;
        }
        this.rsBackColor = 0;
        if ((this.hoPtr.hoOEFlags & 4) == 0 || (this.hoPtr.hoOiList.oilOCFlags2 & 1) != 0) {
            this.hoPtr.hoOEFlags &= -5;
            this.rsCreaFlags |= 512;
            if ((this.hoPtr.hoOiList.oilOCFlags2 & 2) != 0) {
                this.rsBackColor = this.hoPtr.hoOiList.oilBackColor;
                this.rsCreaFlags |= 1024;
            }
        }
        if ((this.hoPtr.hoOEFlags & 1024) != 0) {
            this.rsCreaFlags |= 16384;
        }
        if ((this.hoPtr.hoOiList.oilOCFlags2 & 4) != 0) {
            this.rsCreaFlags |= 256;
        }
        if ((cobPtr.cobFlags & 2) != 0) {
            this.rsCreaFlags |= 128;
            this.rsFlags = (short) (this.rsFlags | 1);
            if (this.hoPtr.hoType == 3) {
                CObject cObject = this.hoPtr;
                cObject.hoFlags = (short) (cObject.hoFlags | 8192);
            }
        } else {
            this.rsFlags = (short) (this.rsFlags | 32);
        }
        this.rsEffect = this.hoPtr.hoOiList.oilInkEffect;
        this.rsEffectParam = this.hoPtr.hoOiList.oilEffectParam;
        this.rsEffectShader = -1;
        if ((this.rsEffect & GLRenderer.BOP_MASK) == 13) {
            this.rsEffectShader = this.hoPtr.checkOrCreateEffectIfNeeded(this.hoPtr.hoOiList.oilIndexEffect, this.hoPtr.hoOiList.oilEffectParam, true);
        }
        if (this.hoPtr.roc.rcMovementType == 0) {
            this.rsFlags = (short) (this.rsFlags | 2);
            this.rsCreaFlags |= 8;
        }
        if (this.hoPtr.hoOiList.oilAntialias) {
            this.rsCreaFlags |= 536870912;
        }
        this.rsFadeCreaFlags = (short) this.rsCreaFlags;
    }

    public void init2() {
        createSprite(null);
    }

    public void displayRoutine() {
        switch (this.rsSpriteType) {
            case 0:
                if (this.hoPtr.roc.rcSprite != null) {
                    CSpriteGen cSpriteGen = this.spriteGen;
                    CSprite cSprite = this.hoPtr.roc.rcSprite;
                    int i = this.hoPtr.hoX - this.hoPtr.hoAdRunHeader.rhWindowX;
                    int i2 = this.hoPtr.hoY - this.hoPtr.hoAdRunHeader.rhWindowY;
                    int i3 = this.hoPtr.roc.rcImage;
                    float f = this.hoPtr.roc.rcScaleX;
                    float f2 = this.hoPtr.roc.rcScaleY;
                    boolean z = false;
                    if ((this.hoPtr.ros.rsFlags & 8) != 0) {
                        z = true;
                    }
                    cSpriteGen.modifSpriteEx(cSprite, i, i2, i3, f, f2, z, this.hoPtr.roc.rcAngle, (this.hoPtr.ros.rsFlags & 16) != 0);
                }
                break;
            case 1:
            case 2:
                if (this.hoPtr.roc.rcSprite != null) {
                    this.spriteGen.activeSprite(this.hoPtr.roc.rcSprite, 1, null);
                }
                break;
        }
    }

    public void handle() {
        CRun rhPtr = this.hoPtr.hoAdRunHeader;
        if ((this.rsFlags & 4) == 0) {
            if (this.rsFlash != 0) {
                this.rsFlashCpt -= rhPtr.rhTimerDelta;
                if (this.rsFlashCpt < 0) {
                    this.rsFlashCpt = this.rsFlash;
                    if ((this.rsFlags & 32) == 0) {
                        this.rsFlags = (short) (this.rsFlags | 32);
                        obShow();
                    } else {
                        this.rsFlags = (short) (this.rsFlags & (-33));
                        obHide();
                    }
                }
            }
            if (this.hoPtr.rom != null) {
                this.hoPtr.rom.move();
            }
            if (this.hoPtr.roc.rcPlayer != 0) {
                return;
            }
            if ((this.hoPtr.hoOEFlags & 16384) != 0) {
                if ((this.hoPtr.hoOEFlags & 8192) == 0 && (rhPtr.rhApp.hdr2Options & 67108864) != 0) {
                    int x1 = this.hoPtr.hoX - this.hoPtr.hoImgXSpot;
                    int y1 = this.hoPtr.hoY - this.hoPtr.hoImgYSpot;
                    int x2 = this.hoPtr.hoImgWidth + x1;
                    int y2 = this.hoPtr.hoImgHeight + y1;
                    if (x2 < rhPtr.rh3XMinimumKill || x1 > rhPtr.rh3XMaximumKill || y2 < rhPtr.rh3YMinimumKill || y1 > rhPtr.rh3YMaximumKill) {
                        rhPtr.destroy_Add(this.hoPtr.hoNumber);
                        return;
                    }
                    return;
                }
                return;
            }
            int x3 = this.hoPtr.hoX - this.hoPtr.hoImgXSpot;
            int y3 = this.hoPtr.hoY - this.hoPtr.hoImgYSpot;
            int x4 = this.hoPtr.hoImgWidth + x3;
            int y4 = this.hoPtr.hoImgHeight + y3;
            if (x4 >= rhPtr.rh3XMinimum && x3 <= rhPtr.rh3XMaximum && y4 >= rhPtr.rh3YMinimum && y3 <= rhPtr.rh3YMaximum) {
                return;
            }
            if (x4 >= rhPtr.rh3XMinimumKill && x3 <= rhPtr.rh3XMaximumKill && y4 >= rhPtr.rh3YMinimumKill && y3 <= rhPtr.rh3YMaximumKill) {
                this.rsFlags = (short) (this.rsFlags | 4);
                if (this.hoPtr.roc.rcSprite != null) {
                    this.rsZOrder = this.hoPtr.roc.rcSprite.sprZOrder;
                    rhPtr.spriteGen.delSpriteFast(this.hoPtr.roc.rcSprite);
                    this.hoPtr.roc.rcSprite = null;
                    return;
                }
                return;
            }
            if ((this.hoPtr.hoOEFlags & 8192) == 0) {
                rhPtr.destroy_Add(this.hoPtr.hoNumber);
                return;
            }
            return;
        }
        int x5 = this.hoPtr.hoX - this.hoPtr.hoImgXSpot;
        int y5 = this.hoPtr.hoY - this.hoPtr.hoImgYSpot;
        int x6 = this.hoPtr.hoImgWidth + x5;
        int y6 = this.hoPtr.hoImgHeight + y5;
        if (x6 >= rhPtr.rh3XMinimum && x5 <= rhPtr.rh3XMaximum && y6 >= rhPtr.rh3YMinimum && y5 <= rhPtr.rh3YMaximum) {
            this.rsFlags = (short) (this.rsFlags & (-5));
            init2();
        }
    }

    public void modifRoutine() {
        switch (this.rsSpriteType) {
            case 0:
                if (this.hoPtr.roc.rcSprite != null) {
                    CSpriteGen cSpriteGen = this.spriteGen;
                    CSprite cSprite = this.hoPtr.roc.rcSprite;
                    int i = this.hoPtr.hoX - this.hoPtr.hoAdRunHeader.rhWindowX;
                    int i2 = this.hoPtr.hoY - this.hoPtr.hoAdRunHeader.rhWindowY;
                    int i3 = this.hoPtr.roc.rcImage;
                    float f = this.hoPtr.roc.rcScaleX;
                    float f2 = this.hoPtr.roc.rcScaleY;
                    boolean z = true;
                    if ((this.hoPtr.ros.rsFlags & 8) == 0) {
                        z = false;
                    }
                    cSpriteGen.modifSpriteEx(cSprite, i, i2, i3, f, f2, z, this.hoPtr.roc.rcAngle, (this.hoPtr.ros.rsFlags & 16) != 0);
                }
                break;
            case 1:
            case 2:
                objGetZoneInfos();
                if (this.hoPtr.roc.rcSprite != null) {
                    this.spriteGen.modifOwnerDrawSprite(this.hoPtr.roc.rcSprite, this.hoPtr.hoRect.left, this.hoPtr.hoRect.top, this.hoPtr.hoRect.right, this.hoPtr.hoRect.bottom);
                }
                break;
        }
        if (this.hoPtr.hoEffect != null) {
            this.hoPtr.hoEffect.refreshParamSurface();
        }
    }

    public boolean createSprite(CSprite pSprBefore) {
        if ((this.hoPtr.hoOEFlags & 32) != 0) {
            CSprite pSpr = this.spriteGen.addSprite(this.hoPtr.hoX - this.hoPtr.hoAdRunHeader.rhWindowX, this.hoPtr.hoY - this.hoPtr.hoAdRunHeader.rhWindowY, this.hoPtr.roc.rcImage, this.rsLayer, this.rsZOrder, this.rsBackColor, this.rsCreaFlags, this.hoPtr);
            if (pSpr != null) {
                this.hoPtr.roc.rcSprite = pSpr;
                CObject cObject = this.hoPtr;
                cObject.hoFlags = (short) (cObject.hoFlags | 4);
                this.spriteGen.modifSpriteEffect(pSpr, this.rsEffect, this.rsEffectParam, this.rsEffectShader);
                if (pSprBefore != null) {
                    this.spriteGen.moveSpriteBefore(pSpr, pSprBefore);
                }
                this.rsSpriteType = (short) 0;
            }
            return true;
        }
        this.rsCreaFlags |= 8200;
        if ((this.rsCreaFlags & 256) == 0) {
            this.rsCreaFlags |= 8388608;
        }
        this.rsFlags = (short) (this.rsFlags | 2);
        CObject cObject2 = this.hoPtr;
        cObject2.hoFlags = (short) (cObject2.hoFlags | 32);
        this.hoPtr.hoRect.left = (this.hoPtr.hoX - this.hoPtr.hoAdRunHeader.rhWindowX) - this.hoPtr.hoImgXSpot;
        this.hoPtr.hoRect.top = (this.hoPtr.hoY - this.hoPtr.hoAdRunHeader.rhWindowY) - this.hoPtr.hoImgYSpot;
        this.hoPtr.hoRect.right = this.hoPtr.hoRect.left + this.hoPtr.hoImgWidth;
        this.hoPtr.hoRect.bottom = this.hoPtr.hoRect.top + this.hoPtr.hoImgHeight;
        CSprite spr = this.spriteGen.addOwnerDrawSprite(this.hoPtr.hoRect.left, this.hoPtr.hoRect.top, this.hoPtr.hoRect.right, this.hoPtr.hoRect.bottom, this.rsLayer, this.rsZOrder, this.rsBackColor, this.rsCreaFlags, this.hoPtr, this.hoPtr);
        if (spr == null) {
            return false;
        }
        this.hoPtr.roc.rcSprite = spr;
        if (pSprBefore != null) {
            this.spriteGen.moveSpriteBefore(spr, pSprBefore);
        }
        this.rsSpriteType = (short) 1;
        return true;
    }

    public void kill(boolean fast) {
        if (this.hoPtr.roc.rcSprite != null) {
            this.rsZOrder = this.hoPtr.roc.rcSprite.sprZOrder;
            if (!fast) {
                this.spriteGen.delSprite(this.hoPtr.roc.rcSprite);
            } else {
                this.spriteGen.delSpriteFast(this.hoPtr.roc.rcSprite);
            }
            this.hoPtr.roc.rcSprite = null;
        }
        if (this.hoPtr.ros.rsEffectShader != -1) {
            GLRenderer.inst.removeShader(this.hoPtr.ros.rsEffectShader);
        }
    }

    public void reInit_Spr(boolean fast) {
        if (this.hoPtr.roc.rcSprite != null) {
            init2();
        }
        displayRoutine();
    }

    public void objGetZoneInfos() {
        this.hoPtr.getZoneInfos();
        this.hoPtr.hoRect.left = (this.hoPtr.hoX - this.hoPtr.hoAdRunHeader.rhWindowX) - this.hoPtr.hoImgXSpot;
        this.hoPtr.hoRect.right = this.hoPtr.hoRect.left + this.hoPtr.hoImgWidth;
        this.hoPtr.hoRect.top = (this.hoPtr.hoY - this.hoPtr.hoAdRunHeader.rhWindowY) - this.hoPtr.hoImgYSpot;
        this.hoPtr.hoRect.bottom = this.hoPtr.hoRect.top + this.hoPtr.hoImgHeight;
    }

    public void obHide() {
        if ((this.rsFlags & 1) == 0) {
            this.rsFlags = (short) (this.rsFlags | 1);
            this.rsCreaFlags |= 128;
            this.rsFadeCreaFlags = (short) (this.rsFadeCreaFlags | 128);
            this.hoPtr.roc.rcChanged = true;
            if (this.hoPtr.roc.rcSprite != null) {
                this.hoPtr.hoAdRunHeader.spriteGen.showSprite(this.hoPtr.roc.rcSprite, false);
            }
        }
    }

    public void obShow() {
        if ((this.rsFlags & 1) != 0) {
            CLayer pLayer = this.hoPtr.hoAdRunHeader.rhFrame.layers[this.hoPtr.hoLayer];
            if ((pLayer.dwOptions & 131088) == 16) {
                this.rsCreaFlags &= -129;
                this.rsFadeCreaFlags = (short) (this.rsFadeCreaFlags & (-129));
                this.rsFlags = (short) (this.rsFlags & (-2));
                CObject cObject = this.hoPtr;
                cObject.hoFlags = (short) (cObject.hoFlags & (-8193));
                this.hoPtr.roc.rcChanged = true;
                if (this.hoPtr.roc.rcSprite != null) {
                    this.hoPtr.hoAdRunHeader.spriteGen.showSprite(this.hoPtr.roc.rcSprite, true);
                }
            }
        }
    }
}
