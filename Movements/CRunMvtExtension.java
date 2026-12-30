package Movements;

import Objects.CObject;
import RunLoop.CRun;
import Services.CBinaryFile;
import Services.CPoint;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CRunMvtExtension {
    public CObject ho;
    public CRun rh;

    public abstract double actionEntry(int i);

    public abstract void bounce(boolean z);

    public abstract int extension(int i, int i2);

    public abstract int getAcceleration();

    public abstract int getDeceleration();

    public abstract int getGravity();

    public abstract int getSpeed();

    public abstract void initialize(CBinaryFile cBinaryFile);

    public abstract void kill();

    public abstract boolean move();

    public abstract void reverse();

    public abstract void set8Dirs(int i);

    public abstract void setAcc(int i);

    public abstract void setDec(int i);

    public abstract void setDir(int i);

    public abstract void setGravity(int i);

    public abstract void setMaxSpeed(int i);

    public abstract void setPosition(int i, int i2);

    public abstract void setRotSpeed(int i);

    public abstract void setSpeed(int i);

    public abstract void setXPosition(int i);

    public abstract void setYPosition(int i);

    public abstract void start();

    public abstract void stop(boolean z);

    public void init(CObject hoPtr) {
        this.ho = hoPtr;
        this.rh = this.ho.hoAdRunHeader;
    }

    public int getDir() {
        return this.ho.roc.rcDir;
    }

    public boolean stopped() {
        return this.ho.roc.rcSpeed == 0;
    }

    public int dirAtStart(int dir) {
        return this.ho.rom.dirAtStart(this.ho, dir, 32);
    }

    public void animations(int anm) {
        this.ho.hoMark1 = 0;
        this.ho.roc.rcAnim = anm;
        if (this.ho.roa != null) {
            this.ho.roa.animate();
        }
    }

    public void collisions() {
        CRun cRun = this.ho.hoAdRunHeader;
        cRun.rh3CollisionCount = (short) (cRun.rh3CollisionCount + 1);
        this.ho.rom.rmMovement.rmCollisionCount = this.ho.hoAdRunHeader.rh3CollisionCount;
        this.ho.hoAdRunHeader.newHandle_Collisions(this.ho);
    }

    public boolean approachObject(int destX, int destY, int originX, int originY, int htFoot, int planCol, CPoint ptDest) {
        boolean bRet = this.ho.rom.rmMovement.mpApproachSprite(destX - this.ho.hoAdRunHeader.rhWindowX, destY - this.ho.hoAdRunHeader.rhWindowY, originX - this.ho.hoAdRunHeader.rhWindowX, originY - this.ho.hoAdRunHeader.rhWindowY, (short) htFoot, (short) planCol, ptDest);
        ptDest.x += this.ho.hoAdRunHeader.rhWindowX;
        ptDest.y += this.ho.hoAdRunHeader.rhWindowY;
        return bRet;
    }

    public boolean moveIt() {
        if (this.ho.rom.rmMovement.newMake_Move(this.ho.roc.rcSpeed, this.ho.roc.rcDir)) {
            return true;
        }
        return false;
    }

    public boolean testPosition(int x, int y, int htFoot, int planCol, boolean flag) {
        return this.ho.rom.rmMovement.tst_SpritePosition(x, y, (short) htFoot, (short) planCol, flag);
    }

    public byte getJoystick(int player) {
        return this.ho.hoAdRunHeader.rhPlayer[player];
    }

    public boolean colMaskTestRect(int x, int y, int sx, int sy, int layer, int plan) {
        if (this.ho.hoAdRunHeader.rhFrame.bkdCol_TestRect(x - this.ho.hoAdRunHeader.rhWindowX, y - this.ho.hoAdRunHeader.rhWindowY, sx, sy, layer, plan)) {
            return false;
        }
        return true;
    }

    public boolean colMaskTestPoint(int x, int y, int layer, int plan) {
        if (this.ho.hoAdRunHeader.rhFrame.bkdCol_TestPoint(x - this.ho.hoAdRunHeader.rhWindowX, y - this.ho.hoAdRunHeader.rhWindowY, layer, plan)) {
            return false;
        }
        return true;
    }

    public double getParamDouble() {
        CMoveExtension mvt = (CMoveExtension) this.ho.rom.rmMovement;
        return mvt.callParam1;
    }

    public double getParam1() {
        CMoveExtension mvt = (CMoveExtension) this.ho.rom.rmMovement;
        return mvt.callParam1;
    }

    public double getParam2() {
        CMoveExtension mvt = (CMoveExtension) this.ho.rom.rmMovement;
        return mvt.callParam2;
    }

    public int AngleToDir(double d) {
        int nDir = (int) Math.round((d % 360.0d) / 11.25d);
        return nDir + (nDir < 0 ? 32 : 0);
    }
}
