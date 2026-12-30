package Objects;

import Banks.CFont;
import Banks.CImage;
import Banks.CImageBank;
import Expressions.CValue;
import OI.CDefCounters;
import OI.CObjectCommon;
import OpenGL.CTextSurface;
import RunLoop.CCreateObjectInfo;
import Services.CFontInfo;
import Services.CRect;
import Services.CServices;
import Sprites.CMask;
import Sprites.CSprite;
import Sprites.CSpriteGen;

/* JADX INFO: loaded from: classes13.dex */
public class CLives extends CObject {
    public int displayFlags;
    public int rsBoxCx;
    public int rsBoxCy;
    public int rsColor1;
    public short rsFont;
    public short rsPlayer;
    public CValue rsValue;
    public CTextSurface textSurface;

    @Override // Objects.CObject
    public void init(CObjectCommon ocPtr, CCreateObjectInfo cob) {
        this.rsFont = (short) -1;
        this.rsColor1 = 0;
        this.hoImgHeight = 1;
        this.hoImgWidth = 1;
        CDefCounters adCta = this.hoCommon.ocCounters;
        int i = adCta.odCx;
        this.rsBoxCx = i;
        this.hoImgWidth = i;
        int i2 = adCta.odCy;
        this.rsBoxCy = i2;
        this.hoImgHeight = i2;
        this.rsColor1 = adCta.ocColor1;
        this.rsPlayer = adCta.odPlayer;
        this.displayFlags = adCta.odDisplayFlags;
        this.rsValue = new CValue(this.hoAdRunHeader.rhApp.getLives()[this.rsPlayer - 1]);
        this.textSurface = new CTextSurface(this.hoAdRunHeader.rhApp, this.hoImgWidth, this.hoImgHeight);
    }

    @Override // Objects.CObject
    public void handle() {
        int[] lives = this.hoAdRunHeader.rhApp.getLives();
        if (this.rsPlayer > 0 && this.rsValue.getInt() != lives[this.rsPlayer - 1]) {
            this.rsValue.forceInt(lives[this.rsPlayer - 1]);
            this.roc.rcChanged = true;
        }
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
        this.hoImgHeight = 1;
        this.hoImgWidth = 1;
        if (this.hoCommon.ocCounters == null) {
        }
        CDefCounters adCta = this.hoCommon.ocCounters;
        int vInt = this.rsValue.getInt();
        String s = CServices.intToString(vInt, this.displayFlags);
        switch (adCta.odDisplayType) {
            case 1:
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
            case 4:
                if (vInt != 0) {
                    CImage ifo2 = this.hoAdRunHeader.rhApp.imageBank.getImageFromHandle(adCta.frames[0]);
                    if (ifo2 != null) {
                        int lg = ifo2.getWidth() * vInt;
                        if (lg <= this.rsBoxCx) {
                            this.hoImgWidth = (short) lg;
                            this.hoImgHeight = ifo2.getHeight();
                        } else {
                            this.hoImgWidth = this.rsBoxCx;
                            this.hoImgHeight = (((this.rsBoxCx / ifo2.getWidth()) + vInt) - 1) * ifo2.getHeight();
                        }
                        break;
                    }
                } else {
                    this.hoImgHeight = 1;
                    this.hoImgWidth = 1;
                    break;
                }
                break;
            case 5:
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
                this.textSurface.measureText(s, dtflags, font.getFontInfo(), rTemp, -1);
                int ht = rTemp.bottom - rTemp.top;
                rc.right = x2;
                if (ht != 0) {
                    short s2 = (short) (rTemp.right - rTemp.left);
                    this.hoImgWidth = s2;
                    this.hoImgXSpot = s2;
                    if (this.hoImgHeight < rc.bottom - rc.top) {
                        this.hoImgHeight = (short) (rc.bottom - rc.top);
                    }
                    this.hoImgYSpot = this.hoImgHeight;
                }
                break;
        }
    }

    @Override // Objects.CObject
    public void draw() {
        int img;
        if (this.hoCommon.ocCounters == null) {
        }
        CDefCounters adCta = this.hoCommon.ocCounters;
        int effect = this.ros.rsEffect;
        int effectParam = this.ros.rsEffectParam;
        int effectShader = this.ros.rsEffectShader;
        int vInt = this.rsValue.getInt();
        String s = CServices.intToString(vInt, this.displayFlags);
        switch (adCta.odDisplayType) {
            case 1:
                int x = this.hoRect.left;
                int y = this.hoRect.top;
                int x2 = x;
                for (int i = 0; i < x; i++) {
                    char c = s.charAt(i);
                    if (c == '-') {
                        int img2 = adCta.frames[10];
                        img = img2;
                    } else if (c == '.') {
                        int img3 = adCta.frames[12];
                        img = img3;
                    } else if (c == '+') {
                        int img4 = adCta.frames[11];
                        img = img4;
                    } else if (c == 'e' || c == 'E') {
                        int img5 = adCta.frames[13];
                        img = img5;
                    } else if (c >= '0' && c <= '9') {
                        int img6 = adCta.frames[c - '0'];
                        img = img6;
                    } else {
                        img = 0;
                    }
                    this.hoAdRunHeader.spriteGen.pasteSpriteEffect(img, x2, y, 0, effect, effectParam, effectShader);
                    CImage ifo = this.hoAdRunHeader.rhApp.imageBank.getImageFromHandle(img);
                    if (ifo != null) {
                        x2 += ifo.getWidth();
                    }
                    break;
                }
                break;
            case 4:
                if (vInt != 0) {
                    int y2 = 0;
                    CImage ifo2 = this.hoAdRunHeader.rhApp.imageBank.getImageFromHandle(adCta.frames[0]);
                    int x1 = this.hoRect.left;
                    int y1 = this.hoRect.top;
                    int x3 = this.hoRect.right;
                    int y3 = this.hoRect.bottom;
                    if (ifo2 != null) {
                        int y4 = y1;
                        while (y4 < y3 && vInt > 0) {
                            int x4 = x1;
                            while (x4 < x3 && vInt > 0) {
                                CSpriteGen cSpriteGen = this.hoAdRunHeader.spriteGen;
                                int i2 = y2;
                                int y5 = adCta.frames[i2];
                                cSpriteGen.pasteSpriteEffect(y5, x4, y4, 0, effect, effectParam, effectShader);
                                x4 += ifo2.getWidth();
                                vInt--;
                                y3 = y3;
                                y2 = i2;
                                x3 = x3;
                            }
                            int x5 = x3;
                            int x6 = ifo2.getHeight();
                            y4 += x6;
                            y3 = y3;
                            y2 = y2;
                            x3 = x5;
                        }
                        break;
                    }
                }
                break;
            case 5:
                short nFont = this.rsFont;
                if (nFont == -1) {
                    nFont = adCta.odFont;
                }
                CFont font = this.hoAdRunHeader.rhApp.fontBank.getFontFromHandle(nFont);
                short dtflags = (short) (CServices.DT_RIGHT | CServices.DT_VCENTER | CServices.DT_SINGLELINE);
                if (this.hoRect.bottom - this.hoRect.top != 0) {
                    this.textSurface.setText(s, dtflags, this.rsColor1, font.getFontInfo(), true);
                    this.textSurface.draw(this.hoRect.left, this.hoRect.top, effectShader, effect, effectParam);
                }
                break;
        }
    }

    @Override // Objects.CObject
    public CMask getCollisionMask(int flags) {
        return null;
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
    public void spriteDraw(CSprite spr, CImageBank bank, int x, int y) {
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
