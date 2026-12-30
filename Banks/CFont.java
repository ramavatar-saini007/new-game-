package Banks;

import Runtime.Log;
import Services.CFile;
import Services.CFontInfo;
import android.graphics.Typeface;
import androidx.core.location.LocationRequestCompat;

/* JADX INFO: loaded from: classes9.dex */
public class CFont {
    public short useCount = 0;
    public short handle = 0;
    public int lfHeight = 0;
    public int lfWidth = 0;
    public int lfWeight = 0;
    public byte lfItalic = 0;
    public byte lfUnderline = 0;
    public byte lfStrikeOut = 0;
    public String lfFaceName = null;
    public Typeface font = null;

    public void loadHandle(CFile file) {
        this.handle = (short) file.readAInt();
        if (!file.unicode()) {
            file.skipBytes(72);
        } else {
            file.skipBytes(LocationRequestCompat.QUALITY_LOW_POWER);
        }
    }

    public void load(CFile file) {
        this.handle = (short) file.readAInt();
        file.skipBytes(12);
        long debut = file.getFilePointer();
        this.lfHeight = file.readAInt();
        if (this.lfHeight < 0) {
            this.lfHeight = -this.lfHeight;
        }
        this.lfWidth = file.readAInt();
        file.readAInt();
        file.readAInt();
        this.lfWeight = file.readAInt();
        this.lfItalic = file.readByte();
        this.lfUnderline = file.readByte();
        this.lfStrikeOut = file.readByte();
        file.readByte();
        file.readByte();
        file.readByte();
        file.readByte();
        file.readByte();
        this.lfFaceName = file.readAString();
        if (!file.unicode()) {
            file.seek(60 + debut);
        } else {
            file.seek(92 + debut);
        }
        this.font = null;
    }

    public Typeface createFont() {
        if (this.font == null) {
            Log.Log("Creating font...");
            String faceName = this.lfFaceName;
            if (this.lfFaceName.compareToIgnoreCase("Arial") == 0 || this.lfFaceName.compareToIgnoreCase("Tahoma") == 0) {
                faceName = null;
            }
            int style = 0;
            if (this.lfItalic != 0 && this.lfWeight >= 500) {
                style = 3;
            } else {
                if (this.lfItalic != 0) {
                    style = 2;
                }
                if (this.lfWeight >= 500) {
                    style = 1;
                }
            }
            this.font = Typeface.create(faceName, style);
        }
        return this.font;
    }

    public CFontInfo getFontInfo() {
        CFontInfo info = new CFontInfo();
        info.lfHeight = this.lfHeight;
        info.lfWeight = this.lfWeight;
        info.lfItalic = this.lfItalic;
        info.lfUnderline = this.lfUnderline;
        info.lfStrikeOut = this.lfStrikeOut;
        info.lfFaceName = new String(this.lfFaceName);
        return info;
    }

    public static CFont createFromFontInfo(CFontInfo info) {
        CFont font = new CFont();
        font.lfHeight = info.lfHeight;
        font.lfWeight = info.lfWeight;
        font.lfItalic = info.lfItalic;
        font.lfUnderline = info.lfUnderline;
        font.lfStrikeOut = info.lfStrikeOut;
        font.lfFaceName = info.lfFaceName;
        return font;
    }

    public void createDefaultFont() {
        this.lfHeight = 12;
        this.lfWeight = 400;
        this.lfItalic = (byte) 0;
        this.lfUnderline = (byte) 0;
        this.lfStrikeOut = (byte) 0;
        this.lfFaceName = "Arial";
    }
}
