package Extensions;

import android.os.SystemClock;

/* JADX INFO: compiled from: CRunScreenZoom.java */
/* JADX INFO: loaded from: classes13.dex */
class CRunScreenZoomAnimElastic extends CRunScreenZoomAnim {
    private float current;
    private long duration;
    private float end;
    private float factor;
    private long initialTime;
    private float length;
    private float middle;
    private float position;

    public CRunScreenZoomAnimElastic() {
    }

    public CRunScreenZoomAnimElastic(float initial, float end, int duration, int factor) {
        this.middle = (initial + end) / 2.0f;
        this.end = end;
        this.duration = duration;
        this.length = end - initial;
        this.factor = (float) (1.0d / Math.max(factor, 1.0d));
        this.current = initial;
        this.initialTime = SystemClock.uptimeMillis();
        this.completed = false;
        this.position = 0.0f;
    }

    @Override // Extensions.CRunScreenZoomAnim
    public float animate() {
        long delta = SystemClock.uptimeMillis() - this.initialTime;
        double angle = ((delta / this.duration) * 3.141592653589793d) / 2.0d;
        if (angle >= 1.5707963267948966d) {
            if (this.position == 0.0f || this.position == 2.0f) {
                this.length *= this.factor;
                this.duration *= (long) this.factor;
                if (this.duration < 10) {
                    this.completed = true;
                    this.current = this.end;
                    return this.current;
                }
            }
            this.position = (this.position + 1.0f) % 4.0f;
            this.initialTime = SystemClock.uptimeMillis();
            angle = 0.0d;
        }
        this.current = (float) (((double) this.end) - (((double) this.length) * Math.cos(((((double) this.position) * 3.141592653589793d) / 2.0d) + angle)));
        return this.current;
    }
}
