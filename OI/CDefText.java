package OI;

import Banks.IEnum;
import Services.CFile;

/* JADX INFO: loaded from: classes10.dex */
public class CDefText {
    public static final short TSF_CORRECT = 256;
    public static final short TSF_HALIGN = 15;
    public static final short TSF_HCENTER = 1;
    public static final short TSF_LEFT = 0;
    public static final short TSF_RELIEF = 512;
    public static final short TSF_RIGHT = 2;
    public static final short TSF_VCENTER = 4;
    public int tsColor;
    public short tsFlags;
    public short tsFont;
    public String tsText;

    public void load(CFile file) {
        this.tsFont = file.readAShort();
        this.tsFlags = file.readAShort();
        this.tsColor = file.readAColor();
        this.tsText = file.readAString();
    }

    public void enumElements(IEnum enumImages, IEnum enumFonts) {
        int num;
        if (enumFonts != null && (num = enumFonts.enumerate(this.tsFont)) != -1) {
            this.tsFont = (short) num;
        }
    }
}
