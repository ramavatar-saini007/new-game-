package Movements;

import Services.CFile;

/* JADX INFO: loaded from: classes3.dex */
public class CPathStep {
    public short mdCosinus;
    public byte mdDir;
    public short mdDx;
    public short mdDy;
    public short mdLength;
    public String mdName = null;
    public short mdPause;
    public short mdSinus;
    public byte mdSpeed;

    public void load(CFile file) {
        this.mdSpeed = file.readByte();
        this.mdDir = file.readByte();
        this.mdDx = file.readAShort();
        this.mdDy = file.readAShort();
        this.mdCosinus = file.readAShort();
        this.mdSinus = file.readAShort();
        this.mdLength = file.readAShort();
        this.mdPause = file.readAShort();
        String name = file.readAString();
        if (name.length() > 0) {
            this.mdName = name;
        }
    }
}
