package Values;

import Services.CFile;

/* JADX INFO: loaded from: classes13.dex */
public class CDefStrings {
    short nStrings;
    String[] strings;

    public void load(CFile file) {
        this.nStrings = file.readAShort();
        this.strings = new String[this.nStrings];
        for (int n = 0; n < this.nStrings; n++) {
            this.strings[n] = file.readAString();
        }
    }
}
