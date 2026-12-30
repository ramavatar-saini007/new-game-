package Movements;

import Services.CFile;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CMoveDef {
    public static final short MVTYPE_APPEAR = 12;
    public static final short MVTYPE_BALL = 4;
    public static final short MVTYPE_BULLET = 13;
    public static final short MVTYPE_DISAPPEAR = 11;
    public static final short MVTYPE_EXT = 14;
    public static final short MVTYPE_GENERIC = 3;
    public static final short MVTYPE_MOUSE = 1;
    public static final short MVTYPE_PLATFORM = 9;
    public static final short MVTYPE_RACE = 2;
    public static final short MVTYPE_STATIC = 0;
    public static final short MVTYPE_TAPED = 5;
    public short mvControl;
    public int mvDirAtStart;
    public byte mvMoveAtStart;
    public byte mvOpt;
    public short mvType;

    public abstract void load(CFile cFile, int i);

    public void setData(short t, short c, byte m, int d, byte mo) {
        this.mvType = t;
        this.mvControl = c;
        this.mvMoveAtStart = m;
        this.mvDirAtStart = d;
        this.mvOpt = mo;
    }
}
