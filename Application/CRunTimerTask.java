package Application;

import Runtime.Log;
import Runtime.MMFRuntime;
import Runtime.SurfaceView;
import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public class CRunTimerTask implements Runnable {
    public boolean dead = false;
    Handler handler;
    public long interval;

    public CRunTimerTask(Handler handler, long interval) {
        this.handler = handler;
        this.interval = interval;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this) {
            if (this.dead) {
                return;
            }
            long start = SystemClock.uptimeMillis();
            if (SurfaceView.hasSurface) {
                SurfaceView.inst.makeCurrentIfNecessary();
            }
            boolean quit = !MMFRuntime.inst.app.playApplication(false);
            if (quit) {
                Log.Log("Application was reported quit");
                MMFRuntime.inst.app.endApplication();
                MMFRuntime.inst.askToDie = true;
                if (!MMFRuntime.inst.isFinishing() && !MMFRuntime.inst.isBackPressed) {
                    MMFRuntime.inst.finish();
                }
            } else {
                schedule(this.interval + start);
            }
        }
    }

    public void schedule(long when) {
        this.handler.postAtTime(this, when);
    }
}
