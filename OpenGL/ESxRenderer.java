package OpenGL;

import Runtime.CrashReporter;
import Runtime.Log;
import Runtime.MMFRuntime;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Message;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.microedition.khronos.egl.EGLConfig;

/* JADX INFO: loaded from: classes13.dex */
public class ESxRenderer extends GLRenderer {
    public static ESxRenderer inst;
    boolean didStretch;
    private boolean fakeSUB;
    private String glVersion;
    private String gpu;
    private String gpuVendor;
    private boolean layerSUB;
    int oldLimitX;
    int oldLimitY;
    private long ptr;
    private int renderES;
    private boolean useDepth;

    private native void allocNative(int i, boolean z, boolean z2, boolean z3);

    @Override // OpenGL.GLRenderer
    public native int addShaderFromFile(String str, String[] strArr, boolean z, boolean z2);

    @Override // OpenGL.GLRenderer
    public native int addShaderFromString(String str, String str2, String str3, String[] strArr, boolean z, boolean z2);

    @Override // OpenGL.GLRenderer
    public native void beginFrame(boolean z, boolean z2);

    @Override // OpenGL.GLRenderer
    public native void beginLayer(int i, boolean z);

    @Override // OpenGL.GLRenderer
    public native void clean(int i);

    @Override // OpenGL.GLRenderer
    public native void clear(int i);

    @Override // OpenGL.GLRenderer
    public native void clearGLPoolTexture();

    @Override // OpenGL.GLRenderer
    public native void clearPoolRenderTexture();

    @Override // OpenGL.GLRenderer
    public native void clearPoolTexture();

    @Override // OpenGL.GLRenderer
    public native void destroy();

    public native void doScissor(int i, int i2, int i3, int i4);

    @Override // OpenGL.GLRenderer
    public native void drawToScreen(int i, boolean z, int i2, int i3, int i4);

    @Override // OpenGL.GLRenderer
    protected native int getBaseX();

    @Override // OpenGL.GLRenderer
    protected native int getBaseY();

    @Override // OpenGL.GLRenderer
    public native void initialState(int i);

    @Override // OpenGL.GLRenderer
    public native void initialStateFrame(int i, int i2);

    @Override // OpenGL.GLRenderer
    public native void layerToFrame(int i, int i2, int i3);

    @Override // OpenGL.GLRenderer
    public native void popScene();

    @Override // OpenGL.GLRenderer
    public native void pushScene(int i, int i2, int i3, int i4);

    @Override // OpenGL.GLRenderer
    public native Bitmap readSceneToBitmap(int i);

    public native void readScreenPixels(int i, int i2, int i3, int i4, boolean z, ByteBuffer byteBuffer);

    @Override // OpenGL.GLRenderer
    public native void readScreenToRTT(ITexture iTexture, int i, int i2, int i3, int i4, int i5, boolean z);

    @Override // OpenGL.GLRenderer
    public native void readScreenToTexture(ITexture iTexture, int i, int i2, int i3, int i4, int i5, boolean z);

    @Override // OpenGL.GLRenderer
    public native Bitmap readTextureBckgToBitmap();

    @Override // OpenGL.GLRenderer
    public native Bitmap readTextureToBitmap(ITexture iTexture);

    @Override // OpenGL.GLRenderer
    public native void removeAllShaders();

    @Override // OpenGL.GLRenderer
    public native void removeEffectShader();

    @Override // OpenGL.GLRenderer
    public native void removeShader(int i);

    @Override // OpenGL.GLRenderer
    public native void renderGradient(int i, int i2, int i3, int i4, int i5, int i6, boolean z, int i7, int i8, int i9);

    @Override // OpenGL.GLRenderer
    public native void renderGradientEllipse(int i, int i2, int i3, int i4, int i5, int i6, boolean z, int i7, int i8, int i9);

    @Override // OpenGL.GLRenderer
    public native void renderImage(ITexture iTexture, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7);

    @Override // OpenGL.GLRenderer
    public native void renderLine(int i, int i2, int i3, int i4, int i5, int i6);

    @Override // OpenGL.GLRenderer
    public native void renderPattern(ITexture iTexture, int i, int i2, int i3, int i4, int i5, int i6, int i7);

    @Override // OpenGL.GLRenderer
    public native void renderPatternEllipse(ITexture iTexture, int i, int i2, int i3, int i4, int i5, int i6, int i7);

    @Override // OpenGL.GLRenderer
    public native void renderPerspective(ITexture iTexture, int i, int i2, int i3, int i4, float f, float f2, int i5, int i6, int i7);

    @Override // OpenGL.GLRenderer
    public native void renderPoint(ITexture iTexture, int i, int i2, int i3, int i4);

    @Override // OpenGL.GLRenderer
    public native void renderScaledRotatedImage(ITexture iTexture, boolean z, float f, float f2, float f3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9);

    @Override // OpenGL.GLRenderer
    public native void renderScaledRotatedImage2(ITexture iTexture, boolean z, float f, float f2, float f3, int i, int i2, int i3, int i4, int i5, int i6);

    @Override // OpenGL.GLRenderer
    public native void renderScaledRotatedImageWrapAndFlip(ITexture iTexture, float f, float f2, float f3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16);

    @Override // OpenGL.GLRenderer
    public native void renderSinewave(ITexture iTexture, int i, int i2, int i3, int i4, float f, float f2, float f3, int i5, int i6, int i7);

    @Override // OpenGL.GLRenderer
    public native void resetTransformation();

    @Override // OpenGL.GLRenderer
    public native void sceneToLayer(int i, boolean z, int i2, int i3, int i4);

    @Override // OpenGL.GLRenderer
    public native void setBackgroundUse(int i);

    @Override // OpenGL.GLRenderer
    protected native void setBase(int i, int i2);

    @Override // OpenGL.GLRenderer
    public native void setBlendMode(boolean z);

    @Override // OpenGL.GLRenderer
    public native void setCurrentView(int i, int i2);

    @Override // OpenGL.GLRenderer
    public native void setEffectShader(int i);

    public native void setInitialSettings(int i, int i2, int i3, int i4, boolean z, boolean z2);

    @Override // OpenGL.GLRenderer
    public native void setInkEffect(int i, int i2);

    @Override // OpenGL.GLRenderer
    public native void setLimitX(int i);

    @Override // OpenGL.GLRenderer
    public native void setLimitY(int i);

    @Override // OpenGL.GLRenderer
    public native void setPixelSizeUse(int i);

    public native void setProjectionMatrix(int i, int i2, int i3, int i4);

    public native void setScissor(boolean z);

    @Override // OpenGL.GLRenderer
    public native void setSurfaceTextureAtIndex(ITexture iTexture, String str, int i, boolean z);

    @Override // OpenGL.GLRenderer
    public native void setSurfaceTextureRepeatAtIndex(ITexture iTexture, String str, int i, boolean z, boolean z2);

    @Override // OpenGL.GLRenderer
    public native void setTransformation(float f, float f2, int i, int i2, int i3, int i4, float f3);

    @Override // OpenGL.GLRenderer
    public native void setTransformationMatrix(float[] fArr);

    public native void setViewport(int i, int i2, int i3, int i4);

    @Override // OpenGL.GLRenderer
    public native void updateSurfaceTexture();

    @Override // OpenGL.GLRenderer
    public native void updateVariable1f(String str, float f);

    @Override // OpenGL.GLRenderer
    public native void updateVariable1fbyIndex(int i, float f);

    @Override // OpenGL.GLRenderer
    public native void updateVariable1i(String str, int i);

    @Override // OpenGL.GLRenderer
    public native void updateVariable1ibyIndex(int i, int i2);

    @Override // OpenGL.GLRenderer
    public native void updateVariable2f(String str, float f, float f2);

    @Override // OpenGL.GLRenderer
    public native void updateVariable2fbyIndex(int i, float f, float f2);

    @Override // OpenGL.GLRenderer
    public native void updateVariable2i(String str, int i, int i2);

    @Override // OpenGL.GLRenderer
    public native void updateVariable2ibyIndex(int i, int i2, int i3);

    @Override // OpenGL.GLRenderer
    public native void updateVariable3f(String str, float f, float f2, float f3);

    @Override // OpenGL.GLRenderer
    public native void updateVariable3fbyIndex(int i, float f, float f2, float f3);

    @Override // OpenGL.GLRenderer
    public native void updateVariable3i(String str, int i, int i2, int i3);

    @Override // OpenGL.GLRenderer
    public native void updateVariable3ibyIndex(int i, int i2, int i3, int i4);

    @Override // OpenGL.GLRenderer
    public native void updateVariable4f(String str, float f, float f2, float f3, float f4);

    @Override // OpenGL.GLRenderer
    public native void updateVariable4fbyIndex(int i, float f, float f2, float f3, float f4);

    @Override // OpenGL.GLRenderer
    public native void updateVariable4i(String str, int i, int i2, int i3, int i4);

    @Override // OpenGL.GLRenderer
    public native void updateVariable4ibyIndex(int i, int i2, int i3, int i4, int i5);

    @Override // OpenGL.GLRenderer
    public native void updateVariableMat4f(String str, float[] fArr);

    @Override // OpenGL.GLRenderer
    public native void updateVariableMat4fbyIndex(int i, float[] fArr);

    public ESxRenderer(int _renderES, boolean _useDepth, boolean _layerSUB, boolean _fakeSUB) {
        System.loadLibrary("ESxRenderer");
        this.renderES = _renderES;
        this.useDepth = _useDepth;
        this.layerSUB = _layerSUB;
        this.fakeSUB = _fakeSUB;
    }

    @Override // OpenGL.GLRenderer
    public void beginWholeScreenDraw() {
        MMFRuntime runtime = MMFRuntime.inst;
        setViewport(0, 0, runtime.currentWidth, runtime.currentHeight);
        setTransformation(1.0f, 1.0f, 0, 0, 0, 0, 0.0f);
        setProjectionMatrix(0, 0, runtime.currentWidth, runtime.currentHeight);
        this.oldLimitX = GLRenderer.limitX;
        GLRenderer.limitX = runtime.currentWidth;
        setLimitX(GLRenderer.limitX);
        this.oldLimitY = GLRenderer.limitY;
        GLRenderer.limitY = runtime.currentHeight;
        setLimitY(GLRenderer.limitY);
    }

    @Override // OpenGL.GLRenderer
    public void endWholeScreenDraw() {
        updateViewport(this.didStretch);
        GLRenderer.limitX = this.oldLimitX;
        setLimitX(this.oldLimitX);
        GLRenderer.limitY = this.oldLimitY;
        setLimitY(this.oldLimitY);
    }

    @Override // OpenGL.GLRenderer
    public void updateViewport(boolean stretchWindowToViewport) {
        this.didStretch = stretchWindowToViewport;
        if (MMFRuntime.inst.app.joystick != null) {
            MMFRuntime.inst.app.joystick.setPositions();
        }
        setViewport(MMFRuntime.inst.viewportX, MMFRuntime.inst.viewportY, MMFRuntime.inst.viewportWidth, MMFRuntime.inst.viewportHeight);
        if (stretchWindowToViewport) {
            setProjectionMatrix(0, 0, MMFRuntime.inst.app.gaCxWin, MMFRuntime.inst.app.gaCyWin);
        } else {
            setProjectionMatrix(0, 0, MMFRuntime.inst.viewportWidth, MMFRuntime.inst.viewportHeight);
        }
        setCurrentView(MMFRuntime.inst.currentWidth, MMFRuntime.inst.currentHeight);
    }

    @Override // OpenGL.GLRenderer
    protected void scissor(boolean enabled) {
        setScissor(enabled);
    }

    @Override // OpenGL.GLRenderer
    protected void scissor(int x, int y, int w, int h) {
        doScissor(x, y, w, h);
    }

    public void onSurfaceCreated(EGLConfig config) {
        ESxRenderer eSxRenderer;
        Log.Log("ES3Renderer/onSurfaceCreated");
        boolean isFirstCreate = inst == null;
        inst = this;
        MMFRuntime.installCrashReporter();
        this.gpu = GLES20.glGetString(7937);
        this.gpuVendor = GLES20.glGetString(7936);
        this.glVersion = GLES20.glGetString(7938);
        Log.Log("ESxRenderer : Started - GPU " + this.gpu + ", vendor " + this.gpuVendor);
        CrashReporter.addInfo("GPU", this.gpu);
        CrashReporter.addInfo("GPU Vendor", this.gpuVendor);
        if ((MMFRuntime.inst.app.hdr2Options & 16384) != 0 && this.gpu.contains("PixelFlinger")) {
            MMFRuntime.inst.app.hdr2Options &= -1025;
            if (MMFRuntime.inst.mainView != null) {
                MMFRuntime.inst.mainView.setVisibility(4);
            }
            AlertDialog alertDialog = new AlertDialog.Builder(MMFRuntime.inst).create();
            alertDialog.setTitle("No GPU detected");
            alertDialog.setButton(-3, "Close", Message.obtain(new Handler(), new Runnable() { // from class: OpenGL.ESxRenderer.1
                @Override // java.lang.Runnable
                public void run() {
                    System.exit(0);
                }
            }));
            alertDialog.setMessage("This application requires a GPU, but none was detected.");
            alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: OpenGL.ESxRenderer.2
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface d) {
                    System.exit(0);
                }
            });
            alertDialog.show();
            return;
        }
        if (!isFirstCreate) {
            eSxRenderer = this;
        } else {
            allocNative(this.renderES, this.useDepth, this.layerSUB, this.fakeSUB);
            eSxRenderer = this;
            eSxRenderer.setInitialSettings(MMFRuntime.inst.app.gaCxWin, MMFRuntime.inst.app.gaCyWin, MMFRuntime.inst.currentWidth, MMFRuntime.inst.currentHeight, MMFRuntime.inst.downScaling, MMFRuntime.inst.texPremultiply);
        }
        if (!isFirstCreate && MMFRuntime.inst.app != null && MMFRuntime.inst.app.run != null) {
            MMFRuntime.inst.app.run.reinitDisplay();
            MMFRuntime.inst.app.run.resume();
        }
        updateViewport(eSxRenderer.didStretch);
        MMFRuntime.inst.setFrameRate(MMFRuntime.inst.app.gaFrameRate);
    }

    @Override // OpenGL.GLRenderer
    public void fillZone(int x, int y, int w, int h, int color) {
        renderGradient(x, y, w, h, color, color, true, -1, 0, 0);
    }

    @Override // OpenGL.GLRenderer
    public void fillZone(int x, int y, int w, int h, int color, int inkEffect, int inkEffectParam) {
        renderGradient(x, y, w, h, color, color, true, -1, inkEffect, inkEffectParam);
    }

    @Override // OpenGL.GLRenderer
    public void renderRect(int x, int y, int w, int h, int color, int thickness) {
        renderGradient(x, y, w - thickness, thickness, color, color, true, -1, 0, 0);
        renderGradient(x, y, thickness, h - thickness, color, color, true, -1, 0, 0);
        renderGradient(x, (y + h) - thickness, w - thickness, thickness, color, color, true, -1, 0, 0);
        renderGradient((x + w) - thickness, y, thickness, h, color, color, true, -1, 0, 0);
    }

    public String loadShader(String name) {
        try {
            InputStream stream = MMFRuntime.inst.getApplicationContext().getResources().openRawResource(MMFRuntime.inst.getResourceID("raw/" + name));
            byte[] bytes = new byte[stream.available()];
            stream.read(bytes, 0, bytes.length);
            return new String(bytes);
        } catch (Throwable th) {
            return "";
        }
    }

    @Override // OpenGL.GLRenderer
    public Bitmap drawBitmap(int x, int y, int w, int h, Bitmap.Config config) {
        ByteBuffer bb = ByteBuffer.allocateDirect(w * h * 4);
        bb.order(ByteOrder.LITTLE_ENDIAN);
        bb.rewind();
        Bitmap bmp = Bitmap.createBitmap(w, h, config);
        readScreenPixels(x, y, w, h, true, bb);
        bb.rewind();
        bmp.copyPixelsFromBuffer(bb);
        if (bmp == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.preScale(1.0f, 1.0f);
        Bitmap ret = Bitmap.createBitmap(bmp, 0, 0, bmp.getWidth(), bmp.getHeight(), matrix, true);
        bmp.recycle();
        bb.clear();
        return ret;
    }

    @Override // OpenGL.GLRenderer
    public boolean readFramePixels(int[] pixels, int x, int y, int width, int height, Bitmap.Config config) {
        int[] pixels2;
        int screenshotSize = width * height;
        ByteBuffer bb = ByteBuffer.allocateDirect(screenshotSize * 4);
        bb.order(ByteOrder.LITTLE_ENDIAN);
        bb.rewind();
        readScreenPixels(x, y, width, height, false, bb);
        bb.rewind();
        Bitmap bitmap = Bitmap.createBitmap(width, height, config);
        bitmap.copyPixelsFromBuffer(bb);
        if (bitmap == null) {
            return false;
        }
        Matrix matrix = new Matrix();
        matrix.preScale(width / bitmap.getWidth(), (height * (-1.0f)) / bitmap.getHeight());
        Bitmap resizedBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        if (pixels != null) {
            pixels2 = pixels;
        } else {
            pixels2 = new int[resizedBitmap.getWidth() * resizedBitmap.getHeight()];
        }
        resizedBitmap.getPixels(pixels2, 0, resizedBitmap.getWidth(), 0, 0, resizedBitmap.getWidth(), resizedBitmap.getHeight());
        resizedBitmap.recycle();
        bitmap.recycle();
        return true;
    }

    @Override // OpenGL.GLRenderer
    public void readFrameToTexture(ITexture image, int x, int y, int w, int h, int color, boolean intexture) {
        readScreenToTexture(image, x, y, w, h, color, intexture);
    }

    @Override // OpenGL.GLRenderer
    public void renderFlush() {
        GLES20.glFlush();
    }

    @Override // OpenGL.GLRenderer
    public void renderBlitFull(ITexture image, boolean resampling) {
        renderImage(image, resampling, 0, 0, image.getWidth(), image.getHeight(), -1, 0, 0);
    }

    @Override // OpenGL.GLRenderer
    public void renderBlit(ITexture image, int xDst, int yDst, int xSrc, int ySrc, int width, int height) {
    }
}
