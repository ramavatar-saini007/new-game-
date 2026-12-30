package Movements;

import Objects.CObject;
import RunLoop.CRun;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: loaded from: classes3.dex */
public class CMovePath extends CMove {
    public int MT_Calculs;
    public int MT_Cosinus;
    public boolean MT_Direction = false;
    boolean MT_FlagBranch = false;
    public String MT_GotoNode;
    public int MT_Longueur;
    public int MT_MoveNumber;
    public CMoveDefPath MT_Movement;
    public int MT_Pause;
    public int MT_Sinus;
    public int MT_Speed;
    public int MT_XDest;
    public int MT_XOrigin;
    public int MT_XStart;
    public int MT_YDest;
    public int MT_YOrigin;
    public int MT_YStart;

    @Override // Movements.CMove
    public void init(CObject ho, CMoveDef mvPtr) {
        this.hoPtr = ho;
        CMoveDefPath mtPtr = (CMoveDefPath) mvPtr;
        this.MT_XStart = this.hoPtr.hoX;
        this.MT_YStart = this.hoPtr.hoY;
        this.MT_Direction = false;
        this.MT_Pause = 0;
        this.hoPtr.hoMark1 = 0;
        this.MT_Movement = mtPtr;
        this.hoPtr.roc.rcMinSpeed = mtPtr.mtMinSpeed;
        this.hoPtr.roc.rcMaxSpeed = mtPtr.mtMaxSpeed;
        this.MT_Calculs = 0;
        this.MT_GotoNode = null;
        mtGoAvant(0);
        moveAtStart(mvPtr);
        this.hoPtr.roc.rcSpeed = this.MT_Speed;
        this.hoPtr.roc.rcChanged = true;
        if (this.MT_Movement.mtNumber == 0) {
            stop();
        }
    }

    @Override // Movements.CMove
    public void kill() {
    }

    @Override // Movements.CMove
    public void move() {
        boolean breakMtNewSpeed;
        this.hoPtr.hoMark1 = 0;
        this.hoPtr.roc.rcAnim = 1;
        if (this.hoPtr.roa != null) {
            this.hoPtr.roa.animate();
        }
        if (this.MT_Speed == 0) {
            int pause = this.MT_Pause;
            if (pause == 0) {
                this.hoPtr.roc.rcSpeed = 0;
                this.hoPtr.hoAdRunHeader.newHandle_Collisions(this.hoPtr);
                return;
            }
            int pause2 = pause - this.hoPtr.hoAdRunHeader.rhTimerDelta;
            if (pause2 > 0) {
                this.MT_Pause = pause2;
                this.hoPtr.roc.rcSpeed = 0;
                this.hoPtr.hoAdRunHeader.newHandle_Collisions(this.hoPtr);
                return;
            } else {
                this.MT_Pause = 0;
                this.MT_Speed = this.rmStopSpeed & 255;
                this.rmStopSpeed = 0;
                this.hoPtr.roc.rcSpeed = this.MT_Speed;
            }
        }
        int calculs = 256;
        if ((this.hoPtr.hoAdRunHeader.rhFrame.leFlags & 32768) != 0) {
            calculs = (int) (this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef * 256.0d);
        }
        this.hoPtr.hoAdRunHeader.rhMT_VBLCount = (short) calculs;
        do {
            breakMtNewSpeed = false;
            this.hoPtr.hoAdRunHeader.rhMT_VBLStep = (short) calculs;
            int calculs2 = (calculs * this.MT_Speed) << 5;
            if (calculs2 <= 524288) {
                calculs = calculs2 & 8388607;
                this.hoPtr.hoAdRunHeader.rhMT_MoveStep = calculs;
            } else {
                calculs = 16384 / this.MT_Speed;
                this.hoPtr.hoAdRunHeader.rhMT_VBLStep = (short) calculs;
                this.hoPtr.hoAdRunHeader.rhMT_MoveStep = 524288;
            }
            this.MT_FlagBranch = false;
            boolean flag = mtMove(this.hoPtr.hoAdRunHeader.rhMT_MoveStep);
            if (flag && !this.MT_FlagBranch) {
                breakMtNewSpeed = true;
            } else if (this.hoPtr.hoAdRunHeader.rhMT_VBLCount == this.hoPtr.hoAdRunHeader.rhMT_VBLStep) {
                breakMtNewSpeed = true;
            } else if (this.hoPtr.hoAdRunHeader.rhMT_VBLCount > this.hoPtr.hoAdRunHeader.rhMT_VBLStep) {
                CRun cRun = this.hoPtr.hoAdRunHeader;
                cRun.rhMT_VBLCount = (short) (cRun.rhMT_VBLCount - this.hoPtr.hoAdRunHeader.rhMT_VBLStep);
                calculs = this.hoPtr.hoAdRunHeader.rhMT_VBLCount;
            } else {
                int calculs3 = this.hoPtr.hoAdRunHeader.rhMT_VBLCount * this.MT_Speed;
                calculs = calculs3 << 5;
                mtMove(calculs);
                breakMtNewSpeed = true;
            }
        } while (!breakMtNewSpeed);
    }

    boolean mtMove(int step) {
        int step2 = step + this.MT_Calculs;
        int step3 = (step2 >> 16) & 65535;
        if (step3 < this.MT_Longueur) {
            this.MT_Calculs = step2;
            int x = ((this.MT_Cosinus * step3) / 16384) + this.MT_XOrigin;
            int y = ((this.MT_Sinus * step3) / 16384) + this.MT_YOrigin;
            this.hoPtr.hoX = x;
            this.hoPtr.hoY = y;
            this.hoPtr.roc.rcChanged = true;
            this.hoPtr.hoAdRunHeader.newHandle_Collisions(this.hoPtr);
            return this.hoPtr.rom.rmMoveFlag;
        }
        int y2 = this.MT_Longueur;
        int step4 = ((step3 - y2) << 16) | (step2 & 65535);
        if (this.MT_Speed != 0) {
            step4 /= this.MT_Speed;
        }
        CRun cRun = this.hoPtr.hoAdRunHeader;
        cRun.rhMT_VBLCount = (short) (cRun.rhMT_VBLCount + ((short) (65535 & (step4 >> 5))));
        this.hoPtr.hoX = this.MT_XDest;
        this.hoPtr.hoY = this.MT_YDest;
        this.hoPtr.roc.rcChanged = true;
        this.hoPtr.hoAdRunHeader.newHandle_Collisions(this.hoPtr);
        if (this.hoPtr.rom.rmMoveFlag) {
            return true;
        }
        this.hoPtr.hoMark1 = this.hoPtr.hoAdRunHeader.rhLoopCount;
        this.hoPtr.hoMT_NodeName = null;
        int number = this.MT_MoveNumber;
        this.MT_Calculs = 0;
        if (!this.MT_Direction) {
            int number2 = number + 1;
            if (number2 < this.MT_Movement.mtNumber) {
                this.hoPtr.hoMT_NodeName = this.MT_Movement.steps[number2].mdName;
                if (this.MT_GotoNode != null && this.MT_Movement.steps[number2].mdName != null && this.MT_GotoNode.compareToIgnoreCase(this.MT_Movement.steps[number2].mdName) == 0) {
                    this.MT_MoveNumber = number2;
                    mtMessages();
                    return mtTheEnd();
                }
                mtGoAvant(number2);
                mtMessages();
                return this.hoPtr.rom.rmMoveFlag;
            }
            this.hoPtr.hoMark2 = this.hoPtr.hoAdRunHeader.rhLoopCount;
            this.MT_MoveNumber = number2;
            if (this.MT_Direction) {
                mtMessages();
                return this.hoPtr.rom.rmMoveFlag;
            }
            if (this.MT_Movement.mtReverse != 0) {
                this.MT_Direction = true;
                int number3 = number2 - 1;
                this.hoPtr.hoMT_NodeName = this.MT_Movement.steps[number3].mdName;
                mtGoArriere(number3);
                mtMessages();
                return this.hoPtr.rom.rmMoveFlag;
            }
            mtReposAtEnd();
            if (this.MT_Movement.mtLoop == 0) {
                mtTheEnd();
                mtMessages();
                return this.hoPtr.rom.rmMoveFlag;
            }
            mtGoAvant(0);
            mtMessages();
            return this.hoPtr.rom.rmMoveFlag;
        }
        if (this.MT_GotoNode != null && this.MT_Movement.steps[number].mdName != null && this.MT_GotoNode.compareToIgnoreCase(this.MT_Movement.steps[number].mdName) == 0) {
            mtMessages();
            return mtTheEnd();
        }
        this.hoPtr.hoMT_NodeName = this.MT_Movement.steps[number].mdName;
        this.MT_Pause = this.MT_Movement.steps[number].mdPause;
        int number4 = number - 1;
        if (number4 >= 0) {
            mtGoArriere(number4);
            mtMessages();
            return this.hoPtr.rom.rmMoveFlag;
        }
        mtReposAtEnd();
        if (!this.MT_Direction) {
            mtMessages();
            return this.hoPtr.rom.rmMoveFlag;
        }
        if (this.MT_Movement.mtLoop == 0) {
            mtTheEnd();
            mtMessages();
            return this.hoPtr.rom.rmMoveFlag;
        }
        this.MT_Direction = false;
        mtGoAvant(0);
        mtMessages();
        return this.hoPtr.rom.rmMoveFlag;
    }

    void mtGoAvant(int number) {
        if (number >= this.MT_Movement.steps.length) {
            stop();
            return;
        }
        this.MT_Direction = false;
        this.MT_MoveNumber = number;
        this.MT_Pause = this.MT_Movement.steps[number].mdPause;
        this.MT_Cosinus = this.MT_Movement.steps[number].mdCosinus;
        this.MT_Sinus = this.MT_Movement.steps[number].mdSinus;
        this.MT_XOrigin = this.hoPtr.hoX;
        this.MT_YOrigin = this.hoPtr.hoY;
        this.MT_XDest = this.hoPtr.hoX + this.MT_Movement.steps[number].mdDx;
        this.MT_YDest = this.hoPtr.hoY + this.MT_Movement.steps[number].mdDy;
        this.hoPtr.roc.rcDir = this.MT_Movement.steps[number].mdDir;
        mtBranche();
    }

    void mtGoArriere(int number) {
        if (number >= this.MT_Movement.steps.length) {
            stop();
            return;
        }
        this.MT_Direction = true;
        this.MT_MoveNumber = number;
        this.MT_Cosinus = -this.MT_Movement.steps[number].mdCosinus;
        this.MT_Sinus = -this.MT_Movement.steps[number].mdSinus;
        this.MT_XOrigin = this.hoPtr.hoX;
        this.MT_YOrigin = this.hoPtr.hoY;
        this.MT_XDest = this.hoPtr.hoX - this.MT_Movement.steps[number].mdDx;
        this.MT_YDest = this.hoPtr.hoY - this.MT_Movement.steps[number].mdDy;
        int dir = this.MT_Movement.steps[number].mdDir;
        this.hoPtr.roc.rcDir = (dir + 16) & 31;
        mtBranche();
    }

    void mtBranche() {
        this.MT_Longueur = this.MT_Movement.steps[this.MT_MoveNumber].mdLength;
        int speed = this.MT_Movement.steps[this.MT_MoveNumber].mdSpeed;
        int pause = this.MT_Pause;
        if (pause != 0) {
            this.MT_Pause = pause * 20;
            speed |= 32768;
            this.rmStopSpeed = speed;
        }
        if (this.rmStopSpeed != 0) {
            speed = 0;
        }
        if (speed != this.MT_Speed || speed != 0) {
            this.MT_Speed = speed & 255;
            this.hoPtr.rom.rmMoveFlag = true;
            this.MT_FlagBranch = true;
        }
        this.hoPtr.roc.rcSpeed = this.MT_Speed;
    }

    void mtMessages() {
        if (this.hoPtr.hoMark1 == this.hoPtr.hoAdRunHeader.rhLoopCount) {
            this.hoPtr.hoAdRunHeader.rhEvtProg.rhCurParam0 = 0;
            this.hoPtr.hoAdRunHeader.rhEvtProg.handle_Event(this.hoPtr, (this.hoPtr.hoType & 65535) | (-1310720));
            this.hoPtr.hoAdRunHeader.rhEvtProg.handle_Event(this.hoPtr, (this.hoPtr.hoType & 65535) | (-2293760));
        }
        if (this.hoPtr.hoMark2 == this.hoPtr.hoAdRunHeader.rhLoopCount) {
            this.hoPtr.hoAdRunHeader.rhEvtProg.rhCurParam0 = 0;
            this.hoPtr.hoAdRunHeader.rhEvtProg.handle_Event(this.hoPtr, (this.hoPtr.hoType & 65535) | (-1376256));
        }
    }

    boolean mtTheEnd() {
        this.MT_Speed = 0;
        this.rmStopSpeed = 0;
        this.hoPtr.rom.rmMoveFlag = true;
        return true;
    }

    void mtReposAtEnd() {
        if (this.MT_Movement.mtRepos != 0) {
            this.hoPtr.hoX = this.MT_XStart;
            this.hoPtr.hoY = this.MT_YStart;
            this.hoPtr.roc.rcChanged = true;
        }
    }

    public void mtBranchNode(String pName) {
        for (int number = 0; number < this.MT_Movement.mtNumber; number++) {
            if (this.MT_Movement.steps[number].mdName != null && pName.compareToIgnoreCase(this.MT_Movement.steps[number].mdName) == 0) {
                if (!this.MT_Direction) {
                    mtGoAvant(number);
                    this.hoPtr.hoMark1 = this.hoPtr.hoAdRunHeader.rhLoopCount;
                    this.hoPtr.hoMT_NodeName = this.MT_Movement.steps[number].mdName;
                    this.hoPtr.hoMark2 = 0;
                    mtMessages();
                } else if (number > 0) {
                    int number2 = number - 1;
                    mtGoArriere(number2);
                    this.hoPtr.hoMark1 = this.hoPtr.hoAdRunHeader.rhLoopCount;
                    this.hoPtr.hoMT_NodeName = this.MT_Movement.steps[number2].mdName;
                    this.hoPtr.hoMark2 = 0;
                    mtMessages();
                }
                this.hoPtr.rom.rmMoveFlag = true;
                return;
            }
        }
    }

    void freeMTNode() {
        this.MT_GotoNode = null;
    }

    public void mtGotoNode(String pName) {
        for (int number = 0; number < this.MT_Movement.mtNumber; number++) {
            if (this.MT_Movement.steps[number].mdName != null && pName.compareToIgnoreCase(this.MT_Movement.steps[number].mdName) == 0) {
                if (number == this.MT_MoveNumber && this.MT_Calculs == 0) {
                    return;
                }
                freeMTNode();
                this.MT_GotoNode = pName;
                if (!this.MT_Direction) {
                    if (number > this.MT_MoveNumber) {
                        if (this.MT_Speed != 0) {
                            return;
                        }
                        if ((this.rmStopSpeed & 32768) != 0) {
                            start();
                            return;
                        } else {
                            mtGoAvant(this.MT_MoveNumber);
                            return;
                        }
                    }
                    if (this.MT_Speed != 0) {
                        reverse();
                        return;
                    } else if ((this.rmStopSpeed & 32768) != 0) {
                        start();
                        reverse();
                        return;
                    } else {
                        mtGoArriere(this.MT_MoveNumber - 1);
                        return;
                    }
                }
                if (number <= this.MT_MoveNumber) {
                    if (this.MT_Speed != 0) {
                        return;
                    }
                    if ((this.rmStopSpeed & 32768) != 0) {
                        start();
                        return;
                    } else {
                        mtGoArriere(this.MT_MoveNumber - 1);
                        return;
                    }
                }
                if (this.MT_Speed != 0) {
                    reverse();
                    return;
                } else if ((this.rmStopSpeed & 32768) != 0) {
                    start();
                    reverse();
                    return;
                } else {
                    mtGoAvant(this.MT_MoveNumber);
                    return;
                }
            }
        }
    }

    @Override // Movements.CMove
    public void stop() {
        if (this.rmStopSpeed == 0) {
            this.rmStopSpeed = this.MT_Speed | 32768;
        }
        this.MT_Speed = 0;
        this.hoPtr.rom.rmMoveFlag = true;
    }

    @Override // Movements.CMove
    public void start() {
        if ((this.rmStopSpeed & 32768) != 0) {
            this.MT_Speed = this.rmStopSpeed & 32767;
            this.MT_Pause = 0;
            this.rmStopSpeed = 0;
            this.hoPtr.rom.rmMoveFlag = true;
        }
    }

    @Override // Movements.CMove
    public void reverse() {
        if (this.rmStopSpeed == 0) {
            this.hoPtr.rom.rmMoveFlag = true;
            int number = this.MT_MoveNumber;
            if (this.MT_Calculs == 0) {
                this.MT_Direction = !this.MT_Direction;
                if (this.MT_Direction) {
                    if (number == 0) {
                        this.MT_Direction = true ^ this.MT_Direction;
                        return;
                    } else {
                        mtGoArriere(number - 1);
                        return;
                    }
                }
                mtGoAvant(number);
                return;
            }
            this.MT_Direction = true ^ this.MT_Direction;
            this.MT_Cosinus = -this.MT_Cosinus;
            this.MT_Sinus = -this.MT_Sinus;
            int x1 = this.MT_XOrigin;
            int x2 = this.MT_XDest;
            this.MT_XOrigin = x2;
            this.MT_XDest = x1;
            int x3 = this.MT_YOrigin;
            int x4 = this.MT_YDest;
            this.MT_YOrigin = x4;
            this.MT_YDest = x3;
            this.hoPtr.roc.rcDir += 16;
            this.hoPtr.roc.rcDir &= 31;
            int calcul = (this.MT_Calculs >> 16) & 65535;
            this.MT_Calculs = ((this.MT_Longueur - calcul) << 16) | (65535 & this.MT_Calculs);
        }
    }

    @Override // Movements.CMove
    public void setXPosition(int x) {
        int x2 = this.hoPtr.hoX;
        this.hoPtr.hoX = x;
        int x3 = x - (x2 - this.MT_XOrigin);
        int x4 = (this.MT_XDest - this.MT_XOrigin) + x3;
        this.MT_XDest = x4;
        int x5 = this.MT_XOrigin;
        this.MT_XOrigin = x3;
        this.MT_XStart -= x5 - x3;
        this.hoPtr.rom.rmMoveFlag = true;
        this.hoPtr.roc.rcChanged = true;
        this.hoPtr.roc.rcCheckCollides = true;
    }

    @Override // Movements.CMove
    public void setYPosition(int y) {
        int y2 = this.hoPtr.hoY;
        this.hoPtr.hoY = y;
        int y3 = y - (y2 - this.MT_YOrigin);
        int y4 = (this.MT_YDest - this.MT_YOrigin) + y3;
        this.MT_YDest = y4;
        int y5 = this.MT_YOrigin;
        this.MT_YOrigin = y3;
        this.MT_YStart -= y5 - y3;
        this.hoPtr.rom.rmMoveFlag = true;
        this.hoPtr.roc.rcChanged = true;
        this.hoPtr.roc.rcCheckCollides = true;
    }

    @Override // Movements.CMove
    public void bounce() {
    }

    @Override // Movements.CMove
    public void setSpeed(int speed) {
        if (speed < 0) {
            speed = 0;
        }
        if (speed > 250) {
            speed = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        }
        this.MT_Speed = speed;
        this.hoPtr.roc.rcSpeed = speed;
        this.hoPtr.rom.rmMoveFlag = true;
    }

    @Override // Movements.CMove
    public void setMaxSpeed(int speed) {
        setSpeed(speed);
    }

    @Override // Movements.CMove
    public void setDir(int dir) {
    }
}
