package Extensions;

import Actions.CActExtension;
import Application.CEffectEx;
import Application.CRunApp;
import Conditions.CCndExtension;
import Expressions.CValue;
import Frame.CLayer;
import Objects.CObject;
import OpenGL.GLRenderer;
import Params.CParamExpression;
import Params.PARAM_OBJECT;
import Params.PARAM_SHORT;
import Params.PARAM_STRING;
import RunLoop.CCreateObjectInfo;
import RunLoop.CObjInfo;
import RunLoop.CRun;
import Services.CBinaryFile;
import Services.CFontInfo;
import Services.CRect;
import Services.CServices;
import Sprites.CMask;
import Sprites.CSprite;
import Sprites.CSpriteGen;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.profileinstaller.ProfileVerifier;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes13.dex */
public class CRunLayer extends CRunExtension {
    static final int ALT_DOWN = 5;
    static final int ALT_UP = 4;
    static final int X_DOWN = 1;
    static final int X_UP = 0;
    static final int Y_DOWN = 3;
    static final int Y_UP = 2;
    CValue expRet = new CValue(0);
    int holdFValue;
    int wCurrentLayer;

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return 12;
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        this.wCurrentLayer = this.ho.hoLayer;
        return false;
    }

    @Override // Extensions.CRunExtension
    public void destroyRunObject(boolean bFast) {
    }

    @Override // Extensions.CRunExtension
    public int handleRunObject() {
        return 2;
    }

    public void displayRunObject(Canvas c, Paint p) {
    }

    @Override // Extensions.CRunExtension
    public void pauseRunObject() {
    }

    @Override // Extensions.CRunExtension
    public void continueRunObject() {
    }

    public void saveBackground(Bitmap img) {
    }

    public void restoreBackground(Canvas c, Paint p) {
    }

    public void killBackground() {
    }

    @Override // Extensions.CRunExtension
    public CFontInfo getRunObjectFont() {
        return null;
    }

    @Override // Extensions.CRunExtension
    public void setRunObjectFont(CFontInfo fi, CRect rc) {
    }

    @Override // Extensions.CRunExtension
    public int getRunObjectTextColor() {
        return 0;
    }

    @Override // Extensions.CRunExtension
    public void setRunObjectTextColor(int rgb) {
    }

    @Override // Extensions.CRunExtension
    public CMask getRunObjectCollisionMask(int flags) {
        return null;
    }

    public Bitmap getRunObjectSurface() {
        return null;
    }

    @Override // Extensions.CRunExtension
    public void getZoneInfos() {
    }

    @Override // Extensions.CRunExtension
    public boolean condition(int num, CCndExtension cnd) {
        switch (num) {
            case 0:
                return cndAtBack(cnd);
            case 1:
                return cndAtFront(cnd);
            case 2:
                return cndAbove(cnd);
            case 3:
                return cndBelow(cnd);
            case 4:
                return cndBetween(cnd);
            case 5:
                return cndAtBackObj(cnd);
            case 6:
                return cndAtFrontObj(cnd);
            case 7:
                return cndAboveObj(cnd);
            case 8:
                return cndBelowObj(cnd);
            case 9:
                return cndBetweenObj(cnd);
            case 10:
                return cndIsLayerVisible(cnd);
            case 11:
                return cndIsLayerVisibleByName(cnd);
            default:
                return false;
        }
    }

    boolean cndAtBack(CCndExtension cnd) {
        int param1 = cnd.getParamExpression(this.rh, 0);
        return cndAtBackRout(param1);
    }

    boolean cndAtBackRout(int param1) {
        int nLayer = (this.wCurrentLayer * 2) + 1;
        CSpriteGen objAddr = this.ho.hoAdRunHeader.spriteGen;
        CSprite sprPtr = objAddr.firstSprite;
        while (sprPtr != null && (sprPtr.sprFlags & 32) != 0 && sprPtr.sprLayer < nLayer) {
            sprPtr = sprPtr.objNext;
        }
        if (sprPtr != null && sprPtr.sprLayer == nLayer) {
            CObject roPtr = sprPtr.sprExtraInfo;
            int FValue = (roPtr.hoCreationId << 16) + (roPtr.hoNumber & 65535);
            if (param1 == 0) {
                param1 = this.holdFValue;
            }
            return param1 == FValue;
        }
        return false;
    }

    boolean cndAtFront(CCndExtension cnd) {
        int param1 = cnd.getParamExpression(this.rh, 0);
        return cndAtFrontRout(param1);
    }

    boolean cndAtFrontRout(int param1) {
        int nLayer = (this.wCurrentLayer * 2) + 1;
        CSpriteGen objAddr = this.ho.hoAdRunHeader.spriteGen;
        CSprite sprPtr = objAddr.lastSprite;
        while (sprPtr != null && (sprPtr.sprFlags & 32) != 0 && sprPtr.sprLayer > nLayer) {
            sprPtr = sprPtr.objPrev;
        }
        if (sprPtr != null && sprPtr.sprLayer == nLayer) {
            CObject roPtr = sprPtr.sprExtraInfo;
            int FValue = (roPtr.hoCreationId << 16) + (roPtr.hoNumber & 65535);
            if (param1 == 0) {
                param1 = this.holdFValue;
            }
            return param1 == FValue;
        }
        return false;
    }

    boolean cndAbove(CCndExtension cnd) {
        int param1 = cnd.getParamExpression(this.rh, 0);
        int param2 = cnd.getParamExpression(this.rh, 1);
        return cndAboveRout(param1, param2);
    }

    boolean cndAboveRout(int param1, int param2) {
        int FValue1;
        int FValue2;
        CSprite sprPtr2 = null;
        if (param1 == 0) {
            param1 = this.holdFValue;
        }
        if (param2 == 0) {
            param2 = this.holdFValue;
        }
        for (CObject roPtr1 : this.ho.hoAdRunHeader.rhObjectList) {
            if (roPtr1 != null && param1 == (FValue1 = (roPtr1.hoCreationId << 16) + (roPtr1.hoNumber & 65535))) {
                CSprite sprPtr1 = roPtr1.roc.rcSprite;
                for (CObject roPtr2 : this.ho.hoAdRunHeader.rhObjectList) {
                    if (roPtr2 != null && FValue1 != (FValue2 = (roPtr2.hoCreationId << 16) + (roPtr2.hoNumber & 65535)) && param2 == FValue2) {
                        sprPtr2 = roPtr2.roc.rcSprite;
                        break;
                    }
                }
                if (sprPtr1 == null || sprPtr2 == null) {
                    break;
                    break;
                }
                if (sprPtr1.sprLayer != sprPtr2.sprLayer) {
                    return sprPtr1.sprLayer > sprPtr2.sprLayer;
                }
                if (sprPtr1.sprZOrder > sprPtr2.sprZOrder) {
                    return true;
                }
            }
        }
        return false;
    }

    boolean cndBelow(CCndExtension cnd) {
        int param1 = cnd.getParamExpression(this.rh, 0);
        int param2 = cnd.getParamExpression(this.rh, 1);
        return cndBelowRout(param1, param2);
    }

    boolean cndBelowRout(int param1, int param2) {
        int FValue1;
        CSprite sprPtr2 = null;
        if (param1 == 0) {
            param1 = this.holdFValue;
        }
        if (param2 == 0) {
            param2 = this.holdFValue;
        }
        for (CObject roPtr1 : this.ho.hoAdRunHeader.rhObjectList) {
            if (roPtr1 != null && param1 == (FValue1 = (roPtr1.hoCreationId << 16) + (roPtr1.hoNumber & 65535))) {
                CSprite sprPtr1 = roPtr1.roc.rcSprite;
                for (CObject roPtr2 : this.ho.hoAdRunHeader.rhObjectList) {
                    int FValue2 = (roPtr2.hoCreationId << 16) + (roPtr2.hoNumber & 65535);
                    if (FValue1 != FValue2 && param2 == FValue2) {
                        sprPtr2 = roPtr2.roc.rcSprite;
                        break;
                    }
                }
                if (sprPtr1 == null || sprPtr2 == null) {
                    break;
                    break;
                }
                if (sprPtr1.sprLayer != sprPtr2.sprLayer) {
                    return sprPtr1.sprLayer < sprPtr2.sprLayer;
                }
                if (sprPtr1.sprZOrder < sprPtr2.sprZOrder) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v7 */
    boolean cndBetween(CCndExtension cCndExtension) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        int paramExpression = cCndExtension.getParamExpression(this.rh, 0);
        boolean z4 = true;
        int paramExpression2 = cCndExtension.getParamExpression(this.rh, 1);
        int paramExpression3 = cCndExtension.getParamExpression(this.rh, 2);
        CSprite cSprite = null;
        CSprite cSprite2 = null;
        if (paramExpression == 0) {
            paramExpression = this.holdFValue;
        }
        if (paramExpression2 == 0) {
            paramExpression2 = this.holdFValue;
        }
        if (paramExpression3 == 0) {
            paramExpression3 = this.holdFValue;
        }
        boolean z5 = false;
        boolean z6 = false;
        CObject[] cObjectArr = this.ho.hoAdRunHeader.rhObjectList;
        int length = cObjectArr.length;
        int i = 0;
        while (i < length) {
            CObject cObject = cObjectArr[i];
            if (cObject == null) {
                z = z3;
                z2 = z4;
            } else {
                z = z3;
                z2 = z4;
                if (paramExpression == (cObject.hoCreationId << 16) + (cObject.hoNumber & 65535)) {
                    CSprite cSprite3 = cObject.roc.rcSprite;
                    CObject[] cObjectArr2 = this.ho.hoAdRunHeader.rhObjectList;
                    int length2 = cObjectArr2.length;
                    for (?? r13 = z; r13 < length2; r13++) {
                        CObject cObject2 = cObjectArr2[r13];
                        int i2 = (cObject2.hoCreationId << 16) + (cObject2.hoNumber & 65535);
                        if (paramExpression2 == i2) {
                            z5 = true;
                            cSprite = cObject2.roc.rcSprite;
                        }
                        if (paramExpression3 == i2) {
                            z6 = true;
                            cSprite2 = cObject2.roc.rcSprite;
                        }
                        if (z5 && z6) {
                            break;
                        }
                        paramExpression = paramExpression;
                    }
                    if (cSprite3 != null && cSprite != null && cSprite2 != null) {
                        int i3 = -1;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        for (CSprite cSprite4 = this.ho.hoAdRunHeader.spriteGen.firstSprite; cSprite4 != null; cSprite4 = cSprite4.objNext) {
                            if (cSprite4 == cSprite3) {
                                i5 = i6;
                                if (i4 != -1 && i3 != -1) {
                                    break;
                                }
                                i6++;
                            } else if (cSprite4 == cSprite) {
                                i4 = i6;
                                if (i5 != -1 && i3 != -1) {
                                    break;
                                }
                                i6++;
                            } else {
                                if (cSprite4 == cSprite2) {
                                    i3 = i6;
                                    if (i5 != -1 && i4 != -1) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i6++;
                            }
                        }
                        if ((i3 > i5 && i5 > i4) || (i4 > i5 && i5 > i3)) {
                            return z2;
                        }
                        return z;
                    }
                    return z;
                }
            }
            i++;
            z3 = z;
            z4 = z2;
            paramExpression = paramExpression;
        }
        return z3;
    }

    boolean cndAtBackObj(CCndExtension cnd) {
        PARAM_OBJECT param1 = cnd.getParamObject(this.rh, 0);
        return lyrProcessCondition(param1, null, 0);
    }

    boolean cndAtFrontObj(CCndExtension cnd) {
        PARAM_OBJECT param1 = cnd.getParamObject(this.rh, 0);
        return lyrProcessCondition(param1, null, 1);
    }

    boolean cndAboveObj(CCndExtension cnd) {
        PARAM_OBJECT param1 = cnd.getParamObject(this.rh, 0);
        PARAM_OBJECT param2 = cnd.getParamObject(this.rh, 1);
        return lyrProcessCondition(param1, param2, 2);
    }

    boolean cndBelowObj(CCndExtension cnd) {
        PARAM_OBJECT param1 = cnd.getParamObject(this.rh, 0);
        PARAM_OBJECT param2 = cnd.getParamObject(this.rh, 1);
        return lyrProcessCondition(param1, param2, 3);
    }

    boolean cndBetweenObj(CCndExtension cnd) {
        PARAM_OBJECT ObjectA = cnd.getParamObject(this.rh, 0);
        PARAM_OBJECT ObjectB = cnd.getParamObject(this.rh, 1);
        PARAM_OBJECT ObjectC = cnd.getParamObject(this.rh, 2);
        boolean IsBetween = false;
        if (lyrProcessCondition(ObjectA, ObjectB, 2) && lyrProcessCondition(ObjectA, ObjectC, 3)) {
            IsBetween = true;
        }
        if (!IsBetween) {
            lyrResetEventList(lyrGetOILfromEVP(ObjectA));
            if (lyrProcessCondition(ObjectA, ObjectB, 3) && lyrProcessCondition(ObjectA, ObjectC, 2)) {
                return true;
            }
            return IsBetween;
        }
        return IsBetween;
    }

    boolean cndIsLayerVisible(CCndExtension cnd) {
        int param1 = cnd.getParamExpression(this.rh, 0);
        if (param1 <= 0 || param1 > this.ho.hoAdRunHeader.rhFrame.nLayers) {
            return false;
        }
        CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[param1 - 1];
        return ((pLayer.dwOptions & 16) != 0 && (pLayer.dwOptions & 131072) == 0) || (pLayer.dwOptions & 262144) != 0;
    }

    int FindLayerByName(String pName) {
        if (pName != null) {
            for (int nLayer = 0; nLayer < this.ho.hoAdRunHeader.rhFrame.nLayers; nLayer++) {
                CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer];
                if (pLayer.pName != null && pName.compareToIgnoreCase(pLayer.pName) == 0) {
                    return nLayer + 1;
                }
            }
            return 0;
        }
        return 0;
    }

    boolean cndIsLayerVisibleByName(CCndExtension cnd) {
        String param1 = cnd.getParamExpString(this.rh, 0);
        int nLayer = FindLayerByName(param1);
        if (nLayer <= 0 || nLayer > this.ho.hoAdRunHeader.rhFrame.nLayers) {
            return false;
        }
        CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
        return ((pLayer.dwOptions & 16) != 0 && (pLayer.dwOptions & 131072) == 0) || (pLayer.dwOptions & 262144) != 0;
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
        switch (num) {
            case 0:
                actBackOne(act);
                break;
            case 1:
                actForwardOne(act);
                break;
            case 2:
                actSwap(act);
                break;
            case 3:
                actSetObj(act);
                break;
            case 4:
                actBringFront(act);
                break;
            case 5:
                actSendBack(act);
                break;
            case 6:
                actBackN(act);
                break;
            case 7:
                actForwardN(act);
                break;
            case 8:
                actReverse(act);
                break;
            case 9:
                actMoveAbove(act);
                break;
            case 10:
                actMoveBelow(act);
                break;
            case 11:
                actMoveToN(act);
                break;
            case 12:
                actSortByXUP(act);
                break;
            case 13:
                actSortByYUP(act);
                break;
            case 14:
                actSortByXDOWN(act);
                break;
            case 15:
                actSortByYDOWN(act);
                break;
            case 16:
                actBackOneObj(act);
                break;
            case 17:
                actForwardOneObj(act);
                break;
            case 18:
                actSwapObj(act);
                break;
            case 19:
                actBringFrontObj(act);
                break;
            case 20:
                actSendBackObj(act);
                break;
            case 21:
                actBackNObj(act);
                break;
            case 22:
                actForwardNObj(act);
                break;
            case 23:
                actMoveAboveObj(act);
                break;
            case 24:
                actMoveBelowObj(act);
                break;
            case 25:
                actMoveToNObj(act);
                break;
            case 26:
                actSortByALTUP(act);
                break;
            case 27:
                actSortByALTDOWN(act);
                break;
            case 28:
                actSetLayerX(act);
                break;
            case 29:
                actSetLayerY(act);
                break;
            case 30:
                actSetLayerXY(act);
                break;
            case 31:
                actShowLayer(act);
                break;
            case 32:
                actHideLayer(act);
                break;
            case 33:
                actSetLayerXByName(act);
                break;
            case 34:
                actSetLayerYByName(act);
                break;
            case 35:
                actSetLayerXYByName(act);
                break;
            case 36:
                actShowLayerByName(act);
                break;
            case 37:
                actHideLayerByName(act);
                break;
            case 38:
                actSetCurrentLayer(act);
                break;
            case 39:
                actSetCurrentLayerByName(act);
                break;
            case 40:
                actSetLayerCoefX(act);
                break;
            case 41:
                actSetLayerCoefY(act);
                break;
            case 42:
                actSetLayerCoefXByName(act);
                break;
            case 43:
                actSetLayerCoefYByName(act);
                break;
            case 44:
                actSetLayerEffect(act);
                break;
            case 45:
                actSetLayerEffectParam(act);
                break;
            case 46:
                actSetLayerEffectAlpha(act);
                break;
            case 47:
                actSetLayerEffectRGB(act);
                break;
            case 48:
                actSetLayerEffectByName(act);
                break;
            case 49:
                actSetLayerEffectParamByName(act);
                break;
            case 50:
                actSetLayerEffectAlphaByName(act);
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                actSetLayerEffectRGBByName(act);
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                actSetLayerEffectTextureParam(act);
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                actSetLayerEffectTextureParamByName(act);
                break;
        }
    }

    void actBackOne(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        actBackOneRout(param1);
    }

    void actBackOneRout(int param1) {
        CSprite sprPtr2;
        CSprite sprPtr1 = lyrGetSprite(param1);
        if (sprPtr1 != null && (sprPtr2 = sprPtr1.objPrev) != null && sprPtr1.sprLayer == sprPtr2.sprLayer) {
            lyrSwapThem(sprPtr1, sprPtr2, true);
        }
    }

    void actForwardOne(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        actForwardOneRout(param1);
    }

    void actForwardOneRout(int param1) {
        CSprite sprPtr2;
        CSprite sprPtr1 = lyrGetSprite(param1);
        if (sprPtr1 != null && (sprPtr2 = sprPtr1.objNext) != null && sprPtr1.sprLayer == sprPtr2.sprLayer) {
            lyrSwapThem(sprPtr1, sprPtr2, true);
        }
    }

    void actSwap(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        actSwapRout(param1, param2);
    }

    void actSwapRout(int param1, int param2) {
        CSprite sprPtr2;
        CSprite sprPtr1 = lyrGetSprite(param1);
        if (sprPtr1 != null && (sprPtr2 = lyrGetSprite(param2)) != null && sprPtr1.sprLayer == sprPtr2.sprLayer) {
            lyrSwapThem(sprPtr1, sprPtr2, true);
        }
    }

    void actSetObj(CActExtension act) {
        CObject roPtr = act.getParamObject(this.rh, 0);
        if (roPtr == null) {
            return;
        }
        this.holdFValue = lyrGetFVfromOIL(roPtr.hoOiList);
    }

    void actBringFront(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        actBringFront(param1);
    }

    void actBringFront(int param1) {
        CSprite pSpr;
        CSprite pSprNext;
        CSpriteGen ObjAddr = this.ho.hoAdRunHeader.spriteGen;
        if (ObjAddr.lastSprite != null && (pSpr = lyrGetSprite(param1)) != null) {
            while (pSpr != ObjAddr.lastSprite && (pSprNext = pSpr.objNext) != null && pSpr.sprLayer == pSprNext.sprLayer) {
                lyrSwapSpr(pSpr, pSprNext);
            }
            if ((pSpr.sprFlags & 128) == 0) {
                ObjAddr.activeSprite(pSpr, 1, null);
            }
        }
    }

    void actSendBack(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        actSendBackRout(param1);
    }

    void actSendBackRout(int param1) {
        CSprite pSpr;
        CSprite pSprPrev;
        CSpriteGen ObjAddr = this.ho.hoAdRunHeader.spriteGen;
        if (ObjAddr.firstSprite != null && (pSpr = lyrGetSprite(param1)) != null) {
            while (pSpr != ObjAddr.firstSprite && (pSprPrev = pSpr.objPrev) != null && pSpr.sprLayer == pSprPrev.sprLayer) {
                lyrSwapSpr(pSprPrev, pSpr);
            }
            if ((pSpr.sprFlags & 128) == 0) {
                ObjAddr.activeSprite(pSpr, 1, null);
            }
        }
    }

    void actBackN(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        actBackNRout(param1, param2);
    }

    void actBackNRout(int param1, int param2) {
        CSprite sprPtr1 = lyrGetSprite(param1);
        if (sprPtr1 != null) {
            for (int n = 0; n < param2; n++) {
                CSprite sprPtr2 = sprPtr1.objPrev;
                if (sprPtr2 != null && sprPtr1.sprLayer == sprPtr2.sprLayer) {
                    lyrSwapThem(sprPtr1, sprPtr2, true);
                } else {
                    return;
                }
            }
        }
    }

    void actForwardN(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        actForwardNRout(param1, param2);
    }

    void actForwardNRout(int param1, int param2) {
        CSprite sprPtr1 = lyrGetSprite(param1);
        if (sprPtr1 != null) {
            for (int n = 0; n < param2; n++) {
                CSprite sprPtr2 = sprPtr1.objNext;
                if (sprPtr2 != null && sprPtr1.sprLayer == sprPtr2.sprLayer) {
                    lyrSwapThem(sprPtr1, sprPtr2, true);
                } else {
                    return;
                }
            }
        }
    }

    void actReverse(CActExtension act) {
        CSprite sprPtr2;
        int nLayer = (this.wCurrentLayer * 2) + 1;
        CSpriteGen ObjAddr = this.ho.hoAdRunHeader.spriteGen;
        CSprite lastNext = ObjAddr.firstSprite;
        while (lastNext != null && (lastNext.sprFlags & 32) != 0 && lastNext.sprLayer < nLayer) {
            lastNext = lastNext.objNext;
        }
        if (lastNext == null || lastNext.sprLayer != nLayer) {
            return;
        }
        CSprite lastPrev = ObjAddr.lastSprite;
        while (lastPrev != null && (lastPrev.sprFlags & 32) != 0 && lastPrev.sprLayer > nLayer) {
            lastPrev = lastPrev.objNext;
        }
        if (lastPrev == null || lastPrev.sprLayer != nLayer || lastPrev == lastNext) {
            return;
        }
        do {
            CSprite sprPtr1 = lastNext;
            sprPtr2 = lastPrev;
            lastNext = sprPtr1.objNext;
            lastPrev = sprPtr2.objPrev;
            lyrSwapThem(sprPtr1, sprPtr2, true);
            if (lastNext == lastPrev || lastNext == sprPtr1) {
                return;
            }
        } while (lastNext != sprPtr2);
    }

    void actMoveAbove(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        actMoveAboveRout(param1, param2);
    }

    void actMoveAboveRout(int param1, int param2) {
        CSprite sprPtr2;
        CSprite pNextSpr;
        CSprite sprPtr1 = lyrGetSprite(param1);
        if (sprPtr1 != null && (sprPtr2 = lyrGetSprite(param2)) != null && sprPtr1.sprLayer == sprPtr2.sprLayer) {
            CSprite pSpr = sprPtr1.objNext;
            while (pSpr != null && pSpr != sprPtr2) {
                pSpr = pSpr.objNext;
            }
            if (pSpr != null) {
                do {
                    pNextSpr = sprPtr1.objNext;
                    if (pNextSpr == null) {
                        break;
                    } else {
                        lyrSwapSpr(sprPtr1, pNextSpr);
                    }
                } while (pNextSpr != sprPtr2);
                if ((sprPtr1.sprFlags & 128) == 0) {
                    this.ho.hoAdRunHeader.spriteGen.activeSprite(sprPtr1, 1, null);
                }
            }
        }
    }

    void actMoveBelow(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        actMoveBelowRout(param1, param2);
    }

    void actMoveBelowRout(int param1, int param2) {
        CSprite sprPtr2;
        CSprite pPrevSpr;
        CSprite sprPtr1 = lyrGetSprite(param1);
        if (sprPtr1 != null && (sprPtr2 = lyrGetSprite(param2)) != null && sprPtr1.sprLayer == sprPtr2.sprLayer) {
            CSprite pSpr = sprPtr1.objPrev;
            while (pSpr != null && pSpr != sprPtr2) {
                pSpr = pSpr.objPrev;
            }
            if (pSpr != null) {
                do {
                    pPrevSpr = sprPtr1.objPrev;
                    if (pPrevSpr == null) {
                        break;
                    } else {
                        lyrSwapSpr(sprPtr1, pPrevSpr);
                    }
                } while (pPrevSpr != sprPtr2);
                if ((sprPtr1.sprFlags & 128) == 0) {
                    this.ho.hoAdRunHeader.spriteGen.activeSprite(sprPtr1, 1, null);
                }
            }
        }
    }

    void actMoveToN(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        actMoveToNRout(param1, param2);
    }

    void actMoveToNRout(int param1, int param2) {
        CSprite pNextSpr;
        CSprite pPrevSpr;
        CSpriteGen ObjAddr = this.ho.hoAdRunHeader.spriteGen;
        int lvlCount = 0;
        CSprite sprPtr1 = lyrGetSprite(param1);
        if (sprPtr1 != null) {
            CSprite sprPtr2 = ObjAddr.firstSprite;
            while (sprPtr2 != null && sprPtr1.sprLayer != sprPtr2.sprLayer) {
                sprPtr2 = sprPtr2.objNext;
            }
            if (sprPtr2 == null || sprPtr1.sprLayer != sprPtr2.sprLayer) {
                return;
            }
            while (sprPtr2 != null) {
                lvlCount++;
                if (lvlCount != param2) {
                    sprPtr2 = sprPtr2.objNext;
                    if (sprPtr2 != null && sprPtr1.sprLayer != sprPtr2.sprLayer) {
                        sprPtr2 = null;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (sprPtr2 != null && sprPtr1 != sprPtr2) {
                CSprite pSpr = sprPtr1.objPrev;
                while (pSpr != null && pSpr != sprPtr2) {
                    pSpr = pSpr.objPrev;
                }
                if (pSpr != null) {
                    do {
                        pPrevSpr = sprPtr1.objPrev;
                        if (pPrevSpr == null) {
                            break;
                        } else {
                            lyrSwapSpr(sprPtr1, pPrevSpr);
                        }
                    } while (pPrevSpr != sprPtr2);
                    if ((sprPtr1.sprFlags & 128) == 0) {
                        ObjAddr.activeSprite(sprPtr1, 1, null);
                        return;
                    }
                    return;
                }
                do {
                    pNextSpr = sprPtr1.objNext;
                    if (pNextSpr == null) {
                        break;
                    } else {
                        lyrSwapSpr(sprPtr1, pNextSpr);
                    }
                } while (pNextSpr != sprPtr2);
                if ((sprPtr1.sprFlags & 128) == 0) {
                    ObjAddr.activeSprite(sprPtr1, 1, null);
                }
            }
        }
    }

    void actSortByXUP(CActExtension act) {
        lyrSortBy(0, 0, 0);
    }

    void actSortByYUP(CActExtension act) {
        lyrSortBy(2, 0, 0);
    }

    void actSortByXDOWN(CActExtension act) {
        lyrSortBy(1, 0, 0);
    }

    void actSortByYDOWN(CActExtension act) {
        lyrSortBy(3, 0, 0);
    }

    void actBackOneObj(CActExtension act) {
        CObject roPtr = act.getParamObject(this.rh, 0);
        if (roPtr == null) {
            return;
        }
        CObjInfo oilPtr = roPtr.hoOiList;
        actBackOneRout(lyrGetFVfromOIL(oilPtr));
    }

    void actForwardOneObj(CActExtension act) {
        CObject roPtr = act.getParamObject(this.rh, 0);
        if (roPtr == null) {
            return;
        }
        actForwardOneRout(lyrGetFVfromOIL(roPtr.hoOiList));
    }

    void actSwapObj(CActExtension act) {
        CObject roPtr = act.getParamObject(this.rh, 0);
        CObject roPtr2 = act.getParamObject(this.rh, 1);
        if (roPtr == null || roPtr2 == null) {
            return;
        }
        actSwapRout(lyrGetFVfromOIL(roPtr.hoOiList), lyrGetFVfromOIL(roPtr2.hoOiList));
    }

    void actBringFrontObj(CActExtension act) {
        CObject roPtr = act.getParamObject(this.rh, 0);
        if (roPtr == null) {
            return;
        }
        actBringFront(lyrGetFVfromOIL(roPtr.hoOiList));
    }

    void actSendBackObj(CActExtension act) {
        CObject roPtr = act.getParamObject(this.rh, 0);
        if (roPtr == null) {
            return;
        }
        actSendBackRout(lyrGetFVfromOIL(roPtr.hoOiList));
    }

    void actBackNObj(CActExtension act) {
        CObject roPtr = act.getParamObject(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        if (roPtr == null) {
            return;
        }
        actBackNRout(lyrGetFVfromOIL(roPtr.hoOiList), param2);
    }

    void actForwardNObj(CActExtension act) {
        CObject roPtr = act.getParamObject(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        if (roPtr == null) {
            return;
        }
        actForwardNRout(lyrGetFVfromOIL(roPtr.hoOiList), param2);
    }

    void actMoveAboveObj(CActExtension act) {
        CObject roPtr = act.getParamObject(this.rh, 0);
        CObject roPtr2 = act.getParamObject(this.rh, 1);
        if (roPtr == null || roPtr2 == null) {
            return;
        }
        actMoveAboveRout(lyrGetFVfromOIL(roPtr.hoOiList), lyrGetFVfromOIL(roPtr2.hoOiList));
    }

    void actMoveBelowObj(CActExtension act) {
        CObject roPtr = act.getParamObject(this.rh, 0);
        CObject roPtr2 = act.getParamObject(this.rh, 1);
        if (roPtr == null || roPtr2 == null) {
            return;
        }
        actMoveBelowRout(lyrGetFVfromOIL(roPtr.hoOiList), lyrGetFVfromOIL(roPtr2.hoOiList));
    }

    void actMoveToNObj(CActExtension act) {
        CObject roPtr = act.getParamObject(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        if (roPtr == null) {
            return;
        }
        actMoveToNRout(lyrGetFVfromOIL(roPtr.hoOiList), param2);
    }

    void actSortByALTUP(CActExtension act) {
        int param1 = act.getParamAltValue(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        lyrSortBy(4, param2, param1);
    }

    void actSortByALTDOWN(CActExtension act) {
        int param1 = act.getParamAltValue(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        lyrSortBy(5, param2, param1);
    }

    void actSetLayerX(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        if (param1 > 0 && param1 <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[param1 - 1];
            int newX = -param2;
            if (pLayer.x != newX || pLayer.dx != 0) {
                pLayer.dx = newX - pLayer.x;
                pLayer.dwOptions |= 65536;
                CRun cRun = this.ho.hoAdRunHeader;
                cRun.rh3Scrolling = (char) (cRun.rh3Scrolling | 2);
            }
        }
    }

    void actSetLayerY(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        if (param1 > 0 && param1 <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[param1 - 1];
            int newY = -param2;
            if (pLayer.y != newY || pLayer.dy != 0) {
                pLayer.dy = newY - pLayer.y;
                pLayer.dwOptions |= 65536;
                CRun cRun = this.ho.hoAdRunHeader;
                cRun.rh3Scrolling = (char) (cRun.rh3Scrolling | 2);
            }
        }
    }

    void actSetLayerXY(CActExtension act) {
        int nLayer = act.getParamExpression(this.rh, 0);
        int newX = act.getParamExpression(this.rh, 1) * (-1);
        int newY = act.getParamExpression(this.rh, 2) * (-1);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            if (pLayer.x != newX || pLayer.dx != 0 || pLayer.y != newY || pLayer.dy != 0) {
                pLayer.dx = newX - pLayer.x;
                pLayer.dy = newY - pLayer.y;
                pLayer.dwOptions |= 65536;
                CRun cRun = this.ho.hoAdRunHeader;
                cRun.rh3Scrolling = (char) (2 | cRun.rh3Scrolling);
            }
        }
    }

    void actShowLayer(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        if (param1 > 0 && param1 <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[param1 - 1];
            if ((pLayer.dwOptions & 16) == 0) {
                pLayer.dwOptions |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_NO_PROFILE_EMBEDDED;
                pLayer.dwOptions &= -131073;
                CRun cRun = this.ho.hoAdRunHeader;
                cRun.rh3Scrolling = (char) (cRun.rh3Scrolling | 2);
            }
        }
    }

    void actHideLayer(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        if (param1 > 0 && param1 <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[param1 - 1];
            if ((pLayer.dwOptions & 16) != 0) {
                pLayer.dwOptions |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                pLayer.dwOptions &= -262145;
                CRun cRun = this.ho.hoAdRunHeader;
                cRun.rh3Scrolling = (char) (cRun.rh3Scrolling | 2);
            }
        }
    }

    void actSetLayerXByName(CActExtension act) {
        String param1 = act.getParamExpString(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        int nLayer = FindLayerByName(param1);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            int newX = -param2;
            if (pLayer.x != newX || pLayer.dx != 0) {
                pLayer.dx = newX - pLayer.x;
                pLayer.dwOptions |= 65536;
                CRun cRun = this.ho.hoAdRunHeader;
                cRun.rh3Scrolling = (char) (cRun.rh3Scrolling | 2);
            }
        }
    }

    void actSetLayerYByName(CActExtension act) {
        String param1 = act.getParamExpString(this.rh, 0);
        int param2 = act.getParamExpression(this.rh, 1);
        int nLayer = FindLayerByName(param1);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            int newY = -param2;
            if (pLayer.y != newY || pLayer.dy != 0) {
                pLayer.dy = newY - pLayer.y;
                pLayer.dwOptions |= 65536;
                CRun cRun = this.ho.hoAdRunHeader;
                cRun.rh3Scrolling = (char) (cRun.rh3Scrolling | 2);
            }
        }
    }

    void actSetLayerXYByName(CActExtension act) {
        String param1 = act.getParamExpString(this.rh, 0);
        int newX = act.getParamExpression(this.rh, 1) * (-1);
        int newY = act.getParamExpression(this.rh, 2) * (-1);
        int nLayer = FindLayerByName(param1);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            if (pLayer.x != newX || pLayer.dx != 0 || pLayer.y != newY || pLayer.dy != 0) {
                pLayer.dx = newX - pLayer.x;
                pLayer.dy = newY - pLayer.y;
                pLayer.dwOptions |= 65536;
                CRun cRun = this.ho.hoAdRunHeader;
                cRun.rh3Scrolling = (char) (2 | cRun.rh3Scrolling);
            }
        }
    }

    void actShowLayerByName(CActExtension act) {
        String param1 = act.getParamExpString(this.rh, 0);
        int nLayer = FindLayerByName(param1);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            if ((pLayer.dwOptions & 16) == 0) {
                pLayer.dwOptions |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_NO_PROFILE_EMBEDDED;
                pLayer.dwOptions &= -131073;
                CRun cRun = this.ho.hoAdRunHeader;
                cRun.rh3Scrolling = (char) (cRun.rh3Scrolling | 2);
            }
        }
    }

    void actHideLayerByName(CActExtension act) {
        String param1 = act.getParamExpString(this.rh, 0);
        int nLayer = FindLayerByName(param1);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            if ((pLayer.dwOptions & 16) != 0) {
                pLayer.dwOptions |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                pLayer.dwOptions &= -262145;
                CRun cRun = this.ho.hoAdRunHeader;
                cRun.rh3Scrolling = (char) (cRun.rh3Scrolling | 2);
            }
        }
    }

    void actSetCurrentLayer(CActExtension act) {
        int nLayer = act.getParamExpression(this.rh, 0);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            this.wCurrentLayer = nLayer - 1;
        }
    }

    void actSetCurrentLayerByName(CActExtension act) {
        String name = act.getParamExpString(this.rh, 0);
        int nLayer = FindLayerByName(name);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            this.wCurrentLayer = nLayer - 1;
        }
    }

    void actSetLayerCoefX(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        float newCoef = (float) act.getParamExpDouble(this.rh, 1);
        if (param1 > 0 && param1 <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[param1 - 1];
            if (pLayer.xCoef != newCoef) {
                pLayer.xCoef = newCoef;
                pLayer.dwOptions &= -2;
                if (newCoef != 1.0f) {
                    pLayer.dwOptions = 1 | pLayer.dwOptions;
                }
            }
        }
    }

    void actSetLayerCoefY(CActExtension act) {
        int param1 = act.getParamExpression(this.rh, 0);
        float newCoef = (float) act.getParamExpDouble(this.rh, 1);
        if (param1 > 0 && param1 <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[param1 - 1];
            if (pLayer.yCoef != newCoef) {
                pLayer.yCoef = newCoef;
                pLayer.dwOptions &= -3;
                if (newCoef != 1.0f) {
                    pLayer.dwOptions |= 2;
                }
            }
        }
    }

    void actSetLayerCoefXByName(CActExtension act) {
        String param1 = act.getParamExpString(this.rh, 0);
        float newCoef = (float) act.getParamExpDouble(this.rh, 1);
        int nLayer = FindLayerByName(param1);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            if (pLayer.xCoef != newCoef) {
                pLayer.xCoef = newCoef;
                pLayer.dwOptions &= -2;
                if (newCoef != 1.0f) {
                    pLayer.dwOptions = 1 | pLayer.dwOptions;
                }
            }
        }
    }

    void actSetLayerCoefYByName(CActExtension act) {
        String param1 = act.getParamExpString(this.rh, 0);
        float newCoef = (float) act.getParamExpDouble(this.rh, 1);
        int nLayer = FindLayerByName(param1);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            if (pLayer.yCoef != newCoef) {
                pLayer.yCoef = newCoef;
                pLayer.dwOptions &= -3;
                if (newCoef != 1.0f) {
                    pLayer.dwOptions |= 2;
                }
            }
        }
    }

    void actSetLayerEffect(CActExtension act) {
        CLayer pLayer;
        int param1 = act.getParamExpression(this.rh, 0);
        if (param1 > 0 && param1 <= this.ho.hoAdRunHeader.rhFrame.nLayers && (pLayer = this.ho.hoAdRunHeader.rhFrame.layers[param1 - 1]) != null) {
            int effect = 0;
            pLayer.effectShader = -1;
            if (act.evtParams[1].code == 11) {
                effect = ((PARAM_SHORT) act.evtParams[1]).value;
            } else {
                String effectName = ((PARAM_STRING) act.evtParams[1]).string;
                if (effectName != null && !effectName.isEmpty()) {
                    effect = this.ho.hoAdRunHeader.rhApp.effectBank.getUniversalEffectIndex(effectName);
                }
            }
            if (effect >= 4096) {
                if (pLayer.checkOrCreateEffectIfNeeded(this.ho.hoAdRunHeader.rhApp, effect - 4096) != -1) {
                    effect = 13;
                    pLayer.effectShader = pLayer.effectEx.getIndexShader();
                } else {
                    effect = 0;
                }
            }
            pLayer.effect &= -4096;
            pLayer.effect |= effect;
            this.ho.hoAdRunHeader.rhFrame.checkLayerEffects();
        }
    }

    void actSetLayerEffectParam(CActExtension act) {
        CLayer pLayer;
        int paramIndex;
        int param1 = act.getParamExpression(this.rh, 0);
        if (param1 > 0 && param1 <= this.ho.hoAdRunHeader.rhFrame.nLayers && (pLayer = this.ho.hoAdRunHeader.rhFrame.layers[param1 - 1]) != null && (pLayer.effect & GLRenderer.BOP_MASK) == 13) {
            String paramName = act.getParamExpString(this.rh, 1);
            CValue paramValue = act.getParamValue(this.rh, 2);
            if (pLayer.effectEx != null && (paramIndex = pLayer.effectEx.getParamIndex(paramName)) != -1) {
                pLayer.effectEx.setParamValue(paramIndex, paramValue);
            }
        }
    }

    void actSetLayerEffectAlpha(CActExtension act) {
        CLayer pLayer;
        int param1 = act.getParamExpression(this.rh, 0);
        if (param1 > 0 && param1 <= this.ho.hoAdRunHeader.rhFrame.nLayers && (pLayer = this.ho.hoAdRunHeader.rhFrame.layers[param1 - 1]) != null) {
            int alpha = 255 - act.getParamExpression(this.rh, 1);
            if (alpha < 0) {
                alpha = 0;
            }
            if (alpha > 255) {
                alpha = 255;
            }
            int alphaPart = alpha << 24;
            switch (pLayer.effect & GLRenderer.BOP_MASK) {
                case 1:
                    pLayer.effect &= -4096;
                    pLayer.effect |= 4096;
                    pLayer.effectParam = alphaPart | ViewCompat.MEASURED_SIZE_MASK;
                    break;
                case 13:
                    CEffectEx effectEx = pLayer.effectEx;
                    if (effectEx != null) {
                        int rgba = effectEx.getRGBA();
                        effectEx.setRGBA((rgba & ViewCompat.MEASURED_SIZE_MASK) | alphaPart);
                        pLayer.effectParam = (16777215 & rgba) | alphaPart;
                    }
                    break;
                default:
                    int rgba2 = pLayer.effectParam;
                    if ((pLayer.effect & 4096) == 0) {
                        rgba2 = ViewCompat.MEASURED_SIZE_MASK;
                        pLayer.effect |= 4096;
                    }
                    pLayer.effectParam = (16777215 & rgba2) | alphaPart;
                    break;
            }
        }
    }

    void actSetLayerEffectRGB(CActExtension act) {
        CLayer pLayer;
        int param1 = act.getParamExpression(this.rh, 0);
        if (param1 > 0 && param1 <= this.ho.hoAdRunHeader.rhFrame.nLayers && (pLayer = this.ho.hoAdRunHeader.rhFrame.layers[param1 - 1]) != null) {
            int argb = act.getParamExpression(this.rh, 1);
            int i = pLayer.effect;
            int i2 = pLayer.effectParam;
            int rgbPart = CServices.swapRGB(16777215 & argb);
            switch (pLayer.effect & GLRenderer.BOP_MASK) {
                case 1:
                    int blendCoef = CServices.SemiTranspToAlpha(pLayer.effectParam) << 24;
                    pLayer.effect &= -4096;
                    pLayer.effect |= 4096;
                    pLayer.effectParam = blendCoef | rgbPart;
                    break;
                case 13:
                    CEffectEx effectEx = pLayer.effectEx;
                    if (effectEx != null) {
                        int rgba = effectEx.getRGBA();
                        effectEx.setRGBA((rgba & ViewCompat.MEASURED_STATE_MASK) | rgbPart);
                        pLayer.effectParam = ((-16777216) & rgba) | rgbPart;
                    }
                    break;
                default:
                    int blendCoef2 = pLayer.effectParam & ViewCompat.MEASURED_STATE_MASK;
                    if ((pLayer.effect & 4096) == 0) {
                        blendCoef2 = ViewCompat.MEASURED_STATE_MASK;
                        pLayer.effect |= 4096;
                    }
                    pLayer.effectParam = blendCoef2 | rgbPart;
                    break;
            }
        }
    }

    void actSetLayerEffectByName(CActExtension act) {
        String param1 = act.getParamExpString(this.rh, 0);
        int nLayer = FindLayerByName(param1);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            int effect = 0;
            pLayer.effectShader = -1;
            if (act.evtParams[1].code == 11) {
                effect = ((PARAM_SHORT) act.evtParams[1]).value;
            } else {
                String effectName = ((PARAM_STRING) act.evtParams[1]).string;
                if (effectName != null && !effectName.isEmpty()) {
                    effect = this.ho.hoAdRunHeader.rhApp.effectBank.getUniversalEffectIndex(effectName);
                }
            }
            if (effect >= 4096) {
                if (pLayer.checkOrCreateEffectIfNeeded(this.ho.hoAdRunHeader.rhApp, effect - 4096) != -1) {
                    effect = 13;
                    pLayer.effectShader = pLayer.effectEx.getIndexShader();
                } else {
                    effect = 0;
                }
            }
            pLayer.effect &= -4096;
            pLayer.effect |= effect;
            this.ho.hoAdRunHeader.rhFrame.checkLayerEffects();
        }
    }

    void actSetLayerEffectParamByName(CActExtension act) {
        CLayer pLayer;
        int paramIndex;
        String param1 = act.getParamExpString(this.rh, 0);
        int nLayer = FindLayerByName(param1);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers && (pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1]) != null && (pLayer.effect & GLRenderer.BOP_MASK) == 13) {
            String paramName = act.getParamExpString(this.rh, 1);
            CValue paramValue = act.getParamValue(this.rh, 2);
            if (pLayer.effectEx != null && (paramIndex = pLayer.effectEx.getParamIndex(paramName)) != -1) {
                pLayer.effectEx.setParamValue(paramIndex, paramValue);
            }
        }
    }

    void actSetLayerEffectAlphaByName(CActExtension act) {
        CLayer pLayer;
        String param1 = act.getParamExpString(this.rh, 0);
        int nLayer = FindLayerByName(param1);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers && (pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1]) != null) {
            int alpha = 255 - act.getParamExpression(this.rh, 1);
            if (alpha < 0) {
                alpha = 0;
            }
            if (alpha > 255) {
                alpha = 255;
            }
            int alphaPart = alpha << 24;
            switch (pLayer.effect & GLRenderer.BOP_MASK) {
                case 1:
                    pLayer.effect &= -4096;
                    pLayer.effect |= 4096;
                    pLayer.effectParam = alphaPart | ViewCompat.MEASURED_SIZE_MASK;
                    break;
                case 13:
                    CEffectEx effectEx = pLayer.effectEx;
                    if (effectEx != null) {
                        int rgba = effectEx.getRGBA();
                        effectEx.setRGBA((rgba & ViewCompat.MEASURED_SIZE_MASK) | alphaPart);
                        pLayer.effectParam = (16777215 & rgba) | alphaPart;
                    }
                    break;
                default:
                    int rgba2 = pLayer.effectParam;
                    if ((pLayer.effect & 4096) == 0) {
                        rgba2 = ViewCompat.MEASURED_SIZE_MASK;
                        pLayer.effect |= 4096;
                    }
                    pLayer.effectParam = (16777215 & rgba2) | alphaPart;
                    break;
            }
        }
    }

    void actSetLayerEffectRGBByName(CActExtension act) {
        CLayer pLayer;
        String param1 = act.getParamExpString(this.rh, 0);
        int nLayer = FindLayerByName(param1);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers && (pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1]) != null) {
            int argb = act.getParamExpression(this.rh, 1);
            int i = pLayer.effect;
            int i2 = pLayer.effectParam;
            int rgbPart = CServices.swapRGB(16777215 & argb);
            switch (pLayer.effect & GLRenderer.BOP_MASK) {
                case 1:
                    int blendCoef = CServices.SemiTranspToAlpha(pLayer.effectParam) << 24;
                    pLayer.effect &= -4096;
                    pLayer.effect |= 4096;
                    pLayer.effectParam = blendCoef | rgbPart;
                    break;
                case 13:
                    CEffectEx effectEx = pLayer.effectEx;
                    if (effectEx != null) {
                        int rgba = effectEx.getRGBA();
                        effectEx.setRGBA((rgba & ViewCompat.MEASURED_STATE_MASK) | rgbPart);
                        pLayer.effectParam = ((-16777216) & rgba) | rgbPart;
                    }
                    break;
                default:
                    int blendCoef2 = pLayer.effectParam & ViewCompat.MEASURED_STATE_MASK;
                    if ((pLayer.effect & 4096) == 0) {
                        blendCoef2 = ViewCompat.MEASURED_STATE_MASK;
                        pLayer.effect |= 4096;
                    }
                    pLayer.effectParam = blendCoef2 | rgbPart;
                    break;
            }
        }
    }

    void actSetLayerEffectTextureParam(CActExtension act) {
        CLayer pLayer;
        CEffectEx effect;
        String fileName;
        int paramIndex;
        CRunApp.HFile hfile;
        Bitmap img;
        int param1 = act.getParamExpression(this.rh, 0);
        if (param1 > 0 && param1 <= this.ho.hoAdRunHeader.rhFrame.nLayers && (pLayer = this.ho.hoAdRunHeader.rhFrame.layers[param1 - 1]) != null && (pLayer.effect & GLRenderer.BOP_MASK) == 13 && (effect = pLayer.effectEx) != null && (pLayer.effect & GLRenderer.BOP_MASK) == 13) {
            String paramName = act.getParamExpString(this.rh, 1);
            if (act.evtParams[1].code == 45) {
                fileName = this.ho.hoAdRunHeader.get_EventExpressionString((CParamExpression) act.evtParams[2]);
            } else {
                fileName = ((PARAM_STRING) act.evtParams[2]).string;
            }
            if (fileName != null && (paramIndex = effect.getParamIndex(paramName)) != -1 && (hfile = this.ho.hoAdRunHeader.rhApp.openHFile(fileName)) != null && (img = BitmapFactory.decodeStream(hfile.stream)) != null) {
                int imgHandle = this.ho.hoAdRunHeader.rhApp.imageBank.addImage(img, (short) 0, (short) 0, (short) 0, (short) 0, false);
                effect.setParamTexture(paramIndex, imgHandle);
            }
        }
    }

    void actSetLayerEffectTextureParamByName(CActExtension act) {
        CLayer pLayer;
        CEffectEx effect;
        String fileName;
        int paramIndex;
        CRunApp.HFile hfile;
        Bitmap img;
        String param1 = act.getParamExpString(this.rh, 0);
        int nLayer = FindLayerByName(param1);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers && (pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1]) != null && (pLayer.effect & GLRenderer.BOP_MASK) == 13 && (effect = pLayer.effectEx) != null && (pLayer.effect & GLRenderer.BOP_MASK) == 13) {
            String paramName = act.getParamExpString(this.rh, 1);
            if (act.evtParams[1].code == 45) {
                fileName = this.ho.hoAdRunHeader.get_EventExpressionString((CParamExpression) act.evtParams[2]);
            } else {
                fileName = ((PARAM_STRING) act.evtParams[2]).string;
            }
            if (fileName != null && (paramIndex = effect.getParamIndex(paramName)) != -1 && (hfile = this.ho.hoAdRunHeader.rhApp.openHFile(fileName)) != null && (img = BitmapFactory.decodeStream(hfile.stream)) != null) {
                int imgHandle = this.ho.hoAdRunHeader.rhApp.imageBank.addImage(img, (short) 0, (short) 0, (short) 0, (short) 0, false);
                effect.setParamTexture(paramIndex, imgHandle);
            }
        }
    }

    @Override // Extensions.CRunExtension
    public CValue expression(int num) {
        switch (num) {
            case 0:
                return expGetFV();
            case 1:
                return expGetTopFV();
            case 2:
                return expGetBottomFV();
            case 3:
                return expGetDesc();
            case 4:
                return expGetDesc10();
            case 5:
                return expGetNumLevels();
            case 6:
                return expGetLevel();
            case 7:
                return expGetLevelFV();
            case 8:
                return expGetLayerX();
            case 9:
                return expGetLayerY();
            case 10:
                return expGetLayerXByName();
            case 11:
                return expGetLayerYByName();
            case 12:
                return expGetLayerCount();
            case 13:
                return expGetLayerName();
            case 14:
                return expGetLayerIndex();
            case 15:
                return expGetCurrentLayer();
            case 16:
                return expGetLayerCoefX();
            case 17:
                return expGetLayerCoefY();
            case 18:
                return expGetLayerCoefXByName();
            case 19:
                return expGetLayerCoefYByName();
            case 20:
                return expGetLayerEffectParam();
            case 21:
                return expGetLayerEffectAlpha();
            case 22:
                return expGetLayerEffectRGB();
            case 23:
                return expGetLayerEffectParamByName();
            case 24:
                return expGetLayerEffectAlphaByName();
            case 25:
                return expGetLayerEffectRGBByName();
            default:
                return null;
        }
    }

    CValue expZeroOneParam() {
        this.ho.getExpParam();
        return new CValue(0);
    }

    CValue expGetFV() {
        int FValue = 0;
        String objName = this.ho.getExpParam().getString();
        if (objName.length() == 0) {
            this.expRet.forceInt(this.holdFValue);
            return this.expRet;
        }
        for (CObject roPtr : this.ho.hoAdRunHeader.rhObjectList) {
            CObjInfo oilPtr = roPtr.hoOiList;
            if (objName.compareToIgnoreCase(oilPtr.oilName) == 0) {
                FValue = (roPtr.hoCreationId << 16) + (roPtr.hoNumber & 65535);
                CSprite sprPtr = lyrGetSprite(FValue);
                if ((sprPtr.sprFlags & 32) == 0) {
                    break;
                }
                FValue = 0;
            }
        }
        this.expRet.forceInt(FValue);
        return this.expRet;
    }

    CValue expGetTopFV() {
        int nLayer = (this.wCurrentLayer * 2) + 1;
        for (CSprite sprPtr = this.ho.hoAdRunHeader.spriteGen.lastSprite; sprPtr != null && sprPtr.sprLayer >= nLayer; sprPtr = sprPtr.objPrev) {
            if (sprPtr.sprLayer == nLayer && (sprPtr.sprFlags & 32) == 0) {
                CObject roPtr = sprPtr.sprExtraInfo;
                this.expRet.forceInt((roPtr.hoCreationId << 16) + (roPtr.hoNumber & 65535));
                return this.expRet;
            }
        }
        this.expRet.forceInt(0);
        return this.expRet;
    }

    CValue expGetBottomFV() {
        int nLayer = (this.wCurrentLayer * 2) + 1;
        for (CSprite sprPtr = this.ho.hoAdRunHeader.spriteGen.firstSprite; sprPtr != null && sprPtr.sprLayer <= nLayer; sprPtr = sprPtr.objNext) {
            if (sprPtr.sprLayer == nLayer && (sprPtr.sprFlags & 32) == 0) {
                CObject roPtr = sprPtr.sprExtraInfo;
                this.expRet.forceInt((roPtr.hoCreationId << 16) + (roPtr.hoNumber & 65535));
                return this.expRet;
            }
        }
        this.expRet.forceInt(0);
        return this.expRet;
    }

    CValue expGetDesc() {
        int lvlN = this.ho.getExpParam().getInt();
        String ps = lyrGetList(lvlN, 1);
        this.expRet.forceString(ps);
        return this.expRet;
    }

    CValue expGetDesc10() {
        int lvlN = this.ho.getExpParam().getInt();
        String ps = lyrGetList(lvlN, 10);
        this.expRet.forceString(ps);
        return this.expRet;
    }

    CValue expGetNumLevels() {
        int nLayer = (this.wCurrentLayer * 2) + 1;
        int lvlCount = 0;
        for (CSprite sprPtr = this.ho.hoAdRunHeader.spriteGen.firstSprite; sprPtr != null && sprPtr.sprLayer <= nLayer; sprPtr = sprPtr.objNext) {
            if (sprPtr.sprLayer == nLayer && (sprPtr.sprFlags & 32) == 0) {
                lvlCount++;
            }
        }
        this.expRet.forceInt(lvlCount);
        return this.expRet;
    }

    CValue expGetLevel() {
        int nLayer = -1;
        int lvlCount = 1;
        int FindFixed = this.ho.getExpParam().getInt();
        if (FindFixed == 0) {
            FindFixed = this.holdFValue;
        }
        for (CSprite sprPtr = this.ho.hoAdRunHeader.spriteGen.firstSprite; sprPtr != null; sprPtr = sprPtr.objNext) {
            if ((sprPtr.sprLayer & 1) != 0) {
                if (nLayer != sprPtr.sprLayer) {
                    nLayer = sprPtr.sprLayer;
                    lvlCount = 1;
                }
                if ((sprPtr.sprFlags & 32) == 0) {
                    CObject roPtr = sprPtr.sprExtraInfo;
                    int FValue = (roPtr.hoCreationId << 16) + (roPtr.hoNumber & 65535);
                    if (FindFixed == FValue) {
                        this.expRet.forceInt(lvlCount);
                        return this.expRet;
                    }
                    lvlCount++;
                } else {
                    continue;
                }
            }
        }
        this.expRet.forceInt(0);
        return this.expRet;
    }

    CValue expGetLevelFV() {
        int nLayer = (this.wCurrentLayer * 2) + 1;
        int lvlCount = 1;
        int FValue = 0;
        int FindLevel = this.ho.getExpParam().getInt();
        for (CSprite sprPtr = this.ho.hoAdRunHeader.spriteGen.firstSprite; sprPtr != null && sprPtr.sprLayer <= nLayer; sprPtr = sprPtr.objNext) {
            if (sprPtr.sprLayer == nLayer) {
                int lvlCount2 = lvlCount + 1;
                if (FindLevel != lvlCount) {
                    lvlCount = lvlCount2;
                } else {
                    if ((sprPtr.sprFlags & 32) == 0) {
                        CObject roPtr = sprPtr.sprExtraInfo;
                        FValue = (roPtr.hoCreationId << 16) + (roPtr.hoNumber & 65535);
                        break;
                    }
                    lvlCount = lvlCount2 - 1;
                }
            }
        }
        this.expRet.forceInt(FValue);
        return this.expRet;
    }

    CValue expGetLayerX() {
        int nLayer = this.ho.getExpParam().getInt();
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            this.expRet.forceInt(-(pLayer.x + pLayer.dx));
            return this.expRet;
        }
        this.expRet.forceInt(0);
        return this.expRet;
    }

    CValue expGetLayerY() {
        int nLayer = this.ho.getExpParam().getInt();
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            this.expRet.forceInt(-(pLayer.y + pLayer.dy));
            return this.expRet;
        }
        this.expRet.forceInt(0);
        return this.expRet;
    }

    CValue expGetLayerXByName() {
        String pName = this.ho.getExpParam().getString();
        int nLayer = FindLayerByName(pName);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            this.expRet.forceInt(-(pLayer.x + pLayer.dx));
            return this.expRet;
        }
        this.expRet.forceInt(0);
        return this.expRet;
    }

    CValue expGetLayerYByName() {
        String pName = this.ho.getExpParam().getString();
        int nLayer = FindLayerByName(pName);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            this.expRet.forceInt(-(pLayer.y + pLayer.dy));
            return this.expRet;
        }
        this.expRet.forceInt(0);
        return this.expRet;
    }

    CValue expGetLayerCount() {
        this.expRet.forceInt(this.ho.hoAdRunHeader.rhFrame.nLayers);
        return this.expRet;
    }

    CValue expGetLayerName() {
        int nLayer = this.ho.getExpParam().getInt();
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            this.expRet.forceString(pLayer.pName);
            return this.expRet;
        }
        this.expRet.forceString("");
        return this.expRet;
    }

    CValue expGetLayerIndex() {
        String pName = this.ho.getExpParam().getString();
        this.expRet.forceInt(FindLayerByName(pName));
        return this.expRet;
    }

    CValue expGetCurrentLayer() {
        return new CValue(this.wCurrentLayer + 1);
    }

    CValue expGetLayerCoefX() {
        int nLayer = this.ho.getExpParam().getInt();
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            this.expRet.forceDouble(pLayer.xCoef);
            return this.expRet;
        }
        this.expRet.forceDouble(0.0d);
        return this.expRet;
    }

    CValue expGetLayerCoefY() {
        int nLayer = this.ho.getExpParam().getInt();
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            this.expRet.forceDouble(pLayer.yCoef);
            return this.expRet;
        }
        this.expRet.forceDouble(0.0d);
        return this.expRet;
    }

    CValue expGetLayerCoefXByName() {
        String pName = this.ho.getExpParam().getString();
        int nLayer = FindLayerByName(pName);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            this.expRet.forceDouble(pLayer.xCoef);
            return this.expRet;
        }
        this.expRet.forceDouble(0.0d);
        return this.expRet;
    }

    CValue expGetLayerCoefYByName() {
        String pName = this.ho.getExpParam().getString();
        int nLayer = FindLayerByName(pName);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            this.expRet.forceDouble(pLayer.yCoef);
            return this.expRet;
        }
        this.expRet.forceDouble(0.0d);
        return this.expRet;
    }

    CValue expGetLayerEffectParam() {
        int index;
        int nLayer = this.ho.getExpParam().getInt();
        String paramName = this.ho.getExpParam().getString();
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            if ((pLayer.effect & GLRenderer.BOP_MASK) == 13 && pLayer.effectEx != null && (index = pLayer.effectEx.getParamIndex(paramName)) != -1) {
                switch (pLayer.effectEx.getParamType(index)) {
                    case 0:
                    case 2:
                        this.expRet.forceInt(pLayer.effectEx.getParamInt(index));
                        break;
                    case 1:
                        this.expRet.forceDouble(pLayer.effectEx.getParamFloat(index));
                        break;
                }
                return this.expRet;
            }
        }
        this.expRet.forceInt(0);
        return this.expRet;
    }

    CValue expGetLayerEffectAlpha() {
        int alpha;
        int nLayer = this.ho.getExpParam().getInt();
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            int effect = pLayer.effect;
            int effectParam = pLayer.effectParam;
            if ((effect & GLRenderer.BOP_MASK) == 13 || (effect & 4096) != 0) {
                alpha = 255 - (effectParam >>> 24);
            } else if (effectParam == -1) {
                alpha = 0;
            } else {
                alpha = effectParam * 2;
            }
            this.expRet.forceInt(alpha);
            return this.expRet;
        }
        this.expRet.forceInt(0);
        return this.expRet;
    }

    CValue expGetLayerEffectRGB() {
        int argb;
        int nLayer = this.ho.getExpParam().getInt();
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            int effect = pLayer.effect;
            int effectParam = pLayer.effectParam;
            if (((effect & GLRenderer.BOP_MASK) >= 1 && (effect & GLRenderer.BOP_MASK) <= 13) || (effect & 4096) != 0) {
                argb = CServices.swapRGB(16777215 & effectParam);
            } else {
                argb = ViewCompat.MEASURED_SIZE_MASK;
            }
            this.expRet.forceInt(argb);
            return this.expRet;
        }
        this.expRet.forceInt(0);
        return this.expRet;
    }

    CValue expGetLayerEffectParamByName() {
        int index;
        String pName = this.ho.getExpParam().getString();
        String paramName = this.ho.getExpParam().getString();
        int nLayer = FindLayerByName(pName);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            if ((pLayer.effect & GLRenderer.BOP_MASK) == 13 && pLayer.effectEx != null && (index = pLayer.effectEx.getParamIndex(paramName)) != -1) {
                switch (pLayer.effectEx.getParamType(index)) {
                    case 0:
                    case 2:
                        this.expRet.forceInt(pLayer.effectEx.getParamInt(index));
                        break;
                    case 1:
                        this.expRet.forceDouble(pLayer.effectEx.getParamFloat(index));
                        break;
                }
                return this.expRet;
            }
        }
        this.expRet.forceInt(0);
        return this.expRet;
    }

    CValue expGetLayerEffectAlphaByName() {
        int alpha;
        String pName = this.ho.getExpParam().getString();
        int nLayer = FindLayerByName(pName);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            int effect = pLayer.effect;
            int effectParam = pLayer.effectParam;
            if ((effect & GLRenderer.BOP_MASK) == 13 || (effect & 4096) != 0) {
                alpha = 255 - (effectParam >>> 24);
            } else if (effectParam == -1) {
                alpha = 0;
            } else {
                alpha = effectParam * 2;
            }
            this.expRet.forceInt(alpha);
            return this.expRet;
        }
        this.expRet.forceInt(0);
        return this.expRet;
    }

    CValue expGetLayerEffectRGBByName() {
        int argb;
        String pName = this.ho.getExpParam().getString();
        int nLayer = FindLayerByName(pName);
        if (nLayer > 0 && nLayer <= this.ho.hoAdRunHeader.rhFrame.nLayers) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer - 1];
            int effect = pLayer.effect;
            int effectParam = pLayer.effectParam;
            if (((effect & GLRenderer.BOP_MASK) >= 1 && (effect & GLRenderer.BOP_MASK) <= 13) || (effect & 4096) != 0) {
                argb = CServices.swapRGB(16777215 & effectParam);
            } else {
                argb = ViewCompat.MEASURED_SIZE_MASK;
            }
            this.expRet.forceInt(argb);
            return this.expRet;
        }
        this.expRet.forceInt(0);
        return this.expRet;
    }

    void lyrSwapSpr(CSprite sp1, CSprite sp2) {
        if (sp1 == sp2 || sp1.sprLayer != sp2.sprLayer) {
            return;
        }
        CSpriteGen objAddr = this.ho.hoAdRunHeader.spriteGen;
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
                objAddr.firstSprite = sp2;
            }
            if (pNext2 == null) {
                objAddr.lastSprite = sp1;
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
                objAddr.firstSprite = sp1;
            }
            if (pNext1 == null) {
                objAddr.lastSprite = sp2;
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
            objAddr.firstSprite = sp2;
        }
        if (pPrev2 == null) {
            objAddr.firstSprite = sp1;
        }
        if (pNext1 == null) {
            objAddr.lastSprite = sp2;
        }
        if (pNext2 == null) {
            objAddr.lastSprite = sp1;
        }
    }

    boolean lyrSwapThem(CSprite sprPtr1, CSprite sprPtr2, boolean bRedraw) {
        lyrSwapSpr(sprPtr1, sprPtr2);
        if (bRedraw) {
            if ((sprPtr1.sprFlags & 128) == 0) {
                this.ho.hoAdRunHeader.spriteGen.activeSprite(sprPtr1, 1, null);
            }
            if ((sprPtr2.sprFlags & 128) == 0) {
                this.ho.hoAdRunHeader.spriteGen.activeSprite(sprPtr2, 1, null);
            }
        }
        return true;
    }

    CSprite lyrGetSprite(int fixedValue) {
        if (fixedValue == 0) {
            fixedValue = this.holdFValue;
        }
        for (CObject hoPtr : this.ho.hoAdRunHeader.rhObjectList) {
            if (hoPtr != null) {
                int fValue = (hoPtr.hoCreationId << 16) + hoPtr.hoNumber;
                if (fixedValue == fValue) {
                    return hoPtr.roc.rcSprite;
                }
            }
        }
        return null;
    }

    CObject lyrGetROfromFV(long fixedValue) {
        if (fixedValue == 0) {
            fixedValue = this.holdFValue;
        }
        for (CObject hoPtr : this.ho.hoAdRunHeader.rhObjectList) {
            if (hoPtr != null) {
                int fValue = (hoPtr.hoCreationId << 16) + (hoPtr.hoNumber & 65535);
                if (fixedValue == fValue) {
                    return hoPtr;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0140  */
    /* JADX WARN: Code duplicated, block: B:86:0x0147  */
    /* JADX WARN: Code duplicated, block: B:89:0x0151  */
    /* JADX WARN: Code duplicated, block: B:91:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x015f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0172  */
    /* JADX WARN: Code duplicated, block: B:94:0x0184  */
    /* JADX WARN: Code duplicated, block: B:96:0x0198 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x019a  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ae  */
    boolean lyrSortBy(int flag, int altDefaultVal, int altValue) {
        CSprite sprPrevFirst;
        CSprite sprNextLast;
        int spriteList_size;
        int n;
        CSprite sprTemp;
        boolean z;
        int nLayer = (((short) this.wCurrentLayer) * 2) + 1;
        CSpriteGen objAddr = this.ho.hoAdRunHeader.spriteGen;
        CSprite sprFirst = objAddr.firstSprite;
        while (sprFirst != null && ((sprFirst.sprFlags & 32) != 0 || sprFirst.sprLayer < nLayer)) {
            sprFirst = sprFirst.objNext;
        }
        if (sprFirst != null && sprFirst.sprLayer == nLayer) {
            CSprite sprLast = objAddr.lastSprite;
            while (sprLast != null && ((sprLast.sprFlags & 32) != 0 || sprLast.sprLayer > nLayer)) {
                sprLast = sprLast.objPrev;
            }
            if (sprLast == null || sprLast.sprLayer != nLayer || sprFirst == sprLast) {
                return false;
            }
            CSprite pSprite = sprFirst;
            ArrayList<CSortData> spriteList = new ArrayList<>();
            int i = 0;
            while (pSprite != null) {
                CSortData tmp = new CSortData();
                tmp.indexSprite = pSprite;
                if ((pSprite.sprFlags & 32) == 0) {
                    CObject hoPtr = pSprite.sprExtraInfo;
                    switch (flag) {
                        case 0:
                            sprLast = sprLast;
                            tmp.value = hoPtr.hoX;
                            tmp.greater = true;
                            break;
                        case 1:
                            sprLast = sprLast;
                            tmp.value = hoPtr.hoX;
                            tmp.greater = false;
                            break;
                        case 2:
                            sprLast = sprLast;
                            tmp.value = hoPtr.hoY;
                            tmp.greater = true;
                            break;
                        case 3:
                            sprLast = sprLast;
                            tmp.value = hoPtr.hoY;
                            tmp.greater = false;
                            break;
                        case 4:
                        case 5:
                            tmp.value = altDefaultVal;
                            if (hoPtr.rov != null && ((flag == 4 || flag == 5) && altValue < hoPtr.rov.rvValues.length && hoPtr.rov.rvValues[altValue] != null)) {
                                if (hoPtr.rov.rvValues[altValue].type == 0) {
                                    tmp.value = hoPtr.rov.rvValues[altValue].intValue;
                                } else {
                                    tmp.value = (int) hoPtr.rov.rvValues[altValue].doubleValue;
                                }
                            }
                            tmp.greater = flag == 4;
                            break;
                        default:
                            sprLast = sprLast;
                            break;
                    }
                } else {
                    sprLast = sprLast;
                    switch (flag) {
                        case 0:
                            tmp.value = pSprite.sprX;
                            tmp.greater = true;
                            break;
                        case 1:
                            tmp.value = pSprite.sprX;
                            tmp.greater = false;
                            break;
                        case 2:
                            tmp.value = pSprite.sprY;
                            tmp.greater = true;
                            break;
                        case 3:
                            tmp.value = pSprite.sprY;
                            tmp.greater = false;
                            break;
                        case 4:
                        case 5:
                            tmp.value = altDefaultVal;
                            tmp.greater = flag == 4;
                            break;
                    }
                }
                spriteList.add(tmp);
                if ((pSprite.sprFlags & 144) != 0) {
                    z = true;
                } else {
                    z = true;
                    objAddr.activeSprite(pSprite, 1, null);
                }
                sprLast = sprLast;
                if (pSprite != sprLast) {
                    pSprite = pSprite.objNext;
                    i++;
                } else {
                    Collections.sort(spriteList);
                    sprPrevFirst = null;
                    if (sprFirst != objAddr.firstSprite) {
                        sprPrevFirst = sprFirst.objPrev;
                    }
                    sprNextLast = null;
                    if (sprLast != objAddr.lastSprite) {
                        sprNextLast = sprLast.objNext;
                    }
                    spriteList_size = spriteList.size();
                    for (n = 0; n < spriteList_size; n++) {
                        sprTemp = spriteList.get(n).indexSprite;
                        if (n == 0) {
                            if (sprPrevFirst == null) {
                                objAddr.firstSprite = sprTemp;
                                sprTemp.objPrev = null;
                                sprTemp.objNext = spriteList.get(n + 1).indexSprite;
                            } else {
                                sprTemp.objPrev = sprPrevFirst;
                                sprPrevFirst.objNext = sprTemp;
                                sprTemp.objNext = spriteList.get(n + 1).indexSprite;
                            }
                        } else {
                            sprTemp.objPrev = spriteList.get(n - 1).indexSprite;
                            if (n + 1 == spriteList.size()) {
                                sprTemp.objNext = spriteList.get(n + 1).indexSprite;
                            } else if (sprNextLast == null) {
                                sprTemp.objNext = null;
                                objAddr.lastSprite = spriteList.get(n).indexSprite;
                            } else {
                                sprTemp.objNext = sprNextLast;
                                sprNextLast.objPrev = sprTemp;
                            }
                        }
                    }
                    return false;
                }
            }
            Collections.sort(spriteList);
            sprPrevFirst = null;
            if (sprFirst != objAddr.firstSprite) {
                sprPrevFirst = sprFirst.objPrev;
            }
            sprNextLast = null;
            if (sprLast != objAddr.lastSprite) {
                sprNextLast = sprLast.objNext;
            }
            spriteList_size = spriteList.size();
            while (n < spriteList_size) {
                sprTemp = spriteList.get(n).indexSprite;
                if (n == 0) {
                    if (sprPrevFirst == null) {
                        objAddr.firstSprite = sprTemp;
                        sprTemp.objPrev = null;
                        sprTemp.objNext = spriteList.get(n + 1).indexSprite;
                    } else {
                        sprTemp.objPrev = sprPrevFirst;
                        sprPrevFirst.objNext = sprTemp;
                        sprTemp.objNext = spriteList.get(n + 1).indexSprite;
                    }
                } else {
                    sprTemp.objPrev = spriteList.get(n - 1).indexSprite;
                    if (n + 1 == spriteList.size()) {
                        sprTemp.objNext = spriteList.get(n + 1).indexSprite;
                    } else if (sprNextLast == null) {
                        sprTemp.objNext = null;
                        objAddr.lastSprite = spriteList.get(n).indexSprite;
                    } else {
                        sprTemp.objNext = sprNextLast;
                        sprNextLast.objPrev = sprTemp;
                    }
                }
            }
            return false;
        }
        return false;
    }

    String lyrGetList(int lvlStart, int iteration) {
        String szList = "Lvl\tName\tFV\n\n";
        int nLayer = (this.wCurrentLayer * 2) + 1;
        CSpriteGen objAddr = this.ho.hoAdRunHeader.spriteGen;
        int lvlCount = 0;
        CSprite sprPtr = objAddr.firstSprite;
        while (sprPtr != null && (sprPtr.sprFlags & 32) != 0 && sprPtr.sprLayer < nLayer) {
            sprPtr = sprPtr.objNext;
        }
        if (sprPtr != null && sprPtr.sprLayer == nLayer) {
            while (sprPtr != null && sprPtr.sprLayer == nLayer) {
                lvlCount++;
                if (lvlCount >= lvlStart + iteration) {
                    break;
                }
                if (lvlCount >= lvlStart) {
                    if ((sprPtr.sprFlags & 32) == 0) {
                        CObject hoPtr = sprPtr.sprExtraInfo;
                        CObjInfo oilPtr = hoPtr.hoOiList;
                        int fValue = (hoPtr.hoCreationId << 16) + (hoPtr.hoNumber & 65535);
                        StringBuffer buffer = new StringBuffer(Integer.toString(lvlCount));
                        buffer.append('\t');
                        buffer.append(oilPtr.oilName);
                        buffer.append('\t');
                        buffer.append(Integer.toString(fValue));
                        buffer.append('\n');
                        szList = szList + ((Object) buffer);
                    } else {
                        lvlCount--;
                    }
                }
                sprPtr = sprPtr.objNext;
            }
        }
        return szList;
    }

    int lyrGetFVfromEVP(PARAM_OBJECT evp) {
        CObject hoPtr;
        CObjInfo oilPtr = this.ho.hoAdRunHeader.rhOiList[evp.oiList];
        if (oilPtr.oilCurrentOi != -1) {
            hoPtr = this.ho.hoAdRunHeader.rhObjectList[oilPtr.oilCurrentOi];
        } else if (oilPtr.oilObject >= 0) {
            hoPtr = this.ho.hoAdRunHeader.rhObjectList[oilPtr.oilObject];
        } else {
            return 0;
        }
        return (hoPtr.hoCreationId << 16) + (hoPtr.hoNumber & 65535);
    }

    CObject lyrGetROfromEVP(PARAM_OBJECT evp) {
        CObjInfo oilPtr = this.ho.hoAdRunHeader.rhOiList[evp.oiList];
        if (oilPtr.oilEventCount == this.ho.hoAdRunHeader.rhEvtProg.rh2EventCount) {
            return this.ho.hoAdRunHeader.rhObjectList[oilPtr.oilListSelected];
        }
        if (oilPtr.oilObject >= 0) {
            return this.ho.hoAdRunHeader.rhObjectList[oilPtr.oilObject];
        }
        return null;
    }

    CObjInfo lyrGetOILfromEVP(PARAM_OBJECT evp) {
        if (evp.oiList < 0) {
            return null;
        }
        return this.ho.hoAdRunHeader.rhOiList[evp.oiList];
    }

    int lyrGetFVfromOIL(CObjInfo oilPtr) {
        CObject hoPtr;
        if (oilPtr.oilEventCount == this.ho.hoAdRunHeader.rhEvtProg.rh2EventCount) {
            hoPtr = this.ho.hoAdRunHeader.rhObjectList[oilPtr.oilListSelected];
        } else if (oilPtr.oilObject >= 0) {
            hoPtr = this.ho.hoAdRunHeader.rhObjectList[oilPtr.oilObject];
        } else {
            return 0;
        }
        return (hoPtr.hoCreationId << 16) + (hoPtr.hoNumber & 65535);
    }

    void lyrResetEventList(CObjInfo oilPtr) {
        if (oilPtr.oilEventCount == this.ho.hoAdRunHeader.rhEvtProg.rh2EventCount) {
            oilPtr.oilEventCount = -1;
        }
    }

    boolean lyrProcessCondition(PARAM_OBJECT param1, PARAM_OBJECT param2, int cond) {
        int Loop2;
        boolean DoLevel2;
        int Loop3;
        short j;
        int Loop4;
        boolean DoLevel3;
        int Loop5;
        short j2;
        PARAM_OBJECT param_object = param2;
        CObjInfo oilPtr1 = lyrGetOILfromEVP(param1);
        if (oilPtr1 == null) {
            return false;
        }
        CObject cObjectLyrGetROfromEVP = lyrGetROfromEVP(param1);
        CObject roPtr1 = cObjectLyrGetROfromEVP;
        if (cObjectLyrGetROfromEVP == null) {
            return false;
        }
        CObjInfo oilPtr2 = null;
        CObject roPtr2 = null;
        if (param_object != null) {
            oilPtr2 = lyrGetOILfromEVP(param_object);
            CObject cObjectLyrGetROfromEVP2 = lyrGetROfromEVP(param_object);
            roPtr2 = cObjectLyrGetROfromEVP2;
            if (cObjectLyrGetROfromEVP2 == null) {
                return false;
            }
        }
        short RootObj = -1;
        short NumCount = 0;
        boolean bPassed = false;
        short roTempNumber = 0;
        if (oilPtr1.oilEventCount == this.ho.hoAdRunHeader.rhEvtProg.rh2EventCount) {
            if (param_object != null) {
                int FValue1 = lyrGetFVfromOIL(lyrGetOILfromEVP(param1));
                short i = 1;
                while (i <= oilPtr1.oilNumOfSelected) {
                    int FValue2 = lyrGetFVfromOIL(lyrGetOILfromEVP(param_object));
                    CObject roPtr3 = roPtr2;
                    if (oilPtr2.oilEventCount == this.ho.hoAdRunHeader.rhEvtProg.rh2EventCount) {
                        Loop4 = oilPtr2.oilNumOfSelected;
                        DoLevel3 = true;
                    } else {
                        Loop4 = oilPtr2.oilNObjects;
                        DoLevel3 = false;
                    }
                    short NumCount2 = NumCount;
                    short NumCount3 = 1;
                    int FValue3 = FValue2;
                    CObject roPtr4 = roPtr3;
                    boolean bMatch = false;
                    while (NumCount3 <= Loop4) {
                        boolean lReturn = doCondition(cond, FValue1, FValue3);
                        if (lReturn) {
                            bMatch = true;
                        }
                        if (DoLevel3) {
                            Loop5 = Loop4;
                            int Loop6 = roPtr4.hoNextSelected;
                            j2 = NumCount3;
                            if (Loop6 > -1) {
                                CObject roPtr5 = this.ho.hoAdRunHeader.rhObjectList[roPtr4.hoNextSelected];
                                FValue3 = (roPtr5.hoCreationId << 16) + (roPtr5.hoNumber & 65535);
                                roPtr4 = roPtr5;
                            }
                        } else {
                            Loop5 = Loop4;
                            j2 = NumCount3;
                            int Loop7 = roPtr4.hoNumNext;
                            if (Loop7 > -1) {
                                CObject roPtr6 = this.ho.hoAdRunHeader.rhObjectList[roPtr4.hoNumNext];
                                FValue3 = (roPtr6.hoCreationId << 16) + (roPtr6.hoNumber & 65535);
                                roPtr4 = roPtr6;
                            }
                        }
                        NumCount3 = (short) (j2 + 1);
                        Loop4 = Loop5;
                    }
                    if (bMatch) {
                        NumCount = (short) (NumCount2 + 1);
                        if (RootObj == -1) {
                            RootObj = roPtr1.hoNumber;
                        } else {
                            CObject roTempPtr = this.ho.hoAdRunHeader.rhObjectList[roTempNumber];
                            roTempPtr.hoNextSelected = roPtr1.hoNumber;
                            RootObj = RootObj;
                        }
                        roTempNumber = roPtr1.hoNumber;
                        bPassed = true;
                    } else {
                        NumCount = NumCount2;
                    }
                    short RootObj2 = RootObj;
                    if (roPtr1.hoNextSelected > -1) {
                        CObject roPtr7 = this.ho.hoAdRunHeader.rhObjectList[roPtr1.hoNextSelected];
                        FValue1 = (roPtr7.hoCreationId << 16) + (roPtr7.hoNumber & 65535);
                        roPtr1 = roPtr7;
                    }
                    i = (short) (i + 1);
                    roPtr2 = roPtr4;
                    RootObj = RootObj2;
                }
            } else {
                int FValue4 = lyrGetFVfromOIL(lyrGetOILfromEVP(param1));
                short i2 = 1;
                while (i2 <= oilPtr1.oilNumOfSelected) {
                    boolean lReturn2 = doCondition(cond, FValue4, -1);
                    if (lReturn2) {
                        bPassed = true;
                        short NumCount4 = (short) (NumCount + 1);
                        if (RootObj == -1) {
                            RootObj = roPtr1.hoNumber;
                        } else {
                            CObject roTempPtr2 = this.ho.hoAdRunHeader.rhObjectList[roTempNumber];
                            roTempPtr2.hoNextSelected = roPtr1.hoNumber;
                            RootObj = RootObj;
                        }
                        roTempNumber = roPtr1.hoNumber;
                        NumCount = NumCount4;
                    }
                    short RootObj3 = RootObj;
                    if (roPtr1.hoNextSelected > -1) {
                        CObject roPtr8 = this.ho.hoAdRunHeader.rhObjectList[roPtr1.hoNextSelected];
                        FValue4 = (roPtr8.hoCreationId << 16) + (roPtr8.hoNumber & 65535);
                        roPtr1 = roPtr8;
                    }
                    i2 = (short) (i2 + 1);
                    roPtr2 = roPtr2;
                    RootObj = RootObj3;
                }
            }
        } else {
            CObject roPtr9 = roPtr2;
            if (param_object != null) {
                int FValue5 = lyrGetFVfromOIL(lyrGetOILfromEVP(param1));
                short i3 = 1;
                int FValue6 = FValue5;
                CObject roPtr10 = roPtr9;
                while (i3 <= oilPtr1.oilNObjects) {
                    boolean bMatch2 = false;
                    int FValue7 = lyrGetFVfromOIL(lyrGetOILfromEVP(param_object));
                    if (oilPtr2.oilEventCount == this.ho.hoAdRunHeader.rhEvtProg.rh2EventCount) {
                        Loop2 = oilPtr2.oilNumOfSelected;
                        DoLevel2 = true;
                    } else {
                        Loop2 = oilPtr2.oilNObjects;
                        DoLevel2 = false;
                    }
                    CObjInfo oilPtr3 = oilPtr2;
                    short j3 = 1;
                    while (j3 <= Loop2) {
                        boolean lReturn3 = doCondition(cond, FValue6, FValue7);
                        if (lReturn3) {
                            bMatch2 = true;
                        }
                        if (DoLevel2) {
                            Loop3 = Loop2;
                            int Loop8 = roPtr10.hoNextSelected;
                            j = j3;
                            if (Loop8 > -1) {
                                CObject roPtr11 = this.ho.hoAdRunHeader.rhObjectList[roPtr10.hoNextSelected];
                                FValue7 = (roPtr11.hoCreationId << 16) + (roPtr11.hoNumber & 65535);
                                roPtr10 = roPtr11;
                            }
                        } else {
                            Loop3 = Loop2;
                            j = j3;
                            int Loop9 = roPtr10.hoNumNext;
                            if (Loop9 > -1) {
                                CObject roPtr12 = this.ho.hoAdRunHeader.rhObjectList[roPtr10.hoNumNext];
                                FValue7 = (roPtr12.hoCreationId << 16) + (roPtr12.hoNumber & 65535);
                                roPtr10 = roPtr12;
                            }
                        }
                        j3 = (short) (j + 1);
                        Loop2 = Loop3;
                    }
                    if (bMatch2) {
                        short NumCount5 = (short) (NumCount + 1);
                        if (RootObj == -1) {
                            RootObj = roPtr1.hoNumber;
                        } else {
                            CObject roTempPtr3 = this.ho.hoAdRunHeader.rhObjectList[roTempNumber];
                            roTempPtr3.hoNextSelected = roPtr1.hoNumber;
                        }
                        bPassed = true;
                        roTempNumber = roPtr1.hoNumber;
                        NumCount = NumCount5;
                    }
                    if (roPtr1.hoNumNext > -1) {
                        CObject roPtr13 = this.ho.hoAdRunHeader.rhObjectList[roPtr1.hoNumNext];
                        FValue6 = (roPtr13.hoCreationId << 16) + roPtr13.hoNumber;
                        roPtr1 = roPtr13;
                    }
                    i3 = (short) (i3 + 1);
                    param_object = param2;
                    oilPtr2 = oilPtr3;
                }
            } else {
                int FValue8 = lyrGetFVfromOIL(lyrGetOILfromEVP(param1));
                int FValue9 = FValue8;
                for (short i4 = 1; i4 <= FValue1; i4 = (short) (i4 + 1)) {
                    boolean lReturn4 = doCondition(cond, FValue9, -1);
                    if (lReturn4) {
                        NumCount = (short) (NumCount + 1);
                        if (RootObj == -1) {
                            RootObj = roPtr1.hoNumber;
                        } else {
                            CObject roTempPtr4 = this.ho.hoAdRunHeader.rhObjectList[roTempNumber];
                            roTempPtr4.hoNextSelected = roPtr1.hoNumber;
                        }
                        roTempNumber = roPtr1.hoNumber;
                        bPassed = true;
                    }
                    if (roPtr1.hoNumNext > -1) {
                        roPtr1 = this.ho.hoAdRunHeader.rhObjectList[roPtr1.hoNumNext];
                        FValue9 = (roPtr1.hoCreationId << 16) + (roPtr1.hoNumber & 65535);
                    }
                }
            }
        }
        oilPtr1.oilListSelected = RootObj;
        oilPtr1.oilNumOfSelected = NumCount;
        if (bPassed) {
            oilPtr1.oilEventCount = this.ho.hoAdRunHeader.rhEvtProg.rh2EventCount;
            CObject roTempPtr5 = this.ho.hoAdRunHeader.rhObjectList[roTempNumber];
            roTempPtr5.hoNextSelected = Short.MIN_VALUE;
        }
        return bPassed;
    }

    boolean doCondition(int cond, int param1, int param2) {
        switch (cond) {
            case 0:
                return cndAtBackRout(param1);
            case 1:
                return cndAtFrontRout(param1);
            case 2:
                return cndAboveRout(param1, param2);
            case 3:
                return cndBelowRout(param1, param2);
            default:
                return false;
        }
    }
}
