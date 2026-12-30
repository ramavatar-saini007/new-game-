package Movements;

import OI.CObjectCommon;
import Objects.CObject;
import RunLoop.CCreateObjectInfo;
import RunLoop.CRunMBase;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class CRMvt {
    public static final short EF_GOESINPLAYFIELD = 1;
    public static final short EF_GOESOUTPLAYFIELD = 2;
    public static final short EF_WRAP = 4;
    public int rmMvtNum;
    public byte rmWrapping;
    public CMove rmMovement = null;
    public boolean rmMoveFlag = false;
    public int rmReverse = 0;
    public boolean rmBouncing = false;
    public short rmEventFlags = 0;

    public void init(int nMove, CObject hoPtr, CObjectCommon ocPtr, CCreateObjectInfo cob, int forcedType) {
        if (this.rmMovement != null) {
            this.rmMovement.kill();
        }
        if (cob != null) {
            hoPtr.roc.rcDir = cob.cobDir;
        }
        this.rmWrapping = hoPtr.hoOiList.oilWrap;
        hoPtr.roc.rcMovementType = -1;
        if (ocPtr.ocMovements != null && nMove < ocPtr.ocMovements.nMovements) {
            CMoveDef mvPtr = ocPtr.ocMovements.moveList[nMove];
            this.rmMvtNum = nMove;
            if (forcedType == -1) {
                forcedType = mvPtr.mvType;
            }
            hoPtr.roc.rcMovementType = forcedType;
            switch (forcedType) {
                case 0:
                    this.rmMovement = new CMoveStatic();
                    break;
                case 1:
                    this.rmMovement = new CMoveMouse();
                    break;
                case 2:
                    this.rmMovement = new CMoveRace();
                    break;
                case 3:
                    this.rmMovement = new CMoveGeneric();
                    break;
                case 4:
                    this.rmMovement = new CMoveBall();
                    break;
                case 5:
                    this.rmMovement = new CMovePath();
                    break;
                case 9:
                    this.rmMovement = new CMovePlatform();
                    break;
                case 14:
                    this.rmMovement = loadMvtExtension(hoPtr, (CMoveDefExtension) mvPtr);
                    if (this.rmMovement == null) {
                        this.rmMovement = new CMoveStatic();
                    }
                    break;
            }
            hoPtr.roc.rcDir = dirAtStart(hoPtr, mvPtr.mvDirAtStart, hoPtr.roc.rcDir);
            this.rmMovement.init(hoPtr, mvPtr);
        }
        if (hoPtr.roc.rcMovementType == -1) {
            hoPtr.roc.rcMovementType = 0;
            this.rmMovement = new CMoveStatic();
            this.rmMovement.init(hoPtr, null);
            hoPtr.roc.rcDir = 0;
        }
    }

    public CMove loadMvtExtension(CObject hoPtr, CMoveDefExtension mvDef) {
        String extName = mvDef.moduleName.toLowerCase(Locale.US);
        int index = extName.indexOf(45);
        while (index > 0) {
            extName = extName.substring(0, index) + '_' + extName.substring(index + 1);
            index = extName.indexOf(45);
        }
        CRunMvtExtension object = null;
        if (extName.compareToIgnoreCase("spaceship") == 0) {
            object = new CRunMvtspaceship();
        }
        if (extName.compareToIgnoreCase("pinball") == 0) {
            object = new CRunMvtpinball();
        }
        if (object != null) {
            object.init(hoPtr);
            CMoveExtension mvExt = new CMoveExtension(object);
            return mvExt;
        }
        return null;
    }

    public void initSimple(CObject hoPtr, int forcedType, boolean bRestore) {
        if (this.rmMovement != null) {
            this.rmMovement.kill();
        }
        hoPtr.roc.rcMovementType = forcedType;
        switch (forcedType) {
            case 11:
                this.rmMovement = new CMoveDisappear();
                break;
            case 13:
                this.rmMovement = new CMoveBullet();
                break;
        }
        this.rmMovement.hoPtr = hoPtr;
        if (!bRestore) {
            this.rmMovement.init(hoPtr, null);
        }
    }

    public void kill(boolean bFast) {
        this.rmMovement.kill();
    }

    public void move() {
        this.rmMovement.move();
    }

    public void nextMovement(CObject hoPtr) {
        CObjectCommon ocPtr = hoPtr.hoCommon;
        if (ocPtr.ocMovements != null && this.rmMvtNum + 1 < ocPtr.ocMovements.nMovements) {
            init(this.rmMvtNum + 1, hoPtr, ocPtr, null, -1);
            CRunMBase pMovement = null;
            if (hoPtr.hoAdRunHeader.rh4Box2DObject.booleanValue()) {
                pMovement = hoPtr.hoAdRunHeader.GetMBase(hoPtr);
            }
            if (pMovement != null) {
                pMovement.CreateBody();
            }
        }
    }

    public void previousMovement(CObject hoPtr) {
        CObjectCommon ocPtr = hoPtr.hoCommon;
        if (ocPtr.ocMovements != null && this.rmMvtNum - 1 >= 0) {
            init(this.rmMvtNum - 1, hoPtr, ocPtr, null, -1);
            CRunMBase pMovement = null;
            if (hoPtr.hoAdRunHeader.rh4Box2DObject.booleanValue()) {
                pMovement = hoPtr.hoAdRunHeader.GetMBase(hoPtr);
            }
            if (pMovement != null) {
                pMovement.CreateBody();
            }
        }
    }

    public void selectMovement(CObject hoPtr, int mvt) {
        CObjectCommon ocPtr = hoPtr.hoCommon;
        if (ocPtr.ocMovements != null) {
            if (mvt >= 0 && mvt < ocPtr.ocMovements.nMovements) {
                init(mvt, hoPtr, ocPtr, null, -1);
                CRunMBase pMovement = null;
                if (hoPtr.hoAdRunHeader.rh4Box2DObject.booleanValue()) {
                    pMovement = hoPtr.hoAdRunHeader.GetMBase(hoPtr);
                }
                if (pMovement != null) {
                    pMovement.CreateBody();
                }
            }
        }
    }

    public int dirAtStart(CObject hoPtr, int dirAtStart, int dir) {
        if (dir < 0 || dir >= 32) {
            int cpt = 0;
            int das = dirAtStart;
            for (int n = 0; n < 32; n++) {
                int das2 = das;
                das >>= 1;
                if ((das2 & 1) != 0) {
                    cpt++;
                }
            }
            if (cpt == 0) {
                return 0;
            }
            int cpt2 = hoPtr.hoAdRunHeader.random((short) cpt);
            int das3 = dirAtStart;
            int dir2 = 0;
            while (true) {
                int das4 = das3;
                das3 >>= 1;
                if ((das4 & 1) == 0 || (cpt2 = cpt2 - 1) >= 0) {
                    dir2++;
                } else {
                    return dir2;
                }
            }
        } else {
            return dir;
        }
    }
}
