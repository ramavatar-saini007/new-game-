package OI;

import Banks.IEnum;
import Services.CFile;

/* JADX INFO: loaded from: classes10.dex */
public class CDefCounter extends CDefObject {
    public int ctInit;
    public int ctMaxi;
    public int ctMini;

    @Override // OI.CDefObject
    public void load(CFile file) {
        file.skipBytes(2);
        this.ctInit = file.readAInt();
        this.ctMini = file.readAInt();
        this.ctMaxi = file.readAInt();
    }

    @Override // OI.CDefObject
    public void enumElements(IEnum enumImages, IEnum enumFonts) {
    }
}
