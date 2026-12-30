package Movements;

import Objects.CObject;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveStatic extends CMove {
    @Override // Movements.CMove
    public void init(CObject ho, CMoveDef mvPtr) {
        this.hoPtr = ho;
        this.hoPtr.roc.rcSpeed = 0;
        this.hoPtr.roc.rcCheckCollides = true;
        this.hoPtr.roc.rcChanged = true;
    }

    @Override // Movements.CMove
    public void kill() {
    }

    @Override // Movements.CMove
    public void move() {
        if (this.hoPtr.roa != null) {
            this.hoPtr.roa.animate();
        }
        if (this.hoPtr.roc.rcCheckCollides) {
            this.hoPtr.roc.rcCheckCollides = false;
            this.hoPtr.hoAdRunHeader.newHandle_Collisions(this.hoPtr);
        }
    }

    @Override // Movements.CMove
    public void stop() {
    }

    @Override // Movements.CMove
    public void start() {
    }

    @Override // Movements.CMove
    public void bounce() {
    }

    @Override // Movements.CMove
    public void setSpeed(int speed) {
    }

    @Override // Movements.CMove
    public void setMaxSpeed(int speed) {
    }

    @Override // Movements.CMove
    public void reverse() {
    }

    @Override // Movements.CMove
    public void setXPosition(int x) {
        if (this.hoPtr.hoX != x) {
            this.hoPtr.hoX = x;
            this.hoPtr.rom.rmMoveFlag = true;
            this.hoPtr.roc.rcChanged = true;
        }
        this.hoPtr.roc.rcCheckCollides = true;
    }

    @Override // Movements.CMove
    public void setYPosition(int y) {
        if (this.hoPtr.hoY != y) {
            this.hoPtr.hoY = y;
            this.hoPtr.rom.rmMoveFlag = true;
            this.hoPtr.roc.rcChanged = true;
        }
        this.hoPtr.roc.rcCheckCollides = true;
    }

    @Override // Movements.CMove
    public void setDir(int dir) {
    }
}
