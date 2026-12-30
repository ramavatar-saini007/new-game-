package Movements;

import Objects.CObject;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveRace extends CMove {
    public static final int[] RaceMask = {-8, -4, -2, -1};
    public int MR_Bounce;
    public int MR_BounceMu;
    public int MR_LastBounce;
    public int MR_OkReverse;
    public int MR_OldJoy;
    public int MR_RotCpt;
    public int MR_RotMask;
    public int MR_RotPos;
    public int MR_RotSpeed;
    public int MR_Speed;

    @Override // Movements.CMove
    public void init(CObject ho, CMoveDef mvPtr) {
        this.hoPtr = ho;
        CMoveDefRace mrPtr = (CMoveDefRace) mvPtr;
        this.MR_Speed = 0;
        this.hoPtr.roc.rcSpeed = 0;
        this.MR_Bounce = 0;
        this.MR_LastBounce = -1;
        this.hoPtr.roc.rcPlayer = mrPtr.mvControl;
        this.rmAcc = mrPtr.mrAcc;
        this.rmAccValue = getAccelerator(mrPtr.mrAcc);
        this.rmDec = mrPtr.mrDec;
        this.rmDecValue = getAccelerator(mrPtr.mrDec);
        this.hoPtr.roc.rcMaxSpeed = mrPtr.mrSpeed;
        this.hoPtr.roc.rcMinSpeed = 0;
        this.MR_BounceMu = mrPtr.mrBounceMult;
        this.MR_OkReverse = mrPtr.mrOkReverse;
        this.hoPtr.rom.rmReverse = 0;
        this.rmOpt = mrPtr.mvOpt;
        this.MR_OldJoy = 0;
        this.MR_RotMask = RaceMask[mrPtr.mrAngles];
        this.MR_RotSpeed = mrPtr.mrRot;
        this.MR_RotCpt = 0;
        this.MR_RotPos = this.hoPtr.roc.rcDir;
        this.hoPtr.hoCalculX = 0;
        this.hoPtr.hoCalculY = 0;
        moveAtStart(mvPtr);
        this.hoPtr.roc.rcChanged = true;
    }

    @Override // Movements.CMove
    public void kill() {
    }

    @Override // Movements.CMove
    public void move() {
        this.hoPtr.hoAdRunHeader.rhVBLObjet = 1;
        if (this.MR_Bounce == 0) {
            this.hoPtr.rom.rmBouncing = false;
            int j = this.hoPtr.hoAdRunHeader.rhPlayer[this.hoPtr.roc.rcPlayer - 1] & 15;
            int add = 0;
            if ((j & 8) != 0) {
                add = -1;
            }
            if ((j & 4) != 0) {
                add = 1;
            }
            if (add != 0) {
                int dSpeed = this.MR_RotSpeed;
                if ((this.hoPtr.hoAdRunHeader.rhFrame.leFlags & 32768) != 0) {
                    dSpeed = (int) (((double) dSpeed) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                }
                this.MR_RotCpt += dSpeed;
                while (this.MR_RotCpt > 100) {
                    this.MR_RotCpt -= 100;
                    this.MR_RotPos += add;
                    this.MR_RotPos &= 31;
                    this.hoPtr.roc.rcDir = this.MR_RotPos & this.MR_RotMask;
                }
            }
            int accel = 0;
            if (this.hoPtr.rom.rmReverse != 0) {
                if ((j & 1) != 0) {
                    accel = 1;
                }
                if ((j & 2) != 0) {
                    accel = 2;
                }
            } else {
                if ((j & 1) != 0) {
                    accel = 2;
                }
                if ((j & 2) != 0) {
                    accel = 1;
                }
            }
            int speed = this.MR_Speed;
            if ((accel & 1) != 0) {
                if (this.MR_Speed == 0) {
                    if (this.MR_OkReverse != 0 && (this.MR_OldJoy & 3) == 0) {
                        this.hoPtr.rom.rmReverse ^= 1;
                        int dSpeed2 = this.rmAccValue;
                        if ((32768 & this.hoPtr.hoAdRunHeader.rhFrame.leFlags) != 0) {
                            dSpeed2 = (int) (((double) dSpeed2) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                        }
                        int speed2 = speed + dSpeed2;
                        int speed8 = speed2 >> 8;
                        if (speed8 > this.hoPtr.roc.rcMaxSpeed) {
                            speed2 = this.hoPtr.roc.rcMaxSpeed << 8;
                            this.MR_Speed = speed2;
                        }
                        this.MR_Speed = speed2;
                    }
                } else {
                    int dSpeed3 = this.rmDecValue;
                    if ((32768 & this.hoPtr.hoAdRunHeader.rhFrame.leFlags) != 0) {
                        dSpeed3 = (int) (((double) dSpeed3) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                    }
                    int speed3 = speed - dSpeed3;
                    if (speed3 < 0) {
                        speed3 = 0;
                    }
                    this.MR_Speed = speed3;
                }
            } else if ((accel & 2) != 0) {
                int dSpeed4 = this.rmAccValue;
                if ((32768 & this.hoPtr.hoAdRunHeader.rhFrame.leFlags) != 0) {
                    dSpeed4 = (int) (((double) dSpeed4) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                }
                int speed4 = speed + dSpeed4;
                int speed9 = speed4 >> 8;
                if (speed9 > this.hoPtr.roc.rcMaxSpeed) {
                    speed4 = this.hoPtr.roc.rcMaxSpeed << 8;
                    this.MR_Speed = speed4;
                }
                this.MR_Speed = speed4;
            }
            this.MR_OldJoy = j;
            this.hoPtr.roc.rcSpeed = this.MR_Speed >> 8;
            this.hoPtr.roc.rcAnim = 1;
            if (this.hoPtr.roa != null) {
                this.hoPtr.roa.animate();
            }
            int dir = this.hoPtr.roc.rcDir;
            if (this.hoPtr.rom.rmReverse != 0) {
                dir = (dir + 16) & 31;
            }
            if (!newMake_Move(this.hoPtr.roc.rcSpeed, dir)) {
                return;
            }
        }
        while (this.MR_Bounce != 0 && this.hoPtr.hoAdRunHeader.rhVBLObjet != 0) {
            int speed5 = this.MR_Speed - this.rmDecValue;
            if (speed5 <= 0) {
                this.MR_Speed = 0;
                this.MR_Bounce = 0;
                return;
            }
            this.MR_Speed = speed5;
            int speed6 = speed5 >> 8;
            int dir2 = this.hoPtr.roc.rcDir;
            if (this.MR_Bounce != 0) {
                dir2 = (dir2 + 16) & 31;
            }
            if (!newMake_Move(speed6, dir2)) {
                return;
            }
        }
    }

    @Override // Movements.CMove
    public void stop() {
        this.MR_Bounce = 0;
        this.MR_Speed = 0;
        this.hoPtr.rom.rmReverse = 0;
        if (this.rmCollisionCount == this.hoPtr.hoAdRunHeader.rh3CollisionCount) {
            mv_Approach((this.rmOpt & 1) != 0);
            this.hoPtr.rom.rmMoveFlag = true;
        }
    }

    @Override // Movements.CMove
    public void start() {
        this.rmStopSpeed = 0;
        this.hoPtr.rom.rmMoveFlag = true;
    }

    @Override // Movements.CMove
    public void bounce() {
        if (this.rmCollisionCount == this.hoPtr.hoAdRunHeader.rh3CollisionCount) {
            mv_Approach((this.rmOpt & 1) != 0);
        }
        if (this.hoPtr.hoAdRunHeader.rhLoopCount != this.MR_LastBounce) {
            this.MR_Bounce = this.hoPtr.rom.rmReverse;
            this.hoPtr.rom.rmReverse = 0;
            this.MR_Bounce++;
            if (this.MR_Bounce >= 16) {
                stop();
            } else {
                this.hoPtr.rom.rmMoveFlag = true;
                this.hoPtr.rom.rmBouncing = true;
            }
        }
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
        this.MR_Speed = speed << 8;
        this.hoPtr.rom.rmMoveFlag = true;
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
        int speed2 = speed << 8;
        if (this.MR_Speed > speed2) {
            this.MR_Speed = speed2;
        }
        this.hoPtr.rom.rmMoveFlag = true;
    }

    @Override // Movements.CMove
    public void setRotSpeed(int speed) {
        this.MR_RotSpeed = speed;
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
        this.MR_RotPos = dir;
        this.hoPtr.roc.rcDir = this.MR_RotMask & dir;
    }
}
