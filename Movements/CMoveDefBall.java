package Movements;

import Services.CFile;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveDefBall extends CMoveDef {
    public short mbAngles;
    public short mbBounce;
    public short mbDecelerate;
    public short mbSecurity;
    public short mbSpeed;

    @Override // Movements.CMoveDef
    public void load(CFile file, int length) {
        this.mbSpeed = file.readAShort();
        this.mbBounce = file.readAShort();
        this.mbAngles = file.readAShort();
        this.mbSecurity = file.readAShort();
        this.mbDecelerate = file.readAShort();
    }
}
