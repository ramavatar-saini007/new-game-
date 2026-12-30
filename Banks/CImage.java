package Banks;

import OpenGL.ITexture;
import Runtime.MMFRuntime;
import Runtime.SurfaceView;
import Services.CFile;
import Services.CServices;
import Sprites.CMask;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.util.Log;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public abstract class CImage extends ITexture {
    public static final String TAG = "MMFRuntime";
    private final Object mlock = new Object();
    public long ptr;
    public static Set<CImage> images = new HashSet();
    static int renderID = SurfaceView.ES;
    public static boolean premultimage = MMFRuntime.inst.texPremultiply;

    public enum FORMATS {
        RGBA8888,
        RGBA4444,
        RGBA5551,
        RGB888,
        RGB565,
        JPEG,
        PNG
    }

    private native void freeNative();

    protected native void allocNative(boolean z, boolean z2, int i);

    protected native void allocNative2(int i, int[] iArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8);

    protected native void allocNative4(CFile cFile, boolean z, int i);

    protected native void allocNative5(int i, byte[] bArr, boolean z, boolean z2, int i2, boolean z3, int i3);

    protected native void allocNative6(int i, Bitmap bitmap, boolean z, boolean z2, int i2, boolean z3, boolean z4, int i3);

    public native void createTexture(int i, int i2, boolean z);

    public native int createTextureOES(int i, int i2, boolean z);

    public native void createTextureRGB(int i, int i2, boolean z);

    public native void deuploadNative();

    public native void flipHorizontally();

    public native void flipVertically();

    public native boolean getFlipTexture();

    public native int getHandle();

    @Override // OpenGL.ITexture
    public native int getHeight();

    public native void getInfo(CImageInfo cImageInfo, int i, float f, float f2);

    public native CMask getMask(int i, int i2, double d, double d2);

    public native int getPixel(int i, int i2);

    public native int[] getRawPixels();

    public native boolean getResampling();

    @Override // OpenGL.ITexture
    public native int getWidth();

    public native int getXAP();

    public native int getXSpot();

    public native int getYAP();

    public native int getYSpot();

    public native int imageBegin();

    public native short imageFormat();

    public native void imageSetData(int[] iArr);

    public native int imageSize();

    public abstract void onDestroy();

    public native Bitmap readImageToBitmap();

    public native void screenAreaToTexture(int i, int i2, int i3, int i4, int i5, int i6);

    public native void setFlipTexture(boolean z);

    public native void setOpaqueMask(boolean z);

    public native void setPreMultiply(boolean z);

    public native void setRepeatMode(int i);

    public native void setResampling(boolean z);

    public native void setXAP(int i);

    public native void setXSpot(int i);

    public native void setYAP(int i);

    public native void setYSpot(int i);

    @Override // OpenGL.ITexture
    public native int texture();

    public native void updateTextureWithBitmap(Bitmap bitmap, boolean z);

    public native void updateTextureWithPixels(int[] iArr, int i, int i2);

    public CImage() {
        synchronized (this.mlock) {
            allocNative((MMFRuntime.inst.app.hdr2Options & 4096) != 0, premultimage, renderID);
            images.add(this);
        }
    }

    public CImage(int w, int h, FORMATS format, boolean antialiased) {
        synchronized (this.mlock) {
            allocNative(antialiased, premultimage, renderID);
            this.antialiased = antialiased;
            if (format == FORMATS.RGBA8888) {
                createTexture(w, h, antialiased);
            } else {
                createTextureRGB(w, h, antialiased);
            }
            images.add(this);
        }
    }

    public CImage(boolean antialiased) {
        synchronized (this.mlock) {
            allocNative(antialiased, premultimage, renderID);
            this.antialiased = antialiased;
            setResampling(this.antialiased);
            images.add(this);
        }
    }

    public CImage(int handle, Bitmap img, int xSpot, int ySpot, int xAP, int yAP, int useCount, int width, int height) {
        synchronized (this.mlock) {
            allocNative2(handle, getBitmapPixels(img), xSpot, ySpot, xAP, yAP, width, height, renderID);
            images.add(this);
        }
    }

    public CImage(String resource, boolean antialiased) throws Throwable {
        Bitmap img = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = false;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            img = BitmapFactory.decodeResource(MMFRuntime.inst.getResources(), MMFRuntime.inst.getResourceID(resource), options);
        } catch (Throwable e) {
            Log.v(TAG, "error in image is: " + e.getMessage());
        }
        if (img == null) {
            throw new RuntimeException("Bad image resource : " + resource);
        }
        synchronized (this.mlock) {
            try {
                try {
                    allocNative2(-1, getBitmapPixels(img), 0, 0, 0, 0, img.getWidth(), img.getHeight(), renderID);
                    this.antialiased = antialiased;
                    setResampling(this.antialiased);
                    images.add(this);
                    img.recycle();
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public CImage(InputStream input, boolean transparent, boolean first_pixel, int color_trans, int angle) throws Throwable {
        byte[] imageData;
        CImage cImage;
        Bitmap img;
        try {
            byte[] imageData2 = readFully(input, -1, true);
            imageData = imageData2;
        } catch (IOException e) {
            Log.v(TAG, "error reading inputstream for apo ...");
            imageData = null;
        }
        if (imageData == null) {
            throw new RuntimeException("No image data available");
        }
        try {
            BitmapFactory.Options optRead = new BitmapFactory.Options();
            optRead.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(imageData, 0, imageData.length, optRead);
            try {
                if (optRead.outWidth <= 0 || optRead.outHeight <= 0) {
                    throw new RuntimeException("Bad image [byte array]");
                }
                int scale = optRead.outWidth + optRead.outHeight > 3200 ? 1 * 2 : 1;
                optRead.inJustDecodeBounds = false;
                optRead.inSampleSize = scale;
                optRead.inMutable = true;
                optRead.inPreferredConfig = Bitmap.Config.ARGB_8888;
                Bitmap img2 = rotateImage(BitmapFactory.decodeByteArray(imageData, 0, imageData.length, optRead), angle);
                if (img2 == null) {
                    throw new RuntimeException("Bad image [byte array]");
                }
                synchronized (this.mlock) {
                    try {
                        try {
                            Bitmap.Config c = img2.getConfig();
                            if (c != Bitmap.Config.ARGB_8888) {
                                try {
                                    allocNative2(-1, CServices.getBitmapPixels(img2), 0, 0, 0, 0, img2.getWidth(), img2.getHeight(), renderID);
                                    cImage = this;
                                    img = img2;
                                } catch (Throwable th) {
                                    th = th;
                                    throw th;
                                }
                            } else {
                                try {
                                    cImage = this;
                                    img = img2;
                                    cImage.allocNative6(-1, img, transparent, first_pixel, color_trans, true, premultimage, renderID);
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            images.add(cImage);
                            img.recycle();
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } catch (Throwable th5) {
            }
        } catch (Throwable th6) {
        }
        throw new RuntimeException("Bad Image while decoding");
    }

    public CImage(byte[] imageData, boolean transparent, boolean first_pixel, int color_trans, int angle) throws Throwable {
        Bitmap img;
        if (imageData == null) {
            throw new RuntimeException("No image data available");
        }
        try {
            BitmapFactory.Options optRead = new BitmapFactory.Options();
            optRead.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(imageData, 0, imageData.length, optRead);
            try {
                if (optRead.outWidth <= 0 || optRead.outHeight <= 0) {
                    throw new RuntimeException("Bad image [byte array]");
                }
                int scale = optRead.outWidth + optRead.outHeight > 3200 ? 1 * 2 : 1;
                optRead.inJustDecodeBounds = false;
                optRead.inSampleSize = scale;
                optRead.inMutable = true;
                optRead.inPreferredConfig = Bitmap.Config.ARGB_8888;
                Bitmap img2 = rotateImage(BitmapFactory.decodeByteArray(imageData, 0, imageData.length, optRead), angle);
                if (img2 == null) {
                    throw new RuntimeException("Bad image [byte array]");
                }
                synchronized (this.mlock) {
                    try {
                        try {
                            Bitmap.Config c = img2.getConfig();
                            if (c != Bitmap.Config.ARGB_8888) {
                                try {
                                    allocNative2(-1, CServices.getBitmapPixels(img2), 0, 0, 0, 0, img2.getWidth(), img2.getHeight(), renderID);
                                    img = img2;
                                } catch (Throwable th) {
                                    th = th;
                                    throw th;
                                }
                            } else {
                                img = img2;
                                allocNative6(-1, img, transparent, first_pixel, color_trans, true, premultimage, renderID);
                            }
                            images.add(this);
                            img.recycle();
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            } catch (Throwable th4) {
            }
        } catch (Throwable th5) {
        }
        throw new RuntimeException("Bad Image while decoding");
    }

    public Bitmap.Config getFormat() {
        int format = imageFormat();
        switch (format) {
            case 0:
                return Bitmap.Config.ARGB_8888;
            case 1:
                return Bitmap.Config.ARGB_4444;
            case 2:
            case 4:
                return Bitmap.Config.RGB_565;
            case 3:
                return Bitmap.Config.ALPHA_8;
            default:
                return Bitmap.Config.ARGB_8888;
        }
    }

    public synchronized void destroy() {
        if (this.ptr == 0) {
            return;
        }
        if (images != null) {
            onDestroy();
            deuploadNative();
            freeNative();
            images.remove(this);
            this.ptr = 0L;
        }
    }

    public boolean isEmpty() {
        return this.ptr == 0;
    }

    public void updateWith(WeakReference<Bitmap> bmp, boolean unpremultiply) {
        updateFromBitmap(bmp, unpremultiply);
    }

    private void updateFromBitmap(WeakReference<Bitmap> bmp, boolean unpremultiply) {
        if (bmp.get() == null) {
            return;
        }
        Bitmap img = bmp.get();
        updateTextureWithBitmap(img, unpremultiply);
    }

    public void imageSetData(WeakReference<Bitmap> bmp) {
        if (bmp.get() == null) {
            return;
        }
        Bitmap img = bmp.get();
        int[] pixels = new int[img.getWidth() * img.getHeight()];
        img.getPixels(pixels, 0, img.getWidth(), 0, 0, img.getWidth(), img.getHeight());
        imageSetData(pixels);
    }

    public int[] getBitmapPixels(Bitmap img) {
        if (img == null) {
            return null;
        }
        int[] pixels = new int[img.getWidth() * img.getHeight()];
        img.getPixels(pixels, 0, img.getWidth(), 0, 0, img.getWidth(), img.getHeight());
        return pixels;
    }

    private static byte[] readFully(InputStream is, int length, boolean readAll) throws IOException {
        int bytesToRead;
        byte[] output = new byte[0];
        if (length == -1) {
            length = Integer.MAX_VALUE;
        }
        int pos = 0;
        while (pos < length) {
            if (pos >= output.length) {
                bytesToRead = Math.min(length - pos, output.length + 1024);
                if (output.length < pos + bytesToRead) {
                    output = Arrays.copyOf(output, pos + bytesToRead);
                }
            } else {
                int bytesToRead2 = output.length;
                bytesToRead = bytesToRead2 - pos;
            }
            int cc = is.read(output, pos, bytesToRead);
            if (cc < 0) {
                if (readAll && length != Integer.MAX_VALUE) {
                    throw new EOFException("Detect premature EOF");
                }
                if (output.length != pos) {
                    return Arrays.copyOf(output, pos);
                }
                return output;
            }
            pos += cc;
        }
        return output;
    }

    public static Bitmap rotateImage(Bitmap source, int angle) {
        Matrix matrix = new Matrix();
        if (angle != 0) {
            matrix.postRotate(angle);
            return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
        }
        return source;
    }

    public static Bitmap rotateScaleImage(Bitmap source, int angle, float scale) {
        Matrix matrix = new Matrix();
        matrix.postScale(1.0f / scale, 1.0f / scale);
        if (angle != 0) {
            matrix.postRotate(angle);
        }
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
    }
}
