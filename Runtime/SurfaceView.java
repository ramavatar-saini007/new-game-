package Runtime;

import Application.CJoystickFIRETV;
import Application.CJoystickNEXUSTV;
import Application.CJoystickOUYA;
import Banks.CImage;
import Events.CEvent;
import Extensions.CRunFIRETV;
import Extensions.CRunNEXUSTV;
import Extensions.CRunOUYA;
import OpenGL.ES1Renderer;
import OpenGL.ESxRenderer;
import OpenGL.GLRenderer;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.opengl.GLES10;
import android.opengl.GLES20;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import androidx.core.view.InputDeviceCompat;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL11;

/* JADX INFO: loaded from: classes7.dex */
public class SurfaceView extends android.view.SurfaceView implements SurfaceHolder.Callback {
    public static SurfaceView inst;
    public static int maxSize;
    public boolean LOG_THREADS;
    public int MODE_444;
    public int MODE_565;
    public int MODE_888;
    private int OuyaPlayer;
    protected EGL10 egl;
    public EGLConfig eglConfig;
    public EGLContext eglContext;
    public EGLDisplay eglDisplay;
    public int eglError;
    public EGLSurface eglSurface;
    boolean fakeSUB;
    private int firePlayer;
    boolean hasType;
    boolean hasUiContext;
    private Set<CImage> images;
    private boolean initFireTV;
    private boolean initNexusTV;
    private boolean initOUYA;
    private double joyPI;
    private double joyanglezone;
    boolean layerSUB;
    private final Object lock;
    boolean match;
    private int nexusPlayer;
    public int pixelFormat;
    boolean preserve;
    boolean reinit;
    public GLRenderer renderer;
    boolean useDepth;
    public static boolean hasSurface = false;
    public static boolean hasEnded = false;
    public static int ES = 1;
    private static boolean eglInit = false;

    public interface EGLConfigChooser {
        EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay);

        EGLConfig secondaryConfig(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    public SurfaceView(Context context) {
        boolean z;
        boolean z2;
        super(context);
        boolean z3 = true;
        this.pixelFormat = 1;
        this.MODE_888 = 2;
        this.MODE_565 = 1;
        this.MODE_444 = 0;
        this.match = true;
        this.LOG_THREADS = true;
        this.images = new HashSet();
        this.OuyaPlayer = -1;
        this.nexusPlayer = -1;
        this.firePlayer = -1;
        this.initOUYA = false;
        this.initFireTV = false;
        this.initNexusTV = false;
        this.preserve = false;
        this.reinit = false;
        this.joyPI = 3.141592653589793d;
        this.joyanglezone = 1.0471975511965976d;
        inst = this;
        getHolder().addCallback(this);
        this.pixelFormat = MMFRuntime.inst.getWindowManager().getDefaultDisplay().getPixelFormat();
        Log.Log("Pixel Format from display: " + this.pixelFormat);
        if (MMFRuntime.FIRETV && !this.initFireTV) {
            CRunFIRETV.init(MMFRuntime.inst);
            this.initFireTV = true;
        }
        if (MMFRuntime.NEXUSTV && !this.initNexusTV) {
            CRunNEXUSTV.init(MMFRuntime.inst);
            this.initNexusTV = true;
        }
        if (MMFRuntime.OUYA && !this.initOUYA) {
            CRunOUYA.init(MMFRuntime.inst);
            this.initOUYA = true;
        }
        this.renderer = null;
        this.hasType = true;
        Log.Log("hasType: " + (this.hasType ? "latest" : "oldest"));
        Log.Log("OpenGL2.0: " + (detectOpenGLES20() ? "yes" : "no"));
        if (MMFRuntime.inst.getResourceID("bool/APP_USE_DEPTH") == 0 || MMFRuntime.inst.getResources().getBoolean(MMFRuntime.inst.getResourceID("bool/APP_USE_DEPTH"))) {
            z = true;
        } else {
            z = false;
        }
        this.useDepth = z;
        if (MMFRuntime.inst.getResourceID("bool/APP_LAYER_SUB") == 0 || MMFRuntime.inst.getResources().getBoolean(MMFRuntime.inst.getResourceID("bool/APP_LAYER_SUB"))) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.layerSUB = z2;
        if (MMFRuntime.inst.getResourceID("bool/APP_FAKE_SUB") != 0 && !MMFRuntime.inst.getResources().getBoolean(MMFRuntime.inst.getResourceID("bool/APP_FAKE_SUB"))) {
            z3 = false;
        }
        this.fakeSUB = z3;
        Log.Log("Special Features ==> Use Depth: " + this.useDepth + " Layer SUB: " + this.layerSUB + " Fake SUB: " + this.fakeSUB);
        this.lock = new Object();
    }

    private void updateSurfaceDimensions(SurfaceHolder holder) {
        DisplayMetrics metrics = getResources().getDisplayMetrics();
        int screenWidth = metrics.widthPixels;
        int screenHeight = metrics.heightPixels;
        holder.setFixedSize(screenWidth, screenHeight);
    }

    public void setPreserveContextOnPause(boolean bflag) {
        this.preserve = bflag;
    }

    public void firstWait() {
        this.egl.eglWaitGL();
    }

    public boolean swapBuffers() {
        this.eglError = 12344;
        if (!this.egl.eglSwapBuffers(this.eglDisplay, this.eglSurface)) {
            this.eglError = this.egl.eglGetError();
            if (this.eglError == 12301) {
                createSurface(inst.getHolder());
                return false;
            }
            return false;
        }
        return true;
    }

    public boolean makeSurface() {
        createSurface(inst.getHolder());
        return hasSurface;
    }

    public void setOSFrameRate(float fps) {
        if (Build.VERSION.SDK_INT >= 30) {
            getHolder().getSurface().setFrameRate(fps, 0);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        if (!this.reinit) {
            startEGLContext(holder);
        }
        createSurface(holder);
        if (hasSurface) {
            makeCurrent();
        }
        if (!this.reinit) {
            setRenderer(ES);
        }
        if (this.reinit) {
            MMFRuntime.inst.updateViewport();
        }
        this.reinit = true;
    }

    private void setRenderer(int EGLCLientVersion) {
        switch (EGLCLientVersion) {
            case 2:
                this.renderer = new ESxRenderer(2, this.useDepth, this.layerSUB, this.fakeSUB);
                ((ESxRenderer) this.renderer).onSurfaceCreated(this.eglConfig);
                break;
            case 3:
                if (detectOpenGLES30()) {
                    this.renderer = new ESxRenderer(3, this.useDepth, this.layerSUB, this.fakeSUB);
                    ((ESxRenderer) this.renderer).onSurfaceCreated(this.eglConfig);
                } else {
                    this.renderer = new ESxRenderer(2, this.useDepth, this.layerSUB, this.fakeSUB);
                    ((ESxRenderer) this.renderer).onSurfaceCreated(this.eglConfig);
                }
                break;
            default:
                this.renderer = new ES1Renderer();
                ((ES1Renderer) this.renderer).onSurfaceCreated((GL11) this.eglContext.getGL(), this.eglConfig);
                break;
        }
    }

    public void startEGLContext(SurfaceHolder holder) {
        Log.Log("Thread " + Thread.currentThread() + " creating surface w/ holder " + holder);
        this.egl = (EGL10) EGLContext.getEGL();
        this.eglDisplay = this.egl.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        Log.Log("Got eglDisplay : " + this.eglDisplay);
        if (this.eglDisplay == EGL10.EGL_NO_DISPLAY) {
            throwEglException("eglGetDisplay failed");
        }
        if (eglInit) {
            eglInit = !this.egl.eglTerminate(this.eglDisplay);
        }
        int[] version = new int[2];
        eglInit = this.egl.eglInitialize(this.eglDisplay, version);
        if (!eglInit) {
            throwEglException("Not Initialized due to " + getErrorString(this.egl.eglGetError()));
        }
        Log.Log("eglInitialize called");
        if (ES == 3 && !detectOpenGLES30()) {
            ES = 2;
        }
        this.eglConfig = new CTEGLConfigChooser(this.hasType ? this.MODE_888 : this.MODE_565, ES, this.useDepth).chooseConfig(this.egl, this.eglDisplay);
        if (this.eglConfig == null) {
            Log.Log("Choose Secondary Context ...");
            this.eglConfig = new CTEGLConfigChooser(this.hasType ? this.MODE_888 : this.MODE_565, ES, this.useDepth).secondaryConfig(this.egl, this.eglDisplay);
        }
        Log.Log("Got eglConfig : " + this.eglConfig);
        this.eglContext = this.egl.eglCreateContext(this.eglDisplay, this.eglConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, ES, 12344});
        Log.Log("Result from Context : " + getErrorString(this.egl.eglGetError()));
        this.hasUiContext = !this.eglContext.equals(EGL10.EGL_NO_CONTEXT);
        Log.Log("hasUiContext: " + this.hasUiContext);
        Log.Log("Context: " + (verifyContext() ? "valid" : "lost"));
    }

    public void createSurface(SurfaceHolder holder) {
        if (this.eglSurface != null && this.eglSurface != EGL10.EGL_NO_SURFACE) {
            Log.Log("createSurface: Making current...");
            this.egl.eglMakeCurrent(this.eglDisplay, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
            this.egl.eglDestroySurface(this.eglDisplay, this.eglSurface);
        }
        this.eglSurface = this.egl.eglCreateWindowSurface(this.eglDisplay, this.eglConfig, holder, null);
        if (this.eglSurface == null || this.eglSurface == EGL10.EGL_NO_SURFACE) {
            throwEglException("createWindowSurface");
        }
        if (!this.egl.eglMakeCurrent(this.eglDisplay, this.eglSurface, this.eglSurface, this.eglContext)) {
            throwEglException("eglMakeCurrent");
        }
        hasSurface = true;
        int[] maxTextureSize = new int[1];
        GLES10.glGetIntegerv(3379, maxTextureSize, 0);
        Log.Log("Max Texture Size: " + maxTextureSize[0]);
        maxSize = maxTextureSize[0];
        if (ES > 1) {
            int[] maxTextureUnits = new int[1];
            GLES20.glGetIntegerv(34930, maxTextureUnits, 0);
            Log.Log("Max Texture Units: " + maxTextureUnits[0]);
        }
    }

    public boolean verifyContext() {
        EGLContext currentContext = this.egl.eglGetCurrentContext();
        return (currentContext == EGL10.EGL_NO_CONTEXT || this.egl.eglGetError() == 12302) ? false : true;
    }

    public void makeCurrent() {
        if (this.eglDisplay != null && this.eglSurface != null && EGLContext.getEGL() != null) {
            if (!this.egl.eglMakeCurrent(this.eglDisplay, this.eglSurface, this.eglSurface, this.eglContext)) {
                Log.Log("!!! eglMakeCurrent FAILED : " + this.egl.eglGetError());
            }
            GLRenderer.inst = this.renderer;
        } else {
            GLRenderer.inst = null;
            Log.Log("Can't make current");
        }
    }

    public void makeCurrentIfNecessary() {
        if (this.hasUiContext) {
            makeCurrent();
        }
    }

    public Bitmap drawBitmap() {
        int w = (int) ((MMFRuntime.inst.currentWidth - (MMFRuntime.inst.viewportX * 2)) / MMFRuntime.inst.scaleX);
        int h = (int) ((MMFRuntime.inst.currentHeight - (MMFRuntime.inst.viewportY * 2)) / MMFRuntime.inst.scaleY);
        return drawBitmap(0, 0, w, h);
    }

    public Bitmap drawBitmap(int x, int y, int w, int h) {
        Bitmap bitmap = null;
        SurfaceView surfaceView = inst;
        if (GLRenderer.inst != null) {
            bitmap = GLRenderer.inst.drawBitmap(x, y, w, h, this.pixelFormat == 1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        }
        Log.Log("the bitmap returned " + (bitmap != null ? "full" : "empty"));
        return bitmap;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int w, int h) {
        Log.Log("Surface Changed to size: " + w + ", " + h);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        Log.Log("Surface Destroyed");
        shutdown();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Log.Log("Surface onDraw");
    }

    public void preCleaning() {
        if (CImage.images != null && !CImage.images.isEmpty()) {
            makeCurrentIfNecessary();
            synchronized (this.lock) {
                this.images.addAll(CImage.images);
                for (CImage oImage : this.images) {
                    if (oImage != null) {
                        oImage.destroy();
                    }
                }
                CImage.images.clear();
            }
            Log.Log("Finish to clear Textures");
        }
        SystemClock.sleep(50L);
    }

    public void destroySurface() {
        if (this.egl != null && this.eglSurface != null && this.eglSurface != EGL10.EGL_NO_SURFACE) {
            this.egl.eglMakeCurrent(this.eglDisplay, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
            this.egl.eglDestroySurface(this.eglDisplay, this.eglSurface);
            this.eglSurface = null;
            hasSurface = false;
            Log.Log("No Surface");
        }
    }

    public void terminateContext() {
        if (MMFRuntime.inst.askToDie) {
            if (this.eglContext != null) {
                GLRenderer.inst.destroy();
                this.egl.eglDestroyContext(this.eglDisplay, this.eglContext);
                this.eglContext = null;
                this.eglConfig = null;
                this.reinit = false;
            }
            if (this.eglDisplay != null) {
                this.egl.eglTerminate(this.eglDisplay);
                this.eglDisplay = null;
                Log.Log("Finishing EGL");
            }
            MMFRuntime.inst.die();
            MMFRuntime.inst.askToDie = false;
        }
    }

    public void shutdown() {
        preCleaning();
        destroySurface();
        terminateContext();
    }

    byte getPlayerBits(int keyCode) {
        switch (keyCode) {
            case 19:
                return (byte) 1;
            case 20:
                return (byte) 2;
            case 21:
                return (byte) 4;
            case 22:
                return (byte) 8;
            case 23:
            case 96:
                return CEvent.EVFLAGS_NOTDONEINSTART;
            case 100:
                return (byte) 32;
            default:
                return (byte) 0;
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent msg) {
        int jplayer;
        int jplayer2;
        int jplayer3;
        boolean handled = false;
        if (MMFRuntime.inst.app == null) {
            Log.Log("No App detected");
            return false;
        }
        if (MMFRuntime.OUYA && !MMFRuntime.inst.app.ouyaObjects.isEmpty() && (jplayer3 = CRunOUYA.keyDownAtPlayerNumber(keyCode, msg)) != -1) {
            byte[] rhPlayer = CJoystickOUYA.rhPlayer;
            byte b = getPlayerBits(keyCode);
            rhPlayer[jplayer3] = (byte) (rhPlayer[jplayer3] | b);
            if (!MMFRuntime.inst.app.ouyaObjects.isEmpty()) {
                Iterator<CRunOUYA> it = MMFRuntime.inst.app.ouyaObjects.iterator();
                while (it.hasNext()) {
                    it.next().keyDown(keyCode, msg);
                }
            }
        }
        if (MMFRuntime.NEXUSTV && !MMFRuntime.inst.app.nexustvObjects.isEmpty() && (jplayer2 = CRunNEXUSTV.keyDownAtPlayerNumber(keyCode, msg)) != -1) {
            byte b2 = getPlayerBits(keyCode);
            byte[] bArr = CJoystickNEXUSTV.rhPlayer;
            bArr[jplayer2] = (byte) (bArr[jplayer2] | b2);
            if (!MMFRuntime.inst.app.nexustvObjects.isEmpty()) {
                Iterator<CRunNEXUSTV> it2 = MMFRuntime.inst.app.nexustvObjects.iterator();
                while (it2.hasNext()) {
                    handled = it2.next().keyDown(keyCode, msg);
                }
            }
        }
        if (MMFRuntime.FIRETV && !MMFRuntime.inst.app.firetvObjects.isEmpty() && (jplayer = CRunFIRETV.keyDownAtPlayerNumber(keyCode, msg)) != -1) {
            byte[] rhPlayer2 = CJoystickFIRETV.rhPlayer;
            byte b3 = getPlayerBits(keyCode);
            rhPlayer2[jplayer] = (byte) (rhPlayer2[jplayer] | b3);
            if (!MMFRuntime.inst.app.firetvObjects.isEmpty()) {
                Iterator<CRunFIRETV> it3 = MMFRuntime.inst.app.firetvObjects.iterator();
                while (it3.hasNext()) {
                    it3.next().keyDown(keyCode, msg);
                }
            }
        }
        if (!handled && msg != null) {
            MMFRuntime.inst.app.keyDown(msg.getKeyCode());
        }
        return handled || super.onKeyDown(keyCode, msg);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, KeyEvent msg) {
        int jplayer;
        int jplayer2;
        if (MMFRuntime.inst.app == null) {
            Log.Log("No App detected");
            return false;
        }
        if (MMFRuntime.OUYA && !MMFRuntime.inst.app.ouyaObjects.isEmpty() && (jplayer2 = CRunOUYA.keyUpAtPlayerNumber(keyCode, msg)) != -1) {
            byte[] rhPlayer = CJoystickOUYA.rhPlayer;
            byte b = (byte) (~getPlayerBits(keyCode));
            rhPlayer[jplayer2] = (byte) (rhPlayer[jplayer2] & b);
            if (!MMFRuntime.inst.app.ouyaObjects.isEmpty()) {
                Iterator<CRunOUYA> it = MMFRuntime.inst.app.ouyaObjects.iterator();
                while (it.hasNext()) {
                    it.next().keyUp(keyCode, msg);
                }
            }
        }
        if (MMFRuntime.NEXUSTV && !MMFRuntime.inst.app.nexustvObjects.isEmpty()) {
            int jplayer3 = CRunNEXUSTV.keyUpAtPlayerNumber(keyCode, msg);
            if (jplayer3 != -1) {
                byte b2 = (byte) (~getPlayerBits(keyCode));
                byte[] bArr = CJoystickNEXUSTV.rhPlayer;
                bArr[jplayer3] = (byte) (bArr[jplayer3] & b2);
                if (!MMFRuntime.inst.app.nexustvObjects.isEmpty()) {
                    Iterator<CRunNEXUSTV> it2 = MMFRuntime.inst.app.nexustvObjects.iterator();
                    while (it2.hasNext()) {
                        it2.next().keyUp(keyCode, msg);
                    }
                }
            } else {
                Log.Log("Player incorrectly detected ...");
            }
        }
        if (MMFRuntime.FIRETV && !MMFRuntime.inst.app.firetvObjects.isEmpty() && (jplayer = CRunFIRETV.keyUpAtPlayerNumber(keyCode, msg)) != -1) {
            byte[] rhPlayer2 = CJoystickFIRETV.rhPlayer;
            byte b3 = (byte) (~getPlayerBits(keyCode));
            rhPlayer2[jplayer] = (byte) (rhPlayer2[jplayer] & b3);
            if (!MMFRuntime.inst.app.firetvObjects.isEmpty()) {
                Iterator<CRunFIRETV> it3 = MMFRuntime.inst.app.firetvObjects.iterator();
                while (it3.hasNext()) {
                    it3.next().keyUp(keyCode, msg);
                }
            }
        }
        if (0 == 0 && msg != null) {
            MMFRuntime.inst.app.keyUp(msg.getKeyCode());
        }
        return 0 != 0 || super.onKeyUp(keyCode, msg);
    }

    public void onTouchPad(MotionEvent event) {
        if (MMFRuntime.inst.app != null) {
            float x = event.getX();
            float y = event.getY();
            MMFRuntime.inst.app.setCursorPos((int) ((x - MMFRuntime.inst.viewportX) / MMFRuntime.inst.scaleX), (int) ((y - MMFRuntime.inst.viewportY) / MMFRuntime.inst.scaleY));
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent event) {
        double d;
        if (MMFRuntime.OUYA) {
            this.OuyaPlayer = CRunOUYA.onMotionEvent(event);
            if (!MMFRuntime.inst.app.ouyaObjects.isEmpty() && this.OuyaPlayer == MMFRuntime.inst.OuyaTouchPad && (event.getSource() & 2) != 0) {
                onTouchPad(event);
            }
            if (this.OuyaPlayer <= -1 || MMFRuntime.inst.app.ouyaObjects.isEmpty() || (event.getSource() & 16) == 0) {
                d = 2.0d;
            } else {
                float axisX = event.getAxisValue(0);
                float axisY = event.getAxisValue(1);
                if ((axisX * axisX) + (axisY * axisY) > 0.040000003f) {
                    d = 2.0d;
                    double angle = ((this.joyPI * 2.0d) + Math.atan2(-axisY, axisX)) % (this.joyPI * 2.0d);
                    int joystick = joystickResult(angle);
                    byte[] bArr = CJoystickFIRETV.rhPlayer;
                    int i = this.OuyaPlayer;
                    bArr[i] = (byte) (bArr[i] | ((byte) joystick));
                } else {
                    d = 2.0d;
                    byte[] bArr2 = CJoystickFIRETV.rhPlayer;
                    int i2 = this.OuyaPlayer;
                    bArr2[i2] = (byte) (bArr2[i2] & 240);
                }
            }
        } else {
            d = 2.0d;
        }
        if (MMFRuntime.NEXUSTV) {
            this.nexusPlayer = CRunNEXUSTV.onMotionEvent(event);
            if (this.nexusPlayer > -1 && !MMFRuntime.inst.app.nexustvObjects.isEmpty() && (event.getSource() & InputDeviceCompat.SOURCE_JOYSTICK) == 16777232 && event.getAction() == 2) {
                float axisX2 = event.getAxisValue(0);
                float axisY2 = event.getAxisValue(1);
                if ((axisX2 * axisX2) + (axisY2 * axisY2) > 0.0225f) {
                    double angle2 = ((this.joyPI * d) + Math.atan2(-axisY2, axisX2)) % (this.joyPI * d);
                    int joystick2 = joystickResult(angle2);
                    byte[] bArr3 = CJoystickFIRETV.rhPlayer;
                    int i3 = this.nexusPlayer;
                    bArr3[i3] = (byte) (bArr3[i3] | ((byte) joystick2));
                } else {
                    byte[] bArr4 = CJoystickFIRETV.rhPlayer;
                    int i4 = this.nexusPlayer;
                    bArr4[i4] = (byte) (bArr4[i4] & 240);
                }
            }
        }
        if (MMFRuntime.FIRETV) {
            this.firePlayer = CRunFIRETV.onMotionEvent(event);
            if (this.firePlayer > -1 && !MMFRuntime.inst.app.firetvObjects.isEmpty() && (event.getSource() & InputDeviceCompat.SOURCE_JOYSTICK) == 16777232 && event.getAction() == 2) {
                float axisX3 = event.getAxisValue(0);
                float axisY3 = event.getAxisValue(1);
                if ((axisX3 * axisX3) + (axisY3 * axisY3) > 0.0225f) {
                    double angle3 = ((this.joyPI * d) + Math.atan2(-axisY3, axisX3)) % (this.joyPI * d);
                    int joystick3 = joystickResult(angle3);
                    byte[] bArr5 = CJoystickFIRETV.rhPlayer;
                    int i5 = this.firePlayer;
                    bArr5[i5] = (byte) (bArr5[i5] | ((byte) joystick3));
                } else {
                    byte[] bArr6 = CJoystickFIRETV.rhPlayer;
                    int i6 = this.firePlayer;
                    bArr6[i6] = (byte) (bArr6[i6] & 240);
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent event) {
        if (MMFRuntime.inst.app != null) {
            if ((!MMFRuntime.OUYA && !MMFRuntime.FIRETV) || ((MMFRuntime.OUYA && this.OuyaPlayer == MMFRuntime.inst.OuyaTouchPad) || MMFRuntime.FIRETV)) {
                MMFRuntime.inst.app.trackballMove((int) event.getX(), (int) event.getY());
            }
            return MMFRuntime.inst.touchManager.process(event);
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (MMFRuntime.inst.app != null && MMFRuntime.inst.touchManager != null) {
            if ((!MMFRuntime.OUYA && !MMFRuntime.FIRETV) || ((MMFRuntime.OUYA && this.OuyaPlayer == MMFRuntime.inst.OuyaTouchPad) || MMFRuntime.FIRETV)) {
                if (MMFRuntime.inst.app.appRunningState > 0 && MMFRuntime.inst.app.appRunningState < 6) {
                    return MMFRuntime.inst.touchManager.process(event);
                }
                return super.onTouchEvent(event);
            }
            return false;
        }
        return false;
    }

    private boolean InsideZone(double angle, double angle_ref, double gap) {
        return angle > angle_ref - (gap / 2.0d) && angle < (gap / 2.0d) + angle_ref;
    }

    private int joystickResult(double d) {
        if (d < 0.0d) {
            return 0;
        }
        if (InsideZone(d, 0.0d, this.joyanglezone) || InsideZone(d, this.joyPI * 2.0d, this.joyanglezone)) {
            return 8;
        }
        if (InsideZone(d, this.joyPI / 2.0d, this.joyanglezone)) {
            return 1;
        }
        if (InsideZone(d, this.joyPI, this.joyanglezone)) {
            return 4;
        }
        if (InsideZone(d, 6.0d * (this.joyPI / 4.0d), this.joyanglezone)) {
            return 2;
        }
        if (InsideZone(d, this.joyPI / 4.0d, this.joyanglezone)) {
            return 9;
        }
        if (InsideZone(d, 3.0d * (this.joyPI / 4.0d), this.joyanglezone)) {
            return 5;
        }
        if (InsideZone(d, 5.0d * (this.joyPI / 4.0d), this.joyanglezone)) {
            return 6;
        }
        if (!InsideZone(d, 7.0d * (this.joyPI / 4.0d), this.joyanglezone)) {
            return 0;
        }
        return 10;
    }

    private boolean detectOpenGLES20() {
        ActivityManager am = (ActivityManager) MMFRuntime.inst.getSystemService("activity");
        ConfigurationInfo info = am.getDeviceConfigurationInfo();
        Log.Log("asked OpenGL2 detected version " + info.getGlEsVersion());
        return info.reqGlEsVersion == 131072;
    }

    private boolean detectOpenGLES30() {
        ActivityManager am = (ActivityManager) MMFRuntime.inst.getSystemService("activity");
        ConfigurationInfo info = am.getDeviceConfigurationInfo();
        Log.Log("asked OpenGL3 detected version " + info.getGlEsVersion());
        return info.reqGlEsVersion >= 196608;
    }

    private abstract class BaseConfigChooser implements EGLConfigChooser {
        protected int eglContextClientVersion;
        protected int[] mConfigSpec;

        abstract EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        public BaseConfigChooser(int version, int[] configSpec) {
            this.eglContextClientVersion = version;
            this.mConfigSpec = filterConfigSpec(configSpec);
        }

        @Override // Runtime.SurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl, EGLDisplay display) {
            int[] num_config = new int[1];
            if (!egl.eglChooseConfig(display, this.mConfigSpec, null, 0, num_config)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int numConfigs = num_config[0];
            if (numConfigs <= 0) {
                Log.Log("No config present");
                return null;
            }
            EGLConfig[] configs = new EGLConfig[numConfigs];
            if (!egl.eglChooseConfig(display, this.mConfigSpec, configs, numConfigs, num_config)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            EGLConfig config = chooseConfig(egl, display, configs);
            if (config == null) {
                Log.Log("No config chosen");
            }
            if (config != null) {
                SurfaceView.this.printEGL(egl, SurfaceView.this.eglDisplay, config);
            }
            return config;
        }

        @Override // Runtime.SurfaceView.EGLConfigChooser
        public EGLConfig secondaryConfig(EGL10 egl, EGLDisplay display) {
            int[] num_conf = new int[1];
            egl.eglGetConfigs(display, null, 0, num_conf);
            int configurations = num_conf[0];
            EGLConfig[] conf = new EGLConfig[configurations];
            egl.eglGetConfigs(display, conf, configurations, num_conf);
            EGLConfig result = chooseConfig(egl, display, conf);
            for (int i = 0; i < configurations; i++) {
                result = better(result, conf[i], egl, display);
            }
            Log.Log("EGLConfigChooser Chosen EGLConfig:");
            SurfaceView.this.printEGL(egl, display, result);
            return result;
        }

        private EGLConfig better(EGLConfig a, EGLConfig b, EGL10 egl, EGLDisplay display) {
            if (a == null) {
                return b;
            }
            int[] value = new int[1];
            egl.eglGetConfigAttrib(display, a, 12325, value);
            int depthA = value[0];
            egl.eglGetConfigAttrib(display, b, 12325, value);
            int depthB = value[0];
            if (depthA > depthB) {
                return a;
            }
            if (depthA < depthB) {
                return b;
            }
            egl.eglGetConfigAttrib(display, a, 12324, value);
            int redA = value[0];
            egl.eglGetConfigAttrib(display, b, 12324, value);
            int redB = value[0];
            if (redA > redB) {
                return a;
            }
            if (redA < redB) {
                return b;
            }
            return a;
        }

        private int[] filterConfigSpec(int[] configSpec) {
            if (this.eglContextClientVersion != 2 && this.eglContextClientVersion != 3) {
                return configSpec;
            }
            int len = configSpec.length;
            int[] newConfigSpec = new int[len + 2];
            System.arraycopy(configSpec, 0, newConfigSpec, 0, len - 1);
            newConfigSpec[len - 1] = 12352;
            if (this.eglContextClientVersion == 2) {
                newConfigSpec[len] = 4;
            } else {
                newConfigSpec[len] = 64;
            }
            newConfigSpec[len + 1] = 12344;
            return newConfigSpec;
        }
    }

    public class CTEGLConfigChooser extends ComponentSizeChooser {
        /* JADX WARN: Illegal instructions before constructor call */
        public CTEGLConfigChooser(int mode, int version, boolean withDepthBuffer) {
            int i = 5;
            int i2 = 4;
            if (mode != SurfaceView.this.MODE_565) {
                i = mode == SurfaceView.this.MODE_888 ? 8 : 4;
            }
            int i3 = mode == SurfaceView.this.MODE_565 ? 6 : mode == SurfaceView.this.MODE_888 ? 8 : 4;
            if (mode == SurfaceView.this.MODE_565) {
                i2 = 5;
            } else if (mode == SurfaceView.this.MODE_888) {
                i2 = 8;
            }
            super(version, i, i3, i2, 8, withDepthBuffer ? 16 : 0, 0);
        }
    }

    public class ComponentSizeChooser extends BaseConfigChooser {
        protected int mAlphaSize;
        protected int mBlueSize;
        protected int mDepthSize;
        protected int mGreenSize;
        protected int mRedSize;
        protected int mStencilSize;
        private int[] mValue;

        @Override // Runtime.SurfaceView.BaseConfigChooser, Runtime.SurfaceView.EGLConfigChooser
        public /* bridge */ /* synthetic */ EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            return super.chooseConfig(egl10, eGLDisplay);
        }

        @Override // Runtime.SurfaceView.BaseConfigChooser, Runtime.SurfaceView.EGLConfigChooser
        public /* bridge */ /* synthetic */ EGLConfig secondaryConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            return super.secondaryConfig(egl10, eGLDisplay);
        }

        public ComponentSizeChooser(int version, int redSize, int greenSize, int blueSize, int alphaSize, int depthSize, int stencilSize) {
            super(version, new int[]{12339, 4, 12324, redSize, 12323, greenSize, 12322, blueSize, 12321, alphaSize, 12325, depthSize, 12326, stencilSize, 12344});
            this.mValue = new int[1];
            this.mRedSize = redSize;
            this.mGreenSize = greenSize;
            this.mBlueSize = blueSize;
            this.mAlphaSize = alphaSize;
            this.mDepthSize = depthSize;
            this.mStencilSize = stencilSize;
        }

        @Override // Runtime.SurfaceView.BaseConfigChooser
        public EGLConfig chooseConfig(EGL10 egl, EGLDisplay display, EGLConfig[] configs) {
            int length = configs.length;
            int i = 0;
            while (i < length) {
                EGLConfig config = configs[i];
                EGL10 egl2 = egl;
                EGLDisplay display2 = display;
                int d = findConfigAttrib(egl2, display2, config, 12325, 0);
                int s = findConfigAttrib(egl2, display2, config, 12326, 0);
                if (d >= this.mDepthSize && s >= this.mStencilSize) {
                    int r = findConfigAttrib(egl2, display2, config, 12324, 0);
                    int g = findConfigAttrib(egl2, display2, config, 12323, 0);
                    int b = findConfigAttrib(egl2, display2, config, 12322, 0);
                    int a = findConfigAttrib(egl2, display2, config, 12321, 0);
                    if (r == this.mRedSize && g == this.mGreenSize && b == this.mBlueSize && a == this.mAlphaSize) {
                        return config;
                    }
                }
                i++;
                egl = egl2;
                display = display2;
            }
            return null;
        }

        private int findConfigAttrib(EGL10 egl, EGLDisplay display, EGLConfig config, int attribute, int defaultValue) {
            if (egl.eglGetConfigAttrib(display, config, attribute, this.mValue)) {
                return this.mValue[0];
            }
            return defaultValue;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void printEGL(EGL10 egl, EGLDisplay display, EGLConfig conf) {
        int[] value = new int[1];
        if (conf != null) {
            Log.Log(String.format(Locale.US, "conf = %s", conf.toString()));
            egl.eglGetConfigAttrib(display, conf, 12324, value);
            Log.Log(String.format(Locale.US, "EGL_RED_SIZE  = %d", Integer.valueOf(value[0])));
            egl.eglGetConfigAttrib(display, conf, 12322, value);
            Log.Log(String.format(Locale.US, "EGL_BLUE_SIZE  = %d", Integer.valueOf(value[0])));
            egl.eglGetConfigAttrib(display, conf, 12323, value);
            Log.Log(String.format(Locale.US, "EGL_GREEN_SIZE  = %d", Integer.valueOf(value[0])));
            egl.eglGetConfigAttrib(display, conf, 12321, value);
            Log.Log(String.format(Locale.US, "EGL_ALPHA_SIZE  = %d", Integer.valueOf(value[0])));
            egl.eglGetConfigAttrib(display, conf, 12325, value);
            Log.Log(String.format(Locale.US, "EGL_DEPTH_SIZE  = %d", Integer.valueOf(value[0])));
            egl.eglGetConfigAttrib(display, conf, 12350, value);
            Log.Log(String.format(Locale.US, "EGL_ALPHA_MASK_SIZE  = %d", Integer.valueOf(value[0])));
        }
    }

    private void throwEglException(String function) {
        throwEglException(function, this.egl.eglGetError());
    }

    private void throwEglException(String function, int error) {
        String message = function + " failed: " + getErrorString(error);
        if (this.LOG_THREADS) {
            Log.Log("throwEglException tid=" + Thread.currentThread().getId() + " " + message);
        }
        throw new RuntimeException(message);
    }

    public static String getErrorString(int error) {
        switch (error) {
            case 12288:
                return "EGL_SUCCESS";
            case 12289:
                return "EGL_NOT_INITIALIZED";
            case 12290:
                return "EGL_BAD_ACCESS";
            case 12291:
                return "EGL_BAD_ALLOC";
            case 12292:
                return "EGL_BAD_ATTRIBUTE";
            case 12293:
                return "EGL_BAD_CONFIG";
            case 12294:
                return "EGL_BAD_CONTEXT";
            case 12295:
                return "EGL_BAD_CURRENT_SURFACE";
            case 12296:
                return "EGL_BAD_DISPLAY";
            case 12297:
                return "EGL_BAD_MATCH";
            case 12298:
                return "EGL_BAD_NATIVE_PIXMAP";
            case 12299:
                return "EGL_BAD_NATIVE_WINDOW";
            case 12300:
                return "EGL_BAD_PARAMETER";
            case 12301:
                return "EGL_BAD_SURFACE";
            case 12302:
                return "EGL_CONTEXT_LOST";
            default:
                return String.valueOf(error);
        }
    }
}
