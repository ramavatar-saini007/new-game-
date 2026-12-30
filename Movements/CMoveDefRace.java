package Movements;

import Services.CFile;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveDefRace extends CMoveDef {
    public short mrAcc;
    public short mrAngles;
    public short mrBounceMult;
    public short mrDec;
    public short mrOkReverse;
    public short mrRot;
    public short mrSpeed;

    @Override // Movements.CMoveDef
    public void load(CFile file, int length) {
        this.mrSpeed = file.readAShort();
        this.mrAcc = file.readAShort();
        this.mrDec = file.readAShort();
        this.mrRot = file.readAShort();
        this.mrBounceMult = file.readAShort();
        this.mrAngles = file.readAShort();
        this.mrOkReverse = file.readAShort();
    }
}
