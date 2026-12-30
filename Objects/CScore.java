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

/* JADX INFO: loaded from: classes13.dex */
public class CScore extends CObject {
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
        int[] scores = this.hoAdRunHeader.rhApp.getScores();
        this.rsValue = new CValue(scores[this.rsPlayer - 1]);
        this.textSurface = new CTextSurface(this.hoAdRunHeader.rhApp, this.hoImgWidth, this.hoImgHeight);
    }

    @Override // Objects.CObject
    public void handle() {
        int[] scores = this.hoAdRunHeader.rhApp.getScores();
        if (this.rsPlayer > 0 && this.rsValue.getInt() != scores[this.rsPlayer - 1]) {
            this.rsValue.forceInt(scores[this.rsPlayer - 1]);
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
        int vInt;
        short nFont;
        this.hoImgHeight = 1;
        this.hoImgWidth = 1;
        if (this.hoCommon.ocCounters == null) {
        }
        CDefCounters adCta = this.hoCommon.ocCounters;
        if (this.rsValue.type == 0) {
            vInt = this.rsValue.getInt();
        } else {
            double d = this.rsValue.getDouble();
            vInt = (int) d;
        }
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
                short nFont2 = this.rsFont;
                if (nFont2 != -1) {
                    nFont = nFont2;
                } else {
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
        short nFont;
        if (this.hoCommon.ocCounters == null) {
        }
        CDefCounters adCta = this.hoCommon.ocCounters;
        int effect = this.ros.rsEffect;
        int effect2 = this.ros.rsEffectParam;
        int y = this.ros.rsEffectShader;
        int vInt = this.rsValue.getInt();
        String s = CServices.intToString(vInt, this.displayFlags);
        switch (adCta.odDisplayType) {
            case 1:
                int x = this.hoRect.left;
                int img = this.hoRect.top;
                int i = 0;
                int x2 = x;
                while (i < x) {
                    char c = s.charAt(i);
                    int img2 = 0;
                    if (c == '-') {
                        img2 = adCta.frames[10];
                    } else if (c == '.') {
                        img2 = adCta.frames[12];
                    } else if (c == '+') {
                        img2 = adCta.frames[11];
                    } else if (c == 'e' || c == 'E') {
                        img2 = adCta.frames[13];
                    } else if (c >= '0' && c <= '9') {
                        img2 = adCta.frames[c - '0'];
                    }
                    int effectShader = y;
                    int effectShader2 = img;
                    int y2 = img2;
                    int effectParam = effect2;
                    int effectParam2 = effect;
                    this.hoAdRunHeader.spriteGen.pasteSpriteEffect(y2, x2, effectShader2, 0, effectParam2, effectParam, effectShader);
                    effect = effectParam2;
                    effect2 = effectParam;
                    y = effectShader;
                    CImage ifo = this.hoAdRunHeader.rhApp.imageBank.getImageFromHandle(y2);
                    x2 += ifo.getWidth();
                    i++;
                    img = effectShader2;
                    break;
                }
                break;
            case 5:
                short nFont2 = this.rsFont;
                if (nFont2 != -1) {
                    nFont = nFont2;
                } else {
                    nFont = adCta.odFont;
                }
                CFont font = this.hoAdRunHeader.rhApp.fontBank.getFontFromHandle(nFont);
                short dtflags = (short) (CServices.DT_RIGHT | CServices.DT_VCENTER | CServices.DT_SINGLELINE);
                if (this.hoRect.bottom - this.hoRect.top != 0) {
                    this.textSurface.setText(s, dtflags, this.rsColor1, font.getFontInfo(), true);
                    this.textSurface.draw(this.hoRect.left, this.hoRect.top, y, effect, effect2);
                }
                break;
            default:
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
