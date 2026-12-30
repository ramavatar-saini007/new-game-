package Application;

import Banks.CImage;
import OpenGL.GLRenderer;
import Runtime.ITouchAware;
import Runtime.MMFRuntime;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes4.dex */
public class CJoystick implements ITouchAware {
    private static double COMFORT_FACTOR = 0.0d;
    private static double COMFORT_FACTOR_DPAD = 1.15d;
    private static double COMFORT_FACTOR_JPAD = 1.0d;
    private static final float DEADZONE = 0.25f;
    public static final int JFLAG_DPAD = 16;
    public static final int JFLAG_FIRE1 = 2;
    public static final int JFLAG_FIRE2 = 4;
    public static final int JFLAG_JOYSTICK = 1;
    public static final int JFLAG_LEFTHANDED = 8;
    private static final int JOY_ANGLEGAP = 70;
    public static final int JPOS_NOTDEFINED = Integer.MIN_VALUE;
    public static final int KEY_FIRE1 = 1;
    public static final int KEY_FIRE2 = 2;
    public static final int KEY_JOYSTICK = 0;
    public static final int KEY_NONE = -1;
    public static final int MAX_TOUCHES = 3;
    private static int nDensityAvg;
    private static int nDensityDPI;
    private static int nDensityProm;
    public CRunApp app;
    public boolean bLandScape;
    public CJoystickImage fire1D;
    public int fire1D_height;
    public int fire1D_width;
    public CJoystickImage fire1U;
    public int fire1U_height;
    public int fire1U_width;
    public CJoystickImage fire2D;
    public int fire2D_height;
    public int fire2D_width;
    public CJoystickImage fire2U;
    public int fire2U_height;
    public int fire2U_width;
    public int flags;
    public CJoystickImage joyBack;
    public int joyBack_height;
    public int joyBack_width;
    public CJoystickImage joyDown;
    public CJoystickImage joyDownD;
    public int joyDown_height;
    public int joyDown_width;
    public CJoystickImage joyFront;
    public int joyFront_height;
    public int joyFront_width;
    public CJoystickImage joyLeft;
    public CJoystickImage joyLeftD;
    public int joyLeft_height;
    public int joyLeft_width;
    public CJoystickImage joyRight;
    public CJoystickImage joyRightD;
    public int joyRight_height;
    public int joyRight_width;
    public CJoystickImage joyUp;
    public CJoystickImage joyUpD;
    public int joyUp_height;
    public int joyUp_width;
    private double joyanglezone;
    private double joydeadzone;
    private int joyradsize;
    public int joystick;
    public int joystickX;
    public int joystickY;
    private LastJoystickPosition[] lastJoyPos;
    private float nScale;
    private int BopMode = 268435456;
    public int[] imagesX = new int[3];
    public int[] imagesY = new int[3];
    boolean staticPosition = false;
    public int[] touches = new int[3];

    class LastJoystickPosition {
        public int posY = 0;
        public int posX = 0;
        public int flag = 0;

        LastJoystickPosition() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public class CJoystickImage extends CImage {
        CJoystickImage(String name) {
            super(name, true);
        }

        @Override // Banks.CImage
        public void onDestroy() {
            CJoystick.this.joyBack = null;
            CJoystick.this.joyFront = null;
            CJoystick.this.joyUp = null;
            CJoystick.this.joyUpD = null;
            CJoystick.this.joyDown = null;
            CJoystick.this.joyDownD = null;
            CJoystick.this.joyLeft = null;
            CJoystick.this.joyLeftD = null;
            CJoystick.this.joyRight = null;
            CJoystick.this.joyRightD = null;
            CJoystick.this.fire1U = null;
            CJoystick.this.fire2U = null;
            CJoystick.this.fire1D = null;
            CJoystick.this.fire2D = null;
        }
    }

    private static double deviceInch() {
        DisplayMetrics matrix = new DisplayMetrics();
        MMFRuntime.inst.getWindowManager().getDefaultDisplay().getMetrics(matrix);
        int width = matrix.widthPixels;
        int height = matrix.heightPixels;
        float xdpi = matrix.xdpi;
        float ydpi = matrix.ydpi;
        double a = width / xdpi;
        double b = height / ydpi;
        double display = Math.sqrt((a * a) + (b * b));
        nDensityProm = (int) ((xdpi + ydpi) / 2.0f);
        nDensityDPI = matrix.densityDpi;
        nDensityAvg = Math.max(nDensityProm, nDensityDPI);
        return display;
    }

    public void loadImages() {
        if (this.joyBack != null) {
            return;
        }
        this.joyBack = new CJoystickImage("drawable/joyback");
        this.joyFront = new CJoystickImage("drawable/joyfront");
        int joyUpResID = MMFRuntime.inst.getResourceID("drawable/joyup");
        if (joyUpResID != 0) {
            this.joyUp = new CJoystickImage("drawable/joyup");
            this.joyUpD = new CJoystickImage("drawable/joyupd");
            this.joyDown = new CJoystickImage("drawable/joydown");
            this.joyDownD = new CJoystickImage("drawable/joydownd");
            this.joyLeft = new CJoystickImage("drawable/joyleft");
            this.joyLeftD = new CJoystickImage("drawable/joyleftd");
            this.joyRight = new CJoystickImage("drawable/joyright");
            this.joyRightD = new CJoystickImage("drawable/joyrightd");
        }
        this.fire1U = new CJoystickImage("drawable/fire1u");
        this.fire2U = new CJoystickImage("drawable/fire2u");
        this.fire1D = new CJoystickImage("drawable/fire1d");
        this.fire2D = new CJoystickImage("drawable/fire2d");
        this.joyBack_width = (int) (this.joyBack.getWidth() * this.nScale);
        this.joyBack_height = (int) (this.joyBack.getHeight() * this.nScale);
        this.joyFront_width = (int) (this.joyFront.getWidth() * this.nScale);
        this.joyFront_height = (int) (this.joyFront.getHeight() * this.nScale);
        if (this.joyUp != null) {
            this.joyUp_width = (int) (this.joyUp.getWidth() * this.nScale);
            this.joyUp_height = (int) (this.joyUp.getHeight() * this.nScale);
            this.joyDown_width = (int) (this.joyDown.getWidth() * this.nScale);
            this.joyDown_height = (int) (this.joyDown.getHeight() * this.nScale);
            this.joyLeft_width = (int) (this.joyLeft.getWidth() * this.nScale);
            this.joyLeft_height = (int) (this.joyLeft.getHeight() * this.nScale);
            this.joyRight_width = (int) (this.joyRight.getWidth() * this.nScale);
            this.joyRight_height = (int) (this.joyRight.getHeight() * this.nScale);
        }
        this.fire1U_width = (int) (this.fire1U.getWidth() * this.nScale);
        this.fire1U_height = (int) (this.fire1U.getHeight() * this.nScale);
        this.fire2U_width = (int) (this.fire2U.getWidth() * this.nScale);
        this.fire2U_height = (int) (this.fire2U.getHeight() * this.nScale);
        this.fire1D_width = (int) (this.fire1D.getWidth() * this.nScale);
        this.fire1D_height = (int) (this.fire1D.getHeight() * this.nScale);
        this.fire2D_width = (int) (this.fire2D.getWidth() * this.nScale);
        this.fire2D_height = (int) (this.fire2D.getHeight() * this.nScale);
    }

    public CJoystick(CRunApp app, int flags) {
        this.nScale = 1.0f;
        this.joydeadzone = 0.0d;
        this.joyanglezone = 0.0d;
        this.joyradsize = 0;
        double Size = deviceInch();
        double half_inch_ratio = (((double) nDensityAvg) / 2.0d) / 80.0d;
        if (Size < 5.1d) {
            this.nScale = (float) (0.6d * half_inch_ratio);
        } else if (Size > 5.1d && Size < 6.6d) {
            this.nScale = (float) (0.8d * half_inch_ratio);
        } else {
            this.nScale = (float) (1.2d * half_inch_ratio);
        }
        loadImages();
        flags = this.joyUp != null ? flags & (-17) : flags;
        this.app = app;
        this.flags = flags;
        this.joystickX = 0;
        this.joystickY = 0;
        this.joyradsize = 0;
        this.lastJoyPos = new LastJoystickPosition[3];
        this.lastJoyPos[0] = new LastJoystickPosition();
        this.lastJoyPos[1] = new LastJoystickPosition();
        this.lastJoyPos[2] = new LastJoystickPosition();
        this.lastJoyPos[0].flag = 1;
        LastJoystickPosition lastJoystickPosition = this.lastJoyPos[0];
        this.imagesX[0] = Integer.MIN_VALUE;
        lastJoystickPosition.posX = Integer.MIN_VALUE;
        LastJoystickPosition lastJoystickPosition2 = this.lastJoyPos[0];
        this.imagesY[0] = Integer.MIN_VALUE;
        lastJoystickPosition2.posY = Integer.MIN_VALUE;
        this.lastJoyPos[1].flag = 2;
        LastJoystickPosition lastJoystickPosition3 = this.lastJoyPos[1];
        this.imagesX[1] = Integer.MIN_VALUE;
        lastJoystickPosition3.posX = Integer.MIN_VALUE;
        LastJoystickPosition lastJoystickPosition4 = this.lastJoyPos[1];
        this.imagesY[1] = Integer.MIN_VALUE;
        lastJoystickPosition4.posY = Integer.MIN_VALUE;
        this.lastJoyPos[2].flag = 4;
        LastJoystickPosition lastJoystickPosition5 = this.lastJoyPos[2];
        this.imagesX[2] = Integer.MIN_VALUE;
        lastJoystickPosition5.posX = Integer.MIN_VALUE;
        LastJoystickPosition lastJoystickPosition6 = this.lastJoyPos[2];
        this.imagesY[2] = Integer.MIN_VALUE;
        lastJoystickPosition6.posY = Integer.MIN_VALUE;
        if ((flags & 16) != 0) {
            this.joyradsize = (int) Math.ceil(Math.sqrt((this.joyLeft_width * this.joyLeft_width) + (this.joyUp_height * this.joyUp_height)));
            COMFORT_FACTOR = COMFORT_FACTOR_DPAD;
        } else {
            this.joyradsize = (int) Math.ceil(Math.sqrt((((((double) this.joyBack_width) / 2.0d) * ((double) this.joyBack_width)) / 2.0d) + (((((double) this.joyBack_height) / 2.0d) * ((double) this.joyBack_height)) / 2.0d)));
            COMFORT_FACTOR = COMFORT_FACTOR_JPAD;
        }
        this.joydeadzone = this.joyradsize * DEADZONE;
        this.joyanglezone = 1.2217304763960306d;
        int touches_length = this.touches.length;
        for (int i = 0; i < touches_length; i++) {
            this.touches[i] = -1;
        }
    }

    public void setPositions() {
        int fsize = (int) (this.nScale * 40.0f);
        int hsize = (int) (this.nScale * 20.0f);
        if (this.staticPosition) {
            return;
        }
        int sx = MMFRuntime.inst.currentWidth;
        int sy = MMFRuntime.inst.currentHeight;
        if ((this.flags & 8) == 0) {
            if ((this.flags & 1) != 0) {
                if ((this.flags & 16) != 0) {
                    this.imagesX[0] = this.joyLeft_width + hsize;
                    this.imagesY[0] = (sy - hsize) - this.joyDown_height;
                } else {
                    this.imagesX[0] = (this.joyBack_width / 2) + hsize;
                    this.imagesY[0] = (sy - hsize) - (this.joyBack_height / 2);
                }
            }
            if ((this.flags & 2) != 0 && (this.flags & 4) != 0) {
                this.imagesX[1] = (sx - (this.fire1U_width / 2)) - ((int) (((double) fsize) * 0.75d));
                this.imagesY[1] = (sy - (this.fire1U_height / 2)) - hsize;
                this.imagesX[2] = (sx - (this.fire2U_width / 2)) - ((int) (((double) hsize) * 0.75d));
                this.imagesY[2] = ((sy - (this.fire2U_height / 2)) - this.fire1U_height) - ((int) (((double) fsize) * 0.75d));
                return;
            }
            if ((this.flags & 2) != 0) {
                this.imagesX[1] = (sx - (this.fire1U_width / 2)) - ((int) (((double) hsize) * 0.75d));
                this.imagesY[1] = (sy - (this.fire1U_height / 2)) - hsize;
                return;
            } else {
                if ((this.flags & 4) != 0) {
                    this.imagesX[2] = (sx - (this.fire2U_width / 2)) - ((int) (((double) hsize) * 0.75d));
                    this.imagesY[2] = (sy - (this.fire2U_height / 2)) - hsize;
                    return;
                }
                return;
            }
        }
        if ((this.flags & 1) != 0) {
            if ((this.flags & 16) != 0) {
                this.imagesX[0] = (sx - hsize) - this.joyLeft_width;
                this.imagesY[0] = (sy - hsize) - this.joyDown_height;
            } else {
                this.imagesX[0] = (sx - hsize) - (this.joyBack_width / 2);
                this.imagesY[0] = (sy - hsize) - (this.joyBack_height / 2);
            }
        }
        if ((this.flags & 2) != 0 && (this.flags & 4) != 0) {
            this.imagesX[1] = (this.fire1U_width / 2) + hsize + ((this.fire2U_width * 2) / 3);
            this.imagesY[1] = (sy - (this.fire1U_height / 2)) - hsize;
            this.imagesX[2] = (this.fire2U_width / 2) + hsize;
            this.imagesY[2] = ((sy - (this.fire2U_height / 2)) - this.fire1U_height) - ((int) (((double) fsize) * 0.75d));
            return;
        }
        if ((this.flags & 2) != 0) {
            this.imagesX[1] = (this.fire1U_width / 2) + hsize;
            this.imagesY[1] = (sy - (this.fire1U_height / 2)) - hsize;
        } else if ((this.flags & 4) != 0) {
            this.imagesX[2] = (this.fire2U_width / 2) + hsize;
            this.imagesY[2] = (sy - (this.fire2U_height / 2)) - hsize;
        }
    }

    public void setXPosition(int f, int p) {
        this.staticPosition = true;
        int p2 = ((int) (p * MMFRuntime.inst.scaleX)) + MMFRuntime.inst.viewportX;
        if ((f & 1) != 0) {
            this.lastJoyPos[0].flag = 1;
            this.lastJoyPos[0].posX = p;
            this.imagesX[0] = p2;
        } else if ((f & 2) != 0) {
            this.lastJoyPos[1].flag = 2;
            this.lastJoyPos[1].posX = p;
            this.imagesX[1] = p2;
        } else if ((f & 4) != 0) {
            this.lastJoyPos[2].flag = 4;
            this.lastJoyPos[2].posX = p;
            this.imagesX[2] = p2;
        }
    }

    public void setYPosition(int f, int p) {
        this.staticPosition = true;
        int p2 = ((int) (p * MMFRuntime.inst.scaleY)) + MMFRuntime.inst.viewportY;
        if ((f & 1) != 0) {
            this.lastJoyPos[0].flag = 1;
            this.lastJoyPos[0].posY = p;
            this.imagesY[0] = p2;
        } else if ((f & 2) != 0) {
            this.lastJoyPos[1].flag = 2;
            this.lastJoyPos[1].posY = p;
            this.imagesY[1] = p2;
        } else if ((f & 4) != 0) {
            this.lastJoyPos[2].flag = 4;
            this.lastJoyPos[2].posY = p;
            this.imagesY[2] = p2;
        }
    }

    public void updatePosition() {
        setPositions();
        if (!this.staticPosition) {
            return;
        }
        for (LastJoystickPosition ljp : this.lastJoyPos) {
            setXPosition(ljp.flag, ljp.posX);
            setYPosition(ljp.flag, ljp.posY);
        }
    }

    public void draw() {
        CImage tex;
        int tw;
        int th;
        CImage tex2;
        int tw2;
        int th2;
        GLRenderer renderer = GLRenderer.inst;
        boolean bAntialias = (MMFRuntime.inst.app.hdr2Options & 4096) != 0;
        renderer.beginWholeScreenDraw();
        if ((this.flags & 1) != 0) {
            if ((this.flags & 16) != 0) {
                if ((this.joystick & 1) != 0) {
                    renderer.renderImage(this.joyUpD, bAntialias, this.imagesX[0] - (this.joyUp_width / 2), this.imagesY[0] - this.joyUp_height, this.joyUp_width, this.joyUp_height, -1, this.BopMode, 0);
                } else {
                    renderer.renderImage(this.joyUp, bAntialias, this.imagesX[0] - (this.joyUp_width / 2), this.imagesY[0] - this.joyUp_height, this.joyUp_width, this.joyUp_height, -1, this.BopMode, 0);
                }
                if ((this.joystick & 2) != 0) {
                    renderer.renderImage(this.joyDownD, bAntialias, this.imagesX[0] - (this.joyDown_width / 2), this.imagesY[0], this.joyDown_width, this.joyDown_height, -1, this.BopMode, 0);
                } else {
                    renderer.renderImage(this.joyDown, bAntialias, this.imagesX[0] - (this.joyDown_width / 2), this.imagesY[0], this.joyDown_width, this.joyDown_height, -1, this.BopMode, 0);
                }
                if ((this.joystick & 4) != 0) {
                    renderer.renderImage(this.joyLeftD, bAntialias, this.imagesX[0] - this.joyLeft_width, this.imagesY[0] - (this.joyLeft_height / 2), this.joyLeft_width, this.joyLeft_height, -1, this.BopMode, 0);
                } else {
                    renderer.renderImage(this.joyLeft, bAntialias, this.imagesX[0] - this.joyLeft_width, this.imagesY[0] - (this.joyLeft_height / 2), this.joyLeft_width, this.joyLeft_height, -1, this.BopMode, 0);
                }
                if ((this.joystick & 8) != 0) {
                    renderer.renderImage(this.joyRightD, bAntialias, this.imagesX[0], this.imagesY[0] - (this.joyLeft_height / 2), this.joyRight_width, this.joyRight_height, -1, this.BopMode, 0);
                } else {
                    renderer.renderImage(this.joyRight, bAntialias, this.imagesX[0], this.imagesY[0] - (this.joyLeft_height / 2), this.joyRight_width, this.joyRight_height, -1, this.BopMode, 0);
                }
            } else {
                renderer.renderImage(this.joyBack, bAntialias, this.imagesX[0] - (this.joyBack_width / 2), this.imagesY[0] - (this.joyBack_height / 2), this.joyBack_width, this.joyBack_height, -1, this.BopMode, 0);
                renderer.renderImage(this.joyFront, bAntialias, (this.imagesX[0] + this.joystickX) - (this.joyFront_width / 2), (this.imagesY[0] + this.joystickY) - (this.joyFront_height / 2), this.joyFront_width, this.joyFront_height, -1, this.BopMode, 0);
            }
        }
        if ((this.flags & 2) != 0) {
            if ((this.joystick & 16) == 0) {
                tex2 = this.fire1U;
                int tw3 = this.fire1U_width;
                tw2 = tw3;
                th2 = this.fire1U_height;
            } else {
                tex2 = this.fire1D;
                int tw4 = this.fire1D_width;
                tw2 = tw4;
                th2 = this.fire1D_height;
            }
            renderer.renderImage(tex2, bAntialias, this.imagesX[1] - (tw2 / 2), this.imagesY[1] - (th2 / 2), tw2, th2, -1, this.BopMode, 0);
        }
        if ((this.flags & 4) != 0) {
            if ((this.joystick & 32) == 0) {
                tex = this.fire2U;
                int tw5 = this.fire2U_width;
                tw = tw5;
                th = this.fire2U_height;
            } else {
                tex = this.fire2D;
                int tw6 = this.fire2D_width;
                tw = tw6;
                th = this.fire2D_height;
            }
            renderer.renderImage(tex, bAntialias, this.imagesX[2] - (tw / 2), this.imagesY[2] - (th / 2), tw, th, -1, this.BopMode, 0);
        }
        renderer.endWholeScreenDraw();
    }

    @Override // Runtime.ITouchAware
    public void newTouch(int id, float _x, float _y) {
        float _x2 = _x * MMFRuntime.inst.scaleX;
        float _y2 = _y * MMFRuntime.inst.scaleY;
        float _x3 = _x2 + MMFRuntime.inst.viewportX;
        float _y3 = _y2 + MMFRuntime.inst.viewportY;
        int x = Math.round(_x3);
        int y = Math.round(_y3);
        int key = getKey(x, y);
        if (key != -1) {
            this.touches[key] = id;
            if (key == 0) {
                this.joystick &= 240;
                if ((this.flags & 16) != 0) {
                    moveJoystick(x, y);
                    return;
                }
                return;
            }
            if (key == 1) {
                this.joystick |= 16;
            } else if (key == 2) {
                this.joystick |= 32;
            }
        }
    }

    @Override // Runtime.ITouchAware
    public void touchMoved(int id, float _x, float _y) {
        float _x2 = _x * MMFRuntime.inst.scaleX;
        float _y2 = _y * MMFRuntime.inst.scaleY;
        float _x3 = _x2 + MMFRuntime.inst.viewportX;
        float _y3 = _y2 + MMFRuntime.inst.viewportY;
        int x = Math.round(_x3);
        int y = Math.round(_y3);
        int key = getKey(x, y);
        if (key == 0) {
            this.touches[0] = id;
        }
        if (id == this.touches[0]) {
            moveJoystick(x, y);
        }
    }

    @Override // Runtime.ITouchAware
    public void endTouch(int id) {
        for (int n = 0; n < 3; n++) {
            if (this.touches[n] == id) {
                this.touches[n] = -1;
                switch (n) {
                    case 0:
                        this.joystickX = 0;
                        this.joystickY = 0;
                        this.joystick &= 240;
                        break;
                    case 1:
                        this.joystick &= -17;
                        break;
                    case 2:
                        this.joystick &= -33;
                        break;
                }
                return;
            }
        }
    }

    public int getKey(int x, int y) {
        if ((this.flags & 1) != 0) {
            if ((this.flags & 16) != 0) {
                if (x >= this.imagesX[0] - this.joyLeft_width && x < this.imagesX[0] + this.joyRight_width && y > this.imagesY[0] - this.joyUp_height && y < this.imagesY[0] + this.joyDown_height) {
                    return 0;
                }
            } else if (x >= this.imagesX[0] - (this.joyBack_width / 2) && x < this.imagesX[0] + (this.joyBack_width / 2) && y > this.imagesY[0] - (this.joyBack_height / 2) && y < this.imagesY[0] + (this.joyBack_height / 2)) {
                return 0;
            }
        }
        if ((this.flags & 2) == 0 || x < this.imagesX[1] - (this.fire1U_width / 2) || x >= this.imagesX[1] + (this.fire1U_width / 2) || y <= this.imagesY[1] - (this.fire1U_height / 2) || y >= this.imagesY[1] + (this.fire1U_height / 2)) {
            return ((this.flags & 4) == 0 || x < this.imagesX[2] - (this.fire2U_width / 2) || x >= this.imagesX[2] + (this.fire2U_width / 2) || y <= this.imagesY[2] - (this.fire2U_height / 2) || y >= this.imagesY[2] + (this.fire2U_height / 2)) ? -1 : 2;
        }
        return 1;
    }

    public void reset(int f) {
        this.flags = f;
        setPositions();
    }

    private void moveJoystick(int x, int y) {
        this.joystickX = x - this.imagesX[0];
        this.joystickY = y - this.imagesY[0];
        if ((this.flags & 16) == 0) {
            if (this.joystickX < (-this.joyBack_width) / 4) {
                this.joystickX = (-this.joyBack_width) / 4;
            }
            if (this.joystickX > this.joyBack_width / 4) {
                this.joystickX = this.joyBack_width / 4;
            }
            if (this.joystickY < (-this.joyBack_height) / 4) {
                this.joystickY = (-this.joyBack_height) / 4;
            }
            if (this.joystickY > this.joyBack_height / 4) {
                this.joystickY = this.joyBack_height / 4;
            }
        }
        this.joystick &= 240;
        double h = Math.sqrt((this.joystickX * this.joystickX) + (this.joystickY * this.joystickY));
        double angle = (6.283185307179586d - Math.atan2(this.joystickY, this.joystickX)) % 6.283185307179586d;
        if (h > this.joydeadzone && h <= ((double) this.joyradsize) * COMFORT_FACTOR) {
            this.joystickX = (int) ((Math.cos(angle) * ((double) this.joyradsize)) / 2.0d);
            this.joystickY = (int) ((Math.sin(angle) * ((double) (-this.joyradsize))) / 2.0d);
            int j = 0;
            if (angle >= 0.0d) {
                if (InsideZone(angle, 0.0d, this.joyanglezone) || InsideZone(angle, 6.283185307179586d, this.joyanglezone)) {
                    j = 8;
                } else if (InsideZone(angle, 1.5707963267948966d, this.joyanglezone)) {
                    j = 1;
                } else if (InsideZone(angle, 3.141592653589793d, this.joyanglezone)) {
                    j = 4;
                } else if (InsideZone(angle, 4.71238898038469d, this.joyanglezone)) {
                    j = 2;
                } else if (InsideZone(angle, 0.7853981633974483d, 1.5707963267948966d - this.joyanglezone)) {
                    j = 9;
                } else if (InsideZone(angle, 2.356194490192345d, 1.5707963267948966d - this.joyanglezone)) {
                    j = 5;
                } else if (InsideZone(angle, 3.9269908169872414d, 1.5707963267948966d - this.joyanglezone)) {
                    j = 6;
                } else if (InsideZone(angle, 5.497787143782138d, 1.5707963267948966d - this.joyanglezone)) {
                    j = 10;
                }
            }
            this.joystick |= j;
        }
    }

    private boolean InsideZone(double angle, double angle_ref, double gap) {
        return angle > angle_ref - (gap / 2.0d) && angle < (gap / 2.0d) + angle_ref;
    }
}
