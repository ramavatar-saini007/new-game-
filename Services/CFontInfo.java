package Services;

import Runtime.MMFRuntime;
import android.graphics.Typeface;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class CFontInfo {
    public int lfHeight = 0;
    public int lfWeight = 0;
    public byte lfItalic = 0;
    public byte lfUnderline = 0;
    public byte lfStrikeOut = 0;
    public String lfFaceName = null;
    public Typeface font = null;

    public void copy(CFontInfo f) {
        this.lfHeight = f.lfHeight;
        this.lfWeight = f.lfWeight;
        this.lfItalic = f.lfItalic;
        this.lfUnderline = f.lfUnderline;
        this.lfStrikeOut = f.lfStrikeOut;
        this.lfFaceName = f.lfFaceName;
    }

    public boolean equals(CFontInfo f) {
        return f != null && this.lfHeight == f.lfHeight && this.lfWeight == f.lfWeight && this.lfItalic == f.lfItalic && this.lfUnderline == f.lfUnderline && this.lfStrikeOut == f.lfStrikeOut && this.lfFaceName.equals(f.lfFaceName);
    }

    public Typeface createFont() {
        if (this.font != null) {
            this.font = null;
        }
        if (this.font == null) {
            String faceName = this.lfFaceName.trim();
            if (this.lfFaceName.compareToIgnoreCase("Arial") == 0) {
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
            if (faceName != null) {
                if (MMFRuntime.inst.fontUtils.isFontInternal(faceName)) {
                    this.font = Typeface.createFromFile(MMFRuntime.inst.fontUtils.InternalFontPath(faceName));
                } else if (MMFRuntime.inst.fontUtils.packed && MMFRuntime.inst.fontUtils.isFontPacked(faceName)) {
                    this.font = MMFRuntime.inst.fontUtils.loadFontFromAssets(faceName, this.lfItalic, this.lfWeight, style);
                } else {
                    this.font = Typeface.create(faceName, style);
                }
            } else {
                this.font = Typeface.create(faceName, style);
            }
        }
        return this.font;
    }

    public void write(DataOutputStream stream) throws IOException {
        stream.writeInt(this.lfHeight);
        stream.writeInt(this.lfWeight);
        stream.writeByte(this.lfItalic);
        stream.writeByte(this.lfUnderline);
        stream.writeByte(this.lfStrikeOut);
        stream.writeUTF(this.lfFaceName);
    }

    public void read(DataInputStream stream) throws IOException {
        this.lfHeight = stream.readInt();
        this.lfWeight = stream.readInt();
        this.lfItalic = stream.readByte();
        this.lfUnderline = stream.readByte();
        this.lfStrikeOut = stream.readByte();
        this.lfFaceName = stream.readUTF();
    }
}
