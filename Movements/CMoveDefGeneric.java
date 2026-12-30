package Movements;

import Services.CFile;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveDefGeneric extends CMoveDef {
    public short mgAcc;
    public short mgBounceMult;
    public short mgDec;
    public int mgDir;
    public short mgSpeed;

    @Override // Movements.CMoveDef
    public void load(CFile file, int length) {
        this.mgSpeed = file.readAShort();
        this.mgAcc = file.readAShort();
        this.mgDec = file.readAShort();
        this.mgBounceMult = file.readAShort();
        this.mgDir = file.readAInt();
    }
}
