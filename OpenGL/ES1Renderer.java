package OpenGL;

import Runtime.CrashReporter;
import Runtime.Log;
import Runtime.MMFRuntime;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.opengl.GLDebugHelper;
import android.opengl.GLES11;
import android.os.Handler;
import android.os.Message;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL11;

/* JADX INFO: loaded from: classes13.dex */
public class ES1Renderer extends GLRenderer {
    private Bitmap bmp;
    boolean didStretch;
    public GL11 gl;
    int oldLimitX;
    int oldLimitY;

    private native void allocNative();

    @Override // OpenGL.GLRenderer
    public native void clear(int i);

    @Override // OpenGL.GLRenderer
    public native void destroy();

    @Override // OpenGL.GLRenderer
    public native void fillZone(int i, int i2, int i3, int i4, int i5, int i6, int i7);

    @Override // OpenGL.GLRenderer
    protected native int getBaseX();

    @Override // OpenGL.GLRenderer
    protected native int getBaseY();

    @Override // OpenGL.GLRenderer
    public native void initialState(int i);

    @Override // OpenGL.GLRenderer
    public native void initialStateFrame(int i, int i2);

    public native void readScreenPixels(int i, int i2, int i3, int i4, ByteBuffer byteBuffer);

    @Override // OpenGL.GLRenderer
    public native void renderGradient(int i, int i2, int i3, int i4, int i5, int i6, boolean z, int i7, int i8, int i9);

    @Override // OpenGL.GLRenderer
    public native void renderImage(ITexture iTexture, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7);

    @Override // OpenGL.GLRenderer
    public native void renderLine(int i, int i2, int i3, int i4, int i5, int i6);

    @Override // OpenGL.GLRenderer
    public native void renderPattern(ITexture iTexture, int i, int i2, int i3, int i4, int i5, int i6, int i7);

    @Override // OpenGL.GLRenderer
    public native void renderPoint(ITexture iTexture, int i, int i2, int i3, int i4);

    @Override // OpenGL.GLRenderer
    public native void renderRect(int i, int i2, int i3, int i4, int i5, int i6);

    @Override // OpenGL.GLRenderer
    public native void renderScaledRotatedImage(ITexture iTexture, boolean z, float f, float f2, float f3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9);

    @Override // OpenGL.GLRenderer
    public native void renderScaledRotatedImage2(ITexture iTexture, boolean z, float f, float f2, float f3, int i, int i2, int i3, int i4, int i5, int i6);

    @Override // OpenGL.GLRenderer
    public native void renderScaledRotatedImageWrapAndFlip(ITexture iTexture, float f, float f2, float f3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16);

    @Override // OpenGL.GLRenderer
    protected native void setBase(int i, int i2);

    @Override // OpenGL.GLRenderer
    public native void setInkEffect(int i, int i2);

    @Override // OpenGL.GLRenderer
    public native void setLimitX(int i);

    @Override // OpenGL.GLRenderer
    public native void setLimitY(int i);

    public ES1Renderer() {
        System.loadLibrary("ES1Renderer");
        allocNative();
    }

    @Override // OpenGL.GLRenderer
    public void beginWholeScreenDraw() {
        this.gl.glMatrixMode(5888);
        this.gl.glLoadIdentity();
        this.gl.glMatrixMode(5889);
        this.gl.glLoadIdentity();
        MMFRuntime runtime = MMFRuntime.inst;
        this.gl.glViewport(0, 0, runtime.currentWidth, runtime.currentHeight);
        this.gl.glOrthof(0.0f, runtime.currentWidth, runtime.currentHeight, 0.0f, -1.0f, 1.0f);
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
        MMFRuntime runtime = MMFRuntime.inst;
        this.gl.glMatrixMode(5888);
        this.gl.glLoadIdentity();
        this.gl.glMatrixMode(5889);
        this.gl.glLoadIdentity();
        if (stretchWindowToViewport) {
            this.gl.glViewport(runtime.viewportX, runtime.viewportY, runtime.viewportWidth, runtime.viewportHeight);
            this.gl.glOrthof(0.0f, MMFRuntime.inst.app.gaCxWin, MMFRuntime.inst.app.gaCyWin, 0.0f, 1.0f, -1.0f);
        } else {
            this.gl.glViewport(runtime.viewportX, runtime.viewportY, runtime.viewportWidth, runtime.viewportHeight);
            this.gl.glOrthof(0.0f, runtime.viewportWidth, runtime.viewportHeight, 0.0f, 1.0f, -1.0f);
        }
    }

    public void onSurfaceCreated(GL11 gl, EGLConfig config) {
        this.gl = gl;
        Log.Log("ES1Renderer/onSurfaceCreated");
        boolean isFirstCreate = inst == null;
        inst = this;
        MMFRuntime.installCrashReporter();
        if (MMFRuntime.debugLevel >= 2) {
            this.gl = (GL11) GLDebugHelper.wrap(gl, 5, this.debugWriter);
        }
        this.gpu = gl.glGetString(7937);
        this.gpuVendor = gl.glGetString(7936);
        this.glVersion = gl.glGetString(7938);
        Log.Log("ES1Renderer : Started - GPU " + this.gpu + ", vendor " + this.gpuVendor);
        CrashReporter.addInfo("GPU", this.gpu);
        CrashReporter.addInfo("GPU Vendor", this.gpuVendor);
        if ((MMFRuntime.inst.app.hdr2Options & 16384) != 0 && this.gpu.contains("PixelFlinger")) {
            MMFRuntime.inst.app.hdr2Options &= -1025;
            if (MMFRuntime.inst.mainView != null) {
                MMFRuntime.inst.mainView.setVisibility(4);
            }
            AlertDialog alertDialog = new AlertDialog.Builder(MMFRuntime.inst).create();
            alertDialog.setTitle("No GPU detected");
            alertDialog.setButton(-3, "Close", Message.obtain(new Handler(), new Runnable() { // from class: OpenGL.ES1Renderer.1
                @Override // java.lang.Runnable
                public void run() {
                    System.exit(0);
                }
            }));
            alertDialog.setMessage("This application requires a GPU, but none was detected.");
            alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: OpenGL.ES1Renderer.2
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface d) {
                    System.exit(0);
                }
            });
            alertDialog.show();
            return;
        }
        gl.glEnable(3042);
        gl.glBlendFunc(770, 771);
        gl.glEnable(3553);
        gl.glEnableClientState(32884);
        gl.glEnableClientState(32888);
        gl.glDisableClientState(32886);
        gl.glDisable(2884);
        if (!isFirstCreate && MMFRuntime.inst.app != null && MMFRuntime.inst.app.run != null) {
            MMFRuntime.inst.app.run.reinitDisplay();
            MMFRuntime.inst.app.run.resume();
        }
        updateViewport(this.didStretch);
        MMFRuntime.inst.setFrameRate(MMFRuntime.inst.app.gaFrameRate);
    }

    @Override // OpenGL.GLRenderer
    public void setTransformation(float scalex, float scaley, int posx, int posy, int hotspotx, int hotspoty, float angle) {
    }

    @Override // OpenGL.GLRenderer
    public void setTransformationMatrix(float[] array) {
    }

    @Override // OpenGL.GLRenderer
    public void resetTransformation() {
    }

    @Override // OpenGL.GLRenderer
    public void clean(int mode) {
    }

    @Override // OpenGL.GLRenderer
    public void setCurrentView(int currentWidth, int currentHeight) {
    }

    @Override // OpenGL.GLRenderer
    public void fillZone(int x, int y, int w, int h, int color) {
        fillZone(x, y, w, h, color, 0, 0);
    }

    @Override // OpenGL.GLRenderer
    protected void scissor(boolean enabled) {
        if (enabled) {
            this.gl.glEnable(3089);
        } else {
            this.gl.glDisable(3089);
        }
    }

    @Override // OpenGL.GLRenderer
    protected void scissor(int x, int y, int w, int h) {
        this.gl.glScissor(x, y, w, h);
    }

    @Override // OpenGL.GLRenderer
    public void setBlendMode(boolean on_mode) {
        if (on_mode) {
            this.gl.glEnable(3042);
        } else {
            this.gl.glDisable(3042);
        }
    }

    @Override // OpenGL.GLRenderer
    public void renderPerspective(ITexture image, int x, int y, int w, int h, float fA, float fB, int pDir, int inkEffect, int inkEffectParam) {
    }

    @Override // OpenGL.GLRenderer
    public void readScreenToTexture(ITexture image, int x, int y, int w, int h, int color, boolean intex) {
    }

    @Override // OpenGL.GLRenderer
    public void readScreenToRTT(ITexture rtt, int x, int y, int w, int h, int color, boolean intex) {
    }

    @Override // OpenGL.GLRenderer
    public void renderSinewave(ITexture image, int x, int y, int w, int h, float Zoom, float WaveIncrement, float Offset, int pDir, int inkEffect, int inkEffectParam) {
    }

    @Override // OpenGL.GLRenderer
    public int addShaderFromString(String shaderName, String vertexShader, String fragmentShader, String[] shaderVariables, boolean useTexCoord, boolean useColors) {
        return -1;
    }

    @Override // OpenGL.GLRenderer
    public int addShaderFromFile(String shaderName, String[] shaderVariables, boolean useTexCoord, boolean useColors) {
        return -1;
    }

    @Override // OpenGL.GLRenderer
    public void removeShader(int shaderIndex) {
    }

    @Override // OpenGL.GLRenderer
    public void removeAllShaders() {
    }

    @Override // OpenGL.GLRenderer
    public void setEffectShader(int shaderIndex) {
    }

    @Override // OpenGL.GLRenderer
    public void removeEffectShader() {
    }

    @Override // OpenGL.GLRenderer
    public void setSurfaceTextureAtIndex(ITexture image, String var_name, int index, boolean mode) {
    }

    @Override // OpenGL.GLRenderer
    public void setSurfaceTextureRepeatAtIndex(ITexture image, String var_name, int index, boolean repeat, boolean mode) {
    }

    @Override // OpenGL.GLRenderer
    public void updateSurfaceTexture() {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable1i(String varName, int value) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable1ibyIndex(int varIndex, int value) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable1f(String varName, float value) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable1fbyIndex(int varIndex, float value) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable2i(String varName, int value0, int value1) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable2ibyIndex(int varIndex, int value0, int value1) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable2f(String varName, float value0, float value1) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable2fbyIndex(int varIndex, float value0, float value1) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable3i(String varName, int value0, int value1, int value2) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable3ibyIndex(int varIndex, int value0, int value1, int value2) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable3f(String varName, float value0, float value1, float value2) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable3fbyIndex(int varIndex, float value0, float value1, float value2) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable4i(String varName, int value0, int value1, int value2, int value3) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable4ibyIndex(int varIndex, int value0, int value1, int value2, int value3) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable4f(String varName, float value0, float value1, float value2, float value3) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariable4fbyIndex(int varIndex, float value0, float value1, float value2, float value3) {
    }

    public void renderImagewithShader(ITexture image, int x, int y, int w, int h, int nshader, int inkEffect, int inkEffectParam) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariableMat4f(String varName, float[] value0) {
    }

    @Override // OpenGL.GLRenderer
    public void updateVariableMat4fbyIndex(int varIndex, float[] value0) {
    }

    @Override // OpenGL.GLRenderer
    public void setBackgroundUse(int shaderIndex) {
    }

    @Override // OpenGL.GLRenderer
    public void setPixelSizeUse(int shaderIndex) {
    }

    @Override // OpenGL.GLRenderer
    public void beginFrame(boolean effectsInLayer, boolean effectInFrame) {
    }

    @Override // OpenGL.GLRenderer
    public void renderGradientEllipse(int x, int y, int w, int h, int color1, int color2, boolean vertical, int effectShader, int inkEffect, int inkEffectParam) {
        renderGradient(x, y, w, h, color1, color2, vertical, effectShader, inkEffect, inkEffectParam);
    }

    @Override // OpenGL.GLRenderer
    public void renderPatternEllipse(ITexture image, int x, int y, int w, int h, int effectShader, int inkEffect, int inkEffectParam) {
        renderPattern(image, x, y, w, h, effectShader, inkEffect, inkEffectParam);
    }

    @Override // OpenGL.GLRenderer
    public Bitmap drawBitmap(int x, int y, int w, int h, Bitmap.Config config) {
        int x2 = (int) ((x * MMFRuntime.inst.scaleX) + 0.5f);
        int y2 = (int) ((y * MMFRuntime.inst.scaleY) + 0.5f);
        int w2 = (int) ((w * MMFRuntime.inst.scaleX) + 0.5f);
        int h2 = (int) ((h * MMFRuntime.inst.scaleY) + 0.5f);
        int x3 = x2 + MMFRuntime.inst.viewportX;
        int y3 = y2 + MMFRuntime.inst.viewportY;
        int screenwidth = MMFRuntime.inst.currentWidth;
        int screenheight = MMFRuntime.inst.currentHeight;
        int screenshotSize = screenwidth * screenheight;
        ByteBuffer bb = ByteBuffer.allocateDirect(screenshotSize * 4);
        bb.order(ByteOrder.LITTLE_ENDIAN);
        bb.rewind();
        GLES11.glGetError();
        GLES11.glFinish();
        GLES11.glReadPixels(0, 0, screenwidth, screenheight, 6408, 5121, bb);
        int gl_error = GLES11.glGetError();
        if (gl_error != 0) {
            Log.Log("Error: " + Integer.toHexString(gl_error));
        }
        bb.rewind();
        Bitmap bmp = Bitmap.createBitmap(screenwidth, screenheight, config);
        bmp.copyPixelsFromBuffer(bb);
        Matrix matrix = new Matrix();
        matrix.preScale(1.0f, -1.0f);
        Bitmap bitmap = Bitmap.createBitmap(bmp, 0, 0, bmp.getWidth(), bmp.getHeight(), matrix, false);
        Bitmap ret = Bitmap.createBitmap(w2, h2, bmp.getConfig());
        Canvas canvas = new Canvas(ret);
        canvas.drawBitmap(bitmap, -x3, -y3, (Paint) null);
        canvas.setBitmap(null);
        bmp.recycle();
        bitmap.recycle();
        bb.clear();
        return ret;
    }

    @Override // OpenGL.GLRenderer
    public boolean readFramePixels(int[] pixels, int x, int y, int width, int height, Bitmap.Config config) {
        int[] pixels2;
        int w = (int) (width * MMFRuntime.inst.scaleX);
        int h = (int) (height * MMFRuntime.inst.scaleY);
        int screenshotSize = w * h;
        ByteBuffer bb = ByteBuffer.allocateDirect(screenshotSize * 4);
        bb.order(ByteOrder.nativeOrder());
        readScreenPixels((int) ((x * MMFRuntime.inst.scaleX) + MMFRuntime.inst.viewportX), (int) ((MMFRuntime.inst.viewportHeight + MMFRuntime.inst.viewportY) - ((y + height) * MMFRuntime.inst.scaleY)), w, h, bb);
        int[] pixelsBuffer = new int[screenshotSize];
        bb.asIntBuffer().get(pixelsBuffer);
        Bitmap bitmap = Bitmap.createBitmap(w, h, config);
        bitmap.setPixels(pixelsBuffer, screenshotSize - w, -w, 0, 0, w, h);
        Bitmap resizedBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        bitmap.recycle();
        if (pixels != null) {
            pixels2 = pixels;
        } else {
            pixels2 = new int[width * height];
        }
        resizedBitmap.getPixels(pixels2, 0, width, 0, 0, width, height);
        resizedBitmap.recycle();
        return true;
    }

    @Override // OpenGL.GLRenderer
    public void readFrameToTexture(ITexture image, int x, int y, int width, int height, int color, boolean intexture) {
        int w = (int) (width * MMFRuntime.inst.scaleX);
        int h = (int) (height * MMFRuntime.inst.scaleY);
        readScreenToTexture(image, (int) ((x * MMFRuntime.inst.scaleX) + MMFRuntime.inst.viewportX), (int) ((MMFRuntime.inst.viewportHeight - ((y + height) * MMFRuntime.inst.scaleY)) + MMFRuntime.inst.viewportY), w, h, color, intexture);
    }

    @Override // OpenGL.GLRenderer
    public void renderFlush() {
        this.gl.glFlush();
    }

    @Override // OpenGL.GLRenderer
    public void renderBlitFull(ITexture image, boolean useResampling) {
        renderImage(image, useResampling, 0, 0, image.getWidth(), image.getHeight(), -1, 0, 0);
    }

    @Override // OpenGL.GLRenderer
    public void renderBlit(ITexture image, int xDst, int yDst, int xSrc, int ySrc, int width, int height) {
    }

    public void beginFrame(int color, int alpha) {
        fillZone(0, 0, MMFRuntime.inst.app.gaCxWin, MMFRuntime.inst.app.gaCyWin, color, 1, (MMFRuntime.inst.app.frame.leFlags & 2048) != 0 ? 128 : 0);
    }

    @Override // OpenGL.GLRenderer
    public void beginLayer(int inkEffect, boolean needBackground) {
    }

    @Override // OpenGL.GLRenderer
    public void layerToFrame(int shaderIndex, int inkEffect, int inkEffectParam) {
    }

    @Override // OpenGL.GLRenderer
    public void sceneToLayer(int shaderIndex, boolean bResampling, int bckcolor, int inkEffect, int inkEffectParam) {
    }

    @Override // OpenGL.GLRenderer
    public void drawToScreen(int shaderIndex, boolean bResampling, int bckcolor, int inkEffect, int inkEffectParam) {
    }

    @Override // OpenGL.GLRenderer
    public void pushScene(int x, int y, int w, int h) {
    }

    @Override // OpenGL.GLRenderer
    public void popScene() {
    }

    @Override // OpenGL.GLRenderer
    public Bitmap readSceneToBitmap(int Scene) {
        if (this.bmp == null) {
            this.bmp = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }
        return this.bmp;
    }

    @Override // OpenGL.GLRenderer
    public Bitmap readTextureToBitmap(ITexture image) {
        if (this.bmp == null) {
            this.bmp = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }
        return this.bmp;
    }

    @Override // OpenGL.GLRenderer
    public Bitmap readTextureBckgToBitmap() {
        if (this.bmp == null) {
            this.bmp = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }
        return this.bmp;
    }

    @Override // OpenGL.GLRenderer
    public void clearPoolTexture() {
    }

    @Override // OpenGL.GLRenderer
    public void clearPoolRenderTexture() {
    }

    @Override // OpenGL.GLRenderer
    public void clearGLPoolTexture() {
    }
}
