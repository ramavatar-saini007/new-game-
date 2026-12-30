package Transitions;

import Services.CFile;
import Services.CRect;
import Services.CServices;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CTrans {
    public static final int BOTTOM_LEFT = 2;
    public static final int BOTTOM_RIGHT = 3;
    public static final int BOTTOM_TOP = 3;
    public static final int CENTER = 4;
    public static final int CENTER_LEFTRIGHT = 0;
    public static final int CENTER_TOPBOTTOM = 2;
    public static final int DIR_HORZ = 0;
    public static final int DIR_VERT = 1;
    public static final int LEFTRIGHT_CENTER = 1;
    public static final int LEFT_RIGHT = 0;
    public static final int RIGHT_LEFT = 1;
    public static final int TOPBOTTOM_CENTER = 3;
    public static final int TOP_BOTTOM = 2;
    public static final int TOP_LEFT = 0;
    public static final int TOP_RIGHT = 1;
    public static final int TRFLAG_FADEIN = 1;
    public static final int TRFLAG_FADEOUT = 2;
    public Bitmap dest;
    public Canvas g2Dest;
    public long m_currentTime;
    public int m_duration;
    public long m_endTime;
    public long m_initTime;
    public boolean m_overflow;
    public boolean m_running;
    public boolean m_starting;
    public Paint p2Dest;
    public Bitmap source1;
    public Bitmap source2;

    public abstract void end();

    public abstract void init(CTransitionData cTransitionData, CFile cFile, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3);

    public abstract CRect[] stepDraw(int i);

    public void start(CTransitionData data, Bitmap display, Bitmap debut, Bitmap fin) {
        this.dest = display;
        this.g2Dest = new Canvas(this.dest);
        this.p2Dest = new Paint();
        this.source1 = debut;
        this.source2 = fin;
        this.m_initTime = System.currentTimeMillis();
        this.m_duration = data.transDuration;
        if (this.m_duration == 0) {
            this.m_duration = 1;
        }
        this.m_currentTime = this.m_initTime;
        this.m_endTime = this.m_initTime + ((long) this.m_duration);
        this.m_running = true;
        this.m_starting = true;
    }

    public void finish() {
    }

    public boolean isCompleted() {
        return !this.m_running || System.currentTimeMillis() >= this.m_endTime;
    }

    public int getDeltaTime() {
        this.m_currentTime = System.currentTimeMillis();
        if (this.m_currentTime > this.m_endTime) {
            this.m_currentTime = this.m_endTime;
        }
        return (int) (this.m_currentTime - this.m_initTime);
    }

    public int getTimePos() {
        return (int) (this.m_currentTime - this.m_initTime);
    }

    public void setTimePos(int msTimePos) {
        this.m_initTime = this.m_currentTime - ((long) msTimePos);
        this.m_endTime = this.m_initTime + ((long) this.m_duration);
    }

    public void blit(Bitmap source) {
        this.g2Dest.drawBitmap(source, 0.0f, 0.0f, this.p2Dest);
    }

    public void blit(Bitmap source, int xDest, int yDest, int xSrce, int ySrce, int width, int height) {
        if (width > 0 && height > 0) {
            CServices.drawRegion(this.g2Dest, this.p2Dest, source, xSrce, ySrce, width, height, xDest, yDest);
        }
    }

    public void stretch(Bitmap source, int xDest, int yDest, int wDest, int hDest, int xSrce, int ySrce, int wSrce, int hSrce) {
        if (wDest > 0 && hDest > 0 && wSrce > 0 && hSrce > 0) {
            CServices.drawRegion(this.g2Dest, this.p2Dest, source, xSrce, ySrce, wDest, hDest, xDest, yDest);
        }
    }
}
