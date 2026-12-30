package OI;

import Banks.IEnum;
import Services.CFile;

/* JADX INFO: loaded from: classes10.dex */
public class CDefTexts extends CDefObject {
    public int otCx;
    public int otCy;
    public int otNumberOfText;
    public CDefText[] otTexts;

    @Override // OI.CDefObject
    public void load(CFile file) {
        long debut = file.getFilePointer();
        file.skipBytes(4);
        this.otCx = file.readAInt();
        this.otCy = file.readAInt();
        this.otNumberOfText = file.readAInt();
        this.otTexts = new CDefText[this.otNumberOfText];
        int[] offsets = new int[this.otNumberOfText];
        for (int n = 0; n < this.otNumberOfText; n++) {
            offsets[n] = file.readAInt();
        }
        for (int n2 = 0; n2 < this.otNumberOfText; n2++) {
            this.otTexts[n2] = new CDefText();
            file.seek(((long) offsets[n2]) + debut);
            this.otTexts[n2].load(file);
        }
    }

    @Override // OI.CDefObject
    public void enumElements(IEnum enumImages, IEnum enumFonts) {
        for (int n = 0; n < this.otNumberOfText; n++) {
            this.otTexts[n].enumElements(enumImages, enumFonts);
        }
    }
}
