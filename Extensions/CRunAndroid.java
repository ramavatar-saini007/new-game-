package Extensions;

import Actions.CActExtension;
import Application.CRunApp;
import Banks.CImage;
import Conditions.CCndExtension;
import Expressions.CValue;
import OpenGL.GLRenderer;
import RunLoop.CCreateObjectInfo;
import Runtime.MMFRuntime;
import Runtime.PermissionsResultAction;
import Runtime.SurfaceView;
import Services.CBinaryFile;
import Services.CFile;
import Services.CServices;
import android.app.KeyguardManager;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.input.InputManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.os.Vibrator;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.InputDevice;
import android.view.View;
import android.view.WindowManager;
import androidx.core.content.FileProvider;
import androidx.core.view.InputDeviceCompat;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class CRunAndroid extends CRunExtension {
    private boolean IsControllerDPAD;
    private boolean IsControllerGamepad;
    private boolean IsControllerJoystick;
    private boolean enabled_account;
    private boolean enabled_state;
    private boolean expression_request;
    private InputManager inputManager;
    Intent intentIn;
    Intent intentOut;
    Map<String, BroadcastReceiver> intentsIn;
    private int lastId;
    public int lastKeyPressed;
    String logTag;
    public String menuItem;
    private List<String> perms;
    String deviceID = "";
    String google_email = "";
    private KeyguardManager keyguardManager = null;
    private KeyguardManager.KeyguardLock lock = null;
    private int controllerQty = 0;
    private InputManager.InputDeviceListener inputDevListener = new InputManager.InputDeviceListener() { // from class: Extensions.CRunAndroid.1
        @Override // android.hardware.input.InputManager.InputDeviceListener
        public void onInputDeviceAdded(int id) {
            CRunAndroid.this.CheckForInputDevices(id, 1);
        }

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public void onInputDeviceRemoved(int id) {
            CRunAndroid.this.CheckForInputDevices(id, -1);
        }

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public void onInputDeviceChanged(int id) {
            CRunAndroid.this.CheckForInputDevices(id, 0);
        }
    };
    public int menuButtonEvent = -1;
    public int backButtonEvent = -1;
    public int intentEvent = -1;
    public int anyIntentEvent = -1;
    public int menuItemEvent = -1;
    public int anyMenuItemEvent = -1;
    public int asyncLoadCompleteEvent = -1;
    public int asyncLoadFailedEvent = -1;
    private CValue expRet = new CValue(0);

    public TelephonyManager getTelephonyManager() {
        return (TelephonyManager) MMFRuntime.inst.getSystemService("phone");
    }

    public ConnectivityManager getConnectivityManager() {
        return (ConnectivityManager) MMFRuntime.inst.getSystemService("connectivity");
    }

    public Vibrator getVibrator() {
        return (Vibrator) MMFRuntime.inst.getSystemService("vibrator");
    }

    public NetworkInfo getActiveNetworkInfo() {
        return getConnectivityManager().getActiveNetworkInfo();
    }

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return 34;
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        this.intentOut = new Intent();
        this.intentsIn = new HashMap();
        this.logTag = this.ho.getApplication().appName;
        this.ho.getApplication().androidObjects.add(this);
        this.enabled_state = false;
        this.enabled_account = false;
        this.perms = new ArrayList();
        if (MMFRuntime.inst.hasManifestPermission("android.permission.READ_PHONE_STATE")) {
            this.perms.add("android.permission.READ_PHONE_STATE");
        }
        if (MMFRuntime.inst.hasManifestPermission("android.permission.GET_ACCOUNTS")) {
            this.perms.add("android.permission.GET_ACCOUNTS");
        }
        if (!this.perms.isEmpty()) {
            this.enabled_state = MMFRuntime.inst.hasPermissionGranted("android.permission.READ_PHONE_STATE");
            this.enabled_account = MMFRuntime.inst.hasPermissionGranted("android.permission.GET_ACCOUNTS");
        }
        this.IsControllerGamepad = false;
        this.IsControllerJoystick = false;
        this.IsControllerDPAD = false;
        this.inputManager = (InputManager) MMFRuntime.inst.getSystemService("input");
        this.inputManager.registerInputDeviceListener(this.inputDevListener, null);
        this.google_email = "";
        this.deviceID = "";
        this.lastId = -1;
        return true;
    }

    @Override // Extensions.CRunExtension
    public void destroyRunObject(boolean bFast) {
        this.ho.getApplication().androidObjects.remove(this);
        for (BroadcastReceiver receiver : this.intentsIn.values()) {
            MMFRuntime.inst.unregisterReceiver(receiver);
        }
        this.intentsIn.clear();
        if (this.inputManager != null) {
            this.inputManager.unregisterInputDeviceListener(this.inputDevListener);
        }
    }

    @Override // Extensions.CRunExtension
    public int handleRunObject() {
        if (!this.perms.isEmpty()) {
            String[] permissions = new String[this.perms.size()];
            this.perms.toArray(permissions);
            MMFRuntime.inst.askForPermission(permissions, new PermissionsResultAction() { // from class: Extensions.CRunAndroid.2
                @Override // Runtime.PermissionsResultAction
                public void onGranted() {
                    if (MMFRuntime.inst.hasManifestPermission("android.permission.READ_PHONE_STATE")) {
                        CRunAndroid.this.getPhoneID();
                        CRunAndroid.this.enabled_state = true;
                    }
                    if (MMFRuntime.inst.hasManifestPermission("android.permission.GET_ACCOUNTS")) {
                        CRunAndroid.this.getAccountEmail();
                        CRunAndroid.this.enabled_account = true;
                    }
                }

                @Override // Runtime.PermissionsResultAction
                public void onDenied(String permission) {
                    Log.d(CRunAndroid.this.logTag, "Phone Status permission non granted...");
                    CRunAndroid.this.enabled_account = CRunAndroid.this.enabled_state = false;
                }
            });
        }
        CheckForInputDevices(-1, 0);
        return 2;
    }

    @Override // Extensions.CRunExtension
    public void onNewIntent(Intent intent) {
        if (intent != null) {
            this.intentIn = intent;
            this.intentEvent = this.ho.getEventCount();
            this.ho.generateEvent(18, 0);
            this.anyIntentEvent = this.ho.getEventCount();
            this.ho.generateEvent(19, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPhoneID() {
        this.enabled_state = true;
        this.deviceID = getThisPhoneId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAccountEmail() {
        this.enabled_account = true;
        this.google_email = getEmail();
    }

    @Override // Extensions.CRunExtension
    public void continueRunObject() {
        CheckForInputDevices(-1, 0);
    }

    @Override // Extensions.CRunExtension
    public boolean condition(int num, CCndExtension cnd) {
        switch (num) {
            case 0:
                return GLRenderer.inst.gpuVendor.compareTo("Android") != 0;
            case 1:
                TelephonyManager tm = getTelephonyManager();
                if (tm == null) {
                    return false;
                }
                return tm.isNetworkRoaming();
            case 2:
                return false;
            case 3:
                try {
                    return getActiveNetworkInfo().isConnected();
                } catch (Throwable th) {
                    return false;
                }
            case 4:
                if (MMFRuntime.inst.batteryReceived) {
                    return MMFRuntime.inst.batteryPlugged == 1 || MMFRuntime.inst.batteryPlugged == 2;
                }
                return false;
            case 5:
                return MMFRuntime.inst.batteryReceived && MMFRuntime.inst.batteryPlugged == 1;
            case 6:
                return MMFRuntime.inst.batteryReceived && MMFRuntime.inst.batteryPlugged == 2;
            case 7:
                return MMFRuntime.inst.batteryReceived && MMFRuntime.inst.batteryStatus == 2;
            case 8:
                return MMFRuntime.inst.batteryReceived && MMFRuntime.inst.batteryStatus == 3;
            case 9:
                return MMFRuntime.inst.batteryReceived && MMFRuntime.inst.batteryStatus == 5;
            case 10:
                return this.ho.getEventCount() == this.backButtonEvent;
            case 11:
                return false;
            case 12:
                return this.ho.getEventCount() == this.menuButtonEvent;
            case 13:
                return MMFRuntime.rooted;
            case 14:
                BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
                return adapter != null && adapter.isEnabled();
            case 15:
                return this.rh.rhApp.keyBuffer[4] != 0;
            case 16:
                return this.rh.rhApp.keyBuffer[82] != 0;
            case 17:
                int keyCode = cnd.getParamExpression(this.rh, 0);
                return keyCode >= 0 && keyCode < this.rh.rhApp.keyBuffer.length && this.rh.rhApp.keyBuffer[keyCode] != 0;
            case 18:
                return this.intentIn != null && this.intentIn.getAction() != null && this.intentIn.getAction().contentEquals(cnd.getParamExpString(this.rh, 0)) && this.ho.getEventCount() == this.intentEvent;
            case 19:
                return this.intentIn != null && this.ho.getEventCount() == this.anyIntentEvent;
            case 20:
                return this.ho.getEventCount() == this.menuItemEvent && this.menuItem.compareToIgnoreCase(cnd.getParamExpString(this.rh, 0)) == 0;
            case 21:
                return this.ho.getEventCount() == this.anyMenuItemEvent;
            case 22:
                return true;
            case 23:
                return true;
            case 24:
                return MMFRuntime.inst.keyBoardOn;
            case 25:
                String p0 = cnd.getParamExpString(this.rh, 0);
                return MMFRuntime.inst.hasPermissionGranted(p0);
            case 26:
                return this.IsControllerGamepad;
            case 27:
                return this.IsControllerJoystick;
            case 28:
                return this.IsControllerDPAD;
            case 29:
                String p1 = cnd.getParamExpString(this.rh, 0);
                return MMFRuntime.inst.hasPermissionDenied(p1);
            case 30:
                String p2 = cnd.getParamExpString(this.rh, 0);
                return MMFRuntime.inst.hasPermissionBlocked(p2);
            case 31:
                return MMFRuntime.inst.hasManagerStoragePermission();
            case 32:
            case 33:
                int Id = cnd.getParamExpression(this.rh, 0);
                return Id == this.lastId;
            default:
                return false;
        }
    }

    private static boolean isOnWIFI() {
        ConnectivityManager cm = (ConnectivityManager) MMFRuntime.inst.getSystemService("connectivity");
        if (cm != null) {
            try {
                if (Build.VERSION.SDK_INT < 28) {
                    NetworkInfo networkInfo = cm.getActiveNetworkInfo();
                    return networkInfo != null && networkInfo.getType() == 1;
                }
                NetworkCapabilities capabilities = cm.getNetworkCapabilities(cm.getActiveNetwork());
                if (capabilities != null) {
                    return capabilities.hasTransport(1);
                }
            } catch (Exception e) {
                Log.e("isOnWIFI", "Error checking network type", e);
            }
        }
        Log.w("isOnWIFI", "Connectivity Manager is null or no active network");
        return false;
    }

    private void galleryAddPic(String file) {
        Uri contentUri;
        Intent mediaScanIntent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        File f = new File(file);
        if (Build.VERSION.SDK_INT < 24) {
            contentUri = Uri.fromFile(f);
        } else {
            Context context = MMFRuntime.inst.getApplicationContext();
            contentUri = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".provider", f);
        }
        mediaScanIntent.setData(contentUri);
        mediaScanIntent.addFlags(1);
        MMFRuntime.inst.sendBroadcast(mediaScanIntent);
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
        switch (num) {
            case 0:
                Log.d(this.logTag, act.getParamExpString(this.rh, 0));
                break;
            case 1:
                Log.e(this.logTag, act.getParamExpString(this.rh, 0));
                break;
            case 2:
                Log.i(this.logTag, act.getParamExpString(this.rh, 0));
                break;
            case 3:
                Log.v(this.logTag, act.getParamExpString(this.rh, 0));
                break;
            case 4:
                Log.w(this.logTag, act.getParamExpString(this.rh, 0));
                break;
            case 5:
                this.logTag = act.getParamExpString(this.rh, 0);
                break;
            case 6:
                MMFRuntime.inst.runOnUiThread(new Runnable() { // from class: Extensions.CRunAndroid.3
                    @Override // java.lang.Runnable
                    public void run() {
                        MMFRuntime.inst.getWindow().addFlags(128);
                        if (SurfaceView.inst != null) {
                            SurfaceView.inst.setKeepScreenOn(true);
                        }
                    }
                });
                break;
            case 7:
                MMFRuntime.inst.runOnUiThread(new Runnable() { // from class: Extensions.CRunAndroid.4
                    @Override // java.lang.Runnable
                    public void run() {
                        MMFRuntime.inst.getWindow().clearFlags(128);
                    }
                });
                break;
            case 8:
                MMFRuntime.inst.runOnUiThread(new Runnable() { // from class: Extensions.CRunAndroid.5
                    @Override // java.lang.Runnable
                    public void run() {
                        MMFRuntime.inst.uiHelper.hideStatusBar(true);
                    }
                });
                break;
            case 9:
                MMFRuntime.inst.runOnUiThread(new Runnable() { // from class: Extensions.CRunAndroid.6
                    @Override // java.lang.Runnable
                    public void run() {
                        MMFRuntime.inst.uiHelper.showStatusBar(true);
                    }
                });
                break;
            case 10:
                try {
                    String url = act.getParamExpString(this.rh, 0);
                    if (!url.contains("://")) {
                        url = "http://" + url;
                    }
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
                    MMFRuntime.inst.startActivity(intent);
                } catch (Throwable th) {
                    return;
                }
                break;
            case 11:
                try {
                    String action = act.getParamExpString(this.rh, 0);
                    if (!action.isEmpty()) {
                        this.intentOut.setAction(action);
                    }
                    String data = act.getParamExpString(this.rh, 1);
                    if (!data.isEmpty()) {
                        this.intentOut.setData(Uri.parse(data));
                    }
                    MMFRuntime.inst.startActivity(this.intentOut);
                } catch (Throwable e) {
                    Log.e(CImage.TAG, "Error starting intent: " + e.toString());
                }
                this.intentOut = null;
                this.intentOut = new Intent();
                break;
            case 12:
                Vibrator vi = getVibrator();
                if (vi != null && MMFRuntime.inst.hasManifestPermission("android.permission.VIBRATE")) {
                    vi.vibrate(act.getParamExpression(this.rh, 0));
                    break;
                }
                break;
            case 13:
                MMFRuntime.inst.HideKeyboard(null, false);
                break;
            case 14:
                MMFRuntime.inst.HideKeyboard(null, true);
                break;
            case 15:
                this.intentOut.addCategory(act.getParamExpString(this.rh, 0));
                break;
            case 16:
                this.intentOut.putExtra(act.getParamExpString(this.rh, 0), act.getParamExpString(this.rh, 1));
                break;
            case 17:
                this.intentOut.putExtra(act.getParamExpString(this.rh, 0), act.getParamExpression(this.rh, 1) != 0);
                break;
            case 18:
                this.intentOut.putExtra(act.getParamExpString(this.rh, 0), act.getParamExpression(this.rh, 1));
                break;
            case 19:
                try {
                    String action2 = act.getParamExpString(this.rh, 0);
                    if (this.intentsIn.get(action2) == null) {
                        BroadcastReceiver receiver = new BroadcastReceiver() { // from class: Extensions.CRunAndroid.7
                            @Override // android.content.BroadcastReceiver
                            public void onReceive(Context context, Intent intent2) {
                                CRunAndroid.this.intentIn = intent2;
                                CRunAndroid.this.intentEvent = CRunAndroid.this.ho.getEventCount();
                                CRunAndroid.this.ho.generateEvent(18, 0);
                                CRunAndroid.this.anyIntentEvent = CRunAndroid.this.ho.getEventCount();
                                CRunAndroid.this.ho.generateEvent(19, 0);
                                CRunAndroid.this.intentIn = null;
                            }
                        };
                        if (Build.VERSION.SDK_INT >= 26) {
                            MMFRuntime.inst.registerReceiver(receiver, new IntentFilter(action2), 4);
                        } else {
                            MMFRuntime.inst.registerReceiver(receiver, new IntentFilter(action2));
                        }
                        this.intentsIn.put(action2, receiver);
                    }
                } catch (Exception e2) {
                    return;
                }
                break;
            case 20:
                BroadcastReceiver removed = this.intentsIn.remove(act.getParamExpString(this.rh, 0));
                if (removed != null) {
                    MMFRuntime.inst.unregisterReceiver(removed);
                }
                break;
            case 21:
                try {
                    String action3 = act.getParamExpString(this.rh, 0);
                    if (!action3.isEmpty()) {
                        this.intentOut.setAction(action3);
                    }
                    String data2 = act.getParamExpString(this.rh, 1);
                    if (!data2.isEmpty()) {
                        this.intentOut.setData(Uri.parse(data2));
                    }
                    MMFRuntime.inst.startActivity(Intent.createChooser(this.intentOut, act.getParamExpString(this.rh, 2)));
                } catch (Throwable e3) {
                    Log.e(CImage.TAG, "Error starting intent: " + e3.toString());
                }
                this.intentOut = null;
                this.intentOut = new Intent();
                break;
            case 22:
                String id = act.getParamExpString(this.rh, 0);
                if (this.rh.rhApp.androidMenu != null) {
                    for (CRunApp.MenuEntry item : this.rh.rhApp.androidMenu) {
                        if (item.id.equalsIgnoreCase(id)) {
                            item.disabled = false;
                            MMFRuntime.inst.invalidateOptionsMenu();
                        }
                        break;
                    }
                    MMFRuntime.inst.invalidateOptionsMenu();
                    break;
                }
                break;
            case 23:
                String id2 = act.getParamExpString(this.rh, 0);
                if (this.rh.rhApp.androidMenu != null) {
                    for (CRunApp.MenuEntry item2 : this.rh.rhApp.androidMenu) {
                        if (item2.id.equalsIgnoreCase(id2)) {
                            item2.disabled = true;
                            MMFRuntime.inst.invalidateOptionsMenu();
                        }
                        break;
                    }
                    MMFRuntime.inst.invalidateOptionsMenu();
                    break;
                }
                break;
            case 24:
                MMFRuntime.inst.runOnUiThread(new Runnable() { // from class: Extensions.CRunAndroid.8
                    @Override // java.lang.Runnable
                    public void run() {
                        MMFRuntime.inst.uiHelper.showActionBar(true);
                    }
                });
                break;
            case 25:
                MMFRuntime.inst.runOnUiThread(new Runnable() { // from class: Extensions.CRunAndroid.9
                    @Override // java.lang.Runnable
                    public void run() {
                        MMFRuntime.inst.uiHelper.hideActionBar(true);
                    }
                });
                break;
            case 26:
                MMFRuntime.inst.runOnUiThread(new Runnable() { // from class: Extensions.CRunAndroid.10
                    @Override // java.lang.Runnable
                    public void run() {
                        MMFRuntime.isShortOut = true;
                        MMFRuntime.inst.setRequestedOrientation(0);
                    }
                });
                break;
            case 27:
                MMFRuntime.inst.runOnUiThread(new Runnable() { // from class: Extensions.CRunAndroid.11
                    @Override // java.lang.Runnable
                    public void run() {
                        MMFRuntime.isShortOut = true;
                        MMFRuntime.inst.setRequestedOrientation(1);
                    }
                });
                break;
            case 28:
                final String filename = act.getParamExpString(this.rh, 0);
                if (!filename.isEmpty()) {
                    if (CServices.allowWriteFileMode(filename)) {
                        CaptureFromScreen(filename, 0, 0, -1, -1);
                    } else {
                        MMFRuntime.inst.askForPermission(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, new PermissionsResultAction() { // from class: Extensions.CRunAndroid.12
                            @Override // Runtime.PermissionsResultAction
                            public void onGranted() {
                                CRunAndroid.this.CaptureFromScreen(filename, 0, 0, -1, -1);
                            }

                            @Override // Runtime.PermissionsResultAction
                            public void onDenied(String permission) {
                                Log.d(CImage.TAG, "Storage permissions non granted...");
                            }
                        });
                    }
                }
                break;
            case 29:
                MMFRuntime.inst.runOnUiThread(new Runnable() { // from class: Extensions.CRunAndroid.13
                    @Override // java.lang.Runnable
                    public void run() {
                        MMFRuntime.inst.invalidateOptionsMenu();
                        SystemClock.sleep(100L);
                        MMFRuntime.inst.openOptionsMenu();
                    }
                });
                break;
            case 30:
                if (MMFRuntime.inst.hasManifestPermission("android.permission.DISABLE_KEYGUARD")) {
                    if (this.keyguardManager == null) {
                        this.keyguardManager = (KeyguardManager) MMFRuntime.inst.getSystemService("keyguard");
                        if (this.lock == null) {
                            this.lock = this.keyguardManager.newKeyguardLock("ALARM_RECEIVE");
                        }
                    }
                    if (this.lock != null) {
                        this.lock.disableKeyguard();
                    }
                    break;
                }
                break;
            case 31:
                if (MMFRuntime.inst.hasManifestPermission("android.permission.DISABLE_KEYGUARD")) {
                    if (this.keyguardManager == null) {
                        this.keyguardManager = (KeyguardManager) MMFRuntime.inst.getSystemService("keyguard");
                        if (this.lock == null) {
                            this.lock = this.keyguardManager.newKeyguardLock("ALARM_RECEIVE");
                        }
                    }
                    if (this.lock != null) {
                        this.lock.reenableKeyguard();
                    }
                    break;
                }
                break;
            case 32:
                MMFRuntime.inst.runOnUiThread(new Runnable() { // from class: Extensions.CRunAndroid.14
                    @Override // java.lang.Runnable
                    public void run() {
                        MMFRuntime.inst.sendBack();
                    }
                });
                break;
            case 33:
            case 34:
                MMFRuntime.inst.hideBar = false;
                MMFRuntime.inst.uiHelper.showNavigationBar(true);
                break;
            case 35:
                MMFRuntime.inst.hideBar = true;
                MMFRuntime.inst.uiHelper.hideNavigationBar(true);
                break;
            case 36:
                this.intentOut.setType(act.getParamExpString(this.rh, 0));
                break;
            case 37:
                MMFRuntime.inst.app.hdr2Options &= -1025;
                break;
            case 38:
                MMFRuntime.inst.app.hdr2Options |= 1024;
                break;
            case 39:
                if (act.getParamExpression(this.rh, 0) > 0) {
                    MMFRuntime.inst.charSet = CFile.charset;
                } else {
                    MMFRuntime.inst.charSet = CFile.charsetU8;
                }
                break;
            case 40:
                this.intentOut.putExtra(act.getParamExpString(this.rh, 0), Uri.parse(act.getParamExpString(this.rh, 1)));
                break;
            case 41:
                final String filename2 = act.getParamExpString(this.rh, 0);
                final int x = act.getParamExpression(this.rh, 1);
                final int y = act.getParamExpression(this.rh, 2);
                final int w = act.getParamExpression(this.rh, 3);
                final int h = act.getParamExpression(this.rh, 4);
                if (w + x <= this.ho.hoAdRunHeader.rhLevelSx && w >= 0) {
                    if (x >= 0) {
                        if (h + y <= this.ho.hoAdRunHeader.rhLevelSy && h >= 0) {
                            if (y >= 0 && !filename2.isEmpty()) {
                                if (CServices.allowWriteFileMode(filename2)) {
                                    CaptureFromScreen(filename2, x, y, w, h);
                                } else {
                                    MMFRuntime.inst.askForPermission(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, new PermissionsResultAction() { // from class: Extensions.CRunAndroid.15
                                        @Override // Runtime.PermissionsResultAction
                                        public void onGranted() {
                                            CRunAndroid.this.CaptureFromScreen(filename2, x, y, w, h);
                                        }

                                        @Override // Runtime.PermissionsResultAction
                                        public void onDenied(String permission) {
                                            Log.d(CImage.TAG, "Storage permissions non granted...");
                                        }
                                    });
                                }
                            }
                        }
                    }
                }
                break;
            case 42:
                this.IsControllerGamepad = false;
                this.IsControllerJoystick = false;
                this.IsControllerDPAD = false;
                CheckForInputDevices(-1, 0);
                break;
            case 43:
                MMFRuntime.inst.disableMenuBehavior = true;
                break;
            case 44:
                MMFRuntime.inst.disableMenuBehavior = false;
                break;
            case 45:
                final int var = act.getParamExpression(this.rh, 0);
                MMFRuntime.inst.runOnUiThread(new Runnable() { // from class: Extensions.CRunAndroid.16
                    @Override // java.lang.Runnable
                    public void run() {
                        if (var != 0) {
                            MMFRuntime.inst.uiHelper.turnOnImmersiveMode();
                        } else {
                            MMFRuntime.inst.uiHelper.turnOffImmersiveMode();
                        }
                    }
                });
                break;
            case 46:
                MMFRuntime.inst.getManagerStoragePermission();
                break;
            case 47:
                String permission = act.getParamExpString(this.rh, 0);
                final int id3 = act.getParamExpression(this.rh, 1);
                String[] permissions = permission.split("\\|");
                if (permissions.length > 0 && MMFRuntime.inst.hasManifestPermissions(permissions)) {
                    MMFRuntime.inst.askForPermission(permissions, new PermissionsResultAction() { // from class: Extensions.CRunAndroid.17
                        @Override // Runtime.PermissionsResultAction
                        public void onGranted() {
                            MMFRuntime.inst.runOnUiThread(new Runnable() { // from class: Extensions.CRunAndroid.17.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    CRunAndroid.this.lastId = id3;
                                    CRunAndroid.this.ho.pushEvent(32, 0);
                                }
                            });
                        }

                        @Override // Runtime.PermissionsResultAction
                        public void onDenied(String permission2) {
                            MMFRuntime.inst.runOnUiThread(new Runnable() { // from class: Extensions.CRunAndroid.17.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    CRunAndroid.this.lastId = id3;
                                    CRunAndroid.this.ho.pushEvent(33, 0);
                                }
                            });
                        }
                    });
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Extensions.CRunExtension
    public CValue expression(int i) {
        String absolutePath;
        String absolutePath2;
        switch (i) {
            case 0:
                this.expRet.forceString(GLRenderer.inst.gpu);
                break;
            case 1:
                this.expRet.forceString(GLRenderer.inst.gpuVendor);
                break;
            case 2:
                this.expRet.forceString(this.deviceID);
                break;
            case 3:
                TelephonyManager telephonyManager = getTelephonyManager();
                if (telephonyManager == null) {
                    this.expRet.forceString("");
                } else {
                    this.expRet.forceString(telephonyManager.getNetworkOperatorName().trim());
                }
                break;
            case 4:
                this.expRet.forceString("");
                break;
            case 5:
                this.expRet.forceString(this.ho.getApplication().appName);
                break;
            case 6:
                if (!MMFRuntime.inst.batteryReceived) {
                    this.expRet.forceInt(-1);
                } else {
                    this.expRet.forceDouble((MMFRuntime.inst.batteryLevel / MMFRuntime.inst.batteryScale) * 100.0f);
                }
                break;
            case 7:
                this.expRet.forceInt(this.ho.getApplication().gaCxWin);
                break;
            case 8:
                this.expRet.forceInt(this.ho.getApplication().gaCyWin);
                break;
            case 9:
                this.expRet.forceString(MMFRuntime.inst.getFilesDir().toString());
                break;
            case 10:
                this.expRet.forceString(this.rh.getTempPath());
                break;
            case 11:
                this.expRet.forceString("");
                break;
            case 12:
                this.expRet.forceString(MMFRuntime.inst.getClass().getName());
                break;
            case 13:
                this.expRet.forceString(Environment.getExternalStorageDirectory().toString());
                break;
            case 14:
                this.expRet.forceString(MMFRuntime.appVersion);
                break;
            case 15:
                this.expRet.forceString(MMFRuntime.version);
                break;
            case 16:
                this.expRet.forceInt(0);
                break;
            case 17:
                this.expRet.forceString(GLRenderer.inst.glVersion);
                break;
            case 18:
                if (this.intentIn == null || this.intentIn.getAction() == null) {
                    this.expRet.forceString("");
                } else {
                    this.expRet.forceString(this.intentIn.getAction());
                }
                break;
            case 19:
                if (this.intentIn == null || this.intentIn.getDataString() == null) {
                    this.expRet.forceString("");
                } else {
                    this.expRet.forceString(this.intentIn.getDataString());
                }
                break;
            case 20:
                String string = this.ho.getExpParam().getString();
                String stringExtra = null;
                if (this.intentIn != null) {
                    stringExtra = this.intentIn.getStringExtra(string);
                }
                this.expRet.forceString(stringExtra != null ? stringExtra : "");
                break;
            case 21:
                String string2 = this.ho.getExpParam().getString();
                if (this.intentIn == null) {
                    this.expRet.forceString("");
                } else {
                    this.expRet.forceInt(this.intentIn.getBooleanExtra(string2, false) ? 1 : 0);
                }
                break;
            case 22:
                String string3 = this.ho.getExpParam().getString();
                if (this.intentIn == null) {
                    this.expRet.forceInt(0);
                } else {
                    this.expRet.forceInt(this.intentIn.getIntExtra(string3, 0));
                }
                break;
            case 23:
                this.expRet.forceString(this.menuItem);
                break;
            case 24:
                this.expRet.forceInt(Build.VERSION.SDK_INT);
                break;
            case 25:
                this.expRet.forceString(Build.MANUFACTURER);
                break;
            case 26:
                this.expRet.forceString(Build.MODEL);
                break;
            case 27:
                this.expRet.forceString(Build.PRODUCT);
                break;
            case 28:
                String string4 = this.ho.getExpParam().getString();
                if (string4.equalsIgnoreCase("pictures")) {
                    absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath();
                } else if (string4.equalsIgnoreCase("movies")) {
                    absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES).getAbsolutePath();
                } else if (string4.equalsIgnoreCase("dcim")) {
                    absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath();
                } else if (string4.equalsIgnoreCase("documents")) {
                    absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath();
                } else if (string4.equalsIgnoreCase("videos")) {
                    absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES).getAbsolutePath();
                } else if (CServices.containsIgnoreCase(string4, "download")) {
                    absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
                } else if (string4.equalsIgnoreCase("music")) {
                    absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC).getAbsolutePath();
                } else {
                    absolutePath = "";
                }
                this.expRet.forceString(absolutePath);
                break;
            case 29:
                this.expRet.forceString(getManufacturerSerialNumber());
                break;
            case 30:
                this.expRet.forceString(this.google_email);
                break;
            case 31:
                String str = System.getenv("SECONDARY_STORAGE");
                if ((str == null || str.isEmpty()) && (str = System.getenv("EXTERNAL_SDCARD_STORAGE")) == null) {
                    str = "";
                }
                this.expRet.forceString(str);
                break;
            case 32:
                this.expRet.forceInt(this.lastKeyPressed);
                break;
            case 33:
                String string5 = this.ho.getExpParam().getString();
                try {
                    if (string5.equalsIgnoreCase("pictures")) {
                        absolutePath2 = MMFRuntime.inst.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath();
                    } else if (string5.equalsIgnoreCase("movies")) {
                        absolutePath2 = MMFRuntime.inst.getExternalFilesDir(Environment.DIRECTORY_MOVIES).getAbsolutePath();
                    } else if (string5.equalsIgnoreCase("dcim")) {
                        absolutePath2 = MMFRuntime.inst.getExternalFilesDir(Environment.DIRECTORY_DCIM).getAbsolutePath();
                    } else if (string5.equalsIgnoreCase("documents")) {
                        absolutePath2 = MMFRuntime.inst.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath();
                    } else if (string5.equalsIgnoreCase("videos")) {
                        absolutePath2 = MMFRuntime.inst.getExternalFilesDir(Environment.DIRECTORY_MOVIES).getAbsolutePath();
                    } else if (CServices.containsIgnoreCase(string5, "download")) {
                        absolutePath2 = MMFRuntime.inst.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
                    } else if (string5.equalsIgnoreCase("music")) {
                        absolutePath2 = MMFRuntime.inst.getExternalFilesDir(Environment.DIRECTORY_MUSIC).getAbsolutePath();
                    } else if (string5.equalsIgnoreCase("cache")) {
                        absolutePath2 = MMFRuntime.inst.getCacheDir().getPath();
                    } else {
                        absolutePath2 = MMFRuntime.inst.getExternalFilesDir(null).getAbsolutePath();
                    }
                } catch (Exception e) {
                    absolutePath2 = "";
                }
                this.expRet.forceString(absolutePath2);
                break;
            case 34:
                this.expRet.forceDouble(((WindowManager) MMFRuntime.inst.getSystemService("window")).getDefaultDisplay().getRefreshRate());
                break;
            default:
                this.expRet.forceInt(0);
                break;
        }
        return this.expRet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void CaptureFromScreen(String filename, int x, int y, int w, int h) {
        String filename2;
        int w2 = w;
        int h2 = h;
        int vx = (int) (MMFRuntime.inst.viewportX + (x * MMFRuntime.inst.scaleX));
        int vy = (int) (MMFRuntime.inst.viewportY + (y * MMFRuntime.inst.scaleY));
        int vw = (int) (w2 * MMFRuntime.inst.scaleX);
        int vh = (int) (h2 * MMFRuntime.inst.scaleY);
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        paint.setAntiAlias(true);
        View mView = MMFRuntime.inst.mainView;
        mView.setDrawingCacheEnabled(true);
        Bitmap originalBitmap = Bitmap.createBitmap(mView.getDrawingCache());
        mView.setDrawingCacheEnabled(false);
        if (w2 == -1) {
            vw = MMFRuntime.inst.currentWidth - (MMFRuntime.inst.viewportX * 2);
            w2 = (int) (vw / MMFRuntime.inst.scaleX);
        }
        if (h2 == -1) {
            vh = MMFRuntime.inst.currentHeight - (MMFRuntime.inst.viewportY * 2);
            h2 = (int) (vh / MMFRuntime.inst.scaleY);
        }
        Matrix matrix = new Matrix();
        matrix.postScale(1.0f / MMFRuntime.inst.scaleX, 1.0f / MMFRuntime.inst.scaleY);
        Bitmap scaledBitmap = Bitmap.createBitmap(originalBitmap, vx, vy, vw, vh, matrix, true);
        Bitmap surfaceBitmap = SurfaceView.inst.drawBitmap(x, y, w2, h2);
        float scale = (int) Math.min(2048.0f / w2, 2048.0f / h2);
        float canvasWidth = w2 * scale;
        float canvasHeight = h2 * scale;
        int w3 = (int) canvasWidth;
        int h3 = (int) canvasHeight;
        Bitmap bmOverlay = Bitmap.createBitmap(w3, h3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bmOverlay);
        canvas.drawBitmap(surfaceBitmap, (Rect) null, new RectF(0.0f, 0.0f, canvasWidth, canvasHeight), paint);
        canvas.drawBitmap(scaledBitmap, (Rect) null, new RectF(0.0f, 0.0f, canvasWidth, canvasHeight), paint);
        String[] filenameArray = filename.split("\\.");
        String extension = filenameArray[filenameArray.length - 1];
        if (extension == null) {
            filename2 = filename + ".jpg";
        } else {
            filename2 = extension.toLowerCase(Locale.US).contains("png") ? filename : filename;
        }
        new File(filename2);
        try {
            CServices.saveImage(MMFRuntime.inst, bmOverlay, filename2);
            try {
                galleryAddPic(filename2);
            } catch (IOException e) {
                e = e;
                Log.e(CImage.TAG, "Can't access file ...");
            }
        } catch (IOException e2) {
            e = e2;
        }
        bmOverlay.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void CheckForInputDevices(int id, int mode) {
        int nGamepad = 0;
        int nJoystick = 0;
        int nDPAD = 0;
        int[] deviceIds = InputDevice.getDeviceIds();
        for (int deviceId : deviceIds) {
            InputDevice dev = InputDevice.getDevice(deviceId);
            if (dev != null && !dev.isVirtual()) {
                String controllerName = dev.getName().toLowerCase(Locale.ENGLISH);
                Log.v(CImage.TAG, "name: " + controllerName + " hasSources: " + Integer.toHexString(dev.getSources()));
                if (controllerName.contains("roller") || controllerName.contains("pad") || controllerName.contains("joystick") || controllerName.contains("virtual") || controllerName.contains("razer") || controllerName.contains("nintendo")) {
                    int sources = dev.getSources();
                    if ((sources & InputDeviceCompat.SOURCE_GAMEPAD) == 1025) {
                        nGamepad++;
                    }
                    if ((sources & InputDeviceCompat.SOURCE_JOYSTICK) == 16777232) {
                        nJoystick++;
                    }
                    if ((sources & InputDeviceCompat.SOURCE_DPAD) == 513) {
                        nDPAD++;
                    }
                }
            }
        }
        this.IsControllerGamepad = nGamepad > 0;
        this.IsControllerJoystick = nJoystick > 0;
        this.IsControllerDPAD = nDPAD > 0;
        if (MMFRuntime.FIRETV || MMFRuntime.OUYA || MMFRuntime.NEXUSTV) {
            return;
        }
        if (this.IsControllerGamepad || this.IsControllerJoystick || this.IsControllerDPAD) {
            MMFRuntime.NEXUSTV = true;
            CRunNEXUSTV.init(MMFRuntime.inst);
        }
    }

    private String getThisPhoneId() {
        if (0 == 0) {
            return "";
        }
        return null;
    }

    private static String getManufacturerSerialNumber() {
        return "";
    }

    private String getEmail() {
        if (0 == 0) {
            return "";
        }
        return null;
    }
}
