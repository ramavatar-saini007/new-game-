package Transitions;

import Services.CFile;

/* JADX INFO: loaded from: classes7.dex */
public class CTransitionData {
    public static final int TRFLAG_COLOR = 1;
    public int dataOffset;
    public String dllName;
    public int transColor;
    public int transDuration;
    public int transFlags;
    public int transID;

    public void load(CFile file) {
        long debut = file.getFilePointer();
        file.skipBytes(4);
        this.transID = file.readAInt();
        this.transDuration = file.readAInt();
        this.transFlags = file.readAInt();
        this.transColor = file.readAColor();
        int nameOffset = file.readAInt();
        int paramOffset = file.readAInt();
        file.seek(((long) nameOffset) + debut);
        this.dllName = file.readAString();
        int point = this.dllName.indexOf(46);
        this.dllName = this.dllName.substring(0, point);
        this.dataOffset = (int) (((long) paramOffset) + debut);
    }
}
