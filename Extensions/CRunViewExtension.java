package Extensions;

import RunLoop.CCreateObjectInfo;
import Runtime.ControlView;
import Runtime.MMFRuntime;
import Services.CBinaryFile;
import Services.CFontInfo;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes13.dex */
public abstract class CRunViewExtension extends CRunExtension {
    int index;
    CFontInfo vfont;
    View view;

    public abstract void createRunView(CBinaryFile cBinaryFile, CCreateObjectInfo cCreateObjectInfo, int i);

    public void setView(View view) {
        ControlView controls = this.ho.hoAdRunHeader.rhApp.controlView;
        if (view != null) {
            this.view = view;
            if (this.ho.hoImgHeight != -1) {
                view.setLayoutParams(new ControlView.LayoutParams(this.ho.hoImgWidth, this.ho.hoImgHeight, this.ho.hoX - this.rh.rhWindowX, this.ho.hoY - this.rh.rhWindowY));
            }
            controls.addView(view);
            this.index = controls.indexOfChild(view);
            return;
        }
        if (this.view == null) {
            return;
        }
        View toRemove = this.view;
        this.view = null;
        controls.removeView(toRemove);
    }

    public void updateFont(final TextView view, CFontInfo font) {
        if ((this.rh.rhApp.hdr2Options & 524288) != 0) {
            return;
        }
        final Typeface typeface = font.createFont();
        final int size = (int) (font.lfHeight * ((float) Math.sqrt(MMFRuntime.inst.scaleX * MMFRuntime.inst.scaleY)));
        view.post(new Runnable() { // from class: Extensions.CRunViewExtension.1
            @Override // java.lang.Runnable
            public void run() {
                view.setTypeface(typeface);
                view.setTextSize(0, size);
                view.setText(view.getText(), TextView.BufferType.SPANNABLE);
                view.invalidate();
            }
        });
        this.vfont = new CFontInfo();
        this.vfont.copy(font);
    }

    public void updateFont(CFontInfo font) {
        updateFont((TextView) this.view, font);
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        createRunView(file, cob, version);
        return false;
    }

    @Override // Extensions.CRunExtension
    public int handleRunObject() {
        updateLayout();
        return 0;
    }

    @Override // Extensions.CRunExtension
    public void continueRunObject() {
        updateLayout();
    }

    public void updateLayout() {
        if (this.view == null) {
            return;
        }
        int x = this.ho.hoX;
        int y = this.ho.hoY;
        int x2 = x - this.rh.rhWindowX;
        int y2 = y - this.rh.rhWindowY;
        int width = this.ho.hoImgWidth;
        int height = this.ho.hoImgHeight;
        ControlView.LayoutParams layoutParams = (ControlView.LayoutParams) this.view.getLayoutParams();
        if (layoutParams.x == x2 && layoutParams.y == y2 && layoutParams.width == width && layoutParams.height == height) {
            return;
        }
        layoutParams.x = x2;
        layoutParams.y = y2;
        layoutParams.width = width;
        layoutParams.height = height;
        this.view.setLayoutParams(layoutParams);
        if (this.vfont != null && (this.view instanceof TextView)) {
            updateFont(this.vfont);
        }
        this.view.requestLayout();
    }

    public void setViewWidth(int width) {
        this.ho.hoImgWidth = width;
        updateLayout();
    }

    public void setViewHeight(int height) {
        this.ho.hoImgHeight = height;
        updateLayout();
    }

    public void setViewSize(int width, int height) {
        this.ho.hoImgWidth = width;
        this.ho.hoImgHeight = height;
        updateLayout();
    }

    public void setViewX(int x) {
        this.ho.hoX = x;
        updateLayout();
    }

    public void setViewY(int y) {
        this.ho.hoY = y;
        updateLayout();
    }

    public void setViewPosition(int x, int y) {
        this.ho.hoX = x;
        this.ho.hoY = y;
        updateLayout();
    }

    @Override // Extensions.CRunExtension
    public void destroyRunObject(boolean bFast) {
        setView(null);
    }

    protected boolean switchFocus(View vi) {
        View v = vi.focusSearch(66);
        if (v == null) {
            return false;
        }
        boolean ret = v.requestFocus();
        return ret;
    }

    protected boolean switchFocus() {
        View vi = MMFRuntime.inst.getCurrentFocus();
        if (vi == null) {
            return false;
        }
        View v = vi.focusSearch(66);
        if (v != null) {
            boolean ret = v.requestFocus();
            return ret;
        }
        boolean ret2 = this.ho.hoAdRunHeader.rhApp.controlView.requestFocus();
        return ret2;
    }

    protected boolean focusNext() {
        int idx = this.index + 1;
        View v = this.ho.hoAdRunHeader.rhApp.controlView.getChildAt(idx >= this.ho.hoAdRunHeader.rhApp.controlView.getChildCount() ? 0 : idx);
        if (v == null) {
            return false;
        }
        boolean bFocus = v.requestFocus();
        return bFocus;
    }

    protected boolean focusRoot() {
        View v = this.ho.hoAdRunHeader.rhApp.controlView;
        if (v == null) {
            return false;
        }
        boolean bFocus = v.requestFocus();
        return bFocus;
    }
}
