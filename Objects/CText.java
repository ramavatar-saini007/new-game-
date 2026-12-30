package Objects;

import Banks.CFont;
import Banks.CImageBank;
import OI.CDefTexts;
import OI.CObjectCommon;
import OpenGL.CTextSurface;
import RunLoop.CCreateObjectInfo;
import Services.CFontInfo;
import Services.CRect;
import Services.CServices;
import Sprites.CMask;
import Sprites.CSprite;

/* JADX INFO: loaded from: classes13.dex */
public class CText extends CObject {
    public int deltaY;
    public int rsBoxCx;
    public int rsBoxCy;
    public short rsFlag;
    public short rsFont;
    public byte rsHidden;
    public int rsMaxi;
    public int rsMini;
    public String rsTextBuffer;
    private boolean rsTextChange;
    public int rsTextColor;
    public CTextSurface textSurface;

    @Override // Objects.CObject
    public void init(CObjectCommon ocPtr, CCreateObjectInfo cob) {
        this.rsFlag = (short) 0;
        CDefTexts txt = (CDefTexts) ocPtr.ocObject;
        this.hoImgWidth = txt.otCx;
        this.hoImgHeight = txt.otCy;
        this.textSurface = new CTextSurface(this.hoAdRunHeader.rhApp, this.hoImgWidth, this.hoImgHeight);
        this.rsBoxCx = txt.otCx;
        this.rsBoxCy = txt.otCy;
        this.rsMaxi = txt.otNumberOfText;
        this.rsTextColor = 0;
        if (txt.otTexts.length > 0) {
            this.rsTextColor = txt.otTexts[0].tsColor;
        }
        this.rsHidden = (byte) cob.cobFlags;
        this.rsTextBuffer = null;
        this.rsFont = (short) -1;
        this.rsMini = 0;
        if (txt.otTexts.length > 0) {
            this.rsTextBuffer = txt.otTexts[0].tsText;
            if (calcTextBounds(this.rsTextBuffer)) {
                this.hoImgWidth = this.rsBoxCx;
                this.hoImgHeight = this.rsBoxCy;
            }
        } else {
            this.rsTextBuffer = "";
        }
        this.rsTextChange = true;
        setTextXtras(0, 100, 100, 0, 0);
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
        if (this.rsTextChange) {
            this.textSurface.setDimension(this.hoImgWidth, this.hoImgHeight);
            if (calcTextBounds(this.rsTextBuffer)) {
                this.hoImgWidth = this.rsBoxCx;
                this.hoImgHeight = this.rsBoxCy;
            }
        }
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
        this.textSurface = null;
    }

    @Override // Objects.CObject
    public void getZoneInfos() {
        CDefTexts txt = (CDefTexts) this.hoCommon.ocObject;
        CRect rc = new CRect();
        rc.left = this.hoX - this.hoAdRunHeader.rhWindowX;
        rc.top = this.hoY - this.hoAdRunHeader.rhWindowY;
        rc.right = rc.left + this.rsBoxCx;
        rc.bottom = rc.top + this.rsBoxCy;
        this.hoImgWidth = (short) (rc.right - rc.left);
        this.hoImgHeight = (short) (rc.bottom - rc.top);
        this.hoImgXSpot = 0;
        this.hoImgYSpot = 0;
        if (this.rsMini >= 0) {
            String str = txt.otTexts[this.rsMini].tsText;
            return;
        }
        String s = this.rsTextBuffer;
        if (s == null) {
        }
    }

    @Override // Objects.CObject
    public void draw() {
        short nFont;
        String s;
        int effect = this.ros.rsEffect;
        int effectParam = this.ros.rsEffectParam;
        int effectShader = this.ros.rsEffectShader;
        CDefTexts txt = (CDefTexts) this.hoCommon.ocObject;
        short flags = txt.otTexts[0].tsFlags;
        short nFont2 = this.rsFont;
        if (nFont2 == -1 && txt.otTexts.length > 0) {
            nFont = txt.otTexts[0].tsFont;
        } else {
            nFont = nFont2;
        }
        CFont font = this.hoAdRunHeader.rhApp.fontBank.getFontFromHandle(nFont);
        if (this.rsMini >= 0) {
            s = txt.otTexts[this.rsMini].tsText;
        } else {
            String s2 = this.rsTextBuffer;
            if (s2 != null) {
                s = s2;
            } else {
                s = "";
            }
        }
        short dtflags = (short) ((CServices.DT_LEFT | CServices.DT_CENTER | CServices.DT_RIGHT | CServices.DT_TOP | CServices.DT_BOTTOM | CServices.DT_VCENTER | CServices.DT_SINGLELINE) & flags);
        this.textSurface.setDimension(this.hoImgWidth, this.hoImgHeight);
        if (this.textSurface.setText(s, dtflags, this.rsTextColor, font.getFontInfo(), true)) {
            int width = this.textSurface.getWidth();
            this.rsBoxCx = width;
            this.hoImgWidth = width;
            int height = this.textSurface.getHeight() + this.deltaY;
            this.rsBoxCy = height;
            this.hoImgHeight = height;
        }
        this.textSurface.draw(this.hoX - this.hoAdRunHeader.rhWindowX, (this.hoY - this.hoAdRunHeader.rhWindowY) + this.deltaY, effectShader, effect, effectParam);
    }

    @Override // Objects.CObject
    public CMask getCollisionMask(int flags) {
        return null;
    }

    public CFontInfo getFont() {
        short nFont = this.rsFont;
        if (nFont == -1) {
            CDefTexts txt = (CDefTexts) this.hoCommon.ocObject;
            nFont = txt.otTexts[0].tsFont;
        }
        return this.hoAdRunHeader.rhApp.fontBank.getFontInfoFromHandle(nFont);
    }

    public void setFont(CFontInfo info, CRect pRc) {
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
        this.rsTextChange = true;
    }

    public int getFontColor() {
        return this.rsTextColor;
    }

    public void setFontColor(int rgb) {
        this.rsTextColor = rgb;
        this.roc.rcChanged = true;
        modif();
    }

    public boolean txtChange(int num) {
        if (num < -1) {
            num = -1;
        }
        if (num >= this.rsMaxi) {
            num = this.rsMaxi - 1;
        }
        if (num == this.rsMini) {
            return false;
        }
        this.rsMini = num;
        if (num >= 0) {
            CDefTexts txt = (CDefTexts) this.hoCommon.ocObject;
            txtSetString(txt.otTexts[this.rsMini].tsText);
        }
        return (this.ros.rsFlags & 1) == 0;
    }

    public void txtSetString(String s) {
        this.rsTextBuffer = s;
        this.rsTextChange = true;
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

    private boolean calcTextBounds(String s) {
        if (s == null) {
            return false;
        }
        CDefTexts txt = (CDefTexts) this.hoCommon.ocObject;
        short flags = txt.otTexts[0].tsFlags;
        boolean bRet = false;
        short nFont = this.rsFont;
        if (nFont == -1 && txt.otTexts.length > 0) {
            nFont = txt.otTexts[0].tsFont;
        }
        CFont font = this.hoAdRunHeader.rhApp.fontBank.getFontFromHandle(nFont);
        short dtflags = (short) ((CServices.DT_LEFT | CServices.DT_CENTER | CServices.DT_RIGHT | CServices.DT_TOP | CServices.DT_BOTTOM | CServices.DT_VCENTER | CServices.DT_SINGLELINE) & flags);
        if (((CServices.DT_BOTTOM | CServices.DT_VCENTER) & flags) != 0) {
            return false;
        }
        CRect rect = new CRect();
        this.textSurface.measureText(s, dtflags, font.getFontInfo(), rect, this.rsBoxCx);
        if (this.rsBoxCy < rect.bottom - rect.top || this.rsBoxCx < rect.right - rect.left) {
            this.rsBoxCx = rect.right - rect.left;
            this.rsBoxCy = (rect.bottom - rect.top) + this.deltaY;
            bRet = true;
        }
        this.rsTextChange = false;
        return bRet;
    }

    public void setTextXtras(int angle, int scaleX, int scaleY, int spX, int spY) {
        if (this.textSurface != null) {
            this.textSurface.setAngle(angle);
            this.textSurface.setScaleX(scaleX);
            this.textSurface.setScaleY(scaleY);
            this.textSurface.setHotSpot(spX, spY);
        }
    }

    public void setTextShadowXtras(boolean enabled, float radius, float dx, float dy, int color) {
        if (this.textSurface != null) {
            this.textSurface.enableShadow(enabled);
            this.textSurface.setShadowValues(radius, dx, dy, color);
            this.rsTextChange = true;
        }
    }
}
