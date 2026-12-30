package Runtime;

import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public abstract class PermissionsResultAction {
    private static final String TAG = PermissionsResultAction.class.getSimpleName();
    private Looper mLooper;
    private final Set<String> mPermissions;

    public abstract void onDenied(String str);

    public abstract void onGranted();

    public PermissionsResultAction() {
        this.mPermissions = new HashSet(1);
        this.mLooper = Looper.getMainLooper();
    }

    public PermissionsResultAction(Looper looper) {
        this.mPermissions = new HashSet(1);
        this.mLooper = Looper.getMainLooper();
        this.mLooper = looper;
    }

    public synchronized boolean shouldIgnorePermissionNotFound(String permission) {
        Log.Log("Permission not found: " + permission);
        return true;
    }

    protected final synchronized boolean onResult(String permission, int result) {
        try {
            if (result == 0) {
                return onResult(permission, Permissions.GRANTED);
            }
            return onResult(permission, Permissions.DENIED);
        } catch (Throwable th) {
            throw th;
        }
    }

    protected final synchronized boolean onResult(final String permission, Permissions result) {
        this.mPermissions.remove(permission);
        if (result == Permissions.GRANTED) {
            if (this.mPermissions.isEmpty()) {
                new Handler(this.mLooper).post(new Runnable() { // from class: Runtime.PermissionsResultAction.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PermissionsResultAction.this.onGranted();
                    }
                });
                return true;
            }
        } else {
            if (result == Permissions.DENIED) {
                new Handler(this.mLooper).post(new Runnable() { // from class: Runtime.PermissionsResultAction.2
                    @Override // java.lang.Runnable
                    public void run() {
                        PermissionsResultAction.this.onDenied(permission);
                    }
                });
                return true;
            }
            if (result == Permissions.NOT_FOUND) {
                if (shouldIgnorePermissionNotFound(permission)) {
                    if (this.mPermissions.isEmpty()) {
                        new Handler(this.mLooper).post(new Runnable() { // from class: Runtime.PermissionsResultAction.3
                            @Override // java.lang.Runnable
                            public void run() {
                                PermissionsResultAction.this.onGranted();
                            }
                        });
                        return true;
                    }
                } else {
                    new Handler(this.mLooper).post(new Runnable() { // from class: Runtime.PermissionsResultAction.4
                        @Override // java.lang.Runnable
                        public void run() {
                            PermissionsResultAction.this.onDenied(permission);
                        }
                    });
                    return true;
                }
            }
        }
        return false;
    }

    protected final synchronized void registerPermissions(String[] perms) {
        Collections.addAll(this.mPermissions, perms);
    }
}
