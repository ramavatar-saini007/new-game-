package Runtime;

import Application.CRunApp;
import Application.CRunTimerTask;
import Extensions.CRunAndroid;
import Extensions.CRunOUYA;
import Objects.CExtension;
import Objects.CObject;
import OpenGL.GLRenderer;
import RunLoop.CRun;
import Services.CFile;
import Services.CServices;
import Services.FontUtils;
import android.R;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.Dialog;
import android.app.PendingIntent;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.system.ErrnoException;
import android.system.Os;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import com.android.vending.expansion.zipfile.APKExpansionSupport;
import com.android.vending.expansion.zipfile.ZipResourceFile;
import com.google.android.play.core.assetpacks.AssetPackLocation;
import com.google.android.play.core.assetpacks.AssetPackManager;
import com.google.android.play.core.assetpacks.AssetPackManagerFactory;
import com.google.android.play.core.assetpacks.AssetPackState;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Queue;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MMFRuntime extends AppCompatActivity {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int PERMISSIONS_OBB_REQUEST = 15577777;
    private static final int PERMISSIONS_REQUEST_API23 = 12344456;
    public static WeakReference<Context> appContext;
    public static String authProvider;
    public static MMFRuntime inst;
    public static LinkedList<String> nativeExtensions;
    public static LinkedList<String> otherObjects;
    public static String packageName;
    public static ContentResolver resolver;
    public static boolean rooted;
    public String ABI;
    public boolean DEBUG;
    public String MenuActionBar;
    public boolean SECURE;
    public Object adMob_Global;
    ApplicationInfo ai;
    public CRunApp app;
    public AssetPackManager assetPackManager;
    private AssetPackState assetPackState;
    public boolean assetsAvailable;
    public int assetsSize;
    public int batteryHealth;
    public int batteryLevel;
    public int batteryPlugged;
    public boolean batteryReceived;
    private Intent batteryReceiver;
    public int batteryScale;
    public int batteryStatus;
    public int currentHeight;
    public int currentWidth;
    public View decorView;
    public int devOrientation;
    private boolean disableAutoEnd;
    public boolean disableMenuBehavior;
    public boolean downScaling;
    private boolean enabled_obb;
    public int eventLine;
    public boolean hasHeading;
    public boolean hasStatusBar;
    public boolean hideBar;
    public Object inAppBilling;
    private KeyboardVisibilityDetector keyboardDetector;
    protected Dialog mSplashDialog;
    Thread mainThread;
    public boolean menuMode;
    protected int nav_flag;
    private boolean no_obb;
    public boolean obbAvailable;
    public boolean obbExpansion;
    public long obbMainSize;
    public int obbMainVersion;
    public long obbPatchSize;
    public int obbPatchVersion;
    private BroadcastReceiver ouyareceiver;
    private HashMap<String, String> permissionsApi23;
    public BroadcastReceiver receiver;
    public float scaleX;
    public float scaleY;
    int splashFlag;
    private int splashTimeout;
    public boolean texPremultiply;
    public CRunTimerTask timerTask;
    public CTouchManager touchManager;
    public DisplayUIHelper uiHelper;
    public int viewportHeight;
    public int viewportWidth;
    public int viewportX;
    public int viewportY;
    public static String version = "Fusion 296.0";
    public static String sub_version = "beta 07";
    public static int debugLevel = 0;
    public static String appVersion = "";
    public static int targetApi = 0;
    public static boolean isDebuggable = false;
    public static boolean fromPause = false;
    public static boolean isShortOut = false;
    public static boolean OUYA = false;
    public static boolean FIRETV = false;
    public static boolean NEXUSTV = false;
    public static boolean ADMOB = false;
    public static boolean FONTPACK = false;
    public static boolean joystickEmul = false;
    public static boolean GPGObject = false;
    public static boolean GPGMultiPlayer = false;
    public static boolean GPGCloud = false;
    public static boolean InAppBilling = false;
    public static boolean GPGEmail = false;
    public static final String EXP_PATH = File.separator + "Android" + File.separator + "obb" + File.separator;
    public boolean isScreenOn = false;
    public boolean isOnPause = false;
    public boolean isBackPressed = false;
    private boolean splashScreen = false;
    public boolean splashDismiss = false;
    public FontUtils fontUtils = null;
    public int OuyaTouchPad = 0;
    public String charSet = CFile.charsetU8;
    public boolean askToDie = false;
    public String lastACE = "";
    private int colorMenuBack = 16764108;
    public int colorMenuItem = 16728160;
    public int countMe = 0;
    public boolean enableCrashReporting = false;
    public boolean enableLoggerReporting = false;
    public String adMobID = "";
    public String adMobTestDeviceID = "";
    public MainView mainView = null;
    public RelativeLayout container = null;
    public int orientation = 0;
    public InputMethodManager inputMethodManager = null;
    public int keyBoardHeight = -1;
    public boolean keyBoardOn = false;
    public boolean bHardKey = false;
    public int immersive_mode = 0;
    public boolean onceup = false;
    boolean created = false;
    protected OnBackPressedCallback onBackPressedCallback = new AnonymousClass3(true);
    public boolean initialUpdateDone = false;
    public final Queue<Runnable> toRun = new LinkedList();
    private String[] assetsList = null;

    public void die() {
        Log.Log("MMFRuntime/die");
        if (OUYA && this.ouyareceiver != null) {
            unregisterReceiver(this.ouyareceiver);
            this.ouyareceiver = null;
        }
        if (hasManifestPermission("android.permission.CLEAR_APP_CACHE")) {
            ClearAppCache(this);
        }
        if (this.timerTask != null) {
            this.timerTask.dead = true;
        }
        if (this.enableLoggerReporting) {
            Log.GenerateLogcat();
        }
        Log.ResetAtStart(this);
        Handler h = new Handler();
        h.postDelayed(new Runnable() { // from class: Runtime.MMFRuntime.1
            @Override // java.lang.Runnable
            public void run() {
                Runtime.getRuntime().exit(0);
            }
        }, 100L);
    }

    public void sendBack() {
        Log.Log("MMFRuntime/sendback");
        moveTaskToBack(true);
    }

    public static void installCrashReporter() {
        if (debugLevel == 0) {
            Thread.currentThread().setUncaughtExceptionHandler(new CrashReporter());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration c) {
        super.onConfigurationChanged(c);
        if (c.hardKeyboardHidden == 1) {
            this.keyBoardOn = true;
        } else if (c.hardKeyboardHidden == 2) {
            this.keyBoardOn = false;
        }
        this.orientation = c.orientation;
        this.devOrientation = CServices.getActualOrientation();
        this.bHardKey = getResources().getConfiguration().keyboard == 2;
        Log.Log("Configuration Change ...");
    }

    public boolean inputStreamToFile(InputStream input, String filename) {
        try {
            byte[] buffer = new byte[65536];
            FileOutputStream output = openFileOutput(filename, 0);
            BufferedOutputStream bos = new BufferedOutputStream(output, buffer.length);
            int total = 0;
            while (true) {
                int read = input.read(buffer, 0, buffer.length);
                if (read != -1) {
                    bos.write(buffer, 0, read);
                    total += read;
                } else {
                    bos.flush();
                    bos.close();
                    output.flush();
                    output.close();
                    Log.Log("inputStreamToFile: " + total + " bytes");
                    return true;
                }
            }
        } catch (Exception e) {
            Log.Log("inputStreamToFile: FAILED: " + e);
            return false;
        }
    }

    public boolean inputAssetToFile(String assetname, String filename) {
        try {
            AssetManager assetManager = getAssets();
            InputStream input = assetManager.open(assetname);
            byte[] buffer = new byte[65536];
            FileOutputStream output = openFileOutput(filename, 0);
            BufferedOutputStream bos = new BufferedOutputStream(output, buffer.length);
            int total = 0;
            while (true) {
                int read = input.read(buffer, 0, buffer.length);
                if (read != -1) {
                    bos.write(buffer, 0, read);
                    total += read;
                } else {
                    bos.flush();
                    bos.close();
                    output.flush();
                    output.close();
                    Log.Log("inputAssetToFile: " + total + " bytes");
                    return true;
                }
            }
        } catch (Exception e) {
            Log.Log("inputAssetToFile: FAILED: " + e);
            return false;
        }
    }

    public boolean inputAssetFileToCache(String assetname, File file) {
        try {
            AssetManager assetManager = getAssets();
            InputStream input = assetManager.open(assetname);
            byte[] buffer = new byte[65536];
            FileOutputStream output = new FileOutputStream(file.getAbsolutePath());
            BufferedOutputStream bos = new BufferedOutputStream(output, buffer.length);
            int total = 0;
            while (true) {
                int read = input.read(buffer, 0, buffer.length);
                if (read != -1) {
                    bos.write(buffer, 0, read);
                    total += read;
                } else {
                    bos.flush();
                    bos.close();
                    output.flush();
                    output.close();
                    Log.Log("inputAssetToFile: " + total + " bytes");
                    return true;
                }
            }
        } catch (Exception e) {
            Log.Log("inputAssetToFile: FAILED: " + e);
            return false;
        }
    }

    private String getAbsoluteAssetPath(String assetPack, String relativeAssetPath) {
        if (this.assetPackManager == null) {
            initAssetPackManager();
        }
        AssetPackLocation assetPackPath = this.assetPackManager.getPackLocation(assetPack);
        if (assetPackPath == null) {
            return null;
        }
        String assetsFolderPath = assetPackPath.assetsPath();
        return FilenameUtils.concat(assetsFolderPath, relativeAssetPath);
    }

    private void initAssetPackManager() {
        if (CServices.isInternetConnected(getApplicationContext())) {
            if (this.assetPackManager == null) {
                this.assetPackManager = AssetPackManagerFactory.getInstance(getApplicationContext());
                return;
            }
            return;
        }
        Log.Log("NO Internet available ...");
    }

    private void assetToFile(String asset) {
        try {
            inputStreamToFile(getResources().getAssets().open("mmf/" + this.ABI + "/" + asset), asset);
        } catch (Exception e) {
        }
    }

    private void setWindowFlag(int bits, boolean on) {
        Window window = getWindow();
        WindowManager.LayoutParams winParams = window.getAttributes();
        if (on) {
            winParams.flags |= bits;
        } else {
            winParams.flags &= ~bits;
        }
        window.setAttributes(winParams);
    }

    private static boolean checkRooted() {
        try {
            File file = new File("/system/app/Superuser.apk");
            if (file.exists()) {
                return true;
            }
        } catch (Exception e) {
        }
        String buildTags = Build.TAGS;
        if (buildTags != null && buildTags.contains("test-keys")) {
            return true;
        }
        String[] commands = {"/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
        Process process = null;
        for (String command : commands) {
            try {
                process = Runtime.getRuntime().exec(command);
                if (process != null) {
                    process.destroy();
                    return true;
                }
                continue;
            } catch (Exception e2) {
                if (process != null) {
                    process.destroy();
                }
            }
        }
        Log.Log("Non Rooted");
        return false;
    }

    public Thread getMainThread() {
        return this.mainThread;
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [java.lang.Throwable] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        try {
            Os.setenv("OMP_WAIT_POLICY", "passive", true);
            Os.setenv("KMP_BLOCKTIME", "0", true);
            Os.setenv("GOMP_SPINCOUNT", "0", true);
        } catch (ErrnoException e) {
        }
        this.ouyareceiver = null;
        this.receiver = null;
        isDebuggable = (getApplicationInfo().flags & 2) != 0;
        this.enableLoggerReporting = Log.isEnabledReport(this);
        FIRETV = false;
        OUYA = false;
        NEXUSTV = false;
        this.DEBUG = getResources().getBoolean(getResourceID("bool/APP_DEBUG"));
        this.SECURE = getResources().getBoolean(getResourceID("bool/APP_SECURE"));
        this.downScaling = getResources().getBoolean(getResourceID("bool/APP_DOWNSC"));
        this.texPremultiply = getResources().getBoolean(getResourceID("bool/APP_TEX_PREMULTIPLY"));
        packageName = getApplicationContext().getPackageName();
        authProvider = packageName + ".provider";
        Log.Log("onCreate, runtime version: " + version);
        Log.AboutToStart(this);
        try {
            this.ai = getPackageManager().getApplicationInfo(getPackageName(), 128);
            this.splashFlag = this.ai.metaData.getInt("SPLASH_SCREEN_FLAG");
            if ((this.splashFlag & 1) != 0) {
                this.splashScreen = true;
                this.splashDismiss = (this.splashFlag & 2) == 0;
                this.splashTimeout = this.ai.metaData.getInt("SPLASH_SCREEN_TIME");
            }
            long j = this.ai.metaData.getInt("OBB_EXPMAIN_SIZE");
            if (j > 0) {
                this.obbMainSize = j;
                this.obbMainVersion = this.ai.metaData.getInt("OBB_EXPMAIN_VERSION");
            }
            long j2 = this.ai.metaData.getInt("OBB_EXPPATCH_SIZE");
            if (j2 > 0) {
                this.obbPatchSize = j2;
                this.obbPatchVersion = this.ai.metaData.getInt("OBB_EXPPATCH_VERSION");
            }
            this.assetsAvailable = this.ai.metaData.getBoolean("ASSETS_INSTALL", false);
            if (j + j2 == 0) {
                this.no_obb = true;
            }
            GPGEmail = this.ai.metaData.getInt("GPG_EMAIL") != 0;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.Log("onCreate, Meta Data empty");
        }
        try {
            rooted = checkRooted();
        } catch (Throwable th) {
            Log.Log("Other Problem with rooted verification");
        }
        try {
            String str = Build.DEVICE;
            if (str.contains("ouya") || str.contains("cardhu") || str.contains("pearlyn")) {
                OUYA = true;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("tv.ouya.intent.action.OUYA_MENU_APPEARING");
                intentFilter.addAction("tv.ouya.intent.category.GAME");
                this.ouyareceiver = new BroadcastReceiver() { // from class: Runtime.MMFRuntime.2
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        String intentAction = intent.getAction();
                        Log.Log("Receiving a menu appearing " + intentAction);
                        if (MMFRuntime.OUYA && intentAction != null && intentAction.equals("tv.ouya.intent.action.OUYA_MENU_APPEARING")) {
                            if (!MMFRuntime.this.app.ouyaObjects.isEmpty()) {
                                for (CRunOUYA cRunOUYA : MMFRuntime.this.app.ouyaObjects) {
                                    cRunOUYA.OnSystemTapped(0);
                                }
                            } else if (MMFRuntime.this.app != null && MMFRuntime.this.app.run != null) {
                                MMFRuntime.this.app.run.rhQuit = (short) -2;
                            }
                        }
                        if (MMFRuntime.OUYA && intentAction != null && intentAction.equals("tv.ouya.intent.category.GAME") && !MMFRuntime.this.app.ouyaObjects.isEmpty()) {
                            for (CRunOUYA cRunOUYA2 : MMFRuntime.this.app.ouyaObjects) {
                                cRunOUYA2.OnSystemTapped(1);
                            }
                        }
                    }
                };
                if (Build.VERSION.SDK_INT >= 26) {
                    registerReceiver(this.ouyareceiver, intentFilter, 4);
                } else {
                    registerReceiver(this.ouyareceiver, intentFilter);
                }
            } else {
                this.ouyareceiver = null;
            }
            if (!getPackageManager().hasSystemFeature("amazon.hardware.fire_tv")) {
                if ((((UiModeManager) getSystemService("uimode")).getCurrentModeType() == 4 || str.contains("molly") || str.contains("pearlyn") || str.contains("foster")) && !OUYA) {
                    NEXUSTV = true;
                }
            } else {
                FIRETV = true;
            }
        } catch (Throwable th2) {
            Log.Log("Error retrieving device: " + th2);
        }
        Log.Log("MMFRuntime/OUYA: " + OUYA);
        CrashReporter.addInfo("OUYA", Boolean.toString(OUYA));
        this.mainThread = Thread.currentThread();
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            appVersion = packageInfo.versionName;
            if (packageInfo.applicationInfo != null) {
                targetApi = packageInfo.applicationInfo.targetSdkVersion;
            }
        } catch (Throwable th3) {
            Log.Log("Error retrieving app version: " + th3);
            appVersion = "";
        }
        Log.Log("appVersion: " + appVersion);
        installCrashReporter();
        CrashReporter.addInfo("Package", getClass().getName());
        inst = this;
        appContext = new WeakReference<>(this);
        resolver = getApplicationContext().getContentResolver();
        this.viewportY = 0;
        this.viewportX = 0;
        this.scaleY = 1.0f;
        this.scaleX = 1.0f;
        Native.init(getPackageName(), getApplicationInfo().dataDir + "/libs");
        this.ABI = Native.getABI();
        Log.Log("ABI is " + this.ABI);
        nativeExtensions = new LinkedList<>();
        otherObjects = new LinkedList<>();
        try {
            String[] list = getResources().getAssets().list("mmf/" + this.ABI);
            if (list == null) {
                throw new AssertionError();
            }
            for (String str2 : list) {
                String strReplaceAll = str2.replaceAll(".so", "");
                if (strReplaceAll.startsWith("CRun")) {
                    nativeExtensions.add(strReplaceAll);
                } else {
                    otherObjects.add(strReplaceAll);
                }
            }
            Iterator<String> it = otherObjects.iterator();
            while (it.hasNext()) {
                String str3 = it.next() + ".so";
                assetToFile(str3);
                System.load(getFilesDir() + "/" + str3);
                deleteFile(str3);
            }
            for (String str4 : nativeExtensions) {
                assetToFile(str4 + ".so");
                Native.load(str4, getFilesDir() + "/" + str4 + ".so");
                deleteFile(str4 + ".so");
            }
            Iterator<String> it2 = otherObjects.iterator();
            while (it2.hasNext()) {
                deleteFile(it2.next() + ".so");
            }
            super.onCreate(bundle);
            if (!OUYA && this.splashScreen) {
                Log.Log("onCreate, about to splash screen ");
                showSplashScreen();
            }
            PermissionsHelper.getInstance().readManifestPermissions(this);
            if (hasPermissionGranted("android.permission.READ_EXTERNAL_STORAGE")) {
                this.enabled_obb = true;
            }
            if (this.obbMainVersion > 0 || this.obbPatchVersion > 0) {
                this.obbAvailable = expansionFileDelivered(true, this.obbMainVersion, this.obbMainSize) || expansionFileDelivered(false, this.obbPatchVersion, this.obbPatchSize);
            }
            Log.Log("Obb Expansion Pack available?: " + (this.obbAvailable ? "yes" : "no"));
            this.created = true;
            this.hideBar = false;
            this.disableAutoEnd = false;
            this.isScreenOn = true;
            this.isOnPause = false;
            this.app = new CRunApp();
            if (this.no_obb || this.enabled_obb) {
                this.app.load(null);
            }
            int integer = getResources().getInteger(getResourceID("integer/insets_Mode"));
            Log.Log("Inset Mode: " + integer);
            this.hasHeading = (this.app.gaFlags & 2) == 0;
            this.hasStatusBar = (this.app.hdr2Options & 64) != 0;
            int i = 0 | (this.hasHeading ? 1 : 0) | (this.hasStatusBar ? 4 : 0) | ((this.hasHeading && this.hasStatusBar) ? 2 : 0);
            this.uiHelper = new DisplayUIHelper(this);
            this.texPremultiply = ((this.app.hdr2Options2 & 8) != 0) | this.texPremultiply;
            this.mainView = new MainView(this);
            this.app.createControlView();
            this.app.updateWindowDimensions(this.app.widthSetting, this.app.heightSetting);
            this.decorView = getWindow().getDecorView();
            if (this.SECURE) {
                getWindow().addFlags(8192);
            }
            if ((this.app.hdr2Options & 2097152) != 0) {
                getWindow().setSoftInputMode(35);
            } else {
                getWindow().setSoftInputMode(19);
            }
            setContentView(this.uiHelper.build(this, this.mainView));
            this.uiHelper.applyUiMode(i, integer);
            this.container = this.uiHelper.getContainerView();
            this.uiHelper.applyScreenMode(i);
            if (this.no_obb || this.enabled_obb) {
                this.app.startApplication();
            }
            this.fontUtils = new FontUtils();
            Log.Log("Cloud object used: " + (isClass("Extensions.CRunGPGCloud") ? "yes" : "no"));
            if (GPGObject) {
                startGoogleApiClient(GPGEmail);
            }
            this.container.requestFocus();
            Rect displayCutoutRect = this.uiHelper.getDisplayCutoutRect();
            Log.Log("Top: " + displayCutoutRect.top + ", Bottom: " + displayCutoutRect.bottom);
            new Handler().postDelayed(new Runnable() { // from class: Runtime.MMFRuntime$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m25lambda$onCreate$0$RuntimeMMFRuntime();
                }
            }, 3000L);
            if (bundle != null) {
                this.uiHelper.restoreFromBundle(this, bundle);
            }
            getOnBackPressedDispatcher().addCallback(this, this.onBackPressedCallback);
        } catch (Exception e3) {
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$Runtime-MMFRuntime, reason: not valid java name */
    /* synthetic */ void m25lambda$onCreate$0$RuntimeMMFRuntime() {
        onNewIntent(getIntent());
    }

    /* JADX INFO: renamed from: Runtime.MMFRuntime$3, reason: invalid class name */
    class AnonymousClass3 extends OnBackPressedCallback {
        AnonymousClass3(boolean arg0) {
            super(arg0);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            Log.Log("handleOnBackPressed() via dispatcher...");
            if (MMFRuntime.this.app == null) {
                return;
            }
            boolean backDisabled = (MMFRuntime.this.app.hdr2Options & 2048) != 0;
            if (backDisabled) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: Runtime.MMFRuntime$3$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m30lambda$handleOnBackPressed$1$RuntimeMMFRuntime$3();
                    }
                }, 5L);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: Runtime.MMFRuntime$3$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m32lambda$handleOnBackPressed$3$RuntimeMMFRuntime$3();
                    }
                }, 20L);
                return;
            }
            CRun run = MMFRuntime.this.app.run;
            if (run == null) {
                setEnabled(false);
                MMFRuntime.this.getOnBackPressedDispatcher().onBackPressed();
                setEnabled(true);
                return;
            }
            boolean allowExit = true;
            if (run.rhNObjects != 0) {
                int count = run.rhNObjects;
                CObject[] list = run.rhObjectList;
                for (CObject obj : list) {
                    if ((obj instanceof CExtension) && !((CExtension) obj).ext.onBackPressed()) {
                        allowExit = false;
                        break;
                    }
                    count--;
                    if (count == 0) {
                        break;
                    }
                }
            }
            if (!allowExit) {
                return;
            }
            new Handler().postDelayed(new Runnable() { // from class: Runtime.MMFRuntime$3$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m34lambda$handleOnBackPressed$5$RuntimeMMFRuntime$3();
                }
            }, 200L);
        }

        /* JADX INFO: renamed from: lambda$handleOnBackPressed$0$Runtime-MMFRuntime$3, reason: not valid java name */
        /* synthetic */ void m29lambda$handleOnBackPressed$0$RuntimeMMFRuntime$3() {
            MMFRuntime.this.app.keyDown(4);
        }

        /* JADX INFO: renamed from: lambda$handleOnBackPressed$1$Runtime-MMFRuntime$3, reason: not valid java name */
        /* synthetic */ void m30lambda$handleOnBackPressed$1$RuntimeMMFRuntime$3() {
            MMFRuntime.this.runOnRuntimeThread(new Runnable() { // from class: Runtime.MMFRuntime$3$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m29lambda$handleOnBackPressed$0$RuntimeMMFRuntime$3();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$handleOnBackPressed$2$Runtime-MMFRuntime$3, reason: not valid java name */
        /* synthetic */ void m31lambda$handleOnBackPressed$2$RuntimeMMFRuntime$3() {
            MMFRuntime.this.app.keyUp(4);
        }

        /* JADX INFO: renamed from: lambda$handleOnBackPressed$3$Runtime-MMFRuntime$3, reason: not valid java name */
        /* synthetic */ void m32lambda$handleOnBackPressed$3$RuntimeMMFRuntime$3() {
            MMFRuntime.this.runOnRuntimeThread(new Runnable() { // from class: Runtime.MMFRuntime$3$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m31lambda$handleOnBackPressed$2$RuntimeMMFRuntime$3();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$handleOnBackPressed$5$Runtime-MMFRuntime$3, reason: not valid java name */
        /* synthetic */ void m34lambda$handleOnBackPressed$5$RuntimeMMFRuntime$3() {
            MMFRuntime.this.runOnUiThread(new Runnable() { // from class: Runtime.MMFRuntime$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m33lambda$handleOnBackPressed$4$RuntimeMMFRuntime$3();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$handleOnBackPressed$4$Runtime-MMFRuntime$3, reason: not valid java name */
        /* synthetic */ void m33lambda$handleOnBackPressed$4$RuntimeMMFRuntime$3() {
            if (MMFRuntime.inst != null) {
                MMFRuntime.inst.backPressedDelayed();
            }
            if (!MMFRuntime.this.isFinishing()) {
                setEnabled(false);
                MMFRuntime.this.getOnBackPressedDispatcher().onBackPressed();
                setEnabled(true);
            }
        }
    }

    public void setFrameRate(int frameRate) {
        Log.Log("setFrameRate to " + frameRate);
        long interval = frameRate != 0 ? 1000 / frameRate : 0L;
        if (this.timerTask != null) {
            if (!this.timerTask.dead && this.timerTask.interval == interval) {
                return;
            }
            this.timerTask.dead = true;
            this.timerTask = null;
        }
        if (interval != 0) {
            Log.Log("Interval setting...");
            Handler handler = new Handler();
            this.timerTask = new CRunTimerTask(handler, interval);
            handler.post(this.timerTask);
        }
    }

    public void updateViewport() {
        if (!this.created || this.isOnPause) {
            return;
        }
        if (SurfaceView.inst != null) {
            SurfaceView.inst.makeCurrent();
        }
        Log.Log("Thread " + Thread.currentThread() + " updating viewport");
        this.currentWidth = MainView.currentWidth;
        this.currentHeight = MainView.currentHeight;
        Log.Log("Android.MMFRuntime updating viewport - width " + this.currentWidth + ", height " + this.currentHeight);
        boolean stretchWindowToViewport = false;
        this.scaleY = 1.0f;
        this.scaleX = 1.0f;
        if (this.app != null && this.app.run != null) {
            this.app.run.rhFrame.initSize();
        }
        float appAspect = this.app.gaCxWin / this.app.heightSetting;
        float screenAspect = this.currentWidth / this.currentHeight;
        if (this.currentWidth != 0 && this.currentHeight != 0) {
            switch (this.app.viewMode) {
                case 0:
                    this.viewportWidth = this.app.gaCxWin;
                    this.viewportHeight = this.app.gaCyWin;
                    this.viewportX = (this.currentWidth / 2) - (this.viewportWidth / 2);
                    this.viewportY = (this.currentHeight / 2) - (this.viewportHeight / 2);
                    this.app.updateWindowDimensions(this.app.gaCxWin, this.app.gaCyWin);
                    break;
                case 1:
                    this.viewportWidth = this.currentWidth;
                    this.viewportHeight = this.currentHeight;
                    if (this.app.frame != null) {
                        if (this.viewportWidth > this.app.frame.leWidth) {
                            this.viewportWidth = this.app.frame.leWidth;
                        }
                        if (this.viewportHeight > this.app.frame.leHeight) {
                            this.viewportHeight = this.app.frame.leHeight;
                        }
                    }
                    this.viewportX = (this.currentWidth / 2) - (this.viewportWidth / 2);
                    this.viewportY = (this.currentHeight / 2) - (this.viewportHeight / 2);
                    this.app.gaCxWin = this.viewportWidth;
                    this.app.gaCyWin = this.viewportHeight;
                    this.app.updateWindowDimensions(this.viewportWidth, this.viewportHeight);
                    break;
                case 2:
                case 3:
                    stretchWindowToViewport = true;
                    float fMin = Math.min(this.currentWidth / this.app.gaCxWin, this.currentHeight / this.app.gaCyWin);
                    this.scaleY = fMin;
                    this.scaleX = fMin;
                    this.viewportWidth = (int) Math.ceil(this.app.gaCxWin * this.scaleX);
                    this.viewportHeight = (int) Math.ceil(this.app.gaCyWin * this.scaleY);
                    if (this.app.viewMode == 3) {
                        if (this.viewportWidth < this.currentWidth) {
                            this.app.gaCxWin = (int) Math.ceil(this.currentWidth / this.scaleX);
                        }
                        if (this.viewportHeight < this.currentHeight) {
                            this.app.gaCyWin = (int) Math.ceil(this.currentHeight / this.scaleY);
                        }
                        this.viewportWidth = (int) Math.ceil(this.app.gaCxWin * this.scaleX);
                        this.viewportHeight = (int) Math.ceil(this.app.gaCyWin * this.scaleY);
                    }
                    this.viewportX = (this.currentWidth / 2) - (this.viewportWidth / 2);
                    this.viewportY = (this.currentHeight / 2) - (this.viewportHeight / 2);
                    this.app.updateWindowDimensions(this.app.gaCxWin, this.app.gaCyWin);
                    break;
                case 4:
                    if (appAspect < screenAspect) {
                        this.app.gaCyWin = (int) (this.app.gaCxWin / screenAspect);
                    } else {
                        this.app.gaCxWin = (int) (this.app.gaCyWin * screenAspect);
                    }
                    float fMin2 = Math.min(this.currentWidth / this.app.gaCxWin, this.currentHeight / this.app.gaCyWin);
                    this.scaleY = fMin2;
                    this.scaleX = fMin2;
                    stretchWindowToViewport = true;
                    this.viewportWidth = (int) Math.ceil(this.app.gaCxWin * this.scaleX);
                    this.viewportHeight = (int) Math.ceil(this.app.gaCyWin * this.scaleY);
                    this.viewportX = (this.currentWidth / 2) - (this.viewportWidth / 2);
                    this.viewportY = (this.currentHeight / 2) - (this.viewportHeight / 2);
                    this.app.updateWindowDimensions(this.app.gaCxWin, this.app.gaCyWin);
                    break;
                case 5:
                    stretchWindowToViewport = true;
                    this.scaleX = this.currentWidth / this.app.gaCxWin;
                    this.scaleY = this.currentHeight / this.app.gaCyWin;
                    this.viewportWidth = (int) Math.ceil(this.app.gaCxWin * this.scaleX);
                    this.viewportHeight = (int) Math.ceil(this.app.gaCyWin * this.scaleY);
                    this.viewportX = (this.currentWidth / 2) - (this.viewportWidth / 2);
                    this.viewportY = (this.currentHeight / 2) - (this.viewportHeight / 2);
                    this.app.updateWindowDimensions(this.app.gaCxWin, this.app.gaCyWin);
                    break;
                case 6:
                case 7:
                    stretchWindowToViewport = true;
                    this.scaleY = 1.0f;
                    this.scaleX = 1.0f;
                    this.viewportWidth = (int) Math.ceil(this.app.gaCxWin * this.scaleX);
                    this.viewportHeight = (int) Math.ceil(this.app.gaCyWin * this.scaleY);
                    if (this.app.viewMode == 7) {
                        if (this.viewportWidth < this.currentWidth || this.viewportHeight < this.currentHeight) {
                            this.app.gaCxWin = (int) Math.ceil(this.currentWidth / this.scaleX);
                            this.app.gaCyWin = (int) Math.ceil(this.currentHeight / this.scaleY);
                        }
                        this.viewportWidth = (int) Math.ceil(this.app.gaCxWin * this.scaleX);
                        this.viewportHeight = (int) Math.ceil(this.app.gaCyWin * this.scaleY);
                    }
                    this.viewportX = (this.currentWidth / 2) - (this.viewportWidth / 2);
                    this.viewportY = (this.currentHeight / 2) - (this.viewportHeight / 2);
                    this.app.updateWindowDimensions(this.app.gaCxWin, this.app.gaCyWin);
                    break;
            }
        }
        Log.Log("uV: initialUpdateDone " + this.initialUpdateDone + ", GLRenderer is " + GLRenderer.inst);
        if (!this.initialUpdateDone) {
            this.initialUpdateDone = true;
            this.app.setSurfaceEnabled(true);
            return;
        }
        if (GLRenderer.inst != null) {
            Log.Log("Setting renderer limits...");
            GLRenderer.limitX = inst.viewportX + inst.app.gaCxWin;
            GLRenderer.inst.setLimitX(GLRenderer.limitX);
            GLRenderer.limitY = inst.viewportY + inst.app.gaCyWin;
            GLRenderer.inst.setLimitY(GLRenderer.limitY);
            GLRenderer.inst.updateViewport(stretchWindowToViewport);
            GLRenderer.inst.setCurrentView(inst.currentWidth, inst.currentHeight);
        }
        if (this.app != null) {
            if (this.app.frame != null) {
                this.app.frame.updateSize();
            }
            if (this.app.run != null) {
                this.app.run.redrawLevel(132);
            }
            if (this.splashScreen && this.splashDismiss) {
                removeSplashScreen();
            }
            if (this.app.run != null) {
                this.app.run.updateBckgEffectTexture();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        Log.Log("Entering OnStart ...");
        super.onStart();
        CRun run = this.app.run;
        if (run != null && run.rhNObjects != 0) {
            int cptObject = run.rhNObjects;
            CObject[] localObjectList = run.rhObjectList;
            for (CObject object : localObjectList) {
                if (object instanceof CExtension) {
                    ((CExtension) object).ext.onStart();
                }
                cptObject--;
                if (cptObject == 0) {
                    break;
                }
            }
        }
        updateViewport();
        Log.Log("onStart");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        Log.Log("onStop");
        super.onStop();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.Log("Ending Application");
        super.onDestroy();
        if (this.inAppBilling != null) {
            this.inAppBilling = null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        Log.Log("onPause");
        if (this.receiver != null) {
            unregisterReceiver(this.receiver);
        }
        this.receiver = null;
        super.onPause();
        this.isScreenOn = isScreenXOn();
        this.isOnPause = true;
        if (this.app != null && this.app.run != null && this.isScreenOn && !this.disableAutoEnd && ((this.app.hdr2Options & 1024) != 0 || this.isBackPressed)) {
            Log.Log("Requesting application to end");
            this.app.run.rhQuit = (short) -2;
        }
        Log.Log("Screen is: " + (this.isScreenOn ? "yes" : "no"));
        if (this.app != null && this.app.run != null && !this.isBackPressed && (!this.isScreenOn || this.disableAutoEnd || (this.app.hdr2Options & 1024) == 0)) {
            this.app.run.pause();
        }
        this.isScreenOn = isScreenXOn();
        if (this.keyboardDetector != null) {
            this.keyboardDetector.detach();
            this.keyboardDetector = null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        Log.Log("onResume");
        super.onResume();
        this.keyboardDetector = new KeyboardVisibilityDetector(this, new KeyboardVisibilityDetector.KeyboardVisibilityListener() { // from class: Runtime.MMFRuntime$$ExternalSyntheticLambda3
            @Override // Runtime.KeyboardVisibilityDetector.KeyboardVisibilityListener
            public final void onVisibilityChanged(boolean z, int i) {
                this.f$0.m28lambda$onResume$3$RuntimeMMFRuntime(z, i);
            }
        });
        this.bHardKey = this.keyboardDetector.isExternalKeyboardConnected(this);
        if (this.receiver == null) {
            this.receiver = new BroadcastReceiver() { // from class: Runtime.MMFRuntime.4
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    MMFRuntime.this.batteryLevel = intent.getIntExtra("level", 0);
                    MMFRuntime.this.batteryStatus = intent.getIntExtra(NotificationCompat.CATEGORY_STATUS, 1);
                    MMFRuntime.this.batteryPlugged = intent.getIntExtra("plugged", -559038737);
                    MMFRuntime.this.batteryHealth = intent.getIntExtra("health", 1);
                    MMFRuntime.this.batteryScale = intent.getIntExtra("scale", 1);
                    MMFRuntime.this.batteryReceived = true;
                }
            };
        }
        if (this.receiver != null) {
            if (Build.VERSION.SDK_INT > 25) {
                this.batteryReceiver = registerReceiver(this.receiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4);
            } else {
                this.batteryReceiver = registerReceiver(this.receiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            }
        }
        if (this.app != null && this.app.run != null) {
            this.app.run.reinitDisplay();
            if (this.app.run.bPaused && this.isScreenOn && this.app.run.rh2PauseCompteur > 1) {
                this.app.run.returnPausedEvent = this.app.run.rh4EventCount;
                this.app.run.rh2PauseCompteur = 1;
            }
            this.app.run.resume();
            if (this.app.controlView != null) {
                this.app.controlView.requestLayout();
            }
        }
        this.isScreenOn = isScreenXOn();
        this.isOnPause = false;
        this.uiHelper.reapplyScreenMode();
        updateViewport();
    }

    /* JADX INFO: renamed from: lambda$onResume$3$Runtime-MMFRuntime, reason: not valid java name */
    /* synthetic */ void m28lambda$onResume$3$RuntimeMMFRuntime(boolean isVisible, int height) {
        Log.Log("Keyboard Visible: " + isVisible);
        this.keyBoardOn = isVisible;
        this.keyBoardHeight = height;
        if (isVisible) {
            runOnRuntimeThread(new Runnable() { // from class: Runtime.MMFRuntime$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m26lambda$onResume$1$RuntimeMMFRuntime();
                }
            });
        } else {
            runOnRuntimeThread(new Runnable() { // from class: Runtime.MMFRuntime$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m27lambda$onResume$2$RuntimeMMFRuntime();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$onResume$1$Runtime-MMFRuntime, reason: not valid java name */
    /* synthetic */ void m26lambda$onResume$1$RuntimeMMFRuntime() {
        for (CRunAndroid cRunAndroid : this.app.androidObjects) {
            if (cRunAndroid != null) {
                cRunAndroid.ho.generateEvent(22, 0);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$onResume$2$Runtime-MMFRuntime, reason: not valid java name */
    /* synthetic */ void m27lambda$onResume$2$RuntimeMMFRuntime() {
        for (CRunAndroid cRunAndroid : this.app.androidObjects) {
            if (cRunAndroid != null) {
                cRunAndroid.ho.generateEvent(23, 0);
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            this.uiHelper.reapplyScreenMode();
        }
    }

    protected void backPressedDelayed() {
        Log.Log("BackPress delayed");
        super.onBackPressed();
        if (!isFinishing()) {
            super.onBackPressed();
        }
    }

    public boolean isScreenXOn() {
        PowerManager pm = (PowerManager) getSystemService("power");
        if (pm != null) {
            return pm.isInteractive();
        }
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        CRun run = this.app.run;
        this.disableAutoEnd = false;
        super.onActivityResult(requestCode, resultCode, data);
        if (run != null && run.rhNObjects != 0) {
            int cptObject = run.rhNObjects;
            CObject[] localObjectList = run.rhObjectList;
            for (CObject object : localObjectList) {
                if (object instanceof CExtension) {
                    ((CExtension) object).ext.onActivityResult(requestCode, resultCode, data);
                }
                cptObject--;
                if (cptObject == 0) {
                    return;
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        this.disableAutoEnd = false;
        if (requestCode == PERMISSIONS_REQUEST_API23) {
            Log.Log("Starting by onrequest permission ...");
            Log.Log("On Request ");
            PermissionsHelper.getInstance().notifyPermissionsChange(this, permissions, grantResults);
        }
    }

    public void askForPermission(String[] permissions, PermissionsResultAction action) {
        if (!hasAllPermissionsGranted(permissions)) {
            this.disableAutoEnd = true;
        }
        PermissionsHelper.getInstance().requestPermissionsIfNecessaryForResult(this, PERMISSIONS_REQUEST_API23, permissions, action);
    }

    public boolean hasAllPermissionsGranted(String[] permissions) {
        return PermissionsHelper.getInstance().hasAllPermissions(getApplicationContext(), permissions);
    }

    public boolean hasPermissionGranted(String permission) {
        return PermissionsHelper.getInstance().hasPermission(getApplicationContext(), permission);
    }

    public boolean hasPermissionDenied(String permission) {
        return PermissionsHelper.getInstance().hasPermissionDenied(getApplicationContext(), permission);
    }

    public boolean hasPermissionBlocked(String permission) {
        return PermissionsHelper.getInstance().hasPermissionBlocked(getApplicationContext(), permission);
    }

    public boolean hasAnyPermissionBlocked(String[] permissions) {
        return PermissionsHelper.getInstance().hasAnyPermissionBlocked(getApplicationContext(), permissions);
    }

    public boolean hasManifestPermission(String permission) {
        return PermissionsHelper.getInstance().hasManifestPermission(getApplicationContext(), permission);
    }

    public boolean hasManifestPermissions(String[] permissions) {
        return PermissionsHelper.getInstance().hasManifestPermissions(getApplicationContext(), permissions);
    }

    public boolean hasAnyManifestPermissions(String[] permissions) {
        return PermissionsHelper.getInstance().hasAnyManifestPermissions(getApplicationContext(), permissions);
    }

    public void getManagerStoragePermission() {
        if (targetApi > 29) {
            this.disableAutoEnd = true;
            PermissionsHelper.getInstance().askScopedStorage(getApplicationContext());
        }
    }

    public boolean hasManagerStoragePermission() {
        return PermissionsHelper.getInstance().hasExternalStorageManager();
    }

    public static void doRestart() {
        try {
            PackageManager pm = inst.getPackageManager();
            if (pm != null) {
                Intent intent = pm.getLaunchIntentForPackage(inst.getPackageName());
                if (intent != null) {
                    ComponentName componentName = intent.getComponent();
                    Intent mainIntent = Intent.makeRestartActivityTask(componentName);
                    mainIntent.setFlags(335544320);
                    if (Build.VERSION.SDK_INT <= 23) {
                        inst.startActivity(mainIntent);
                    } else {
                        PendingIntent mPendingIntent = PendingIntent.getActivity(inst, 223344, mainIntent, 335544320);
                        AlarmManager mgr = (AlarmManager) inst.getSystemService(NotificationCompat.CATEGORY_ALARM);
                        mgr.set(1, System.currentTimeMillis() + 100, mPendingIntent);
                    }
                    System.exit(0);
                } else {
                    Log.Log("Was not able to restart application, intent null");
                }
                return;
            }
            Log.Log("Was not able to restart application, PM null");
        } catch (Exception e) {
            Log.Log("Was not able to restart application");
        }
    }

    private ContextWrapper getInstance() {
        return this;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        this.uiHelper.saveToBundle(outState);
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        this.uiHelper.restoreFromBundle(this, savedInstanceState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        Log.Log("Low memory detected ...");
        super.onLowMemory();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        CRun run = this.app.run;
        if (run != null && run.rhNObjects != 0) {
            int cptObject = run.rhNObjects;
            CObject[] localObjectList = run.rhObjectList;
            for (CObject object : localObjectList) {
                if (object != null && (object instanceof CExtension)) {
                    ((CExtension) object).ext.onNewIntent(intent);
                    cptObject--;
                }
                if (cptObject == 0) {
                    return;
                }
            }
        }
    }

    public static void ClearAppCache(Context context) {
        try {
            File dir = context.getCacheDir();
            if (dir != null && dir.isDirectory() && deleteDir(dir)) {
                Log.Log("Cache destroyed ...");
            }
        } catch (Exception e) {
            Log.Log("Problem when destroying the Cache ...");
        }
    }

    public static boolean deleteDir(File dir) {
        String[] children;
        if (dir == null || !dir.isDirectory() || (children = dir.list()) == null) {
            return false;
        }
        for (String child : children) {
            if (child != null) {
                boolean success = deleteDir(new File(dir, child));
                if (!success) {
                    return false;
                }
            }
        }
        return dir.delete();
    }

    public int getResourceID(String name) {
        String p = getClass().getPackage().getName();
        int id = getResources().getIdentifier(name, null, p);
        Log.Log("getResourceID for " + name + ", package " + p + ": " + id);
        if (this.obbAvailable || this.assetsAvailable || id > 0) {
            return id;
        }
        throw new AssertionError();
    }

    public int getStringResourceByName(String string) {
        int id = getResIdByName(this, string, TypedValues.Custom.S_STRING);
        if (this.obbAvailable || this.assetsAvailable || id > 0) {
            return id;
        }
        throw new AssertionError();
    }

    public int getIDsByName(String name) {
        Field field;
        try {
            Class<?> classIDs = Class.forName(getPackageName() + ".R$id");
            if (classIDs == null || (field = classIDs.getField(name)) == null) {
                return -1;
            }
            int id = field.getInt(null);
            return id;
        } catch (Exception e) {
            Log.Log("Error " + e.toString());
            return 0;
        }
    }

    public int getGenericIDsByName(String location, String name) {
        Field field;
        try {
            Class<?> classID = Class.forName(inst.getPackageName() + location);
            if (classID == null || (field = classID.getField(name)) == null) {
                return -1;
            }
            int id = field.getInt(null);
            return id;
        } catch (Exception e) {
            Log.Log("Error " + e.toString());
            return -1;
        }
    }

    public void runOnRuntimeThread(Runnable r) {
        synchronized (this.toRun) {
            inst.toRun.add(r);
        }
    }

    private void fillOptionsMenu(Menu menu) {
        if (this.app.androidMenu != null && this.app.androidMenu.length > 0) {
            Log.Log("Options menu not handled by an extension - using app menu (" + this.app.androidMenu.length + " options)");
            SubMenu subMenu = null;
            if ((this.app.gaFlags & 2) == 0 && !this.menuMode) {
                if (this.MenuActionBar == null) {
                    subMenu = menu.addSubMenu(0, 1, 0, "").setIcon(getResourceID("drawable/ic_more_vert_white"));
                } else {
                    subMenu = menu.addSubMenu(0, 1, 0, "").setIcon(getSpecialID(this.MenuActionBar));
                }
                subMenu.getItem().setShowAsAction(2);
            }
            for (int i = 0; i < this.app.androidMenu.length; i++) {
                CRunApp.MenuEntry entry = this.app.androidMenu[i];
                if ((this.app.gaFlags & 2) == 0 && !this.menuMode) {
                    entry.item = subMenu.add(0, i, 0, entry.title);
                } else {
                    entry.item = menu.add(entry.title);
                }
                String resource = String.format(Locale.US, "drawable/optmenu%03d", Integer.valueOf(i));
                int resID = getResourceID(resource);
                Log.Log("Menu icon resource " + resource + " -> res ID " + resID);
                if ((this.app.gaFlags & 2) == 0 || this.menuMode) {
                    entry.item.setShowAsAction(2);
                }
                if (resID != -1) {
                    entry.item.setIcon(resID);
                }
                if (entry.disabled) {
                    entry.item.setEnabled(false);
                }
            }
            if ((this.app.gaFlags & 2) == 0 && !this.menuMode) {
                for (int i2 = 0; i2 < subMenu.size(); i2++) {
                    MenuItem item = subMenu.getItem(i2);
                    SpannableString spanItem = new SpannableString(subMenu.getItem(i2).getTitle().toString());
                    spanItem.setSpan(new ForegroundColorSpan(this.colorMenuItem | ViewCompat.MEASURED_STATE_MASK), 0, spanItem.length(), 18);
                    item.setTitle(spanItem);
                }
                return;
            }
            for (int i3 = 0; i3 < menu.size(); i3++) {
                MenuItem item2 = menu.getItem(i3);
                SpannableString spanItem2 = new SpannableString(menu.getItem(i3).getTitle().toString());
                spanItem2.setSpan(new ForegroundColorSpan(this.colorMenuItem | ViewCompat.MEASURED_STATE_MASK), 0, spanItem2.length(), 0);
                item2.setTitle(spanItem2);
            }
        }
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        if (this.disableMenuBehavior) {
            return false;
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        boolean display = false;
        CRun run = this.app.run;
        if (run == null) {
            if (targetApi <= 10 || this.app.androidMenu == null || this.app.androidMenu.length <= 0) {
                return false;
            }
            fillOptionsMenu(menu);
            return super.onCreateOptionsMenu(menu);
        }
        if (run.rhNObjects != 0) {
            int cptObject = run.rhNObjects;
            for (CObject object : run.rhObjectList) {
                if ((object instanceof CExtension) && ((CExtension) object).ext.onCreateOptionsMenu(menu) && !display) {
                    display = true;
                }
                cptObject--;
                if (cptObject == 0) {
                    break;
                }
            }
        }
        if (!display) {
            fillOptionsMenu(menu);
            return super.onCreateOptionsMenu(menu);
        }
        return display;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        for (CRunApp.MenuEntry entry : this.app.androidMenu) {
            if (entry != null) {
                if (entry.item == item) {
                    for (CRunAndroid obj : this.app.androidObjects) {
                        obj.menuItem = entry.id;
                        obj.menuItemEvent = obj.ho.getEventCount();
                        obj.ho.generateEvent(20, 0);
                        obj.anyMenuItemEvent = obj.ho.getEventCount();
                        obj.ho.generateEvent(21, 0);
                    }
                } else {
                    for (CRunAndroid obj2 : this.app.androidObjects) {
                        obj2.menuButtonEvent = obj2.ho.getEventCount();
                        obj2.ho.generateEvent(12, 0);
                    }
                }
            }
        }
        if (item != null && item.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(item);
    }

    public void HideKeyboard(View view, boolean bHide) {
        this.keyboardDetector.displayKeyboard(view, !bHide);
    }

    public static Object getBuildConfigValue(Context context, String fieldName) {
        try {
            Class<?> clazz = Class.forName(context.getPackageName() + ".BuildConfig");
            Field field = clazz.getField(fieldName);
            return field.get(null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
            Log.Log("Error: " + e.toString());
            return null;
        }
    }

    public void removeSplashScreen() {
        if (this.mSplashDialog != null) {
            this.mSplashDialog.dismiss();
            this.mSplashDialog = null;
            this.splashScreen = false;
        }
    }

    public void showSplashScreen() {
        Display display = inst.getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        int width = size.x;
        int height = size.y;
        this.mSplashDialog = new Dialog(new ContextThemeWrapper(this, R.style.Theme.DeviceDefault.NoActionBar.Fullscreen), getResourceID("style/splashscreen"));
        this.mSplashDialog.requestWindowFeature(11);
        this.mSplashDialog.setContentView(getResourceID("layout/fragment_splash_screen"));
        this.mSplashDialog.getWindow().setGravity(17);
        this.mSplashDialog.getWindow().setFlags(8, 8);
        this.mSplashDialog.getWindow().getDecorView().setSystemUiVisibility(5894);
        this.mSplashDialog.getWindow().setLayout(width + 30, height + 30);
        this.mSplashDialog.setCancelable(false);
        this.mSplashDialog.show();
        this.mSplashDialog.getWindow().setBackgroundDrawable(null);
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() { // from class: Runtime.MMFRuntime.5
            @Override // java.lang.Runnable
            public void run() {
                MMFRuntime.this.removeSplashScreen();
            }
        }, this.splashTimeout);
    }

    public static String getExpansionAPKFileName(Context c, boolean mainFile, int versionCode) {
        return (mainFile ? "main." : "patch.") + versionCode + "." + c.getPackageName() + ".obb";
    }

    public static String generateSaveFileName(Context c, String fileName) {
        String path = getSaveFilePath(c) + File.separator + fileName;
        return path;
    }

    public static String getSaveFilePath(Context c) {
        inst.getApplicationContext().getExternalFilesDir(null);
        String path = c.getObbDir().getAbsolutePath();
        return path;
    }

    public static boolean doesFileExist(Context c, String fileName, long fileSize, boolean deleteFileOnMismatch) {
        File fileForNewFile = new File(generateSaveFileName(c, fileName));
        if (!fileForNewFile.exists()) {
            return false;
        }
        if (fileForNewFile.length() == fileSize) {
            return true;
        }
        if (deleteFileOnMismatch) {
            fileForNewFile.delete();
            return false;
        }
        return false;
    }

    public boolean expansionFileDelivered(boolean mIsMain, int mFileVersion, long mFileSize) {
        if (mFileSize == 0) {
            return false;
        }
        if (this.enabled_obb) {
            String fileName = getExpansionAPKFileName(this, mIsMain, mFileVersion);
            return doesFileExist(this, fileName, mFileSize, false);
        }
        PermissionsHelper.getInstance().requestPermissionsIfNecessaryForResult(this, PERMISSIONS_REQUEST_API23, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, new PermissionsResultAction() { // from class: Runtime.MMFRuntime.6
            @Override // Runtime.PermissionsResultAction
            public void onGranted() {
                MMFRuntime.this.enabled_obb = true;
                if (MMFRuntime.this.app.run == null) {
                    if (MMFRuntime.this.receiver != null) {
                        MMFRuntime.this.unregisterReceiver(MMFRuntime.this.receiver);
                        MMFRuntime.this.receiver = null;
                    }
                    if (MMFRuntime.OUYA && MMFRuntime.this.ouyareceiver != null) {
                        MMFRuntime.this.unregisterReceiver(MMFRuntime.this.ouyareceiver);
                        MMFRuntime.this.ouyareceiver = null;
                    }
                    MMFRuntime.doRestart();
                }
            }

            @Override // Runtime.PermissionsResultAction
            public void onDenied(String permission) {
                MMFRuntime.this.enabled_obb = false;
                if (!MMFRuntime.this.enabled_obb) {
                    MMFRuntime.this.app.hdr2Options |= 1024;
                    MMFRuntime.this.sendBack();
                    MMFRuntime.this.finish();
                    MMFRuntime.this.die();
                }
            }
        });
        return false;
    }

    public AssetFileDescriptor getAssetFromOBB(String resource) {
        if (this.obbAvailable) {
            try {
                ZipResourceFile expansionFile = APKExpansionSupport.getAPKExpansionZipFile(this, this.obbMainVersion, this.obbPatchVersion);
                if (expansionFile != null) {
                    return expansionFile.getAssetFileDescriptor(resource);
                }
                return null;
            } catch (Exception e) {
                if (isDebuggable) {
                    e.printStackTrace();
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public InputStream getInputStreamFromOBB(String resource) {
        if (this.obbAvailable) {
            try {
                ZipResourceFile expansionFile = APKExpansionSupport.getAPKExpansionZipFile(this, this.obbMainVersion, this.obbPatchVersion);
                if (expansionFile != null) {
                    return expansionFile.getInputStream(resource);
                }
                return null;
            } catch (Exception e) {
                if (isDebuggable) {
                    e.printStackTrace();
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public AssetFileDescriptor getSoundFromOBB(String resource) {
        String[] snd_ext = {".mp3", ".wav", ".ogg", ".flac", ".mid"};
        for (String s : snd_ext) {
            AssetFileDescriptor fd = inst.getAssetFromOBB(resource + s);
            if (fd != null) {
                return fd;
            }
        }
        return null;
    }

    public AssetFileDescriptor getSoundFromAssets(String resource) {
        AssetFileDescriptor fd;
        try {
            if (this.assetsList == null) {
                AssetManager assetFiles = getAssets();
                this.assetsList = assetFiles.list("");
            }
            if (this.assetsList == null) {
                String[] snd_ext = {".mp3", ".wav", ".ogg", ".flac", ".mid"};
                for (String str : snd_ext) {
                    AssetFileDescriptor fd2 = inst.getResources().getAssets().openFd(resource + str);
                    if (fd2 != null) {
                        return fd2;
                    }
                }
                return null;
            }
            for (String s : this.assetsList) {
                if (s.startsWith(resource) && (fd = inst.getResources().getAssets().openFd(s)) != null) {
                    return fd;
                }
            }
            return null;
        } catch (IOException e) {
            if (!(e instanceof FileNotFoundException)) {
                Log.Log(String.format("Problem getting sound from assets error: %s", e));
                return null;
            }
            return null;
        }
    }

    public void doFinish() {
        finish();
        Runtime.getRuntime().exit(0);
    }

    private int getSpecialID(String res) {
        if (res.contains("android.") && res.contains("drawable.")) {
            try {
                String resource = res.substring(res.lastIndexOf(".") + 1);
                int id = inst.getResources().getIdentifier(resource, "drawable", "android");
                return id;
            } catch (Exception e) {
                return 0;
            }
        }
        if (res.contains("drawable.")) {
            try {
                String resource2 = res.substring(res.lastIndexOf(".") + 1);
                int id2 = getResIdByName(this, resource2, "drawable");
                return id2;
            } catch (Exception e2) {
                return 0;
            }
        }
        return getResourceID(res);
    }

    public static int getResIdByName(Context context, String resName, String resType) {
        return context.getResources().getIdentifier(resName, resType, context.getPackageName());
    }

    private boolean isClass(String className) {
        try {
            Class.forName(className);
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    void startGoogleApiClient(boolean bEmail) {
        try {
            Class<?>[] clsArr = {Activity.class, Boolean.TYPE};
            Class<?> c = Class.forName("com.clickteam.special.CTSignInClient");
            if (c != null) {
                Constructor<?> co = c.getConstructor(clsArr);
                co.newInstance(this, Boolean.valueOf(bEmail));
            }
        } catch (Exception e) {
            Log.Log("Error: " + e.toString());
        }
    }
}
