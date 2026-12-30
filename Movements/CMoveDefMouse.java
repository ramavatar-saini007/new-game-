package Movements;

import Services.CFile;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveDefMouse extends CMoveDef {
    public int mmDx;
    public int mmDy;
    public int mmFlags;
    public int mmFx;
    public int mmFy;

    @Override // Movements.CMoveDef
    public void load(CFile file, int length) {
        this.mmDx = file.readAShort();
        this.mmFx = file.readAShort();
        this.mmDy = file.readAShort();
        this.mmFy = file.readAShort();
        this.mmFlags = file.readAShort();
    }
}
