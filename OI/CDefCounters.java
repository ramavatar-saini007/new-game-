package OI;

import Banks.IEnum;
import Services.CFile;

/* JADX INFO: loaded from: classes10.dex */
public class CDefCounters {
    public static final short BARFLAG_INVERSE = 256;
    public static final short CTA_ANIM = 4;
    public static final short CTA_DIGITS = 1;
    public static final short CTA_HBAR = 3;
    public static final short CTA_HIDDEN = 0;
    public static final short CTA_TEXT = 5;
    public static final short CTA_VBAR = 2;
    public int[] frames = null;
    public short nFrames;
    public int ocBorderColor;
    public short ocBorderSize;
    public int ocColor1;
    public int ocColor2;
    public short ocFillType;
    public int ocGradientFlags;
    public short ocLineFlags;
    public short ocShape;
    public int odCx;
    public int odCy;
    public short odDisplayFlags;
    public short odDisplayType;
    public short odFont;
    public short odPlayer;

    public void load(CFile file) {
        file.skipBytes(4);
        this.odCx = file.readAInt();
        this.odCy = file.readAInt();
        this.odPlayer = file.readAShort();
        this.odDisplayType = file.readAShort();
        this.odDisplayFlags = file.readAShort();
        this.odFont = file.readAShort();
        switch (this.odDisplayType) {
            case 1:
            case 4:
                this.nFrames = file.readAShort();
                this.frames = new int[this.nFrames];
                for (int n = 0; n < this.nFrames; n++) {
                    this.frames[n] = file.readImageHandle();
                }
                break;
            case 2:
            case 3:
            case 5:
                this.ocBorderSize = file.readAShort();
                this.ocBorderColor = file.readAColor();
                this.ocShape = file.readAShort();
                this.ocFillType = file.readAShort();
                if (this.ocShape == 1) {
                    this.ocLineFlags = file.readAShort();
                    break;
                } else {
                    switch (this.ocFillType) {
                        case 1:
                            this.ocColor1 = file.readAColor();
                            break;
                        case 2:
                            this.ocColor1 = file.readAColor();
                            this.ocColor2 = file.readAColor();
                            this.ocGradientFlags = file.readAInt();
                            break;
                    }
                }
                break;
        }
    }

    public void enumElements(IEnum enumImages, IEnum enumFonts) {
        int num;
        int num2;
        switch (this.odDisplayType) {
            case 1:
            case 4:
                for (int n = 0; n < this.nFrames; n++) {
                    if (enumImages != null && (num = enumImages.enumerate(this.frames[n])) != -1) {
                        this.frames[n] = num;
                    }
                }
                break;
            case 5:
                if (enumFonts != null && (num2 = enumFonts.enumerate(this.odFont)) != -1) {
                    this.odFont = (short) num2;
                    break;
                }
                break;
        }
    }
}
