package Movements;

import Objects.CObject;
import RunLoop.CRun;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveMouse extends CMove {
    public int MM_DXMouse;
    public int MM_DYMouse;
    public int MM_FXMouse;
    public int MM_FYMouse;
    public int MM_OldSpeed;
    public int MM_Stopped;

    @Override // Movements.CMove
    public void init(CObject ho, CMoveDef mvPtr) {
        this.hoPtr = ho;
        CMoveDefMouse mmPtr = (CMoveDefMouse) mvPtr;
        this.hoPtr.roc.rcPlayer = mmPtr.mvControl;
        this.MM_DXMouse = mmPtr.mmDx + this.hoPtr.hoX;
        this.MM_DYMouse = mmPtr.mmDy + this.hoPtr.hoY;
        this.MM_FXMouse = mmPtr.mmFx + this.hoPtr.hoX;
        this.MM_FYMouse = mmPtr.mmFy + this.hoPtr.hoY;
        this.hoPtr.roc.rcSpeed = 0;
        this.MM_OldSpeed = 0;
        this.MM_Stopped = 0;
        this.hoPtr.roc.rcMinSpeed = 0;
        this.hoPtr.roc.rcMaxSpeed = 100;
        this.rmOpt = mmPtr.mvOpt;
        moveAtStart(mvPtr);
        this.hoPtr.roc.rcChanged = true;
    }

    @Override // Movements.CMove
    public void move() {
        int deltaY;
        int newX = this.hoPtr.hoX;
        int newY = this.hoPtr.hoY;
        if (this.rmStopSpeed == 0 && this.hoPtr.hoAdRunHeader.rh2InputMask[this.hoPtr.roc.rcPlayer - 1] != 0) {
            newX = this.hoPtr.hoAdRunHeader.rhApp.mouseX;
            if (newX < this.MM_DXMouse) {
                newX = this.MM_DXMouse;
            }
            if (newX > this.MM_FXMouse) {
                newX = this.MM_FXMouse;
            }
            newY = this.hoPtr.hoAdRunHeader.rhApp.mouseY;
            if (newY < this.MM_DYMouse) {
                newY = this.MM_DYMouse;
            }
            if (newY > this.MM_FYMouse) {
                newY = this.MM_FYMouse;
            }
            int deltaX = newX - this.hoPtr.hoX;
            int deltaY2 = newY - this.hoPtr.hoY;
            int flags = 0;
            if (deltaX < 0) {
                deltaX = -deltaX;
                flags = 0 | 1;
            }
            if (deltaY2 < 0) {
                deltaY2 = -deltaY2;
                flags |= 2;
            }
            int speed = (deltaX + deltaY2) << 2;
            if (speed > 250) {
                speed = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
            }
            this.hoPtr.roc.rcSpeed = speed;
            if (speed != 0) {
                int deltaX2 = deltaX << 8;
                if (deltaY2 != 0) {
                    deltaY = deltaY2;
                } else {
                    deltaY = 1;
                }
                int deltaX3 = deltaX2 / deltaY;
                int index = 0;
                while (deltaX3 < CosSurSin32[index]) {
                    index += 2;
                }
                int dir = CosSurSin32[index + 1];
                if ((flags & 2) != 0) {
                    dir = ((-dir) + 32) & 31;
                }
                if ((flags & 1) != 0) {
                    dir = (((-((dir - 8) & 31)) & 31) + 8) & 31;
                }
                this.hoPtr.roc.rcDir = dir;
            }
        }
        if (this.hoPtr.roc.rcSpeed != 0) {
            this.MM_Stopped = 0;
            this.MM_OldSpeed = this.hoPtr.roc.rcSpeed;
        }
        this.MM_Stopped++;
        if (this.MM_Stopped > 10) {
            this.MM_OldSpeed = 0;
        }
        this.hoPtr.roc.rcSpeed = this.MM_OldSpeed;
        if (this.hoPtr.roa != null) {
            this.hoPtr.roa.animate();
        }
        this.hoPtr.hoX = newX;
        this.hoPtr.hoY = newY;
        this.hoPtr.roc.rcChanged = true;
        CRun cRun = this.hoPtr.hoAdRunHeader;
        cRun.rh3CollisionCount = (short) (cRun.rh3CollisionCount + 1);
        this.rmCollisionCount = this.hoPtr.hoAdRunHeader.rh3CollisionCount;
        this.hoPtr.hoAdRunHeader.newHandle_Collisions(this.hoPtr);
    }

    @Override // Movements.CMove
    public void stop() {
        if (this.rmCollisionCount == this.hoPtr.hoAdRunHeader.rh3CollisionCount) {
            mv_Approach((this.rmOpt & 1) != 0);
        }
        this.hoPtr.roc.rcSpeed = 0;
    }

    @Override // Movements.CMove
    public void start() {
        this.rmStopSpeed = 0;
        this.hoPtr.rom.rmMoveFlag = true;
    }

    @Override // Movements.CMove
    public void setXPosition(int x) {
        if (this.hoPtr.hoX != x) {
            this.hoPtr.hoX = x;
            this.hoPtr.rom.rmMoveFlag = true;
            this.hoPtr.roc.rcChanged = true;
            this.hoPtr.roc.rcCheckCollides = true;
        }
    }

    @Override // Movements.CMove
    public void setYPosition(int y) {
        if (this.hoPtr.hoY != y) {
            this.hoPtr.hoY = y;
            this.hoPtr.rom.rmMoveFlag = true;
            this.hoPtr.roc.rcChanged = true;
            this.hoPtr.roc.rcCheckCollides = true;
        }
    }

    @Override // Movements.CMove
    public void kill() {
    }

    @Override // Movements.CMove
    public void bounce() {
    }

    @Override // Movements.CMove
    public void reverse() {
    }

    @Override // Movements.CMove
    public void setSpeed(int speed) {
    }

    @Override // Movements.CMove
    public void setMaxSpeed(int speed) {
    }

    @Override // Movements.CMove
    public void setDir(int dir) {
    }
}
