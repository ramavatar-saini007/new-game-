package Objects;

import Banks.CFont;
import Banks.CImage;
import Banks.CImageBank;
import Expressions.CValue;
import OI.CDefCounter;
import OI.CDefCounters;
import OI.CObjectCommon;
import OpenGL.CTextSurface;
import RunLoop.CCreateObjectInfo;
import Services.CFontInfo;
import Services.CRect;
import Services.CServices;
import Sprites.CMask;
import Sprites.CSprite;

/* JADX INFO: loaded from: classes13.dex */
public class CCounter extends CObject {
    public int displayFlags;
    public int rsBoxCx;
    public int rsBoxCy;
    public int rsColor1;
    public int rsColor2;
    public short rsFlags;
    public short rsFont;
    public byte rsHidden;
    public int rsMaxi;
    public double rsMaxiDouble;
    public int rsMini;
    public double rsMiniDouble;
    public short rsOldFrame;
    public CValue rsValue;
    CTextSurface textSurface;

    @Override // Objects.CObject
    public void init(CObjectCommon ocPtr, CCreateObjectInfo cob) {
        this.rsFlags = (short) 0;
        this.rsFont = (short) -1;
        this.rsColor1 = 0;
        this.rsColor2 = 0;
        this.hoImgHeight = 1;
        this.hoImgWidth = 1;
        if (this.hoCommon.ocCounters == null) {
            this.rsBoxCx = 1;
            this.hoImgWidth = 1;
            this.rsBoxCy = 1;
            this.hoImgHeight = 1;
        } else {
            CDefCounters ctPtr = this.hoCommon.ocCounters;
            int i = ctPtr.odCx;
            this.rsBoxCx = i;
            this.hoImgWidth = i;
            int i2 = ctPtr.odCy;
            this.rsBoxCy = i2;
            this.hoImgHeight = i2;
            this.displayFlags = ctPtr.odDisplayFlags;
            switch (ctPtr.odDisplayType) {
                case 2:
                case 3:
                    this.rsColor1 = ctPtr.ocColor1;
                    this.rsColor2 = ctPtr.ocColor2;
                    break;
                case 5:
                    this.rsColor1 = ctPtr.ocColor1;
                    this.textSurface = new CTextSurface(this.hoAdRunHeader.rhApp, this.hoImgWidth, this.hoImgHeight);
                    break;
            }
        }
        CDefCounter cPtr = (CDefCounter) this.hoCommon.ocObject;
        this.rsMini = cPtr.ctMini;
        this.rsMaxi = cPtr.ctMaxi;
        this.rsMiniDouble = this.rsMini;
        this.rsMaxiDouble = this.rsMaxi;
        this.rsValue = new CValue(cPtr.ctInit);
        this.rsOldFrame = (short) -1;
        getZoneInfos();
    }

    @Override // Objects.CObject
    public void handle() {
        this.ros.handle();
        if (this.roc.rcChanged) {
            this.roc.rcChanged = false;
            modif();
        }
    }

    @Override // Objects.CObject
    public void modif() {
        this.ros.modifRoutine();
    }

    @Override // Objects.CObject
    public void display() {
        this.ros.displayRoutine();
    }

    @Override // Objects.CObject
    public void kill(boolean bFast) {
        if (this.textSurface != null) {
            this.textSurface.recycle();
        }
    }

    @Override // Objects.CObject
    public void getZoneInfos() {
        int vInt;
        String s;
        String s2;
        this.hoImgHeight = 1;
        this.hoImgWidth = 1;
        if (this.hoCommon.ocCounters == null) {
        }
        CDefCounters adCta = this.hoCommon.ocCounters;
        double vDouble = 0.0d;
        if (this.rsValue.getType() == 0) {
            vInt = this.rsValue.getInt();
        } else {
            vDouble = this.rsValue.getDouble();
            vInt = (int) vDouble;
        }
        switch (adCta.odDisplayType) {
            case 1:
                if (this.rsValue.getType() == 0) {
                    s = CServices.intToString(vInt, this.displayFlags);
                } else {
                    s = CServices.doubleToString(vDouble, this.displayFlags);
                }
                int dx = 0;
                int dy = 0;
                for (int i = 0; i < s.length(); i++) {
                    char c = s.charAt(i);
                    int img = 0;
                    if (c == '-') {
                        img = adCta.frames[10];
                    } else if (c == '.') {
                        img = adCta.frames[12];
                    } else if (c == '+') {
                        img = adCta.frames[11];
                    } else if (c == 'e' || c == 'E') {
                        img = adCta.frames[13];
                    } else if (c >= '0' && c <= '9') {
                        img = adCta.frames[c - '0'];
                    }
                    CImage ifo = this.hoAdRunHeader.rhApp.imageBank.getImageFromHandle(img);
                    if (ifo != null) {
                        dx += ifo.getWidth();
                        dy = Math.max(dy, ifo.getHeight());
                    }
                }
                this.hoImgWidth = dx;
                this.hoImgHeight = dy;
                this.hoImgXSpot = dx;
                this.hoImgYSpot = dy;
                break;
            case 2:
            case 3:
                int nbl = this.rsBoxCx;
                if (adCta.odDisplayType == 2) {
                    nbl = this.rsBoxCy;
                }
                if (this.rsMaxi <= this.rsMini) {
                    this.rsOldFrame = (short) 0;
                } else {
                    this.rsOldFrame = (short) (((vInt - this.rsMini) * nbl) / (this.rsMaxi - this.rsMini));
                }
                if (adCta.odDisplayType == 3) {
                    this.hoImgYSpot = 0;
                    this.hoImgHeight = this.rsBoxCy;
                    this.hoImgWidth = this.rsOldFrame;
                    if ((adCta.odDisplayFlags & 256) != 0) {
                        this.hoImgXSpot = this.rsOldFrame - this.rsBoxCx;
                    } else {
                        this.hoImgXSpot = 0;
                    }
                } else {
                    this.hoImgXSpot = 0;
                    this.hoImgWidth = this.rsBoxCx;
                    this.hoImgHeight = this.rsOldFrame;
                    if ((adCta.odDisplayFlags & 256) != 0) {
                        this.hoImgYSpot = this.rsOldFrame - this.rsBoxCy;
                    } else {
                        this.hoImgYSpot = 0;
                    }
                }
                break;
            case 4:
                int nbl2 = adCta.nFrames;
                int nbl3 = nbl2 - 1;
                if (this.rsMaxi <= this.rsMini) {
                    this.rsOldFrame = (short) 0;
                } else {
                    this.rsOldFrame = (short) (((vInt - this.rsMini) * nbl3) / (this.rsMaxi - this.rsMini));
                    if (this.rsOldFrame >= adCta.nFrames) {
                        this.rsOldFrame = (short) (adCta.nFrames - 1);
                    }
                }
                CImage ifo2 = this.hoAdRunHeader.rhApp.imageBank.getImageFromHandle(adCta.frames[this.rsOldFrame]);
                if (ifo2 != null) {
                    int width = ifo2.getWidth();
                    this.hoImgWidth = width;
                    this.rsBoxCx = width;
                    int height = ifo2.getHeight();
                    this.hoImgHeight = height;
                    this.rsBoxCy = height;
                    this.hoImgXSpot = ifo2.getXSpot();
                    this.hoImgYSpot = ifo2.getYSpot();
                }
                break;
            case 5:
                if (this.rsValue.getType() == 0) {
                    s2 = CServices.intToString(vInt, this.displayFlags);
                } else {
                    s2 = CServices.doubleToString(vDouble, this.displayFlags);
                }
                CRect rc = new CRect();
                rc.left = this.hoX - this.hoAdRunHeader.rhWindowX;
                rc.top = this.hoY - this.hoAdRunHeader.rhWindowY;
                rc.right = rc.left + this.rsBoxCx;
                rc.bottom = rc.top + this.rsBoxCy;
                this.hoImgWidth = (short) (rc.right - rc.left);
                this.hoImgHeight = (short) (rc.bottom - rc.top);
                this.hoImgYSpot = 0;
                this.hoImgXSpot = 0;
                short nFont = this.rsFont;
                if (nFont == -1) {
                    nFont = adCta.odFont;
                }
                CFont font = this.hoAdRunHeader.rhApp.fontBank.getFontFromHandle(nFont);
                short dtflags = (short) (CServices.DT_RIGHT | CServices.DT_VCENTER | CServices.DT_SINGLELINE);
                int x2 = rc.right;
                CRect rTemp = new CRect();
                rTemp.copyRect(rc);
                this.textSurface.measureText(s2, dtflags, font.getFontInfo(), rTemp, -1);
                int ht = rTemp.bottom - rTemp.top;
                rc.right = x2;
                if (ht != 0) {
                    short s3 = (short) (rTemp.right - rTemp.left);
                    this.hoImgWidth = s3;
                    this.hoImgXSpot = s3;
                    if (this.hoImgHeight < ht) {
                        this.hoImgHeight = (short) ht;
                    }
                    this.hoImgYSpot = this.hoImgHeight;
                }
                break;
            default:
                this.hoImgHeight = 1;
                this.hoImgWidth = 1;
                break;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:70:0x01f0
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // Objects.CObject
    public void draw() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 722
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Objects.CCounter.draw():void");
    }

    @Override // Objects.CObject
    public CMask getCollisionMask(int flags) {
        return null;
    }

    public void cpt_Change(CValue pValue) {
        if (pValue.getType() == 1 && this.rsValue.getType() == 0) {
            this.rsValue.convertToDouble();
            display();
            this.roc.rcChanged = true;
        }
        if (this.rsValue.getType() == 0) {
            int value = pValue.getInt();
            if (value < this.rsMini) {
                value = this.rsMini;
            }
            if (value > this.rsMaxi) {
                value = this.rsMaxi;
            }
            if (value != this.rsValue.getInt()) {
                this.rsValue.forceInt(value);
                modif();
                return;
            }
            return;
        }
        double d = pValue.getDouble();
        if (d < this.rsMiniDouble) {
            d = this.rsMiniDouble;
        }
        if (d > this.rsMaxiDouble) {
            d = this.rsMaxiDouble;
        }
        if (d != this.rsValue.getDouble()) {
            this.rsValue.forceDouble(d);
            modif();
        }
    }

    public void cpt_Add(CValue pValue) {
        if (pValue.getType() == 1 && this.rsValue.getType() == 0) {
            this.rsValue.convertToDouble();
            display();
            this.roc.rcChanged = true;
        }
        if (this.rsValue.getType() == 0) {
            int value = this.rsValue.getInt() + pValue.getInt();
            if (value < this.rsMini) {
                value = this.rsMini;
            }
            if (value > this.rsMaxi) {
                value = this.rsMaxi;
            }
            if (value != this.rsValue.getInt()) {
                this.rsValue.forceInt(value);
                modif();
                return;
            }
            return;
        }
        double d = this.rsValue.getDouble() + pValue.getDouble();
        if (d < this.rsMiniDouble) {
            d = this.rsMiniDouble;
        }
        if (d > this.rsMaxiDouble) {
            d = this.rsMaxiDouble;
        }
        if (d != this.rsValue.getDouble()) {
            this.rsValue.forceDouble(d);
            modif();
        }
    }

    public void cpt_Sub(CValue pValue) {
        if (pValue.getType() == 1 && this.rsValue.getType() == 0) {
            this.rsValue.convertToDouble();
            display();
            this.roc.rcChanged = true;
        }
        if (this.rsValue.getType() == 0) {
            int value = this.rsValue.getInt() - pValue.getInt();
            if (value < this.rsMini) {
                value = this.rsMini;
            }
            if (value > this.rsMaxi) {
                value = this.rsMaxi;
            }
            if (value != this.rsValue.getInt()) {
                this.rsValue.forceInt(value);
                modif();
                return;
            }
            return;
        }
        double d = this.rsValue.getDouble() - pValue.getDouble();
        if (d < this.rsMiniDouble) {
            d = this.rsMiniDouble;
        }
        if (d > this.rsMaxiDouble) {
            d = this.rsMaxiDouble;
        }
        if (d != this.rsValue.getDouble()) {
            this.rsValue.forceDouble(d);
            modif();
        }
    }

    public void cpt_SetMin(CValue value) {
        this.rsMini = value.getInt();
        this.rsMiniDouble = value.getDouble();
        if (this.rsValue.getType() == 0) {
            int i = this.rsValue.getInt();
            if (i < this.rsMini) {
                i = this.rsMini;
            }
            if (i > this.rsMaxi) {
                i = this.rsMaxi;
            }
            if (i != this.rsValue.getInt()) {
                this.rsValue.forceInt(i);
                modif();
                return;
            }
            return;
        }
        double d = this.rsValue.getDouble();
        if (d < this.rsMiniDouble) {
            d = this.rsMiniDouble;
        }
        if (d > this.rsMaxiDouble) {
            d = this.rsMaxiDouble;
        }
        if (d != this.rsValue.getDouble()) {
            this.rsValue.forceDouble(d);
            modif();
        }
    }

    public void cpt_SetMax(CValue value) {
        this.rsMaxi = value.getInt();
        this.rsMaxiDouble = value.getDouble();
        if (this.rsValue.getType() == 0) {
            int i = this.rsValue.getInt();
            if (i < this.rsMini) {
                i = this.rsMini;
            }
            if (i > this.rsMaxi) {
                i = this.rsMaxi;
            }
            if (i != this.rsValue.getInt()) {
                this.rsValue.forceInt(i);
                modif();
                return;
            }
            return;
        }
        double d = this.rsValue.getDouble();
        if (d < this.rsMiniDouble) {
            d = this.rsMiniDouble;
        }
        if (d > this.rsMaxiDouble) {
            d = this.rsMaxiDouble;
        }
        if (d != this.rsValue.getDouble()) {
            this.rsValue.forceDouble(d);
            modif();
        }
    }

    public void cpt_SetColor1(int rgb) {
        this.rsColor1 = rgb;
        display();
        this.roc.rcChanged = true;
    }

    public void cpt_SetColor2(int rgb) {
        this.rsColor2 = rgb;
        display();
        this.roc.rcChanged = true;
    }

    public CValue cpt_GetValue() {
        return this.rsValue;
    }

    public CValue cpt_GetMin() {
        CValue v = new CValue();
        if (this.rsValue.type == 0) {
            v.forceInt(this.rsMini);
        } else {
            v.forceDouble(this.rsMiniDouble);
        }
        return v;
    }

    public CValue cpt_GetMax() {
        CValue v = new CValue();
        if (this.rsValue.type == 0) {
            v.forceInt(this.rsMaxi);
        } else {
            v.forceDouble(this.rsMaxiDouble);
        }
        return v;
    }

    public int cpt_GetColor1() {
        return CServices.swapRGB(this.rsColor1);
    }

    public int cpt_GetColor2() {
        return CServices.swapRGB(this.rsColor2);
    }

    public CFontInfo getFont() {
        CDefCounters adCta = this.hoCommon.ocCounters;
        if (adCta.odDisplayType == 5) {
            short nFont = this.rsFont;
            if (nFont == -1) {
                nFont = adCta.odFont;
            }
            return this.hoAdRunHeader.rhApp.fontBank.getFontInfoFromHandle(nFont);
        }
        return null;
    }

    public void setFont(CFontInfo info, CRect pRc) {
        CDefCounters adCta = this.hoCommon.ocCounters;
        if (adCta.odDisplayType == 5) {
            this.rsFont = this.hoAdRunHeader.rhApp.fontBank.addFont(info);
            if (pRc != null) {
                int i = pRc.right - pRc.left;
                this.rsBoxCx = i;
                this.hoImgWidth = i;
                int i2 = pRc.bottom - pRc.top;
                this.rsBoxCy = i2;
                this.hoImgHeight = i2;
            }
            modif();
            this.roc.rcChanged = true;
        }
    }

    public int getFontColor() {
        return this.rsColor1;
    }

    public void setFontColor(int rgb) {
        this.rsColor1 = rgb;
        modif();
        this.roc.rcChanged = true;
    }

    @Override // Objects.CObject, Sprites.IDrawable
    public void spriteDraw(CSprite spr, CImageBank bank, int x, int y) throws Throwable {
        draw();
    }

    @Override // Objects.CObject, Sprites.IDrawable
    public CMask spriteGetMask() {
        return null;
    }

    @Override // Sprites.IDrawable
    public void spriteKill(CSprite spr) {
        spr.sprExtraInfo = null;
    }
}
