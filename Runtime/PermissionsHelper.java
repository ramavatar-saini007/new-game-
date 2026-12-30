package Runtime;

import android.Manifest;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class PermissionsHelper {
    private static final String TAG = PermissionsHelper.class.getSimpleName();
    private static PermissionsHelper mInstance = null;
    private final Set<String> mPendingRequests = new HashSet(1);
    private final Set<String> mPermissions = new HashSet(1);
    private final HashMap<String, Permissions> mPermissionsInManifest = new HashMap<>(1);
    private final List<WeakReference<PermissionsResultAction>> mPendingActions = new ArrayList(1);

    public static PermissionsHelper getInstance() {
        if (mInstance == null) {
            mInstance = new PermissionsHelper();
        }
        return mInstance;
    }

    private PermissionsHelper() {
        initializePermissionsMap();
    }

    private synchronized void initializePermissionsMap() {
        Field[] fields = Manifest.permission.class.getFields();
        for (Field field : fields) {
            String name = null;
            try {
                name = (String) field.get("");
            } catch (IllegalAccessException e) {
                Log.Log("Could not access field " + e);
            }
            this.mPermissions.add(name);
        }
    }

    private synchronized String[] getManifestPermissions(Activity activity) throws PackageManager.NameNotFoundException {
        List<String> list;
        String[] permissions;
        PackageInfo packageInfo = null;
        list = new ArrayList<>(1);
        try {
            Log.Log("" + activity.getPackageName());
            packageInfo = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 4096);
        } catch (PackageManager.NameNotFoundException e) {
            Log.Log("A problem occurred when retrieving permissions " + e);
        }
        if (packageInfo != null && (permissions = packageInfo.requestedPermissions) != null) {
            for (String perm : permissions) {
                Log.Log("Manifest contained permission: " + perm);
                list.add(perm);
            }
        }
        return (String[]) list.toArray(new String[list.size()]);
    }

    public synchronized void readManifestPermissions(Activity activity) {
        this.mPermissionsInManifest.clear();
        try {
            PackageInfo packageInfo = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 4096);
            if (packageInfo.requestedPermissions != null) {
                for (String p : packageInfo.requestedPermissions) {
                    this.mPermissionsInManifest.put(p, Permissions.NOT_FOUND);
                }
            }
        } catch (Exception e) {
            Log.Log(e.getMessage());
        }
    }

    private synchronized void addPendingAction(String[] permissions, PermissionsResultAction action) {
        if (action == null) {
            return;
        }
        action.registerPermissions(permissions);
        this.mPendingActions.add(new WeakReference<>(action));
    }

    private synchronized void removePendingAction(PermissionsResultAction action) {
        Iterator<WeakReference<PermissionsResultAction>> iterator = this.mPendingActions.iterator();
        while (iterator.hasNext()) {
            WeakReference<PermissionsResultAction> weakRef = iterator.next();
            if (weakRef.get() == action || weakRef.get() == null) {
                iterator.remove();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001e  */
    public synchronized boolean hasPermission(Context context, String permission) {
        boolean z;
        if (context != null) {
            if (!this.mPermissionsInManifest.containsKey(permission) || (ActivityCompat.checkSelfPermission(context, permission) != 0 && this.mPermissions.contains(permission))) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    public synchronized boolean hasPermissionDenied(Context context, String permission) {
        boolean z;
        if (context != null) {
            if (ActivityCompat.checkSelfPermission(context, permission) == -1 || !this.mPermissions.contains(permission)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    public synchronized boolean hasPermissionBlocked(Context context, String permission) {
        boolean z;
        if (context != null) {
            if ((ActivityCompat.checkSelfPermission(context, permission) == -1 || !this.mPermissions.contains(permission)) && this.mPermissionsInManifest.get(permission) == Permissions.BLOCKED) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return z;
    }

    public synchronized boolean hasAnyPermissionBlocked(Context context, String[] permissions) {
        if (context == null) {
            return false;
        }
        boolean hasAnyOfPermissionBlocked = false;
        for (String perm : permissions) {
            if (perm != null) {
                hasAnyOfPermissionBlocked |= (ActivityCompat.checkSelfPermission(context, perm) == -1 || !this.mPermissions.contains(perm)) && this.mPermissionsInManifest.get(perm) == Permissions.BLOCKED;
            }
        }
        return hasAnyOfPermissionBlocked;
    }

    public synchronized boolean hasManifestPermission(Context context, String permission) {
        return this.mPermissionsInManifest.containsKey(permission);
    }

    public synchronized boolean hasManifestPermissions(Context context, String[] permissions) {
        if (context == null) {
            return false;
        }
        boolean hasAllManifestPermissions = true;
        for (String perm : permissions) {
            if (perm != null) {
                hasAllManifestPermissions &= this.mPermissionsInManifest.containsKey(perm);
            }
        }
        return hasAllManifestPermissions;
    }

    public synchronized boolean hasAnyManifestPermissions(Context context, String[] permissions) {
        if (context == null) {
            return false;
        }
        boolean hasAnyManifestPermissions = false;
        for (String perm : permissions) {
            if (perm != null) {
                hasAnyManifestPermissions |= this.mPermissionsInManifest.containsKey(perm);
            }
        }
        return hasAnyManifestPermissions;
    }

    public synchronized boolean hasAllPermissions(Context context, String[] permissions) {
        if (context == null) {
            return false;
        }
        boolean hasAllPermissions = true;
        for (String perm : permissions) {
            hasAllPermissions &= hasPermission(context, perm);
        }
        return hasAllPermissions;
    }

    public synchronized void requestAllManifestPermissionsIfNecessary(Activity activity, int requestCode, PermissionsResultAction action) {
        if (activity == null) {
            return;
        }
        String[] perms = getManifestPermissions(activity);
        requestPermissionsIfNecessaryForResult(activity, requestCode, perms, action);
    }

    public synchronized void requestPermissionsIfNecessaryForResult(Activity activity, int requestCode, String[] permissions, PermissionsResultAction action) {
        if (activity == null) {
            return;
        }
        addPendingAction(permissions, action);
        List<String> permList = getPermissionsListToRequest(activity, permissions, action);
        if (permList.isEmpty()) {
            removePendingAction(action);
        } else {
            String[] permsToRequest = (String[]) permList.toArray(new String[permList.size()]);
            this.mPendingRequests.addAll(permList);
            ActivityCompat.requestPermissions(activity, permsToRequest, requestCode);
        }
    }

    public synchronized void requestPermissionsIfNecessaryForResult(Fragment fragment, int requestCode, String[] permissions, PermissionsResultAction action) {
        Activity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        addPendingAction(permissions, action);
        List<String> permList = getPermissionsListToRequest(activity, permissions, action);
        if (permList.isEmpty()) {
            removePendingAction(action);
        } else {
            String[] permsToRequest = (String[]) permList.toArray(new String[permList.size()]);
            this.mPendingRequests.addAll(permList);
            fragment.requestPermissions(permsToRequest, requestCode);
        }
    }

    public synchronized void notifyPermissionsChange(Activity activity, String[] permissions, int[] results) {
        int n;
        int size = permissions.length;
        if (results.length < size) {
            size = results.length;
        }
        for (int n2 = 0; n2 < size; n2++) {
            if (this.mPermissionsInManifest.containsKey(permissions[n2])) {
                if (results[n2] == 0) {
                    this.mPermissionsInManifest.put(permissions[n2], Permissions.GRANTED);
                } else {
                    boolean showRationale = ActivityCompat.shouldShowRequestPermissionRationale(activity, permissions[n2]);
                    if (!showRationale) {
                        this.mPermissionsInManifest.put(permissions[n2], Permissions.BLOCKED);
                    } else {
                        this.mPermissionsInManifest.put(permissions[n2], Permissions.DENIED);
                    }
                }
            }
        }
        Iterator<WeakReference<PermissionsResultAction>> iterator = this.mPendingActions.iterator();
        while (iterator.hasNext()) {
            PermissionsResultAction action = iterator.next().get();
            while (n < size) {
                n = (action == null || action.onResult(permissions[n], results[n])) ? 0 : n + 1;
                iterator.remove();
                break;
            }
        }
        for (int n3 = 0; n3 < size; n3++) {
            this.mPendingRequests.remove(permissions[n3]);
        }
    }

    private void doPermissionWorkBeforeAndroidM(Activity activity, String[] permissions, PermissionsResultAction action) {
        for (String perm : permissions) {
            if (action != null) {
                if (!this.mPermissions.contains(perm)) {
                    action.onResult(perm, Permissions.NOT_FOUND);
                } else if (ActivityCompat.checkSelfPermission(activity, perm) != 0) {
                    action.onResult(perm, Permissions.DENIED);
                } else {
                    action.onResult(perm, Permissions.GRANTED);
                }
            }
        }
    }

    private List<String> getPermissionsListToRequest(Activity activity, String[] permissions, PermissionsResultAction action) {
        List<String> permList = new ArrayList<>(permissions.length);
        for (String perm : permissions) {
            if (!this.mPermissions.contains(perm) || !this.mPermissionsInManifest.containsKey(perm)) {
                if (action != null) {
                    action.onResult(perm, Permissions.NOT_FOUND);
                }
            } else if (ActivityCompat.checkSelfPermission(activity, perm) != 0) {
                if (!this.mPendingRequests.contains(perm)) {
                    permList.add(perm);
                }
            } else if (action != null) {
                action.onResult(perm, Permissions.GRANTED);
            }
        }
        return permList;
    }

    public void askScopedStorage(Context context) {
        if (Build.VERSION.SDK_INT >= 30 && hasManifestPermission(context, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
            try {
                Uri uri = Uri.parse("package:" + MMFRuntime.inst.getPackageName());
                Intent intent = new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION", uri);
                MMFRuntime.inst.startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Intent intent2 = new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION");
                MMFRuntime.inst.startActivity(intent2);
            }
        }
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    private boolean isExternalStorageWritable() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    private boolean isExternalStorageReadable() {
        return Environment.getExternalStorageState().equals("mounted") || Environment.getExternalStorageState().equals("mounted_ro");
    }

    public boolean hasExternalStorageManager() {
        try {
            Method isExtStorage = Class.forName("android.os.Environment").getMethod("isExternalStorageManager", new Class[0]);
            Object itHasPermission = isExtStorage.invoke(null, new Object[0]);
            return ((Boolean) itHasPermission).booleanValue();
        } catch (Exception e) {
            return false;
        }
    }
}
