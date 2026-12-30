package RunLoop;

import Movements.CRunMvtExtension;
import Objects.CObject;
import Services.CBinaryFile;
import Services.CRect;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

/* JADX INFO: loaded from: classes11.dex */
public class CRunMBase extends CRunMvtExtension {
    public static final float ANGLE_MAGIC = 1.2345679f;
    public static final int MSUBTYPE_BOTTOM = 1;
    public static final int MSUBTYPE_LEFT = 3;
    public static final int MSUBTYPE_OBJECT = 0;
    public static final int MSUBTYPE_RIGHT = 4;
    public static final int MSUBTYPE_TOP = 2;
    public static final int MTYPE_BORDERBOTTOM = 6;
    public static final int MTYPE_BORDERLEFT = 7;
    public static final int MTYPE_BORDERRIGHT = 8;
    public static final int MTYPE_BORDERTOP = 9;
    public static final int MTYPE_ELEMENT = 5;
    public static final int MTYPE_FAKEOBJECT = 10;
    public static final int MTYPE_OBJECT = 3;
    public static final int MTYPE_OBSTACLE = 2;
    public static final int MTYPE_PARTICULE = 4;
    public static final int MTYPE_PLATFORM = 1;
    public CRunMBase m_collidingObject;
    public CObject m_pHo = null;
    public Body m_body = null;
    public float m_angle = 0.0f;
    public float m_addVX = 0.0f;
    public float m_addVY = 0.0f;
    public Boolean m_addVFlag = false;
    public int m_identifier = 0;
    public Boolean m_stopFlag = false;
    public double m_currentAngle = 0.0d;
    public int m_eventCount = 0;
    public int m_image = 0;
    public Boolean stopped = false;
    public float m_setVX = 0.0f;
    public float m_setVY = 0.0f;
    public Boolean m_setVFlag = false;
    public Boolean m_platform = false;
    public int x = 0;
    public int y = 0;
    public CRect rc = new CRect();
    public int m_type = 0;
    public int m_subType = 0;
    public boolean m_background = false;
    public float CRunFactor = 0.333f;

    public void InitBase(CObject pHo, int type) {
        this.m_pHo = pHo;
        this.m_stopFlag = false;
        this.m_currentAngle = 0.0d;
        this.m_type = type;
    }

    public Boolean CreateBody() {
        return false;
    }

    public void CreateJoint() {
    }

    public void setAngle(float angle) {
    }

    public float getAngle() {
        return 0.0f;
    }

    public void SetCollidingObject(CRunMBase object) {
        this.m_collidingObject = object;
    }

    public void PrepareCondition() {
        this.m_stopFlag = false;
        this.m_eventCount = this.m_pHo.hoAdRunHeader.rh4EventCount;
    }

    public Boolean IsStop() {
        return this.m_stopFlag;
    }

    public void SetStopFlag(Boolean flag) {
        this.m_stopFlag = flag;
    }

    public void SetVelocity(float vx, float vy) {
        if (!this.m_platform.booleanValue()) {
            float angle = this.m_body.getAngle();
            Vector2 position = this.m_body.getPosition();
            position.x += vx / 2.56f;
            position.y += vy / 2.56f;
            this.m_body.setTransform(position, angle);
            return;
        }
        this.m_setVX = vx * 22.5f;
        this.m_setVY = 22.5f * vy;
        this.m_setVFlag = true;
    }

    public void AddVelocity(float vx, float vy) {
        this.m_addVX = vx;
        this.m_addVY = vy;
        this.m_addVFlag = true;
    }

    public void ResetAddVelocity() {
        if (this.m_addVFlag.booleanValue()) {
            this.m_addVFlag = false;
            this.m_addVX = 0.0f;
            this.m_addVY = 0.0f;
        }
        if (this.m_setVFlag.booleanValue()) {
            this.m_setVFlag = false;
            this.m_setVX = 0.0f;
            this.m_setVY = 0.0f;
        }
    }

    public void SetDensity(int density) {
    }

    public void SetFriction(int friction) {
    }

    public void SetRestitution(int restitution) {
    }

    public void SetGravity(int gravity) {
    }

    @Override // Movements.CRunMvtExtension
    public void initialize(CBinaryFile file) {
    }

    @Override // Movements.CRunMvtExtension
    public void kill() {
    }

    @Override // Movements.CRunMvtExtension
    public boolean move() {
        return false;
    }

    @Override // Movements.CRunMvtExtension
    public void setPosition(int x, int y) {
    }

    @Override // Movements.CRunMvtExtension
    public void setXPosition(int x) {
    }

    @Override // Movements.CRunMvtExtension
    public void setYPosition(int y) {
    }

    @Override // Movements.CRunMvtExtension
    public void stop(boolean bCurrent) {
    }

    @Override // Movements.CRunMvtExtension
    public void bounce(boolean bCurrent) {
    }

    @Override // Movements.CRunMvtExtension
    public void reverse() {
    }

    @Override // Movements.CRunMvtExtension
    public void start() {
    }

    @Override // Movements.CRunMvtExtension
    public void setSpeed(int speed) {
    }

    @Override // Movements.CRunMvtExtension
    public void setMaxSpeed(int speed) {
    }

    @Override // Movements.CRunMvtExtension
    public void setDir(int dir) {
    }

    @Override // Movements.CRunMvtExtension
    public void setAcc(int acc) {
    }

    @Override // Movements.CRunMvtExtension
    public void setDec(int dec) {
    }

    @Override // Movements.CRunMvtExtension
    public void setRotSpeed(int speed) {
    }

    @Override // Movements.CRunMvtExtension
    public void set8Dirs(int dirs) {
    }

    @Override // Movements.CRunMvtExtension
    public void setGravity(int gravity) {
    }

    @Override // Movements.CRunMvtExtension
    public int extension(int function, int param) {
        return 0;
    }

    @Override // Movements.CRunMvtExtension
    public double actionEntry(int action) {
        return 0.0d;
    }

    @Override // Movements.CRunMvtExtension
    public int getSpeed() {
        return 0;
    }

    @Override // Movements.CRunMvtExtension
    public int getAcceleration() {
        return 0;
    }

    @Override // Movements.CRunMvtExtension
    public int getDeceleration() {
        return 0;
    }

    @Override // Movements.CRunMvtExtension
    public int getGravity() {
        return 0;
    }
}
