package Movements;

import Services.CFile;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveDefPlatform extends CMoveDef {
    public short mpAcc;
    public short mpDec;
    public short mpGravity;
    public short mpJump;
    public short mpJumpControl;
    public short mpSpeed;

    @Override // Movements.CMoveDef
    public void load(CFile file, int length) {
        this.mpSpeed = file.readAShort();
        this.mpAcc = file.readAShort();
        this.mpDec = file.readAShort();
        this.mpJumpControl = file.readAShort();
        this.mpGravity = file.readAShort();
        this.mpJump = file.readAShort();
    }
}
