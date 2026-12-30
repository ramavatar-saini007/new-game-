package Movements;

import Services.CBinaryFile;
import Services.CPoint;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: loaded from: classes3.dex */
public class CRunMvtpinball extends CRunMvtExtension {
    public static final int EFLAG_MOVEATSTART = 1;
    public static final int MFLAG_STOPPED = 1;
    double m_X;
    double m_Y;
    double m_angle;
    double m_deceleration;
    int m_dwDeceleration;
    int m_dwFlags;
    int m_dwGravity;
    int m_dwInitialDir;
    int m_dwInitialSpeed;
    int m_flags;
    double m_gravity;
    double m_xVector;
    double m_yVector;

    @Override // Movements.CRunMvtExtension
    public void initialize(CBinaryFile file) {
        file.skipBytes(1);
        this.m_dwInitialSpeed = file.readInt();
        this.m_dwDeceleration = file.readInt();
        this.m_dwGravity = file.readInt();
        this.m_dwInitialDir = file.readInt();
        this.m_dwFlags = file.readInt();
        this.m_X = this.ho.hoX;
        this.m_Y = this.ho.hoY;
        this.ho.roc.rcSpeed = this.m_dwInitialSpeed;
        this.ho.roc.rcDir = dirAtStart(this.m_dwInitialDir);
        double angle = (((double) (this.ho.roc.rcDir * 2)) * 3.141592653589793d) / 32.0d;
        this.m_gravity = this.m_dwGravity;
        this.m_deceleration = this.m_dwDeceleration;
        this.m_xVector = ((double) this.ho.roc.rcSpeed) * Math.cos(angle);
        this.m_yVector = ((double) (-this.ho.roc.rcSpeed)) * Math.sin(angle);
        this.m_flags = 0;
        if ((this.m_dwFlags & 1) == 0) {
            this.m_flags = 1 | this.m_flags;
        }
    }

    double getAngle(double vX, double vY) {
        double vector = Math.sqrt((vX * vX) + (vY * vY));
        if (vector == 0.0d) {
            return 0.0d;
        }
        double angle = Math.acos(vX / vector);
        if (vY > 0.0d) {
            return 6.283185307179586d - angle;
        }
        return angle;
    }

    public double getVector(double vX, double vY) {
        return Math.sqrt((vX * vX) + (vY * vY));
    }

    @Override // Movements.CRunMvtExtension
    public void kill() {
    }

    @Override // Movements.CRunMvtExtension
    public boolean move() {
        double dt = 1.0d;
        if ((this.ho.hoAdRunHeader.rhFrame.leFlags & 32768) != 0) {
            dt = this.ho.hoAdRunHeader.rh4MvtTimerCoef;
        }
        if ((this.m_flags & 1) != 0) {
            animations(0);
            collisions();
            return false;
        }
        this.m_yVector += (this.m_gravity / 10.0d) * dt;
        double angle = getAngle(this.m_xVector, this.m_yVector);
        double vector = getVector(this.m_xVector, this.m_yVector) - ((this.m_deceleration / 50.0d) * dt);
        if (vector < 0.0d) {
            vector = 0.0d;
        }
        this.m_xVector = Math.cos(angle) * vector;
        this.m_yVector = (-vector) * Math.sin(angle);
        this.m_X += (this.m_xVector / 10.0d) * dt;
        this.m_Y += (this.m_yVector / 10.0d) * dt;
        this.ho.roc.rcSpeed = (int) vector;
        if (this.ho.roc.rcSpeed > 250) {
            this.ho.roc.rcSpeed = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        }
        this.ho.roc.rcDir = (int) ((32.0d * angle) / 6.283185307179586d);
        animations(1);
        this.ho.hoX = (int) this.m_X;
        this.ho.hoY = (int) this.m_Y;
        collisions();
        return true;
    }

    @Override // Movements.CRunMvtExtension
    public void setPosition(int x, int y) {
        this.m_X -= (double) (this.ho.hoX - x);
        this.m_Y -= (double) (this.ho.hoY - y);
        this.ho.hoX = x;
        this.ho.hoY = y;
    }

    @Override // Movements.CRunMvtExtension
    public void setXPosition(int x) {
        this.m_X -= (double) (this.ho.hoX - x);
        this.ho.hoX = x;
    }

    @Override // Movements.CRunMvtExtension
    public void setYPosition(int y) {
        this.m_Y -= (double) (this.ho.hoY - y);
        this.ho.hoY = y;
    }

    @Override // Movements.CRunMvtExtension
    public void stop(boolean bCurrent) {
        this.m_flags |= 1;
    }

    @Override // Movements.CRunMvtExtension
    public void bounce(boolean bCurrent) {
        if (!bCurrent) {
            this.m_xVector = -this.m_xVector;
            this.m_yVector = -this.m_yVector;
            return;
        }
        CPoint pt = new CPoint();
        approachObject(this.ho.hoX, this.ho.hoY, this.ho.roc.rcOldX, this.ho.roc.rcOldY, 0, 1, pt);
        this.ho.hoX = pt.x;
        this.ho.hoY = pt.y;
        this.m_X = pt.x;
        this.m_Y = pt.y;
        double angle = getAngle(this.m_xVector, this.m_yVector);
        double vector = getVector(this.m_xVector, this.m_yVector);
        double aFound = -1000.0d;
        for (double a = 0.0d; a < 6.283185307179586d; a += 0.09817477042468103d) {
            double xVector = Math.cos(angle + a) * 16.0d;
            double yVector = Math.sin(angle + a) * (-16.0d);
            double x = this.m_X + xVector;
            double y = this.m_Y + yVector;
            if (testPosition((int) x, (int) y, 0, 1, false)) {
                aFound = a;
                break;
            }
        }
        if (aFound == -1000.0d) {
            this.m_xVector = -this.m_xVector;
            this.m_yVector = -this.m_yVector;
            return;
        }
        double angle2 = angle + (2.0d * aFound);
        if (angle2 > 6.283185307179586d) {
            angle2 -= 6.283185307179586d;
        }
        this.ho.roc.rcDir = (int) ((32.0d * angle2) / 6.283185307179586d);
        this.m_xVector = Math.cos(angle2) * vector;
        this.m_yVector = (-vector) * Math.sin(angle2);
    }

    @Override // Movements.CRunMvtExtension
    public void reverse() {
        this.m_xVector = -this.m_xVector;
        this.m_yVector = -this.m_yVector;
    }

    @Override // Movements.CRunMvtExtension
    public void start() {
        this.m_flags &= -2;
    }

    @Override // Movements.CRunMvtExtension
    public void setSpeed(int speed) {
        if (speed > 250) {
            speed = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        }
        this.ho.roc.rcSpeed = speed;
        double angle = getAngle(this.m_xVector, this.m_yVector);
        this.m_xVector = ((double) speed) * Math.cos(angle);
        this.m_yVector = ((double) (-speed)) * Math.sin(angle);
    }

    @Override // Movements.CRunMvtExtension
    public void setMaxSpeed(int speed) {
    }

    @Override // Movements.CRunMvtExtension
    public void setDir(int dir) {
        this.ho.roc.rcDir = dir;
        getAngle(this.m_xVector, this.m_yVector);
        double vector = getVector(this.m_xVector, this.m_yVector);
        double angle = ((((double) dir) * 2.0d) * 3.141592653589793d) / 32.0d;
        this.m_xVector = Math.cos(angle) * vector;
        this.m_yVector = (-vector) * Math.sin(angle);
    }

    @Override // Movements.CRunMvtExtension
    public void setAcc(int acc) {
    }

    @Override // Movements.CRunMvtExtension
    public void setDec(int dec) {
        this.m_deceleration = dec;
    }

    @Override // Movements.CRunMvtExtension
    public void setRotSpeed(int speed) {
    }

    @Override // Movements.CRunMvtExtension
    public void set8Dirs(int dirs) {
    }

    @Override // Movements.CRunMvtExtension
    public void setGravity(int gravity) {
        if (gravity < 0) {
            gravity = 0;
        }
        if (gravity > 250) {
            gravity = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        }
        this.m_gravity = gravity;
    }

    @Override // Movements.CRunMvtExtension
    public int extension(int function, int param) {
        return 0;
    }

    @Override // Movements.CRunMvtExtension
    public double actionEntry(int action) {
        this.m_gravity = getParamDouble();
        return 0.0d;
    }

    @Override // Movements.CRunMvtExtension
    public int getSpeed() {
        return this.ho.roc.rcSpeed;
    }

    @Override // Movements.CRunMvtExtension
    public int getAcceleration() {
        return 0;
    }

    @Override // Movements.CRunMvtExtension
    public int getDeceleration() {
        return (int) this.m_deceleration;
    }

    @Override // Movements.CRunMvtExtension
    public int getGravity() {
        return (int) this.m_gravity;
    }
}
