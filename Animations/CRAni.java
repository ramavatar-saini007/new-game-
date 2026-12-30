package Animations;

import Events.CEvent;
import OI.CObjectCommon;
import Objects.CObject;

/* JADX INFO: loaded from: classes8.dex */
public class CRAni {
    public CObject hoPtr;
    public int raAnimCounter;
    public int raAnimDelta;
    public int raAnimDeltaSpeed;
    public int raAnimDir;
    public int raAnimDirForced;
    public CAnimDir raAnimDirOffset;
    public int raAnimForced;
    public int raAnimFrame;
    public int raAnimFrameForced;
    public int raAnimMaxSpeed;
    public int raAnimMinSpeed;
    public int raAnimNumberOfFrame;
    public CAnim raAnimOffset;
    public int raAnimOn;
    public int raAnimPreviousDir;
    public int raAnimRepeat;
    public int raAnimRepeatLoop;
    public int raAnimSpeed;
    public int raAnimSpeedForced;
    public boolean raAnimStopped;
    public int raRoutineAnimation;
    short[] anim_Defined = {0, 1, 2, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, -1};
    public float raOldAngle = -1.0f;

    public void init(CObject ho) {
        this.hoPtr = ho;
        this.raRoutineAnimation = 0;
        init_Animation(1);
        if (anim_Exist(3)) {
            this.raRoutineAnimation = 1;
            animation_Force(3);
            animation_OneLoop();
            animations();
            return;
        }
        int i = 0;
        while (this.anim_Defined[i] >= 0 && !anim_Exist(this.anim_Defined[i])) {
            i++;
        }
        if (this.anim_Defined[i] < 0 && anim_Exist(4)) {
            this.raRoutineAnimation = 2;
            animation_Force(4);
            animation_OneLoop();
            animations();
        }
    }

    public void init_Animation(int anim) {
        this.hoPtr.roc.rcAnim = anim;
        this.raAnimStopped = false;
        this.raAnimForced = 0;
        this.raAnimDirForced = 0;
        this.raAnimSpeedForced = 0;
        this.raAnimFrameForced = 0;
        this.raAnimCounter = 0;
        this.raAnimFrame = 0;
        this.raAnimOffset = null;
        this.raAnimDirOffset = null;
        this.raAnimOn = -1;
        this.raAnimMinSpeed = -1;
        this.raAnimPreviousDir = -1;
        this.raAnimOffset = null;
        this.raAnimDirOffset = null;
        animations();
    }

    void check_Animate() {
        animIn(0);
    }

    public void extAnimations(int anim) {
        this.hoPtr.roc.rcAnim = anim;
        animate();
    }

    public boolean animate() {
        switch (this.raRoutineAnimation) {
            case 0:
                return animations();
            case 1:
                anim_Appear();
                return false;
            case 2:
                anim_Disappear();
                return false;
            default:
                return false;
        }
    }

    public boolean animations() {
        int x = this.hoPtr.hoX;
        this.hoPtr.roc.rcOldX = x;
        int x2 = x - this.hoPtr.hoImgXSpot;
        this.hoPtr.roc.rcOldX1 = x2;
        this.hoPtr.roc.rcOldX2 = x2 + this.hoPtr.hoImgWidth;
        int y = this.hoPtr.hoY;
        this.hoPtr.roc.rcOldY = y;
        int y2 = y - this.hoPtr.hoImgYSpot;
        this.hoPtr.roc.rcOldY1 = y2;
        this.hoPtr.roc.rcOldY2 = y2 + this.hoPtr.hoImgHeight;
        this.hoPtr.roc.rcOldImage = this.hoPtr.roc.rcImage;
        this.hoPtr.roc.rcOldAngle = this.hoPtr.roc.rcAngle;
        return animIn(1);
    }

    public boolean animIn(int vbl) {
        int frame;
        boolean z;
        int i;
        int image;
        CAnimDir adPtr;
        int dir;
        CObjectCommon ocPtr = this.hoPtr.hoCommon;
        int speed = this.hoPtr.roc.rcSpeed;
        int anim = this.hoPtr.roc.rcAnim;
        if (this.raAnimSpeedForced != 0) {
            speed = this.raAnimSpeedForced - 1;
        }
        if (anim == 1) {
            if (speed == 0) {
                anim = 0;
            }
            if (speed >= 75) {
                anim = 2;
            }
        }
        if (this.raAnimForced != 0) {
            anim = this.raAnimForced - 1;
        }
        if (anim != this.raAnimOn) {
            this.raAnimOn = anim;
            if (anim >= ocPtr.ocAnimations.ahAnimMax) {
                anim = ocPtr.ocAnimations.ahAnimMax - 1;
            }
            CAnim anPtr = ocPtr.ocAnimations.ahAnims[anim];
            if (anPtr != this.raAnimOffset) {
                this.raAnimOffset = anPtr;
                this.raAnimDir = -1;
                this.raAnimFrame = 0;
                if ((this.hoPtr.hoOEFlags & 1048576) == 0) {
                    this.raAnimCounter = 0;
                }
            }
        }
        int dir2 = this.hoPtr.roc.rcDir % 32;
        boolean bAngle = false;
        if (dir2 < 0) {
            dir2 += 32;
        }
        if (this.raAnimDirForced != 0) {
            dir2 = this.raAnimDirForced - 1;
        }
        if (this.raAnimDir != dir2) {
            this.raAnimDir = dir2;
            if (this.raAnimOffset.anDirs[dir2] == null) {
                if ((this.raAnimOffset.anAntiTrigo[dir2] & CEvent.EVFLAGS_BAD) != 0) {
                    dir = this.raAnimOffset.anAntiTrigo[dir2] & 63;
                } else if ((this.raAnimOffset.anTrigo[dir2] & CEvent.EVFLAGS_BAD) != 0) {
                    dir = this.raAnimOffset.anTrigo[dir2] & 63;
                } else {
                    int offset = dir2;
                    if (this.raAnimPreviousDir < 0) {
                        dir = this.raAnimOffset.anTrigo[dir2] & 63;
                    } else if (((dir2 - this.raAnimPreviousDir) & 31) > 15) {
                        dir = this.raAnimOffset.anTrigo[offset] & 63;
                    } else {
                        dir = this.raAnimOffset.anAntiTrigo[offset] & 63;
                    }
                }
                adPtr = this.raAnimOffset.anDirs[dir];
            } else {
                this.raAnimPreviousDir = dir2;
                adPtr = this.raAnimOffset.anDirs[dir2];
            }
            if (this.raAnimOffset.anDirs[0] != null && (this.hoPtr.hoCommon.ocFlags2 & 64) != 0) {
                adPtr = this.raAnimOffset.anDirs[0];
                this.hoPtr.roc.rcAngle = (this.raAnimDir * 360) / 32;
                this.raAnimDirOffset = null;
                bAngle = true;
            }
            if (this.raAnimDirOffset != adPtr) {
                this.raAnimDirOffset = adPtr;
                this.raAnimRepeat = adPtr.adRepeat;
                this.raAnimRepeatLoop = adPtr.adRepeatFrame;
                int minSpeed = adPtr.adMinSpeed;
                int maxSpeed = adPtr.adMaxSpeed;
                if (minSpeed != this.raAnimMinSpeed || maxSpeed != this.raAnimMaxSpeed) {
                    this.raAnimMinSpeed = minSpeed;
                    this.raAnimMaxSpeed = maxSpeed;
                    this.raAnimDeltaSpeed = maxSpeed - minSpeed;
                    this.raAnimDelta = minSpeed;
                    this.raAnimSpeed = -1;
                }
                this.raAnimNumberOfFrame = adPtr.adNumberOfFrame;
                if (this.raAnimFrameForced != 0 && this.raAnimFrameForced - 1 >= this.raAnimNumberOfFrame) {
                    this.raAnimFrameForced = 0;
                }
                if (this.raAnimFrame >= this.raAnimNumberOfFrame) {
                    this.raAnimFrame = 0;
                }
                int image2 = adPtr.adFrames[this.raAnimFrame];
                if (!this.raAnimStopped) {
                    this.hoPtr.roc.rcImage = image2;
                    if (this.hoPtr.updateImageInfo()) {
                        this.hoPtr.roc.rcChanged = true;
                        this.hoPtr.roc.rcCheckCollides = true;
                    }
                }
                if (this.raAnimNumberOfFrame == 1) {
                    if (this.raAnimMinSpeed == 0) {
                        this.raAnimNumberOfFrame = 0;
                    }
                    if (this.hoPtr.roc.rcImage == 0) {
                        return false;
                    }
                    this.hoPtr.updateImageInfo();
                    return false;
                }
            }
        }
        if (vbl == 0 && this.raAnimFrameForced == 0) {
            return false;
        }
        if (!bAngle && this.raAnimNumberOfFrame == 0 && anim != 4) {
            return false;
        }
        int delta = this.raAnimDeltaSpeed;
        if (speed != this.raAnimSpeed) {
            this.raAnimSpeed = speed;
            if (delta == 0) {
                this.raAnimDelta = this.raAnimMinSpeed;
                if (this.raAnimSpeedForced != 0) {
                    this.raAnimDelta = this.raAnimSpeedForced - 1;
                }
            } else {
                int deltaSpeed = this.hoPtr.roc.rcMaxSpeed - this.hoPtr.roc.rcMinSpeed;
                if (deltaSpeed == 0) {
                    if (this.raAnimSpeedForced != 0) {
                        int delta2 = ((delta * speed) / 100) + this.raAnimMinSpeed;
                        if (delta2 > this.raAnimMaxSpeed) {
                            delta2 = this.raAnimMaxSpeed;
                        }
                        this.raAnimDelta = delta2;
                    } else {
                        this.raAnimDelta = (delta / 2) + this.raAnimMinSpeed;
                    }
                } else {
                    int delta3 = ((delta * speed) / deltaSpeed) + this.raAnimMinSpeed;
                    if (delta3 > this.raAnimMaxSpeed) {
                        delta3 = this.raAnimMaxSpeed;
                    }
                    this.raAnimDelta = delta3;
                }
            }
        }
        CAnimDir adPtr2 = this.raAnimDirOffset;
        int frame2 = this.raAnimFrameForced;
        if (frame2 != 0) {
            frame = frame2 - 1;
        } else {
            if (this.raAnimDelta == 0 || this.raAnimStopped) {
                return false;
            }
            int counter = this.raAnimCounter;
            frame = this.raAnimFrame;
            int aDelta = this.raAnimDelta;
            if ((this.hoPtr.hoAdRunHeader.rhFrame.leFlags & 32768) == 0 || this.hoPtr.hoAdRunHeader.rh4EventCount <= 0) {
                z = true;
            } else {
                z = true;
                aDelta = (int) (((double) aDelta) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef);
            }
            int counter2 = counter + aDelta;
            while (counter2 > 100) {
                counter2 -= 100;
                frame++;
                if (frame < this.raAnimNumberOfFrame) {
                    z = true;
                } else {
                    frame = this.raAnimRepeatLoop;
                    if (this.raAnimRepeat != 0) {
                        this.raAnimRepeat--;
                        if (this.raAnimRepeat == 0) {
                            this.raAnimFrame = this.raAnimNumberOfFrame - 1;
                            if (this.raAnimFrame >= 0) {
                                i = 0;
                            } else {
                                i = 0;
                                this.raAnimFrame = 0;
                            }
                            this.raAnimNumberOfFrame = i;
                            if (this.raAnimForced != 0) {
                                this.raAnimForced = i;
                                this.raAnimDirForced = i;
                                this.raAnimSpeedForced = i;
                            }
                            if (this.raAnimFrame < adPtr2.adNumberOfFrame && (image = adPtr2.adFrames[this.raAnimFrame]) != this.hoPtr.roc.rcImage) {
                                this.hoPtr.roc.rcImage = image;
                                boolean z2 = z;
                                this.hoPtr.roc.rcChanged = z2;
                                this.hoPtr.roc.rcCheckCollides = z2;
                            }
                            this.raAnimCounter = counter2;
                            if ((this.hoPtr.hoAdRunHeader.rhGameFlags & 512) != 0) {
                                return false;
                            }
                            if (bAngle) {
                                this.hoPtr.roc.rcChanged = true;
                                this.hoPtr.roc.rcCheckCollides = true;
                                this.hoPtr.updateImageInfo();
                            }
                            int cond = (-131072) | (this.hoPtr.hoType & 65535);
                            this.hoPtr.hoAdRunHeader.rhEvtProg.rhCurParam0 = this.hoPtr.roa.raAnimOn;
                            return this.hoPtr.hoAdRunHeader.rhEvtProg.handle_Event(this.hoPtr, cond);
                        }
                    }
                    z = true;
                }
            }
            this.raAnimCounter = counter2;
        }
        this.raAnimFrame = frame;
        this.hoPtr.roc.rcChanged = true;
        this.hoPtr.roc.rcCheckCollides = true;
        int image3 = adPtr2.adFrames[frame];
        if (image3 != this.hoPtr.roc.rcImage || this.raOldAngle != this.hoPtr.roc.rcAngle) {
            this.hoPtr.roc.rcImage = image3;
            this.raOldAngle = this.hoPtr.roc.rcAngle;
            this.hoPtr.updateImageInfo();
            return false;
        }
        return false;
    }

    public boolean anim_Exist(int animId) {
        CAnimHeader ahPtr = this.hoPtr.hoCommon.ocAnimations;
        if (ahPtr.ahAnimExists[animId] == 0) {
            return false;
        }
        return true;
    }

    public void animation_OneLoop() {
        if (this.raAnimRepeat == 0) {
            this.raAnimRepeat = 1;
        }
    }

    public void animation_Force(int anim) {
        this.raAnimForced = anim + 1;
        animIn(0);
    }

    public void animation_Restore() {
        this.raAnimForced = 0;
        animIn(0);
    }

    public void animDir_Force(int dir) {
        this.raAnimDirForced = (dir & 31) + 1;
        animIn(0);
    }

    public void animDir_Restore() {
        this.raAnimDirForced = 0;
        animIn(0);
    }

    public void animSpeed_Force(int speed) {
        if (speed < 0) {
            speed = 0;
        }
        if (speed > 100) {
            speed = 100;
        }
        this.raAnimSpeedForced = speed + 1;
        animIn(0);
    }

    public void animSpeed_Restore() {
        this.raAnimCounter = 0;
        this.raAnimSpeedForced = 0;
        animIn(0);
    }

    public void anim_Restart() {
        this.raAnimOn = -1;
        animIn(0);
    }

    public void animFrame_Force(int frame) {
        if (frame >= this.raAnimNumberOfFrame) {
            frame = this.raAnimNumberOfFrame - 1;
        }
        if (frame < 0) {
            frame = 0;
        }
        this.raAnimFrameForced = frame + 1;
        animIn(0);
    }

    public void animFrame_Restore() {
        this.raAnimFrameForced = 0;
        animIn(0);
    }

    public void anim_Appear() {
        animIn(1);
        if (this.raAnimForced != 4) {
            if (anim_Exist(0) || anim_Exist(1) || anim_Exist(2)) {
                this.raRoutineAnimation = 0;
                animation_Restore();
            } else {
                this.raRoutineAnimation = 2;
                this.hoPtr.hoAdRunHeader.init_Disappear(this.hoPtr);
            }
        }
    }

    void anim_Disappear() {
        animIn(1);
        if (this.raAnimForced != 5) {
            this.hoPtr.hoAdRunHeader.destroy_Add(this.hoPtr.hoNumber);
        }
    }
}
