package Movements;

import Events.CEvent;
import Services.CBinaryFile;
import Services.CPoint;

/* JADX INFO: loaded from: classes3.dex */
public class CRunMvtspaceship extends CRunMvtExtension {
    double m_X;
    double m_Y;
    boolean m_autoReactor;
    boolean m_autoRotateLeft;
    boolean m_autoRotateRight;
    boolean m_bStop;
    int m_button;
    double m_deceleration;
    int m_dwButton;
    int m_dwDeceleration;
    int m_dwFlags;
    int m_dwGravity;
    int m_dwGravityDir;
    int m_dwInitialDir;
    int m_dwInitialSpeed;
    int m_dwPlayer;
    int m_dwPower;
    int m_dwRotationSpeed;
    int m_gravity;
    int m_gravityAngle;
    int m_initialSpeed;
    double m_power;
    int m_rotCounter;
    int m_rotationSpeed;
    double m_xGravity;
    double m_xVector;
    double m_yGravity;
    double m_yVector;

    @Override // Movements.CRunMvtExtension
    public void initialize(CBinaryFile file) {
        file.readByte();
        this.m_dwPower = file.readInt();
        this.m_dwRotationSpeed = file.readInt();
        this.m_dwInitialSpeed = file.readInt();
        this.m_dwInitialDir = file.readInt();
        this.m_dwDeceleration = file.readInt();
        this.m_dwGravity = file.readInt();
        this.m_dwGravityDir = file.readInt();
        this.m_dwPlayer = file.readInt();
        this.m_dwButton = file.readInt();
        this.m_dwFlags = file.readInt();
        this.m_X = this.ho.hoX;
        this.m_Y = this.ho.hoY;
        this.ho.roc.rcSpeed = this.m_dwInitialSpeed;
        this.ho.roc.rcDir = dirAtStart(this.m_dwInitialDir);
        double angle = (((double) (this.ho.roc.rcDir * 2)) * 3.141592653589793d) / 32.0d;
        this.m_xVector = ((double) this.ho.roc.rcSpeed) * Math.cos(angle);
        this.m_yVector = ((double) (-this.ho.roc.rcSpeed)) * Math.sin(angle);
        this.m_gravity = this.m_dwGravity;
        this.m_gravityAngle = dirAtStart(this.m_dwGravityDir);
        double angle2 = (((double) (this.m_gravityAngle * 2)) * 3.141592653589793d) / 32.0d;
        this.m_xGravity = ((double) this.m_gravity) * Math.cos(angle2);
        this.m_yGravity = ((double) (-this.m_gravity)) * Math.sin(angle2);
        this.m_deceleration = this.m_dwDeceleration;
        this.m_rotationSpeed = this.m_dwRotationSpeed;
        this.m_power = this.m_dwPower;
        this.m_button = this.m_dwButton;
        this.m_bStop = false;
        this.ho.roc.rcPlayer = this.m_dwPlayer;
        this.m_rotCounter = 0;
        this.m_autoReactor = false;
        this.m_autoRotateRight = false;
        this.m_autoRotateLeft = false;
    }

    @Override // Movements.CRunMvtExtension
    public void kill() {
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

    double getVector(double vX, double vY) {
        return Math.sqrt((vX * vX) + (vY * vY));
    }

    @Override // Movements.CRunMvtExtension
    public boolean move() {
        double d;
        int anim = 1;
        boolean z = true;
        if (!this.m_bStop) {
            byte j = this.rh.rhPlayer[this.ho.roc.rcPlayer];
            int i = 32768;
            if ((j & 15) != 0 || this.m_autoRotateRight || this.m_autoRotateLeft) {
                int rotSpeed = this.m_rotationSpeed;
                if ((this.ho.hoAdRunHeader.rhFrame.leFlags & 32768) != 0) {
                    rotSpeed = (int) (((double) rotSpeed) * this.ho.hoAdRunHeader.rh4MvtTimerCoef);
                }
                this.m_rotCounter += rotSpeed;
                if (this.m_rotCounter >= 100) {
                    this.m_rotCounter -= 100;
                    if ((j & 4) != 0 || this.m_autoRotateLeft) {
                        this.m_autoRotateLeft = false;
                        this.ho.roc.rcDir++;
                        if (this.ho.roc.rcDir >= 32) {
                            this.ho.roc.rcDir -= 32;
                        }
                    }
                    if ((j & 8) != 0 || this.m_autoRotateRight) {
                        this.m_autoRotateRight = false;
                        this.ho.roc.rcDir--;
                        if (this.ho.roc.rcDir < 0) {
                            this.ho.roc.rcDir += 32;
                        }
                    }
                }
            }
            byte mask = 1;
            switch (this.m_button) {
                case 0:
                    mask = 1;
                    break;
                case 1:
                    mask = CEvent.EVFLAGS_NOTDONEINSTART;
                    break;
                case 2:
                    mask = 32;
                    break;
            }
            if ((j & mask) != 0 || this.m_autoReactor) {
                double angle = (((double) (this.ho.roc.rcDir * 2)) * 3.141592653589793d) / 32.0d;
                double calculs = this.m_power;
                if ((this.ho.hoAdRunHeader.rhFrame.leFlags & 32768) != 0) {
                    calculs *= this.ho.hoAdRunHeader.rh4MvtTimerCoef;
                }
                double m_xPower = Math.cos(angle) * calculs;
                d = 150.0d;
                double m_yPower = (-calculs) * Math.sin(angle);
                this.m_xVector += m_xPower / 150.0d;
                this.m_yVector += m_yPower / 150.0d;
                anim = 7;
                this.m_autoReactor = false;
            } else {
                i = 32768;
                d = 150.0d;
            }
            double calculs2 = this.m_xGravity;
            if ((this.ho.hoAdRunHeader.rhFrame.leFlags & i) != 0) {
                calculs2 *= this.ho.hoAdRunHeader.rh4MvtTimerCoef;
            }
            this.m_xVector += calculs2 / d;
            double calculs3 = this.m_yGravity;
            if ((this.ho.hoAdRunHeader.rhFrame.leFlags & i) != 0) {
                double d2 = calculs3 * this.ho.hoAdRunHeader.rh4MvtTimerCoef;
            }
            this.m_yVector += this.m_yGravity / d;
            double angle2 = getAngle(this.m_xVector, this.m_yVector);
            double vector = getVector(this.m_xVector, this.m_yVector);
            double calculs4 = this.m_deceleration;
            if ((this.ho.hoAdRunHeader.rhFrame.leFlags & i) != 0) {
                calculs4 *= this.ho.hoAdRunHeader.rh4MvtTimerCoef;
            }
            double vector2 = vector - (calculs4 / 250.0d);
            if (vector2 < 0.0d) {
                vector2 = 0.0d;
            }
            this.m_xVector = Math.cos(angle2) * vector2;
            this.m_yVector = (-vector2) * Math.sin(angle2);
            double calculs5 = this.m_xVector;
            if ((this.ho.hoAdRunHeader.rhFrame.leFlags & i) != 0) {
                calculs5 *= this.ho.hoAdRunHeader.rh4MvtTimerCoef;
            }
            this.m_X += calculs5 / 10.0d;
            double calculs6 = this.m_yVector;
            if ((this.ho.hoAdRunHeader.rhFrame.leFlags & i) != 0) {
                calculs6 *= this.ho.hoAdRunHeader.rh4MvtTimerCoef;
            }
            this.m_Y += calculs6 / 10.0d;
            this.ho.roc.rcSpeed = (int) vector2;
        } else {
            z = true;
        }
        if (this.ho.roc.rcSpeed > 100) {
            this.ho.roc.rcSpeed = 100;
        }
        animations(anim);
        this.ho.hoX = (int) this.m_X;
        this.ho.hoY = (int) this.m_Y;
        collisions();
        return z;
    }

    double modf(double value) {
        int i = (int) value;
        return value - ((double) i);
    }

    @Override // Movements.CRunMvtExtension
    public void setPosition(int x, int y) {
        this.ho.hoX = x;
        this.ho.hoY = y;
        double frac = modf(this.m_X);
        this.m_X = ((double) x) + frac;
        double frac2 = modf(this.m_Y);
        this.m_Y = ((double) y) + frac2;
    }

    @Override // Movements.CRunMvtExtension
    public void setXPosition(int x) {
        this.ho.hoX = (short) x;
        double frac = modf(this.m_X);
        this.m_X = ((double) x) + frac;
    }

    @Override // Movements.CRunMvtExtension
    public void setYPosition(int y) {
        this.ho.hoY = (short) y;
        double frac = modf(this.m_Y);
        this.m_Y = ((double) y) + frac;
    }

    @Override // Movements.CRunMvtExtension
    public void stop(boolean bCurrent) {
        this.m_bStop = true;
    }

    @Override // Movements.CRunMvtExtension
    public void bounce(boolean bCurrent) {
        CRunMvtspaceship cRunMvtspaceship;
        if (!bCurrent) {
            cRunMvtspaceship = this;
        } else {
            CPoint pt = new CPoint();
            cRunMvtspaceship = this;
            cRunMvtspaceship.approachObject(this.ho.hoX, this.ho.hoY, this.ho.roc.rcOldX, this.ho.roc.rcOldY, 0, 1, pt);
            cRunMvtspaceship.ho.hoX = pt.x;
            cRunMvtspaceship.ho.hoY = pt.y;
            cRunMvtspaceship.m_X = pt.x;
            cRunMvtspaceship.m_Y = pt.y;
        }
        cRunMvtspaceship.m_xVector = -cRunMvtspaceship.m_xVector;
        cRunMvtspaceship.m_yVector = -cRunMvtspaceship.m_yVector;
    }

    @Override // Movements.CRunMvtExtension
    public void reverse() {
        this.m_xVector = -this.m_xVector;
        this.m_yVector = -this.m_yVector;
    }

    @Override // Movements.CRunMvtExtension
    public void start() {
        this.m_bStop = false;
    }

    @Override // Movements.CRunMvtExtension
    public void setSpeed(int speed) {
        if (speed < 0) {
            speed = 0;
        }
        if (speed > 100) {
            speed = 100;
        }
        double angle = (((double) (this.ho.roc.rcDir * 2)) * 3.141592653589793d) / 32.0d;
        this.ho.roc.rcSpeed = speed;
        this.m_xVector = ((double) speed) * Math.cos(angle);
        this.m_yVector = ((double) (-speed)) * Math.sin(angle);
    }

    @Override // Movements.CRunMvtExtension
    public void setMaxSpeed(int speed) {
    }

    @Override // Movements.CRunMvtExtension
    public void setDir(int dir) {
        getAngle(this.m_xVector, this.m_yVector);
        double vector = getVector(this.m_xVector, this.m_yVector);
        double angle = (((double) (dir * 2)) * 3.141592653589793d) / 32.0d;
        this.ho.roc.rcDir = dir;
        this.m_xVector = Math.cos(angle) * vector;
        this.m_yVector = (-vector) * Math.sin(angle);
    }

    @Override // Movements.CRunMvtExtension
    public void setAcc(int acc) {
    }

    @Override // Movements.CRunMvtExtension
    public void setDec(int dec) {
        if (dec < 0) {
            dec = 0;
        }
        if (dec > 100) {
            dec = 100;
        }
        this.m_deceleration = dec;
    }

    @Override // Movements.CRunMvtExtension
    public void setRotSpeed(int speed) {
        if (speed < 0) {
            speed = 0;
        }
        if (speed > 100) {
            speed = 100;
        }
        this.m_rotationSpeed = speed;
    }

    @Override // Movements.CRunMvtExtension
    public void set8Dirs(int dirs) {
    }

    @Override // Movements.CRunMvtExtension
    public void setGravity(int gravity) {
        if (gravity < 0) {
            gravity = 0;
        }
        if (gravity > 100) {
            gravity = 100;
        }
        this.m_gravity = gravity;
        double angle = (((double) (this.m_gravityAngle * 2)) * 3.141592653589793d) / 32.0d;
        this.m_xGravity = ((double) this.m_gravity) * Math.cos(angle);
        this.m_yGravity = ((double) (-this.m_gravity)) * Math.sin(angle);
    }

    @Override // Movements.CRunMvtExtension
    public int extension(int function, int param) {
        return 0;
    }

    @Override // Movements.CRunMvtExtension
    public double actionEntry(int action) {
        switch (action) {
            case 0:
                int param = (int) getParamDouble();
                if (param < 0) {
                    param = 10;
                }
                if (param > 100) {
                    param = 100;
                }
                this.m_power = param;
                return 0.0d;
            case 1:
                setSpeed((int) getParamDouble());
                return 0.0d;
            case 2:
                setDir((int) getParamDouble());
                return 0.0d;
            case 3:
                setDec((int) getParamDouble());
                return 0.0d;
            case 4:
                setRotSpeed((int) getParamDouble());
                return 0.0d;
            case 5:
                setGravity((int) getParamDouble());
                return 0.0d;
            case 6:
                double angle2 = (((double) (((int) getParamDouble()) * 2)) * 3.141592653589793d) / 32.0d;
                this.m_xGravity = ((double) this.m_gravity) * Math.cos(angle2);
                this.m_yGravity = ((double) (-this.m_gravity)) * Math.sin(angle2);
                return 0.0d;
            case 7:
                this.m_autoReactor = true;
                return 0.0d;
            case 8:
                this.m_autoRotateRight = true;
                return 0.0d;
            case 9:
                this.m_autoRotateLeft = true;
                return 0.0d;
            case 10:
                return this.m_gravity;
            case 11:
                return this.m_gravityAngle;
            case 12:
                return (int) this.m_deceleration;
            case 13:
                return this.m_rotationSpeed;
            case 14:
                return (int) this.m_power;
            default:
                return 0.0d;
        }
    }

    @Override // Movements.CRunMvtExtension
    public int getSpeed() {
        return this.ho.roc.rcSpeed;
    }

    @Override // Movements.CRunMvtExtension
    public int getAcceleration() {
        return (int) this.m_power;
    }

    @Override // Movements.CRunMvtExtension
    public int getDeceleration() {
        return (int) this.m_deceleration;
    }

    @Override // Movements.CRunMvtExtension
    public int getGravity() {
        return this.m_gravity;
    }
}
