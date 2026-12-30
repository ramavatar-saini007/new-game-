package OI;

import Animations.CAnimHeader;
import Banks.CImageBank;
import Banks.IEnum;
import Movements.CMoveDefList;
import Services.CFile;
import Sprites.CMask;
import Sprites.CSprite;
import Transitions.CTransitionData;
import Values.CDefStrings;
import Values.CDefValues;

/* JADX INFO: loaded from: classes10.dex */
public class CObjectCommon extends COC {
    public static final short OCFLAGS2_AUTOMATICROTATION = 64;
    public static final short OCFLAGS2_COLBOX = 4;
    public static final short OCFLAGS2_DONTSAVEBKD = 1;
    public static final short OCFLAGS2_INITFLAGS = 128;
    public static final short OCFLAGS2_OBSTACLEMASK = 48;
    public static final short OCFLAGS2_OBSTACLESHIFT = 4;
    public static final short OCFLAGS2_OBSTACLE_LADDER = 48;
    public static final short OCFLAGS2_OBSTACLE_PLATFORM = 32;
    public static final short OCFLAGS2_OBSTACLE_SOLID = 16;
    public static final short OCFLAGS2_SOLIDBKD = 2;
    public static final short OCFLAGS2_VISIBLEATSTART = 8;
    public static final int OEFLAG_ANIMATIONS = 32;
    public static final int OEFLAG_BACKGROUND = 2;
    public static final int OEFLAG_BACKSAVE = 4;
    public static final int OEFLAG_DISPLAYINFRONT = 1;
    public static final int OEFLAG_DONTCREATEATSTART = 131072;
    public static final int OEFLAG_DONTRESETANIMCOUNTER = 1048576;
    public static final int OEFLAG_INTERNALBACKSAVE = 1024;
    public static final int OEFLAG_MANUALSLEEP = 32768;
    public static final int OEFLAG_MOVEMENTS = 16;
    public static final int OEFLAG_NEVERKILL = 8192;
    public static final int OEFLAG_NEVERSLEEP = 16384;
    public static final int OEFLAG_QUICKDISPLAY = 4096;
    public static final int OEFLAG_RUNBEFOREFADEIN = 8;
    public static final int OEFLAG_SCROLLINGINDEPENDANT = 2048;
    public static final int OEFLAG_SPRITES = 512;
    public static final int OEFLAG_TABSTOP = 64;
    public static final int OEFLAG_TEXT = 65536;
    public static final int OEFLAG_VALUES = 256;
    public static final int OEFLAG_WINDOWPROC = 128;
    public static final short OEPREFS_BACKEFFECTS = 64;
    public static final short OEPREFS_BACKSAVE = 1;
    public static final short OEPREFS_FINECOLLISIONS = 1024;
    public static final short OEPREFS_GLOBAL = 32;
    public static final short OEPREFS_INKEFFECTS = 256;
    public static final short OEPREFS_KILL = 128;
    public static final short OEPREFS_LOADONCALL = 16;
    public static final short OEPREFS_QUICKDISPLAY = 4;
    public static final short OEPREFS_SCROLLINGINDEPENDANT = 2;
    public static final short OEPREFS_SLEEP = 8;
    public static final short OEPREFS_TRANSITIONS = 512;
    public int ocBackColor;
    public short ocFlags2;
    public int ocIdentifier;
    public int ocOEFlags;
    public short ocOEPrefs;
    public short[] ocQualifiers;
    public CTransitionData ocFadeIn = null;
    public CTransitionData ocFadeOut = null;
    public CMoveDefList ocMovements = null;
    public CDefValues ocValues = null;
    public CDefStrings ocStrings = null;
    public CAnimHeader ocAnimations = null;
    public CDefCounters ocCounters = null;
    public CDefObject ocObject = null;
    public byte[] ocExtension = null;
    public int ocVersion = 0;
    public int ocID = 0;
    public int ocPrivate = 0;

    @Override // OI.COC
    public void load(CFile file, short type, COI pOi) {
        long debut;
        long debut2 = file.getFilePointer();
        this.ocQualifiers = new short[8];
        file.skipBytes(4);
        int oMovements = file.readAUnsignedShort();
        int oValues = file.readAUnsignedShort();
        file.skipBytes(2);
        int oCounter = file.readAUnsignedShort();
        int oData = file.readAUnsignedShort();
        int oExtension = file.readAUnsignedShort();
        this.ocOEFlags = file.readAInt();
        for (int n = 0; n < 8; n++) {
            this.ocQualifiers[n] = file.readAShort();
        }
        int oAnimations = file.readAUnsignedShort();
        file.skipBytes(2);
        int oStrings = file.readAUnsignedShort();
        this.ocFlags2 = file.readAShort();
        this.ocOEPrefs = file.readAShort();
        this.ocIdentifier = file.readAInt();
        this.ocBackColor = file.readAColor();
        int oFadeIn = file.readAInt();
        int oFadeOut = file.readAInt();
        this.ocOEFlags &= -4097;
        if (oMovements == 0) {
            debut = debut2;
        } else {
            debut = debut2;
            file.seek(((long) oMovements) + debut);
            this.ocMovements = new CMoveDefList();
            this.ocMovements.load(file);
        }
        if (oValues != 0) {
            file.seek(((long) oValues) + debut);
            this.ocValues = new CDefValues();
            this.ocValues.load(file, (this.ocFlags2 & 128) != 0);
        }
        if (oStrings != 0) {
            file.seek(((long) oStrings) + debut);
            this.ocStrings = new CDefStrings();
            this.ocStrings.load(file);
        }
        if (oAnimations != 0) {
            file.seek(((long) oAnimations) + debut);
            this.ocAnimations = new CAnimHeader();
            this.ocAnimations.load(file);
        }
        if (oCounter != 0) {
            file.seek(((long) oCounter) + debut);
            this.ocObject = new CDefCounter();
            this.ocObject.load(file);
        }
        if (oExtension != 0) {
            file.seek(((long) oExtension) + debut);
            int size = file.readAInt();
            file.skipBytes(4);
            this.ocVersion = file.readAInt();
            this.ocID = file.readAInt();
            this.ocPrivate = file.readAInt();
            int size2 = size - 20;
            if (size2 != 0) {
                this.ocExtension = new byte[size2];
                file.read(this.ocExtension);
            }
        }
        if (oFadeIn != 0) {
            file.seek(((long) oFadeIn) + debut);
            this.ocFadeIn = new CTransitionData();
            this.ocFadeIn.load(file);
        }
        if (oFadeOut != 0) {
            file.seek(((long) oFadeOut) + debut);
            this.ocFadeOut = new CTransitionData();
            this.ocFadeOut.load(file);
        }
        if (oData != 0) {
            file.seek(((long) oData) + debut);
            switch (type) {
                case 3:
                case 4:
                    this.ocObject = new CDefTexts();
                    this.ocObject.load(file);
                    break;
                case 5:
                case 6:
                case 7:
                    this.ocCounters = new CDefCounters();
                    this.ocCounters.load(file);
                    break;
                case 9:
                    this.ocObject = new CDefCCA();
                    this.ocObject.load(file);
                    break;
            }
        }
    }

    @Override // OI.COC
    public void enumElements(IEnum enumImages, IEnum enumFonts) {
        if (this.ocAnimations != null) {
            this.ocAnimations.enumElements(enumImages);
        }
        if (this.ocObject != null) {
            this.ocObject.enumElements(enumImages, enumFonts);
        }
        if (this.ocCounters != null) {
            this.ocCounters.enumElements(enumImages, enumFonts);
        }
    }

    @Override // Sprites.IDrawable
    public CMask spriteGetMask() {
        return null;
    }

    @Override // Sprites.IDrawable
    public void spriteDraw(CSprite spr, CImageBank bank, int x, int y) {
    }
}
