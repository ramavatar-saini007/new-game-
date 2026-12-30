package Movements;

import Banks.CImageInfo;
import Objects.CObject;
import Services.CPoint;
import Services.CRect;
import androidx.core.internal.view.SupportMenu;
import androidx.recyclerview.widget.ItemTouchHelper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class CMovePlatform extends CMove {
    public static final short MPJC_BUTTON1 = 2;
    public static final short MPJC_BUTTON2 = 3;
    public static final short MPJC_DIAGO = 1;
    public static final short MPJC_NOJUMP = 0;
    public static final short MPTYPE_CLIMB = 1;
    public static final short MPTYPE_CROUCH = 4;
    public static final short MPTYPE_FALL = 3;
    public static final short MPTYPE_JUMP = 2;
    public static final short MPTYPE_UNCROUCH = 5;
    public static final short MPTYPE_WALK = 0;
    public int MP_Bounce;
    public int MP_BounceMu;
    public int MP_Gravity;
    public int MP_HTFOOT;
    public int MP_Jump;
    public int MP_JumpControl;
    public int MP_JumpStopped;
    public boolean MP_NoJump = false;
    public CObject MP_ObjectUnder;
    public int MP_PreviousDir;
    public int MP_Type;
    public int MP_XMB;
    public int MP_XObjectUnder;
    public int MP_XSpeed;
    public int MP_YMB;
    public int MP_YObjectUnder;
    public int MP_YSpeed;

    @Override // Movements.CMove
    public void init(CObject ho, CMoveDef mvPtr) {
        this.hoPtr = ho;
        CMoveDefPlatform mpPtr = (CMoveDefPlatform) mvPtr;
        this.hoPtr.hoCalculX = 0;
        this.hoPtr.hoCalculY = 0;
        this.MP_XSpeed = 0;
        this.hoPtr.roc.rcSpeed = 0;
        this.MP_Bounce = 0;
        this.hoPtr.roc.rcPlayer = mvPtr.mvControl;
        this.rmAcc = mpPtr.mpAcc;
        this.rmAccValue = getAccelerator(this.rmAcc);
        this.rmDec = mpPtr.mpDec;
        this.rmDecValue = getAccelerator(this.rmDec);
        this.hoPtr.roc.rcMaxSpeed = mpPtr.mpSpeed;
        this.hoPtr.roc.rcMinSpeed = 0;
        this.MP_Gravity = mpPtr.mpGravity;
        this.MP_Jump = mpPtr.mpJump;
        int jump = mpPtr.mpJumpControl;
        if (jump > 3) {
            jump = 1;
        }
        this.MP_JumpControl = jump;
        this.MP_YSpeed = 0;
        this.MP_JumpStopped = 0;
        this.MP_ObjectUnder = null;
        moveAtStart(mvPtr);
        this.MP_PreviousDir = this.hoPtr.roc.rcDir;
        this.hoPtr.roc.rcChanged = true;
        this.MP_Type = 0;
    }

    @Override // Movements.CMove
    public void kill() {
    }

    @Override // Movements.CMove
    public void move() {
        int xSpeed;
        int i;
        int ySpeed;
        int ySpeed2;
        int flags;
        int sinus;
        int cosinus;
        int i2;
        int i3;
        short[] pOiColList;
        ArrayList<CObject> list;
        int flags2;
        int flags3;
        this.hoPtr.hoAdRunHeader.rhVBLObjet = 1;
        int joyDir = this.hoPtr.hoAdRunHeader.rhPlayer[this.hoPtr.roc.rcPlayer - 1];
        calcMBFoot();
        int xSpeed2 = this.MP_XSpeed;
        if (this.MP_JumpStopped != 0) {
            xSpeed = xSpeed2;
        } else {
            if (xSpeed2 <= 0) {
                if ((joyDir & 4) != 0) {
                    int dSpeed = this.rmAccValue;
                    if ((this.hoPtr.hoAdRunHeader.rhFrame.leFlags & 32768) != 0) {
                        dSpeed = (int) (((double) dSpeed) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                    }
                    xSpeed2 -= dSpeed;
                    int speed8 = xSpeed2 / 256;
                    if (speed8 < (-this.hoPtr.roc.rcMaxSpeed)) {
                        xSpeed2 = (-this.hoPtr.roc.rcMaxSpeed) * 256;
                    }
                } else if (xSpeed2 < 0) {
                    int dSpeed2 = this.rmDecValue;
                    if ((this.hoPtr.hoAdRunHeader.rhFrame.leFlags & 32768) != 0) {
                        dSpeed2 = (int) (((double) dSpeed2) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                    }
                    xSpeed2 += dSpeed2;
                    if (xSpeed2 > 0) {
                        xSpeed2 = 0;
                    }
                }
                if ((joyDir & 8) != 0) {
                    xSpeed2 = -xSpeed2;
                }
            }
            if (xSpeed2 >= 0) {
                if ((joyDir & 8) != 0) {
                    int dSpeed3 = this.rmAccValue;
                    if ((this.hoPtr.hoAdRunHeader.rhFrame.leFlags & 32768) != 0) {
                        dSpeed3 = (int) (((double) dSpeed3) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                    }
                    xSpeed2 += dSpeed3;
                    int speed9 = xSpeed2 / 256;
                    if (speed9 > this.hoPtr.roc.rcMaxSpeed) {
                        xSpeed2 = this.hoPtr.roc.rcMaxSpeed * 256;
                    }
                } else if (xSpeed2 > 0) {
                    int dSpeed4 = this.rmDecValue;
                    if ((this.hoPtr.hoAdRunHeader.rhFrame.leFlags & 32768) != 0) {
                        dSpeed4 = (int) (((double) dSpeed4) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                    }
                    xSpeed2 -= dSpeed4;
                    if (xSpeed2 < 0) {
                        xSpeed2 = 0;
                    }
                }
                if ((joyDir & 4) != 0) {
                    xSpeed2 = -xSpeed2;
                }
            }
            this.MP_XSpeed = xSpeed2;
            xSpeed = xSpeed2;
        }
        int ySpeed3 = this.MP_YSpeed;
        boolean flag = false;
        while (true) {
            switch (this.MP_Type) {
                case 0:
                    i = 4;
                    if ((joyDir & 1) != 0) {
                        if (check_Ladder(this.hoPtr.hoLayer, this.hoPtr.hoX + this.MP_XMB, (this.hoPtr.hoY + this.MP_YMB) - 4) != Integer.MIN_VALUE) {
                            this.MP_Type = 1;
                            flag = true;
                        } else {
                            ySpeed = ySpeed3;
                        }
                    } else if ((joyDir & 2) != 0 && check_Ladder(this.hoPtr.hoLayer, this.hoPtr.hoX + this.MP_XMB, this.hoPtr.hoY + this.MP_YMB + 4) != Integer.MIN_VALUE) {
                        this.MP_Type = 1;
                        flag = true;
                    } else {
                        ySpeed = ySpeed3;
                    }
                    break;
                case 1:
                    i = 4;
                    if (!flag) {
                        this.MP_JumpStopped = 0;
                        if (check_Ladder(this.hoPtr.hoLayer, this.hoPtr.hoX + this.MP_XMB, this.hoPtr.hoY + this.MP_YMB) == Integer.MIN_VALUE && check_Ladder(this.hoPtr.hoLayer, this.hoPtr.hoX + this.MP_XMB, (this.hoPtr.hoY + this.MP_YMB) - 4) == Integer.MIN_VALUE) {
                            ySpeed = ySpeed3;
                            break;
                        }
                    }
                    if (ySpeed3 <= 0) {
                        if ((joyDir & 1) != 0) {
                            int dSpeed5 = this.rmAccValue;
                            if ((this.hoPtr.hoAdRunHeader.rhFrame.leFlags & 32768) != 0) {
                                dSpeed5 = (int) (((double) dSpeed5) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                            }
                            ySpeed3 -= dSpeed5;
                            int speed10 = ySpeed3 / 256;
                            if (speed10 < (-this.hoPtr.roc.rcMaxSpeed)) {
                                ySpeed3 = (-this.hoPtr.roc.rcMaxSpeed) * 256;
                            }
                        } else {
                            int dSpeed6 = this.rmDecValue;
                            if ((this.hoPtr.hoAdRunHeader.rhFrame.leFlags & 32768) != 0) {
                                dSpeed6 = (int) (((double) dSpeed6) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                            }
                            ySpeed3 += dSpeed6;
                            if (ySpeed3 > 0) {
                                ySpeed3 = 0;
                            }
                        }
                        if ((joyDir & 2) != 0) {
                            ySpeed3 = -ySpeed3;
                        }
                    }
                    if (ySpeed3 < 0) {
                        ySpeed = ySpeed3;
                    } else {
                        if ((joyDir & 2) != 0) {
                            int dSpeed7 = this.rmAccValue;
                            if ((32768 & this.hoPtr.hoAdRunHeader.rhFrame.leFlags) != 0) {
                                dSpeed7 = (int) (((double) dSpeed7) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                            }
                            ySpeed2 = ySpeed3 + dSpeed7;
                            int speed11 = ySpeed2 / 256;
                            if (speed11 > this.hoPtr.roc.rcMaxSpeed) {
                                ySpeed2 = this.hoPtr.roc.rcMaxSpeed * 256;
                            }
                        } else {
                            int dSpeed8 = this.rmDecValue;
                            if ((32768 & this.hoPtr.hoAdRunHeader.rhFrame.leFlags) != 0) {
                                dSpeed8 = (int) (((double) dSpeed8) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                            }
                            ySpeed2 = ySpeed3 - dSpeed8;
                            if (ySpeed2 < 0) {
                                ySpeed2 = 0;
                            }
                        }
                        if ((joyDir & 1) == 0) {
                            ySpeed = ySpeed2;
                        } else {
                            ySpeed = -ySpeed2;
                        }
                    }
                    break;
                case 2:
                case 3:
                    int dSpeed9 = this.MP_Gravity << 5;
                    if ((32768 & this.hoPtr.hoAdRunHeader.rhFrame.leFlags) != 0) {
                        i = 4;
                        dSpeed9 = (int) (((double) dSpeed9) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
                    } else {
                        i = 4;
                    }
                    int ySpeed4 = ySpeed3 + dSpeed9;
                    if (ySpeed4 <= 64000) {
                        ySpeed = ySpeed4;
                    } else {
                        ySpeed = 64000;
                    }
                    break;
                default:
                    i = 4;
                    ySpeed = ySpeed3;
                    break;
            }
        }
        this.MP_YSpeed = ySpeed;
        int dir = 0;
        if (xSpeed < 0) {
            dir = 16;
        }
        int sX = xSpeed;
        int sY = ySpeed;
        if (sY == 0) {
            flags = dir;
        } else {
            int flags4 = 0;
            if (sX < 0) {
                flags4 = 0 | 1;
                sX = -sX;
            }
            if (sY >= 0) {
                flags2 = flags4;
                flags3 = sY;
            } else {
                flags2 = flags4 | 2;
                flags3 = -sY;
            }
            int i4 = 0;
            while ((sX << 8) / flags3 < CosSurSin32[i4]) {
                i4 += 2;
            }
            int dir2 = CosSurSin32[i4 + 1];
            if ((flags2 & 2) != 0) {
                dir2 = ((-dir2) + 32) & 31;
            }
            int dir3 = flags2 & 1;
            if (dir3 == 0) {
                flags = dir2;
            } else {
                flags = (((-((dir2 - 8) & 31)) & 31) + 8) & 31;
            }
        }
        int sX2 = xSpeed;
        int cosinus2 = Cosinus32[flags];
        int sinus2 = Sinus32[flags];
        if (cosinus2 < 0) {
            cosinus2 = -cosinus2;
        }
        if (sinus2 >= 0) {
            sinus = sinus2;
        } else {
            sinus = -sinus2;
        }
        if (cosinus2 >= sinus) {
            cosinus = cosinus2;
        } else {
            sX2 = ySpeed;
            cosinus = sinus;
        }
        if (sX2 < 0) {
            sX2 = -sX2;
        }
        int sX3 = sX2 / cosinus;
        if (sX3 > 250) {
            sX3 = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        }
        this.hoPtr.roc.rcSpeed = sX3;
        switch (this.MP_Type) {
            case 1:
                if (ySpeed < 0) {
                    this.hoPtr.roc.rcDir = 8;
                } else if (ySpeed > 0) {
                    this.hoPtr.roc.rcDir = 24;
                }
                break;
            case 2:
            default:
                if (xSpeed < 0) {
                    this.hoPtr.roc.rcDir = 16;
                } else if (xSpeed > 0) {
                    this.hoPtr.roc.rcDir = 0;
                }
                break;
            case 3:
                this.hoPtr.roc.rcDir = flags;
                break;
        }
        switch (this.MP_Type) {
            case 1:
                this.hoPtr.roc.rcAnim = 9;
                break;
            case 2:
                this.hoPtr.roc.rcAnim = 7;
                break;
            case 3:
                this.hoPtr.roc.rcAnim = 8;
                break;
            case 4:
                this.hoPtr.roc.rcAnim = 10;
                break;
            case 5:
                this.hoPtr.roc.rcAnim = 11;
                break;
            default:
                this.hoPtr.roc.rcAnim = 1;
                break;
        }
        if (this.hoPtr.roa != null) {
            this.hoPtr.roa.animate();
        }
        calcMBFoot();
        newMake_Move(this.hoPtr.roc.rcSpeed, flags);
        if ((this.MP_Type != 0 && this.MP_Type != 1) || this.MP_NoJump) {
            i2 = 8;
            i3 = 10;
        } else {
            boolean bJump = false;
            int j = this.MP_JumpControl;
            if (j == 0) {
                i2 = 8;
                i3 = 10;
            } else {
                int j2 = j - 1;
                if (j2 == 0) {
                    i2 = 8;
                    if ((joyDir & 5) != 5) {
                        i3 = 10;
                    } else {
                        i3 = 10;
                        bJump = true;
                    }
                    if ((joyDir & 9) == 9) {
                        bJump = true;
                    }
                } else {
                    i2 = 8;
                    i3 = 10;
                    if ((joyDir & (j2 << 4)) != 0) {
                        bJump = true;
                    }
                }
            }
            if (bJump) {
                this.MP_YSpeed = (-this.MP_Jump) << 8;
                this.MP_Type = 2;
            }
        }
        switch (this.MP_Type) {
            case 0:
                if ((joyDir & 3) != 0 && (joyDir & 12) == 0 && check_Ladder(this.hoPtr.hoLayer, this.hoPtr.hoX + this.MP_XMB, this.hoPtr.hoY + this.MP_YMB) != Integer.MIN_VALUE) {
                    this.MP_Type = 1;
                    this.MP_XSpeed = 0;
                } else {
                    if ((joyDir & 2) != 0 && this.hoPtr.roa != null && this.hoPtr.roa.anim_Exist(i3)) {
                        this.MP_XSpeed = 0;
                        this.MP_Type = i;
                    }
                    if (check_Ladder(this.hoPtr.hoLayer, this.hoPtr.hoX + this.MP_XMB, this.hoPtr.hoY + this.MP_YMB) == Integer.MIN_VALUE) {
                        if (!tst_SpritePosition(this.hoPtr.hoX, this.hoPtr.hoY + i3, (short) this.MP_HTFOOT, (short) 1, true)) {
                            int x = this.hoPtr.hoX - this.hoPtr.hoAdRunHeader.rhWindowX;
                            int y = this.hoPtr.hoY - this.hoPtr.hoAdRunHeader.rhWindowY;
                            int d = (this.MP_HTFOOT + y) - 1;
                            CPoint pt = new CPoint();
                            mpApproachSprite(x, d, x, y, (short) this.MP_HTFOOT, (short) 1, pt);
                            this.hoPtr.hoX = pt.x + this.hoPtr.hoAdRunHeader.rhWindowX;
                            this.hoPtr.hoY = pt.y + this.hoPtr.hoAdRunHeader.rhWindowY;
                            this.MP_NoJump = false;
                        } else {
                            this.MP_Type = 3;
                        }
                    }
                }
                break;
            case 1:
                if (check_Ladder(this.hoPtr.hoLayer, this.hoPtr.hoX + this.MP_XMB, this.hoPtr.hoY + this.MP_YMB) == Integer.MIN_VALUE) {
                    if (this.MP_YSpeed < 0) {
                        for (int sY2 = 0; sY2 < 32; sY2++) {
                            if (check_Ladder(this.hoPtr.hoLayer, this.hoPtr.hoX + this.MP_XMB, this.hoPtr.hoY + this.MP_YMB + sY2) != Integer.MIN_VALUE) {
                                this.hoPtr.hoY += sY2;
                            }
                        }
                    }
                    this.MP_YSpeed = 0;
                }
                if ((joyDir & 12) != 0) {
                    this.MP_Type = 0;
                    this.MP_YSpeed = 0;
                }
                break;
            case 2:
                if (this.MP_YSpeed >= 0) {
                    this.MP_Type = 3;
                }
                break;
            case 3:
                if (check_Ladder(this.hoPtr.hoLayer, this.hoPtr.hoX + this.MP_XMB, this.hoPtr.hoY + this.MP_YMB) != Integer.MIN_VALUE) {
                    this.MP_YSpeed = 0;
                    this.MP_Type = 1;
                    this.hoPtr.roc.rcDir = i2;
                }
                break;
            case 4:
                if ((joyDir & 2) == 0) {
                    if (this.hoPtr.roa != null && this.hoPtr.roa.anim_Exist(11)) {
                        this.MP_Type = 5;
                        this.hoPtr.roc.rcAnim = 11;
                        this.hoPtr.roa.animate();
                        this.hoPtr.roa.raAnimRepeat = 1;
                    } else {
                        this.MP_Type = 0;
                    }
                }
                break;
            case 5:
                if (this.hoPtr.roa != null && this.hoPtr.roa.raAnimNumberOfFrame == 0) {
                    this.MP_Type = 0;
                }
                break;
        }
        if (this.MP_Type == 0 || this.MP_Type == 4 || this.MP_Type == 5) {
            if (this.hoPtr.hoOiList == null) {
                pOiColList = null;
            } else {
                short[] pOiColList2 = this.hoPtr.hoOiList.oilColList;
                pOiColList = pOiColList2;
            }
            if (this.hoPtr.hoAdRunHeader.objectAllCol_IXY(this.hoPtr, this.hoPtr.roc.rcImage, this.hoPtr.roc.rcAngle, this.hoPtr.roc.rcScaleX, this.hoPtr.roc.rcScaleY, this.hoPtr.hoX, this.hoPtr.hoY, pOiColList) != null || (list = this.hoPtr.hoAdRunHeader.objectAllCol_IXY(this.hoPtr, this.hoPtr.roc.rcImage, this.hoPtr.roc.rcAngle, this.hoPtr.roc.rcScaleX, this.hoPtr.roc.rcScaleY, this.hoPtr.hoX, this.hoPtr.hoY + 1, pOiColList)) == null || list.size() != 1) {
                this.MP_ObjectUnder = null;
                return;
            }
            CObject pHo2 = list.get(0);
            if (this.MP_ObjectUnder == null || this.MP_ObjectUnder != pHo2) {
                if (this.hoPtr.hoOi != pHo2.hoOi) {
                    this.MP_ObjectUnder = pHo2;
                    this.MP_XObjectUnder = pHo2.hoX;
                    this.MP_YObjectUnder = pHo2.hoY;
                    return;
                } else if (this.MP_ObjectUnder == null) {
                    return;
                }
            }
            int dx = pHo2.hoX - this.MP_XObjectUnder;
            int dy = pHo2.hoY - this.MP_YObjectUnder;
            this.MP_XObjectUnder = pHo2.hoX;
            this.MP_YObjectUnder = pHo2.hoY;
            this.hoPtr.hoX += dx;
            this.hoPtr.hoY += dy;
            this.hoPtr.hoAdRunHeader.newHandle_Collisions(this.hoPtr);
            this.hoPtr.roc.rcChanged = true;
            return;
        }
        this.MP_ObjectUnder = null;
    }

    void mpStopIt() {
        this.hoPtr.roc.rcSpeed = 0;
        this.MP_XSpeed = 0;
        this.MP_YSpeed = 0;
    }

    @Override // Movements.CMove
    public void stop() {
        int scrX;
        int scrY;
        CPoint pt;
        this.MP_Bounce = 0;
        if (this.rmCollisionCount != this.hoPtr.hoAdRunHeader.rh3CollisionCount) {
            mpStopIt();
        }
        this.hoPtr.rom.rmMoveFlag = true;
        int scrX2 = this.hoPtr.hoX - this.hoPtr.hoAdRunHeader.rhWindowX;
        int scrY2 = this.hoPtr.hoY - this.hoPtr.hoAdRunHeader.rhWindowY;
        switch (this.hoPtr.hoAdRunHeader.rhEvtProg.rhCurCode & SupportMenu.CATEGORY_MASK) {
            case -917504:
            case -851968:
                this.MP_NoJump = false;
                CPoint pt2 = new CPoint();
                if (this.MP_Type == 3) {
                    mpApproachSprite(scrX2, scrY2, this.hoPtr.roc.rcOldX - this.hoPtr.hoAdRunHeader.rhWindowX, this.hoPtr.roc.rcOldY - this.hoPtr.hoAdRunHeader.rhWindowY, (short) this.MP_HTFOOT, (short) 1, pt2);
                    this.hoPtr.hoX = pt2.x + this.hoPtr.hoAdRunHeader.rhWindowX;
                    this.hoPtr.hoY = pt2.y + this.hoPtr.hoAdRunHeader.rhWindowY;
                    this.MP_Type = 0;
                    this.hoPtr.roc.rcChanged = true;
                    if (tst_SpritePosition(this.hoPtr.hoX, this.hoPtr.hoY + 1, (short) 0, (short) 1, true)) {
                        this.hoPtr.roc.rcSpeed = 0;
                        this.MP_XSpeed = 0;
                    } else {
                        this.MP_JumpStopped = 0;
                        this.hoPtr.roc.rcSpeed = Math.abs(this.MP_XSpeed / 256);
                        this.MP_YSpeed = 0;
                    }
                } else {
                    if (this.MP_Type != 0) {
                        scrX = scrX2;
                        scrY = scrY2;
                        pt = pt2;
                    } else {
                        int i = scrY2 - this.MP_HTFOOT;
                        scrX = scrX2;
                        scrY = scrY2;
                        pt = pt2;
                        if (mpApproachSprite(scrX, scrY, scrX, i, (short) 0, (short) 1, pt)) {
                            this.hoPtr.hoX = pt.x + this.hoPtr.hoAdRunHeader.rhWindowX;
                            this.hoPtr.hoY = pt.y + this.hoPtr.hoAdRunHeader.rhWindowY;
                            this.hoPtr.roc.rcChanged = true;
                        } else if (mpApproachSprite(scrX, scrY, this.hoPtr.roc.rcOldX - this.hoPtr.hoAdRunHeader.rhWindowX, this.hoPtr.roc.rcOldY - this.hoPtr.hoAdRunHeader.rhWindowY, (short) 0, (short) 1, pt)) {
                            this.hoPtr.hoX = pt.x + this.hoPtr.hoAdRunHeader.rhWindowX;
                            this.hoPtr.hoY = pt.y + this.hoPtr.hoAdRunHeader.rhWindowY;
                            this.hoPtr.roc.rcChanged = true;
                            mpStopIt();
                        }
                    }
                    if (this.MP_Type == 2) {
                        if (mpApproachSprite(scrX, scrY, scrX, scrY - this.MP_HTFOOT, (short) 0, (short) 1, pt)) {
                            this.hoPtr.hoX = pt.x + this.hoPtr.hoAdRunHeader.rhWindowX;
                            this.hoPtr.hoY = pt.y + this.hoPtr.hoAdRunHeader.rhWindowY;
                            this.hoPtr.roc.rcChanged = true;
                        } else {
                            this.MP_JumpStopped = 1;
                            this.MP_XSpeed = 0;
                        }
                    }
                    if (this.MP_Type == 1) {
                        CPoint pt3 = pt;
                        if (mpApproachSprite(scrX, scrY, this.hoPtr.roc.rcOldX - this.hoPtr.hoAdRunHeader.rhWindowX, this.hoPtr.roc.rcOldY - this.hoPtr.hoAdRunHeader.rhWindowY, (short) 0, (short) 1, pt)) {
                            this.hoPtr.hoX = pt3.x + this.hoPtr.hoAdRunHeader.rhWindowX;
                            this.hoPtr.hoY = pt3.y + this.hoPtr.hoAdRunHeader.rhWindowY;
                            this.hoPtr.roc.rcChanged = true;
                            mpStopIt();
                        }
                        break;
                    }
                    this.hoPtr.roc.rcImage = this.hoPtr.roc.rcOldImage;
                    this.hoPtr.roc.rcAngle = this.hoPtr.roc.rcOldAngle;
                    if (!tst_SpritePosition(this.hoPtr.hoX, this.hoPtr.hoY, (short) 0, (short) 1, true)) {
                        this.hoPtr.hoX = this.hoPtr.roc.rcOldX;
                        this.hoPtr.hoY = this.hoPtr.roc.rcOldY;
                        this.hoPtr.roc.rcChanged = true;
                        break;
                    }
                }
                break;
            case -786432:
                int x = this.hoPtr.hoX - this.hoPtr.hoImgXSpot;
                int y = this.hoPtr.hoY - this.hoPtr.hoImgYSpot;
                int dir = this.hoPtr.hoAdRunHeader.quadran_Out(x, y, this.hoPtr.hoImgWidth + x, this.hoPtr.hoImgHeight + y);
                int x2 = this.hoPtr.hoX;
                int y2 = this.hoPtr.hoY;
                if ((dir & 1) != 0) {
                    x2 = this.hoPtr.hoImgXSpot;
                    this.MP_XSpeed = 0;
                    this.MP_NoJump = true;
                }
                if ((dir & 2) != 0) {
                    x2 = (this.hoPtr.hoAdRunHeader.rhLevelSx - this.hoPtr.hoImgWidth) + this.hoPtr.hoImgXSpot;
                    this.MP_XSpeed = 0;
                    this.MP_NoJump = true;
                }
                if ((dir & 4) != 0) {
                    y2 = this.hoPtr.hoImgYSpot;
                    this.MP_YSpeed = 0;
                    this.MP_NoJump = false;
                }
                if ((dir & 8) != 0) {
                    y2 = (this.hoPtr.hoAdRunHeader.rhLevelSy - this.hoPtr.hoImgHeight) + this.hoPtr.hoImgYSpot;
                    this.MP_YSpeed = 0;
                    this.MP_NoJump = false;
                }
                this.hoPtr.hoX = x2;
                this.hoPtr.hoY = y2;
                if (this.MP_Type == 2) {
                    this.MP_Type = 3;
                } else {
                    this.MP_Type = 0;
                }
                this.MP_JumpStopped = 0;
                break;
            default:
                break;
        }
    }

    @Override // Movements.CMove
    public void start() {
    }

    @Override // Movements.CMove
    public void bounce() {
        stop();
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
        this.MP_XSpeed = this.hoPtr.roc.rcSpeed * Cosinus32[this.hoPtr.roc.rcDir];
        this.MP_YSpeed = this.hoPtr.roc.rcSpeed * Sinus32[this.hoPtr.roc.rcDir];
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
        if (this.MP_XSpeed > speed2) {
            this.MP_XSpeed = speed2;
        }
        this.hoPtr.rom.rmMoveFlag = true;
    }

    @Override // Movements.CMove
    public void setGravity(int gravity) {
        this.MP_Gravity = gravity;
    }

    @Override // Movements.CMove
    public void setDir(int dir) {
        this.hoPtr.roc.rcDir = dir;
        this.MP_XSpeed = this.hoPtr.roc.rcSpeed * Cosinus32[dir];
        this.MP_YSpeed = this.hoPtr.roc.rcSpeed * Sinus32[dir];
    }

    void calcMBFoot() {
        int height;
        int spotY;
        CImageInfo ifo;
        if (this.hoPtr.roc.rcImage >= 0 && (ifo = this.hoPtr.hoAdRunHeader.rhApp.imageBank.getImageInfoEx(this.hoPtr.roc.rcImage, this.hoPtr.roc.rcAngle, this.hoPtr.roc.rcScaleX, this.hoPtr.roc.rcScaleY)) != null) {
            height = ifo.height;
            spotY = ifo.ySpot;
        } else {
            height = this.hoPtr.hoImgHeight;
            spotY = this.hoPtr.hoImgYSpot;
        }
        this.MP_XMB = -this.hoPtr.hoAdRunHeader.rhWindowX;
        this.MP_YMB = (height - this.hoPtr.hoAdRunHeader.rhWindowY) - spotY;
        this.MP_HTFOOT = ((height * 2) + height) >>> 3;
    }

    int check_Ladder(int nLayer, int x, int y) {
        CRect prc = this.hoPtr.hoAdRunHeader.y_GetLadderAt(nLayer, x, y);
        if (prc != null) {
            return prc.top;
        }
        return Integer.MIN_VALUE;
    }

    public void mpHandle_Background() {
        calcMBFoot();
        if (check_Ladder(this.hoPtr.hoLayer, this.hoPtr.hoX + this.MP_XMB, this.hoPtr.hoY + this.MP_YMB) != Integer.MIN_VALUE) {
            return;
        }
        if (this.hoPtr.hoAdRunHeader.colMask_TestObject_IXY(this.hoPtr, this.hoPtr.roc.rcImage, this.hoPtr.roc.rcAngle, this.hoPtr.roc.rcScaleX, this.hoPtr.roc.rcScaleY, this.hoPtr.hoX, this.hoPtr.hoY, 0, 0) == 0 && ((this.MP_Type == 2 && this.MP_YSpeed < 0) || this.hoPtr.hoAdRunHeader.colMask_TestObject_IXY(this.hoPtr, this.hoPtr.roc.rcImage, this.hoPtr.roc.rcAngle, this.hoPtr.roc.rcScaleX, this.hoPtr.roc.rcScaleY, this.hoPtr.hoX, this.hoPtr.hoY, (short) this.MP_HTFOOT, 1) == 0)) {
            return;
        }
        this.hoPtr.hoAdRunHeader.rhEvtProg.handle_Event(this.hoPtr, (this.hoPtr.hoType & 65535) | (-851968));
    }
}
