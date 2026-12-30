package Movements;

import Events.CEvent;
import Objects.CObject;
import RunLoop.CObjInfo;
import RunLoop.CRun;
import Services.CPoint;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.internal.view.SupportMenu;
import androidx.core.location.LocationRequestCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.material.internal.ViewUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CMove {
    public static final byte MVTOPT_8DIR_STICK = 1;
    public CObject hoPtr;
    public int rmAcc;
    public int rmAccValue;
    public short rmCollisionCount;
    public int rmDec;
    public int rmDecValue;
    public byte rmOpt;
    public int rmStopSpeed;
    public static final int[] Cosinus32 = {256, 251, 236, 212, 181, 142, 97, 49, 0, -49, -97, -142, -181, -212, -236, -251, -256, -251, -236, -212, -181, -142, -97, -49, 0, 49, 97, 142, 181, 212, 236, 251};
    public static final int[] Sinus32 = {0, -49, -97, -142, -181, -212, -236, -251, -256, -251, -236, -212, -181, -142, -97, -49, 0, 49, 97, 142, 181, 212, 236, 251, 256, 251, 236, 212, 181, 142, 97, 49};
    static int[] accelerators = {2, 3, 4, 6, 8, 10, 12, 16, 20, 24, 48, 56, 64, 72, 80, 88, 96, LocationRequestCompat.QUALITY_LOW_POWER, 112, 120, 144, 160, 176, 192, 208, 224, 240, 256, 272, 288, 320, 336, 352, 368, 384, 400, TypedValues.Cycle.TYPE_PATH_ROTATE, 432, 448, 480, 512, 544, 560, 592, 624, 640, 672, 688, 720, 736, ViewUtils.EDGE_TO_EDGE_FLAGS, 784, 816, 848, 864, 896, 928, 944, 976, 992, 1024, 1120, 1216, 1312, 1440, 1536, 1632, 1728, 1824, 1952, 2048, 2240, 2432, 2688, 2880, 3072, 3264, 3456, 3712, 3904, 4096, 6544, 4914, 5216, 5732, 6144, 6553, 6962, 7366, 7780, 8192, 9836, 11672, 13316, 14960, 16604, 18248, 19892, 21504, 25600, 25600};
    public static byte[] Joy2Dir = {-1, 8, 24, -1, CEvent.EVFLAGS_NOTDONEINSTART, 12, 20, CEvent.EVFLAGS_NOTDONEINSTART, 0, 4, 28, 0, -1, 8, 24, -1};
    public static final int[] CosSurSin32 = {2599, 0, 844, 31, 479, 30, 312, 29, 210, 28, 137, 27, 78, 26, 25, 25, 0, 24};
    public static final int[] mvap_TableDirs = {0, -2, 0, 2, 0, -4, 0, 4, 0, -8, 0, 8, -4, 0, -8, 0, 0, 0, -2, -2, 2, 2, -4, -4, 4, 4, -8, -8, 8, 8, -4, 4, -8, 8, 0, 0, -2, 0, 2, 0, -4, 0, 4, 0, -8, 0, 8, 0, 0, 4, 0, 8, 0, 0, -2, 2, 2, -2, -4, 4, 4, -4, -8, 8, 8, -8, 4, 4, 8, 8, 0, 0, 0, 2, 0, -2, 0, 4, 0, -4, 0, 8, 0, -8, 4, 0, 8, 0, 0, 0, 2, 2, -2, -2, 4, 4, -4, -4, 8, 8, -8, -8, 4, -4, 8, -8, 0, 0, 2, 0, -2, 0, 4, 0, -4, 0, 8, 0, -8, 0, 0, -4, 0, -8, 0, 0, 2, -2, -2, 2, 4, -4, -4, 4, 8, -8, -8, 8, -4, -4, -8, -8, 0, 0};

    public abstract void bounce();

    public abstract void init(CObject cObject, CMoveDef cMoveDef);

    public abstract void kill();

    public abstract void move();

    public abstract void reverse();

    public abstract void setDir(int i);

    public abstract void setMaxSpeed(int i);

    public abstract void setSpeed(int i);

    public abstract void setXPosition(int i);

    public abstract void setYPosition(int i);

    public abstract void start();

    public abstract void stop();

    public boolean newMake_Move(int speed, int angle) {
        int speedShift;
        CRun cRun = this.hoPtr.hoAdRunHeader;
        cRun.rh3CollisionCount = (short) (cRun.rh3CollisionCount + 1);
        this.rmCollisionCount = this.hoPtr.hoAdRunHeader.rh3CollisionCount;
        this.hoPtr.rom.rmMoveFlag = false;
        if (speed == 0) {
            this.hoPtr.hoAdRunHeader.newHandle_Collisions(this.hoPtr);
            return false;
        }
        if ((this.hoPtr.hoAdRunHeader.rhFrame.leFlags & 32768) != 0) {
            speedShift = (int) (((double) speed) * this.hoPtr.hoAdRunHeader.rh4MvtTimerCoef * 32.0d);
        } else {
            speedShift = speed << 5;
        }
        while (speedShift > 2048) {
            long x = (((long) this.hoPtr.hoX) << 16) | ((long) (this.hoPtr.hoCalculX & 65535));
            long y = (((long) this.hoPtr.hoY) << 16) | ((long) (this.hoPtr.hoCalculY & 65535));
            long x2 = x + (((long) Cosinus32[angle]) * 2048);
            long y2 = y + (((long) Sinus32[angle]) * 2048);
            this.hoPtr.hoCalculX = ((int) x2) & 65535;
            this.hoPtr.hoX = (int) (x2 >> 16);
            this.hoPtr.hoCalculY = ((int) y2) & 65535;
            this.hoPtr.hoY = (int) (y2 >> 16);
            this.hoPtr.hoAdRunHeader.newHandle_Collisions(this.hoPtr);
            if (this.hoPtr.rom.rmMoveFlag) {
                break;
            }
            speedShift -= 2048;
        }
        if (!this.hoPtr.rom.rmMoveFlag) {
            long x3 = (((long) this.hoPtr.hoX) << 16) | ((long) (this.hoPtr.hoCalculX & 65535));
            long y3 = (((long) this.hoPtr.hoY) << 16) | ((long) (this.hoPtr.hoCalculY & 65535));
            long x4 = x3 + (((long) Cosinus32[angle]) * ((long) speedShift));
            long y4 = y3 + (((long) Sinus32[angle]) * ((long) speedShift));
            this.hoPtr.hoCalculX = ((int) x4) & 65535;
            this.hoPtr.hoX = (int) (x4 >> 16);
            this.hoPtr.hoCalculY = 65535 & ((int) y4);
            this.hoPtr.hoY = (int) (y4 >> 16);
            this.hoPtr.hoAdRunHeader.newHandle_Collisions(this.hoPtr);
        }
        this.hoPtr.roc.rcChanged = true;
        if (!this.hoPtr.rom.rmMoveFlag) {
            this.hoPtr.hoAdRunHeader.rhVBLObjet = 0;
        }
        return this.hoPtr.rom.rmMoveFlag;
    }

    public void moveAtStart(CMoveDef mvPtr) {
        if (mvPtr.mvMoveAtStart == 0) {
            stop();
        }
    }

    public int getAccelerator(int acceleration) {
        if (acceleration <= 100) {
            return accelerators[acceleration];
        }
        return acceleration << 8;
    }

    public void mv_Approach(boolean bStickToObjects) {
        if (bStickToObjects) {
            mb_Approach(false);
        }
        switch (this.hoPtr.hoAdRunHeader.rhEvtProg.rhCurCode & SupportMenu.CATEGORY_MASK) {
            case -917504:
            case -851968:
                int index = (this.hoPtr.roc.rcDir >> 2) * 18;
                while (!tst_Position(this.hoPtr.hoX + mvap_TableDirs[index], this.hoPtr.hoY + mvap_TableDirs[index + 1], false)) {
                    index += 2;
                    if (mvap_TableDirs[index] == 0 && mvap_TableDirs[index + 1] == 0) {
                        if (0 == 0) {
                            this.hoPtr.hoX = this.hoPtr.roc.rcOldX;
                            this.hoPtr.hoY = this.hoPtr.roc.rcOldY;
                            if (this.hoPtr.roc.rcOldImage >= 0) {
                                this.hoPtr.roc.rcImage = this.hoPtr.roc.rcOldImage;
                            }
                            this.hoPtr.roc.rcAngle = this.hoPtr.roc.rcOldAngle;
                        }
                        break;
                    }
                }
                this.hoPtr.hoX += mvap_TableDirs[index];
                this.hoPtr.hoY += mvap_TableDirs[index + 1];
                break;
            case -786432:
                int x = this.hoPtr.hoX - this.hoPtr.hoImgXSpot;
                int y = this.hoPtr.hoY - this.hoPtr.hoImgYSpot;
                int dir = this.hoPtr.hoAdRunHeader.quadran_Out(x, y, this.hoPtr.hoImgWidth + x, this.hoPtr.hoImgHeight + y);
                int x2 = this.hoPtr.hoX;
                int y2 = this.hoPtr.hoY;
                if ((dir & 1) != 0) {
                    x2 = this.hoPtr.hoImgXSpot;
                }
                if ((dir & 2) != 0) {
                    x2 = (this.hoPtr.hoAdRunHeader.rhLevelSx - this.hoPtr.hoImgWidth) + this.hoPtr.hoImgXSpot;
                }
                if ((dir & 4) != 0) {
                    y2 = this.hoPtr.hoImgYSpot;
                }
                if ((dir & 8) != 0) {
                    y2 = (this.hoPtr.hoAdRunHeader.rhLevelSy - this.hoPtr.hoImgHeight) + this.hoPtr.hoImgYSpot;
                }
                this.hoPtr.hoX = x2;
                this.hoPtr.hoY = y2;
                break;
        }
    }

    void mb_Approach(boolean flag) {
        switch (this.hoPtr.hoAdRunHeader.rhEvtProg.rhCurCode & SupportMenu.CATEGORY_MASK) {
            case -917504:
            case -851968:
                CPoint pt = new CPoint();
                if (mbApproachSprite(this.hoPtr.hoX, this.hoPtr.hoY, this.hoPtr.roc.rcOldX, this.hoPtr.roc.rcOldY, flag, pt)) {
                    this.hoPtr.hoX = pt.x;
                    this.hoPtr.hoY = pt.y;
                } else {
                    int index = (this.hoPtr.roc.rcDir >> 2) * 18;
                    while (!tst_Position(this.hoPtr.hoX + mvap_TableDirs[index], this.hoPtr.hoY + mvap_TableDirs[index + 1], flag)) {
                        index += 2;
                        if (mvap_TableDirs[index] == 0 && mvap_TableDirs[index + 1] == 0) {
                            if (!flag) {
                                this.hoPtr.hoX = this.hoPtr.roc.rcOldX;
                                this.hoPtr.hoY = this.hoPtr.roc.rcOldY;
                                if (this.hoPtr.roc.rcOldImage >= 0) {
                                    this.hoPtr.roc.rcImage = this.hoPtr.roc.rcOldImage;
                                }
                                this.hoPtr.roc.rcAngle = this.hoPtr.roc.rcOldAngle;
                            }
                            break;
                        }
                    }
                    this.hoPtr.hoX += mvap_TableDirs[index];
                    this.hoPtr.hoY += mvap_TableDirs[index + 1];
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
                }
                if ((dir & 2) != 0) {
                    x2 = (this.hoPtr.hoAdRunHeader.rhLevelSx - this.hoPtr.hoImgWidth) + this.hoPtr.hoImgXSpot;
                }
                if ((dir & 4) != 0) {
                    y2 = this.hoPtr.hoImgYSpot;
                }
                if ((dir & 8) != 0) {
                    y2 = (this.hoPtr.hoAdRunHeader.rhLevelSy - this.hoPtr.hoImgHeight) + this.hoPtr.hoImgYSpot;
                }
                this.hoPtr.hoX = x2;
                this.hoPtr.hoY = y2;
                break;
        }
    }

    public boolean tst_SpritePosition(int x, int y, short htFoot, short planCol, boolean flag) {
        short[] pOiColList;
        short sprOi = -1;
        if (flag) {
            sprOi = this.hoPtr.hoOi;
        }
        CObjInfo oilPtr = this.hoPtr.hoOiList;
        if ((oilPtr.oilLimitFlags & 15) != 0) {
            int xx = x - this.hoPtr.hoImgXSpot;
            int yy = y - this.hoPtr.hoImgYSpot;
            if ((this.hoPtr.hoAdRunHeader.quadran_Out(xx, yy, this.hoPtr.hoImgWidth + xx, this.hoPtr.hoImgHeight + yy) & oilPtr.oilLimitFlags) != 0) {
                return false;
            }
        }
        if ((oilPtr.oilLimitFlags & 16) != 0 && this.hoPtr.hoAdRunHeader.colMask_TestObject_IXY(this.hoPtr, this.hoPtr.roc.rcImage, this.hoPtr.roc.rcAngle, this.hoPtr.roc.rcScaleX, this.hoPtr.roc.rcScaleY, x, y, htFoot, planCol) != 0) {
            return false;
        }
        if (oilPtr.oilLimitList == -1) {
            return true;
        }
        if (this.hoPtr.hoOiList == null) {
            pOiColList = null;
        } else {
            short[] pOiColList2 = this.hoPtr.hoOiList.oilColList;
            pOiColList = pOiColList2;
        }
        ArrayList<CObject> list = this.hoPtr.hoAdRunHeader.objectAllCol_IXY(this.hoPtr, this.hoPtr.roc.rcImage, this.hoPtr.roc.rcAngle, this.hoPtr.roc.rcScaleX, this.hoPtr.roc.rcScaleY, x, y, pOiColList);
        if (list == null) {
            return true;
        }
        short[] lb = this.hoPtr.hoAdRunHeader.rhEvtProg.limitBuffer;
        int list_size = list.size();
        for (int index = 0; index < list_size; index++) {
            CObject hoSprite = list.get(index);
            short oi = hoSprite.hoOi;
            if (oi != sprOi) {
                for (int ll = oilPtr.oilLimitList; lb[ll] >= 0; ll++) {
                    if (lb[ll] == oi) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean tst_Position(int x, int y, boolean flag) {
        short[] pOiColList;
        short sprOi = -1;
        if (flag) {
            sprOi = this.hoPtr.hoOi;
        }
        CObjInfo oilPtr = this.hoPtr.hoOiList;
        if ((oilPtr.oilLimitFlags & 15) != 0) {
            int xx = x - this.hoPtr.hoImgXSpot;
            int yy = y - this.hoPtr.hoImgYSpot;
            int dir = this.hoPtr.hoAdRunHeader.quadran_Out(xx, yy, this.hoPtr.hoImgWidth + xx, this.hoPtr.hoImgHeight + yy);
            if ((oilPtr.oilLimitFlags & dir) != 0) {
                return false;
            }
        }
        if ((oilPtr.oilLimitFlags & 16) != 0 && this.hoPtr.hoAdRunHeader.colMask_TestObject_IXY(this.hoPtr, this.hoPtr.roc.rcImage, this.hoPtr.roc.rcAngle, this.hoPtr.roc.rcScaleX, this.hoPtr.roc.rcScaleY, x, y, 0, 1) != 0) {
            return false;
        }
        if (oilPtr.oilLimitList == -1) {
            return true;
        }
        if (this.hoPtr.hoOiList == null) {
            pOiColList = null;
        } else {
            short[] pOiColList2 = this.hoPtr.hoOiList.oilColList;
            pOiColList = pOiColList2;
        }
        ArrayList<CObject> list = this.hoPtr.hoAdRunHeader.objectAllCol_IXY(this.hoPtr, this.hoPtr.roc.rcImage, this.hoPtr.roc.rcAngle, this.hoPtr.roc.rcScaleX, this.hoPtr.roc.rcScaleY, x, y, pOiColList);
        if (list == null) {
            return true;
        }
        short[] lb = this.hoPtr.hoAdRunHeader.rhEvtProg.limitBuffer;
        int list_size = list.size();
        for (int index = 0; index < list_size; index++) {
            CObject hoSprite = list.get(index);
            short oi = hoSprite.hoOi;
            if (oi != sprOi) {
                for (int ll = oilPtr.oilLimitList; lb[ll] >= 0; ll++) {
                    if (lb[ll] == oi) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    boolean mpApproachSprite(int destX, int destY, int maxX, int maxY, short htFoot, short planCol, CPoint ptFinal) {
        CMove cMove = this;
        int x = (destX + maxX) / 2;
        int presY = destY;
        int loinX = maxX;
        int loinY = maxY;
        int x2 = x;
        int y = (destY + maxY) / 2;
        int presX = destX;
        while (true) {
            if (cMove.tst_SpritePosition(cMove.hoPtr.hoAdRunHeader.rhWindowX + x2, cMove.hoPtr.hoAdRunHeader.rhWindowY + y, htFoot, planCol, false)) {
                loinX = x2;
                loinY = y;
                int oldX = x2;
                int oldY = y;
                x2 = (loinX + presX) / 2;
                y = (loinY + presY) / 2;
                if (x2 == oldX && y == oldY) {
                    if ((loinX != presX || loinY != presY) && cMove.tst_SpritePosition(cMove.hoPtr.hoAdRunHeader.rhWindowX + presX, cMove.hoPtr.hoAdRunHeader.rhWindowY + presY, htFoot, planCol, false)) {
                        x2 = presX;
                        y = presY;
                    }
                    ptFinal.x = x2;
                    ptFinal.y = y;
                    return true;
                }
            } else {
                presX = x2;
                presY = y;
                int oldX2 = x2;
                int oldY2 = y;
                x2 = (loinX + presX) / 2;
                y = (loinY + presY) / 2;
                if (x2 != oldX2 || y != oldY2) {
                    cMove = this;
                } else {
                    if ((loinX != presX || loinY != presY) && cMove.tst_SpritePosition(cMove.hoPtr.hoAdRunHeader.rhWindowX + loinX, cMove.hoPtr.hoAdRunHeader.rhWindowY + loinY, htFoot, planCol, false)) {
                        ptFinal.x = loinX;
                        ptFinal.y = loinY;
                        return true;
                    }
                    ptFinal.x = x2;
                    ptFinal.y = y;
                    return false;
                }
            }
        }
    }

    boolean mbApproachSprite(int destX, int destY, int maxX, int maxY, boolean flag, CPoint ptFinal) {
        int presX = destX;
        int presY = destY;
        int loinX = maxX;
        int loinY = maxY;
        int x = (presX + loinX) / 2;
        int y = (presY + loinY) / 2;
        while (true) {
            if (tst_Position(x, y, flag)) {
                loinX = x;
                loinY = y;
                int oldX = x;
                int oldY = y;
                x = (loinX + presX) / 2;
                y = (loinY + presY) / 2;
                if (x == oldX && y == oldY) {
                    if ((loinX != presX || loinY != presY) && tst_Position(presX, presY, flag)) {
                        x = presX;
                        y = presY;
                    }
                    ptFinal.x = x;
                    ptFinal.y = y;
                    return true;
                }
            } else {
                presX = x;
                presY = y;
                int oldX2 = x;
                int oldY2 = y;
                x = (loinX + presX) / 2;
                y = (loinY + presY) / 2;
                if (x == oldX2 && y == oldY2) {
                    if ((loinX != presX || loinY != presY) && tst_Position(loinX, loinY, flag)) {
                        ptFinal.x = loinX;
                        ptFinal.y = loinY;
                        return true;
                    }
                    ptFinal.x = x;
                    ptFinal.y = y;
                    return false;
                }
            }
        }
    }

    public static int getDeltaX(int pente, int angle) {
        return (Cosinus32[angle] * pente) / 256;
    }

    public static int getDeltaY(int pente, int angle) {
        return (Sinus32[angle] * pente) / 256;
    }

    public void setAcc(int acc) {
        if (acc < 0) {
            acc = 0;
        }
        this.rmAcc = acc;
        this.rmAccValue = getAccelerator(acc);
        if (this.hoPtr.roc.rcMovementType == 14) {
            CMoveExtension mvt = (CMoveExtension) this;
            mvt.movement.setAcc(acc);
        }
    }

    public void setDec(int dec) {
        if (dec < 0) {
            dec = 0;
        }
        this.rmDec = dec;
        this.rmDecValue = getAccelerator(dec);
        if (this.hoPtr.roc.rcMovementType == 14) {
            CMoveExtension mvt = (CMoveExtension) this;
            mvt.movement.setDec(dec);
        }
    }

    public void setRotSpeed(int speed) {
        if (this.hoPtr.roc.rcMovementType == 2) {
            if (speed > 250) {
                speed = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
            }
            if (speed < 0) {
                speed = 0;
            }
            CMoveRace mRace = (CMoveRace) this;
            mRace.setRotSpeed(speed);
        }
        if (this.hoPtr.roc.rcMovementType == 14) {
            CMoveExtension mvt = (CMoveExtension) this;
            mvt.movement.setRotSpeed(speed);
        }
    }

    public void set8Dirs(int dirs) {
        if (this.hoPtr.roc.rcMovementType == 3) {
            CMoveGeneric mGeneric = (CMoveGeneric) this;
            mGeneric.set8Dirs(dirs);
        }
        if (this.hoPtr.roc.rcMovementType == 14) {
            CMoveExtension mvt = (CMoveExtension) this;
            mvt.movement.set8Dirs(dirs);
        }
    }

    public void setGravity(int gravity) {
        if (this.hoPtr.roc.rcMovementType == 9) {
            if (gravity > 250) {
                gravity = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
            }
            if (gravity < 0) {
                gravity = 0;
            }
            CMovePlatform mPlatform = (CMovePlatform) this;
            mPlatform.setGravity(gravity);
        }
        if (this.hoPtr.roc.rcMovementType == 14) {
            CMoveExtension mvt = (CMoveExtension) this;
            mvt.movement.setGravity(gravity);
        }
    }

    public int getDir() {
        if (this.hoPtr.roc.rcMovementType == 14) {
            CMoveExtension mvt = (CMoveExtension) this;
            return mvt.movement.getDir();
        }
        return this.hoPtr.roc.rcDir;
    }

    public int getSpeed() {
        if (this.hoPtr.roc.rcMovementType == 14) {
            CMoveExtension mvt = (CMoveExtension) this;
            return mvt.movement.getSpeed();
        }
        return this.hoPtr.roc.rcSpeed;
    }

    public int getAcc() {
        if (this.hoPtr.roc.rcMovementType == 14) {
            CMoveExtension mvt = (CMoveExtension) this;
            return mvt.movement.getAcceleration();
        }
        return this.rmAcc;
    }

    public int getDec() {
        if (this.hoPtr.roc.rcMovementType == 14) {
            CMoveExtension mvt = (CMoveExtension) this;
            return mvt.movement.getDeceleration();
        }
        return this.rmDec;
    }

    public int getGravity() {
        if (this.hoPtr.roc.rcMovementType == 9) {
            CMovePlatform mp = (CMovePlatform) this;
            return mp.MP_Gravity;
        }
        if (this.hoPtr.roc.rcMovementType == 14) {
            CMoveExtension mvt = (CMoveExtension) this;
            return mvt.movement.getGravity();
        }
        return 0;
    }
}
