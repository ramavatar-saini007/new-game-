package RunLoop;

import OI.COI;
import OI.CObjectCommon;

/* JADX INFO: loaded from: classes11.dex */
public class CObjInfo {
    public static final int OIEFFECT_ANTIALIASED = 536870912;
    public static final short OILIMITFLAGS_ALL = -1;
    public static final short OILIMITFLAGS_BACKDROPS = 16;
    public static final short OILIMITFLAGS_BORDERS = 15;
    public static final short OILIMITFLAGS_ONCOLLIDE = 128;
    public static final short OILIMITFLAGS_QUICKBACK = 512;
    public static final short OILIMITFLAGS_QUICKBORDER = 1024;
    public static final short OILIMITFLAGS_QUICKCOL = 256;
    public static final short OILIMITFLAGS_QUICKEXT = 4096;
    public static final short OILIMITFLAGS_QUICKSPR = 2048;
    public int oilActionCount;
    public int oilActionLoopCount;
    public boolean oilAntialias;
    public int oilBackColor;
    public short[] oilColList;
    public int oilCurrentOi;
    public int oilCurrentRoutine;
    public int oilEffectParam;
    public int oilEventCount;
    public int oilEventCountOR;
    public int oilEvents;
    public short oilHFII;
    public short oilIndex;
    public int oilIndexEffect;
    public int oilInkEffect;
    public short oilLimitFlags;
    public int oilLimitList;
    public short oilListSelected;
    public int oilNObjects;
    public int oilNext;
    public int oilNumOfSelected;
    public short oilOCFlags2;
    public int oilOEFlags;
    public short oilOIFlags;
    public short oilObject;
    public short oilOi;
    public short[] oilQualifiers;
    public short oilType;
    public byte oilWrap;
    public boolean oilNextFlag = false;
    public String oilName = null;
    public short[] oilRealQualifiers = null;

    public void copyData(COI oiPtr) {
        this.oilOi = oiPtr.oiHandle;
        this.oilType = oiPtr.oiType;
        this.oilOIFlags = oiPtr.oiFlags;
        CObjectCommon ocPtr = (CObjectCommon) oiPtr.oiOC;
        this.oilOCFlags2 = ocPtr.ocFlags2;
        this.oilInkEffect = oiPtr.oiInkEffect;
        this.oilEffectParam = oiPtr.oiInkEffectParam;
        this.oilIndexEffect = oiPtr.oiIndexEffect;
        this.oilOEFlags = ocPtr.ocOEFlags;
        this.oilBackColor = ocPtr.ocBackColor;
        this.oilEventCount = 0;
        this.oilObject = (short) -1;
        this.oilIndex = (short) 0;
        this.oilLimitFlags = (short) -1;
        if (oiPtr.oiName != null) {
            this.oilName = oiPtr.oiName;
        }
        this.oilQualifiers = new short[8];
        int q = 0;
        while (q < 8 && (ocPtr.ocQualifiers[q] & Short.MIN_VALUE) == 0) {
            this.oilQualifiers[q] = ocPtr.ocQualifiers[q];
            q++;
        }
        while (q < 8) {
            this.oilQualifiers[q] = -1;
            q++;
        }
        this.oilColList = null;
        this.oilRealQualifiers = null;
    }
}
