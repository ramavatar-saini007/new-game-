package Sprites;

import Application.CRunApp;
import Application.CRunFrame;
import Banks.CImage;
import Banks.CImageBank;
import Banks.CImageInfo;
import Frame.CLayer;
import Objects.CObject;
import OpenGL.GLRenderer;
import Runtime.MMFRuntime;
import Services.CRect;
import android.graphics.Rect;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public class CSpriteGen {
    public static final int AS_ACTIVATE = 2;
    public static final int AS_DEACTIVATE = 0;
    public static final int AS_DISABLE = 8;
    public static final int AS_ENABLE = 4;
    public static final int AS_REDRAW = 1;
    public static final int AS_REDRAW_RECT = 32;
    public static final short CM_BITMAP = 1;
    public static final short CM_BOX = 0;
    public static final int EFFECTFLAG_ANTIALIAS = 536870912;
    public static final int EFFECTFLAG_TRANSPARENT = 268435456;
    public static final int EFFECT_MASK = 65535;
    public static final int EFFECT_NONE = 0;
    public static final int EFFECT_SEMITRANSP = 1;
    public static final int GS_BACKGROUND = 1;
    public static final int GS_SAMELAYER = 2;
    public static final short LAYER_ALL = -1;
    public static final short PSCF_CURRENTSURFACE = 1;
    public static final short PSCF_TEMPSURFACE = 2;
    public static final int PSF_HOTSPOT = 1;
    public static final int PSF_NOTRANSP = 2;
    public static final int SCF_BACKGROUND = 8;
    public static final int SCF_EVENNOCOL = 4;
    public static final int SCF_OBSTACLE = 1;
    public static final int SCF_PLATFORM = 2;
    CRunApp app;
    CImageBank bank;
    public short colMode;
    Rect dstRect;
    public CSprite firstSprite;
    CRunFrame frame;
    public CSprite lastSprite;
    Rect srcRect;

    public CSpriteGen() {
    }

    public CSpriteGen(CImageBank b, CRunApp a, CRunFrame f) {
        this.firstSprite = null;
        this.lastSprite = null;
        this.bank = b;
        this.frame = f;
        this.app = a;
        this.srcRect = new Rect();
        this.dstRect = new Rect();
    }

    public void spriteClear() {
        CSprite ptSprNext;
        CSprite ptSpr = this.firstSprite;
        while (ptSpr != null) {
            if ((ptSpr.sprFlags & 16) != 0) {
                ptSpr.killSpriteZone();
                ptSpr.sprFlags &= -17;
                ptSpr.sprFlags |= 128;
            }
            if ((ptSpr.sprFlags & 32) != 0) {
                ptSprNext = ptSpr.objNext;
                killSprite(ptSpr, false);
            } else {
                ptSprNext = ptSpr.objNext;
            }
            ptSpr = ptSprNext;
        }
    }

    public CSprite addSprite(int xSpr, int ySpr, int iSpr, short wLayer, int nZOrder, int backSpr, int sFlags, CObject extraInfo) {
        CSprite ptSpr = winAllocSprite();
        ptSpr.bank = this.bank;
        ptSpr.sprFlags = sFlags | 64;
        ptSpr.sprFlags &= -28705;
        ptSpr.sprLayer = (short) (wLayer * 2);
        if ((524288 & sFlags) == 0) {
            ptSpr.sprLayer = (short) (ptSpr.sprLayer + 1);
        }
        ptSpr.sprZOrder = nZOrder;
        ptSpr.sprXnew = xSpr;
        ptSpr.sprX = xSpr;
        ptSpr.sprYnew = ySpr;
        ptSpr.sprY = ySpr;
        ptSpr.sprImgNew = iSpr;
        ptSpr.sprImg = iSpr;
        ptSpr.sprExtraInfo = extraInfo;
        ptSpr.sprEffect |= 268435456;
        ptSpr.sprEffectParam = 0;
        ptSpr.sprEffectShader = -1;
        ptSpr.sprScaleY = 1.0f;
        ptSpr.sprScaleX = 1.0f;
        ptSpr.sprAngle = 0.0f;
        ptSpr.updateBoundingBox();
        ptSpr.sprX1 = ptSpr.sprX1new;
        ptSpr.sprY1 = ptSpr.sprY1new;
        ptSpr.sprX2 = ptSpr.sprX2new;
        ptSpr.sprY2 = ptSpr.sprY2new;
        sortLastSprite(ptSpr);
        return ptSpr;
    }

    public CSprite addOwnerDrawSprite(int x1, int y1, int x2, int y2, short wLayer, int nZOrder, int backSpr, int sFlags, CObject extraInfo, IDrawable sprProc) {
        CSprite ptSpr = winAllocSprite();
        ptSpr.sprXnew = x1;
        ptSpr.sprX = x1;
        ptSpr.sprYnew = y1;
        ptSpr.sprY = y1;
        ptSpr.sprX1 = x1;
        ptSpr.sprX1new = x1;
        ptSpr.sprY1 = y1;
        ptSpr.sprY1new = y1;
        ptSpr.sprX2 = x2;
        ptSpr.sprX2new = x2;
        ptSpr.sprY2 = y2;
        ptSpr.sprY2new = y2;
        ptSpr.sprLayer = (short) (wLayer * 2);
        if ((524288 & sFlags) == 0) {
            ptSpr.sprLayer = (short) (ptSpr.sprLayer + 1);
        }
        ptSpr.sprZOrder = nZOrder;
        ptSpr.sprExtraInfo = extraInfo;
        ptSpr.sprRout = sprProc;
        ptSpr.sprFlags = sFlags | 64 | 8192;
        ptSpr.sprFlags &= -4129;
        if (extraInfo != null && extraInfo.ros != null) {
            ptSpr.sprEffect = extraInfo.ros.rsEffect;
            ptSpr.sprEffectParam = extraInfo.ros.rsEffectParam;
            ptSpr.sprEffectShader = extraInfo.ros.rsEffectShader;
        } else {
            ptSpr.sprEffect |= 268435456;
            ptSpr.sprEffectParam = 0;
            ptSpr.sprEffectShader = -1;
        }
        ptSpr.sprScaleY = 1.0f;
        ptSpr.sprScaleX = 1.0f;
        ptSpr.sprAngle = 0.0f;
        sortLastSprite(ptSpr);
        return ptSpr;
    }

    public void modifSprite(CSprite ptSpr, int xSpr, int ySpr, int iSpr) {
        if ((ptSpr != null && ptSpr.sprXnew != xSpr) || ptSpr.sprYnew != ySpr || ptSpr.sprImgNew != iSpr) {
            ptSpr.sprXnew = xSpr;
            ptSpr.sprYnew = ySpr;
            ptSpr.sprImgNew = iSpr;
            ptSpr.updateBoundingBox();
            ptSpr.sprFlags |= 64;
        }
    }

    public void modifSpriteEx(CSprite ptSpr, int xSpr, int ySpr, int iSpr, float fScaleX, float fScaleY, boolean bResample, float nAngle, boolean bAntiA) {
        if (ptSpr == null) {
            return;
        }
        boolean bOldResample = (ptSpr.sprFlags & 1048576) != 0;
        boolean bOldAntiA = (ptSpr.sprFlags & 2097152) != 0;
        float nAngle2 = nAngle % 360.0f;
        if (nAngle2 < 0.0f) {
            nAngle2 += 360.0f;
        }
        if (ptSpr.sprXnew != xSpr || ptSpr.sprYnew != ySpr || ptSpr.sprImgNew != iSpr || ptSpr.sprScaleX != fScaleX || ptSpr.sprScaleY != fScaleY || ptSpr.sprAngle != nAngle2 || bResample != bOldResample || bOldAntiA != bAntiA) {
            ptSpr.sprXnew = xSpr;
            ptSpr.sprYnew = ySpr;
            ptSpr.sprImgNew = iSpr;
            ptSpr.sprScaleX = fScaleX;
            if (ptSpr.sprScaleX < 0.0f) {
                ptSpr.sprScaleX = 0.0f;
            }
            ptSpr.sprScaleY = fScaleY;
            if (ptSpr.sprScaleY < 0.0f) {
                ptSpr.sprScaleY = 0.0f;
            }
            ptSpr.sprAngle = nAngle2;
            ptSpr.sprFlags &= -3145729;
            if (bResample) {
                ptSpr.sprFlags = 1048576 | ptSpr.sprFlags;
            }
            if (bAntiA) {
                ptSpr.sprFlags |= 2097152;
            }
            ptSpr.updateBoundingBox();
            ptSpr.sprFlags |= 64;
        }
    }

    public void modifSpriteEffect(CSprite ptSpr, int effect, int effectParam, int effectShader) {
        if (ptSpr != null) {
            ptSpr.sprEffect = effect;
            ptSpr.sprEffectParam = effectParam;
            ptSpr.sprEffectShader = effectShader;
            ptSpr.sprFlags |= 64;
            if ((ptSpr.sprEffect & 65535) == 1) {
                if (ptSpr.sprEffectParam == 128) {
                    ptSpr.sprFlags |= 2048;
                } else if ((ptSpr.sprFlags & 2048) == 2048) {
                    ptSpr.sprFlags &= -2049;
                }
            }
            if ((ptSpr.sprEffect & 65535) == 4096) {
                if (((ptSpr.sprEffectParam & ViewCompat.MEASURED_STATE_MASK) >> 24) == 0) {
                    ptSpr.sprFlags |= 2048;
                } else if ((ptSpr.sprFlags & 2048) == 2048) {
                    ptSpr.sprFlags &= -2049;
                }
            }
        }
    }

    public void modifOwnerDrawSprite(CSprite ptSprModif, int x1, int y1, int x2, int y2) {
        if (ptSprModif != null) {
            ptSprModif.sprX1new = x1;
            ptSprModif.sprY1new = y1;
            ptSprModif.sprX2new = x2;
            ptSprModif.sprY2new = y2;
            ptSprModif.sprFlags |= 64;
        }
    }

    public void setSpriteLayer(CSprite ptSpr, int nLayer) {
        CSprite pSprPrev;
        CSprite pSprNext;
        if (ptSpr == null) {
            return;
        }
        int nNewLayer = nLayer * 2;
        if ((ptSpr.sprFlags & 524288) == 0) {
            nNewLayer++;
        }
        if (ptSpr.sprLayer != ((short) nNewLayer)) {
            int nOldLayer = ptSpr.sprLayer;
            ptSpr.sprLayer = (short) nNewLayer;
            if (nOldLayer < nNewLayer) {
                if (this.lastSprite != null) {
                    while (ptSpr != this.lastSprite && (pSprNext = ptSpr.objNext) != null && pSprNext.sprLayer <= ((short) nNewLayer)) {
                        int nzo1 = ptSpr.sprZOrder;
                        int nzo2 = pSprNext.sprZOrder;
                        swapSprites(ptSpr, pSprNext);
                        ptSpr.sprZOrder = nzo1;
                        pSprNext.sprZOrder = nzo2;
                    }
                }
            } else if (this.firstSprite != null) {
                while (ptSpr != this.firstSprite && (pSprPrev = ptSpr.objPrev) != null && pSprPrev.sprLayer > ((short) nNewLayer)) {
                    int nzo3 = ptSpr.sprZOrder;
                    int nzo4 = pSprPrev.sprZOrder;
                    swapSprites(pSprPrev, ptSpr);
                    ptSpr.sprZOrder = nzo3;
                    pSprPrev.sprZOrder = nzo4;
                }
            }
            CSprite pSprPrev2 = ptSpr.objPrev;
            if (pSprPrev2 == null || pSprPrev2.sprLayer != ptSpr.sprLayer) {
                ptSpr.sprZOrder = 1;
            } else {
                ptSpr.sprZOrder = pSprPrev2.sprZOrder + 1;
            }
        }
        int nOldLayer2 = ptSpr.sprFlags;
        ptSpr.sprFlags = nOldLayer2 | 64;
        if ((ptSpr.sprFlags & 128) == 0) {
            activeSprite(ptSpr, 1, null);
        }
    }

    public void setSpriteScale(CSprite ptSpr, float fScaleX, float fScaleY, boolean bResample) {
        if (ptSpr != null) {
            if (fScaleX < 0.0f) {
                fScaleX = 0.0f;
            }
            if (fScaleY < 0.0f) {
                fScaleY = 0.0f;
            }
            boolean bOldResample = (ptSpr.sprFlags & 1048576) != 0;
            if (ptSpr.sprScaleX != fScaleX || ptSpr.sprScaleY != fScaleY || bResample != bOldResample) {
                ptSpr.sprScaleX = fScaleX;
                ptSpr.sprScaleY = fScaleY;
                ptSpr.sprFlags |= 64;
                ptSpr.sprFlags &= -1048577;
                if (bResample) {
                    ptSpr.sprFlags = 1048576 | ptSpr.sprFlags;
                }
                ptSpr.updateBoundingBox();
            }
        }
    }

    public void setSpriteAngle(CSprite ptSpr, float nAngle, boolean bAntiA) {
        if (ptSpr != null) {
            boolean bOldAntiA = (ptSpr.sprFlags & 2097152) != 0;
            float nAngle2 = nAngle % 360.0f;
            if (nAngle2 < 0.0f) {
                nAngle2 += 360.0f;
            }
            if (ptSpr.sprAngle != nAngle2 || bOldAntiA != bAntiA) {
                ptSpr.sprAngle = nAngle2;
                ptSpr.sprFlags &= -2097153;
                if (bAntiA) {
                    ptSpr.sprFlags = 2097152 | ptSpr.sprFlags;
                }
                ptSpr.sprFlags |= 64;
                ptSpr.updateBoundingBox();
            }
        }
    }

    public void sortLastSprite(CSprite ptSprOrg) {
        short wLayer = ptSprOrg.sprLayer;
        CSprite ptSpr1 = ptSprOrg.objPrev;
        while (ptSpr1 != null && wLayer < ptSpr1.sprLayer) {
            CSprite ptSprPrev = ptSpr1.objPrev;
            if (ptSprPrev == null) {
                this.firstSprite = ptSprOrg;
            } else {
                ptSprPrev.objNext = ptSprOrg;
            }
            CSprite ptSprNext = ptSprOrg.objNext;
            if (ptSprNext == null) {
                this.lastSprite = ptSpr1;
            } else {
                ptSprNext.objPrev = ptSpr1;
            }
            ptSprOrg.objPrev = ptSpr1.objPrev;
            ptSpr1.objPrev = ptSprOrg;
            ptSpr1.objNext = ptSprOrg.objNext;
            ptSprOrg.objNext = ptSpr1;
            ptSpr1 = ptSprOrg.objPrev;
        }
        if (ptSpr1 != null && wLayer == ptSpr1.sprLayer) {
            int nZOrder = ptSprOrg.sprZOrder;
            while (ptSpr1 != null && wLayer == ptSpr1.sprLayer && nZOrder < ptSpr1.sprZOrder) {
                CSprite ptSprPrev2 = ptSpr1.objPrev;
                if (ptSprPrev2 == null) {
                    this.firstSprite = ptSprOrg;
                } else {
                    ptSprPrev2.objNext = ptSprOrg;
                }
                CSprite ptSprNext2 = ptSprOrg.objNext;
                if (ptSprNext2 == null) {
                    this.lastSprite = ptSpr1;
                } else {
                    ptSprNext2.objPrev = ptSpr1;
                }
                ptSprOrg.objPrev = ptSpr1.objPrev;
                ptSpr1.objPrev = ptSprOrg;
                ptSpr1.objNext = ptSprOrg.objNext;
                ptSprOrg.objNext = ptSpr1;
                ptSpr1 = ptSprOrg.objPrev;
            }
        }
    }

    public void swapSprites(CSprite sp1, CSprite sp2) {
        if (sp1 == sp2) {
            return;
        }
        CSprite pPrev1 = sp1.objPrev;
        CSprite pNext1 = sp1.objNext;
        CSprite pPrev2 = sp2.objPrev;
        CSprite pNext2 = sp2.objNext;
        int nZOrder = sp1.sprZOrder;
        sp1.sprZOrder = sp2.sprZOrder;
        sp2.sprZOrder = nZOrder;
        if (pNext1 == sp2) {
            if (pPrev1 != null) {
                pPrev1.objNext = sp2;
            }
            sp2.objPrev = pPrev1;
            sp2.objNext = sp1;
            sp1.objPrev = sp2;
            sp1.objNext = pNext2;
            if (pNext2 != null) {
                pNext2.objPrev = sp1;
            }
            if (pPrev1 == null) {
                this.firstSprite = sp2;
            }
            if (pNext2 == null) {
                this.lastSprite = sp1;
                return;
            }
            return;
        }
        if (pNext2 == sp1) {
            if (pPrev2 != null) {
                pPrev2.objNext = sp1;
            }
            sp1.objPrev = pPrev2;
            sp1.objNext = sp2;
            sp2.objPrev = sp1;
            sp2.objNext = pNext1;
            if (pNext1 != null) {
                pNext1.objPrev = sp2;
            }
            if (pPrev2 == null) {
                this.firstSprite = sp1;
            }
            if (pNext1 == null) {
                this.lastSprite = sp2;
                return;
            }
            return;
        }
        if (pPrev1 != null) {
            pPrev1.objNext = sp2;
        }
        if (pNext1 != null) {
            pNext1.objPrev = sp2;
        }
        sp1.objPrev = pPrev2;
        sp1.objNext = pNext2;
        if (pPrev2 != null) {
            pPrev2.objNext = sp1;
        }
        if (pNext2 != null) {
            pNext2.objPrev = sp1;
        }
        sp2.objPrev = pPrev1;
        sp2.objNext = pNext1;
        if (pPrev1 == null) {
            this.firstSprite = sp2;
        }
        if (pPrev2 == null) {
            this.firstSprite = sp1;
        }
        if (pNext1 == null) {
            this.lastSprite = sp2;
        }
        if (pNext2 == null) {
            this.lastSprite = sp1;
        }
    }

    public void moveSpriteToFront(CSprite pSpr) {
        CSprite pSprNext;
        if (this.lastSprite != null) {
            int nLayer = pSpr.sprLayer;
            while (pSpr != this.lastSprite && (pSprNext = pSpr.objNext) != null && pSprNext.sprLayer <= nLayer) {
                swapSprites(pSpr, pSprNext);
            }
            if ((pSpr.sprFlags & 128) == 0) {
                activeSprite(pSpr, 1, null);
            }
        }
    }

    public void moveSpriteToBack(CSprite pSpr) {
        CSprite pSprPrev;
        if (this.lastSprite != null) {
            int nLayer = pSpr.sprLayer;
            while (pSpr != this.firstSprite && (pSprPrev = pSpr.objPrev) != null && pSprPrev.sprLayer >= nLayer) {
                swapSprites(pSprPrev, pSpr);
            }
            if ((pSpr.sprFlags & 128) == 0) {
                activeSprite(pSpr, 1, null);
            }
        }
    }

    public void moveSpriteBefore(CSprite pSprToMove, CSprite pSprDest) {
        CSprite pPrevSpr;
        if (pSprToMove.sprLayer == pSprDest.sprLayer) {
            CSprite pSpr = pSprToMove.objPrev;
            while (pSpr != null && pSpr != pSprDest) {
                pSpr = pSpr.objPrev;
            }
            if (pSpr != null) {
                do {
                    pPrevSpr = pSprToMove.objPrev;
                    if (pPrevSpr == null) {
                        break;
                    } else {
                        swapSprites(pSprToMove, pPrevSpr);
                    }
                } while (pPrevSpr != pSprDest);
                if ((pSprToMove.sprFlags & 128) == 0) {
                    activeSprite(pSprToMove, 1, null);
                }
            }
        }
    }

    public void moveSpriteAfter(CSprite pSprToMove, CSprite pSprDest) {
        CSprite pNextSpr;
        if (pSprToMove.sprLayer == pSprDest.sprLayer) {
            CSprite pSpr = pSprToMove.objNext;
            while (pSpr != null && pSpr != pSprDest) {
                pSpr = pSpr.objNext;
            }
            if (pSpr != null) {
                do {
                    pNextSpr = pSprToMove.objNext;
                    if (pNextSpr == null) {
                        break;
                    } else {
                        swapSprites(pSprToMove, pNextSpr);
                    }
                } while (pNextSpr != pSprDest);
                if ((pSprToMove.sprFlags & 128) == 0) {
                    activeSprite(pSprToMove, 1, null);
                }
            }
        }
    }

    public boolean isSpriteBefore(CSprite pSpr, CSprite pSprDest) {
        if (pSpr.sprLayer < pSprDest.sprLayer) {
            return true;
        }
        return pSpr.sprLayer <= pSprDest.sprLayer && pSpr.sprZOrder < pSprDest.sprZOrder;
    }

    public boolean isSpriteAfter(CSprite pSpr, CSprite pSprDest) {
        if (pSpr.sprLayer > pSprDest.sprLayer) {
            return true;
        }
        return pSpr.sprLayer >= pSprDest.sprLayer && pSpr.sprZOrder > pSprDest.sprZOrder;
    }

    public CSprite getFirstSprite(int nLayer, int dwFlags) {
        CSprite pSpr = this.firstSprite;
        int nIntLayer = nLayer;
        if (nLayer != -1) {
            nIntLayer *= 2;
            if ((dwFlags & 1) == 0) {
                nIntLayer++;
            }
        }
        while (pSpr != null && nIntLayer != -1 && pSpr.sprLayer != nIntLayer) {
            if (pSpr.sprLayer > nIntLayer) {
                return null;
            }
            pSpr = pSpr.objNext;
        }
        return pSpr;
    }

    public CSprite getNextSprite(CSprite pSpr, int dwFlags) {
        if (pSpr != null) {
            int nLayer = pSpr.sprLayer;
            if ((dwFlags & 1) != 0) {
                do {
                    CSprite cSprite = pSpr.objNext;
                    pSpr = cSprite;
                    if (cSprite != null) {
                        if ((pSpr.sprFlags & 524288) != 0) {
                            if ((dwFlags & 2) != 0 && pSpr.sprLayer != nLayer) {
                                return null;
                            }
                            return pSpr;
                        }
                    } else {
                        return pSpr;
                    }
                } while ((dwFlags & 2) == 0);
                return null;
            }
            do {
                CSprite cSprite2 = pSpr.objNext;
                pSpr = cSprite2;
                if (cSprite2 != null) {
                    if ((pSpr.sprFlags & 524288) == 0) {
                        if ((dwFlags & 2) != 0 && pSpr.sprLayer != nLayer) {
                            return null;
                        }
                        return pSpr;
                    }
                } else {
                    return pSpr;
                }
            } while ((dwFlags & 2) == 0);
            return null;
        }
        return pSpr;
    }

    public CSprite getPrevSprite(CSprite pSpr, int dwFlags) {
        if (pSpr != null) {
            int nLayer = pSpr.sprLayer;
            if ((dwFlags & 1) != 0) {
                do {
                    CSprite cSprite = pSpr.objPrev;
                    pSpr = cSprite;
                    if (cSprite != null) {
                        if ((pSpr.sprFlags & 524288) != 0) {
                            if ((dwFlags & 2) != 0 && pSpr.sprLayer != nLayer) {
                                return null;
                            }
                            return pSpr;
                        }
                    } else {
                        return pSpr;
                    }
                } while ((dwFlags & 2) == 0);
                return null;
            }
            do {
                CSprite cSprite2 = pSpr.objPrev;
                pSpr = cSprite2;
                if (cSprite2 != null) {
                    if ((pSpr.sprFlags & 524288) == 0) {
                        if ((dwFlags & 2) != 0 && pSpr.sprLayer != nLayer) {
                            return null;
                        }
                        return pSpr;
                    }
                } else {
                    return pSpr;
                }
            } while ((dwFlags & 2) == 0);
            return null;
        }
        return pSpr;
    }

    public void showSprite(CSprite ptSpr, boolean showFlag) {
        if (ptSpr != null) {
            if (showFlag) {
                ptSpr.sprFlags &= -145;
                if ((ptSpr.sprFlags & 8) != 0) {
                    ptSpr.sprFlags |= 64;
                    return;
                }
                return;
            }
            if ((ptSpr.sprFlags & 128) == 0) {
                ptSpr.sprFlags |= 128;
            }
        }
    }

    public void activeSprite(CSprite ptSpr, int activeFlag, CRect reafRect) {
        if (ptSpr != null) {
            switch (activeFlag) {
                case 0:
                    ptSpr.sprFlags |= 8;
                    break;
                case 1:
                    break;
                case 2:
                    ptSpr.sprFlags &= -9;
                    return;
                case 3:
                case 5:
                case 6:
                case 7:
                default:
                    return;
                case 4:
                    ptSpr.sprFlags &= -2049;
                    return;
                case 8:
                    ptSpr.sprFlags |= 2048;
                    return;
            }
            ptSpr.sprFlags |= 64;
            return;
        }
        for (CSprite ptSpr2 = this.firstSprite; ptSpr2 != null; ptSpr2 = ptSpr2.objNext) {
            switch (activeFlag) {
                case 0:
                    ptSpr2.sprFlags |= 8;
                    break;
                case 1:
                    break;
                case 2:
                    ptSpr2.sprFlags &= -9;
                    continue;
                    break;
                case 4:
                    ptSpr2.sprFlags &= -2049;
                    continue;
                    break;
                case 8:
                    ptSpr2.sprFlags |= 2048;
                    continue;
                    break;
                case 17:
                    if ((ptSpr2.sprFlags & 524416) == 0) {
                        ptSpr2.sprFlags |= 64;
                    } else {
                        continue;
                    }
                    break;
                default:
                    ptSpr2.sprFlags &= -9;
                    continue;
                    break;
            }
            if ((ptSpr2.sprFlags & 128) == 0) {
                ptSpr2.sprFlags |= 64;
            }
        }
    }

    public void killSprite(CSprite ptSprToKill, boolean bFast) {
        ptSprToKill.killSpriteZone();
        if (!bFast && (ptSprToKill.sprFlags & 8192) != 0) {
            ptSprToKill.sprRout.spriteKill(ptSprToKill);
        }
        winFreeSprite(ptSprToKill);
    }

    public void delSprite(CSprite ptSprToDel) {
        if (ptSprToDel != null) {
            ptSprToDel.sprFlags &= -2;
            ptSprToDel.sprFlags |= 96;
            if ((ptSprToDel.sprFlags & 128) == 0 && (ptSprToDel.sprFlags & 8) != 0) {
                ptSprToDel.sprFlags &= -9;
            }
        }
    }

    public void delSpriteFast(CSprite ptSpr) {
        killSprite(ptSpr, true);
    }

    public CMask getSpriteMask(CSprite ptSpr, int newImg, int nFlags, float newAngle, double newScaleX, double newScaleY) {
        CImage pImage;
        if (ptSpr != null) {
            if ((ptSpr.sprFlags & 8192) == 0) {
                int nImg = newImg;
                if (nImg == -1) {
                    nImg = ptSpr.sprImg;
                }
                if (nImg == -1 || (pImage = this.bank.getImageFromHandle(nImg)) == null) {
                    return null;
                }
                return pImage.getMask(nFlags, Math.round(newAngle), newScaleX, newScaleY);
            }
            return ptSpr.sprRout.spriteGetMask();
        }
        return null;
    }

    public void spriteUpdate() {
        for (CSprite ptSpr = this.firstSprite; ptSpr != null; ptSpr = ptSpr.objNext) {
            if ((ptSpr.sprFlags & 64) != 0) {
                ptSpr.sprX = ptSpr.sprXnew;
                ptSpr.sprY = ptSpr.sprYnew;
                ptSpr.sprX1 = ptSpr.sprX1new;
                ptSpr.sprY1 = ptSpr.sprY1new;
                ptSpr.sprX2 = ptSpr.sprX2new;
                ptSpr.sprY2 = ptSpr.sprY2new;
                if ((ptSpr.sprFlags & 8192) == 0) {
                    ptSpr.sprImg = ptSpr.sprImgNew;
                }
            }
        }
    }

    public void pasteSpriteEffect(int iNum, int iX, int iY, int flags, int effect, int effectParam, int effectShader) {
        int x1;
        int y1;
        CImage ptei = this.bank.getImageFromHandle(iNum);
        if (ptei != null) {
            if ((flags & 1) != 0) {
                int x2 = iX - ptei.getXSpot();
                x1 = x2;
            } else {
                x1 = iX;
            }
            if ((flags & 1) != 0) {
                int y2 = iY - ptei.getYSpot();
                y1 = y2;
            } else {
                y1 = iY;
            }
            GLRenderer.inst.renderImage(ptei, (MMFRuntime.inst.app.hdr2Options & 4096) != 0, x1, y1, -1, -1, effectShader, effect, effectParam);
        }
    }

    public void winDrawSprites() {
        CImage ci;
        int currentShader;
        boolean useResampling;
        CImage ci2;
        int bHotSpot;
        CLayer pLayer;
        CSpriteGen cSpriteGen = this;
        CSprite ptFirstSpr = cSpriteGen.firstSprite;
        if (ptFirstSpr == null) {
            return;
        }
        CImage ci3 = null;
        int currentImage = -1;
        int currentShader2 = -1;
        int currentLayer = -1;
        boolean bSkipLayer = false;
        boolean pendingLayer = false;
        int layerShader = -1;
        int layerEffect = 0;
        int layerEffectParam = 0;
        boolean useResampling2 = (cSpriteGen.frame.hasLayerEffects || (MMFRuntime.inst.app.hdr2Options & 4096) == 0) ? false : true;
        boolean resampling = useResampling2;
        CSprite ptSpr = ptFirstSpr;
        while (ptSpr != null) {
            if ((ptSpr.sprFlags & 2176) != 0) {
                ptFirstSpr = ptFirstSpr;
                currentShader = currentShader2;
            } else {
                if (currentLayer == (ptSpr.sprLayer & 65534)) {
                    ptFirstSpr = ptFirstSpr;
                    ci = ci3;
                    currentShader = currentShader2;
                } else {
                    int nLayer = ptSpr.sprLayer / 2;
                    currentLayer = nLayer * 2;
                    boolean bIgnoreLayerEffect = false;
                    bSkipLayer = false;
                    if (nLayer >= cSpriteGen.app.frame.layers.length) {
                        pLayer = null;
                    } else {
                        pLayer = cSpriteGen.frame.layers[ptSpr.sprLayer / 2];
                        bIgnoreLayerEffect = (pLayer.dwLayerOptions & 1) != 0;
                    }
                    if (bIgnoreLayerEffect) {
                        ci = ci3;
                        currentShader = currentShader2;
                    } else {
                        if (pendingLayer) {
                            GLRenderer.inst.layerToFrame(layerShader, layerEffect, layerEffectParam);
                            pendingLayer = false;
                        }
                        layerEffect = 0;
                        if (pLayer == null) {
                            ci = ci3;
                            currentShader = currentShader2;
                        } else {
                            int dwRGBA = -1;
                            ci = ci3;
                            currentShader = currentShader2;
                            if (pLayer.effect == 1) {
                                if (pLayer.effectParam == 128) {
                                    bSkipLayer = true;
                                }
                            } else {
                                if ((pLayer.effect & GLRenderer.BOP_MASK) == 13) {
                                    if (pLayer.effectEx != null) {
                                        dwRGBA = pLayer.effectEx.getRGBA();
                                    }
                                } else if ((pLayer.effect & 4096) != 0) {
                                    dwRGBA = pLayer.effectParam;
                                }
                                if (((-16777216) & dwRGBA) == 0) {
                                    bSkipLayer = true;
                                }
                            }
                            if (!pLayer.hasTransformation) {
                                if (!bSkipLayer && pLayer.effect != 0) {
                                    if (pLayer.effect != 4096 || dwRGBA != -1) {
                                    }
                                }
                            }
                            GLRenderer.inst.beginLayer(pLayer.effect, pLayer.needBackground);
                            GLRenderer.inst.setTransformationMatrix(pLayer.transform);
                            layerEffect = pLayer.effect;
                            layerEffectParam = dwRGBA;
                            layerShader = pLayer.effectShader;
                            pendingLayer = true;
                            currentLayer = currentLayer;
                        }
                    }
                }
                if (bSkipLayer) {
                    ci3 = ci;
                } else {
                    if ((ptSpr.sprFlags & 3145728) == 0) {
                        useResampling = resampling;
                    } else {
                        useResampling = true;
                    }
                    if ((ptSpr.sprFlags & 8192) != 0) {
                        if (ptSpr.sprRout != null) {
                            ptSpr.sprRout.spriteDraw(ptSpr, cSpriteGen.bank, ptSpr.sprX1, ptSpr.sprY1);
                        }
                    } else {
                        if (ptSpr.sprX2 >= 0 && ptSpr.sprY2 >= 0 && ptSpr.sprY1 < GLRenderer.limitY && ptSpr.sprX1 < GLRenderer.limitX) {
                            if (ptSpr.sprImg == currentImage) {
                                ci2 = ci;
                            } else {
                                currentImage = ptSpr.sprImg;
                                ci2 = cSpriteGen.bank.getImageFromHandle(ptSpr.sprImg);
                            }
                            if (ci2 != null) {
                                if ((ptSpr.sprFlags & 4194304) != 0) {
                                    bHotSpot = 0;
                                } else {
                                    bHotSpot = 1;
                                }
                                GLRenderer.inst.renderScaledRotatedImage2(ci2, useResampling, ptSpr.sprAngle, ptSpr.sprScaleX, ptSpr.sprScaleY, bHotSpot, ptSpr.sprX, ptSpr.sprY, ptSpr.sprEffectShader, ptSpr.sprEffect, ptSpr.sprEffectParam);
                            }
                            ci3 = ci2;
                        }
                        ptSpr.sprFlags &= -4161;
                    }
                    ci3 = ci;
                    ptSpr.sprFlags &= -4161;
                }
            }
            ptSpr = ptSpr.objNext;
            cSpriteGen = this;
            ptFirstSpr = ptFirstSpr;
            currentShader2 = currentShader;
        }
        if (pendingLayer) {
            GLRenderer.inst.layerToFrame(layerShader, layerEffect, layerEffectParam);
        }
    }

    public void spriteDraw() {
        winDrawSprites();
    }

    public CSprite getLastSprite(int nLayer, int dwFlags) {
        CSprite pSpr = this.lastSprite;
        int nIntLayer = nLayer;
        if (nLayer != -1) {
            nIntLayer *= 2;
            if ((dwFlags & 1) == 0) {
                nIntLayer++;
            }
        }
        while (pSpr != null && nIntLayer != -1 && pSpr.sprLayer != nIntLayer) {
            if (pSpr.sprLayer < nIntLayer) {
                return null;
            }
            pSpr = pSpr.objPrev;
        }
        return pSpr;
    }

    public CSprite winAllocSprite() {
        CSprite spr = new CSprite(this.bank);
        if (this.firstSprite == null) {
            this.firstSprite = spr;
            this.lastSprite = spr;
            spr.objPrev = null;
            spr.objNext = null;
            return spr;
        }
        CSprite previous = this.lastSprite;
        previous.objNext = spr;
        spr.objPrev = previous;
        spr.objNext = null;
        this.lastSprite = spr;
        return spr;
    }

    public void winFreeSprite(CSprite spr) {
        if (spr.objPrev == null) {
            this.firstSprite = spr.objNext;
        } else {
            spr.objPrev.objNext = spr.objNext;
        }
        if (spr.objNext != null) {
            spr.objNext.objPrev = spr.objPrev;
        } else {
            this.lastSprite = spr.objPrev;
        }
    }

    public void winSetColMode(short c) {
        this.colMode = c;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0079  */
    /* JADX WARN: Code duplicated, block: B:55:0x0088  */
    /* JADX WARN: Code duplicated, block: B:58:0x008d  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public CSprite spriteCol_TestPoint(CSprite firstSpr, short nLayer, int xp, int yp, int dwFlags) {
        CSprite ptSpr;
        short nLayer2;
        short wAllLayerBit;
        int nGetColMaskFlag;
        int nGetColMaskFlag2;
        CSpriteGen cSpriteGen = this;
        if (firstSpr == null) {
            ptSpr = cSpriteGen.firstSprite;
        } else {
            ptSpr = firstSpr.objNext;
        }
        boolean bAllLayers = nLayer == -1;
        boolean bEvenNoCol = (dwFlags & 4) != 0;
        if ((dwFlags & 8) != 0) {
            if (nLayer == -1) {
                nLayer2 = nLayer;
                wAllLayerBit = 0;
            } else {
                nLayer2 = (short) (nLayer * 2);
                wAllLayerBit = 0;
            }
        } else if (nLayer == -1) {
            nLayer2 = nLayer;
            wAllLayerBit = 1;
        } else {
            nLayer2 = (short) ((nLayer * 2) + 1);
            wAllLayerBit = 1;
        }
        while (ptSpr != null) {
            if (!bAllLayers) {
                if (ptSpr.sprLayer >= nLayer2) {
                    if (ptSpr.sprLayer > nLayer2) {
                        return null;
                    }
                    if ((!bEvenNoCol || (ptSpr.sprFlags & 1) != 0) && xp >= ptSpr.sprX1 && xp < ptSpr.sprX2 && yp >= ptSpr.sprY1 && yp < ptSpr.sprY2 && (ptSpr.sprFlags & 32) == 0) {
                        if ((dwFlags & 8) == 0 && (ptSpr.sprFlags & 131072) != 0) {
                            if ((dwFlags & 1) != 0) {
                                continue;
                            } else {
                                nGetColMaskFlag = 1;
                            }
                        } else {
                            nGetColMaskFlag = 0;
                        }
                        nGetColMaskFlag2 = cSpriteGen.colMode;
                        if (nGetColMaskFlag2 != 0 || (ptSpr.sprFlags & 256) != 0) {
                            return ptSpr;
                        }
                        CMask pMask = cSpriteGen.getSpriteMask(ptSpr, -1, nGetColMaskFlag, ptSpr.sprAngle, ptSpr.sprScaleX, ptSpr.sprScaleY);
                        if (pMask == null) {
                            return ptSpr;
                        }
                        int dy = yp - ptSpr.sprY1;
                        if (dy >= 0 && dy < pMask.getHeight()) {
                            int offset = pMask.getLineWidth() * dy;
                            int dx = xp - ptSpr.sprX1;
                            if (dx >= 0 && dx < pMask.getWidth()) {
                                short m = (short) (32768 >> (dx & 15));
                                if ((pMask.getRawValue(offset + (dx / 16)) & m) != 0) {
                                    return ptSpr;
                                }
                            }
                        }
                    }
                } else {
                    continue;
                }
            } else {
                if ((ptSpr.sprLayer & 1) == wAllLayerBit) {
                    if (!bEvenNoCol) {
                        if ((dwFlags & 8) == 0) {
                            nGetColMaskFlag = 0;
                            nGetColMaskFlag2 = cSpriteGen.colMode;
                            if (nGetColMaskFlag2 != 0) {
                            }
                            return ptSpr;
                        }
                        nGetColMaskFlag = 0;
                        nGetColMaskFlag2 = cSpriteGen.colMode;
                        if (nGetColMaskFlag2 != 0) {
                        }
                        return ptSpr;
                    }
                    if ((dwFlags & 8) == 0) {
                        nGetColMaskFlag = 0;
                        nGetColMaskFlag2 = cSpriteGen.colMode;
                        if (nGetColMaskFlag2 != 0) {
                        }
                        return ptSpr;
                    }
                    nGetColMaskFlag = 0;
                    nGetColMaskFlag2 = cSpriteGen.colMode;
                    if (nGetColMaskFlag2 != 0) {
                    }
                    return ptSpr;
                }
                continue;
            }
            ptSpr = ptSpr.objNext;
            cSpriteGen = this;
        }
        return null;
    }

    public CSprite spriteCol_TestPointOne(CSprite firstSpr, short nLayer, int xp, int yp, int dwFlags) {
        short wAllLayerBit;
        CMask pMask;
        short nLayer2 = nLayer;
        if (firstSpr == null) {
            return null;
        }
        boolean bAllLayers = nLayer2 == -1;
        if ((dwFlags & 8) != 0) {
            if (nLayer2 == -1) {
                wAllLayerBit = 0;
            } else {
                nLayer2 = (short) (nLayer2 * 2);
                wAllLayerBit = 0;
            }
        } else if (nLayer2 == -1) {
            wAllLayerBit = 1;
        } else {
            nLayer2 = (short) ((nLayer2 * 2) + 1);
            wAllLayerBit = 1;
        }
        if (!bAllLayers) {
            if (firstSpr.sprLayer < nLayer2 || firstSpr.sprLayer > nLayer2) {
                return null;
            }
        } else if ((firstSpr.sprLayer & 1) != wAllLayerBit) {
            return null;
        }
        if ((1 != 0 || (firstSpr.sprFlags & 1) != 0) && xp >= firstSpr.sprX1 && xp < firstSpr.sprX2 && yp >= firstSpr.sprY1 && yp < firstSpr.sprY2) {
            if (this.colMode == 0 || (firstSpr.sprFlags & 256) != 0 || (pMask = getSpriteMask(firstSpr, -1, 0, firstSpr.sprAngle, firstSpr.sprScaleX, firstSpr.sprScaleY)) == null) {
                return firstSpr;
            }
            int dy = yp - firstSpr.sprY1;
            if (dy >= 0 && dy < pMask.getHeight()) {
                int offset = pMask.getLineWidth() * dy;
                int dx = xp - firstSpr.sprX1;
                if (dx >= 0 && dx < pMask.getWidth()) {
                    short m = (short) (32768 >> (dx & 15));
                    if ((pMask.getRawValue(offset + (dx / 16)) & m) != 0) {
                        return firstSpr;
                    }
                }
            }
        }
        return null;
    }

    public CSprite spriteCol_TestRectOne(CSprite firstSpr, short nLayer, int xp, int yp, int wp, int hp, int dwFlags) {
        short nLayer2;
        short wAllLayerBit;
        CMask pMask;
        if (firstSpr == null) {
            return null;
        }
        boolean bAllLayers = nLayer == -1;
        if ((dwFlags & 8) != 0) {
            if (nLayer == -1) {
                nLayer2 = nLayer;
                wAllLayerBit = 0;
            } else {
                nLayer2 = (short) (nLayer * 2);
                wAllLayerBit = 0;
            }
        } else if (nLayer == -1) {
            nLayer2 = nLayer;
            wAllLayerBit = 1;
        } else {
            nLayer2 = (short) ((nLayer * 2) + 1);
            wAllLayerBit = 1;
        }
        if (!bAllLayers) {
            if (firstSpr.sprLayer < nLayer2 || firstSpr.sprLayer > nLayer2) {
                return null;
            }
        } else if ((firstSpr.sprLayer & 1) != wAllLayerBit) {
            return null;
        }
        if ((1 != 0 || (firstSpr.sprFlags & 1) != 0) && ((wp / 2) + xp >= firstSpr.sprX1 && firstSpr.sprX2 >= xp - (wp / 2) && (hp / 2) + yp >= firstSpr.sprY1 && firstSpr.sprY2 >= yp - (hp / 2))) {
            if (this.colMode == 0) {
                return firstSpr;
            }
            if ((firstSpr.sprFlags & 256) != 0 || (pMask = getSpriteMask(firstSpr, -1, 0, firstSpr.sprAngle, firstSpr.sprScaleX, firstSpr.sprScaleY)) == null || checkMask(firstSpr, pMask, xp, yp) || checkMask(firstSpr, pMask, xp - (wp / 2), yp - (hp / 2)) || checkMask(firstSpr, pMask, (wp / 2) + xp, yp - (hp / 2)) || checkMask(firstSpr, pMask, xp - (wp / 2), (hp / 2) + yp) || checkMask(firstSpr, pMask, (wp / 2) + xp, (hp / 2) + yp)) {
                return firstSpr;
            }
            return null;
        }
        return null;
    }

    private boolean checkMask(CSprite ptSpr, CMask pMask, int x, int y) {
        int dy;
        if (pMask != null && ptSpr != null && (dy = y - ptSpr.sprY1) >= 0 && dy < pMask.getHeight()) {
            int offset = pMask.getLineWidth() * dy;
            int dx = x - ptSpr.sprX1;
            if (dx >= 0 && dx < pMask.getWidth()) {
                short m = (short) (32768 >> (dx & 15));
                if ((pMask.getRawValue(offset + (dx / 16)) & m) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:128:0x02a9  */
    public ArrayList<CObject> spriteCol_TestSprite_All(CSprite ptSpr, int newImg, int newX, int newY, float newAngle, float newScaleX, float newScaleY, int dwFlags, ArrayList<CSprite> sprlist) {
        int cm;
        int nLayer;
        int y1;
        float f;
        int x1;
        int y2;
        int x2;
        int y3;
        ArrayList<CObject> list;
        ArrayList<CObject> list2;
        int y4;
        ArrayList<CObject> list3;
        ArrayList<CObject> list4;
        ArrayList<CObject> list5;
        ArrayList<CObject> list6;
        int y5;
        CSprite ptSpr1;
        ArrayList<CObject> list7;
        ArrayList<CObject> list8;
        ArrayList<CObject> list9;
        CSprite cSprite = ptSpr;
        float f2 = newScaleX;
        ArrayList<CSprite> arrayList = sprlist;
        int cm2 = this.colMode;
        if (cSprite == null) {
            return null;
        }
        if ((cSprite.sprFlags & 256) == 0) {
            cm = cm2;
        } else {
            cm = 0;
        }
        int cm3 = cSprite.sprLayer;
        if ((dwFlags & 8) != 0) {
            int nLayer2 = cm3 & (-2);
            nLayer = nLayer2;
        } else {
            if ((cSprite.sprFlags & 1) == 0) {
                return null;
            }
            int nLayer3 = cm3 | 1;
            nLayer = nLayer3;
        }
        int x3 = newX;
        int y6 = newY;
        if ((cSprite.sprFlags & 8192) != 0) {
            int x4 = x3 + (cSprite.sprX2 - cSprite.sprX1);
            int y7 = y6 + (cSprite.sprY2 - cSprite.sprY1);
            y1 = newImg;
            f = newAngle;
            x1 = x3;
            y2 = y6;
            x2 = x4;
            y3 = y7;
        } else {
            y1 = newImg;
            f = newAngle;
            CImageInfo ifo = this.bank.getImageInfoEx(y1, f, f2, newScaleY);
            if (ifo == null) {
                return null;
            }
            if ((cSprite.sprFlags & 4194304) == 0) {
                x3 -= ifo.xSpot;
                y6 -= ifo.ySpot;
            }
            int x5 = x3 + ifo.width;
            int y8 = y6 + ifo.height;
            x1 = x3;
            y2 = y6;
            x2 = x5;
            y3 = y8;
        }
        if (arrayList != null) {
            list = null;
            int ispr = 0;
            CMask pMask = null;
            while (ispr < arrayList.size()) {
                CSprite ptSpr2 = arrayList.get(ispr);
                if (x1 >= ptSpr2.sprX2 || x2 <= ptSpr2.sprX1 || y2 >= ptSpr2.sprY2 || y3 <= ptSpr2.sprY1) {
                    y2 = y2;
                    x2 = x2;
                    ispr = ispr;
                    cm = cm;
                    y3 = y3;
                } else if (ptSpr2 == cSprite) {
                    y2 = y2;
                    x2 = x2;
                    ispr = ispr;
                    cm = cm;
                    y3 = y3;
                } else if (cm == 0 || (ptSpr2.sprFlags & 256) != 0) {
                    if (list != null) {
                        list6 = list;
                    } else {
                        list6 = new ArrayList<>();
                    }
                    list6.add(ptSpr2.sprExtraInfo);
                    list = list6;
                } else {
                    if (pMask != null) {
                        y5 = y2;
                        x2 = x2;
                        ispr = ispr;
                        ptSpr1 = ptSpr2;
                        cm = cm;
                        y3 = y3;
                    } else {
                        int y9 = y3;
                        x2 = x2;
                        cm = cm;
                        int x6 = y1;
                        ptSpr1 = ptSpr2;
                        y3 = y9;
                        ispr = ispr;
                        y5 = y2;
                        pMask = getSpriteMask(cSprite, x6, 4096, f, f2, newScaleY);
                        if (pMask == null) {
                            if (list != null) {
                                list9 = list;
                            } else {
                                list9 = new ArrayList<>();
                            }
                            list9.add(ptSpr1.sprExtraInfo);
                            cSprite = ptSpr;
                            list = list9;
                            y2 = y5;
                        }
                    }
                    CSprite ptSpr3 = ptSpr1;
                    CMask pMask2 = getSpriteMask(ptSpr3, -1, 4096, ptSpr1.sprAngle, ptSpr1.sprScaleX, ptSpr1.sprScaleY);
                    if (pMask2 == null) {
                        if (list != null) {
                            list8 = list;
                        } else {
                            list8 = new ArrayList<>();
                        }
                        list8.add(ptSpr3.sprExtraInfo);
                        list = list8;
                        y2 = y5;
                        cSprite = ptSpr;
                    } else {
                        int i = ptSpr3.sprX1;
                        int i2 = ptSpr3.sprY1;
                        CMask pMask3 = pMask;
                        int x7 = x1;
                        cSprite = ptSpr;
                        boolean zTestMask = pMask3.testMask(0, x7, y5, pMask2, 0, i, i2);
                        pMask = pMask3;
                        x1 = x7;
                        y2 = y5;
                        if (zTestMask) {
                            if (list != null) {
                                list7 = list;
                            } else {
                                list7 = new ArrayList<>();
                            }
                            list7.add(ptSpr3.sprExtraInfo);
                            list = list7;
                        }
                    }
                }
                ispr++;
                f = newAngle;
                x2 = x2;
                y3 = y3;
                y2 = y2;
                cm = cm;
                y1 = newImg;
                arrayList = sprlist;
            }
        } else {
            int y10 = y2;
            int x8 = x2;
            int cm4 = cm;
            CSpriteGen cSpriteGen = this;
            int cm5 = y3;
            CSprite ptSpr4 = cSpriteGen.firstSprite;
            list = null;
            CMask pMask4 = null;
            while (ptSpr4 != null) {
                if (ptSpr4.sprLayer < nLayer) {
                    ptSpr4 = ptSpr4;
                    y10 = y10;
                } else {
                    if (ptSpr4.sprLayer > nLayer) {
                        break;
                    }
                    if ((ptSpr4.sprFlags & 1) == 0) {
                        ptSpr4 = ptSpr4;
                        y10 = y10;
                    } else if (x1 >= ptSpr4.sprX2 || x8 <= ptSpr4.sprX1 || y10 >= ptSpr4.sprY2 || cm5 <= ptSpr4.sprY1) {
                        ptSpr4 = ptSpr4;
                        y10 = y10;
                    } else if (ptSpr4 == cSprite) {
                        ptSpr4 = ptSpr4;
                        y10 = y10;
                    } else {
                        int nGetColMaskFlag = 0;
                        if ((dwFlags & 8) != 0 && (ptSpr4.sprFlags & 131072) != 0) {
                            if ((dwFlags & 1) != 0) {
                                ptSpr4 = ptSpr4;
                                y10 = y10;
                            } else {
                                nGetColMaskFlag = 1;
                                if (cm4 != 0) {
                                }
                                if (list == null) {
                                    list2 = list;
                                } else {
                                    list2 = new ArrayList<>();
                                }
                                list2.add(ptSpr4.sprExtraInfo);
                                list = list2;
                            }
                        } else if (cm4 != 0 || (ptSpr4.sprFlags & 256) != 0) {
                            if (list == null) {
                                list2 = list;
                            } else {
                                list2 = new ArrayList<>();
                            }
                            list2.add(ptSpr4.sprExtraInfo);
                            list = list2;
                        } else {
                            if (pMask4 != null) {
                                ptSpr4 = ptSpr4;
                                y10 = y10;
                                y4 = nGetColMaskFlag;
                            } else {
                                ptSpr4 = ptSpr4;
                                y10 = y10;
                                y4 = nGetColMaskFlag;
                                pMask4 = cSpriteGen.getSpriteMask(cSprite, newImg, 4096, newAngle, f2, newScaleY);
                                if (pMask4 == null) {
                                    if (list != null) {
                                        list5 = list;
                                    } else {
                                        list5 = new ArrayList<>();
                                    }
                                    list5.add(ptSpr4.sprExtraInfo);
                                    list = list5;
                                }
                            }
                            CMask pMask5 = getSpriteMask(ptSpr4, -1, y4 | 4096, ptSpr4.sprAngle, ptSpr4.sprScaleX, ptSpr4.sprScaleY);
                            if (pMask5 == null) {
                                if (list != null) {
                                    list4 = list;
                                } else {
                                    list4 = new ArrayList<>();
                                }
                                list4.add(ptSpr4.sprExtraInfo);
                                list = list4;
                            } else {
                                CMask pMask6 = pMask4;
                                int x9 = x1;
                                boolean zTestMask2 = pMask6.testMask(0, x9, y10, pMask5, 0, ptSpr4.sprX1, ptSpr4.sprY1);
                                pMask4 = pMask6;
                                x1 = x9;
                                if (zTestMask2) {
                                    if (list != null) {
                                        list3 = list;
                                    } else {
                                        list3 = new ArrayList<>();
                                    }
                                    list3.add(ptSpr4.sprExtraInfo);
                                    list = list3;
                                }
                            }
                        }
                    }
                }
                ptSpr4 = ptSpr4.objNext;
                cSpriteGen = this;
                cSprite = ptSpr;
                f2 = newScaleX;
                y10 = y10;
            }
        }
        return list;
    }

    public CSprite spriteCol_TestSprite(CSprite ptSpr, int newImg, int newX, int newY, float newAngle, float newScaleX, float newScaleY, int subHt, int dwFlags) {
        int nLayer;
        int i;
        float f;
        int y1;
        int x1;
        int x2;
        int x3;
        int nGetColMaskFlag;
        int subHt2;
        int subHt3;
        int subHt4;
        CSpriteGen cSpriteGen = this;
        CSprite cSprite = ptSpr;
        float f2 = newScaleX;
        int subHt5 = subHt;
        CSprite ptSpr1 = null;
        if (cSprite == null) {
            return null;
        }
        if ((cSprite.sprFlags & 256) != 0) {
            cSpriteGen.colMode = (short) 0;
        }
        int nLayer2 = cSprite.sprLayer;
        if ((dwFlags & 8) != 0) {
            nLayer = nLayer2 & (-2);
        } else {
            if ((cSprite.sprFlags & 1) == 0) {
                return null;
            }
            nLayer = nLayer2 | 1;
        }
        int x4 = newX;
        if ((cSprite.sprFlags & 8192) == 0) {
            i = newImg;
            int y2 = newY;
            f = newAngle;
            CImageInfo ifo = cSpriteGen.bank.getImageInfoEx(i, f, f2, newScaleY);
            if ((cSprite.sprFlags & 4194304) == 0) {
                x4 -= ifo.xSpot;
                y2 -= ifo.ySpot;
            }
            int x5 = x4 + ifo.width;
            int y3 = y2 + ifo.height;
            int i2 = y2;
            y1 = x4;
            x1 = i2;
            x2 = x5;
            x3 = y3;
        } else {
            int x6 = x4 + (cSprite.sprX2 - cSprite.sprX1);
            int y4 = newY + (cSprite.sprY2 - cSprite.sprY1);
            i = newImg;
            y1 = x4;
            x1 = newY;
            f = newAngle;
            x2 = x6;
            x3 = y4;
        }
        if (subHt5 != 0) {
            int nHeight = x3 - x1;
            if (subHt5 > nHeight) {
                subHt5 = nHeight;
            }
            x1 += nHeight - subHt5;
        }
        CSprite ptSpr2 = cSpriteGen.firstSprite;
        CMask pMask = null;
        while (ptSpr2 != null) {
            if (ptSpr2.sprLayer >= nLayer) {
                if (ptSpr2.sprLayer > nLayer) {
                    return ptSpr1;
                }
                if ((ptSpr2.sprFlags & 1) != 0 && y1 < ptSpr2.sprX2 && x2 > ptSpr2.sprX1 && x1 < ptSpr2.sprY2 && x3 > ptSpr2.sprY1 && ptSpr2 != cSprite && (ptSpr2.sprFlags & 32) == 0) {
                    int nGetColMaskFlag2 = 0;
                    if ((dwFlags & 8) != 0 && (ptSpr2.sprFlags & 131072) != 0) {
                        if ((dwFlags & 1) == 0) {
                            nGetColMaskFlag2 = 1;
                        }
                    }
                    if (cSpriteGen.colMode != 0 && (ptSpr2.sprFlags & 256) == 0) {
                        if (pMask == null) {
                            int y5 = x3;
                            int subHt6 = i;
                            ptSpr2 = ptSpr2;
                            x3 = y5;
                            nGetColMaskFlag = nGetColMaskFlag2;
                            x1 = x1;
                            pMask = cSpriteGen.getSpriteMask(cSprite, subHt6, 4096, f, f2, newScaleY);
                            if (pMask == null) {
                                return ptSpr2;
                            }
                        } else {
                            x1 = x1;
                            x3 = x3;
                            nGetColMaskFlag = nGetColMaskFlag2;
                            ptSpr2 = ptSpr2;
                        }
                        int nMaskHeight = pMask.getHeight();
                        if (subHt5 == 0) {
                            subHt2 = subHt5;
                            subHt3 = 0;
                        } else {
                            if (subHt5 <= nMaskHeight) {
                                subHt4 = subHt5;
                            } else {
                                subHt4 = nMaskHeight;
                            }
                            int yMaskBits = nMaskHeight - subHt4;
                            subHt2 = subHt4;
                            subHt3 = yMaskBits;
                        }
                        CMask pMask2 = getSpriteMask(ptSpr2, -1, nGetColMaskFlag | 4096, ptSpr2.sprAngle, ptSpr2.sprScaleX, ptSpr2.sprScaleY);
                        if (pMask2 == null) {
                            return ptSpr2;
                        }
                        y1 = y1;
                        x2 = x2;
                        CMask pMask3 = pMask;
                        int yMaskBits2 = subHt3;
                        if (!pMask3.testMask(yMaskBits2, y1, x1, pMask2, 0, ptSpr2.sprX1, ptSpr2.sprY1)) {
                            pMask = pMask3;
                            subHt5 = subHt2;
                            ptSpr2 = ptSpr2.objNext;
                            cSpriteGen = this;
                            cSprite = ptSpr;
                            i = newImg;
                            f = newAngle;
                            f2 = newScaleX;
                            x2 = x2;
                            y1 = y1;
                            x1 = x1;
                            x3 = x3;
                            ptSpr1 = ptSpr1;
                        } else {
                            return ptSpr2;
                        }
                    }
                    return ptSpr2;
                }
            }
            subHt5 = subHt5;
            ptSpr2 = ptSpr2.objNext;
            cSpriteGen = this;
            cSprite = ptSpr;
            i = newImg;
            f = newAngle;
            f2 = newScaleX;
            x2 = x2;
            y1 = y1;
            x1 = x1;
            x3 = x3;
            ptSpr1 = ptSpr1;
        }
        return ptSpr1;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x007c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0089 A[PHI: r2
  0x0089: PHI (r2v12 'nGetColMaskFlag' int) = (r2v11 'nGetColMaskFlag' int), (r2v11 'nGetColMaskFlag' int), (r2v14 'nGetColMaskFlag' int) binds: [B:48:0x007a, B:50:0x0081, B:54:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x008d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00bf A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00c2 A[SYNTHETIC] */
    public CSprite spriteCol_TestRect(CSprite firstSpr, int nLayer, int xp, int yp, int wp, int hp, int dwFlags) {
        CSprite ptSpr;
        int nLayer2;
        short wAllLayerBit;
        int nGetColMaskFlag;
        CMask pMask;
        CSpriteGen cSpriteGen = this;
        if (firstSpr == null) {
            ptSpr = cSpriteGen.firstSprite;
        } else {
            ptSpr = firstSpr.objNext;
        }
        boolean bAllLayers = nLayer == -1;
        boolean bEvenNoCol = (dwFlags & 4) != 0;
        if ((dwFlags & 8) != 0) {
            if (nLayer == -1) {
                nLayer2 = nLayer;
                wAllLayerBit = 0;
            } else {
                nLayer2 = nLayer * 2;
                wAllLayerBit = 0;
            }
        } else if (nLayer == -1) {
            nLayer2 = nLayer;
            wAllLayerBit = 1;
        } else {
            nLayer2 = (nLayer * 2) + 1;
            wAllLayerBit = 1;
        }
        while (ptSpr != null) {
            if (!bAllLayers) {
                if (ptSpr.sprLayer >= nLayer2) {
                    if (ptSpr.sprLayer > nLayer2) {
                        return null;
                    }
                    if ((!bEvenNoCol || (ptSpr.sprFlags & 1) != 0) && xp <= ptSpr.sprX2 && xp + wp > ptSpr.sprX1 && yp <= ptSpr.sprY2 && yp + hp > ptSpr.sprY1 && (ptSpr.sprFlags & 32) == 0) {
                        nGetColMaskFlag = 0;
                        if ((dwFlags & 8) == 0 && (ptSpr.sprFlags & 131072) != 0) {
                            if ((dwFlags & 1) == 0) {
                                nGetColMaskFlag = 1;
                                if (cSpriteGen.colMode != 0) {
                                    pMask = cSpriteGen.getSpriteMask(ptSpr, -1, nGetColMaskFlag | 4096, ptSpr.sprAngle, ptSpr.sprScaleX, ptSpr.sprScaleY);
                                    if (pMask == null) {
                                        return ptSpr;
                                    }
                                    if (pMask.testRect(0, xp - ptSpr.sprX1, yp - ptSpr.sprY1, wp, hp)) {
                                        return ptSpr;
                                    }
                                }
                                return ptSpr;
                            }
                            continue;
                        } else {
                            if (cSpriteGen.colMode != 0 && (ptSpr.sprFlags & 256) == 0) {
                                pMask = cSpriteGen.getSpriteMask(ptSpr, -1, nGetColMaskFlag | 4096, ptSpr.sprAngle, ptSpr.sprScaleX, ptSpr.sprScaleY);
                                if (pMask == null) {
                                    return ptSpr;
                                }
                                if (pMask.testRect(0, xp - ptSpr.sprX1, yp - ptSpr.sprY1, wp, hp)) {
                                    return ptSpr;
                                }
                            }
                            return ptSpr;
                        }
                    }
                } else {
                    continue;
                }
            } else {
                if ((ptSpr.sprLayer & 1) == wAllLayerBit) {
                    if (!bEvenNoCol) {
                        nGetColMaskFlag = 0;
                        if ((dwFlags & 8) == 0) {
                            if (cSpriteGen.colMode != 0) {
                                pMask = cSpriteGen.getSpriteMask(ptSpr, -1, nGetColMaskFlag | 4096, ptSpr.sprAngle, ptSpr.sprScaleX, ptSpr.sprScaleY);
                                if (pMask == null) {
                                    return ptSpr;
                                }
                                if (pMask.testRect(0, xp - ptSpr.sprX1, yp - ptSpr.sprY1, wp, hp)) {
                                    return ptSpr;
                                }
                            }
                            return ptSpr;
                        }
                        if (cSpriteGen.colMode != 0) {
                            pMask = cSpriteGen.getSpriteMask(ptSpr, -1, nGetColMaskFlag | 4096, ptSpr.sprAngle, ptSpr.sprScaleX, ptSpr.sprScaleY);
                            if (pMask == null) {
                                return ptSpr;
                            }
                            if (pMask.testRect(0, xp - ptSpr.sprX1, yp - ptSpr.sprY1, wp, hp)) {
                                return ptSpr;
                            }
                        }
                        return ptSpr;
                    }
                    nGetColMaskFlag = 0;
                    if ((dwFlags & 8) == 0) {
                        if (cSpriteGen.colMode != 0) {
                            pMask = cSpriteGen.getSpriteMask(ptSpr, -1, nGetColMaskFlag | 4096, ptSpr.sprAngle, ptSpr.sprScaleX, ptSpr.sprScaleY);
                            if (pMask == null) {
                                return ptSpr;
                            }
                            if (pMask.testRect(0, xp - ptSpr.sprX1, yp - ptSpr.sprY1, wp, hp)) {
                                return ptSpr;
                            }
                        }
                        return ptSpr;
                    }
                    if (cSpriteGen.colMode != 0) {
                        pMask = cSpriteGen.getSpriteMask(ptSpr, -1, nGetColMaskFlag | 4096, ptSpr.sprAngle, ptSpr.sprScaleX, ptSpr.sprScaleY);
                        if (pMask == null) {
                            return ptSpr;
                        }
                        if (pMask.testRect(0, xp - ptSpr.sprX1, yp - ptSpr.sprY1, wp, hp)) {
                            return ptSpr;
                        }
                    }
                    return ptSpr;
                }
                continue;
            }
            ptSpr = ptSpr.objNext;
            cSpriteGen = this;
        }
        return null;
    }
}
