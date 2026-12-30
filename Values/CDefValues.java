package Values;

import Services.CFile;

/* JADX INFO: loaded from: classes13.dex */
public class CDefValues {
    int flags;
    short nValues;
    int[] values;

    public void load(CFile file, boolean initFlags) {
        this.nValues = file.readAShort();
        this.values = new int[this.nValues];
        this.flags = 0;
        for (int n = 0; n < this.nValues; n++) {
            this.values[n] = file.readAInt();
        }
        if (initFlags) {
            this.flags = file.readAInt();
        }
    }
}
