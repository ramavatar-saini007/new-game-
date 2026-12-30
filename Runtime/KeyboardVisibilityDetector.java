package Runtime;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes7.dex */
public class KeyboardVisibilityDetector {
    private Activity activity;
    private ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    private final InputMethodManager imm;
    private final KeyboardVisibilityListener listener;
    private final View rootView;
    private boolean isKeyboardVisible = false;
    private boolean lastState = false;
    private int keypadHeight = -1;

    public interface KeyboardVisibilityListener {
        void onVisibilityChanged(boolean z, int i);
    }

    public KeyboardVisibilityDetector(Activity activity, KeyboardVisibilityListener listener) {
        this.activity = activity;
        this.rootView = activity.getWindow().getDecorView().getRootView();
        this.listener = listener;
        this.imm = (InputMethodManager) activity.getSystemService("input_method");
        attachListener();
    }

    private void attachListener() {
        if (Build.VERSION.SDK_INT >= 30) {
            this.rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: Runtime.KeyboardVisibilityDetector$$ExternalSyntheticLambda0
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    return this.f$0.m23lambda$attachListener$0$RuntimeKeyboardVisibilityDetector(view, windowInsets);
                }
            });
        } else {
            this.globalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: Runtime.KeyboardVisibilityDetector$$ExternalSyntheticLambda1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    this.f$0.m24lambda$attachListener$1$RuntimeKeyboardVisibilityDetector();
                }
            };
            this.rootView.getViewTreeObserver().addOnGlobalLayoutListener(this.globalLayoutListener);
        }
    }

    /* JADX INFO: renamed from: lambda$attachListener$0$Runtime-KeyboardVisibilityDetector, reason: not valid java name */
    /* synthetic */ WindowInsets m23lambda$attachListener$0$RuntimeKeyboardVisibilityDetector(View v, WindowInsets insets) {
        boolean visible = insets.isVisible(WindowInsets.Type.ime());
        Insets imeInsets = insets.getInsets(WindowInsets.Type.ime());
        if (visible != this.isKeyboardVisible) {
            this.isKeyboardVisible = visible;
            this.keypadHeight = imeInsets.bottom;
            this.listener.onVisibilityChanged(visible, this.keypadHeight);
        }
        return v.onApplyWindowInsets(insets);
    }

    /* JADX INFO: renamed from: lambda$attachListener$1$Runtime-KeyboardVisibilityDetector, reason: not valid java name */
    /* synthetic */ void m24lambda$attachListener$1$RuntimeKeyboardVisibilityDetector() {
        Rect r = new Rect();
        this.rootView.getWindowVisibleDisplayFrame(r);
        int visibleHeight = r.bottom;
        if (visibleHeight == 0) {
            Log.Log("Skipping unreliable layout callback");
            return;
        }
        int screenHeight = this.rootView.getHeight();
        int keypadHeight = screenHeight - visibleHeight;
        if (keypadHeight <= 0) {
            return;
        }
        boolean visible = ((double) keypadHeight) > ((double) screenHeight) * 0.15d;
        if (visible != this.isKeyboardVisible) {
            this.isKeyboardVisible = visible;
            this.listener.onVisibilityChanged(visible, keypadHeight);
        }
    }

    public void detach() {
        if (this.globalLayoutListener != null) {
            this.rootView.getViewTreeObserver().removeOnGlobalLayoutListener(this.globalLayoutListener);
            this.globalLayoutListener = null;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            this.rootView.setOnApplyWindowInsetsListener(null);
        }
    }

    public boolean isExternalKeyboardConnected(Activity activity) {
        Configuration config = activity.getResources().getConfiguration();
        return config.keyboard == 2 && config.hardKeyboardHidden == 1;
    }

    public int getKeypadHeight() {
        return this.keypadHeight;
    }

    public void displayKeyboard(View view, boolean bShow) {
        if (this.imm == null) {
            return;
        }
        MMFRuntime runtime = (MMFRuntime) this.activity;
        View focusView = view != null ? view : this.activity.getCurrentFocus();
        IMMResult result = new IMMResult();
        if (!bShow) {
            this.lastState = false;
            if (focusView != null) {
                this.imm.hideSoftInputFromWindow(focusView.getWindowToken(), 0, result);
                return;
            }
            return;
        }
        this.lastState = true;
        if (focusView == null) {
            this.imm.toggleSoftInputFromWindow(runtime.mainView.getWindowToken(), 2, 0);
        } else {
            this.imm.showSoftInput(focusView, 0, result);
        }
    }

    public class IMMResult extends ResultReceiver {
        public IMMResult() {
            super(null);
        }

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int r, Bundle data) {
            Log.Log("Received result is: " + r);
            switch (r) {
                case 0:
                case 2:
                    KeyboardVisibilityDetector.this.isKeyboardVisible = true;
                    KeyboardVisibilityDetector.this.listener.onVisibilityChanged(KeyboardVisibilityDetector.this.isKeyboardVisible, KeyboardVisibilityDetector.this.keypadHeight);
                    break;
                case 1:
                case 3:
                    KeyboardVisibilityDetector.this.isKeyboardVisible = false;
                    KeyboardVisibilityDetector.this.listener.onVisibilityChanged(KeyboardVisibilityDetector.this.isKeyboardVisible, -1);
                    break;
                default:
                    Log.Log("Unknown keyboard result code: " + r);
                    break;
            }
        }
    }
}
