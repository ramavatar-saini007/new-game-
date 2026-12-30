package Extensions;

import android.os.SystemClock;

/* JADX INFO: compiled from: CRunScreenZoom.java */
/* JADX INFO: loaded from: classes13.dex */
class CRunScreenZoomAnimLinear extends CRunScreenZoomAnim {
    private float current;
    private long duration;
    private float end;
    private float initial;
    private long initialTime;

    public CRunScreenZoomAnimLinear() {
    }

    public CRunScreenZoomAnimLinear(float initial, float end, int duration) {
        this.initial = initial;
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
            this.current = this.initial + (((this.end - this.initial) * delta) / this.duration);
        }
        return this.current;
    }
}
