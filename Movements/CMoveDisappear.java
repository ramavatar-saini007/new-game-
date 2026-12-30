package Movements;

import Objects.CObject;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveDisappear extends CMove {
    @Override // Movements.CMove
    public void init(CObject ho, CMoveDef mvPtr) {
        this.hoPtr = ho;
    }

    @Override // Movements.CMove
    public void kill() {
    }

    @Override // Movements.CMove
    public void move() {
        if (this.hoPtr.roa != null) {
            this.hoPtr.roa.animate();
            if (this.hoPtr.roa.raAnimForced != 5) {
                this.hoPtr.hoAdRunHeader.destroy_Add(this.hoPtr.hoNumber);
            }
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
    }

    @Override // Movements.CMove
    public void setYPosition(int y) {
        if (this.hoPtr.hoY != y) {
            this.hoPtr.hoY = y;
            this.hoPtr.rom.rmMoveFlag = true;
            this.hoPtr.roc.rcChanged = true;
        }
    }

    @Override // Movements.CMove
    public void setDir(int dir) {
    }
}
