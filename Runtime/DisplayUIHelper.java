package Runtime;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class DisplayUIHelper {
    public static final short ACTION_BAR = 1;
    public static final int CUTOUT_ALWAYS = 3;
    public static final int CUTOUT_DEFAULT = 0;
    public static final int CUTOUT_NEVER = 2;
    public static final int CUTOUT_SHORT_EDGES = 1;
    private static final String K_CUTOUT = "ui_cutout_short_edges";
    private static final String K_E2E = "ui_edge_to_edge";
    private static final String K_NAV = "ui_nav_hidden";
    private static final String K_STATUS = "ui_status_hidden";
    private static final String K_TOOLBAR = "ui_toolbar_visible";
    public static final short NAVIGATION_BAR = 2;
    public static final int PAD_NAV_ONLY = 2;
    public static final int PAD_NAV_PLUS_CUTOUT_IGNORE_STATUS = 0;
    public static final int PAD_NONE = 4;
    public static final int PAD_STATUS_ONLY = 3;
    public static final int PAD_SYSTEM_BARS = 1;
    public static final short STATUS_BAR = 4;
    public String HomeActionBar;
    public String IconActionBar;
    private int actionBarHeight;
    private final WeakReference<AppCompatActivity> activityRef;
    private int baseToolbarHeight;
    public RelativeLayout container;
    private int cutoutShortEdges;
    private boolean isActionBarVisible;
    private boolean isFullScreen;
    private boolean isNavigationBarVisible;
    private boolean isStatusBarVisible;
    public ViewGroup mainView;
    private int paddingPolicy;
    public RelativeLayout root;
    public CharSequence titleBar;
    public Toolbar toolbar;
    private int colorActionBar = ViewCompat.MEASURED_STATE_MASK;
    private int colorActionText = -1;
    private int colorStatusBar = ViewCompat.MEASURED_STATE_MASK;
    private boolean isEdgeToEdge = false;
    private boolean forceUiInProgress = false;
    public String LogoActionBar = "drawable.ic_launcher";

    public DisplayUIHelper(AppCompatActivity activity) {
        this.isFullScreen = false;
        this.activityRef = new WeakReference<>(activity);
        this.isFullScreen = false;
        ((Window) Objects.requireNonNull(getWindow())).setStatusBarColor(this.colorStatusBar);
    }

    public View build(AppCompatActivity activity, ViewGroup mainViewInstance) {
        this.mainView = mainViewInstance;
        this.root = new RelativeLayout(activity);
        this.root.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        WindowCompat.setDecorFitsSystemWindows(activity.getWindow(), false);
        this.toolbar = new Toolbar(activity);
        this.toolbar.setId(View.generateViewId());
        this.actionBarHeight = 0;
        TypedValue tv = new TypedValue();
        if (activity.getTheme().resolveAttribute(R.attr.actionBarSize, tv, true)) {
            this.actionBarHeight = TypedValue.complexToDimensionPixelSize(tv.data, activity.getResources().getDisplayMetrics());
        }
        this.baseToolbarHeight = this.actionBarHeight > 0 ? this.actionBarHeight : -2;
        RelativeLayout.LayoutParams tbLp = new RelativeLayout.LayoutParams(-1, this.baseToolbarHeight);
        tbLp.addRule(10);
        this.toolbar.setLayoutParams(tbLp);
        this.toolbar.setTitle(activity.getTitle());
        this.toolbar.setTitleTextColor(this.colorActionText);
        this.toolbar.setBackgroundColor(this.colorActionBar);
        int logoId = resolveDrawableId(this.LogoActionBar);
        if (logoId != 0) {
            this.toolbar.setLogo(logoId);
        }
        this.titleBar = this.toolbar.getTitle();
        activity.setSupportActionBar(this.toolbar);
        ActionBar ab = activity.getSupportActionBar();
        if (ab != null) {
            ab.setDisplayUseLogoEnabled(true);
            ab.setDisplayShowHomeEnabled(true);
        }
        this.container = new RelativeLayout(activity);
        this.container.setId(View.generateViewId());
        RelativeLayout.LayoutParams containerLp = new RelativeLayout.LayoutParams(-1, -1);
        containerLp.addRule(3, this.toolbar.getId());
        this.container.setLayoutParams(containerLp);
        RelativeLayout.LayoutParams mainParams = new RelativeLayout.LayoutParams(-1, -1);
        this.container.addView(this.mainView, mainParams);
        this.root.addView(this.toolbar);
        this.root.addView(this.container);
        int themeId = getStyleId(activity, "ThemeOverlay.FusionApp.Popup.Dark");
        this.toolbar.setPopupTheme(themeId);
        this.toolbar.setVisibility(8);
        enterImmersive();
        return this.root;
    }

    public static int getStyleId(Context ctx, String styleName) {
        return ctx.getResources().getIdentifier(styleName, "style", ctx.getPackageName());
    }

    public int getToolbarId() {
        return this.toolbar.getId();
    }

    public Toolbar getToolbar() {
        return this.toolbar;
    }

    public RelativeLayout getContainerView() {
        return this.container;
    }

    private WindowInsetsControllerCompat getWindowInsetsController() {
        Window window = getWindow();
        if (window == null) {
            return null;
        }
        return WindowCompat.getInsetsController(window, this.root);
    }

    private static String toStr(Insets i) {
        return String.format(Locale.US, "[%d,%d,%d,%d]", Integer.valueOf(i.left), Integer.valueOf(i.top), Integer.valueOf(i.right), Integer.valueOf(i.bottom));
    }

    public void applyUiMode(int screenMode, int mode) {
        this.isActionBarVisible = (screenMode & 1) != 0;
        this.isNavigationBarVisible = (screenMode & 2) != 0;
        this.isStatusBarVisible = (screenMode & 4) != 0;
        this.cutoutShortEdges = mode;
        this.isEdgeToEdge = mode % 2 != 0;
        setPaddingPolicy(-1);
        applyUiMode(this.isEdgeToEdge, this.cutoutShortEdges, this.paddingPolicy);
    }

    public void applyUiMode(boolean edgeToEdgeEnabled, int cutoutPolicy, final int paddingPolicy) {
        Window w = getWindow();
        this.cutoutShortEdges = cutoutPolicy;
        this.isEdgeToEdge = edgeToEdgeEnabled;
        if (w != null) {
            WindowCompat.setDecorFitsSystemWindows(w, !edgeToEdgeEnabled);
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams lp = w.getAttributes();
                if (!edgeToEdgeEnabled) {
                    lp.layoutInDisplayCutoutMode = 2;
                } else {
                    switch (cutoutPolicy) {
                        case 0:
                            lp.layoutInDisplayCutoutMode = 0;
                            break;
                        case 1:
                            lp.layoutInDisplayCutoutMode = 1;
                            break;
                        case 2:
                            lp.layoutInDisplayCutoutMode = 2;
                            break;
                        case 3:
                            if (Build.VERSION.SDK_INT >= 30) {
                                lp.layoutInDisplayCutoutMode = 3;
                            } else {
                                lp.layoutInDisplayCutoutMode = 1;
                            }
                            break;
                    }
                }
                w.setAttributes(lp);
            }
            w.setStatusBarColor(edgeToEdgeEnabled ? 0 : this.colorStatusBar);
            w.setNavigationBarColor(edgeToEdgeEnabled ? 0 : this.colorStatusBar);
        }
        ViewCompat.setOnApplyWindowInsetsListener(this.root, new OnApplyWindowInsetsListener() { // from class: Runtime.DisplayUIHelper$$ExternalSyntheticLambda1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return this.f$0.m21lambda$applyUiMode$0$RuntimeDisplayUIHelper(paddingPolicy, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(this.root);
    }

    /* JADX INFO: renamed from: lambda$applyUiMode$0$Runtime-DisplayUIHelper, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m21lambda$applyUiMode$0$RuntimeDisplayUIHelper(int paddingPolicy, View v, WindowInsetsCompat insets) {
        int topForToolbar;
        int bottomForContent;
        int leftForRoot;
        int rightForRoot;
        Insets status = insets.getInsets(WindowInsetsCompat.Type.statusBars());
        Insets nav = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Insets cutout = insets.getInsets(WindowInsetsCompat.Type.displayCutout());
        switch (paddingPolicy) {
            case 0:
                topForToolbar = cutout.top;
                bottomForContent = nav.bottom;
                leftForRoot = Math.max(nav.left, cutout.left);
                rightForRoot = Math.max(nav.right, cutout.right);
                break;
            case 1:
                topForToolbar = Math.max(Math.max(status.top, nav.top), cutout.top);
                bottomForContent = Math.max(nav.bottom, status.bottom);
                leftForRoot = Math.max(Math.max(status.left, nav.left), cutout.left);
                rightForRoot = Math.max(Math.max(status.right, nav.right), cutout.right);
                break;
            case 2:
                topForToolbar = 0;
                bottomForContent = nav.bottom;
                leftForRoot = nav.left;
                rightForRoot = nav.right;
                break;
            case 3:
                topForToolbar = Math.max(status.top, cutout.top);
                bottomForContent = 0;
                leftForRoot = Math.max(status.left, cutout.left);
                rightForRoot = Math.max(status.right, cutout.right);
                break;
            default:
                topForToolbar = 0;
                bottomForContent = 0;
                leftForRoot = 0;
                rightForRoot = 0;
                break;
        }
        RelativeLayout.LayoutParams tlp = (RelativeLayout.LayoutParams) this.toolbar.getLayoutParams();
        int newToolbarHeight = this.baseToolbarHeight + topForToolbar;
        if (tlp.height != newToolbarHeight) {
            tlp.height = newToolbarHeight;
            this.toolbar.setLayoutParams(tlp);
        }
        setPaddingRelativeSafe(this.root, leftForRoot, 0, rightForRoot, 0);
        setPaddingRelativeSafe(this.toolbar, this.toolbar.getPaddingStart(), topForToolbar, this.toolbar.getPaddingEnd(), this.toolbar.getPaddingBottom());
        setPaddingRelativeSafe(this.container, this.container.getPaddingStart(), this.container.getPaddingTop(), this.container.getPaddingEnd(), bottomForContent);
        Insets statusI = insets.getInsets(WindowInsetsCompat.Type.statusBars());
        Insets navI = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Insets cutI = insets.getInsets(WindowInsetsCompat.Type.displayCutout());
        Insets imeI = insets.getInsets(WindowInsetsCompat.Type.ime());
        Log.Log(String.format(Locale.US, "status=%s  nav=%s  cutout=%s  ime=%s  | padding LTRB=(%d,%d,%d,%d)", toStr(statusI), toStr(navI), toStr(cutI), toStr(imeI), Integer.valueOf(leftForRoot), Integer.valueOf(topForToolbar), Integer.valueOf(rightForRoot), Integer.valueOf(bottomForContent)));
        return insets;
    }

    public void enterImmersive() {
        WindowInsetsControllerCompat c = getWindowInsetsController();
        if (c != null) {
            c.setSystemBarsBehavior(2);
            c.hide(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.navigationBars());
        }
        this.isNavigationBarVisible = false;
        this.isStatusBarVisible = false;
        setPaddingPolicy(-1);
        this.root.requestApplyInsets();
    }

    private static void setPaddingRelativeSafe(View v, int start, int top, int end, int bottom) {
        if (ViewCompat.isLaidOut(v)) {
            ViewCompat.setPaddingRelative(v, start, top, end, bottom);
        } else {
            ViewCompat.setPaddingRelative(v, start, top, end, bottom);
        }
    }

    public void exitImmersive() {
        Window w = getWindow();
        if (w == null) {
            return;
        }
        View rootView = w.getDecorView();
        WindowInsetsControllerCompat c = WindowCompat.getInsetsController(w, rootView);
        if (c != null) {
            c.show(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.navigationBars());
        }
        this.isNavigationBarVisible = true;
        this.isStatusBarVisible = true;
        setPaddingPolicy(-1);
        rootView.requestApplyInsets();
    }

    private void setPaddingPolicy(int policy) {
        if (policy != -1) {
            this.paddingPolicy = policy;
            return;
        }
        if (this.isStatusBarVisible && this.isActionBarVisible && this.isNavigationBarVisible) {
            this.paddingPolicy = 1;
            return;
        }
        if (this.isNavigationBarVisible) {
            this.paddingPolicy = 2;
        } else if (this.isStatusBarVisible) {
            this.paddingPolicy = 3;
        } else {
            this.paddingPolicy = 4;
        }
    }

    public void applyScreenMode(int screenMode) {
        this.isActionBarVisible = (screenMode & 1) != 0;
        this.isNavigationBarVisible = (screenMode & 2) != 0;
        this.isStatusBarVisible = (screenMode & 4) != 0;
        if (screenMode == 0) {
            this.isFullScreen = true;
            enterImmersive();
            return;
        }
        if (this.isActionBarVisible) {
            showActionBar(false);
        } else {
            hideActionBar(false);
        }
        if (this.isStatusBarVisible) {
            showStatusBar(false);
        } else {
            hideStatusBar(false);
        }
        if (this.isNavigationBarVisible) {
            showNavigationBar(false);
        } else {
            hideNavigationBar(false);
        }
        forceUILayout();
        this.root.requestApplyInsets();
    }

    public void reapplyScreenMode() {
        if (this.isFullScreen) {
            enterImmersive();
            return;
        }
        if (this.isActionBarVisible) {
            showActionBar(false);
        } else {
            hideActionBar(false);
        }
        if (this.isStatusBarVisible) {
            showStatusBar(false);
        } else {
            hideStatusBar(false);
        }
        if (this.isNavigationBarVisible) {
            showNavigationBar(false);
        } else {
            hideNavigationBar(false);
        }
        forceUILayout();
        if (this.isFullScreen) {
            enterImmersive();
        }
        this.root.requestApplyInsets();
    }

    public void turnOffImmersiveMode() {
        if (this.isFullScreen) {
            this.isFullScreen = false;
            exitImmersive();
        }
    }

    public void turnOnImmersiveMode() {
        if (!this.isFullScreen) {
            this.isFullScreen = true;
            enterImmersive();
        }
    }

    public void setUILimitsMode(int flag) {
        try {
            setLayoutNoLimits(flag != 0);
        } catch (Exception e) {
            Log.Log("Error " + e.toString());
        }
    }

    private void setLayoutNoLimits(boolean enabled) {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        if (enabled) {
            window.addFlags(512);
        } else {
            window.clearFlags(512);
        }
    }

    int getActionBarSize() {
        TypedValue tv = new TypedValue();
        if (getActivity().getTheme().resolveAttribute(R.attr.actionBarSize, tv, true)) {
            return TypedValue.complexToDimensionPixelSize(tv.data, getActivity().getResources().getDisplayMetrics());
        }
        return this.toolbar.getMinimumHeight();
    }

    public void showActionBar(boolean forceLayout) {
        if (this.toolbar != null) {
            this.toolbar.setVisibility(0);
            this.isActionBarVisible = true;
        }
        if (forceLayout) {
            forceUILayout();
        }
    }

    public void hideActionBar(boolean forceLayout) {
        if (this.toolbar != null) {
            this.toolbar.setVisibility(8);
            this.isActionBarVisible = false;
        }
        if (forceLayout) {
            forceUILayout();
        }
    }

    public void setActionBarTitle(String title) {
        if (this.toolbar != null) {
            this.toolbar.setTitle(title);
            this.titleBar = this.toolbar.getTitle();
        }
    }

    public void setDisplayLogo(int flag) {
        ActionBar ab = getSupportActionBar();
        if (ab == null) {
            return;
        }
        if (flag <= 0) {
            ab.setDisplayUseLogoEnabled(false);
            ab.setDisplayShowHomeEnabled(false);
            return;
        }
        int logoId = resolveDrawableId(this.LogoActionBar);
        if (logoId != 0) {
            ab.setDisplayUseLogoEnabled(true);
            ab.setDisplayShowHomeEnabled(true);
            ab.setLogo(logoId);
        }
    }

    public void setDisplayHomeUp(int flag) {
        int iconResId;
        ActionBar ab = getSupportActionBar();
        if (ab == null) {
            return;
        }
        boolean enable = flag != 0;
        ab.setHomeButtonEnabled(enable);
        ab.setDisplayHomeAsUpEnabled(enable);
        if (enable && this.HomeActionBar != null && (iconResId = getDrawableId(this.HomeActionBar)) != 0) {
            ab.setHomeAsUpIndicator(iconResId);
        }
    }

    private void updateActionBarColor() {
        if (this.toolbar != null) {
            this.toolbar.setBackgroundColor(this.colorActionBar);
        }
    }

    public void setActionBarColors(int backgroundColor, int textColor) {
        this.colorActionBar = backgroundColor | ViewCompat.MEASURED_STATE_MASK;
        this.colorActionText = (-16777216) | textColor;
        updateActionBarColor();
        setActionBarTextColor(textColor);
    }

    public void setActionBarColor(int color) {
        this.colorActionBar = (-16777216) | color;
        updateActionBarColor();
    }

    public void setActionBarTextColor(int color) {
        this.colorActionText = (-16777216) | color;
        if (this.toolbar != null) {
            this.toolbar.setTitleTextColor(this.colorActionText);
        }
    }

    public void setActionBarShowTitle(boolean show) {
        if (this.toolbar != null) {
            this.toolbar.setTitle(show ? this.titleBar : null);
        }
    }

    public void setActionBarShowLogo(boolean show) {
        ActionBar ab = getSupportActionBar();
        if (ab == null) {
            return;
        }
        int logoId = resolveDrawableId(this.LogoActionBar);
        ab.setDisplayUseLogoEnabled(show);
        ab.setDisplayShowHomeEnabled(show);
        if (show && logoId != 0) {
            ab.setLogo(logoId);
        }
    }

    public void setActionBarHomeEnabled(boolean show) {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setDisplayShowHomeEnabled(show);
            ab.setDisplayHomeAsUpEnabled(show);
            ab.setHomeButtonEnabled(show);
        }
    }

    private static int clamp8(int v) {
        if (v < 0) {
            return 0;
        }
        if (v > 255) {
            return 255;
        }
        return v;
    }

    private static int forceAlpha(int rgb, int alpha) {
        return ((clamp8(alpha) & 255) << 24) | (16777215 & rgb);
    }

    public void setStatusBarColor(int color, int alpha) {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        int finalColor = forceAlpha(color, alpha);
        try {
            Method m = Window.class.getMethod("setStatusBarColor", Integer.TYPE);
            m.invoke(window, Integer.valueOf(finalColor));
        } catch (Throwable th) {
        }
    }

    public void showStatusBar(boolean forceLayout) {
        Window w = getWindow();
        if (w == null) {
            return;
        }
        WindowInsetsControllerCompat c = getWindowInsetsController();
        if (c != null) {
            c.show(WindowInsetsCompat.Type.statusBars());
        }
        this.isStatusBarVisible = true;
        this.root.requestApplyInsets();
        if (forceLayout) {
            forceUILayout();
        }
    }

    public void hideStatusBar(boolean forceLayout) {
        Window w = getWindow();
        if (w == null) {
            return;
        }
        WindowInsetsControllerCompat c = getWindowInsetsController();
        if (c != null) {
            c.hide(WindowInsetsCompat.Type.statusBars());
        }
        this.isStatusBarVisible = false;
        this.root.requestApplyInsets();
        if (forceLayout) {
            forceUILayout();
        }
    }

    public void showNavigationBar(boolean forceLayout) {
        Window w = getWindow();
        if (w == null) {
            return;
        }
        WindowInsetsControllerCompat c = getWindowInsetsController();
        if (c != null) {
            c.show(WindowInsetsCompat.Type.navigationBars());
        }
        this.isNavigationBarVisible = true;
        this.root.requestApplyInsets();
        if (forceLayout) {
            forceUILayout();
        }
    }

    public void hideNavigationBar(boolean forceLayout) {
        Window w = getWindow();
        if (w == null) {
            return;
        }
        WindowInsetsControllerCompat c = getWindowInsetsController();
        if (c != null) {
            c.hide(WindowInsetsCompat.Type.navigationBars());
        }
        this.isNavigationBarVisible = false;
        this.root.requestApplyInsets();
        if (forceLayout) {
            forceUILayout();
        }
    }

    private boolean isActionBarCurrentlyVisible() {
        ActionBar ab = getSupportActionBar();
        return ab != null && ab.isShowing();
    }

    public void forceUILayout() {
        View decorView = getDecorView();
        setPaddingPolicy(-1);
        if (decorView != null) {
            this.root.requestApplyInsets();
            decorView.invalidate();
        }
        this.isFullScreen = (this.isNavigationBarVisible || this.isStatusBarVisible || this.isActionBarVisible) ? false : true;
    }

    private ActionBar getSupportActionBar() {
        AppCompatActivity activity = getActivity();
        if (activity != null) {
            return activity.getSupportActionBar();
        }
        return null;
    }

    private Window getWindow() {
        AppCompatActivity activity = getActivity();
        if (activity != null) {
            return activity.getWindow();
        }
        return null;
    }

    private View getDecorView() {
        Window w = getWindow();
        if (w != null) {
            return w.getDecorView();
        }
        return null;
    }

    private AppCompatActivity getActivity() {
        return this.activityRef.get();
    }

    private int getDrawableId(String name) {
        AppCompatActivity activity = getActivity();
        if (activity == null || name == null) {
            return 0;
        }
        return activity.getResources().getIdentifier(name, "drawable", activity.getPackageName());
    }

    public Rect getDisplayCutoutRect() {
        Rect out = new Rect();
        Insets cutout = getDisplayCutoutInsets();
        if (cutout == null) {
            return out;
        }
        out.set(cutout.left, cutout.top, cutout.right, cutout.bottom);
        return out;
    }

    public Insets getDisplayCutoutInsets() {
        Window window;
        View decor;
        WindowInsetsCompat insets;
        AppCompatActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (decor = window.getDecorView()) != null && (insets = ViewCompat.getRootWindowInsets(decor)) != null) {
            return insets.getInsets(WindowInsetsCompat.Type.displayCutout());
        }
        return Insets.NONE;
    }

    public Insets getNavigationBarInsets() {
        Window window;
        View decor;
        WindowInsetsCompat insets;
        AppCompatActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (decor = window.getDecorView()) != null && (insets = ViewCompat.getRootWindowInsets(decor)) != null) {
            return insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        }
        return Insets.NONE;
    }

    public Insets getStatusBarInsets() {
        Window window;
        View decor;
        WindowInsetsCompat insets;
        AppCompatActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (decor = window.getDecorView()) != null && (insets = ViewCompat.getRootWindowInsets(decor)) != null) {
            return insets.getInsets(WindowInsetsCompat.Type.statusBars());
        }
        return Insets.NONE;
    }

    public int resolveDrawableId(String res) {
        String resourceName;
        String packageName;
        AppCompatActivity activity = getActivity();
        if (activity == null || res == null || res.isEmpty()) {
            return 0;
        }
        try {
            if (res.startsWith("android.R.drawable.") || res.startsWith("android.drawable.")) {
                resourceName = res.substring(res.lastIndexOf(46) + 1);
                packageName = "android";
            } else if (res.startsWith("R.drawable.") || res.startsWith("drawable.")) {
                resourceName = res.substring(res.lastIndexOf(46) + 1);
                packageName = activity.getPackageName();
            } else {
                resourceName = res;
                packageName = activity.getPackageName();
            }
            int id = activity.getResources().getIdentifier(resourceName, "drawable", packageName);
            if (id != 0) {
                return id;
            }
            return 0;
        } catch (Exception e) {
            Log.Log("resolveDrawableId error: " + e.getMessage());
        }
    }

    private int getActionBarHeight() {
        AppCompatActivity act = getActivity();
        this.actionBarHeight = 0;
        if (act == null) {
            return this.actionBarHeight;
        }
        TypedValue tv = new TypedValue();
        if (act.getTheme().resolveAttribute(MMFRuntime.getResIdByName(MMFRuntime.inst, "actionBarSize", "attr"), tv, true)) {
            this.actionBarHeight = TypedValue.complexToDimensionPixelSize(tv.data, act.getResources().getDisplayMetrics());
        }
        return this.actionBarHeight;
    }

    public void saveToBundle(Bundle outState) {
        outState.putBoolean(K_TOOLBAR, this.isActionBarVisible);
        outState.putBoolean(K_STATUS, this.isStatusBarVisible);
        outState.putBoolean(K_NAV, this.isNavigationBarVisible);
        outState.putBoolean(K_E2E, this.isEdgeToEdge);
        outState.putInt(K_CUTOUT, this.cutoutShortEdges);
    }

    public void restoreFromBundle(AppCompatActivity activity, Bundle state) {
        if (state == null) {
            return;
        }
        this.isActionBarVisible = state.getBoolean(K_TOOLBAR, false);
        this.isStatusBarVisible = state.getBoolean(K_STATUS, false);
        this.isNavigationBarVisible = state.getBoolean(K_NAV, false);
        this.isEdgeToEdge = state.getBoolean(K_E2E, false);
        this.cutoutShortEdges = state.getInt(K_CUTOUT, 0);
        reapplyScreenMode();
    }

    public void setEdgeToEdge(int mode) {
        if (mode == 1) {
            this.isEdgeToEdge = true;
        } else if (mode == 2) {
            this.isEdgeToEdge = false;
        }
        applyUiMode(this.isEdgeToEdge, this.cutoutShortEdges, this.paddingPolicy);
        this.root.requestApplyInsets();
    }

    public void setDisplayCutouts(int mode) {
        this.cutoutShortEdges = mode;
        applyUiMode(this.isEdgeToEdge, this.cutoutShortEdges, this.paddingPolicy);
    }

    private void reportSizes(final AppCompatActivity activity, final String prefix) {
        this.root.requestLayout();
        this.root.postDelayed(new Runnable() { // from class: Runtime.DisplayUIHelper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m22lambda$reportSizes$1$RuntimeDisplayUIHelper(prefix, activity);
            }
        }, 50L);
    }

    /* JADX INFO: renamed from: lambda$reportSizes$1$Runtime-DisplayUIHelper, reason: not valid java name */
    /* synthetic */ void m22lambda$reportSizes$1$RuntimeDisplayUIHelper(String prefix, AppCompatActivity activity) {
        int w = this.container.getWidth();
        int h = this.container.getHeight();
        int mw = this.mainView.getWidth();
        int mh = this.mainView.getHeight();
        String msg = prefix + ". container=" + w + "x" + h + ", mainView=" + mw + "x" + mh;
        Toast.makeText(activity, msg, 0).show();
    }
}
