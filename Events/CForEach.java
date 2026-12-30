package Events;

import Objects.CObject;

/* JADX INFO: loaded from: classes8.dex */
public class CForEach {
    private static int STEP = 32;
    public int index;
    public String name;
    public int oi;
    public Boolean stop;
    public CForEach next = null;
    public int number = 0;
    public int length = STEP;
    public Boolean named = false;
    public int nID = 0;
    public CObject[] objects = new CObject[STEP];

    public void addObject(CObject pHo) {
        if (this.number >= this.length) {
            int newLength = this.length + STEP;
            CObject[] temp = new CObject[newLength];
            System.arraycopy(this.objects, 0, temp, 0, this.length);
            this.objects = temp;
            this.length = newLength;
        }
        CObject[] cObjectArr = this.objects;
        int i = this.number;
        this.number = i + 1;
        cObjectArr[i] = pHo;
    }
}
