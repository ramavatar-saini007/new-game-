package OI;

import Banks.IEnum;
import Services.CFile;

/* JADX INFO: loaded from: classes10.dex */
public class CDefCCA extends CDefObject {
    public int odCx;
    public int odCy;
    public short odNStartFrame;
    public String odName;
    public int odOptions;
    public short odVersion;

    @Override // OI.CDefObject
    public void load(CFile file) {
        file.skipBytes(4);
        this.odCx = file.readAInt();
        this.odCy = file.readAInt();
        this.odVersion = file.readAShort();
        this.odNStartFrame = file.readAShort();
        this.odOptions = file.readAInt();
        file.skipBytes(8);
        this.odName = file.readAString();
    }

    @Override // OI.CDefObject
    public void enumElements(IEnum enumImages, IEnum enumFonts) {
    }
}
