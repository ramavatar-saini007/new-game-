package Events;

import Actions.CAct;
import Application.CRunApp;
import Conditions.CCnd;

/* JADX INFO: loaded from: classes8.dex */
public class CEventGroup {
    public static final short EVGFLAGS_ALWAYSCLEAN = 512;
    public static final short EVGFLAGS_BREAK = 128;
    public static final short EVGFLAGS_BREAKPOINT = 256;
    public static final short EVGFLAGS_DEFAULTMASK = -24256;
    public static final short EVGFLAGS_EDITORMARK = 32;
    public static final short EVGFLAGS_GROUPED = 8192;
    public static final short EVGFLAGS_HASCHILDREN = 64;
    public static final short EVGFLAGS_HASPARENT = Short.MIN_VALUE;
    public static final short EVGFLAGS_INACTIVE = 16384;
    public static final short EVGFLAGS_LIMITED = 30;
    public static final short EVGFLAGS_NOMORE = 8;
    public static final short EVGFLAGS_NOTALWAYS = 2;
    public static final short EVGFLAGS_ONCE = 1;
    public static final short EVGFLAGS_ORINGROUP = 1024;
    public static final short EVGFLAGS_ORLOGICAL = 4096;
    public static final short EVGFLAGS_REPEAT = 4;
    public static final short EVGFLAGS_SHUFFLE = 16;
    public static final short EVGFLAGS_STOPINGROUP = 2048;
    public CEvent[] evgEvents = null;
    public short evgFlags;
    public int evgInhibit;
    public int evgInhibitCpt;
    public short evgLine;
    public short evgNAct;
    public short evgNCond;

    public static CEventGroup create(CRunApp app) {
        long debut = app.file.getFilePointer();
        short size = app.file.readAShort();
        CEventGroup evg = new CEventGroup();
        evg.evgNCond = (short) app.file.readUnsignedByte();
        evg.evgNAct = (short) app.file.readUnsignedByte();
        evg.evgFlags = app.file.readAShort();
        evg.evgLine = app.file.readAShort();
        evg.evgInhibit = app.file.readAInt();
        evg.evgInhibitCpt = app.file.readAInt();
        evg.evgEvents = new CEvent[evg.evgNCond + evg.evgNAct];
        int count = 0;
        int n = 0;
        while (n < evg.evgNCond) {
            evg.evgEvents[count] = CCnd.create(app);
            n++;
            count++;
        }
        int n2 = 0;
        while (n2 < evg.evgNAct) {
            evg.evgEvents[count] = CAct.create(app);
            n2++;
            count++;
        }
        app.file.seek(debut - ((long) size));
        return evg;
    }
}
