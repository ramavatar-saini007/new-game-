package Params;

import Application.CRunApp;
import Banks.CImageInfo;
import Movements.CMove;
import Objects.CObject;
import RunLoop.CRun;
import RunLoop.CRunMBase;

/* JADX INFO: loaded from: classes11.dex */
public abstract class CPosition extends CParam {
    public static final short CPF_ACTION = 2;
    public static final short CPF_DEFAULTDIR = 8;
    public static final short CPF_DIRECTION = 1;
    public static final short CPF_INITIALDIR = 4;
    public short posAngle;
    public int posDir;
    public short posFlags;
    public short posLayer;
    public short posOINUMParent;
    public short posOiList;
    public short posSlope;
    public short posTypeParent;
    public short posX;
    public short posY;

    @Override // Params.CParam
    public abstract void load(CRunApp cRunApp);

    public boolean read_Position(CRun rhPtr, int getDir, CPositionInfo pInfo) {
        pInfo.layer = -1;
        if (this.posOINUMParent == -1) {
            if (getDir != 0) {
                pInfo.dir = -1;
                if ((this.posFlags & 8) == 0) {
                    pInfo.dir = rhPtr.get_Direction(this.posDir);
                }
            }
            pInfo.x = this.posX;
            pInfo.y = this.posY;
            int nLayer = this.posLayer;
            if (nLayer > rhPtr.rhFrame.nLayers - 1) {
                nLayer = rhPtr.rhFrame.nLayers - 1;
            }
            pInfo.layer = nLayer;
            pInfo.bRepeat = false;
        } else {
            rhPtr.rhEvtProg.rh2EnablePick = false;
            CObject pHo = rhPtr.rhEvtProg.get_CurrentObjects(this.posOiList);
            pInfo.bRepeat = rhPtr.rhEvtProg.repeatFlag;
            if (pHo == null) {
                return false;
            }
            pInfo.x = pHo.hoX;
            pInfo.y = pHo.hoY;
            pInfo.layer = pHo.hoLayer;
            if ((this.posFlags & 2) != 0 && (pHo.hoOEFlags & 32) != 0 && pHo.roc.rcImage >= 0) {
                float angle = pHo.roc.rcAngle;
                CRunMBase pMBase = null;
                if (rhPtr.rh4Box2DObject.booleanValue()) {
                    pMBase = rhPtr.GetMBase(pHo);
                }
                if (pMBase != null) {
                    angle = pMBase.getAngle();
                    if (angle == 1.2345679f) {
                        angle = pHo.roc.rcAngle;
                    }
                }
                CImageInfo ifo = rhPtr.rhApp.imageBank.getImageInfoEx(pHo.roc.rcImage, angle, pHo.roc.rcScaleX, pHo.roc.rcScaleY);
                if (ifo != null) {
                    pInfo.x += ifo.xAP - ifo.xSpot;
                    pInfo.y += ifo.yAP - ifo.ySpot;
                }
            }
            if ((this.posFlags & 1) != 0) {
                int dir = (this.posAngle + rhPtr.getDir(pHo)) & 31;
                int px = CMove.getDeltaX(this.posSlope, dir);
                int py = CMove.getDeltaY(this.posSlope, dir);
                pInfo.x += px;
                pInfo.y += py;
            } else {
                pInfo.x += this.posX;
                pInfo.y += this.posY;
            }
            if ((getDir & 1) != 0) {
                if ((this.posFlags & 8) != 0) {
                    pInfo.dir = -1;
                } else if ((this.posFlags & 4) != 0) {
                    pInfo.dir = rhPtr.getDir(pHo);
                } else {
                    pInfo.dir = rhPtr.get_Direction(this.posDir);
                }
            }
        }
        return (getDir & 2) == 0 || (pInfo.x >= rhPtr.rh3XMinimumKill && pInfo.x <= rhPtr.rh3XMaximumKill && pInfo.y >= rhPtr.rh3YMinimumKill && pInfo.y <= rhPtr.rh3YMaximumKill);
    }
}
