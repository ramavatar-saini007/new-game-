package Movements;

import Services.CFile;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveDefList {
    public CMoveDef[] moveList;
    public int nMovements;

    public void load(CFile file) {
        long debut = file.getFilePointer();
        this.nMovements = file.readAInt();
        this.moveList = new CMoveDef[this.nMovements];
        for (int n = 0; n < this.nMovements; n++) {
            file.seek(4 + debut + ((long) (n * 16)));
            int moduleNameOffset = file.readAInt();
            int mvtID = file.readAInt();
            int dataOffset = file.readAInt();
            int dataLength = file.readAInt();
            file.seek(((long) dataOffset) + debut);
            short control = file.readAShort();
            short type = file.readAShort();
            byte move = file.readByte();
            byte mo = file.readByte();
            file.skipBytes(2);
            int dirAtStart = file.readAInt();
            switch (type) {
                case 0:
                    this.moveList[n] = new CMoveDefStatic();
                    break;
                case 1:
                    this.moveList[n] = new CMoveDefMouse();
                    break;
                case 2:
                    this.moveList[n] = new CMoveDefRace();
                    break;
                case 3:
                    this.moveList[n] = new CMoveDefGeneric();
                    break;
                case 4:
                    this.moveList[n] = new CMoveDefBall();
                    break;
                case 5:
                    this.moveList[n] = new CMoveDefPath();
                    break;
                case 9:
                    this.moveList[n] = new CMoveDefPlatform();
                    break;
                case 14:
                    this.moveList[n] = new CMoveDefExtension();
                    break;
            }
            this.moveList[n].setData(type, control, move, dirAtStart, mo);
            this.moveList[n].load(file, dataLength - 12);
            if (type == 14) {
                file.seek(((long) moduleNameOffset) + debut);
                String name = file.readAString();
                ((CMoveDefExtension) this.moveList[n]).setModuleName(name.substring(0, name.length() - 4), mvtID);
            }
        }
    }
}
