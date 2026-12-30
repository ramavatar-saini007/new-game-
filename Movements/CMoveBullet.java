package Movements;

import Extensions.CRunBox2DBasePosAndAngle;
import Objects.CObject;
import RunLoop.CRun;
import RunLoop.CRunBaseParent;
import RunLoop.CRunMBase;
import Sprites.CRSpr;
import com.badlogic.gdx.physics.box2d.Body;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveBullet extends CMove {
    public boolean MBul_Wait = false;
    public CObject MBul_ShootObject = null;
    public CRunMBase MBul_MBase = null;
    public Body MBul_Body = null;
    public CRunBox2DBasePosAndAngle m_posAndAngle = new CRunBox2DBasePosAndAngle();

    @Override // Movements.CMove
    public void init(CObject ho, CMoveDef mvPtr) {
        this.hoPtr = ho;
        if (this.hoPtr.roc.rcSprite != null) {
            this.hoPtr.roc.rcSprite.setSpriteColFlag(0);
        }
        if (this.hoPtr.ros != null) {
            CRSpr cRSpr = this.hoPtr.ros;
            cRSpr.rsFlags = (short) (cRSpr.rsFlags & (-33));
            this.hoPtr.ros.obHide();
        }
        this.MBul_Wait = true;
        this.hoPtr.hoCalculX = 0;
        this.hoPtr.hoCalculY = 0;
        if (this.hoPtr.roa != null) {
            this.hoPtr.roa.init_Animation(1);
        }
        this.hoPtr.roc.rcSpeed = 0;
        this.hoPtr.roc.rcCheckCollides = true;
        this.hoPtr.roc.rcChanged = true;
    }

    public void init2(CObject parent) {
        this.hoPtr.roc.rcMaxSpeed = this.hoPtr.roc.rcSpeed;
        this.hoPtr.roc.rcMinSpeed = this.hoPtr.roc.rcSpeed;
        this.MBul_ShootObject = parent;
    }

    @Override // Movements.CMove
    public void kill() {
        if (this.MBul_Body != null) {
            if (this.hoPtr.hoAdRunHeader.rh4Box2DObject.booleanValue()) {
                CRunBaseParent pBase = this.hoPtr.hoAdRunHeader.rh4Box2DBase;
                pBase.rDestroyBody(this.MBul_Body);
            }
            this.MBul_Body = null;
        }
        if (this.MBul_MBase != null) {
            this.MBul_MBase = null;
        }
    }

    @Override // Movements.CMove
    public void move() {
        if (this.MBul_Wait) {
            if (this.MBul_ShootObject.roa != null && this.MBul_ShootObject.roa.raAnimOn == 6) {
                return;
            } else {
                startBullet();
            }
        }
        if (this.hoPtr.roa != null) {
            this.hoPtr.roa.animate();
        }
        if (this.MBul_Body != null) {
            CRun rhPtr = this.hoPtr.hoAdRunHeader;
            if (rhPtr.rh4Box2DObject.booleanValue() && rhPtr.rh4Box2DBase != null) {
                CRunBaseParent pBase = this.hoPtr.hoAdRunHeader.rh4Box2DBase;
                pBase.rGetBodyPosition(this.MBul_Body, this.m_posAndAngle);
                this.hoPtr.hoX = this.m_posAndAngle.x;
                this.hoPtr.hoY = this.m_posAndAngle.y;
                this.hoPtr.roc.rcAngle = this.m_posAndAngle.angle;
                this.hoPtr.roc.rcDir = 0;
                this.hoPtr.roc.rcChanged = true;
            }
        } else {
            newMake_Move(this.hoPtr.roc.rcSpeed, this.hoPtr.roc.rcDir);
        }
        if (this.hoPtr.hoX < -64 || this.hoPtr.hoX > this.hoPtr.hoAdRunHeader.rhLevelSx + 64 || this.hoPtr.hoY < -64 || this.hoPtr.hoY > this.hoPtr.hoAdRunHeader.rhLevelSy + 64) {
            this.hoPtr.hoCallRoutine = false;
            this.hoPtr.hoAdRunHeader.destroy_Add(this.hoPtr.hoNumber);
        }
        if (this.hoPtr.roc.rcCheckCollides) {
            this.hoPtr.roc.rcCheckCollides = false;
            this.hoPtr.hoAdRunHeader.newHandle_Collisions(this.hoPtr);
        }
    }

    public void startBullet() {
        if (this.hoPtr.roc.rcSprite != null) {
            this.hoPtr.roc.rcSprite.setSpriteColFlag(1);
        }
        if (this.hoPtr.ros != null) {
            CRSpr cRSpr = this.hoPtr.ros;
            cRSpr.rsFlags = (short) (cRSpr.rsFlags | 32);
            this.hoPtr.ros.obShow();
        }
        CRun rhPtr = this.hoPtr.hoAdRunHeader;
        if (rhPtr.rh4Box2DObject.booleanValue() && rhPtr.rh4Box2DBase != null) {
            CObject hoParent = this.MBul_ShootObject;
            CRunMBase pMovement = rhPtr.GetMBase(hoParent);
            if (pMovement != null) {
                CRunMBase pMBase = new CRunMBase();
                this.MBul_MBase = pMBase;
                pMBase.InitBase(this.hoPtr, 3);
                pMBase.m_identifier = rhPtr.rh4Box2DBase.identifier;
                this.MBul_Body = rhPtr.rh4Box2DBase.rCreateBullet((float) pMovement.m_currentAngle, this.hoPtr.roc.rcSpeed, pMBase);
                pMBase.m_body = this.MBul_Body;
                if (this.MBul_Body == null) {
                    this.MBul_MBase = null;
                }
            }
        }
        this.MBul_Wait = false;
        this.MBul_ShootObject = null;
    }

    @Override // Movements.CMove
    public void stop() {
    }

    @Override // Movements.CMove
    public void start() {
    }

    @Override // Movements.CMove
    public void bounce() {
    }

    @Override // Movements.CMove
    public void setSpeed(int speed) {
    }

    @Override // Movements.CMove
    public void setMaxSpeed(int speed) {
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
}
