package Events;

import Params.CParam;

/* JADX INFO: loaded from: classes8.dex */
public abstract class CEvent {
    public static final byte EVFLAG2_NOOBJECTINTERDEPENDENCE = 32;
    public static final byte EVFLAG2_NOT = 1;
    public static final byte EVFLAGS_ALWAYS = 32;
    public static final byte EVFLAGS_BAD = 64;
    public static final byte EVFLAGS_BADOBJECT = -128;
    public static final byte EVFLAGS_DEFAULT = 4;
    public static final byte EVFLAGS_DEFAULTMASK = 61;
    public static final byte EVFLAGS_DONE = 2;
    public static final byte EVFLAGS_DONEBEFOREFADEIN = 8;
    public static final byte EVFLAGS_NOTDONEINSTART = 16;
    public static final byte EVFLAGS_REPEAT = 1;
    public int evtCode;
    public byte evtDefType;
    public byte evtFlags;
    public byte evtFlags2;
    public byte evtNParams;
    public short evtOi;
    public short evtOiList;
    public CParam[] evtParams = null;
}
