package Movements;

import Services.CFile;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveDefPath extends CMoveDef {
    public byte mtLoop;
    public short mtMaxSpeed;
    public short mtMinSpeed;
    public short mtNumber;
    public byte mtRepos;
    public byte mtReverse;
    public CPathStep[] steps;

    @Override // Movements.CMoveDef
    public void load(CFile file, int length) {
        this.mtNumber = file.readAShort();
        this.mtMinSpeed = file.readAShort();
        this.mtMaxSpeed = file.readAShort();
        this.mtLoop = file.readByte();
        this.mtRepos = file.readByte();
        this.mtReverse = file.readByte();
        file.skipBytes(1);
        this.steps = new CPathStep[this.mtNumber];
        for (int n = 0; n < this.mtNumber; n++) {
            long debut = file.getFilePointer();
            this.steps[n] = new CPathStep();
            file.readUnsignedByte();
            int next = file.readUnsignedByte();
            this.steps[n].load(file);
            file.seek(((long) next) + debut);
        }
    }
}
