package Extensions;

import android.os.SystemClock;

/* JADX INFO: compiled from: CRunScreenZoom.java */
/* JADX INFO: loaded from: classes13.dex */
class CRunScreenZoomAnimSmooth extends CRunScreenZoomAnim {
    private float current;
    private long duration;
    private float end;
    private long initialTime;
    private float length;
    private float middle;

    public CRunScreenZoomAnimSmooth() {
    }

    public CRunScreenZoomAnimSmooth(float initial, float end, int duration) {
        this.middle = (end + initial) / 2.0f;
        this.length = (end - initial) / 2.0f;
        this.end = end;
        this.duration = duration;
        this.current = initial;
        this.initialTime = SystemClock.uptimeMillis();
        this.completed = false;
    }

    @Override // Extensions.CRunScreenZoomAnim
    public float animate() {
        long delta = SystemClock.uptimeMillis() - this.initialTime;
        if (delta >= this.duration) {
            this.completed = true;
            this.current = this.end;
        } else {
            double angle = (delta / this.duration) * 3.141592653589793d;
            this.current = (float) (((double) this.middle) + (((double) this.length) * (-Math.cos(angle))));
        }
        return this.current;
    }
}
