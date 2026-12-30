package Objects;

import Animations.CRAni;
import Application.CEffectEx;
import Banks.CImage;
import Banks.CImageBank;
import Banks.CImageInfo;
import Frame.CLayer;
import Movements.CMoveBullet;
import Movements.CRMvt;
import OI.COI;
import OI.CObjectCommon;
import Params.PARAM_SHOOT;
import RunLoop.CCreateObjectInfo;
import RunLoop.CObjInfo;
import RunLoop.CRun;
import Services.CRect;
import Sprites.CMask;
import Sprites.CRSpr;
import Sprites.CSprite;
import Sprites.IDrawable;
import Values.CRVal;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public abstract class CObject implements IDrawable {
    public static final short HOF_DESTROYED = 1;
    public static final short HOF_FADEIN = 8;
    public static final short HOF_FADEOUT = 16;
    public static final short HOF_FLOAT = 16384;
    public static final short HOF_NOCOLLISION = 8192;
    public static final short HOF_OWNERDRAW = 32;
    public static final short HOF_REALSPRITE = 4;
    public static final short HOF_STRING = Short.MIN_VALUE;
    public static final short HOF_TRUEEVENT = 2;
    public CRun hoAdRunHeader;
    public int hoCalculX;
    public int hoCalculY;
    public boolean hoCallRoutine;
    public CObjectCommon hoCommon;
    public short hoCreationId;
    public int hoCurrentParam;
    public int hoEventNumber;
    public int hoEvents;
    public short hoFlags;
    public short hoHFII;
    public int hoIdentifier;
    public int hoImgHeight;
    public int hoImgWidth;
    public int hoImgXAP;
    public int hoImgXSpot;
    public int hoImgYAP;
    public int hoImgYSpot;
    public int hoLayer;
    public short hoLimitFlags;
    public String hoMT_NodeName;
    public int hoMark1;
    public int hoMark2;
    public short hoNextQuickDisplay;
    public short hoNextSelected;
    public short hoNumNext;
    public short hoNumPrev;
    public short hoNumber;
    public int hoOEFlags;
    public int hoOffsetValue;
    public short hoOi;
    public CObjInfo hoOiList;
    public byte hoSelectedInOR;
    public short hoType;
    public int hoX;
    public int hoY;
    public CImageInfo ifoTemp;
    public boolean isPaused;
    public CRAni roa;
    public CRCom roc;
    public CRMvt rom;
    public CRSpr ros;
    public CRVal rov;
    public ArrayList<Integer> hoPrevNoRepeat = null;
    public ArrayList<Integer> hoBaseNoRepeat = null;
    public CRect hoRect = new CRect();
    public CEffectEx hoEffect = null;
    private boolean reinit = false;

    public abstract void draw();

    public abstract CMask getCollisionMask(int i);

    public abstract void getZoneInfos();

    public abstract void handle();

    public abstract void init(CObjectCommon cObjectCommon, CCreateObjectInfo cCreateObjectInfo);

    public abstract void kill(boolean z);

    @Override // Sprites.IDrawable
    public abstract void spriteDraw(CSprite cSprite, CImageBank cImageBank, int i, int i2);

    @Override // Sprites.IDrawable
    public abstract CMask spriteGetMask();

    public void setScale(float fScaleX, float fScaleY, boolean bResample) {
        boolean bOldResample = false;
        if ((this.ros.rsFlags & 8) != 0) {
            bOldResample = true;
        }
        if (this.roc.rcScaleX != fScaleX || this.roc.rcScaleY != fScaleY || bOldResample != bResample) {
            this.roc.rcScaleX = fScaleX;
            this.roc.rcScaleY = fScaleY;
            CRSpr cRSpr = this.ros;
            cRSpr.rsFlags = (short) (cRSpr.rsFlags & (-9));
            if (bResample) {
                CRSpr cRSpr2 = this.ros;
                cRSpr2.rsFlags = (short) (cRSpr2.rsFlags | 8);
            }
            this.roc.rcChanged = true;
            updateImageInfo();
        }
    }

    public boolean updateImageInfo() {
        if (this.ifoTemp == null) {
            this.ifoTemp = new CImageInfo();
        }
        if (this.hoAdRunHeader.rhApp.imageBank.getImageInfoEx2(this.ifoTemp, this.roc.rcImage, this.roc.rcAngle, this.roc.rcScaleX, this.roc.rcScaleY)) {
            this.hoImgWidth = this.ifoTemp.width;
            this.hoImgHeight = this.ifoTemp.height;
            this.hoImgXSpot = this.ifoTemp.xSpot;
            this.hoImgYSpot = this.ifoTemp.ySpot;
            this.hoImgXAP = this.ifoTemp.xAP;
            this.hoImgYAP = this.ifoTemp.yAP;
            return true;
        }
        return false;
    }

    public void shtCreate(PARAM_SHOOT p, int x, int y, int dir) {
        int nLayer = this.hoLayer;
        int num = this.hoAdRunHeader.f_CreateObject(p.cdpHFII, p.cdpOi, x, y, dir, (short) 3, nLayer, -1);
        if (num >= 0) {
            CObject pHo = this.hoAdRunHeader.rhObjectList[num];
            if (pHo.rom != null) {
                pHo.rom.initSimple(pHo, 13, false);
                pHo.roc.rcDir = dir;
                pHo.roc.rcSpeed = p.shtSpeed;
                CMoveBullet mBullet = (CMoveBullet) pHo.rom.rmMovement;
                mBullet.init2(this);
                if (nLayer != -1 && (pHo.hoOEFlags & 512) != 0) {
                    CLayer layer = this.hoAdRunHeader.rhFrame.layers[nLayer];
                    if ((layer.dwOptions & 131088) != 16) {
                        pHo.ros.obHide();
                    }
                }
                this.hoAdRunHeader.rhEvtProg.evt_AddCurrentObject(pHo);
                if ((this.hoOEFlags & 32) != 0 && this.roa.anim_Exist(6)) {
                    this.roa.animation_Force(6);
                    this.roa.animation_OneLoop();
                    return;
                }
                return;
            }
            this.hoAdRunHeader.destroy_Add(pHo.hoNumber);
        }
    }

    public void modif() {
    }

    public void display() {
    }

    public void reinitDisplay() {
        if (this.hoEffect != null) {
            this.roc.rcChanged = this.hoEffect.updateParamTexture();
        }
    }

    public int fixedValue() {
        return (this.hoCreationId << 16) | (this.hoNumber & 65535);
    }

    public void setBoundingBoxFromWidth(int cx, int cy, int hsx, int hsy) {
        int nx2;
        int ny4;
        int ny2;
        int nx4;
        int cx2 = cx;
        int y2 = cy;
        int hsx2 = hsx;
        int x2 = hsy;
        float nAngle = this.roc.rcAngle;
        float fScaleX = this.roc.rcScaleX;
        float fScaleY = this.roc.rcScaleY;
        if (nAngle == 0.0f) {
            if (fScaleX != 1.0f) {
                hsx2 = (int) (hsx2 * fScaleX);
                cx2 = (int) (cx2 * fScaleX);
            }
            if (fScaleY != 1.0f) {
                x2 = (int) (x2 * fScaleY);
                y2 = (int) (y2 * fScaleY);
            }
        } else {
            if (fScaleX != 1.0f) {
                hsx2 = (int) (hsx2 * fScaleX);
                cx2 = (int) (cx2 * fScaleX);
            }
            if (fScaleY != 1.0f) {
                x2 = (int) (x2 * fScaleY);
                y2 = (int) (y2 * fScaleY);
            }
            float alpha = (float) ((((double) nAngle) * 3.141592653589793d) / 180.0d);
            float cosa = (float) Math.cos(alpha);
            float sina = (float) Math.sin(alpha);
            if (sina >= 0.0f) {
                nx2 = (int) ((y2 * sina) + 0.5f);
                ny4 = -((int) ((cx2 * sina) + 0.5f));
            } else {
                nx2 = (int) ((y2 * sina) - 0.5f);
                ny4 = -((int) ((cx2 * sina) - 0.5f));
            }
            if (cosa == 0.0f) {
                ny2 = 0;
                nx4 = 0;
            } else if (cosa > 0.0f) {
                ny2 = (int) ((y2 * cosa) + 0.5f);
                nx4 = (int) ((cx2 * cosa) + 0.5f);
            } else {
                ny2 = (int) ((y2 * cosa) - 0.5f);
                nx4 = (int) ((cx2 * cosa) - 0.5f);
            }
            int nx3 = nx2 + nx4;
            int cx3 = ny2 + ny4;
            int nhsx = (int) ((hsx2 * cosa) + (x2 * sina));
            int nhsy = (int) ((x2 * cosa) - (hsx2 * sina));
            int x1 = Math.min(Math.min(Math.min(0, nx2), nx3), nx4);
            int x3 = Math.max(Math.max(Math.max(0, nx2), nx3), nx4);
            int y1 = Math.min(Math.min(Math.min(0, ny2), cx3), ny4);
            int cx4 = x3 - x1;
            int cy2 = Math.max(Math.max(Math.max(0, ny2), cx3), ny4) - y1;
            int ny3 = x1 - nhsx;
            int hsx3 = -ny3;
            int hsx4 = y1 - nhsy;
            x2 = -hsx4;
            hsx2 = hsx3;
            cx2 = cx4;
            y2 = cy2;
        }
        this.hoImgWidth = cx2;
        this.hoImgHeight = y2;
        this.hoImgXSpot = hsx2;
        this.hoImgYSpot = x2;
    }

    public int checkOrCreateEffectIfNeeded(int index, int rgba, boolean initEffectFromObjectSettings) {
        if (this.hoAdRunHeader.rhApp.effectBank.isEmpty()) {
            return -1;
        }
        if (this.hoEffect != null && this.hoEffect.handle == index) {
            return this.hoEffect.getIndexShader();
        }
        if (this.hoEffect != null) {
            this.hoEffect.destroy();
        }
        this.hoEffect = new CEffectEx(this.hoAdRunHeader.rhApp);
        if (!this.hoEffect.initialize(index, rgba)) {
            return -1;
        }
        if (initEffectFromObjectSettings) {
            fillEffectData();
        }
        CLayer pLayer = this.hoAdRunHeader.rhFrame.layers[this.hoLayer];
        if (pLayer != null) {
            pLayer.needBackground |= this.hoEffect.hasBackground;
        }
        return this.hoEffect.getIndexShader();
    }

    public void fillEffectData() {
        COI oiPtr = this.hoAdRunHeader.rhApp.OIList.getOIFromHandle(this.hoOi);
        if (oiPtr.oiEffectOffset != 0 && this.hoEffect != null && oiPtr.oiEffectData != null && !this.hoEffect.setEffectData(oiPtr.oiEffectData)) {
            Log.d(CImage.TAG, "Values/Parameters do not match, check object with shader: " + this.hoEffect.getName());
        }
    }
}
