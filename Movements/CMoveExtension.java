package Movements;

import Objects.CObject;
import Services.CBinaryFile;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveExtension extends CMove {
    public double callParam1 = 0.0d;
    public double callParam2 = 0.0d;
    public CRunMvtExtension movement;

    public CMoveExtension(CRunMvtExtension m) {
        this.movement = m;
    }

    @Override // Movements.CMove
    public void init(CObject ho, CMoveDef mvPtr) {
        this.hoPtr = ho;
        CMoveDefExtension mdExt = (CMoveDefExtension) mvPtr;
        CBinaryFile file = new CBinaryFile(mdExt.data, ho.hoAdRunHeader.rhApp.bUnicode);
        this.movement.initialize(file);
        this.hoPtr.roc.rcCheckCollides = true;
        this.hoPtr.roc.rcChanged = true;
    }

    @Override // Movements.CMove
    public void kill() {
        this.movement.kill();
    }

    @Override // Movements.CMove
    public void move() {
        if (this.movement.move()) {
            this.hoPtr.roc.rcChanged = true;
        }
    }

    @Override // Movements.CMove
    public void stop() {
        this.movement.stop(this.rmCollisionCount == this.hoPtr.hoAdRunHeader.rh3CollisionCount);
    }

    @Override // Movements.CMove
    public void start() {
        this.movement.start();
    }

    @Override // Movements.CMove
    public void bounce() {
        this.movement.bounce(this.rmCollisionCount == this.hoPtr.hoAdRunHeader.rh3CollisionCount);
    }

    @Override // Movements.CMove
    public void setSpeed(int speed) {
        this.movement.setSpeed(speed);
    }

    @Override // Movements.CMove
    public void setMaxSpeed(int speed) {
        this.movement.setMaxSpeed(speed);
    }

    @Override // Movements.CMove
    public void reverse() {
        this.movement.reverse();
    }

    @Override // Movements.CMove
    public void setXPosition(int x) {
        this.movement.setXPosition(x);
        this.hoPtr.roc.rcChanged = true;
        this.hoPtr.roc.rcCheckCollides = true;
    }

    @Override // Movements.CMove
    public void setYPosition(int y) {
        this.movement.setYPosition(y);
        this.hoPtr.roc.rcChanged = true;
        this.hoPtr.roc.rcCheckCollides = true;
    }

    @Override // Movements.CMove
    public void setDir(int dir) {
        this.movement.setDir(dir);
        this.hoPtr.roc.rcChanged = true;
        this.hoPtr.roc.rcCheckCollides = true;
    }

    public double callMovement(int function, double param) {
        this.callParam1 = param;
        return this.movement.actionEntry(function);
    }

    public double callMovement2(int function, double param1, double param2) {
        this.callParam1 = param1;
        this.callParam2 = param2;
        return this.movement.actionEntry(function);
    }

    public boolean stopped() {
        return this.movement.stopped();
    }
}
