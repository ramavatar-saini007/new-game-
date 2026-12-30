package Movements;

import Objects.CObject;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveBall extends CMove {
    public int MB_Angles;
    public boolean MB_Blocked = false;
    public int MB_Bounce;
    public int MB_LastBounce;
    public int MB_MaskBounce;
    public int MB_SecuCpt;
    public int MB_Securite;
    public int MB_Speed;
    public int MB_StartDir;
    static final int[][] rebond_List = {new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31}, new int[]{30, 31, 0, 1, 4, 3, 2, 1, 0, 31, 30, 29, 28, 27, 26, 25, 24, 23, 22, 21, 20, 24, 25, 26, 27, 27, 28, 28, 28, 28, 29, 29}, new int[]{24, 23, 22, 21, 20, 19, 18, 17, 16, 15, 14, 13, 12, 16, 17, 18, 19, 19, 20, 20, 20, 20, 21, 21, 22, 23, 24, 25, 28, 27, 26, 25}, new int[]{0, 31, 30, 29, 28, 27, 26, 25, 24, 23, 22, 21, 20, 19, 18, 17, 16, 20, 21, 22, 22, 23, 24, 24, 24, 24, 25, 26, 27, 28, 29, 30}, new int[]{8, 7, 6, 5, 4, 8, 9, 10, 11, 11, 12, 12, 12, 12, 13, 13, 14, 15, 16, 17, 20, 19, 18, 17, 16, 15, 14, 13, 12, 11, 10, 9}, new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31}, new int[]{16, 15, 14, 13, 12, 11, 10, 9, 8, 12, 13, 14, 15, 15, 16, 16, 16, 16, 17, 17, 18, 19, 20, 21, 24, 23, 22, 21, 20, 19, 18, 17}, new int[]{16, 17, 18, 19, 20, 21, 22, 23, 24, 23, 22, 21, 20, 19, 18, 17, 16, 17, 18, 19, 20, 21, 22, 23, 24, 23, 22, 21, 20, 19, 18, 17}, new int[]{3, 3, 4, 4, 4, 4, 5, 5, 6, 7, 8, 9, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 31, 30, 29, 28, 0, 1, 2}, new int[]{0, 0, 1, 1, 2, 3, 4, 5, 8, 7, 6, 5, 4, 3, 2, 1, 0, 31, 30, 29, 28, 27, 26, 25, 24, 28, 29, 30, 31, 31, 0, 0}, new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31}, new int[]{0, 31, 30, 29, 28, 27, 26, 25, 24, 25, 26, 27, 28, 29, 30, 31, 0, 31, 30, 29, 28, 27, 25, 25, 24, 25, 26, 27, 28, 29, 30, 31}, new int[]{0, 4, 5, 6, 7, 7, 8, 8, 8, 8, 9, 9, 10, 11, 12, 13, 16, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1}, new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 7, 6, 5, 4, 3, 2, 1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 7, 6, 5, 4, 3, 2, 1}, new int[]{16, 15, 14, 13, 12, 11, 10, 9, 8, 9, 10, 11, 12, 13, 14, 15, 16, 15, 14, 13, 12, 11, 10, 9, 8, 9, 10, 11, 12, 13, 14, 15}, new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31}};
    static final int[] MaskBounce = {-4, -2, -1};
    static final int[] PlusAngles = {-4, 4, -2, 2, -1, 1};
    static final int[] PlusAnglesTry = {-4, 4, -4, 4, -4, 4};

    @Override // Movements.CMove
    public void init(CObject ho, CMoveDef mvPtr) {
        this.hoPtr = ho;
        CMoveDefBall mbPtr = (CMoveDefBall) mvPtr;
        this.hoPtr.hoCalculX = 0;
        this.hoPtr.hoCalculY = 0;
        this.hoPtr.roc.rcSpeed = mbPtr.mbSpeed;
        this.hoPtr.roc.rcMaxSpeed = mbPtr.mbSpeed;
        this.hoPtr.roc.rcMinSpeed = mbPtr.mbSpeed;
        this.MB_Speed = mbPtr.mbSpeed << 8;
        int dec = mbPtr.mbDecelerate;
        if (dec != 0) {
            dec = getAccelerator(dec);
            this.hoPtr.roc.rcMinSpeed = 0;
        }
        this.rmDecValue = dec;
        this.MB_Bounce = mbPtr.mbBounce;
        this.MB_Angles = mbPtr.mbAngles;
        this.MB_MaskBounce = MaskBounce[this.MB_Angles];
        this.MB_Blocked = false;
        this.MB_LastBounce = -1;
        this.MB_Securite = (100 - mbPtr.mbSecurity) / 8;
        this.MB_SecuCpt = this.MB_Securite;
        moveAtStart(mvPtr);
        this.hoPtr.roc.rcChanged = true;
    }

    @Override // Movements.CMove
    public void kill() {
    }

    @Override // Movements.CMove
    public void move() {
        int speed;
        this.hoPtr.rom.rmBouncing = false;
        this.hoPtr.hoAdRunHeader.rhVBLObjet = 1;
        this.hoPtr.roc.rcAnim = 1;
        if (this.hoPtr.roa != null) {
            this.hoPtr.roa.animate();
        }
        if (this.rmDecValue != 0 && (speed = this.MB_Speed) > 0) {
            int dSpeed = this.rmDecValue;
            if ((this.hoPtr.hoAdRunHeader.rhFrame.leFlags & 32768) != 0) {
                dSpeed = (int) (((double) dSpeed) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
            }
            int speed2 = speed - dSpeed;
            if (speed2 < 0) {
                speed2 = 0;
            }
            this.MB_Speed = speed2;
            this.hoPtr.roc.rcSpeed = speed2 >> 8;
        }
        newMake_Move(this.hoPtr.roc.rcSpeed, this.hoPtr.roc.rcDir);
    }

    @Override // Movements.CMove
    public void stop() {
        if (this.rmStopSpeed == 0) {
            this.rmStopSpeed = this.hoPtr.roc.rcSpeed | 32768;
            this.hoPtr.roc.rcSpeed = 0;
            this.MB_Speed = 0;
            this.hoPtr.rom.rmMoveFlag = true;
        }
    }

    @Override // Movements.CMove
    public void start() {
        int speed = this.rmStopSpeed;
        if (speed != 0) {
            int speed2 = speed & 32767;
            this.hoPtr.roc.rcSpeed = speed2;
            this.MB_Speed = speed2 << 8;
            this.rmStopSpeed = 0;
            this.hoPtr.rom.rmMoveFlag = true;
        }
    }

    @Override // Movements.CMove
    public void bounce() {
        int rnd;
        if (this.rmStopSpeed != 0 || this.hoPtr.hoAdRunHeader.rhLoopCount == this.MB_LastBounce) {
            return;
        }
        this.MB_LastBounce = this.hoPtr.hoAdRunHeader.rhLoopCount;
        if (this.rmCollisionCount == this.hoPtr.hoAdRunHeader.rh3CollisionCount) {
            mb_Approach(this.MB_Blocked);
        }
        int rebond = 0;
        int x = this.hoPtr.hoX - 8;
        int y = this.hoPtr.hoY - 8;
        if (!tst_Position(x, y, this.MB_Blocked)) {
            rebond = 0 | 1;
        }
        int x2 = x + 16;
        if (!tst_Position(x2, y, this.MB_Blocked)) {
            rebond |= 2;
        }
        int y2 = y + 16;
        if (!tst_Position(x2, y2, this.MB_Blocked)) {
            rebond |= 4;
        }
        if (!tst_Position(x2 - 16, y2, this.MB_Blocked)) {
            rebond |= 8;
        }
        int dir = rebond_List[rebond][this.hoPtr.roc.rcDir] & this.MB_MaskBounce;
        if (!mvb_Test(dir)) {
            int angles = PlusAnglesTry[(this.MB_Angles * 2) + 1];
            boolean bFlag = false;
            do {
                dir = (dir - angles) & 31;
                if (mvb_Test(dir)) {
                    bFlag = true;
                    break;
                }
                dir = (dir + (angles * 2)) & 31;
                if (mvb_Test(dir)) {
                    bFlag = true;
                    break;
                } else {
                    dir = (dir - angles) & 31;
                    angles += angles;
                }
            } while (angles <= 16);
            if (!bFlag) {
                this.MB_Blocked = true;
                this.hoPtr.roc.rcDir = this.hoPtr.hoAdRunHeader.random((short) 32) & this.MB_MaskBounce;
                this.hoPtr.rom.rmBouncing = true;
                this.hoPtr.rom.rmMoveFlag = true;
                return;
            }
        }
        this.MB_Blocked = false;
        this.hoPtr.roc.rcDir = dir;
        int rnd2 = this.hoPtr.hoAdRunHeader.random((short) 100);
        if (rnd2 < this.MB_Bounce && (rnd = rnd2 >> 2) < 25) {
            int rnd3 = (rnd - 12) & 31 & this.MB_MaskBounce;
            if (mvb_Test(rnd3)) {
                this.hoPtr.roc.rcDir = rnd3;
                this.hoPtr.rom.rmBouncing = true;
                this.hoPtr.rom.rmMoveFlag = true;
                return;
            }
        }
        int dir2 = this.hoPtr.roc.rcDir & 7;
        if (this.MB_SecuCpt != 12) {
            if (dir2 == 0) {
                this.MB_SecuCpt--;
                if (this.MB_SecuCpt < 0) {
                    int dir3 = (this.hoPtr.roc.rcDir + PlusAngles[this.hoPtr.hoAdRunHeader.random((short) 2) + (this.MB_Angles * 2)]) & 31;
                    if (mvb_Test(dir3)) {
                        this.hoPtr.roc.rcDir = dir3;
                        this.MB_SecuCpt = this.MB_Securite;
                    }
                }
            } else {
                this.MB_SecuCpt = this.MB_Securite;
            }
        }
        this.hoPtr.rom.rmBouncing = true;
        this.hoPtr.rom.rmMoveFlag = true;
    }

    boolean mvb_Test(int dir) {
        long calculX = (((long) this.hoPtr.hoX) << 16) | ((long) (this.hoPtr.hoCalculX & 65535));
        long calculY = ((long) (this.hoPtr.hoCalculY & 65535)) | (((long) this.hoPtr.hoY) << 16);
        long x = ((long) (Cosinus32[dir] * 2048)) + calculX;
        long y = ((long) (Sinus32[dir] * 2048)) + calculY;
        return tst_Position((int) (x >>> 16), (int) (y >>> 16), false);
    }

    @Override // Movements.CMove
    public void setSpeed(int speed) {
        if (speed < 0) {
            speed = 0;
        }
        if (speed > 250) {
            speed = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        }
        this.hoPtr.roc.rcSpeed = speed;
        this.MB_Speed = speed << 8;
        this.rmStopSpeed = 0;
        this.hoPtr.rom.rmMoveFlag = true;
    }

    @Override // Movements.CMove
    public void setMaxSpeed(int speed) {
        setSpeed(speed);
    }

    @Override // Movements.CMove
    public void reverse() {
        if (this.rmStopSpeed == 0) {
            this.hoPtr.rom.rmMoveFlag = true;
            this.hoPtr.roc.rcDir += 16;
            this.hoPtr.roc.rcDir &= 31;
        }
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
}
