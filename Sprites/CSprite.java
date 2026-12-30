package Sprites;

import Banks.CImage;
import Banks.CImageBank;
import Objects.CObject;
import OpenGL.GLRenderer;
import Runtime.MMFRuntime;
import Services.CRect;

/* JADX INFO: loaded from: classes13.dex */
public class CSprite {
    public static final int EFFECTFLAG_ANTIALIAS = 536870912;
    public static final int EFFECTFLAG_TRANSPARENT = 268435456;
    public static final int EFFECT_SEMITRANSP = 1;
    public static final int SF_ANTIALIASING = 536870912;
    public static final int SF_BACKGROUND = 524288;
    public static final int SF_COLBOX = 256;
    public static final int SF_DISABLED = 2048;
    public static final int SF_FADE = 32768;
    public static final int SF_FILLBACK = 1024;
    public static final int SF_HIDDEN = 128;
    public static final int SF_INACTIF = 8;
    public static final int SF_NOHOTSPOT = 4194304;
    public static final int SF_NOSAVE = 512;
    public static final int SF_OBSTACLE = 65536;
    public static final int SF_OWNERCOLMASK = 8388608;
    public static final int SF_OWNERDRAW = 8192;
    public static final int SF_OWNERSAVE = 16384;
    public static final int SF_PLATFORM = 131072;
    public static final int SF_PRIVATE = 4;
    public static final int SF_RAMBO = 1;
    public static final int SF_REAF = 64;
    public static final int SF_REAFINT = 4096;
    public static final int SF_ROTATE_ANTIA = 2097152;
    public static final int SF_SCALE_RESAMPLE = 1048576;
    public static final int SF_TOHIDE = 16;
    public static final int SF_TOKILL = 32;
    public static final int SF_UPDATECOLLIST = 268435456;
    CImageBank bank;
    public CSprite objNext;
    public CSprite objPrev;
    public float sprAngle;
    public int sprEffect;
    public int sprEffectParam;
    public int sprEffectShader;
    public CObject sprExtraInfo;
    public int sprFlags;
    public int sprImg;
    public int sprImgNew;
    public short sprLayer;
    public IDrawable sprRout;
    public float sprScaleX;
    public float sprScaleY;
    public int sprX;
    public int sprX1;
    public int sprX1new;
    public int sprX2;
    public int sprX2new;
    public int sprXnew;
    public int sprY;
    public int sprY1;
    public int sprY1new;
    public int sprY2;
    public int sprY2new;
    public int sprYnew;
    public int sprZOrder;

    public CSprite() {
        this.objPrev = null;
        this.objNext = null;
    }

    public CSprite(CImageBank b) {
        this.objPrev = null;
        this.objNext = null;
        this.bank = b;
        this.sprEffectShader = -1;
    }

    public int getSpriteLayer() {
        return this.sprLayer / 2;
    }

    public int getSpriteFlags() {
        return this.sprFlags;
    }

    public int setSpriteFlags(int dwNewFlags) {
        int dwOldFlags = this.sprFlags;
        this.sprFlags = dwNewFlags;
        return dwOldFlags;
    }

    public int setSpriteColFlag(int colMode) {
        int om = this.sprFlags & 1;
        this.sprFlags = (this.sprFlags & (-2)) | colMode;
        return om;
    }

    public void killSpriteZone() {
    }

    public float getSpriteScaleX() {
        return this.sprScaleX;
    }

    public float getSpriteScaleY() {
        return this.sprScaleY;
    }

    public boolean getSpriteScaleResample() {
        return (this.sprFlags & 1048576) != 0;
    }

    public float getSpriteAngle() {
        return this.sprAngle;
    }

    public boolean getSpriteAngleAntiA() {
        return (this.sprFlags & 2097152) != 0;
    }

    public CRect getSpriteRect() {
        CRect prc = new CRect();
        prc.left = this.sprX1new;
        prc.right = this.sprX2new;
        prc.top = this.sprY1new;
        prc.bottom = this.sprY2new;
        return prc;
    }

    public void updateBoundingBox() {
        int nhsx;
        int nhsy;
        int nx2;
        int ny4;
        int ny2;
        int nx4;
        CImage ptei = this.bank.getImageFromHandle(this.sprImgNew);
        if (ptei == null) {
            this.sprX1new = this.sprXnew;
            this.sprX2new = this.sprXnew + 1;
            this.sprY1new = this.sprYnew;
            this.sprY2new = this.sprYnew + 1;
            return;
        }
        int cx = ptei.getWidth();
        int cy = ptei.getHeight();
        int hsx = 0;
        int hsy = 0;
        if ((this.sprFlags & 4194304) == 0) {
            hsy = ptei.getYSpot();
            hsx = ptei.getXSpot();
        }
        if (this.sprAngle != 0.0f) {
            if (this.sprScaleX != 1.0f) {
                hsx = (int) (hsx * this.sprScaleX);
                cx = (int) (cx * this.sprScaleX);
            }
            if (this.sprScaleY != 1.0f) {
                hsy = (int) (hsy * this.sprScaleY);
                cy = (int) (cy * this.sprScaleY);
            }
            int cx2 = cx - 1;
            int cy2 = cy - 1;
            if (this.sprAngle == 90.0f) {
                nx2 = cy2;
                ny4 = -cx2;
                ny2 = 0;
                nx4 = 0;
                nhsx = hsy;
                nhsy = -hsx;
            } else if (this.sprAngle == 180.0f) {
                nx2 = 0;
                ny4 = 0;
                ny2 = -cy2;
                nx4 = -cx2;
                nhsx = -hsx;
                nhsy = -hsy;
            } else if (this.sprAngle == 270.0f) {
                nx2 = -cy2;
                ny4 = cx2;
                ny2 = 0;
                nx4 = 0;
                nhsx = -hsy;
                nhsy = hsx;
            } else {
                double alpha = (((double) this.sprAngle) * 3.141592653589793d) / 180.0d;
                float cosa = (float) Math.cos(alpha);
                float sina = (float) Math.sin(alpha);
                nhsx = (int) ((hsx * cosa) + (hsy * sina));
                nhsy = (int) ((hsy * cosa) - (hsx * sina));
                int nx3 = (int) (cy2 * sina);
                int ny5 = -((int) (cx2 * sina));
                int ny3 = (int) (cy2 * cosa);
                int i = (int) (cx2 * cosa);
                nx2 = nx3;
                ny4 = ny5;
                ny2 = ny3;
                nx4 = i;
            }
            int nx5 = nx2 + nx4;
            int ny6 = ny2 + ny4;
            int nx1 = this.sprXnew - nhsx;
            int ny1 = this.sprYnew - nhsy;
            int nx6 = nx2 + (this.sprXnew - nhsx);
            int ny7 = ny2 + (this.sprYnew - nhsy);
            int nx7 = nx5 + (this.sprXnew - nhsx);
            int ny8 = ny6 + (this.sprYnew - nhsy);
            int nx8 = nx4 + (this.sprXnew - nhsx);
            int ny9 = ny4 + (this.sprYnew - nhsy);
            this.sprX1new = Math.min(nx1, nx6);
            this.sprX1new = Math.min(this.sprX1new, nx7);
            this.sprX1new = Math.min(this.sprX1new, nx8);
            this.sprX2new = Math.max(nx1, nx6);
            this.sprX2new = Math.max(this.sprX2new, nx7);
            this.sprX2new = Math.max(this.sprX2new, nx8);
            this.sprX2new++;
            this.sprY1new = Math.min(ny1, ny7);
            this.sprY1new = Math.min(this.sprY1new, ny8);
            this.sprY1new = Math.min(this.sprY1new, ny9);
            this.sprY2new = Math.max(ny1, ny7);
            this.sprY2new = Math.max(this.sprY2new, ny8);
            this.sprY2new = Math.max(this.sprY2new, ny9);
            this.sprY2new++;
            return;
        }
        if (this.sprScaleX == 1.0f) {
            this.sprX1new = this.sprXnew - hsx;
            this.sprX2new = this.sprX1new + cx;
        } else {
            this.sprX1new = this.sprXnew - ((int) (hsx * this.sprScaleX));
            this.sprX2new = this.sprX1new + ((int) (cx * this.sprScaleX));
        }
        if (this.sprScaleY == 1.0f) {
            this.sprY1new = this.sprYnew - hsy;
            this.sprY2new = this.sprY1new + cy;
        } else {
            this.sprY1new = this.sprYnew - ((int) (hsy * this.sprScaleY));
            this.sprY2new = this.sprY1new + ((int) (cy * this.sprScaleY));
        }
    }

    public void calcBoundingBox(int newImg, int newX, int newY, float newAngle, float newScaleX, float newScaleY, CRect prc) {
        int nhsx;
        int nhsy;
        int nx4;
        int nx2;
        int ny4;
        int ny2;
        prc.bottom = 0;
        prc.right = 0;
        prc.top = 0;
        prc.left = 0;
        CImage ptei = this.bank.getImageFromHandle(newImg);
        if (ptei == null) {
            return;
        }
        int cx = ptei.getWidth();
        int cy = ptei.getHeight();
        int hsx = 0;
        int hsy = 0;
        if ((this.sprFlags & 4194304) == 0) {
            hsy = ptei.getYSpot();
            hsx = ptei.getXSpot();
        }
        if (newAngle != 0.0f) {
            if (newScaleX != 1.0f) {
                hsx = (int) (hsx * newScaleX);
                cx = (int) (cx * newScaleX);
            }
            if (newScaleY != 1.0f) {
                hsy = (int) (hsy * newScaleY);
                cy = (int) (cy * newScaleY);
            }
            int cx2 = cx - 1;
            int cy2 = cy - 1;
            if (newAngle == 90.0f) {
                nx2 = cy2;
                ny4 = -cx2;
                ny2 = 0;
                nx4 = 0;
                nhsx = hsy;
                nhsy = -hsx;
            } else if (newAngle == 180.0f) {
                nx2 = 0;
                ny4 = 0;
                ny2 = -cy2;
                nx4 = -cx2;
                nhsx = -hsx;
                nhsy = -hsy;
            } else if (newAngle == 270.0f) {
                nx2 = -cy2;
                ny4 = cx2;
                ny2 = 0;
                nx4 = 0;
                nhsx = -hsy;
                nhsy = hsx;
            } else {
                double alpha = (((double) newAngle) * 3.141592653589793d) / 180.0d;
                float cosa = (float) Math.cos(alpha);
                float sina = (float) Math.sin(alpha);
                nhsx = (int) ((hsx * cosa) + (hsy * sina));
                nhsy = (int) ((hsy * cosa) - (hsx * sina));
                int nx3 = (int) (cy2 * sina);
                int ny5 = -((int) (cx2 * sina));
                int ny3 = (int) (cy2 * cosa);
                nx4 = (int) (cx2 * cosa);
                nx2 = nx3;
                ny4 = ny5;
                ny2 = ny3;
            }
            int nx5 = nx2 + nx4;
            int ny6 = ny2 + ny4;
            int nx6 = newX - nhsx;
            int ny1 = newY - nhsy;
            int nx7 = nx2 + (newX - nhsx);
            int ny7 = ny2 + (newY - nhsy);
            int nx8 = nx5 + (newX - nhsx);
            int nx9 = newY - nhsy;
            int ny8 = ny6 + nx9;
            int nx10 = nx4 + (newX - nhsx);
            int ny9 = ny4 + (newY - nhsy);
            prc.left = Math.min(nx6, nx7);
            prc.left = Math.min(prc.left, nx8);
            prc.left = Math.min(prc.left, nx10);
            prc.right = Math.max(nx6, nx7);
            prc.right = Math.max(prc.right, nx8);
            prc.right = Math.max(prc.right, nx10);
            prc.right++;
            prc.top = Math.min(ny1, ny7);
            prc.top = Math.min(prc.top, ny8);
            prc.top = Math.min(prc.top, ny9);
            prc.bottom = Math.max(ny1, ny7);
            prc.bottom = Math.max(prc.bottom, ny8);
            prc.bottom = Math.max(prc.bottom, ny9);
            prc.bottom++;
            return;
        }
        if (newScaleX == 1.0f) {
            prc.left = newX - hsx;
            prc.right = prc.left + cx;
        } else {
            prc.left = newX - ((int) (hsx * newScaleX));
            prc.right = prc.left + ((int) (cx * newScaleX));
        }
        if (newScaleY == 1.0f) {
            prc.top = newY - hsy;
            prc.bottom = prc.top + cy;
        } else {
            prc.top = newY - ((int) (hsy * newScaleY));
            prc.bottom = prc.top + ((int) (cy * newScaleY));
        }
    }

    public void draw() {
        CImage ci;
        int bHotSpot;
        if (this.sprX2 < 0 || this.sprY2 < 0 || this.sprY1 > GLRenderer.limitY || this.sprX1 > GLRenderer.limitX || (ci = this.bank.getImageFromHandle(this.sprImg)) == null) {
            return;
        }
        synchronized (ci) {
            synchronized (GLRenderer.m_Lock) {
                if ((this.sprFlags & 4194304) != 0) {
                    bHotSpot = 0;
                } else {
                    bHotSpot = 1;
                }
                GLRenderer.inst.renderScaledRotatedImage2(ci, (MMFRuntime.inst.app.hdr2Options & 4096) != 0, this.sprAngle, this.sprScaleX, this.sprScaleY, bHotSpot, this.sprX, this.sprY, this.sprEffectShader, this.sprEffect, this.sprEffectParam);
            }
        }
    }
}
