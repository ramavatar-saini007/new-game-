package Extensions;

import Sprites.CSprite;

/* JADX INFO: compiled from: CRunLayer.java */
/* JADX INFO: loaded from: classes13.dex */
class CSortData implements Comparable<CSortData> {
    boolean greater;
    CSprite indexSprite;
    int value;

    CSortData() {
    }

    @Override // java.lang.Comparable
    public int compareTo(CSortData a) {
        if (this.greater) {
            if (this.value < a.value) {
                return 1;
            }
            return this.value > a.value ? -1 : 0;
        }
        if (this.value > a.value) {
            return 1;
        }
        return this.value < a.value ? -1 : 0;
    }
}
