package Extensions;

import Runtime.Log;

/* JADX INFO: loaded from: classes13.dex */
public class CRunMultipleTouchItem implements Cloneable {
    public float dragX;
    public float dragY;
    public boolean free = false;
    public int id;
    public float startX;
    public float startY;
    public float x;
    public float y;

    public CRunMultipleTouchItem(int id, float x, float y) {
        this.id = id;
        this.x = x;
        this.dragX = x;
        this.startX = x;
        this.y = y;
        this.dragY = y;
        this.startY = y;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            Log.Log("Not clonnable ...");
            return null;
        }
    }
}
