package OpenGL;

import Application.CRunApp;
import Banks.CImage;
import Runtime.Log;
import Runtime.MMFRuntime;
import Runtime.SurfaceView;
import Services.CFontInfo;
import Services.CRect;
import Services.CServices;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes13.dex */
public class CTextSurface {
    public int Imgheight;
    public int Imgwidth;
    final CRunApp app;
    int drawOffset;
    int effect;
    int effectParam;
    public int height;
    int prevColor;
    short prevFlags;
    final CFontInfo prevFont;
    String prevText;
    private SpannableStringBuilder spannable;
    public Bitmap textBitmap;
    public Canvas textCanvas;
    CTextTexture textTexture;
    public float txtAngle;
    public int txtEffectShader;
    public float txtScaleX;
    public float txtScaleY;
    public int txtShadowColor;
    public boolean txtShadowEnabled;
    public float txtShadowRadius;
    public float txtShadowdX;
    public float txtShadowdY;
    public int txtSpotX;
    public int txtSpotY;
    public int width;
    private final boolean unpremultiply = true;
    public final int density = (int) CServices.deviceDensity();
    public final TextPaint textPaint = new TextPaint();

    class CTextTexture extends CImage {
        public CTextTexture() {
            if (CTextSurface.this.textBitmap != null) {
                allocNative((MMFRuntime.inst.app.hdr2Options & 4096) != 0, premultimage, SurfaceView.ES);
                this.antialiased = (MMFRuntime.inst.app.hdr2Options & 4096) != 0;
                updateTextureWithBitmap(CTextSurface.this.textBitmap, true);
            }
        }

        @Override // Banks.CImage
        public void onDestroy() {
            CTextSurface.this.textTexture = null;
        }
    }

    private void createTextBitmap(int bmpWidth, int bmpHeight) {
        recycle();
        if (CServices.checkFitsInMemoryAndCollect(((long) bmpWidth) * ((long) bmpHeight) * ((long) this.density))) {
            this.textBitmap = Bitmap.createBitmap(bmpWidth, bmpHeight, Bitmap.Config.ARGB_8888);
            this.textBitmap.eraseColor(0);
            if (this.textCanvas == null) {
                this.textCanvas = new Canvas();
            }
        }
    }

    public CTextSurface(CRunApp app, int width, int height) {
        this.app = app;
        this.width = width;
        this.Imgwidth = width;
        this.height = height;
        this.Imgheight = height;
        createTextBitmap(width, height);
        this.prevText = "";
        this.prevFlags = (short) 0;
        this.prevFont = new CFontInfo();
        this.prevColor = 0;
        this.drawOffset = 0;
        this.txtAngle = 0.0f;
        this.txtScaleX = 1.0f;
        this.txtScaleY = 1.0f;
        this.txtSpotX = 0;
        this.txtSpotY = 0;
        this.txtShadowEnabled = false;
        this.txtShadowRadius = 0.0f;
        this.txtShadowdX = 0.0f;
        this.txtShadowdY = 0.0f;
        this.txtShadowColor = 0;
        this.txtEffectShader = -1;
    }

    public void resize(int width, int height, boolean backingOnly) {
        if (!backingOnly) {
            this.width = width;
            this.height = height;
        }
        if (this.textBitmap != null && this.textBitmap.getWidth() >= width && this.textBitmap.getHeight() >= height) {
            return;
        }
        this.Imgwidth = Math.min(width, SurfaceView.maxSize);
        this.Imgheight = Math.min(height, SurfaceView.maxSize);
        try {
            createTextBitmap(this.Imgwidth, this.Imgheight);
        } catch (OutOfMemoryError e) {
            Log.Log("Text too big to create ...");
            this.textCanvas = null;
            this.textBitmap = null;
        }
    }

    public void measureText(String s, short flags, CFontInfo font, CRect rect, int newWidth) {
        int lWidth;
        if (this.textPaint == null) {
            return;
        }
        String s2 = s.replaceAll("\\r", "");
        this.textPaint.setAntiAlias(true);
        if (!font.equals(this.prevFont)) {
            this.textPaint.setTypeface(font.createFont());
        }
        this.textPaint.setTextSize(font.lfHeight);
        this.textPaint.setUnderlineText(font.lfUnderline != 0);
        if (newWidth == 0) {
            int lWidth2 = this.width;
            lWidth = lWidth2;
        } else if (newWidth != -1) {
            lWidth = newWidth;
        } else {
            int lWidth3 = (int) this.textPaint.measureText(s2);
            lWidth = lWidth3;
        }
        Layout.Alignment alignment = CServices.textAlignment(flags, CServices.containsRtlChars(s2));
        StaticLayout layout = CServices.FSStaticLayout(s2, this.textPaint, lWidth, alignment, 1.0f, 0.0f, false);
        int height = layout.getHeight();
        int nCount = layout.getLineCount();
        for (int i = 0; i < nCount; i++) {
            if (layout.getLineBottom(i) - layout.getLineTop(i) > height / nCount) {
                height = (layout.getLineBottom(i) - layout.getLineTop(i)) * nCount;
            }
        }
        int i2 = rect.top;
        if (i2 + height <= rect.bottom) {
            height = rect.bottom - rect.top;
        }
        rect.bottom = rect.top + height;
        rect.right = rect.left + lWidth;
    }

    public void setDimension(int w, int h) {
        if (w > this.Imgwidth || h > this.Imgheight) {
            resize(w, h, false);
            return;
        }
        this.width = w;
        this.Imgwidth = w;
        this.height = h;
        this.Imgheight = h;
    }

    public boolean setText(String s, short flags, int color, CFontInfo font, boolean dynamic) {
        if (s.equals(this.prevText) && color == this.prevColor && flags == this.prevFlags && font.equals(this.prevFont)) {
            return false;
        }
        if (this.textBitmap == null) {
            createTextBitmap(this.Imgwidth, this.Imgheight);
            if (this.textBitmap == null) {
                return false;
            }
        }
        this.prevFont.copy(font);
        this.prevFont.createFont();
        this.prevText = s;
        this.prevColor = color;
        this.prevFlags = flags;
        String s2 = s.replaceAll("\\r", "");
        this.textBitmap.eraseColor(16777215 & color);
        CRect rect = new CRect();
        rect.left = 0;
        rect.right = Math.max(this.Imgwidth, this.width);
        rect.top = 0;
        rect.bottom = Math.max(this.Imgheight, this.height);
        manualDrawText(s2, flags, rect, color, font, dynamic);
        updateTexture();
        return true;
    }

    public void manualDrawText(String s, short flags, CRect rect, int color, CFontInfo font, boolean dynamic) {
        int rectWidth;
        if (this.textBitmap == null) {
            createTextBitmap(this.Imgwidth, this.Imgheight);
            if (this.textBitmap == null) {
                return;
            }
        }
        if (this.textCanvas == null) {
            this.textCanvas = new Canvas();
        }
        String s2 = s.replaceAll("\\r", "");
        int rectWidth2 = rect.right - rect.left;
        int rectHeight = rect.bottom - rect.top;
        Layout.Alignment alignment = CServices.textAlignment(flags, CServices.containsRtlChars(s2));
        this.textPaint.setAntiAlias((MMFRuntime.inst.app.hdr2Options & 4096) != 0);
        this.textPaint.setColor(color | ViewCompat.MEASURED_STATE_MASK);
        this.textPaint.setStyle(Paint.Style.FILL);
        if (!font.equals(this.prevFont) || this.prevFont.font == null || this.prevFont.font != this.textPaint.getTypeface()) {
            this.prevFont.copy(font);
            this.prevFont.createFont();
        }
        this.textPaint.setTypeface(this.prevFont.font);
        this.textPaint.setTextSize(font.lfHeight);
        if (this.txtShadowEnabled) {
            this.textPaint.setShadowLayer(this.txtShadowRadius, this.txtShadowdX, this.txtShadowdY, this.txtShadowColor);
        }
        this.textPaint.setUnderlineText(font.lfUnderline != 0);
        this.textPaint.setFilterBitmap(true);
        this.textPaint.setLinearText(true);
        this.textPaint.setSubpixelText(true);
        this.textPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        if (dynamic && (CServices.DT_SINGLELINE & flags) != 0) {
            int rectWidth3 = Math.round(this.textPaint.measureText(s2));
            rectWidth = rectWidth3;
        } else {
            rectWidth = rectWidth2;
        }
        StaticLayout layout = CServices.FSStaticLayout(s2, this.textPaint, rectWidth, alignment, 1.0f, 0.0f, false);
        Paint.FontMetrics fm = this.textPaint.getFontMetrics();
        int paintOffset = Math.min((int) Math.ceil((((double) fm.descent) / 2.0d) - 1.0d), 0);
        int height = layout.getHeight();
        int nCount = layout.getLineCount();
        for (int i = 0; i < nCount; i++) {
            if (layout.getLineBottom(i) - layout.getLineTop(i) > height / nCount) {
                height = (layout.getLineBottom(i) - layout.getLineTop(i)) * nCount;
            }
        }
        if (dynamic && (CServices.DT_BOTTOM & flags) == 0 && (CServices.DT_VCENTER & flags) == 0) {
            height = layout.getHeight();
            this.width = rectWidth;
        }
        if (!dynamic || (this.Imgheight >= height && this.Imgwidth >= layout.getWidth())) {
            this.textCanvas.setBitmap(this.textBitmap);
            this.textCanvas.save();
            this.drawOffset = 0;
            if ((CServices.DT_BOTTOM & flags) != 0) {
                this.textCanvas.translate(rect.left, rect.bottom - (height - paintOffset));
            } else if ((CServices.DT_VCENTER & flags) != 0) {
                this.textCanvas.translate(rect.left, (rect.top + (rectHeight >> 1)) - ((height >> 1) - (paintOffset >> 1)));
            } else {
                this.textCanvas.translate(rect.left, rect.top - paintOffset);
            }
            this.textCanvas.clipRect(0, 0, this.Imgwidth, this.Imgheight);
            layout.draw(this.textCanvas);
            this.textCanvas.restore();
        } else {
            resize(rectWidth, layout.getHeight(), true);
            if (this.textBitmap != null) {
                this.textCanvas.setBitmap(this.textBitmap);
                layout.draw(this.textCanvas);
                if ((CServices.DT_BOTTOM & flags) != 0) {
                    this.drawOffset = (-paintOffset) - (layout.getHeight() - rectHeight);
                } else if ((CServices.DT_VCENTER & flags) != 0) {
                    this.drawOffset = (-paintOffset) - ((layout.getHeight() - rectHeight) / 2);
                } else {
                    this.drawOffset = -paintOffset;
                }
            } else {
                return;
            }
        }
        this.textCanvas.setBitmap(null);
    }

    public void manualDrawTextEllipsis(String s, short flags, CRect rect, int color, CFontInfo font, boolean dynamic, int ellipsis_mode) {
        int gravity;
        int gravity2;
        if (this.textCanvas == null) {
            this.textCanvas = new Canvas();
        }
        int rectWidth = rect.right - rect.left;
        int rectHeight = rect.bottom - rect.top;
        CServices.textAlignment(flags, CServices.containsRtlChars(s));
        TextView view = new TextView(MMFRuntime.inst);
        int widthSpec = View.MeasureSpec.makeMeasureSpec(rectWidth, BasicMeasure.EXACTLY);
        int heightSpec = View.MeasureSpec.makeMeasureSpec(rectHeight, BasicMeasure.EXACTLY);
        view.measure(widthSpec, heightSpec);
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        view.setBackgroundColor(0);
        view.setTextColor(color | ViewCompat.MEASURED_STATE_MASK);
        view.setTypeface(font.createFont());
        view.setTextSize(0, font.lfHeight);
        if (ellipsis_mode == 0) {
            view.setEllipsize(TextUtils.TruncateAt.START);
        } else if (ellipsis_mode == 1) {
            view.setEllipsize(TextUtils.TruncateAt.END);
        } else if (ellipsis_mode == 2) {
            view.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        }
        if ((CServices.DT_CENTER & flags) != 0) {
            gravity = 0 | 1;
        } else if (!CServices.containsRtlChars(s)) {
            if ((CServices.DT_RIGHT & flags) != 0) {
                gravity = 0 | GravityCompat.END;
            } else {
                gravity = 0 | GravityCompat.START;
            }
        } else if ((CServices.DT_RIGHT & flags) != 0) {
            gravity = 0 | GravityCompat.START;
        } else {
            gravity = 0 | GravityCompat.END;
        }
        if ((CServices.DT_BOTTOM & flags) != 0) {
            gravity2 = gravity | 80;
        } else if ((CServices.DT_VCENTER & flags) != 0) {
            gravity2 = gravity | 16;
        } else {
            gravity2 = gravity | 48;
        }
        view.setGravity(gravity2);
        view.setTextAlignment(1);
        if ((CServices.DT_SINGLELINE & flags) == 0) {
            view.setSingleLine(false);
        } else {
            view.setMaxLines(1);
        }
        view.setText(s);
        this.textCanvas.setBitmap(this.textBitmap);
        this.textCanvas.save();
        int left = rect.left;
        if ((CServices.DT_BOTTOM & flags) != 0) {
            this.textCanvas.translate(left, rect.bottom - view.getHeight());
        } else if ((flags & CServices.DT_VCENTER) != 0) {
            this.textCanvas.translate(left, (rect.top + (rectHeight >> 1)) - (view.getHeight() >> 1));
        } else {
            this.textCanvas.translate(left, rect.top);
        }
        this.textCanvas.clipRect(0, 0, this.Imgwidth, this.Imgheight);
        view.draw(this.textCanvas);
        this.textCanvas.restore();
        this.textCanvas.setBitmap(null);
    }

    public void updateTexture() {
        if (this.textTexture != null && !this.textTexture.isEmpty()) {
            this.textTexture.updateWith(new WeakReference<>(this.textBitmap), true);
        } else {
            this.textTexture = new CTextTexture();
        }
        if (this.textTexture != null) {
            this.textTexture.setXSpot(this.txtSpotX);
            this.textTexture.setYSpot(this.txtSpotY);
        }
    }

    public void manualClear(int color) {
        if (this.textBitmap != null) {
            this.textBitmap.eraseColor(16777215 & color);
        }
    }

    public void draw(int x, int y, int effectShader, int effect, int effectParam) {
        int bHotSpot;
        if (this.textTexture == null || this.textTexture.isEmpty()) {
            updateTexture();
        }
        if (this.textTexture.getXSpot() == 0 && this.textTexture.getYSpot() == 0) {
            bHotSpot = 0;
        } else {
            bHotSpot = 1;
        }
        GLRenderer.inst.renderScaledRotatedImage2(this.textTexture, (MMFRuntime.inst.app.hdr2Options & 4096) != 0, this.txtAngle, this.txtScaleX, this.txtScaleY, bHotSpot, x + this.txtSpotX, this.txtSpotY + this.drawOffset + y, effectShader, effect, effectParam);
    }

    public void recycle() {
        if (this.textCanvas != null) {
            this.textCanvas.setBitmap(null);
            this.textCanvas = null;
        }
        if (this.textBitmap != null && !this.textBitmap.isRecycled()) {
            this.textBitmap.recycle();
            this.textBitmap = null;
        }
        if (this.textTexture != null) {
            this.textTexture.destroy();
        }
        this.textTexture = null;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public void setAngle(int angle) {
        this.txtAngle = angle % 360;
    }

    public void setScaleX(int scalex) {
        this.txtScaleX = scalex / 100.0f;
    }

    public void setScaleY(int scaley) {
        this.txtScaleY = scaley / 100.0f;
    }

    public void setHotSpot(int spotX, int spotY) {
        this.txtSpotX = spotX;
        this.txtSpotY = spotY;
        if (this.textTexture != null) {
            this.textTexture.setXSpot(this.txtSpotX);
            this.textTexture.setYSpot(this.txtSpotY);
        }
    }

    public void enableShadow(boolean bShadow) {
        this.txtShadowEnabled = bShadow;
    }

    public void setShadowValues(float radius, float dx, float dy, int color) {
        this.txtShadowRadius = radius;
        this.txtShadowdX = dx;
        this.txtShadowdY = dy;
        this.txtShadowColor = (-16777216) | color;
    }
}
