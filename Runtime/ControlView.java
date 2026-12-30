package Runtime;

import Application.CRunApp;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;

/* JADX INFO: loaded from: classes7.dex */
public class ControlView extends ViewGroup implements View.OnFocusChangeListener, View.OnKeyListener {
    CRunApp app;

    public ControlView(CRunApp app) {
        super(MMFRuntime.inst);
        this.app = app;
        setClipChildren(true);
        setClipToPadding(true);
        setBackgroundColor(0);
        setDescendantFocusability(262144);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        float scaleX = MMFRuntime.inst.scaleX;
        float scaleY = MMFRuntime.inst.scaleY;
        int count = getChildCount();
        int maxHeight = getSuggestedMinimumHeight();
        int maxWidth = getSuggestedMinimumWidth();
        for (int i = 0; i < count; i++) {
            View child = getChildAt(i);
            if (child.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) child.getLayoutParams();
                int drawWidth = Math.round(layoutParams.width * scaleX);
                int drawHeight = Math.round(layoutParams.height * scaleY);
                child.measure(View.MeasureSpec.makeMeasureSpec(drawWidth, BasicMeasure.EXACTLY), View.MeasureSpec.makeMeasureSpec(drawHeight, BasicMeasure.EXACTLY));
                int drawX = (int) (layoutParams.x * scaleX);
                int drawY = (int) (layoutParams.y * scaleY);
                if (drawX + drawWidth > maxWidth) {
                    maxWidth = drawX + drawWidth;
                }
                if (drawY + drawHeight > maxHeight) {
                    maxHeight = drawY + drawHeight;
                }
            }
        }
        setMeasuredDimension(resolveSize((int) (this.app.gaCxWin * MMFRuntime.inst.scaleX), widthMeasureSpec), resolveSize((int) (this.app.gaCyWin * MMFRuntime.inst.scaleY), heightMeasureSpec));
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2, 0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        float scaleX = MMFRuntime.inst.scaleX;
        float scaleY = MMFRuntime.inst.scaleY;
        int count = getChildCount();
        for (int i = 0; i < count; i++) {
            View child = getChildAt(i);
            if (child != null && child.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) child.getLayoutParams();
                int drawX = (int) (layoutParams.x * scaleX);
                int drawY = (int) (layoutParams.y * scaleY);
                int drawWidth = child.getMeasuredWidth();
                int drawHeight = child.getMeasuredHeight();
                child.layout(drawX, drawY, drawX + drawWidth, drawY + drawHeight);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams p) {
        return p instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) {
        return new LayoutParams(p);
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View v, boolean hasFocus) {
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View v, int keyCode, KeyEvent event) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchWindowVisibilityChanged(int visibility) {
        super.dispatchWindowVisibilityChanged(visibility);
        int count = getChildCount();
        for (int i = 0; i < count; i++) {
            View child = getChildAt(i);
            if (child != null) {
                child.dispatchWindowVisibilityChanged(visibility);
            }
        }
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {
        public int x;
        public int y;

        public LayoutParams(int width, int height, int x, int y) {
            super(width, height);
            this.x = x;
            this.y = y;
        }

        public LayoutParams(ViewGroup.LayoutParams source) {
            super(source);
        }
    }
}
