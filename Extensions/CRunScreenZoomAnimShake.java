package Extensions;

import android.os.SystemClock;

/* JADX INFO: compiled from: CRunScreenZoom.java */
/* JADX INFO: loaded from: classes13.dex */
class CRunScreenZoomAnimShake extends CRunScreenZoomAnim {
    private float current;
    private float duration;
    private long initialTime;
    private float length;
    private float middle;
    private long total;

    public CRunScreenZoomAnimShake() {
    }

    public CRunScreenZoomAnimShake(float middle, float length, int duration, int total) {
        this.middle = middle;
        this.length = length;
        this.total = total;
        this.duration = duration;
        this.initialTime = SystemClock.uptimeMillis();
        this.completed = false;
    }

    @Override // Extensions.CRunScreenZoomAnim
    public float animate() {
        long delta = SystemClock.uptimeMillis() - this.initialTime;
        double angle = (delta / ((double) this.duration)) * 3.141592653589793d * 2.0d;
        if (delta >= this.total) {
            this.completed = true;
            this.current = this.middle;
            return this.current;
        }
        this.current = (float) (((double) this.middle) + (((double) this.length) * Math.sin(angle)));
        return this.current;
    }
}
