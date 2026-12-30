package Movements;

import Objects.CObject;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveGeneric extends CMove {
    public int MG_Bounce;
    public int MG_BounceMu;
    public int MG_DirMask;
    public int MG_LastBounce;
    public int MG_OkDirs;
    public int MG_Speed;

    @Override // Movements.CMove
    public void init(CObject ho, CMoveDef mvPtr) {
        this.hoPtr = ho;
        CMoveDefGeneric mgPtr = (CMoveDefGeneric) mvPtr;
        this.hoPtr.hoCalculX = 0;
        this.hoPtr.hoCalculY = 0;
        this.MG_Speed = 0;
        this.hoPtr.roc.rcSpeed = 0;
        this.MG_Bounce = 0;
        this.MG_LastBounce = -1;
        this.hoPtr.roc.rcPlayer = mvPtr.mvControl;
        this.rmAcc = mgPtr.mgAcc;
        this.rmAccValue = getAccelerator(this.rmAcc);
        this.rmDec = mgPtr.mgDec;
        this.rmDecValue = getAccelerator(this.rmDec);
        this.hoPtr.roc.rcMaxSpeed = mgPtr.mgSpeed;
        this.hoPtr.roc.rcMinSpeed = 0;
        this.MG_BounceMu = mgPtr.mgBounceMult;
        this.MG_OkDirs = mgPtr.mgDir;
        this.rmOpt = mgPtr.mvOpt;
        this.hoPtr.roc.rcChanged = true;
    }

    @Override // Movements.CMove
    public void kill() {
    }

    @Override // Movements.CMove
    public void move() {
        int dir;
        this.hoPtr.hoAdRunHeader.rhVBLObjet = 1;
        int direction = this.hoPtr.roc.rcDir;
        this.hoPtr.roc.rcOldDir = direction;
        if (this.MG_Bounce == 0) {
            this.hoPtr.rom.rmBouncing = false;
            int autorise = 0;
            int j = this.hoPtr.hoAdRunHeader.rhPlayer[this.hoPtr.roc.rcPlayer - 1] & 15;
            if (j != 0 && (dir = Joy2Dir[j]) != -1) {
                int flag = 1 << dir;
                if ((this.MG_OkDirs & flag) != 0) {
                    autorise = 1;
                    direction = dir;
                }
            }
            int speed = this.MG_Speed;
            if (autorise == 0) {
                if (speed != 0) {
                    int dSpeed = this.rmDecValue;
                    if ((32768 & this.hoPtr.hoAdRunHeader.rhFrame.leFlags) != 0) {
                        dSpeed = (int) (((double) dSpeed) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                    }
                    speed -= dSpeed;
                    if (speed <= 0) {
                        speed = 0;
                    }
                }
            } else if ((speed >> 8) < this.hoPtr.roc.rcMaxSpeed) {
                int dSpeed2 = this.rmAccValue;
                if ((32768 & this.hoPtr.hoAdRunHeader.rhFrame.leFlags) != 0) {
                    dSpeed2 = (int) (((double) dSpeed2) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                }
                speed += dSpeed2;
                int speed8 = speed >> 8;
                if (speed8 > this.hoPtr.roc.rcMaxSpeed) {
                    speed = this.hoPtr.roc.rcMaxSpeed << 8;
                }
            }
            this.MG_Speed = speed;
            this.hoPtr.roc.rcSpeed = speed >> 8;
            this.hoPtr.roc.rcDir = direction;
            this.hoPtr.roc.rcAnim = 1;
            if (this.hoPtr.roa != null) {
                this.hoPtr.roa.animate();
            }
            if (!newMake_Move(this.hoPtr.roc.rcSpeed, this.hoPtr.roc.rcDir)) {
                return;
            }
            if (this.hoPtr.roc.rcSpeed == 0) {
                int speed2 = this.MG_Speed;
                if (speed2 == 0 || this.hoPtr.roc.rcOldDir == this.hoPtr.roc.rcDir) {
                    return;
                }
                this.hoPtr.roc.rcSpeed = speed2 >> 8;
                this.hoPtr.roc.rcDir = this.hoPtr.roc.rcOldDir;
                if (!newMake_Move(this.hoPtr.roc.rcSpeed, this.hoPtr.roc.rcDir)) {
                    return;
                }
            }
        }
        while (speed != 0 && this.hoPtr.hoAdRunHeader.rhVBLObjet != 0) {
            int speed3 = this.MG_Speed;
            int speed4 = speed3 - this.rmDecValue;
            if (speed4 > 0) {
                this.MG_Speed = speed4;
                int speed5 = speed4 >> 8;
                this.hoPtr.roc.rcSpeed = speed5;
                int dir2 = this.hoPtr.roc.rcDir;
                if (this.MG_Bounce != 0) {
                    dir2 = (dir2 + 16) & 31;
                }
                if (!newMake_Move(speed5, dir2)) {
                    return;
                }
            } else {
                this.MG_Speed = 0;
                this.hoPtr.roc.rcSpeed = 0;
                this.MG_Bounce = 0;
                return;
            }
        }
    }

    @Override // Movements.CMove
    public void bounce() {
        if (this.rmCollisionCount == this.hoPtr.hoAdRunHeader.rh3CollisionCount) {
            mv_Approach((this.rmOpt & 1) != 0);
        }
        if (this.hoPtr.hoAdRunHeader.rhLoopCount == this.MG_LastBounce) {
            return;
        }
        this.MG_LastBounce = this.hoPtr.hoAdRunHeader.rhLoopCount;
        this.MG_Bounce++;
        if (this.MG_Bounce >= 12) {
            stop();
        } else {
            this.hoPtr.rom.rmBouncing = true;
            this.hoPtr.rom.rmMoveFlag = true;
        }
    }

    @Override // Movements.CMove
    public void stop() {
        this.hoPtr.roc.rcSpeed = 0;
        this.MG_Bounce = 0;
        this.MG_Speed = 0;
        this.hoPtr.rom.rmMoveFlag = true;
        if (this.rmCollisionCount == this.hoPtr.hoAdRunHeader.rh3CollisionCount) {
            mv_Approach((this.rmOpt & 1) != 0);
            this.MG_Bounce = 0;
        }
    }

    @Override // Movements.CMove
    public void start() {
        this.hoPtr.rom.rmMoveFlag = true;
        this.rmStopSpeed = 0;
    }

    @Override // Movements.CMove
    public void setMaxSpeed(int speed) {
        if (speed < 0) {
            speed = 0;
        }
        if (speed > 250) {
            speed = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        }
        this.hoPtr.roc.rcMaxSpeed = speed;
        if (this.hoPtr.roc.rcSpeed > speed) {
            this.hoPtr.roc.rcSpeed = speed;
            this.MG_Speed = speed << 8;
        }
        this.hoPtr.rom.rmMoveFlag = true;
    }

    @Override // Movements.CMove
    public void setSpeed(int speed) {
        if (speed < 0) {
            speed = 0;
        }
        if (speed > 250) {
            speed = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        }
        if (speed > this.hoPtr.roc.rcMaxSpeed) {
            speed = this.hoPtr.roc.rcMaxSpeed;
        }
        this.hoPtr.roc.rcSpeed = speed;
        this.MG_Speed = speed << 8;
        this.hoPtr.rom.rmMoveFlag = true;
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
    public void setDir(int dir) {
    }

    @Override // Movements.CMove
    public void set8Dirs(int dirs) {
        this.MG_OkDirs = dirs;
    }
}
