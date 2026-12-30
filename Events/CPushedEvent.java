package Events;

import Objects.CObject;

/* JADX INFO: loaded from: classes8.dex */
public class CPushedEvent {
    public int code;
    public short oi;
    public CObject pHo;
    public int param;
    public int routine;

    public CPushedEvent() {
    }

    public CPushedEvent(int r, int c, int p, CObject hoPtr, short o) {
        this.routine = r;
        this.code = c;
        this.param = p;
        this.pHo = hoPtr;
        this.oi = o;
    }
}
