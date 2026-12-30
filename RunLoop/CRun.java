package RunLoop;

import Actions.CLoop;
import Animations.CRAni;
import Application.CJoystickEmulated;
import Application.CJoystickFIRETV;
import Application.CJoystickNEXUSTV;
import Application.CJoystickOUYA;
import Application.CRunApp;
import Application.CRunFrame;
import Banks.CImage;
import Events.CEvent;
import Events.CEventProgram;
import Events.CForEach;
import Events.CPosOnLoop;
import Events.CQualToOiList;
import Expressions.CExp;
import Expressions.CValue;
import Expressions.EXP_END;
import Expressions.EXP_STRING;
import Extensions.CExtStorage;
import Extensions.CRunExtension;
import Frame.CLO;
import Frame.CLOList;
import Frame.CLayer;
import Movements.CMove;
import Movements.CMoveBullet;
import Movements.CMoveDef;
import Movements.CMoveDefExtension;
import Movements.CMoveExtension;
import Movements.CMovePlatform;
import Movements.CRMvt;
import OI.COC;
import OI.COCBackground;
import OI.COI;
import OI.CObjectCommon;
import Objects.CActive;
import Objects.CCCA;
import Objects.CCounter;
import Objects.CExtension;
import Objects.CLives;
import Objects.CObject;
import Objects.CQuestion;
import Objects.CRCom;
import Objects.CScore;
import Objects.CText;
import OpenGL.GLRenderer;
import Params.CParamExpression;
import Params.CPositionInfo;
import Params.PARAM_CREATE;
import Runtime.Log;
import Runtime.MMFRuntime;
import Runtime.SurfaceView;
import Services.CArrayList;
import Services.CFontInfo;
import Services.CRect;
import Services.CServices;
import Sprites.CColMask;
import Sprites.CMask;
import Sprites.CRSpr;
import Sprites.CSprite;
import Sprites.CSpriteGen;
import Values.CRVal;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.location.LocationRequestCompat;
import com.google.android.material.card.MaterialCardViewHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes11.dex */
public class CRun {
    public static final int BASEIDENTIFIER = 1110590791;
    public static final short BORDER_ALL = 15;
    public static final short BORDER_BOTTOM = 8;
    public static final short BORDER_LEFT = 1;
    public static final short BORDER_RIGHT = 2;
    public static final short BORDER_TOP = 4;
    public static final short COF_CREATEDATSTART = 8;
    public static final short COF_FIRSTTEXT = 4;
    public static final short COF_HIDDEN = 2;
    public static final short COF_NOMOVEMENT = 1;
    public static final short COLMASK_XMARGIN = 64;
    public static final short COLMASK_YMARGIN = 16;
    public static final short DLF_COLMASKCLIPPED = 32;
    public static final short DLF_DONTUPDATE = 2;
    public static final short DLF_DONTUPDATECOLMASK = 16;
    public static final short DLF_DRAWOBJECTS = 4;
    public static final short DLF_REDRAWLAYER = 128;
    public static final short DLF_RESTARTLEVEL = 8;
    public static final short DLF_SKIPLAYER0 = 64;
    public static final short DLF_STARTLEVEL = 256;
    public static final int FANIDENTIFIER = 1110591041;
    public static final short GAMEFLAGS_FIRSTLOOPFADEIN = 16;
    public static final short GAMEFLAGS_INITIALISING = 512;
    public static final short GAMEFLAGS_LIMITEDSCROLL = 4;
    public static final short GAMEFLAGS_LOADONCALL = 32;
    public static final short GAMEFLAGS_PLAY = 128;
    public static final short GAMEFLAGS_REALGAME = 64;
    public static final short GAMEFLAGS_VBLINDEP = 2;
    public static final short GAME_XBORDER = 480;
    public static final short GAME_YBORDER = 300;
    public static final int JOINTIDENTIFIER = 1110611695;
    public static final short LOOPEXIT_APPLETPAUSE = 102;
    public static final short LOOPEXIT_ENDGAME = -2;
    public static final short LOOPEXIT_GOTOLEVEL = 3;
    public static final short LOOPEXIT_NEWGAME = 4;
    public static final short LOOPEXIT_NEXTLEVEL = 1;
    public static final short LOOPEXIT_PAUSEGAME = 5;
    public static final short LOOPEXIT_PREVLEVEL = 2;
    public static final short LOOPEXIT_QUIT = 100;
    public static final short LOOPEXIT_RESTART = 101;
    public static final int MAGNETIDENTIFIER = 1110874198;
    public static final short MAX_FRAMERATE = 10;
    public static final int MAX_INTERMEDIATERESULTS = 128;
    public static final int OBJZONE_HEIGHT = 512;
    public static final int OBJZONE_WIDTH = 512;
    public static final int OBSTACLE_LADDER = 3;
    public static final int OBSTACLE_NONE = 0;
    public static final int OBSTACLE_PLATFORM = 2;
    public static final int OBSTACLE_SOLID = 1;
    public static final int OBSTACLE_TRANSPARENT = 4;
    public static final int PARTICULESIDENTIFIER = 1110600435;
    public static final int RH3SCROLLING_REDRAWALL = 4;
    public static final int RH3SCROLLING_REDRAWLAYERS = 2;
    public static final int RH3SCROLLING_REDRAWTOTALCOLMASK = 8;
    public static final int RH3SCROLLING_SCROLL = 1;
    public static final int ROPEANDCHAINIDENTIFIER = 1110634490;
    public static final int TREADMILLIDENTIFIER = 1110594637;
    public static final int WRAP_X = 1;
    public static final int WRAP_XY = 4;
    public static final int WRAP_Y = 2;
    public static final byte[][] plMasks = {new byte[]{0, 0, 0, 0}, new byte[]{-1, 0, 0, 0}, new byte[]{-1, -1, 0, 0}, new byte[]{-1, -1, -1, 0}, new byte[]{-1, -1, -1, -1}};
    short[] Table_InOut;
    public boolean bOperande;
    public boolean bPaused;
    public Boolean bodiesCreated;
    private ArrayList<CRunExtension> eoglList;
    public CCCA modalSubapp;
    public int pauseEOLCount;
    public Random random;
    public int returnPausedEvent;
    public short rh2CreationCount;
    public byte[] rh2InputMask;
    public byte rh2MouseKeys;
    public int rh2MouseSaveX;
    public int rh2MouseSaveY;
    public byte[] rh2NewPlayer;
    public byte[] rh2OldPlayer;
    public int rh2PauseCompteur;
    public long rh2PauseTimer;
    public int rh2PauseVbl;
    public short rh3CollisionCount;
    public int rh3DisplayX;
    public int rh3DisplayY;
    public int rh3Graine;
    public int rh3Panic;
    public int rh3PanicBase;
    public int rh3PanicPile;
    public char rh3Scrolling;
    public int rh3WindowSx;
    public int rh3WindowSy;
    public int rh3XMaximum;
    public int rh3XMaximumKill;
    public int rh3XMinimum;
    public int rh3XMinimumKill;
    public int rh3YMaximum;
    public int rh3YMaximumKill;
    public int rh3YMinimum;
    public int rh3YMinimumKill;
    public ArrayList<CBackDraw> rh4BackDrawRoutines;
    public CRunBaseParent rh4Box2DBase;
    public Boolean rh4Box2DObject;
    public Boolean rh4Box2DSearched;
    public int rh4CurToken;
    public String rh4CurrentFastLoop;
    public CForEach rh4CurrentForEach;
    public CForEach rh4CurrentForEach2;
    public int rh4CurrentIndexedFastLoop;
    public short rh4DemoMode;
    public char rh4DoUpdate;
    public int rh4EndOfPause;
    public int rh4EventCount;
    public CValue rh4ExpValue1;
    public CValue rh4ExpValue2;
    public short rh4FakeKey;
    public Map<String, CLoop> rh4FastLoops;
    public CForEach rh4ForEachs;
    public int[] rh4FrameRateArray;
    public int rh4FrameRatePos;
    public int rh4FrameRatePrevious;
    public ArrayList<CLoop> rh4IndexedFastLoops;
    public int rh4KpxReturn;
    public int rh4LoadCount;
    public int rh4LoopTheoric;
    public boolean rh4MenuEaten;
    public int rh4MouseXCenter;
    public int rh4MouseYCenter;
    public int rh4MusicFlags;
    public int rh4MusicHandle;
    public int rh4MusicLoops;
    public double rh4MvtTimerCoef;
    public int rh4ObjectAddCreate;
    public int rh4ObjectCurCreate;
    public int rh4OnCloseCount;
    public CExp rh4OpeNull;
    public CExp[] rh4Operators;
    public String rh4PSaveFilename;
    public int rh4PauseKey;
    public ArrayList<CPosOnLoop> rh4PosOnLoop;
    public int rh4PosPile;
    public CValue[] rh4Results;
    public int rh4SaveFrame;
    public int rh4SaveFrameCount;
    public int rh4SaveVersion;
    public short rh4ScrMode;
    public int rh4TabCounter;
    public int rh4TimeOut;
    public TimerEvents rh4TimerEvents;
    public CExp[] rh4Tokens;
    public int rh4VBLDelta;
    public int rh4WindowDeltaX;
    public int rh4WindowDeltaY;
    public CRunApp rhApp;
    public int[] rhDestroyList;
    public short rhDestroyPos;
    public byte rhEvFlag;
    public CEventProgram rhEvtProg;
    public CRunFrame rhFrame;
    public short rhGameFlags;
    public int rhJoystickMask;
    public int rhLastCreatedObjectFixedValue;
    public int rhLevelSx;
    public int rhLevelSy;
    public int rhLoopCount;
    public int rhMT_MoveStep;
    public short rhMT_VBLCount;
    public short rhMT_VBLStep;
    public int rhMaxOI;
    public int rhMaxObjects;
    public byte rhMouseUsed;
    public int rhNObjects;
    public int rhNPlayers;
    public short rhObListNext;
    public CObject[] rhObjectList;
    public CObjInfo[] rhOiList;
    public int rhOiListPtr;
    public byte[] rhPlayer;
    public short rhQuit;
    public short rhQuitBis;
    public int rhQuitParam;
    public int rhReturn;
    public byte rhStopFlag;
    private ArrayList<CSprite> rhTempSprColList;
    public long rhTimer;
    public int rhTimerDelta;
    public long rhTimerOld;
    public int rhVBLDeltaOld;
    public int rhVBLObjet;
    public int rhVBLOld;
    public int rhWindowX;
    public int rhWindowY;
    public CSpriteGen spriteGen;

    public CLoop findFastLoop(String name) {
        return this.rh4FastLoops.get(name);
    }

    public CLoop getFastLoop(int index) {
        return this.rh4IndexedFastLoops.get(index);
    }

    public CLoop addFastLoop(String name) {
        CLoop pLoop = findFastLoop(name);
        if (pLoop == null) {
            CLoop pLoop2 = new CLoop();
            pLoop2.name = name;
            this.rh4FastLoops.put(name, pLoop2);
            return pLoop2;
        }
        return pLoop;
    }

    public CRun() {
        this.Table_InOut = new short[]{0, 1, 2, 0, 4, 5, 6, 0, 8, 9, 10, 0, 0, 0, 0, 0};
        this.rhPlayer = new byte[4];
        this.rhEvtProg = null;
        this.rh2OldPlayer = new byte[4];
        this.rh2NewPlayer = new byte[4];
        this.rh2InputMask = new byte[4];
        this.rh4FastLoops = null;
        this.rh4IndexedFastLoops = null;
        this.rh4MenuEaten = false;
        this.rh4BackDrawRoutines = null;
        this.rh4FrameRateArray = new int[10];
        this.rhObjectList = null;
        this.rh4Box2DObject = false;
        this.modalSubapp = null;
        this.rh4ForEachs = null;
        this.rh4CurrentForEach2 = null;
        this.bPaused = false;
        this.eoglList = null;
    }

    public CRun(CRunApp app) {
        this.Table_InOut = new short[]{0, 1, 2, 0, 4, 5, 6, 0, 8, 9, 10, 0, 0, 0, 0, 0};
        this.rhPlayer = new byte[4];
        this.rhEvtProg = null;
        this.rh2OldPlayer = new byte[4];
        this.rh2NewPlayer = new byte[4];
        this.rh2InputMask = new byte[4];
        this.rh4FastLoops = null;
        this.rh4IndexedFastLoops = null;
        this.rh4MenuEaten = false;
        this.rh4BackDrawRoutines = null;
        this.rh4FrameRateArray = new int[10];
        this.rhObjectList = null;
        this.rh4Box2DObject = false;
        this.modalSubapp = null;
        this.rh4ForEachs = null;
        this.rh4CurrentForEach2 = null;
        this.bPaused = false;
        this.eoglList = null;
        this.rhApp = app;
        this.rhFrame = app.frame;
        this.rh4Results = new CValue[128];
        this.rh4Operators = new CExp[128];
        for (int n = 0; n < 128; n++) {
            this.rh4Results[n] = new CValue();
        }
        this.rh4OpeNull = new EXP_END();
        this.rh4OpeNull.code = 0;
    }

    public int allocRunHeader() {
        this.rhObjectList = new CObject[this.rhFrame.maxObjects];
        this.rhEvtProg = this.rhFrame.evtProg;
        this.rhMaxOI = 0;
        COI oi = this.rhApp.OIList.getFirstOI();
        while (oi != null) {
            if (oi.oiType >= 2) {
                this.rhMaxOI++;
            }
            oi = this.rhApp.OIList.getNextOI();
        }
        this.rhOiList = new CObjInfo[this.rhMaxOI];
        Arrays.fill(this.rhOiList, 0, this.rhMaxOI, (Object) null);
        if (this.rhFrame.m_wRandomSeed == -1) {
            int tick = (int) System.currentTimeMillis();
            this.rh3Graine = (short) tick;
        } else {
            this.rh3Graine = this.rhFrame.m_wRandomSeed;
        }
        this.random = new Random(this.rh3Graine);
        this.spriteGen = new CSpriteGen(this.rhApp.imageBank, this.rhApp, this.rhFrame);
        this.rhDestroyList = new int[(this.rhFrame.maxObjects / 32) + 1];
        this.rh4FastLoops = new HashMap();
        this.rh4CurrentFastLoop = "";
        this.rh4CurrentIndexedFastLoop = -1;
        this.rh4PosOnLoop = null;
        this.rh4IndexedFastLoops = null;
        if (this.rhEvtProg.numberOfIndexedFastLoops != 0) {
            this.rh4PosOnLoop = new ArrayList<>(this.rhEvtProg.numberOfIndexedFastLoops);
            this.rh4IndexedFastLoops = new ArrayList<>(this.rhEvtProg.numberOfIndexedFastLoops);
            for (int i = 0; i < this.rhEvtProg.numberOfIndexedFastLoops; i++) {
                CPosOnLoop posOnLoop = new CPosOnLoop(null);
                this.rh4PosOnLoop.add(posOnLoop);
                CLoop loop = new CLoop();
                this.rh4IndexedFastLoops.add(loop);
            }
        }
        this.rhMaxObjects = this.rhFrame.maxObjects;
        this.rhNPlayers = Math.max((int) this.rhEvtProg.nPlayers, this.rhNPlayers);
        this.rhWindowX = this.rhFrame.leX;
        this.rhWindowY = this.rhFrame.leY;
        this.rhLevelSx = this.rhFrame.leVirtualRect.right;
        if (this.rhLevelSx == -1) {
            this.rhLevelSx = 2147479552;
        }
        this.rhLevelSy = this.rhFrame.leVirtualRect.bottom;
        if (this.rhLevelSy == -1) {
            this.rhLevelSy = 2147479552;
        }
        this.rhNObjects = 0;
        this.rhStopFlag = (byte) 0;
        this.rhQuit = (short) 0;
        this.rhQuitBis = (short) 0;
        this.rhGameFlags = (short) (this.rhGameFlags & 128);
        this.rhGameFlags = (short) (this.rhGameFlags | 4);
        this.rh3Panic = 0;
        this.rh4MouseXCenter = this.rhFrame.leEditWinWidth / 2;
        this.rh4MouseYCenter = this.rhFrame.leEditWinHeight / 2;
        this.rh4FrameRatePos = 0;
        this.rh4FrameRatePrevious = 0;
        this.rh4BackDrawRoutines = null;
        this.rh4SaveFrame = 0;
        this.rh4SaveFrameCount = -2;
        this.rh4MvtTimerCoef = 0.0d;
        this.rhGameFlags = (short) (this.rhGameFlags | 64);
        this.rhFrame.rhOK = true;
        this.rhJoystickMask = 255;
        this.rhApp.updateWindowPos();
        return 0;
    }

    public void freeRunHeader() {
        this.rhFrame.rhOK = false;
        this.rhObjectList = null;
        this.rhOiList = null;
        this.rhDestroyList = null;
        this.rh4PSaveFilename = null;
        this.rh4CurrentFastLoop = null;
        if (this.rh4FastLoops != null) {
            if (!this.rh4FastLoops.isEmpty()) {
                this.rh4FastLoops.clear();
            }
            this.rh4FastLoops = null;
        }
        if (this.rh4PosOnLoop != null) {
            if (!this.rh4PosOnLoop.isEmpty()) {
                this.rh4PosOnLoop.clear();
            }
            this.rh4PosOnLoop = null;
        }
        this.spriteGen = null;
        if (this.rh4BackDrawRoutines != null) {
            this.rh4BackDrawRoutines.clear();
        }
    }

    public int initRunLoop(boolean bFade) {
        int error = allocRunHeader();
        if (error != 0) {
            return error;
        }
        if (bFade) {
            this.rhGameFlags = (short) (this.rhGameFlags | 16);
        }
        initAsmLoop();
        y_InitLevel();
        int error2 = prepareFrame();
        if (error2 != 0) {
            return error2;
        }
        int error3 = createFrameObjects(bFade);
        if (error3 != 0) {
            return error3;
        }
        redrawLevel(258);
        loadGlobalObjectsData();
        this.rhEvtProg.prepareProgram();
        this.rhEvtProg.assemblePrograms(this);
        this.rhQuitParam = 0;
        f_InitLoop();
        this.rh2PauseTimer = 0L;
        this.rhTimerOld = System.currentTimeMillis();
        this.pauseEOLCount = -1;
        return 0;
    }

    public void resetTimer() {
        this.rh2PauseTimer = 0L;
        this.rhTimerOld = System.currentTimeMillis();
        this.pauseEOLCount = -1;
    }

    public int doRunLoop() {
        CRunApp cRunApp = this.rhApp;
        cRunApp.appRunFlags = (short) (cRunApp.appRunFlags | 4);
        int quit = f_GameLoop();
        CRunApp cRunApp2 = this.rhApp;
        cRunApp2.appRunFlags = (short) (cRunApp2.appRunFlags & (-5));
        if ((this.rhGameFlags & 16) != 0) {
            f_RemoveObjects();
            this.rhFrame.fadeTimerDelta = System.currentTimeMillis() - this.rhTimerOld;
            this.rhFrame.fadeVblDelta = this.rhApp.newGetCptVbl() - this.rhVBLOld;
            y_KillLevel(true);
            this.rhEvtProg.unBranchPrograms();
        }
        if (quit != 0) {
            switch (quit) {
                case -2:
                case 100:
                    this.rhEvtProg.handle_GlobalEvents(-196611);
                    return quit;
                case 5:
                    this.rhQuit = (short) 0;
                    pause();
                    return 0;
                case TypedValues.TYPE_TARGET /* 101 */:
                    if (!this.rhFrame.fade) {
                        this.rhApp.soundPlayer.stopAllSounds();
                        killFrameObjects();
                        y_KillLevel(false);
                        this.rhEvtProg.unBranchPrograms();
                        freeRunHeader();
                        CRunFrame cRunFrame = this.rhFrame;
                        this.rhFrame.leLastScrlX = 0;
                        cRunFrame.leX = 0;
                        CRunFrame cRunFrame2 = this.rhFrame;
                        this.rhFrame.leLastScrlY = 0;
                        cRunFrame2.leY = 0;
                        allocRunHeader();
                        initAsmLoop();
                        y_InitLevel();
                        prepareFrame();
                        this.rhApp.CreateLayerEffects(this.rhFrame);
                        createFrameObjects(false);
                        loadGlobalObjectsData();
                        redrawLevel(10);
                        this.rhEvtProg.prepareProgram();
                        this.rhEvtProg.assemblePrograms(this);
                        f_InitLoop();
                        this.rhQuitParam = 0;
                        return 0;
                    }
                    return quit;
                case LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY /* 102 */:
                    appletPause();
                    return this.rhQuit;
                default:
                    return quit;
            }
        }
        return quit;
    }

    public void appletPause() {
        pause();
        do {
            try {
                Thread.sleep(20L);
            } catch (InterruptedException e) {
            }
        } while (this.rhQuit == 102);
        resume();
    }

    public int killRunLoop(int quit, boolean bLeaveSamples) {
        if (quit > 100) {
            quit = -2;
        }
        int quitParam = this.rhQuitParam;
        saveGlobalObjectsData();
        killFrameObjects();
        y_KillLevel(bLeaveSamples);
        this.rhEvtProg.unBranchPrograms();
        freeRunHeader();
        return CServices.MAKELONG(quit, quitParam);
    }

    public void y_InitLevel() {
        resetFrameLayers(-1, false);
    }

    public void initAsmLoop() {
        if (this.rh3Panic == 0) {
            this.spriteGen.winSetColMode((short) 1);
            f_ObjMem_Init();
        }
    }

    public void f_ObjMem_Init() {
        Arrays.fill(this.rhObjectList, 0, this.rhMaxObjects, (Object) null);
    }

    public int prepareFrame() {
        this.rhGameFlags = (short) (this.rhGameFlags | 32);
        this.rhGameFlags = (short) (this.rhGameFlags | 512);
        this.rh2CreationCount = (short) 0;
        int count = 0;
        this.rhOiList = new CObjInfo[this.rhMaxOI];
        COI oiPtr = this.rhApp.OIList.getFirstOI();
        while (oiPtr != null) {
            short type = oiPtr.oiType;
            if (type >= 2) {
                this.rhOiList[count] = new CObjInfo();
                this.rhOiList[count].copyData(oiPtr);
                this.rhOiList[count].oilIndex = (short) count;
                this.rhOiList[count].oilHFII = (short) -1;
                if (type == 3 || type == 4) {
                    CLO loPtr = this.rhFrame.LOList.first_LevObj();
                    while (loPtr != null) {
                        if (loPtr.loOiHandle != this.rhOiList[count].oilOi) {
                            loPtr = this.rhFrame.LOList.next_LevObj();
                        } else {
                            this.rhOiList[count].oilHFII = loPtr.loHandle;
                            break;
                        }
                    }
                }
                count++;
                CObjectCommon ocPtr = (CObjectCommon) oiPtr.oiOC;
                if ((ocPtr.ocOEFlags & 16) != 0 && ocPtr.ocMovements != null) {
                    for (short n = 0; n < ocPtr.ocMovements.nMovements; n = (short) (n + 1)) {
                        CMoveDef mvPtr = ocPtr.ocMovements.moveList[n];
                        if (mvPtr.mvType == 1) {
                            this.rhMouseUsed = (byte) (this.rhMouseUsed | (1 << (mvPtr.mvControl - 1)));
                        }
                    }
                }
            }
            oiPtr = this.rhApp.OIList.getNextOI();
        }
        this.rhEvtProg.prepareQualifierList(this.rhOiList);
        for (CLayer layer : this.rhFrame.layers) {
            if (layer != null) {
                layer.nZOrderMax = 1;
            }
        }
        return 0;
    }

    public int createFrameObjects(boolean fade) {
        short creatFlags;
        int n = 0;
        CLO loPtr = this.rhFrame.LOList.first_LevObj();
        while (loPtr != null) {
            COI oiPtr = this.rhApp.OIList.getOIFromHandle(loPtr.loOiHandle);
            CObjectCommon ocPtr = (CObjectCommon) oiPtr.oiOC;
            short type = oiPtr.oiType;
            short creatFlags2 = 8;
            if (loPtr.loParentType == 0) {
                if (type == 3) {
                    creatFlags2 = (short) (8 | 4);
                }
                if ((ocPtr.ocFlags2 & 8) != 0) {
                    creatFlags = creatFlags2;
                } else if (type != 4) {
                    creatFlags = (short) (creatFlags2 | 2);
                }
                if ((!fade || type < 32 || (ocPtr.ocOEFlags & 8) != 0) && (ocPtr.ocOEFlags & 131072) == 0) {
                    f_CreateObject(loPtr.loHandle, loPtr.loOiHandle, Integer.MIN_VALUE, Integer.MIN_VALUE, -1, creatFlags, -1, -1);
                }
            }
            n++;
            loPtr = this.rhFrame.LOList.next_LevObj();
        }
        short creatFlags3 = this.rhGameFlags;
        this.rhGameFlags = (short) (creatFlags3 & (-513));
        return 0;
    }

    public void createRemainingFrameObjects() {
        short creatFlags;
        CRun cRun;
        this.rhGameFlags = (short) (this.rhGameFlags & (-17));
        redrawLevel(258);
        F_ReInitObjects();
        int n = 0;
        CLO loPtr = this.rhFrame.LOList.first_LevObj();
        while (loPtr != null) {
            COI oiPtr = this.rhApp.OIList.getOIFromHandle(loPtr.loOiHandle);
            CObjectCommon ocPtr = (CObjectCommon) oiPtr.oiOC;
            short type = oiPtr.oiType;
            if (type < 32) {
                cRun = this;
            } else if ((ocPtr.ocOEFlags & 8) != 0) {
                cRun = this;
            } else if (loPtr.loParentType != 0) {
                cRun = this;
            } else {
                if ((ocPtr.ocFlags2 & 8) != 0) {
                    creatFlags = 8;
                } else if (type != 3) {
                    cRun = this;
                } else {
                    short creatFlags2 = (short) (8 | 2);
                    creatFlags = creatFlags2;
                }
                if ((ocPtr.ocOEFlags & 131072) != 0) {
                    cRun = this;
                } else {
                    cRun = this;
                    cRun.f_CreateObject(loPtr.loHandle, loPtr.loOiHandle, Integer.MIN_VALUE, Integer.MIN_VALUE, -1, creatFlags, -1, -1);
                }
            }
            n++;
            loPtr = cRun.rhFrame.LOList.next_LevObj();
        }
        this.rhEvtProg.assemblePrograms(this);
        this.rhTimerOld = System.currentTimeMillis() - this.rhFrame.fadeTimerDelta;
        this.rhVBLOld = this.rhApp.newGetCptVbl() - this.rhFrame.fadeVblDelta;
    }

    public void F_ReInitObjects() {
        int count = this.rhNObjects;
        CObject[] localObjectList = this.rhObjectList;
        for (CObject hoPtr : localObjectList) {
            if (hoPtr != null) {
                count--;
                if (hoPtr.ros != null) {
                    hoPtr.ros.reInit_Spr(false);
                }
                if (count == 0) {
                    return;
                }
            }
        }
    }

    public void killFrameObjects() {
        short n = 0;
        for (CObject pHo : this.rhObjectList) {
            if (this.rhNObjects == 0) {
                break;
            }
            if (pHo != null && (pHo.hoType < 32 || pHo.hoCommon.ocIdentifier != 1110590791)) {
                f_KillObject(n, true);
            }
            n = (short) (n + 1);
        }
        short n2 = 0;
        for (CObject pHo2 : this.rhObjectList) {
            if (this.rhNObjects != 0) {
                if (pHo2 != null && pHo2.hoType >= 32 && pHo2.hoCommon.ocIdentifier == 1110590791) {
                    f_KillObject(n2, true);
                }
                n2 = (short) (n2 + 1);
            } else {
                return;
            }
        }
    }

    public void y_KillLevel(boolean bLeaveSamples) {
        resetFrameLayers(-1, true);
        if (!bLeaveSamples && (this.rhApp.gaNewFlags & 1) == 0) {
            this.rhApp.soundPlayer.stopAllSounds();
            this.rhApp.musicPlayer.stopAllMusics();
        }
    }

    public void resetFrameLayers(int nLayer, boolean bDeleteFrame) {
        int nLayers;
        if (nLayer == -1) {
            nLayers = this.rhFrame.nLayers;
        } else {
            nLayers = nLayer + 1;
        }
        for (int i = 0; i < nLayers; i++) {
            CLayer pLayer = this.rhFrame.layers[i];
            int nLOs = pLayer.nBkdLOs;
            for (int j = 0; j < nLOs; j++) {
                CLO plo = this.rhFrame.LOList.getLOFromIndex((short) (pLayer.nFirstLOIndex + j));
                for (int ns = 0; ns < 4; ns++) {
                    if (plo.loSpr[ns] != null) {
                        if (bDeleteFrame && plo.loSpr[ns].sprEffectShader != -1) {
                            GLRenderer.inst.removeShader(plo.loSpr[ns].sprEffectShader);
                            plo.loSpr[ns].sprEffectShader = -1;
                        }
                        this.spriteGen.delSpriteFast(plo.loSpr[ns]);
                        plo.loSpr[ns] = null;
                    }
                }
                COI poi = this.rhApp.OIList.getOIFromHandle(plo.loOiHandle);
                if (bDeleteFrame && poi.oiOC.ocEffect != null) {
                    poi.oiOC.ocEffect.destroy();
                    poi.oiOC.ocEffect = null;
                }
            }
            if (pLayer.pBkd2 != null) {
                int pLayer_pBkd2_size = pLayer.pBkd2.size();
                for (int j2 = 0; j2 < pLayer_pBkd2_size; j2++) {
                    CBkd2 pbkd = pLayer.pBkd2.get(j2);
                    for (int ns2 = 0; ns2 < 4; ns2++) {
                        if (pbkd.pSpr[ns2] != null) {
                            if (bDeleteFrame && pbkd.pSpr[ns2].sprEffectShader != -1) {
                                GLRenderer.inst.removeShader(pbkd.pSpr[ns2].sprEffectShader);
                            }
                            this.spriteGen.delSpriteFast(pbkd.pSpr[ns2]);
                            pbkd.pSpr[ns2] = null;
                        }
                    }
                    if (pbkd.bkdEffect != null) {
                        pbkd.bkdEffect.destroy();
                        pbkd.bkdEffect = null;
                    }
                }
            }
            pLayer.dwOptions = pLayer.backUp_dwOptions;
            pLayer.xCoef = pLayer.backUp_xCoef;
            pLayer.yCoef = pLayer.backUp_yCoef;
            pLayer.nBkdLOs = pLayer.backUp_nBkdLOs;
            pLayer.nFirstLOIndex = pLayer.backUp_nFirstLOIndex;
            pLayer.dy = 0;
            pLayer.dx = 0;
            pLayer.y = 0;
            pLayer.x = 0;
            pLayer.pBkd2 = null;
            pLayer.pLadders = null;
            if (pLayer.m_loZones != null) {
                pLayer.m_loZones.clear();
            }
            pLayer.m_loZones = null;
            if (bDeleteFrame && (pLayer.effect & 65535) == 13) {
                if (pLayer.effectEx != null) {
                    pLayer.effectEx.destroy();
                    pLayer.effectShader = -1;
                }
                pLayer.effectEx = null;
            }
        }
    }

    void f_RemoveObjects() {
        int count = this.rhNObjects;
        CObject[] localObjectList = this.rhObjectList;
        for (CObject hoPtr : localObjectList) {
            if (hoPtr != null) {
                count--;
                if (hoPtr.ros != null && hoPtr.roc.rcSprite != null) {
                    hoPtr.ros.rsZOrder = hoPtr.roc.rcSprite.sprZOrder;
                    this.spriteGen.delSpriteFast(hoPtr.roc.rcSprite);
                }
                if (count == 0) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0191  */
    public void saveGlobalObjectsData() {
        short s;
        String str;
        CRun cRun = this;
        int rhOiList_length = cRun.rhOiList.length;
        int oil = 0;
        while (oil < rhOiList_length) {
            CObjInfo oilPtr = cRun.rhOiList[oil];
            short o = oilPtr.oilObject;
            if (oilPtr.oilOi != Short.MAX_VALUE) {
                short s2 = Short.MIN_VALUE;
                if ((o & Short.MIN_VALUE) != 0) {
                    rhOiList_length = rhOiList_length;
                } else {
                    COI oiPtr = cRun.rhApp.OIList.getOIFromHandle(oilPtr.oilOi);
                    if ((oiPtr.oiFlags & 4) == 0) {
                        rhOiList_length = rhOiList_length;
                    } else {
                        CObject hoPtr = cRun.rhObjectList[o];
                        int rhOiList_length2 = 7;
                        short s3 = 3;
                        if (oilPtr.oilType != 3 && oilPtr.oilType != 7 && hoPtr.rov == null) {
                            rhOiList_length = rhOiList_length;
                        } else {
                            String name = oilPtr.oilName + "::" + Integer.toString(oilPtr.oilType);
                            if (cRun.rhApp.adGO == null) {
                                cRun.rhApp.adGO = new ArrayList<>();
                            }
                            boolean flag = false;
                            CSaveGlobal save = null;
                            int rhApp_adGO_size = cRun.rhApp.adGO.size();
                            for (int obj = 0; obj < rhApp_adGO_size; obj++) {
                                CSaveGlobal save2 = cRun.rhApp.adGO.get(obj);
                                save = save2;
                                if (name.compareTo(save.name) == 0) {
                                    flag = true;
                                    break;
                                }
                            }
                            if (!flag) {
                                save = new CSaveGlobal();
                                save.name = name;
                                save.objects = new ArrayList<>();
                                cRun.rhApp.adGO.add(save);
                            } else {
                                save.objects.clear();
                            }
                            while (true) {
                                CObject hoPtr2 = cRun.rhObjectList[o];
                                if (oilPtr.oilType == s3) {
                                    CText text = (CText) hoPtr2;
                                    CSaveGlobalText saveText = new CSaveGlobalText();
                                    s = s2;
                                    saveText.text = text.rsTextBuffer;
                                    saveText.rsMini = text.rsMini;
                                    save.objects.add(saveText);
                                } else {
                                    s = s2;
                                    if (oilPtr.oilType == rhOiList_length2) {
                                        CCounter counter = (CCounter) hoPtr2;
                                        CSaveGlobalCounter saveCounter = new CSaveGlobalCounter();
                                        saveCounter.value = new CValue(counter.rsValue);
                                        saveCounter.rsMini = counter.rsMini;
                                        saveCounter.rsMaxi = counter.rsMaxi;
                                        saveCounter.rsMiniDouble = counter.rsMiniDouble;
                                        saveCounter.rsMaxiDouble = counter.rsMaxiDouble;
                                        save.objects.add(saveCounter);
                                    } else {
                                        CSaveGlobalValues saveValues = new CSaveGlobalValues();
                                        saveValues.rvNumberOfValues = hoPtr2.rov.rvNumberOfValues;
                                        saveValues.flags = hoPtr2.rov.rvValueFlags;
                                        saveValues.values = new CValue[hoPtr2.rov.rvNumberOfValues];
                                        int n = 0;
                                        while (true) {
                                            str = null;
                                            if (n >= hoPtr2.rov.rvNumberOfValues) {
                                                break;
                                            }
                                            saveValues.values[n] = null;
                                            if (hoPtr2.rov.rvValues[n] != null) {
                                                saveValues.values[n] = new CValue(hoPtr2.rov.rvValues[n]);
                                            }
                                            n++;
                                        }
                                        saveValues.rvNumberOfStrings = hoPtr2.rov.rvNumberOfStrings;
                                        saveValues.strings = new String[hoPtr2.rov.rvNumberOfStrings];
                                        int n2 = 0;
                                        while (n2 < hoPtr2.rov.rvNumberOfStrings) {
                                            saveValues.strings[n2] = str;
                                            if (hoPtr2.rov.rvStrings[n2] != null) {
                                                saveValues.strings[n2] = new String(hoPtr2.rov.rvStrings[n2]);
                                            }
                                            n2++;
                                            str = null;
                                        }
                                        save.objects.add(saveValues);
                                    }
                                }
                                o = hoPtr2.hoNumNext;
                                if ((o & s) != 0) {
                                    break;
                                }
                                cRun = this;
                                rhOiList_length = rhOiList_length;
                                s2 = s;
                                rhOiList_length2 = 7;
                                s3 = 3;
                            }
                        }
                    }
                }
            } else {
                rhOiList_length = rhOiList_length;
            }
            oil++;
            cRun = this;
            rhOiList_length = rhOiList_length;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x016a  */
    public void loadGlobalObjectsData() {
        CRun cRun = this;
        if (cRun.rhApp.adGO == null) {
            return;
        }
        int rhOiList_length = cRun.rhOiList.length;
        int oil = 0;
        while (oil < rhOiList_length) {
            CObjInfo oilPtr = cRun.rhOiList[oil];
            short o = oilPtr.oilObject;
            if (oilPtr.oilOi != Short.MAX_VALUE) {
                int rhOiList_length2 = 32768;
                if ((o & Short.MIN_VALUE) != 0) {
                    rhOiList_length = rhOiList_length;
                } else {
                    COI oiPtr = cRun.rhApp.OIList.getOIFromHandle(oilPtr.oilOi);
                    if ((oiPtr.oiFlags & 4) == 0) {
                        rhOiList_length = rhOiList_length;
                    } else {
                        String name = oilPtr.oilName + "::" + Integer.toString(oilPtr.oilType);
                        int rhApp_adGO_size = cRun.rhApp.adGO.size();
                        int obj = 0;
                        while (true) {
                            if (obj >= rhApp_adGO_size) {
                                rhOiList_length = rhOiList_length;
                                break;
                            }
                            CSaveGlobal save = cRun.rhApp.adGO.get(obj);
                            if (name.compareTo(save.name) != 0) {
                                obj++;
                                cRun = this;
                                rhOiList_length2 = rhOiList_length2;
                            } else {
                                int count = 0;
                                while (true) {
                                    CObject hoPtr = cRun.rhObjectList[o];
                                    if (oilPtr.oilType == 3) {
                                        CSaveGlobalText saveText = (CSaveGlobalText) save.objects.get(count);
                                        CText text = (CText) hoPtr;
                                        text.rsTextBuffer = saveText.text;
                                        text.rsMini = saveText.rsMini;
                                    } else if (oilPtr.oilType == 7) {
                                        CSaveGlobalCounter saveCounter = (CSaveGlobalCounter) save.objects.get(count);
                                        CCounter counter = (CCounter) hoPtr;
                                        counter.rsValue = new CValue(saveCounter.value);
                                        counter.rsMini = saveCounter.rsMini;
                                        counter.rsMaxi = saveCounter.rsMaxi;
                                        counter.rsMiniDouble = saveCounter.rsMiniDouble;
                                        counter.rsMaxiDouble = saveCounter.rsMaxiDouble;
                                    } else {
                                        CSaveGlobalValues saveValues = (CSaveGlobalValues) save.objects.get(count);
                                        if (saveValues.rvNumberOfValues > hoPtr.rov.rvNumberOfValues && !hoPtr.rov.extendValues(saveValues.rvNumberOfValues)) {
                                            return;
                                        }
                                        if (saveValues.rvNumberOfStrings > hoPtr.rov.rvNumberOfStrings && !hoPtr.rov.extendStrings(saveValues.rvNumberOfStrings)) {
                                            return;
                                        }
                                        hoPtr.rov.rvNumberOfValues = saveValues.rvNumberOfValues;
                                        hoPtr.rov.rvNumberOfStrings = saveValues.rvNumberOfStrings;
                                        hoPtr.rov.rvValueFlags = saveValues.flags;
                                        for (int n = 0; n < saveValues.rvNumberOfValues; n++) {
                                            if (saveValues.values[n] != null) {
                                                hoPtr.rov.rvValues[n] = null;
                                                hoPtr.rov.rvValues[n] = new CValue(saveValues.values[n]);
                                            }
                                        }
                                        for (int n2 = 0; n2 < saveValues.rvNumberOfStrings; n2++) {
                                            if (saveValues.strings[n2] != null) {
                                                hoPtr.rov.rvStrings[n2] = new String(saveValues.strings[n2]);
                                            }
                                        }
                                    }
                                    o = hoPtr.hoNumNext;
                                    if ((o & rhOiList_length2) != 0 || (count = count + 1) >= save.objects.size()) {
                                        break;
                                    }
                                    cRun = this;
                                    rhOiList_length = rhOiList_length;
                                    rhOiList_length2 = rhOiList_length2;
                                }
                            }
                        }
                    }
                }
            } else {
                rhOiList_length = rhOiList_length;
            }
            oil++;
            cRun = this;
            rhOiList_length = rhOiList_length;
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0290  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:136:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:137:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:138:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:141:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:144:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:147:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:150:0x030e  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x01c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x01c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0186 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x012c  */
    /* JADX WARN: Code duplicated, block: B:68:0x013e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0149 A[LOOP:3: B:66:0x0137->B:71:0x0149, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x0150  */
    /* JADX WARN: Code duplicated, block: B:75:0x0159  */
    /* JADX WARN: Code duplicated, block: B:77:0x0161  */
    /* JADX WARN: Code duplicated, block: B:79:0x0168  */
    /* JADX WARN: Code duplicated, block: B:82:0x017e  */
    /* JADX WARN: Code duplicated, block: B:86:0x018a A[LOOP:6: B:85:0x0188->B:86:0x018a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x01b9 A[LOOP:5: B:80:0x0174->B:88:0x01b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f3  */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [Animations.CRAni, Sprites.CRSpr, Values.CRVal] */
    public int f_CreateObject(short hlo, short oi, int coordX, int coordY, int initDir, short flags, int nLayer, int numCreation) {
        short flags2;
        CObject hoPtr;
        int numCreation2;
        int y;
        int nLayer2;
        int nLayer3;
        ?? r1;
        short oil;
        int i;
        int firstFreePos;
        CQualToOiList allOisPerQualifier;
        int oilPos;
        int noi;
        boolean bAddToEnd;
        int noi2;
        int oilPos2;
        int noi3;
        short nextOil;
        int noi4;
        int oilPos3;
        int noi5;
        CCreateObjectInfo cob = new CCreateObjectInfo();
        CLO loPtr = null;
        if (hlo != -1) {
            loPtr = this.rhFrame.LOList.getLOFromHandle(hlo);
        }
        COI oiPtr = this.rhApp.OIList.getOIFromHandle(oi);
        CObjectCommon ocPtr = (CObjectCommon) oiPtr.oiOC;
        if ((ocPtr.ocFlags2 & 8) != 0) {
            flags2 = flags;
        } else {
            flags2 = (short) (flags | 2);
        }
        if (this.rhNObjects < this.rhMaxObjects) {
            switch (oiPtr.oiType) {
                case 2:
                    hoPtr = new CActive();
                    break;
                case 3:
                    hoPtr = new CText();
                    break;
                case 4:
                    hoPtr = new CQuestion();
                    break;
                case 5:
                    hoPtr = new CScore();
                    break;
                case 6:
                    hoPtr = new CLives();
                    break;
                case 7:
                    hoPtr = new CCounter();
                    break;
                case 8:
                default:
                    hoPtr = new CExtension(oiPtr.oiType, this);
                    if (((CExtension) hoPtr).ext == null) {
                        hoPtr = null;
                    }
                    break;
                case 9:
                    hoPtr = new CCCA();
                    break;
            }
            if (hoPtr != null) {
                if (numCreation >= 0) {
                    numCreation2 = numCreation;
                } else {
                    int numCreation3 = 0;
                    while (numCreation3 < this.rhMaxObjects && this.rhObjectList[numCreation3] != null) {
                        numCreation3++;
                    }
                    numCreation2 = numCreation3;
                }
                if (numCreation2 >= this.rhMaxObjects) {
                    return -1;
                }
                this.rhObjectList[numCreation2] = hoPtr;
                this.rhNObjects++;
                hoPtr.hoIdentifier = ocPtr.ocIdentifier;
                hoPtr.hoOEFlags = ocPtr.ocOEFlags;
                if ((hoPtr.hoOEFlags & 128) != 0 || (hoPtr instanceof CCCA)) {
                    hoPtr.hoOEFlags |= 512;
                }
                if (numCreation2 > this.rh4ObjectCurCreate) {
                    this.rh4ObjectAddCreate++;
                }
                hoPtr.hoNumber = (short) numCreation2;
                this.rh2CreationCount = (short) (this.rh2CreationCount + 1);
                if (this.rh2CreationCount == 0) {
                    this.rh2CreationCount = (short) 1;
                }
                hoPtr.hoCreationId = this.rh2CreationCount;
                hoPtr.hoOi = oi;
                hoPtr.hoHFII = hlo;
                hoPtr.hoType = oiPtr.oiType;
                oi_Insert(hoPtr);
                hoPtr.hoAdRunHeader = this;
                hoPtr.hoCallRoutine = true;
                CObjInfo oilPtr = hoPtr.hoOiList;
                if (oilPtr.oilRealQualifiers != null) {
                    short oil2 = oilPtr.oilIndex;
                    short[] sArr = oilPtr.oilRealQualifiers;
                    int length = sArr.length;
                    int i2 = 0;
                    while (i2 < length) {
                        short qualNum = sArr[i2];
                        boolean bIn = false;
                        CQualToOiList currentOisPerQualifier = this.rhEvtProg.qualToOiList[qualNum];
                        int firstFreePos2 = currentOisPerQualifier.qoiList.length;
                        int noi6 = 0;
                        while (noi6 < firstFreePos2) {
                            int firstFreePos3 = firstFreePos2;
                            if (currentOisPerQualifier.qoiList[noi6 + 1] < 0) {
                                firstFreePos2 = noi6;
                            } else if (currentOisPerQualifier.qoiList[noi6 + 1] != oil2) {
                                noi6 += 2;
                                firstFreePos2 = firstFreePos3;
                            } else {
                                bIn = true;
                                firstFreePos2 = firstFreePos3;
                            }
                            if (bIn) {
                                oil = oil2;
                                i = i2;
                            } else {
                                firstFreePos = firstFreePos2;
                                allOisPerQualifier = this.rhEvtProg.qualToOiListFull[qualNum];
                                oilPos = -1;
                                noi = 0;
                                while (true) {
                                    i = i2;
                                    if (noi >= allOisPerQualifier.qoiList.length) {
                                        if (allOisPerQualifier.qoiList[noi + 1] == oil2) {
                                            noi += 2;
                                            i2 = i;
                                        } else {
                                            oilPos = noi;
                                        }
                                    }
                                }
                                if (oilPos >= 0) {
                                    bAddToEnd = true;
                                    noi2 = noi;
                                    if (currentOisPerQualifier.qoiList[0] >= 0) {
                                        oilPos2 = oilPos + 2;
                                        noi3 = noi2;
                                        while (true) {
                                            if (bAddToEnd) {
                                                oil = oil2;
                                                if (oilPos2 < allOisPerQualifier.qoiList.length) {
                                                    nextOil = allOisPerQualifier.qoiList[oilPos2 + 1];
                                                    CQualToOiList allOisPerQualifier2 = allOisPerQualifier;
                                                    noi4 = 0;
                                                    while (true) {
                                                        oilPos3 = oilPos2;
                                                        if (currentOisPerQualifier.qoiList[noi4 + 1] >= 0) {
                                                            noi3 = noi4;
                                                            break;
                                                        }
                                                        if (currentOisPerQualifier.qoiList[noi4 + 1] == nextOil) {
                                                            noi4 += 2;
                                                            oilPos2 = oilPos3;
                                                        } else {
                                                            noi5 = firstFreePos;
                                                            while (noi5 > noi4) {
                                                                currentOisPerQualifier.qoiList[noi5] = currentOisPerQualifier.qoiList[noi5 - 2];
                                                                currentOisPerQualifier.qoiList[noi5 + 1] = currentOisPerQualifier.qoiList[noi5 - 1];
                                                                noi5 -= 2;
                                                                noi4 = noi4;
                                                            }
                                                            noi3 = noi4;
                                                            currentOisPerQualifier.qoiList[noi3] = oi;
                                                            currentOisPerQualifier.qoiList[noi3 + 1] = oil;
                                                            bAddToEnd = false;
                                                            break;
                                                        }
                                                    }
                                                    oilPos2 = oilPos3 + 2;
                                                    oil2 = oil;
                                                    allOisPerQualifier = allOisPerQualifier2;
                                                }
                                            } else {
                                                oil = oil2;
                                            }
                                        }
                                    } else {
                                        oil = oil2;
                                    }
                                    if (bAddToEnd) {
                                        currentOisPerQualifier.qoiList[firstFreePos] = oi;
                                        currentOisPerQualifier.qoiList[firstFreePos + 1] = oil;
                                    }
                                } else {
                                    oil = oil2;
                                }
                            }
                            i2 = i + 1;
                            oil2 = oil;
                        }
                        if (bIn) {
                            firstFreePos = firstFreePos2;
                            allOisPerQualifier = this.rhEvtProg.qualToOiListFull[qualNum];
                            oilPos = -1;
                            noi = 0;
                            while (true) {
                                i = i2;
                                if (noi >= allOisPerQualifier.qoiList.length) {
                                    if (allOisPerQualifier.qoiList[noi + 1] == oil2) {
                                        noi += 2;
                                        i2 = i;
                                    } else {
                                        oilPos = noi;
                                    }
                                }
                            }
                            if (oilPos >= 0) {
                                bAddToEnd = true;
                                noi2 = noi;
                                if (currentOisPerQualifier.qoiList[0] >= 0) {
                                    oilPos2 = oilPos + 2;
                                    noi3 = noi2;
                                    while (true) {
                                        if (bAddToEnd) {
                                            oil = oil2;
                                            if (oilPos2 < allOisPerQualifier.qoiList.length) {
                                                nextOil = allOisPerQualifier.qoiList[oilPos2 + 1];
                                                CQualToOiList allOisPerQualifier3 = allOisPerQualifier;
                                                noi4 = 0;
                                                while (true) {
                                                    oilPos3 = oilPos2;
                                                    if (currentOisPerQualifier.qoiList[noi4 + 1] >= 0) {
                                                        noi3 = noi4;
                                                        break;
                                                        break;
                                                    }
                                                    if (currentOisPerQualifier.qoiList[noi4 + 1] == nextOil) {
                                                        noi4 += 2;
                                                        oilPos2 = oilPos3;
                                                    } else {
                                                        noi5 = firstFreePos;
                                                        while (noi5 > noi4) {
                                                            currentOisPerQualifier.qoiList[noi5] = currentOisPerQualifier.qoiList[noi5 - 2];
                                                            currentOisPerQualifier.qoiList[noi5 + 1] = currentOisPerQualifier.qoiList[noi5 - 1];
                                                            noi5 -= 2;
                                                            noi4 = noi4;
                                                        }
                                                        noi3 = noi4;
                                                        currentOisPerQualifier.qoiList[noi3] = oi;
                                                        currentOisPerQualifier.qoiList[noi3 + 1] = oil;
                                                        bAddToEnd = false;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                oilPos2 = oilPos3 + 2;
                                                oil2 = oil;
                                                allOisPerQualifier = allOisPerQualifier3;
                                            }
                                        } else {
                                            oil = oil2;
                                        }
                                    }
                                } else {
                                    oil = oil2;
                                }
                                if (bAddToEnd) {
                                    currentOisPerQualifier.qoiList[firstFreePos] = oi;
                                    currentOisPerQualifier.qoiList[firstFreePos + 1] = oil;
                                }
                            } else {
                                oil = oil2;
                            }
                        } else {
                            oil = oil2;
                            i = i2;
                        }
                        i2 = i + 1;
                        oil2 = oil;
                    }
                }
                if ((oiPtr.oiLoadFlags & 2) == 0) {
                    oiPtr.loadOnCall(this.rhApp);
                }
                hoPtr.hoCommon = ocPtr;
                if ((hoPtr.hoOEFlags & 32768) == 0) {
                    hoPtr.hoOEFlags &= -16385;
                    if ((hoPtr.hoLimitFlags & 512) != 0 && (this.rhFrame.leFlags & 32) != 0) {
                        hoPtr.hoOEFlags |= 16384;
                    }
                    if ((hoPtr.hoLimitFlags & 1280) != 0) {
                        hoPtr.hoOEFlags |= 16384;
                    }
                }
                int x = coordX;
                if (x == Integer.MIN_VALUE) {
                    x = loPtr.loX;
                }
                cob.cobX = x;
                hoPtr.hoX = x;
                if (coordY != Integer.MIN_VALUE) {
                    y = coordY;
                } else {
                    int y2 = loPtr.loY;
                    y = y2;
                }
                cob.cobY = y;
                hoPtr.hoY = y;
                if (loPtr == null) {
                    nLayer2 = nLayer;
                } else {
                    nLayer2 = nLayer;
                    if (nLayer2 == -1) {
                        nLayer3 = loPtr.loLayer;
                    }
                    cob.cobLayer = nLayer3;
                    hoPtr.hoLayer = nLayer3;
                    CLayer pLayer = this.rhFrame.layers[nLayer3];
                    pLayer.nZOrderMax++;
                    cob.cobZOrder = pLayer.nZOrderMax;
                    cob.cobFlags = flags2;
                    cob.cobDir = initDir;
                    cob.cobLevObj = loPtr;
                    hoPtr.roc = null;
                    if ((hoPtr.hoOEFlags & 560) != 0) {
                        hoPtr.roc = new CRCom();
                        hoPtr.roc.init();
                    }
                    hoPtr.rom = null;
                    if ((hoPtr.hoOEFlags & 16) != 0) {
                        r1 = 0;
                    } else {
                        hoPtr.rom = new CRMvt();
                        if ((cob.cobFlags & 1) == 0) {
                            r1 = 0;
                            hoPtr.rom.init(0, hoPtr, ocPtr, cob, -1);
                        } else {
                            r1 = 0;
                        }
                    }
                    hoPtr.roa = r1;
                    if ((hoPtr.hoOEFlags & 32) != 0) {
                        hoPtr.roa = new CRAni();
                        hoPtr.roa.init(hoPtr);
                    }
                    hoPtr.ros = r1;
                    if ((hoPtr.hoOEFlags & 512) != 0) {
                        hoPtr.ros = new CRSpr();
                        hoPtr.ros.init1(hoPtr, ocPtr, cob);
                    }
                    hoPtr.rov = r1;
                    if ((hoPtr.hoOEFlags & 256) != 0) {
                        hoPtr.rov = new CRVal();
                        hoPtr.rov.init(hoPtr, ocPtr, cob);
                    }
                    hoPtr.init(ocPtr, cob);
                    if ((hoPtr.hoOEFlags & 512) != 0) {
                        hoPtr.ros.init2();
                    }
                    this.rhLastCreatedObjectFixedValue = (hoPtr.hoCreationId << 16) | (hoPtr.hoNumber & 65535);
                    return numCreation2;
                }
                nLayer3 = nLayer2;
                cob.cobLayer = nLayer3;
                hoPtr.hoLayer = nLayer3;
                CLayer pLayer2 = this.rhFrame.layers[nLayer3];
                pLayer2.nZOrderMax++;
                cob.cobZOrder = pLayer2.nZOrderMax;
                cob.cobFlags = flags2;
                cob.cobDir = initDir;
                cob.cobLevObj = loPtr;
                hoPtr.roc = null;
                if ((hoPtr.hoOEFlags & 560) != 0) {
                    hoPtr.roc = new CRCom();
                    hoPtr.roc.init();
                }
                hoPtr.rom = null;
                if ((hoPtr.hoOEFlags & 16) != 0) {
                    r1 = 0;
                } else {
                    hoPtr.rom = new CRMvt();
                    if ((cob.cobFlags & 1) == 0) {
                        r1 = 0;
                        hoPtr.rom.init(0, hoPtr, ocPtr, cob, -1);
                    } else {
                        r1 = 0;
                    }
                }
                hoPtr.roa = r1;
                if ((hoPtr.hoOEFlags & 32) != 0) {
                    hoPtr.roa = new CRAni();
                    hoPtr.roa.init(hoPtr);
                }
                hoPtr.ros = r1;
                if ((hoPtr.hoOEFlags & 512) != 0) {
                    hoPtr.ros = new CRSpr();
                    hoPtr.ros.init1(hoPtr, ocPtr, cob);
                }
                hoPtr.rov = r1;
                if ((hoPtr.hoOEFlags & 256) != 0) {
                    hoPtr.rov = new CRVal();
                    hoPtr.rov.init(hoPtr, ocPtr, cob);
                }
                hoPtr.init(ocPtr, cob);
                if ((hoPtr.hoOEFlags & 512) != 0) {
                    hoPtr.ros.init2();
                }
                this.rhLastCreatedObjectFixedValue = (hoPtr.hoCreationId << 16) | (hoPtr.hoNumber & 65535);
                return numCreation2;
            }
        }
        return -1;
    }

    public void f_KillObject(int nObject, boolean bFast) {
        CObject hoPtr = this.rhObjectList[nObject];
        if (hoPtr == null) {
            return;
        }
        if (bFast && hoPtr.hoCreationId == 0) {
            this.rhObjectList[nObject] = null;
            this.rhNObjects--;
            return;
        }
        killShootPtr(hoPtr);
        if (hoPtr.rom != null) {
            hoPtr.rom.kill(bFast);
        }
        if (hoPtr.rov != null) {
            hoPtr.rov.kill(bFast);
        }
        if (hoPtr.ros != null) {
            hoPtr.ros.kill(bFast);
        }
        if (hoPtr.roc != null) {
            hoPtr.roc.kill(bFast);
        }
        hoPtr.kill(bFast);
        oi_Delete(hoPtr);
        CObjInfo poil = hoPtr.hoOiList;
        if (poil != null && poil.oilObject == Short.MIN_VALUE) {
            if (hoPtr.hoEffect != null && hoPtr.ros.rsEffectShader != -1) {
                hoPtr.hoEffect.destroy();
                hoPtr.hoEffect = null;
            }
            COI oiPtr = this.rhApp.OIList.getOIFromHandle(poil.oilOi);
            if (oiPtr != null && (oiPtr.oiFlags & 2) != 0) {
                oiPtr.discard(this.rhApp);
            }
        }
        hoPtr.hoCreationId = (short) 0;
        this.rhObjectList[nObject] = null;
        this.rhNObjects--;
        hoPtr.hoCallRoutine = false;
    }

    public void eoglList_addObject(CRunExtension ext) {
        if (this.eoglList == null) {
            this.eoglList = new ArrayList<>();
        }
        if (!this.eoglList.contains(ext)) {
            this.eoglList.add(ext);
        }
    }

    public void eoglList_call() {
        if (this.eoglList != null && this.eoglList.size() > 0) {
            for (CRunExtension ext : this.eoglList) {
                ext.onEndOfGameLoop();
            }
            this.eoglList.clear();
        }
    }

    public void destroy_Add(int hoNumber) {
        int[] iArr = this.rhDestroyList;
        int i = hoNumber / 32;
        iArr[i] = iArr[i] | (1 << (hoNumber & 31));
        this.rhDestroyPos = (short) (this.rhDestroyPos + 1);
    }

    public void destroy_List() {
        int i;
        boolean z;
        if (this.rhDestroyPos == 0) {
            return;
        }
        for (int nob = 0; nob < this.rhMaxObjects; nob += 32) {
            int dw = this.rhDestroyList[nob / 32];
            if (dw != 0) {
                int i2 = 0;
                this.rhDestroyList[nob / 32] = 0;
                int count = 0;
                while (dw != 0 && count < 32) {
                    if ((dw & 1) == 0) {
                        i = i2;
                    } else {
                        CObject pHo = this.rhObjectList[nob + count];
                        boolean z2 = true;
                        if (pHo != null && pHo.hoOiList.oilNObjects == 1) {
                            this.rhEvtProg.handle_Event(pHo, pHo.hoType | (-2162688));
                            CObjInfo oilPtr = pHo.hoOiList;
                            if (oilPtr.oilRealQualifiers != null) {
                                short oil = oilPtr.oilIndex;
                                short[] sArr = oilPtr.oilRealQualifiers;
                                int length = sArr.length;
                                int i3 = i2;
                                while (i3 < length) {
                                    short qualNum = sArr[i3];
                                    CQualToOiList currentOisPerQualifier = this.rhEvtProg.qualToOiList[qualNum];
                                    int noi = 0;
                                    while (true) {
                                        if (noi >= currentOisPerQualifier.qoiList.length || currentOisPerQualifier.qoiList[noi] < 0) {
                                            z = z2;
                                            break;
                                        }
                                        if (currentOisPerQualifier.qoiList[noi + 1] == oil) {
                                            while (noi < currentOisPerQualifier.qoiList.length - 2 && currentOisPerQualifier.qoiList[noi] >= 0) {
                                                currentOisPerQualifier.qoiList[noi] = currentOisPerQualifier.qoiList[noi + 2];
                                                currentOisPerQualifier.qoiList[noi + 1] = currentOisPerQualifier.qoiList[noi + 3];
                                                noi += 2;
                                                z2 = z2;
                                            }
                                            z = z2;
                                            if (noi >= currentOisPerQualifier.qoiList.length) {
                                                break;
                                            }
                                            currentOisPerQualifier.qoiList[noi] = -1;
                                            currentOisPerQualifier.qoiList[noi + 1] = -1;
                                            break;
                                        }
                                        noi += 2;
                                    }
                                    i3++;
                                    z2 = z;
                                }
                            }
                        }
                        i = 0;
                        f_KillObject(nob + count, false);
                        this.rhDestroyPos = (short) (this.rhDestroyPos - 1);
                    }
                    dw >>= 1;
                    count++;
                    i2 = i;
                }
                if (this.rhDestroyPos == 0) {
                    return;
                }
            }
        }
    }

    void killShootPtr(CObject hoSource) {
        int count = this.rhNObjects;
        CObject[] localObjectList = this.rhObjectList;
        for (CObject hoPtr : localObjectList) {
            if (hoPtr != null) {
                count--;
                if (hoPtr.rom != null && hoPtr.roc.rcMovementType == 13) {
                    CMoveBullet mBullet = (CMoveBullet) hoPtr.rom.rmMovement;
                    if (mBullet.MBul_ShootObject == hoSource && mBullet.MBul_Wait) {
                        mBullet.startBullet();
                    }
                }
                if (count == 0) {
                    return;
                }
            }
        }
    }

    public void oi_Insert(CObject pHo) {
        short oi = pHo.hoOi;
        int num = 0;
        while (num < this.rhMaxOI && this.rhOiList[num].oilOi != oi) {
            num++;
        }
        CObjInfo poil = this.rhOiList[num];
        if ((poil.oilObject & Short.MIN_VALUE) != 0) {
            poil.oilObject = pHo.hoNumber;
            pHo.hoNumPrev = (short) (num | 32768);
            pHo.hoNumNext = Short.MIN_VALUE;
        } else {
            CObject pHo2 = this.rhObjectList[poil.oilObject];
            pHo.hoNumPrev = pHo2.hoNumPrev;
            pHo2.hoNumPrev = pHo.hoNumber;
            pHo.hoNumNext = pHo2.hoNumber;
            poil.oilObject = pHo.hoNumber;
        }
        pHo.hoEvents = poil.oilEvents;
        pHo.hoOiList = poil;
        pHo.hoLimitFlags = poil.oilLimitFlags;
        if (pHo.hoHFII == -1) {
            pHo.hoHFII = poil.oilHFII;
        } else if (poil.oilHFII == -1) {
            poil.oilHFII = pHo.hoHFII;
        }
        poil.oilNObjects++;
    }

    void oi_Delete(CObject pHo) {
        CObjInfo poil = pHo.hoOiList;
        poil.oilNObjects--;
        if (pHo.hoNumPrev >= 0) {
            CObject pHo2 = this.rhObjectList[pHo.hoNumPrev];
            if (pHo.hoNumNext >= 0) {
                CObject pHo3 = this.rhObjectList[pHo.hoNumNext];
                if (pHo2 != null) {
                    pHo2.hoNumNext = pHo.hoNumNext;
                }
                if (pHo3 != null) {
                    pHo3.hoNumPrev = pHo.hoNumPrev;
                    return;
                }
                return;
            }
            if (pHo2 != null) {
                pHo2.hoNumNext = Short.MIN_VALUE;
                return;
            }
            return;
        }
        if (pHo.hoNumNext >= 0) {
            CObject pHo4 = this.rhObjectList[pHo.hoNumNext];
            if (pHo4 != null) {
                pHo4.hoNumPrev = pHo.hoNumPrev;
                poil.oilObject = pHo4.hoNumber;
                return;
            }
            return;
        }
        poil.oilObject = Short.MIN_VALUE;
    }

    public void pauseEOL() {
        this.pauseEOLCount = this.rh4EventCount;
    }

    public void pause() {
        CExtension e;
        this.rh2PauseCompteur++;
        if (this.rh2PauseCompteur == 1) {
            Log.Log("CRun: pause()");
            MMFRuntime.inst.setFrameRate(0);
            this.rh2PauseTimer = System.currentTimeMillis();
            this.rh2PauseVbl = this.rhApp.newGetCptVbl() - this.rhVBLOld;
            int count = this.rhNObjects;
            CObject[] localObjectList = this.rhObjectList;
            for (CObject hoPtr : localObjectList) {
                if (hoPtr != null) {
                    count--;
                    if (hoPtr.hoType == 9 && MMFRuntime.inst.isOnPause) {
                        CCCA ccca = (CCCA) hoPtr;
                        ccca.pause();
                    }
                    if (hoPtr.hoType >= 32 && (e = (CExtension) hoPtr) != null && e.ext != null) {
                        e.ext.pauseRunObject();
                    }
                    if (count == 0) {
                        break;
                    }
                }
            }
            if ((this.rhApp.gaNewFlags & 8) == 0) {
                this.rhApp.soundPlayer.pause2();
            }
        }
    }

    public void resume() {
        CExtension e;
        if (this.rh2PauseCompteur != 0) {
            this.rh2PauseCompteur--;
            if (this.rh2PauseCompteur == 0) {
                Log.Log("CRun: resume()");
                MMFRuntime.inst.setFrameRate(this.rhApp.gaFrameRate);
                int count = this.rhNObjects;
                CObject[] localObjectList = this.rhObjectList;
                for (CObject hoPtr : localObjectList) {
                    if (hoPtr != null) {
                        count--;
                        if (hoPtr.hoType == 9) {
                            CCCA ccca = (CCCA) hoPtr;
                            ccca.resume();
                        }
                        if (hoPtr.hoType >= 32 && (e = (CExtension) hoPtr) != null && e.ext != null) {
                            e.ext.continueRunObject();
                        }
                        if (count == 0) {
                            break;
                        }
                    }
                }
                long tick = System.currentTimeMillis();
                this.rhTimerOld += tick - this.rh2PauseTimer;
                this.rhVBLOld = this.rhApp.newGetCptVbl() - this.rh2PauseVbl;
                this.rh4PauseKey = 0;
                if (this.returnPausedEvent == 0) {
                    this.rhApp.soundPlayer.resume2();
                }
                this.bPaused = false;
                if (this.rhApp.joystick != null) {
                    if (this.rhApp.joystick.joyBack == null || this.rhApp.joystick.joyFront == null) {
                        this.rhApp.joystick.loadImages();
                    }
                }
            }
        }
    }

    public void updateBckgEffectTexture() {
        for (int nLayer = 0; nLayer < this.rhFrame.nLayers; nLayer++) {
            CLayer pLayer = this.rhFrame.layers[nLayer];
            if (pLayer.effectEx != null && pLayer.effectEx.hasExtras && pLayer.effectEx.updateParamTexture()) {
                pLayer.effectEx.refreshParamSurface();
            }
            int nLOs = pLayer.nBkdLOs;
            for (int i = 0; i < nLOs; i++) {
                CLO plo = this.rhFrame.LOList.getLOFromIndex((short) (pLayer.nFirstLOIndex + i));
                COI oiPtr = this.rhApp.OIList.getOIFromHandle(plo.loOiHandle);
                if (oiPtr != null && oiPtr.oiOC != null && oiPtr.oiOC.ocEffect != null && oiPtr.oiOC.ocEffect.updateParamTexture()) {
                    oiPtr.oiOC.ocEffect.refreshParamSurface();
                }
            }
        }
        if (this.rhFrame.hasFrameEffect && this.rhFrame.effectEx != null && this.rhFrame.effectEx.hasExtras && this.rhFrame.effectEx.updateParamTexture()) {
            this.rhFrame.effectEx.refreshParamSurface();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0211  */
    /* JADX WARN: Code duplicated, block: B:102:0x021b  */
    /* JADX WARN: Code duplicated, block: B:103:0x021e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0228  */
    /* JADX WARN: Code duplicated, block: B:107:0x022b  */
    /* JADX WARN: Code duplicated, block: B:109:0x022e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0232  */
    /* JADX WARN: Code duplicated, block: B:120:0x0268  */
    /* JADX WARN: Code duplicated, block: B:122:0x0270  */
    /* JADX WARN: Code duplicated, block: B:123:0x0272  */
    /* JADX WARN: Code duplicated, block: B:126:0x027b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0291  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:144:0x0353 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x0384  */
    /* JADX WARN: Code duplicated, block: B:153:0x038b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0397  */
    /* JADX WARN: Code duplicated, block: B:159:0x03b8 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:161:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:163:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:164:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:167:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:168:0x0402  */
    /* JADX WARN: Code duplicated, block: B:169:0x0408  */
    /* JADX WARN: Code duplicated, block: B:171:0x040c  */
    /* JADX WARN: Code duplicated, block: B:172:0x041a  */
    /* JADX WARN: Code duplicated, block: B:174:0x0420  */
    /* JADX WARN: Code duplicated, block: B:177:0x042f  */
    /* JADX WARN: Code duplicated, block: B:178:0x043b  */
    /* JADX WARN: Code duplicated, block: B:180:0x043f  */
    /* JADX WARN: Code duplicated, block: B:182:0x0454  */
    /* JADX WARN: Code duplicated, block: B:184:0x045a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0466  */
    /* JADX WARN: Code duplicated, block: B:187:0x046a  */
    /* JADX WARN: Code duplicated, block: B:190:0x047d  */
    /* JADX WARN: Code duplicated, block: B:191:0x0485  */
    /* JADX WARN: Code duplicated, block: B:192:0x048b  */
    /* JADX WARN: Code duplicated, block: B:194:0x0491  */
    /* JADX WARN: Code duplicated, block: B:195:0x049d  */
    /* JADX WARN: Code duplicated, block: B:197:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:200:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:201:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:202:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:204:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:215:0x04e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:221:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:224:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:227:0x0511  */
    /* JADX WARN: Code duplicated, block: B:230:0x0517  */
    /* JADX WARN: Code duplicated, block: B:235:0x0532  */
    /* JADX WARN: Code duplicated, block: B:239:0x054a  */
    /* JADX WARN: Code duplicated, block: B:242:0x0552  */
    /* JADX WARN: Code duplicated, block: B:243:0x0582  */
    /* JADX WARN: Code duplicated, block: B:245:0x05a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:310:0x0737  */
    /* JADX WARN: Code duplicated, block: B:313:0x073d  */
    /* JADX WARN: Code duplicated, block: B:362:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:365:0x08f0 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:368:0x0911  */
    /* JADX WARN: Code duplicated, block: B:370:0x0917  */
    /* JADX WARN: Code duplicated, block: B:372:0x091b  */
    /* JADX WARN: Code duplicated, block: B:373:0x092b  */
    /* JADX WARN: Code duplicated, block: B:375:0x0930  */
    /* JADX WARN: Code duplicated, block: B:377:0x0936  */
    /* JADX WARN: Code duplicated, block: B:378:0x0939  */
    /* JADX WARN: Code duplicated, block: B:383:0x097c  */
    /* JADX WARN: Code duplicated, block: B:384:0x0988  */
    /* JADX WARN: Code duplicated, block: B:387:0x0991  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01db  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:97:0x0201  */
    /* JADX WARN: Code duplicated, block: B:98:0x0209  */
    public void redrawLevel(int flags) {
        boolean flgColMaskEmpty;
        boolean flgColMaskEmpty2;
        boolean z;
        boolean bWrapHorz;
        boolean z2;
        boolean bWrapVert;
        boolean bWrap;
        int dxLayer;
        int dyLayer;
        int dxLayer2;
        int dyLayer2;
        int dxLayer3;
        int dyLayer3;
        int nLOs;
        int dxLayer4;
        boolean z3;
        int typeObj;
        int nSprite;
        int i;
        int i2;
        int nPlayfieldHeight;
        int nLayer;
        int nPlayfieldWidth;
        boolean bTotalColMask;
        int lgEdit;
        boolean bUpdateColMask;
        boolean bSkipLayer0;
        int lgEdit2;
        CLayer pLayer;
        CLO plo;
        boolean flgColMaskEmpty3;
        int nLayer2;
        int dwWrapFlags;
        CLO plo2;
        short s;
        boolean bOut;
        COI poi;
        COC poc;
        CLayer pLayer2;
        COI poi2;
        CLayer pLayer3;
        CObject hoPtr;
        int i3;
        int i4;
        CObjectCommon pOCommon;
        int cm_box;
        int v;
        COC poc2;
        COI poi3;
        CObject hoPtr2;
        int nPlayfieldHeight2;
        int v2;
        int cm_box2;
        int nLayer3;
        int dwFlags;
        CObject hoPtr3;
        int obst;
        CMask pMask;
        int dwWrapFlags2;
        int nPlayfieldHeight3;
        int dx;
        int dy;
        COI poi4;
        int x2edit;
        int nPlayfieldHeight4;
        short s2;
        int i5;
        int cm_box3 = 0;
        boolean flgColMaskEmpty4 = false;
        int x2edit2 = 0;
        CLO plo3 = null;
        int dxLayer5 = 0;
        boolean bTotalColMask2 = (this.rhFrame.leFlags & 32) != 0;
        boolean bUpdateColMask2 = (flags & 16) == 0;
        boolean bSkipLayer1 = (flags & 64) != 0;
        CRect rc = new CRect();
        boolean bLayer0Invisible = false;
        int i6 = 32;
        if (this.rhFrame.colMask == null) {
            bUpdateColMask2 = false;
        }
        rc.top = 0;
        rc.left = 0;
        rc.right = Math.max(this.rhApp.gaCxWin, this.rhFrame.leEditWinWidth);
        rc.bottom = Math.max(this.rhApp.gaCyWin, this.rhFrame.leEditWinHeight);
        int lgEdit3 = rc.right;
        int x2edit3 = lgEdit3 - 1;
        CObject hoPtr4 = null;
        int htEdit = rc.bottom - 1;
        int v3 = flags & 268;
        if (v3 != 0) {
            int nLayer4 = 0;
            while (true) {
                int cm_box4 = cm_box3;
                if (nLayer4 >= this.rhFrame.nLayers) {
                    break;
                }
                CLayer pLayer4 = this.rhFrame.layers[nLayer4];
                boolean flgColMaskEmpty5 = flgColMaskEmpty4;
                if ((pLayer4.dwOptions & 262144) != 0) {
                    f_ShowAllObjects(nLayer4, true);
                }
                if ((pLayer4.dwOptions & 131072) != 0) {
                    f_ShowAllObjects(nLayer4, false);
                }
                nLayer4++;
                cm_box3 = cm_box4;
                flgColMaskEmpty4 = flgColMaskEmpty5;
            }
            flgColMaskEmpty = flgColMaskEmpty4;
        } else {
            flgColMaskEmpty = false;
        }
        CLayer[] cLayerArr = this.rhFrame.layers;
        int length = cLayerArr.length;
        int nLayer5 = 0;
        while (true) {
            int dxLayer6 = dxLayer5;
            if (nLayer5 >= length) {
                break;
            }
            CLayer pLayer5 = cLayerArr[nLayer5];
            if (pLayer5 != null) {
                i5 = nLayer5;
                if ((pLayer5.dwOptions & 131072) != 0) {
                    int nLOs2 = pLayer5.nBkdLOs;
                    int i7 = 0;
                    while (i7 < nLOs2) {
                        int nLOs3 = nLOs2;
                        CLOList cLOList = this.rhFrame.LOList;
                        int i8 = i7;
                        int i9 = pLayer5.nFirstLOIndex;
                        plo3 = cLOList.getLOFromIndex((short) (i9 + i8));
                        CSprite[] cSpriteArr = plo3.loSpr;
                        int i10 = 0;
                        for (int length2 = cSpriteArr.length; i10 < length2; length2 = length2) {
                            int i11 = i10;
                            CSprite spr = cSpriteArr[i11];
                            if (spr != null) {
                                this.spriteGen.delSprite(spr);
                            }
                            i10 = i11 + 1;
                        }
                        Arrays.fill(plo3.loSpr, (Object) null);
                        i7 = i8 + 1;
                        nLOs2 = nLOs3;
                    }
                }
                nLayer5 = i5 + 1;
                dxLayer5 = dxLayer6;
                cLayerArr = cLayerArr;
            } else {
                i5 = nLayer5;
            }
            nLayer5 = i5 + 1;
            dxLayer5 = dxLayer6;
            cLayerArr = cLayerArr;
        }
        if ((flags & 4) != 0) {
            if ((flags & 128) != 0) {
                this.spriteGen.activeSprite(null, 1, null);
            }
            f_UpdateWindowPos(this.rhFrame.leX, this.rhFrame.leY);
            this.spriteGen.activeSprite(null, 1, null);
        }
        if (bUpdateColMask2) {
            if (this.rhFrame.colMask != null) {
                if (bTotalColMask2) {
                    s2 = 0;
                    this.rhFrame.colMask.setOrigin(0, 0);
                } else {
                    s2 = 0;
                }
                if ((flags & 32) == 0) {
                    this.rhFrame.colMask.fill(s2);
                } else {
                    this.rhFrame.colMask.fillRectangle(-32767, -32767, 32767, 32767, 0);
                }
            }
            flgColMaskEmpty2 = true;
        } else {
            flgColMaskEmpty2 = flgColMaskEmpty;
        }
        int nPlayfieldWidth2 = this.rhFrame.leWidth;
        int nLayer6 = this.rhFrame.leHeight;
        int nLayer7 = bSkipLayer1 ? 0 + 1 : 0;
        while (true) {
            boolean flgColMaskEmpty6 = flgColMaskEmpty2;
            int i12 = 3;
            if (nLayer7 >= this.rhFrame.nLayers) {
                if (bTotalColMask2) {
                    CLayer pLayer6 = this.rhFrame.layers[0];
                    int dxLayer7 = this.rhFrame.leX;
                    int dyLayer4 = this.rhFrame.leY;
                    if ((pLayer6.dwOptions & 3) != 0) {
                        if ((pLayer6.dwOptions & 1) != 0) {
                            dxLayer7 = (int) (dxLayer7 * pLayer6.xCoef);
                        }
                        if ((pLayer6.dwOptions & 2) != 0) {
                            dyLayer4 = (int) (dyLayer4 * pLayer6.yCoef);
                        }
                    }
                    int dxLayer8 = dxLayer7 + pLayer6.x;
                    int dyLayer5 = dyLayer4 + pLayer6.y;
                    if (this.rhFrame.colMask != null) {
                        this.rhFrame.colMask.setOrigin(dxLayer8, dyLayer5);
                    }
                    return;
                }
                return;
            }
            CLayer pLayer7 = this.rhFrame.layers[nLayer7];
            short s3 = 2;
            int img = x2edit2;
            pLayer7.x += pLayer7.dx;
            pLayer7.y += pLayer7.dy;
            pLayer7.dx = 0;
            pLayer7.dy = 0;
            if ((pLayer7.dwOptions & 262144) != 0) {
                pLayer7.dwOptions |= 16;
            }
            if ((pLayer7.dwOptions & 16) != 0) {
                if ((pLayer7.dwOptions & 32) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                bWrapHorz = z;
                if ((pLayer7.dwOptions & 64) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bWrapVert = z2;
                bWrap = bWrapHorz | bWrapVert;
                dxLayer = this.rhFrame.leX;
                dyLayer = this.rhFrame.leY;
                if ((pLayer7.dwOptions & 3) == 0) {
                    if ((pLayer7.dwOptions & 1) != 0) {
                        dxLayer = (int) (dxLayer * pLayer7.xCoef);
                    }
                    if ((pLayer7.dwOptions & 2) != 0) {
                        dyLayer = (int) (dyLayer * pLayer7.yCoef);
                        dxLayer = dxLayer;
                    }
                }
                dxLayer2 = dxLayer + pLayer7.x;
                dyLayer2 = dyLayer + pLayer7.y;
                if (bWrapHorz) {
                    dxLayer3 = dxLayer2 % nPlayfieldWidth2;
                } else {
                    dxLayer3 = dxLayer2;
                }
                if (bWrapVert) {
                    dyLayer3 = dyLayer2 % nLayer6;
                } else {
                    dyLayer3 = dyLayer2;
                }
                y_Ladder_Reset(nLayer7);
                nLOs = pLayer7.nBkdLOs;
                if ((pLayer7.dwOptions & 131072) != 0 && nLayer7 == 0) {
                    bLayer0Invisible = true;
                }
                if ((pLayer7.dwOptions & 131072) != 0 || nLayer7 == 0) {
                    dxLayer4 = dxLayer3;
                    if ((pLayer7.dwOptions & 4) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean bSaveBkd = z3;
                    if ((pLayer7.dwOptions & 262144) != 0) {
                        pLayer7.dwOptions &= -262145;
                    }
                    typeObj = 0;
                    nSprite = 0;
                    i = 4;
                    i2 = 0;
                    while (i2 < nLOs) {
                        nLayer2 = nLayer7;
                        dwWrapFlags = typeObj;
                        plo2 = this.rhFrame.LOList.getLOFromIndex((short) (pLayer7.nFirstLOIndex + i2));
                        s = plo2.loType;
                        bOut = true;
                        int nCurSprite = nSprite;
                        poi = null;
                        poc = null;
                        pLayer2 = pLayer7;
                        if (s < s3) {
                            rc.left = plo2.loX - dxLayer4;
                            rc.top = plo2.loY - dyLayer3;
                            hoPtr = hoPtr4;
                        } else {
                            poi2 = this.rhApp.OIList.getOIFromHandle(plo2.loOiHandle);
                            if (poi2 != null || poi2.oiOC == null) {
                                pLayer3 = pLayer2;
                                typeObj = 0;
                                nSprite = 0;
                            } else {
                                COC poc3 = poi2.oiOC;
                                poc = poc3;
                                if ((((CObjectCommon) poc).ocOEFlags & 2) != 0) {
                                    CObject cObjectFind_HeaderObject = find_HeaderObject(plo2.loHandle);
                                    hoPtr4 = cObjectFind_HeaderObject;
                                    if (cObjectFind_HeaderObject == null) {
                                        pLayer3 = pLayer2;
                                    } else {
                                        rc.left = (hoPtr4.hoX - this.rhFrame.leX) - hoPtr4.hoImgXSpot;
                                        rc.top = (hoPtr4.hoY - this.rhFrame.leY) - hoPtr4.hoImgYSpot;
                                        hoPtr = hoPtr4;
                                        poi = poi2;
                                    }
                                } else {
                                    pLayer3 = pLayer2;
                                }
                                typeObj = 0;
                                nSprite = 0;
                            }
                            if (bOut) {
                                i3 = i6;
                            } else if (plo2.loSpr[nSprite] != null) {
                                i3 = i6;
                                if (s < i3) {
                                    this.spriteGen.delSprite(plo2.loSpr[nSprite]);
                                    plo2.loSpr[nSprite] = null;
                                }
                            } else {
                                i3 = i6;
                            }
                            if (typeObj != 0) {
                                i4 = i2 - 1;
                            } else {
                                i4 = i2;
                            }
                            pLayer7 = pLayer3;
                            plo3 = plo2;
                            i6 = i3;
                            nPlayfieldWidth2 = nPlayfieldWidth2;
                            nLOs = nLOs;
                            bTotalColMask2 = bTotalColMask2;
                            lgEdit3 = lgEdit3;
                            bUpdateColMask2 = bUpdateColMask2;
                            bSkipLayer1 = bSkipLayer1;
                            nLayer7 = nLayer2;
                            i12 = 3;
                            s3 = 2;
                            i = 4;
                            i2 = i4 + 1;
                            nLayer6 = nLayer6;
                        }
                        if (!bTotalColMask2 || bWrap) {
                            nLOs = nLOs;
                            i2 = i2;
                        } else {
                            nLOs = nLOs;
                            int nLOs4 = rc.left;
                            i2 = i2;
                            int i13 = x2edit3 + 64 + 32;
                            if (nLOs4 >= i13 || rc.top >= htEdit + 16) {
                                nPlayfieldWidth2 = nPlayfieldWidth2;
                                pLayer3 = pLayer2;
                                hoPtr4 = hoPtr;
                                nSprite = 0;
                                bTotalColMask2 = bTotalColMask2;
                                lgEdit3 = lgEdit3;
                                bUpdateColMask2 = bUpdateColMask2;
                                bSkipLayer1 = bSkipLayer1;
                                nLayer2 = nLayer2;
                                nLayer6 = nLayer6;
                                plo2 = plo2;
                                s = s;
                                typeObj = 0;
                            }
                            if (bOut) {
                                i3 = i6;
                            } else if (plo2.loSpr[nSprite] != null) {
                                i3 = i6;
                                if (s < i3) {
                                    this.spriteGen.delSprite(plo2.loSpr[nSprite]);
                                    plo2.loSpr[nSprite] = null;
                                }
                            } else {
                                i3 = i6;
                            }
                            if (typeObj != 0) {
                                i4 = i2 - 1;
                            } else {
                                i4 = i2;
                            }
                            pLayer7 = pLayer3;
                            plo3 = plo2;
                            i6 = i3;
                            nPlayfieldWidth2 = nPlayfieldWidth2;
                            nLOs = nLOs;
                            bTotalColMask2 = bTotalColMask2;
                            lgEdit3 = lgEdit3;
                            bUpdateColMask2 = bUpdateColMask2;
                            bSkipLayer1 = bSkipLayer1;
                            nLayer7 = nLayer2;
                            i12 = 3;
                            s3 = 2;
                            i = 4;
                            i2 = i4 + 1;
                            nLayer6 = nLayer6;
                        }
                        if (s < 2) {
                            poi4 = this.rhApp.OIList.getOIFromHandle(plo2.loOiHandle);
                            if (poi4 != null || poi4.oiOC == null) {
                                typeObj = 0;
                                nPlayfieldWidth2 = nPlayfieldWidth2;
                                pLayer3 = pLayer2;
                                plo2 = plo2;
                                hoPtr4 = hoPtr;
                                nSprite = 0;
                                bTotalColMask2 = bTotalColMask2;
                                lgEdit3 = lgEdit3;
                                bUpdateColMask2 = bUpdateColMask2;
                                bSkipLayer1 = bSkipLayer1;
                                nLayer2 = nLayer2;
                                s = s;
                                nLayer6 = nLayer6;
                                if (bOut) {
                                    i3 = i6;
                                } else if (plo2.loSpr[nSprite] != null) {
                                    i3 = i6;
                                    if (s < i3) {
                                        this.spriteGen.delSprite(plo2.loSpr[nSprite]);
                                        plo2.loSpr[nSprite] = null;
                                    }
                                } else {
                                    i3 = i6;
                                }
                                if (typeObj != 0) {
                                    i4 = i2 - 1;
                                } else {
                                    i4 = i2;
                                }
                                pLayer7 = pLayer3;
                                plo3 = plo2;
                                i6 = i3;
                                nPlayfieldWidth2 = nPlayfieldWidth2;
                                nLOs = nLOs;
                                bTotalColMask2 = bTotalColMask2;
                                lgEdit3 = lgEdit3;
                                bUpdateColMask2 = bUpdateColMask2;
                                bSkipLayer1 = bSkipLayer1;
                                nLayer7 = nLayer2;
                                i12 = 3;
                                s3 = 2;
                                i = 4;
                                i2 = i4 + 1;
                                nLayer6 = nLayer6;
                            } else {
                                COC poc4 = poi4.oiOC;
                                int i14 = rc.left;
                                int typeObj2 = poc4.ocCx;
                                rc.right = i14 + typeObj2;
                                rc.bottom = rc.top + poc4.ocCy;
                                v = poc4.ocObstacleType;
                                cm_box = poc4.ocColMode;
                                poc2 = poc4;
                                poi3 = poi4;
                            }
                        } else {
                            int typeObj3 = rc.left;
                            rc.right = typeObj3 + hoPtr.hoImgWidth;
                            rc.bottom = rc.top + hoPtr.hoImgHeight;
                            pOCommon = (CObjectCommon) poi.oiOC;
                            int v4 = (pOCommon.ocFlags2 & 48) >> 4;
                            if ((pOCommon.ocFlags2 & 4) != 0) {
                                cm_box = 1;
                            } else {
                                cm_box = 0;
                            }
                            v = v4;
                            poc2 = poc;
                            poi3 = poi;
                        }
                        if (bWrap) {
                            switch (nSprite) {
                                case 0:
                                    hoPtr2 = hoPtr;
                                    if (bWrapHorz || (rc.left >= 0 && rc.right <= nPlayfieldWidth2)) {
                                        if (bWrapVert || (rc.top >= 0 && rc.bottom <= nLayer6)) {
                                            dwWrapFlags2 = dwWrapFlags;
                                        } else {
                                            nSprite = 2;
                                            dwWrapFlags2 = dwWrapFlags | 2;
                                        }
                                    } else if (!bWrapVert || (rc.top >= 0 && rc.bottom <= nLayer6)) {
                                        nSprite = 1;
                                        dwWrapFlags2 = dwWrapFlags | 1;
                                    } else {
                                        nSprite = 3;
                                        dwWrapFlags2 = dwWrapFlags | 7;
                                    }
                                    if ((dwWrapFlags2 & 1) != 0 && plo2.loSpr[1] != null) {
                                        this.spriteGen.delSprite(plo2.loSpr[1]);
                                        plo2.loSpr[1] = null;
                                    }
                                    nPlayfieldHeight3 = dwWrapFlags2 & 2;
                                    if (nPlayfieldHeight3 == 0 && plo2.loSpr[2] != null) {
                                        this.spriteGen.delSprite(plo2.loSpr[2]);
                                        plo2.loSpr[2] = null;
                                    }
                                    if ((dwWrapFlags2 & 4) == 0 && plo2.loSpr[i12] != null) {
                                        this.spriteGen.delSprite(plo2.loSpr[i12]);
                                        plo2.loSpr[i12] = null;
                                    }
                                    dwWrapFlags = dwWrapFlags2;
                                    break;
                                case 1:
                                    hoPtr2 = hoPtr;
                                    if (rc.left < 0) {
                                        int dx2 = nPlayfieldWidth2;
                                        rc.left += dx2;
                                        rc.right += dx2;
                                    } else if (rc.right > nPlayfieldWidth2) {
                                        int dx3 = nPlayfieldWidth2;
                                        rc.left -= dx3;
                                        rc.right -= dx3;
                                    }
                                    dx = dwWrapFlags & (-2);
                                    nSprite = 0;
                                    if ((dx & 2) != 0) {
                                        nSprite = 2;
                                        nLayer6 = nLayer6;
                                        dwWrapFlags = dx;
                                    } else {
                                        nLayer6 = nLayer6;
                                        dwWrapFlags = dx;
                                    }
                                    break;
                                case 2:
                                    hoPtr2 = hoPtr;
                                    if (rc.top < 0) {
                                        int dy2 = nLayer6;
                                        rc.top += dy2;
                                        rc.bottom += dy2;
                                    } else if (rc.bottom > nLayer6) {
                                        int dy3 = nLayer6;
                                        rc.top -= dy3;
                                        rc.bottom -= dy3;
                                    }
                                    dy = dwWrapFlags & (-3);
                                    nSprite = 0;
                                    if ((dy & 1) != 0) {
                                        nSprite = 1;
                                        nLayer6 = nLayer6;
                                        dwWrapFlags = dy;
                                    } else {
                                        nLayer6 = nLayer6;
                                        dwWrapFlags = dy;
                                    }
                                    break;
                                case 3:
                                    if (rc.left < 0) {
                                        int dx4 = nPlayfieldWidth2;
                                        hoPtr2 = hoPtr;
                                        rc.left += dx4;
                                        rc.right += dx4;
                                    } else {
                                        hoPtr2 = hoPtr;
                                        if (rc.right > nPlayfieldWidth2) {
                                            int dx5 = nPlayfieldWidth2;
                                            rc.left -= dx5;
                                            rc.right -= dx5;
                                        }
                                    }
                                    if (rc.top < 0) {
                                        int dy4 = nLayer6;
                                        rc.top += dy4;
                                        rc.bottom += dy4;
                                    } else if (rc.bottom > nLayer6) {
                                        int dy5 = nLayer6;
                                        rc.top -= dy5;
                                        rc.bottom -= dy5;
                                    }
                                    nSprite = 2;
                                    nLayer6 = nLayer6;
                                    dwWrapFlags &= -5;
                                    break;
                                default:
                                    nLayer6 = nLayer6;
                                    hoPtr2 = hoPtr;
                                    break;
                            }
                        } else {
                            nLayer6 = nLayer6;
                            hoPtr2 = hoPtr;
                        }
                        nPlayfieldHeight2 = i12;
                        if (v == nPlayfieldHeight2) {
                            int i15 = rc.left;
                            int i16 = rc.top;
                            int v5 = v;
                            int v6 = rc.right;
                            int v7 = rc.bottom;
                            pLayer3 = pLayer2;
                            v2 = v5;
                            plo2 = plo2;
                            nLayer2 = nLayer2;
                            y_Ladder_Add(nLayer2, i15, i16, v6, v7);
                            cm_box2 = 1;
                        } else {
                            pLayer3 = pLayer2;
                            int cm_box5 = cm_box;
                            nLayer2 = nLayer2;
                            plo2 = plo2;
                            v2 = v;
                            cm_box2 = cm_box5;
                        }
                        if (nLayer2 == 0 || !bUpdateColMask2 || v2 == i) {
                            nLayer2 = nLayer2;
                        } else if (bTotalColMask2 != 0 || (rc.right >= -96 && rc.bottom >= -16)) {
                            if (bTotalColMask2 != 0) {
                                rc.left += dxLayer4;
                                rc.top += dyLayer3;
                                rc.right += dxLayer4;
                                rc.bottom += dyLayer3;
                            }
                            if (v2 == 1) {
                                flgColMaskEmpty6 = false;
                                obst = 3;
                            } else {
                                obst = 0;
                            }
                            CMask pMask2 = null;
                            if (!flgColMaskEmpty6) {
                                if (cm_box2 == 0) {
                                    if (0 == 0) {
                                        if (s < 2) {
                                            int img2 = ((COCBackground) poc2).ocImage;
                                            CImage image = this.rhApp.imageBank.getImageFromHandle(img2);
                                            pMask2 = image != null ? image.getMask(0, 0, 1.0d, 1.0d) : null;
                                            img = img2;
                                        } else {
                                            pMask2 = hoPtr2.getCollisionMask(0);
                                        }
                                    }
                                    if (this.rhFrame.colMask == null) {
                                        pMask = pMask2;
                                    } else if (pMask2 == null) {
                                        this.rhFrame.colMask.fillRectangle(rc.left, rc.top, rc.right - 1, rc.bottom - 1, obst);
                                        pMask = pMask2;
                                    } else {
                                        pMask = pMask2;
                                        this.rhFrame.colMask.orMask(pMask, rc.left, rc.top, 3, obst);
                                    }
                                    pMask2 = pMask;
                                } else if (this.rhFrame.colMask != null) {
                                    CColMask cColMask = this.rhFrame.colMask;
                                    int i17 = rc.left;
                                    int i18 = rc.top;
                                    int nLayer8 = rc.right;
                                    cColMask.fillRectangle(i17, i18, nLayer8 - 1, rc.bottom - 1, obst);
                                }
                            }
                            if (v2 == 2) {
                                if (cm_box2 == 0) {
                                    flgColMaskEmpty6 = false;
                                    if (pMask2 == null) {
                                        if (s < 2) {
                                            int img3 = ((COCBackground) poc2).ocImage;
                                            CImage image2 = this.rhApp.imageBank.getImageFromHandle(img3);
                                            if (image2 != null) {
                                                pMask2 = image2.getMask(0, 0, 1.0d, 1.0d);
                                            }
                                            img = img3;
                                        } else {
                                            pMask2 = hoPtr2.getCollisionMask(0);
                                        }
                                    }
                                    if (this.rhFrame.colMask != null) {
                                        if (pMask2 == null) {
                                            this.rhFrame.colMask.fillRectangle(rc.left, rc.top, rc.right - 1, Math.min(rc.top + CColMask.HEIGHT_PLATFORM, rc.bottom) - 1, 2);
                                        } else {
                                            this.rhFrame.colMask.orPlatformMask(pMask2, rc.left, rc.top);
                                        }
                                    }
                                } else if (this.rhFrame.colMask != null) {
                                    CColMask cColMask2 = this.rhFrame.colMask;
                                    int i19 = rc.left;
                                    int i20 = rc.top;
                                    flgColMaskEmpty6 = false;
                                    cColMask2.fillRectangle(i19, i20, rc.right - 1, Math.min(rc.top + CColMask.HEIGHT_PLATFORM, rc.bottom) - 1, 2);
                                } else {
                                    flgColMaskEmpty6 = false;
                                }
                            }
                            if (bTotalColMask2) {
                                rc.left -= dxLayer4;
                                rc.top -= dyLayer3;
                                rc.right -= dxLayer4;
                                rc.bottom -= dyLayer3;
                            }
                        } else {
                            nLayer2 = nLayer2;
                        }
                        nLayer3 = rc.left;
                        if (nLayer3 <= x2edit3 || rc.top > htEdit || rc.right < 0 || rc.bottom < 0) {
                            typeObj = dwWrapFlags;
                            hoPtr4 = hoPtr2;
                        } else {
                            bOut = false;
                            if (nLayer2 > 0 || !bLayer0Invisible) {
                                int dwFlags2 = bSaveBkd ? 4718600 : 4718600 | 512;
                                switch (v2) {
                                    case 1:
                                        dwFlags = dwFlags2 | 65537;
                                        break;
                                    case 2:
                                        dwFlags = dwFlags2 | 131073;
                                        break;
                                    default:
                                        dwFlags = dwFlags2;
                                        break;
                                }
                                if (plo2.loSpr[nSprite] != null) {
                                    hoPtr3 = hoPtr2;
                                    switch (s) {
                                        case 0:
                                            CRect rcSpr = plo2.loSpr[nSprite].getSpriteRect();
                                            if (rc.left != rcSpr.left || rc.top != rcSpr.top || rc.right != rcSpr.right || rc.bottom != rcSpr.bottom) {
                                                this.spriteGen.modifOwnerDrawSprite(plo2.loSpr[nSprite], rc.left, rc.top, rc.right, rc.bottom);
                                            }
                                            break;
                                        case 1:
                                            this.spriteGen.modifSprite(plo2.loSpr[nSprite], rc.left, rc.top, ((COCBackground) poc2).ocImage);
                                            break;
                                        default:
                                            if (hoPtr3 != null) {
                                                this.spriteGen.modifOwnerDrawSprite(plo2.loSpr[nSprite], rc.left, rc.top, rc.right, rc.bottom);
                                            }
                                            break;
                                    }
                                } else {
                                    switch (s) {
                                        case 0:
                                            hoPtr3 = hoPtr2;
                                            int dwFlags3 = dwFlags;
                                            int shader = (poi3.oiInkEffect & GLRenderer.BOP_MASK) == 13 ? poc2.checkOrCreateEffectIfNeeded(this.rhApp, poi3) : -1;
                                            plo2.loSpr[nSprite] = this.spriteGen.addOwnerDrawSprite(rc.left, rc.top, rc.right, rc.bottom, plo2.loLayer, (i2 * 4) + nCurSprite, 0, dwFlags3 | 256, null, poc2);
                                            this.spriteGen.modifSpriteEffect(plo2.loSpr[nSprite], poi3.oiInkEffect, poi3.oiInkEffectParam, shader);
                                            break;
                                        case 1:
                                            int shader2 = (poi3.oiInkEffect & GLRenderer.BOP_MASK) == 13 ? poc2.checkOrCreateEffectIfNeeded(this.rhApp, poi3) : -1;
                                            hoPtr3 = hoPtr2;
                                            plo2.loSpr[nSprite] = this.spriteGen.addSprite(rc.left, rc.top, ((COCBackground) poc2).ocImage, plo2.loLayer, (i2 * 4) + nCurSprite, 0, dwFlags, hoPtr3);
                                            this.spriteGen.modifSpriteEffect(plo2.loSpr[nSprite], poi3.oiInkEffect, poi3.oiInkEffectParam, shader2);
                                            break;
                                        default:
                                            hoPtr3 = hoPtr2;
                                            int dwFlags4 = dwFlags;
                                            if (hoPtr3 != null) {
                                                CSprite[] cSpriteArr2 = plo2.loSpr;
                                                CSprite cSpriteAddOwnerDrawSprite = this.spriteGen.addOwnerDrawSprite(rc.left, rc.top, rc.right, rc.bottom, plo2.loLayer, (i2 * 4) + nCurSprite, 0, dwFlags4 | 256, hoPtr3, hoPtr3);
                                                hoPtr3 = hoPtr3;
                                                cSpriteArr2[nSprite] = cSpriteAddOwnerDrawSprite;
                                            }
                                            break;
                                    }
                                }
                            } else {
                                hoPtr3 = hoPtr2;
                            }
                            typeObj = dwWrapFlags;
                            hoPtr4 = hoPtr3;
                        }
                        if (bOut) {
                            i3 = i6;
                        } else if (plo2.loSpr[nSprite] != null) {
                            i3 = i6;
                            if (s < i3) {
                                this.spriteGen.delSprite(plo2.loSpr[nSprite]);
                                plo2.loSpr[nSprite] = null;
                            }
                        } else {
                            i3 = i6;
                        }
                        if (typeObj != 0) {
                            i4 = i2 - 1;
                        } else {
                            i4 = i2;
                        }
                        pLayer7 = pLayer3;
                        plo3 = plo2;
                        i6 = i3;
                        nPlayfieldWidth2 = nPlayfieldWidth2;
                        nLOs = nLOs;
                        bTotalColMask2 = bTotalColMask2;
                        lgEdit3 = lgEdit3;
                        bUpdateColMask2 = bUpdateColMask2;
                        bSkipLayer1 = bSkipLayer1;
                        nLayer7 = nLayer2;
                        i12 = 3;
                        s3 = 2;
                        i = 4;
                        i2 = i4 + 1;
                        nLayer6 = nLayer6;
                    }
                    nPlayfieldHeight = nLayer6;
                    nLayer = nLayer7;
                    nPlayfieldWidth = nPlayfieldWidth2;
                    bTotalColMask = bTotalColMask2;
                    lgEdit = lgEdit3;
                    bUpdateColMask = bUpdateColMask2;
                    bSkipLayer0 = bSkipLayer1;
                    lgEdit2 = i6;
                    pLayer = pLayer7;
                    plo = plo3;
                    flgColMaskEmpty3 = flgColMaskEmpty6;
                } else {
                    nPlayfieldHeight = nLayer6;
                    nLayer = nLayer7;
                    nPlayfieldWidth = nPlayfieldWidth2;
                    dxLayer4 = dxLayer3;
                    bTotalColMask = bTotalColMask2;
                    lgEdit = lgEdit3;
                    bUpdateColMask = bUpdateColMask2;
                    bSkipLayer0 = bSkipLayer1;
                    lgEdit2 = i6;
                    pLayer = pLayer7;
                    flgColMaskEmpty3 = flgColMaskEmpty6;
                    plo = plo3;
                }
                if (pLayer.pBkd2 != null) {
                    x2edit = x2edit3;
                    int nLayer9 = nLayer;
                    displayBkd2Layer(pLayer, nLayer9, flags, x2edit, htEdit, flgColMaskEmpty3);
                    nPlayfieldHeight4 = nLayer9;
                } else {
                    x2edit = x2edit3;
                    nPlayfieldHeight4 = nLayer;
                }
                if ((pLayer.dwOptions & 131072) != 0) {
                    pLayer.dwOptions &= -131089;
                }
                flgColMaskEmpty2 = flgColMaskEmpty3;
                plo3 = plo;
            } else if (nLayer7 == 0 && bUpdateColMask2) {
                bLayer0Invisible = true;
                if ((pLayer7.dwOptions & 32) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                bWrapHorz = z;
                if ((pLayer7.dwOptions & 64) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bWrapVert = z2;
                bWrap = bWrapHorz | bWrapVert;
                dxLayer = this.rhFrame.leX;
                dyLayer = this.rhFrame.leY;
                if ((pLayer7.dwOptions & 3) == 0) {
                    if ((pLayer7.dwOptions & 1) != 0) {
                        dxLayer = (int) (dxLayer * pLayer7.xCoef);
                    }
                    if ((pLayer7.dwOptions & 2) != 0) {
                        dyLayer = (int) (dyLayer * pLayer7.yCoef);
                        dxLayer = dxLayer;
                    }
                }
                dxLayer2 = dxLayer + pLayer7.x;
                dyLayer2 = dyLayer + pLayer7.y;
                if (bWrapHorz) {
                    dxLayer3 = dxLayer2 % nPlayfieldWidth2;
                } else {
                    dxLayer3 = dxLayer2;
                }
                if (bWrapVert) {
                    dyLayer3 = dyLayer2 % nLayer6;
                } else {
                    dyLayer3 = dyLayer2;
                }
                y_Ladder_Reset(nLayer7);
                nLOs = pLayer7.nBkdLOs;
                if ((pLayer7.dwOptions & 131072) != 0) {
                    bLayer0Invisible = true;
                }
                if ((pLayer7.dwOptions & 131072) != 0) {
                    dxLayer4 = dxLayer3;
                    if ((pLayer7.dwOptions & 4) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean bSaveBkd2 = z3;
                    if ((pLayer7.dwOptions & 262144) != 0) {
                        pLayer7.dwOptions &= -262145;
                    }
                    typeObj = 0;
                    nSprite = 0;
                    i = 4;
                    i2 = 0;
                    while (i2 < nLOs) {
                        nLayer2 = nLayer7;
                        dwWrapFlags = typeObj;
                        plo2 = this.rhFrame.LOList.getLOFromIndex((short) (pLayer7.nFirstLOIndex + i2));
                        s = plo2.loType;
                        bOut = true;
                        int nCurSprite2 = nSprite;
                        poi = null;
                        poc = null;
                        pLayer2 = pLayer7;
                        if (s < s3) {
                            rc.left = plo2.loX - dxLayer4;
                            rc.top = plo2.loY - dyLayer3;
                            hoPtr = hoPtr4;
                        } else {
                            poi2 = this.rhApp.OIList.getOIFromHandle(plo2.loOiHandle);
                            if (poi2 != null) {
                                pLayer3 = pLayer2;
                            } else {
                                pLayer3 = pLayer2;
                            }
                            typeObj = 0;
                            nSprite = 0;
                            if (bOut) {
                                i3 = i6;
                            } else if (plo2.loSpr[nSprite] != null) {
                                i3 = i6;
                                if (s < i3) {
                                    this.spriteGen.delSprite(plo2.loSpr[nSprite]);
                                    plo2.loSpr[nSprite] = null;
                                }
                            } else {
                                i3 = i6;
                            }
                            if (typeObj != 0) {
                                i4 = i2 - 1;
                            } else {
                                i4 = i2;
                            }
                            pLayer7 = pLayer3;
                            plo3 = plo2;
                            i6 = i3;
                            nPlayfieldWidth2 = nPlayfieldWidth2;
                            nLOs = nLOs;
                            bTotalColMask2 = bTotalColMask2;
                            lgEdit3 = lgEdit3;
                            bUpdateColMask2 = bUpdateColMask2;
                            bSkipLayer1 = bSkipLayer1;
                            nLayer7 = nLayer2;
                            i12 = 3;
                            s3 = 2;
                            i = 4;
                            i2 = i4 + 1;
                            nLayer6 = nLayer6;
                        }
                        if (bTotalColMask2) {
                            nLOs = nLOs;
                            i2 = i2;
                            if (s < 2) {
                                poi4 = this.rhApp.OIList.getOIFromHandle(plo2.loOiHandle);
                                if (poi4 != null) {
                                }
                                typeObj = 0;
                                nPlayfieldWidth2 = nPlayfieldWidth2;
                                pLayer3 = pLayer2;
                                plo2 = plo2;
                                hoPtr4 = hoPtr;
                                nSprite = 0;
                                bTotalColMask2 = bTotalColMask2;
                                lgEdit3 = lgEdit3;
                                bUpdateColMask2 = bUpdateColMask2;
                                bSkipLayer1 = bSkipLayer1;
                                nLayer2 = nLayer2;
                                s = s;
                                nLayer6 = nLayer6;
                            } else {
                                int typeObj4 = rc.left;
                                rc.right = typeObj4 + hoPtr.hoImgWidth;
                                rc.bottom = rc.top + hoPtr.hoImgHeight;
                                pOCommon = (CObjectCommon) poi.oiOC;
                                int v8 = (pOCommon.ocFlags2 & 48) >> 4;
                                if ((pOCommon.ocFlags2 & 4) != 0) {
                                    cm_box = 1;
                                } else {
                                    cm_box = 0;
                                }
                                v = v8;
                                poc2 = poc;
                                poi3 = poi;
                            }
                            if (bWrap) {
                                switch (nSprite) {
                                    case 0:
                                        hoPtr2 = hoPtr;
                                        if (bWrapHorz) {
                                            if (bWrapVert) {
                                                dwWrapFlags2 = dwWrapFlags;
                                            } else {
                                                dwWrapFlags2 = dwWrapFlags;
                                            }
                                        } else if (bWrapVert) {
                                            dwWrapFlags2 = dwWrapFlags;
                                        } else {
                                            dwWrapFlags2 = dwWrapFlags;
                                        }
                                        if ((dwWrapFlags2 & 1) != 0) {
                                        }
                                        nPlayfieldHeight3 = dwWrapFlags2 & 2;
                                        if (nPlayfieldHeight3 == 0) {
                                            this.spriteGen.delSprite(plo2.loSpr[2]);
                                            plo2.loSpr[2] = null;
                                        }
                                        if ((dwWrapFlags2 & 4) == 0) {
                                            this.spriteGen.delSprite(plo2.loSpr[i12]);
                                            plo2.loSpr[i12] = null;
                                        }
                                        dwWrapFlags = dwWrapFlags2;
                                        break;
                                    case 1:
                                        hoPtr2 = hoPtr;
                                        if (rc.left < 0) {
                                            int dx6 = nPlayfieldWidth2;
                                            rc.left += dx6;
                                            rc.right += dx6;
                                        } else if (rc.right > nPlayfieldWidth2) {
                                            int dx7 = nPlayfieldWidth2;
                                            rc.left -= dx7;
                                            rc.right -= dx7;
                                        }
                                        dx = dwWrapFlags & (-2);
                                        nSprite = 0;
                                        if ((dx & 2) != 0) {
                                            nSprite = 2;
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dx;
                                        } else {
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dx;
                                        }
                                        break;
                                    case 2:
                                        hoPtr2 = hoPtr;
                                        if (rc.top < 0) {
                                            int dy6 = nLayer6;
                                            rc.top += dy6;
                                            rc.bottom += dy6;
                                        } else if (rc.bottom > nLayer6) {
                                            int dy7 = nLayer6;
                                            rc.top -= dy7;
                                            rc.bottom -= dy7;
                                        }
                                        dy = dwWrapFlags & (-3);
                                        nSprite = 0;
                                        if ((dy & 1) != 0) {
                                            nSprite = 1;
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dy;
                                        } else {
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dy;
                                        }
                                        break;
                                    case 3:
                                        if (rc.left < 0) {
                                            int dx8 = nPlayfieldWidth2;
                                            hoPtr2 = hoPtr;
                                            rc.left += dx8;
                                            rc.right += dx8;
                                        } else {
                                            hoPtr2 = hoPtr;
                                            if (rc.right > nPlayfieldWidth2) {
                                                int dx9 = nPlayfieldWidth2;
                                                rc.left -= dx9;
                                                rc.right -= dx9;
                                            }
                                        }
                                        if (rc.top < 0) {
                                            int dy8 = nLayer6;
                                            rc.top += dy8;
                                            rc.bottom += dy8;
                                        } else if (rc.bottom > nLayer6) {
                                            int dy9 = nLayer6;
                                            rc.top -= dy9;
                                            rc.bottom -= dy9;
                                        }
                                        nSprite = 2;
                                        nLayer6 = nLayer6;
                                        dwWrapFlags &= -5;
                                        break;
                                    default:
                                        nLayer6 = nLayer6;
                                        hoPtr2 = hoPtr;
                                        break;
                                }
                            } else {
                                nLayer6 = nLayer6;
                                hoPtr2 = hoPtr;
                            }
                            nPlayfieldHeight2 = i12;
                            if (v == nPlayfieldHeight2) {
                                int i110 = rc.left;
                                int i111 = rc.top;
                                int v9 = v;
                                int v10 = rc.right;
                                int v11 = rc.bottom;
                                pLayer3 = pLayer2;
                                v2 = v9;
                                plo2 = plo2;
                                nLayer2 = nLayer2;
                                y_Ladder_Add(nLayer2, i110, i111, v10, v11);
                                cm_box2 = 1;
                            } else {
                                pLayer3 = pLayer2;
                                int cm_box6 = cm_box;
                                nLayer2 = nLayer2;
                                plo2 = plo2;
                                v2 = v;
                                cm_box2 = cm_box6;
                            }
                            if (nLayer2 == 0) {
                                nLayer2 = nLayer2;
                            } else {
                                nLayer2 = nLayer2;
                            }
                            nLayer3 = rc.left;
                            if (nLayer3 <= x2edit3) {
                                typeObj = dwWrapFlags;
                                hoPtr4 = hoPtr2;
                            } else {
                                typeObj = dwWrapFlags;
                                hoPtr4 = hoPtr2;
                            }
                        } else {
                            nLOs = nLOs;
                            i2 = i2;
                            if (s < 2) {
                                poi4 = this.rhApp.OIList.getOIFromHandle(plo2.loOiHandle);
                                if (poi4 != null) {
                                }
                                typeObj = 0;
                                nPlayfieldWidth2 = nPlayfieldWidth2;
                                pLayer3 = pLayer2;
                                plo2 = plo2;
                                hoPtr4 = hoPtr;
                                nSprite = 0;
                                bTotalColMask2 = bTotalColMask2;
                                lgEdit3 = lgEdit3;
                                bUpdateColMask2 = bUpdateColMask2;
                                bSkipLayer1 = bSkipLayer1;
                                nLayer2 = nLayer2;
                                s = s;
                                nLayer6 = nLayer6;
                            } else {
                                int typeObj5 = rc.left;
                                rc.right = typeObj5 + hoPtr.hoImgWidth;
                                rc.bottom = rc.top + hoPtr.hoImgHeight;
                                pOCommon = (CObjectCommon) poi.oiOC;
                                int v12 = (pOCommon.ocFlags2 & 48) >> 4;
                                if ((pOCommon.ocFlags2 & 4) != 0) {
                                    cm_box = 1;
                                } else {
                                    cm_box = 0;
                                }
                                v = v12;
                                poc2 = poc;
                                poi3 = poi;
                            }
                            if (bWrap) {
                                switch (nSprite) {
                                    case 0:
                                        hoPtr2 = hoPtr;
                                        if (bWrapHorz) {
                                            if (bWrapVert) {
                                                dwWrapFlags2 = dwWrapFlags;
                                            } else {
                                                dwWrapFlags2 = dwWrapFlags;
                                            }
                                        } else if (bWrapVert) {
                                            dwWrapFlags2 = dwWrapFlags;
                                        } else {
                                            dwWrapFlags2 = dwWrapFlags;
                                        }
                                        if ((dwWrapFlags2 & 1) != 0) {
                                        }
                                        nPlayfieldHeight3 = dwWrapFlags2 & 2;
                                        if (nPlayfieldHeight3 == 0) {
                                            this.spriteGen.delSprite(plo2.loSpr[2]);
                                            plo2.loSpr[2] = null;
                                        }
                                        if ((dwWrapFlags2 & 4) == 0) {
                                            this.spriteGen.delSprite(plo2.loSpr[i12]);
                                            plo2.loSpr[i12] = null;
                                        }
                                        dwWrapFlags = dwWrapFlags2;
                                        break;
                                    case 1:
                                        hoPtr2 = hoPtr;
                                        if (rc.left < 0) {
                                            int dx10 = nPlayfieldWidth2;
                                            rc.left += dx10;
                                            rc.right += dx10;
                                        } else if (rc.right > nPlayfieldWidth2) {
                                            int dx11 = nPlayfieldWidth2;
                                            rc.left -= dx11;
                                            rc.right -= dx11;
                                        }
                                        dx = dwWrapFlags & (-2);
                                        nSprite = 0;
                                        if ((dx & 2) != 0) {
                                            nSprite = 2;
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dx;
                                        } else {
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dx;
                                        }
                                        break;
                                    case 2:
                                        hoPtr2 = hoPtr;
                                        if (rc.top < 0) {
                                            int dy10 = nLayer6;
                                            rc.top += dy10;
                                            rc.bottom += dy10;
                                        } else if (rc.bottom > nLayer6) {
                                            int dy11 = nLayer6;
                                            rc.top -= dy11;
                                            rc.bottom -= dy11;
                                        }
                                        dy = dwWrapFlags & (-3);
                                        nSprite = 0;
                                        if ((dy & 1) != 0) {
                                            nSprite = 1;
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dy;
                                        } else {
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dy;
                                        }
                                        break;
                                    case 3:
                                        if (rc.left < 0) {
                                            int dx12 = nPlayfieldWidth2;
                                            hoPtr2 = hoPtr;
                                            rc.left += dx12;
                                            rc.right += dx12;
                                        } else {
                                            hoPtr2 = hoPtr;
                                            if (rc.right > nPlayfieldWidth2) {
                                                int dx13 = nPlayfieldWidth2;
                                                rc.left -= dx13;
                                                rc.right -= dx13;
                                            }
                                        }
                                        if (rc.top < 0) {
                                            int dy12 = nLayer6;
                                            rc.top += dy12;
                                            rc.bottom += dy12;
                                        } else if (rc.bottom > nLayer6) {
                                            int dy13 = nLayer6;
                                            rc.top -= dy13;
                                            rc.bottom -= dy13;
                                        }
                                        nSprite = 2;
                                        nLayer6 = nLayer6;
                                        dwWrapFlags &= -5;
                                        break;
                                    default:
                                        nLayer6 = nLayer6;
                                        hoPtr2 = hoPtr;
                                        break;
                                }
                            } else {
                                nLayer6 = nLayer6;
                                hoPtr2 = hoPtr;
                            }
                            nPlayfieldHeight2 = i12;
                            if (v == nPlayfieldHeight2) {
                                int i112 = rc.left;
                                int i113 = rc.top;
                                int v13 = v;
                                int v14 = rc.right;
                                int v15 = rc.bottom;
                                pLayer3 = pLayer2;
                                v2 = v13;
                                plo2 = plo2;
                                nLayer2 = nLayer2;
                                y_Ladder_Add(nLayer2, i112, i113, v14, v15);
                                cm_box2 = 1;
                            } else {
                                pLayer3 = pLayer2;
                                int cm_box7 = cm_box;
                                nLayer2 = nLayer2;
                                plo2 = plo2;
                                v2 = v;
                                cm_box2 = cm_box7;
                            }
                            if (nLayer2 == 0) {
                                nLayer2 = nLayer2;
                            } else {
                                nLayer2 = nLayer2;
                            }
                            nLayer3 = rc.left;
                            if (nLayer3 <= x2edit3) {
                                typeObj = dwWrapFlags;
                                hoPtr4 = hoPtr2;
                            } else {
                                typeObj = dwWrapFlags;
                                hoPtr4 = hoPtr2;
                            }
                        }
                        if (bOut) {
                            i3 = i6;
                        } else if (plo2.loSpr[nSprite] != null) {
                            i3 = i6;
                            if (s < i3) {
                                this.spriteGen.delSprite(plo2.loSpr[nSprite]);
                                plo2.loSpr[nSprite] = null;
                            }
                        } else {
                            i3 = i6;
                        }
                        if (typeObj != 0) {
                            i4 = i2 - 1;
                        } else {
                            i4 = i2;
                        }
                        pLayer7 = pLayer3;
                        plo3 = plo2;
                        i6 = i3;
                        nPlayfieldWidth2 = nPlayfieldWidth2;
                        nLOs = nLOs;
                        bTotalColMask2 = bTotalColMask2;
                        lgEdit3 = lgEdit3;
                        bUpdateColMask2 = bUpdateColMask2;
                        bSkipLayer1 = bSkipLayer1;
                        nLayer7 = nLayer2;
                        i12 = 3;
                        s3 = 2;
                        i = 4;
                        i2 = i4 + 1;
                        nLayer6 = nLayer6;
                    }
                    nPlayfieldHeight = nLayer6;
                    nLayer = nLayer7;
                    nPlayfieldWidth = nPlayfieldWidth2;
                    bTotalColMask = bTotalColMask2;
                    lgEdit = lgEdit3;
                    bUpdateColMask = bUpdateColMask2;
                    bSkipLayer0 = bSkipLayer1;
                    lgEdit2 = i6;
                    pLayer = pLayer7;
                    plo = plo3;
                    flgColMaskEmpty3 = flgColMaskEmpty6;
                } else {
                    dxLayer4 = dxLayer3;
                    if ((pLayer7.dwOptions & 4) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean bSaveBkd3 = z3;
                    if ((pLayer7.dwOptions & 262144) != 0) {
                        pLayer7.dwOptions &= -262145;
                    }
                    typeObj = 0;
                    nSprite = 0;
                    i = 4;
                    i2 = 0;
                    while (i2 < nLOs) {
                        nLayer2 = nLayer7;
                        dwWrapFlags = typeObj;
                        plo2 = this.rhFrame.LOList.getLOFromIndex((short) (pLayer7.nFirstLOIndex + i2));
                        s = plo2.loType;
                        bOut = true;
                        int nCurSprite3 = nSprite;
                        poi = null;
                        poc = null;
                        pLayer2 = pLayer7;
                        if (s < s3) {
                            rc.left = plo2.loX - dxLayer4;
                            rc.top = plo2.loY - dyLayer3;
                            hoPtr = hoPtr4;
                        } else {
                            poi2 = this.rhApp.OIList.getOIFromHandle(plo2.loOiHandle);
                            if (poi2 != null) {
                                pLayer3 = pLayer2;
                            } else {
                                pLayer3 = pLayer2;
                            }
                            typeObj = 0;
                            nSprite = 0;
                            if (bOut) {
                                i3 = i6;
                            } else if (plo2.loSpr[nSprite] != null) {
                                i3 = i6;
                                if (s < i3) {
                                    this.spriteGen.delSprite(plo2.loSpr[nSprite]);
                                    plo2.loSpr[nSprite] = null;
                                }
                            } else {
                                i3 = i6;
                            }
                            if (typeObj != 0) {
                                i4 = i2 - 1;
                            } else {
                                i4 = i2;
                            }
                            pLayer7 = pLayer3;
                            plo3 = plo2;
                            i6 = i3;
                            nPlayfieldWidth2 = nPlayfieldWidth2;
                            nLOs = nLOs;
                            bTotalColMask2 = bTotalColMask2;
                            lgEdit3 = lgEdit3;
                            bUpdateColMask2 = bUpdateColMask2;
                            bSkipLayer1 = bSkipLayer1;
                            nLayer7 = nLayer2;
                            i12 = 3;
                            s3 = 2;
                            i = 4;
                            i2 = i4 + 1;
                            nLayer6 = nLayer6;
                        }
                        if (bTotalColMask2) {
                            nLOs = nLOs;
                            i2 = i2;
                            if (s < 2) {
                                poi4 = this.rhApp.OIList.getOIFromHandle(plo2.loOiHandle);
                                if (poi4 != null) {
                                }
                                typeObj = 0;
                                nPlayfieldWidth2 = nPlayfieldWidth2;
                                pLayer3 = pLayer2;
                                plo2 = plo2;
                                hoPtr4 = hoPtr;
                                nSprite = 0;
                                bTotalColMask2 = bTotalColMask2;
                                lgEdit3 = lgEdit3;
                                bUpdateColMask2 = bUpdateColMask2;
                                bSkipLayer1 = bSkipLayer1;
                                nLayer2 = nLayer2;
                                s = s;
                                nLayer6 = nLayer6;
                            } else {
                                int typeObj6 = rc.left;
                                rc.right = typeObj6 + hoPtr.hoImgWidth;
                                rc.bottom = rc.top + hoPtr.hoImgHeight;
                                pOCommon = (CObjectCommon) poi.oiOC;
                                int v16 = (pOCommon.ocFlags2 & 48) >> 4;
                                if ((pOCommon.ocFlags2 & 4) != 0) {
                                    cm_box = 1;
                                } else {
                                    cm_box = 0;
                                }
                                v = v16;
                                poc2 = poc;
                                poi3 = poi;
                            }
                            if (bWrap) {
                                switch (nSprite) {
                                    case 0:
                                        hoPtr2 = hoPtr;
                                        if (bWrapHorz) {
                                            if (bWrapVert) {
                                                dwWrapFlags2 = dwWrapFlags;
                                            } else {
                                                dwWrapFlags2 = dwWrapFlags;
                                            }
                                        } else if (bWrapVert) {
                                            dwWrapFlags2 = dwWrapFlags;
                                        } else {
                                            dwWrapFlags2 = dwWrapFlags;
                                        }
                                        if ((dwWrapFlags2 & 1) != 0) {
                                        }
                                        nPlayfieldHeight3 = dwWrapFlags2 & 2;
                                        if (nPlayfieldHeight3 == 0) {
                                            this.spriteGen.delSprite(plo2.loSpr[2]);
                                            plo2.loSpr[2] = null;
                                        }
                                        if ((dwWrapFlags2 & 4) == 0) {
                                            this.spriteGen.delSprite(plo2.loSpr[i12]);
                                            plo2.loSpr[i12] = null;
                                        }
                                        dwWrapFlags = dwWrapFlags2;
                                        break;
                                    case 1:
                                        hoPtr2 = hoPtr;
                                        if (rc.left < 0) {
                                            int dx14 = nPlayfieldWidth2;
                                            rc.left += dx14;
                                            rc.right += dx14;
                                        } else if (rc.right > nPlayfieldWidth2) {
                                            int dx15 = nPlayfieldWidth2;
                                            rc.left -= dx15;
                                            rc.right -= dx15;
                                        }
                                        dx = dwWrapFlags & (-2);
                                        nSprite = 0;
                                        if ((dx & 2) != 0) {
                                            nSprite = 2;
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dx;
                                        } else {
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dx;
                                        }
                                        break;
                                    case 2:
                                        hoPtr2 = hoPtr;
                                        if (rc.top < 0) {
                                            int dy14 = nLayer6;
                                            rc.top += dy14;
                                            rc.bottom += dy14;
                                        } else if (rc.bottom > nLayer6) {
                                            int dy15 = nLayer6;
                                            rc.top -= dy15;
                                            rc.bottom -= dy15;
                                        }
                                        dy = dwWrapFlags & (-3);
                                        nSprite = 0;
                                        if ((dy & 1) != 0) {
                                            nSprite = 1;
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dy;
                                        } else {
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dy;
                                        }
                                        break;
                                    case 3:
                                        if (rc.left < 0) {
                                            int dx16 = nPlayfieldWidth2;
                                            hoPtr2 = hoPtr;
                                            rc.left += dx16;
                                            rc.right += dx16;
                                        } else {
                                            hoPtr2 = hoPtr;
                                            if (rc.right > nPlayfieldWidth2) {
                                                int dx17 = nPlayfieldWidth2;
                                                rc.left -= dx17;
                                                rc.right -= dx17;
                                            }
                                        }
                                        if (rc.top < 0) {
                                            int dy16 = nLayer6;
                                            rc.top += dy16;
                                            rc.bottom += dy16;
                                        } else if (rc.bottom > nLayer6) {
                                            int dy17 = nLayer6;
                                            rc.top -= dy17;
                                            rc.bottom -= dy17;
                                        }
                                        nSprite = 2;
                                        nLayer6 = nLayer6;
                                        dwWrapFlags &= -5;
                                        break;
                                    default:
                                        nLayer6 = nLayer6;
                                        hoPtr2 = hoPtr;
                                        break;
                                }
                            } else {
                                nLayer6 = nLayer6;
                                hoPtr2 = hoPtr;
                            }
                            nPlayfieldHeight2 = i12;
                            if (v == nPlayfieldHeight2) {
                                int i114 = rc.left;
                                int i115 = rc.top;
                                int v17 = v;
                                int v18 = rc.right;
                                int v19 = rc.bottom;
                                pLayer3 = pLayer2;
                                v2 = v17;
                                plo2 = plo2;
                                nLayer2 = nLayer2;
                                y_Ladder_Add(nLayer2, i114, i115, v18, v19);
                                cm_box2 = 1;
                            } else {
                                pLayer3 = pLayer2;
                                int cm_box8 = cm_box;
                                nLayer2 = nLayer2;
                                plo2 = plo2;
                                v2 = v;
                                cm_box2 = cm_box8;
                            }
                            if (nLayer2 == 0) {
                                nLayer2 = nLayer2;
                            } else {
                                nLayer2 = nLayer2;
                            }
                            nLayer3 = rc.left;
                            if (nLayer3 <= x2edit3) {
                                typeObj = dwWrapFlags;
                                hoPtr4 = hoPtr2;
                            } else {
                                typeObj = dwWrapFlags;
                                hoPtr4 = hoPtr2;
                            }
                        } else {
                            nLOs = nLOs;
                            i2 = i2;
                            if (s < 2) {
                                poi4 = this.rhApp.OIList.getOIFromHandle(plo2.loOiHandle);
                                if (poi4 != null) {
                                }
                                typeObj = 0;
                                nPlayfieldWidth2 = nPlayfieldWidth2;
                                pLayer3 = pLayer2;
                                plo2 = plo2;
                                hoPtr4 = hoPtr;
                                nSprite = 0;
                                bTotalColMask2 = bTotalColMask2;
                                lgEdit3 = lgEdit3;
                                bUpdateColMask2 = bUpdateColMask2;
                                bSkipLayer1 = bSkipLayer1;
                                nLayer2 = nLayer2;
                                s = s;
                                nLayer6 = nLayer6;
                            } else {
                                int typeObj7 = rc.left;
                                rc.right = typeObj7 + hoPtr.hoImgWidth;
                                rc.bottom = rc.top + hoPtr.hoImgHeight;
                                pOCommon = (CObjectCommon) poi.oiOC;
                                int v110 = (pOCommon.ocFlags2 & 48) >> 4;
                                if ((pOCommon.ocFlags2 & 4) != 0) {
                                    cm_box = 1;
                                } else {
                                    cm_box = 0;
                                }
                                v = v110;
                                poc2 = poc;
                                poi3 = poi;
                            }
                            if (bWrap) {
                                switch (nSprite) {
                                    case 0:
                                        hoPtr2 = hoPtr;
                                        if (bWrapHorz) {
                                            if (bWrapVert) {
                                                dwWrapFlags2 = dwWrapFlags;
                                            } else {
                                                dwWrapFlags2 = dwWrapFlags;
                                            }
                                        } else if (bWrapVert) {
                                            dwWrapFlags2 = dwWrapFlags;
                                        } else {
                                            dwWrapFlags2 = dwWrapFlags;
                                        }
                                        if ((dwWrapFlags2 & 1) != 0) {
                                        }
                                        nPlayfieldHeight3 = dwWrapFlags2 & 2;
                                        if (nPlayfieldHeight3 == 0) {
                                            this.spriteGen.delSprite(plo2.loSpr[2]);
                                            plo2.loSpr[2] = null;
                                        }
                                        if ((dwWrapFlags2 & 4) == 0) {
                                            this.spriteGen.delSprite(plo2.loSpr[i12]);
                                            plo2.loSpr[i12] = null;
                                        }
                                        dwWrapFlags = dwWrapFlags2;
                                        break;
                                    case 1:
                                        hoPtr2 = hoPtr;
                                        if (rc.left < 0) {
                                            int dx18 = nPlayfieldWidth2;
                                            rc.left += dx18;
                                            rc.right += dx18;
                                        } else if (rc.right > nPlayfieldWidth2) {
                                            int dx19 = nPlayfieldWidth2;
                                            rc.left -= dx19;
                                            rc.right -= dx19;
                                        }
                                        dx = dwWrapFlags & (-2);
                                        nSprite = 0;
                                        if ((dx & 2) != 0) {
                                            nSprite = 2;
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dx;
                                        } else {
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dx;
                                        }
                                        break;
                                    case 2:
                                        hoPtr2 = hoPtr;
                                        if (rc.top < 0) {
                                            int dy18 = nLayer6;
                                            rc.top += dy18;
                                            rc.bottom += dy18;
                                        } else if (rc.bottom > nLayer6) {
                                            int dy19 = nLayer6;
                                            rc.top -= dy19;
                                            rc.bottom -= dy19;
                                        }
                                        dy = dwWrapFlags & (-3);
                                        nSprite = 0;
                                        if ((dy & 1) != 0) {
                                            nSprite = 1;
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dy;
                                        } else {
                                            nLayer6 = nLayer6;
                                            dwWrapFlags = dy;
                                        }
                                        break;
                                    case 3:
                                        if (rc.left < 0) {
                                            int dx110 = nPlayfieldWidth2;
                                            hoPtr2 = hoPtr;
                                            rc.left += dx110;
                                            rc.right += dx110;
                                        } else {
                                            hoPtr2 = hoPtr;
                                            if (rc.right > nPlayfieldWidth2) {
                                                int dx111 = nPlayfieldWidth2;
                                                rc.left -= dx111;
                                                rc.right -= dx111;
                                            }
                                        }
                                        if (rc.top < 0) {
                                            int dy110 = nLayer6;
                                            rc.top += dy110;
                                            rc.bottom += dy110;
                                        } else if (rc.bottom > nLayer6) {
                                            int dy111 = nLayer6;
                                            rc.top -= dy111;
                                            rc.bottom -= dy111;
                                        }
                                        nSprite = 2;
                                        nLayer6 = nLayer6;
                                        dwWrapFlags &= -5;
                                        break;
                                    default:
                                        nLayer6 = nLayer6;
                                        hoPtr2 = hoPtr;
                                        break;
                                }
                            } else {
                                nLayer6 = nLayer6;
                                hoPtr2 = hoPtr;
                            }
                            nPlayfieldHeight2 = i12;
                            if (v == nPlayfieldHeight2) {
                                int i116 = rc.left;
                                int i117 = rc.top;
                                int v111 = v;
                                int v112 = rc.right;
                                int v113 = rc.bottom;
                                pLayer3 = pLayer2;
                                v2 = v111;
                                plo2 = plo2;
                                nLayer2 = nLayer2;
                                y_Ladder_Add(nLayer2, i116, i117, v112, v113);
                                cm_box2 = 1;
                            } else {
                                pLayer3 = pLayer2;
                                int cm_box9 = cm_box;
                                nLayer2 = nLayer2;
                                plo2 = plo2;
                                v2 = v;
                                cm_box2 = cm_box9;
                            }
                            if (nLayer2 == 0) {
                                nLayer2 = nLayer2;
                            } else {
                                nLayer2 = nLayer2;
                            }
                            nLayer3 = rc.left;
                            if (nLayer3 <= x2edit3) {
                                typeObj = dwWrapFlags;
                                hoPtr4 = hoPtr2;
                            } else {
                                typeObj = dwWrapFlags;
                                hoPtr4 = hoPtr2;
                            }
                        }
                        if (bOut) {
                            i3 = i6;
                        } else if (plo2.loSpr[nSprite] != null) {
                            i3 = i6;
                            if (s < i3) {
                                this.spriteGen.delSprite(plo2.loSpr[nSprite]);
                                plo2.loSpr[nSprite] = null;
                            }
                        } else {
                            i3 = i6;
                        }
                        if (typeObj != 0) {
                            i4 = i2 - 1;
                        } else {
                            i4 = i2;
                        }
                        pLayer7 = pLayer3;
                        plo3 = plo2;
                        i6 = i3;
                        nPlayfieldWidth2 = nPlayfieldWidth2;
                        nLOs = nLOs;
                        bTotalColMask2 = bTotalColMask2;
                        lgEdit3 = lgEdit3;
                        bUpdateColMask2 = bUpdateColMask2;
                        bSkipLayer1 = bSkipLayer1;
                        nLayer7 = nLayer2;
                        i12 = 3;
                        s3 = 2;
                        i = 4;
                        i2 = i4 + 1;
                        nLayer6 = nLayer6;
                    }
                    nPlayfieldHeight = nLayer6;
                    nLayer = nLayer7;
                    nPlayfieldWidth = nPlayfieldWidth2;
                    bTotalColMask = bTotalColMask2;
                    lgEdit = lgEdit3;
                    bUpdateColMask = bUpdateColMask2;
                    bSkipLayer0 = bSkipLayer1;
                    lgEdit2 = i6;
                    pLayer = pLayer7;
                    plo = plo3;
                    flgColMaskEmpty3 = flgColMaskEmpty6;
                }
                if (pLayer.pBkd2 != null) {
                    x2edit = x2edit3;
                    int nLayer10 = nLayer;
                    displayBkd2Layer(pLayer, nLayer10, flags, x2edit, htEdit, flgColMaskEmpty3);
                    nPlayfieldHeight4 = nLayer10;
                } else {
                    x2edit = x2edit3;
                    nPlayfieldHeight4 = nLayer;
                }
                if ((pLayer.dwOptions & 131072) != 0) {
                    pLayer.dwOptions &= -131089;
                }
                flgColMaskEmpty2 = flgColMaskEmpty3;
                plo3 = plo;
            } else {
                nPlayfieldHeight = nLayer6;
                nPlayfieldHeight4 = nLayer7;
                nPlayfieldWidth = nPlayfieldWidth2;
                bTotalColMask = bTotalColMask2;
                lgEdit = lgEdit3;
                x2edit = x2edit3;
                bUpdateColMask = bUpdateColMask2;
                bSkipLayer0 = bSkipLayer1;
                flgColMaskEmpty2 = flgColMaskEmpty6;
                lgEdit2 = i6;
            }
            nLayer7 = nPlayfieldHeight4 + 1;
            x2edit3 = x2edit;
            i6 = lgEdit2;
            x2edit2 = img;
            nLayer6 = nPlayfieldHeight;
            nPlayfieldWidth2 = nPlayfieldWidth;
            bTotalColMask2 = bTotalColMask;
            lgEdit3 = lgEdit;
            bUpdateColMask2 = bUpdateColMask;
            bSkipLayer1 = bSkipLayer0;
        }
    }

    public void scrollLayers() {
        scrollLevel();
    }

    void scrollLevel() {
        int xSrc;
        int xDest;
        int ySrc;
        int yDest;
        int lgLog = this.rhFrame.leEditWinWidth;
        int htLog = this.rhFrame.leEditWinHeight;
        float xCoef = 1.0f;
        float yCoef = 1.0f;
        if (this.rhFrame.nLayers > 0) {
            CLayer pLayer0 = this.rhFrame.layers[0];
            xCoef = pLayer0.xCoef;
            yCoef = pLayer0.yCoef;
        }
        int oX = this.rhFrame.leLastScrlX;
        int nX = this.rh3DisplayX;
        if (xCoef != 1.0f) {
            oX = (int) (oX * xCoef);
            nX = (int) (nX * xCoef);
        }
        if (nX < oX) {
            xSrc = 0;
            xDest = oX - nX;
            this.rhFrame.leLastScrlX = this.rh3DisplayX;
        } else {
            xSrc = nX - oX;
            xDest = 0;
            if (xSrc != 0) {
                this.rhFrame.leLastScrlX = this.rh3DisplayX;
            }
        }
        int oY = this.rhFrame.leLastScrlY;
        int nY = this.rh3DisplayY;
        if (yCoef != 1.0f) {
            oY = (int) (oY * yCoef);
            nY = (int) (nY * yCoef);
        }
        if (nY < oY) {
            ySrc = 0;
            yDest = oY - nY;
            this.rhFrame.leLastScrlY = this.rh3DisplayY;
        } else {
            ySrc = nY - oY;
            yDest = 0;
            if (ySrc != 0) {
                this.rhFrame.leLastScrlY = this.rh3DisplayY;
            }
        }
        int lg = (lgLog - xSrc) - xDest;
        int ht = (htLog - ySrc) - yDest;
        this.rhFrame.leX = this.rh3DisplayX;
        this.rhFrame.leY = this.rh3DisplayY;
        this.spriteGen.activeSprite(null, 1, null);
        for (int nLayer = 0; nLayer < this.rhFrame.nLayers; nLayer++) {
            CLayer pLayer = this.rhFrame.layers[nLayer];
            if ((pLayer.dwOptions & 262144) != 0) {
                f_ShowAllObjects(nLayer, true);
            }
            if ((pLayer.dwOptions & 131072) != 0) {
                f_ShowAllObjects(nLayer, false);
            }
        }
        f_UpdateWindowPos(this.rhFrame.leX, this.rhFrame.leY);
        boolean flgScrollMask = false;
        boolean flgScroll = false;
        if (lg > lgLog / 4 && ht > htLog / 4) {
            if (lg == lgLog && ht == htLog) {
                flgScroll = true;
                flgScrollMask = true;
            } else if (lg > 0 && ht > 0) {
                flgScroll = true;
            }
        }
        if (!flgScroll) {
            redrawLevel(2);
            return;
        }
        boolean bRedrawDone = false;
        if (xSrc != 0 || xDest != 0) {
            if (flgScrollMask) {
                redrawLevel(34);
            } else {
                redrawLevel(18);
            }
            bRedrawDone = true;
        }
        if (ySrc != 0 || yDest != 0) {
            if (flgScrollMask) {
                redrawLevel(34);
            } else {
                redrawLevel(18);
            }
            bRedrawDone = true;
        }
        if (!bRedrawDone && this.rhFrame.nLayers > 0) {
            if ((this.rhFrame.layers[0].dwOptions & 65536) != 0) {
                redrawLevel(18);
            } else {
                redrawLevel(82);
            }
        }
    }

    public void updateScrollLevelPos() {
        float xCoef = 1.0f;
        float yCoef = 1.0f;
        if (this.rhFrame.nLayers > 0) {
            CLayer pLayer0 = this.rhFrame.layers[0];
            xCoef = pLayer0.xCoef;
            yCoef = pLayer0.yCoef;
        }
        int oX = this.rhFrame.leLastScrlX;
        int nX = this.rh3DisplayX;
        if (xCoef != 1.0d) {
            oX = (int) (oX * xCoef);
            nX = (int) (nX * xCoef);
        }
        if (nX < oX) {
            this.rhFrame.leLastScrlX = this.rh3DisplayX;
        } else {
            int xSrc = nX - oX;
            if (xSrc != 0) {
                this.rhFrame.leLastScrlX = this.rh3DisplayX;
            }
        }
        int oY = this.rhFrame.leLastScrlY;
        int nY = this.rh3DisplayY;
        if (yCoef != 1.0d) {
            oY = (int) (oY * yCoef);
            nY = (int) (nY * yCoef);
        }
        if (nY < oY) {
            this.rhFrame.leLastScrlY = this.rh3DisplayY;
        } else {
            int ySrc = nY - oY;
            if (ySrc != 0) {
                this.rhFrame.leLastScrlY = this.rh3DisplayY;
            }
        }
        this.rhFrame.leX = this.rh3DisplayX;
        this.rhFrame.leY = this.rh3DisplayY;
        this.rhApp.updateWindowPos();
    }

    public void transitionDrawFrame() {
        this.rh3Scrolling = (char) (this.rh3Scrolling | 2);
        screen_Update();
    }

    public void screen_Update() {
        if (GLRenderer.inst == null || SurfaceView.inst == null || !SurfaceView.hasSurface) {
            return;
        }
        if (this.rhApp.parentApp == null) {
            GLRenderer.inst.initialState(this.rhApp.gaBorderColour);
        }
        if (this.rhApp.frame != null) {
            GLRenderer.inst.initialStateFrame(this.rhApp.frame.leBackground, (this.rhApp.frame.leFlags & 2048) != 0 ? 0 : 255);
            GLRenderer.inst.beginFrame(this.rhApp.frame.hasLayerEffects, this.rhApp.frame.hasFrameEffect);
        }
        if (this.rh3Scrolling != 0) {
            if ((this.rh3Scrolling & 4) != 0) {
                if (this.rhFrame.leX != this.rh3DisplayX || this.rhFrame.leY != this.rh3DisplayY) {
                    updateScrollLevelPos();
                }
                int flags = 132;
                if ((this.rh3Scrolling & '\b') == 0 && (this.rhFrame.leFlags & 32) != 0) {
                    flags = 132 | 16;
                }
                redrawLevel(flags);
                this.rh3DisplayX = this.rhWindowX;
                this.rh3DisplayY = this.rhWindowY;
            } else if ((this.rh3Scrolling & 1) != 0) {
                if (this.rhFrame.leX != this.rh3DisplayX || this.rhFrame.leY != this.rh3DisplayY) {
                    scrollLevel();
                }
            } else {
                redrawLevel(134);
            }
        }
        this.spriteGen.spriteClear();
        this.spriteGen.spriteUpdate();
        this.spriteGen.spriteDraw();
        this.rh3Scrolling = (char) 0;
        if (this.rhApp.parentApp != null) {
            GLRenderer.inst.sceneToLayer(this.rhFrame.effectShader, false, this.rhFrame.leBackground, this.rhFrame.effect, this.rhFrame.effectParam);
            return;
        }
        GLRenderer.inst.drawToScreen(this.rhFrame.effectShader, (MMFRuntime.inst.app.hdr2Options & 4096) != 0, this.rhApp.gaBorderColour, this.rhFrame.effect, this.rhFrame.effectParam);
        GLRenderer.inst.resetTransformation();
        GLRenderer.inst.drawJoystick();
        if (!SurfaceView.inst.swapBuffers()) {
            int error = SurfaceView.inst.eglError;
            switch (error) {
                case 12302:
                    if (MMFRuntime.inst.app != null) {
                        MMFRuntime.inst.mainView.removeView(SurfaceView.inst);
                        SurfaceView.inst = null;
                        MMFRuntime.inst.app.setSurfaceEnabled(true);
                    }
                    break;
            }
        }
        GLRenderer.inst.clean(0);
    }

    public void modif_RedrawLevel(CExtension hoPtr) {
        boolean bRedrawTotalColMask = false;
        if (hoPtr != null) {
            int dwColMaskFlags = hoPtr.hoCommon.ocFlags2 & 48;
            if (hoPtr.getCollisionMask(-1) != null && ((hoPtr.hoLayer == 0 && dwColMaskFlags != 48) || (hoPtr.hoLayer > 0 && (dwColMaskFlags == 16 || dwColMaskFlags == 32)))) {
                bRedrawTotalColMask = true;
            }
        }
        ohRedrawLevel(bRedrawTotalColMask);
    }

    public int scaleX(int x) {
        return x;
    }

    public int scaleY(int y) {
        return y;
    }

    public CObject find_HeaderObject(short hlo) {
        int count = this.rhNObjects;
        CObject[] localObjectList = this.rhObjectList;
        for (CObject ob : localObjectList) {
            if (ob != null) {
                count--;
                if (hlo == ob.hoHFII) {
                    return ob;
                }
                if (count == 0) {
                    return null;
                }
            }
        }
        return null;
    }

    public void f_UpdateWindowPos(int newX, int newY) {
        short noMove;
        int newLayerDx;
        this.rh4WindowDeltaX = newX - this.rhWindowX;
        short noMove2 = this.rh4WindowDeltaX != 0 ? (short) (0 + 1) : (short) 0;
        this.rh4WindowDeltaY = newY - this.rhWindowY;
        if (this.rh4WindowDeltaY != 0) {
            noMove2 = (short) (noMove2 + 1);
        }
        if (noMove2 == 0) {
            for (int i = 0; i < this.rhFrame.nLayers; i++) {
                CLayer pLayer = this.rhFrame.layers[i];
                if (pLayer.dx != 0 || pLayer.dy != 0) {
                    noMove2 = (short) (noMove2 + 1);
                    break;
                }
            }
        }
        int i2 = this.rhWindowX;
        int nOldY = this.rhWindowY;
        int nDeltaX = this.rh4WindowDeltaX;
        int nDeltaY = this.rh4WindowDeltaY;
        this.rhWindowX = newX;
        this.rh3XMinimum = newX - 64;
        if (this.rh3XMinimum < 0) {
            this.rh3XMinimum = this.rh3XMinimumKill;
        }
        this.rhWindowY = newY;
        this.rh3YMinimum = newY - 16;
        if (this.rh3YMinimum < 0) {
            this.rh3YMinimum = this.rh3YMinimumKill;
        }
        this.rh3XMaximum = this.rh3WindowSx + newX + 64;
        if (this.rh3XMaximum > this.rhLevelSx) {
            this.rh3XMaximum = this.rh3XMaximumKill;
        }
        this.rh3YMaximum = this.rh3WindowSy + newY + 16;
        if (this.rh3YMaximum > this.rhLevelSy) {
            this.rh3YMaximum = this.rh3YMaximumKill;
        }
        int count = this.rhNObjects;
        CObject[] localObjectList = this.rhObjectList;
        int length = localObjectList.length;
        int i3 = 0;
        while (i3 < length) {
            CObject pHo = localObjectList[i3];
            if (pHo == null) {
                noMove = noMove2;
            } else {
                count--;
                if (noMove2 != 0) {
                    if ((pHo.hoOEFlags & 2048) != 0) {
                        if (pHo.rom == null) {
                            pHo.hoX += nDeltaX;
                            pHo.hoY += nDeltaY;
                        } else {
                            int x = nDeltaX + pHo.hoX;
                            int y = nDeltaY + pHo.hoY;
                            pHo.rom.rmMovement.setXPosition(x);
                            pHo.rom.rmMovement.setYPosition(y);
                        }
                        noMove = noMove2;
                    } else {
                        int nLayer = pHo.hoLayer;
                        if (nLayer < this.rhFrame.nLayers) {
                            int oldLayerDy = nOldY;
                            int newLayerDx2 = newX;
                            int newLayerDy = newY;
                            CLayer pLayer2 = this.rhFrame.layers[nLayer];
                            noMove = noMove2;
                            if ((pLayer2.dwOptions & 1) == 0) {
                                newLayerDx = i2;
                            } else {
                                int oldLayerDx = (int) (i2 * pLayer2.xCoef);
                                newLayerDx2 = (int) (newLayerDx2 * pLayer2.xCoef);
                                newLayerDx = oldLayerDx;
                            }
                            int oldLayerDx2 = pLayer2.dwOptions;
                            if ((oldLayerDx2 & 2) != 0) {
                                oldLayerDy = (int) (pLayer2.yCoef * oldLayerDy);
                                newLayerDy = (int) (newLayerDy * pLayer2.yCoef);
                            }
                            int oldLayerDx3 = pHo.hoX;
                            int nX = (((oldLayerDx3 + newLayerDx) - newLayerDx2) + nDeltaX) - pLayer2.dx;
                            int nY = (((pHo.hoY + oldLayerDy) - newLayerDy) + nDeltaY) - pLayer2.dy;
                            if ((pHo.hoOEFlags & 16) == 0) {
                                pHo.hoX = nX;
                                pHo.hoY = nY;
                            } else {
                                pHo.rom.rmMovement.setXPosition(nX);
                                pHo.rom.rmMovement.setYPosition(nY);
                            }
                        } else {
                            noMove = noMove2;
                        }
                    }
                    if ((pHo.hoOEFlags & 2) == 0) {
                        pHo.modif();
                    }
                } else {
                    noMove = noMove2;
                    if ((pHo.hoOEFlags & 2) == 0) {
                        pHo.display();
                    }
                }
                if (count == 0) {
                    break;
                }
            }
            i3++;
            noMove2 = noMove;
        }
        if (this.spriteGen != null) {
            this.spriteGen.spriteClear();
        }
    }

    public void f_UpdateWindowPosEnd() {
        this.spriteGen.spriteUpdate();
        this.spriteGen.spriteDraw();
    }

    public void f_ShowAllObjects(int nLayer, boolean bShow) {
        int nObject = this.rhNObjects;
        CObject[] localObjectList = this.rhObjectList;
        for (CObject hoPtr : localObjectList) {
            if (hoPtr != null) {
                nObject--;
                if ((nLayer == hoPtr.hoLayer || nLayer == -1) && hoPtr.ros != null) {
                    if (hoPtr.roc.rcSprite != null) {
                        this.spriteGen.activeSprite(hoPtr.roc.rcSprite, 2, null);
                    }
                    if (bShow) {
                        if ((hoPtr.ros.rsFlags & 32) != 0) {
                            CLayer pLayer = this.rhFrame.layers[hoPtr.hoLayer];
                            int dwOpt = pLayer.dwOptions;
                            pLayer.dwOptions = (pLayer.dwOptions & (-393217)) | 16;
                            hoPtr.ros.obShow();
                            pLayer.dwOptions = dwOpt;
                        }
                    } else {
                        hoPtr.ros.obHide();
                    }
                    hoPtr.ros.rsFlash = 0;
                }
                if (nObject == 0) {
                    return;
                }
            }
        }
    }

    public void setDisplay(int x, int y, int nLayer, int flags) {
        int y2;
        int x2;
        float xf = x - (this.rh3WindowSx / 2);
        float yf = y - (this.rh3WindowSy / 2);
        if (nLayer != -1 && nLayer < this.rhFrame.nLayers) {
            CLayer pLayer = this.rhFrame.layers[nLayer];
            if (pLayer.xCoef > 1.0f) {
                float dxf = xf - this.rhWindowX;
                xf = this.rhWindowX + (dxf / pLayer.xCoef);
            }
            float dxf2 = pLayer.yCoef;
            if (dxf2 > 1.0f) {
                float dyf = yf - this.rhWindowY;
                yf = this.rhWindowY + (dyf / pLayer.yCoef);
            }
        }
        int x3 = (int) xf;
        int y3 = (int) yf;
        if (x3 < 0) {
            x3 = 0;
        }
        if (y3 < 0) {
            y3 = 0;
        }
        int x4 = this.rh3WindowSx + x3;
        int y4 = this.rh3WindowSy + y3;
        if (x4 > this.rhLevelSx) {
            int x5 = this.rhLevelSx - this.rh3WindowSx;
            if (x5 >= 0) {
                x2 = x5;
            } else {
                x2 = 0;
            }
            x3 = x2;
        }
        if (y4 > this.rhLevelSy) {
            int y5 = this.rhLevelSy - this.rh3WindowSy;
            if (y5 >= 0) {
                y2 = y5;
            } else {
                y2 = 0;
            }
            y3 = y2;
        }
        if ((flags & 1) != 0 && x3 != this.rhWindowX) {
            this.rh3DisplayX = x3;
            this.rh3Scrolling = (char) (this.rh3Scrolling | 1);
        }
        if ((flags & 2) != 0 && y3 != this.rhWindowY) {
            this.rh3DisplayY = y3;
            this.rh3Scrolling = (char) (this.rh3Scrolling | 1);
        }
        if ((this.rh3Scrolling & 1) != 0) {
            this.rhApp.nWindowUpdate++;
        }
    }

    public void ohRedrawLevel(boolean bRedrawTotalColMask) {
        this.rh3Scrolling = (char) (this.rh3Scrolling | 4);
        if (bRedrawTotalColMask) {
            this.rh3Scrolling = (char) (this.rh3Scrolling | '\b');
        }
    }

    public void y_Ladder_Reset(int nLayer) {
        if (nLayer >= 0 && nLayer < this.rhFrame.nLayers) {
            CLayer pLayer = this.rhFrame.layers[nLayer];
            pLayer.pLadders = null;
        }
    }

    public void y_Ladder_Add(int nLayer, int x1, int y1, int x2, int y2) {
        if (nLayer >= 0 && nLayer < this.rhFrame.nLayers) {
            CLayer pLayer = this.rhFrame.layers[nLayer];
            CRect rc = new CRect();
            rc.left = Math.min(x1, x2);
            rc.top = Math.min(y1, y2);
            rc.right = Math.max(x1, x2);
            rc.bottom = Math.max(y1, y2);
            if (pLayer.pLadders == null) {
                pLayer.pLadders = new ArrayList<>();
            }
            pLayer.pLadders.add(rc);
        }
    }

    public void y_Ladder_Sub(int nLayer, int x1, int y1, int x2, int y2) {
        if (nLayer >= 0 && nLayer < this.rhFrame.nLayers) {
            CLayer pLayer = this.rhFrame.layers[nLayer];
            if (pLayer.pLadders != null) {
                CRect rc = new CRect();
                rc.left = Math.min(x1, x2);
                rc.top = Math.min(y1, y2);
                rc.right = Math.max(x1, x2);
                rc.bottom = Math.max(y1, y2);
                int pLayer_pLadders_size = pLayer.pLadders.size();
                int i = 0;
                while (i < pLayer_pLadders_size) {
                    CRect rcDst = pLayer.pLadders.get(i);
                    if (rcDst.intersectRect(rc)) {
                        pLayer.pLadders.remove(i);
                        pLayer_pLadders_size = pLayer.pLadders.size();
                        i--;
                    }
                    i++;
                }
            }
        }
    }

    public CRect y_GetLadderAt(int nLayer, int x, int y) {
        int nl;
        int nLayers;
        if (nLayer == -1) {
            nl = 0;
            nLayers = this.rhFrame.nLayers;
        } else {
            nl = nLayer;
            nLayers = nLayer + 1;
        }
        while (nl < nLayers) {
            CLayer pLayer = this.rhFrame.layers[nl];
            if (pLayer.pLadders != null) {
                int pLayer_pLadders_size = pLayer.pLadders.size();
                for (int i = 0; i < pLayer_pLadders_size; i++) {
                    CRect rc = pLayer.pLadders.get(i);
                    if (x >= rc.left && y >= rc.top && x < rc.right && y < rc.bottom) {
                        return rc;
                    }
                }
            }
            nl++;
        }
        return null;
    }

    public CRect y_GetLadderAt_Absolute(int nLayer, int x, int y) {
        return y_GetLadderAt(nLayer, x - this.rhFrame.leX, y - this.rhFrame.leY);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x010f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0120  */
    /* JADX WARN: Code duplicated, block: B:44:0x012f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0136  */
    /* JADX WARN: Code duplicated, block: B:47:0x0145  */
    /* JADX WARN: Code duplicated, block: B:50:0x014c  */
    /* JADX WARN: Code duplicated, block: B:51:0x015b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0160  */
    /* JADX WARN: Code duplicated, block: B:56:0x016e  */
    /* JADX WARN: Code duplicated, block: B:57:0x017d  */
    public CArrayList<CArrayList<Integer>> getLayerZones(int nLayer) {
        CArrayList<CArrayList<Integer>> pZones;
        int i;
        int minzy;
        int maxzy;
        int zy;
        int minzx;
        int minzy2;
        int maxzx;
        int zx;
        int maxzx2;
        CArrayList<Integer> pZone;
        CArrayList<Integer> pZone2;
        CLayer pLayer = this.rhFrame.layers[nLayer];
        CArrayList<CArrayList<Integer>> pZones2 = pLayer.m_loZones;
        if (pZones2 == null && (this.rhFrame.leWidth >= 1024 || this.rhFrame.leHeight >= 1024)) {
            int nLOs = pLayer.nBkdLOs;
            CLO plo1 = this.rhFrame.LOList.getLOFromIndex((short) pLayer.nFirstLOIndex);
            int v = 2;
            int nxz = (((this.rhFrame.leWidth + 512) - 1) / 512) + 2;
            int nyz = (((this.rhFrame.leHeight + 512) - 1) / 512) + 2;
            int nz = nxz * nyz;
            CArrayList<CArrayList<Integer>> cArrayList = new CArrayList<>();
            pZones2 = cArrayList;
            pLayer.m_loZones = cArrayList;
            pZones2.ensureCapacity(nz);
            int i2 = 0;
            while (i2 < nLOs) {
                CRect rc = new CRect();
                COI poi = this.rhApp.OIList.getOIFromHandle(plo1.loOiHandle);
                if (poi == null) {
                    pZones = pZones2;
                    nLOs = nLOs;
                    i = v;
                } else if (poi.oiOC == null) {
                    pZones = pZones2;
                    nLOs = nLOs;
                    i = v;
                } else {
                    COC poc = poi.oiOC;
                    int typeObj = poi.oiType;
                    rc.left = plo1.loX;
                    rc.top = plo1.loY;
                    if (typeObj < v) {
                        i = v;
                        short v2 = poc.ocObstacleType;
                        if (v2 == 0 || v2 == 3) {
                            pZones = pZones2;
                            nLOs = nLOs;
                        } else if (v2 == 4) {
                            pZones = pZones2;
                            nLOs = nLOs;
                        } else {
                            rc.right = rc.left + poc.ocCx;
                            rc.bottom = rc.top + poc.ocCy;
                            minzy = 0;
                            if (rc.top >= 0) {
                                minzy = Math.min((rc.top / 512) + 1, nyz - 1);
                            }
                            maxzy = 0;
                            if (rc.bottom >= 0) {
                                maxzy = Math.min((rc.bottom / 512) + 1, nyz - 1);
                            }
                            zy = minzy;
                            while (zy <= maxzy) {
                                minzx = 0;
                                int minzy3 = minzy;
                                minzy2 = rc.left;
                                if (minzy2 >= 0) {
                                    minzx = Math.min((rc.left / 512) + 1, nxz - 1);
                                }
                                maxzx = 0;
                                if (rc.right >= 0) {
                                    int maxzx3 = nxz - 1;
                                    maxzx = Math.min((rc.right / 512) + 1, maxzx3);
                                }
                                zx = minzx;
                                while (zx <= maxzx) {
                                    int maxzx4 = maxzx;
                                    maxzx2 = (zy * nxz) + zx;
                                    pZone = pZones2.get(maxzx2);
                                    if (pZone == null) {
                                        pZone2 = new CArrayList<>();
                                        pZones2.setAtGrow(maxzx2, pZone2);
                                    } else {
                                        pZone2 = pZone;
                                    }
                                    pZone2.add(Integer.valueOf(pLayer.nFirstLOIndex + i2));
                                    zx++;
                                    pZones2 = pZones2;
                                    maxzx = maxzx4;
                                }
                                zy++;
                                minzy = minzy3;
                                plo1 = plo1;
                            }
                            pZones = pZones2;
                        }
                    } else {
                        i = v;
                        CObjectCommon ocPtr = (CObjectCommon) poc;
                        if ((ocPtr.ocOEFlags & 2) != 0) {
                            CObject hoPtr = find_HeaderObject(plo1.loHandle);
                            if (hoPtr == null) {
                                pZones = pZones2;
                                nLOs = nLOs;
                            } else {
                                int v3 = (ocPtr.ocFlags2 & 48) >> 4;
                                if (v3 != 0 && v3 != 3) {
                                    if (v3 == 4) {
                                        pZones = pZones2;
                                        nLOs = nLOs;
                                    } else {
                                        int nLOs2 = hoPtr.hoX;
                                        rc.left = nLOs2 - hoPtr.hoImgXSpot;
                                        rc.top = hoPtr.hoY - hoPtr.hoImgYSpot;
                                        rc.right = rc.left + hoPtr.hoImgWidth;
                                        rc.bottom = rc.top + hoPtr.hoImgHeight;
                                        minzy = 0;
                                        if (rc.top >= 0) {
                                            minzy = Math.min((rc.top / 512) + 1, nyz - 1);
                                        }
                                        maxzy = 0;
                                        if (rc.bottom >= 0) {
                                            maxzy = Math.min((rc.bottom / 512) + 1, nyz - 1);
                                        }
                                        zy = minzy;
                                        while (zy <= maxzy) {
                                            minzx = 0;
                                            int minzy4 = minzy;
                                            minzy2 = rc.left;
                                            if (minzy2 >= 0) {
                                                minzx = Math.min((rc.left / 512) + 1, nxz - 1);
                                            }
                                            maxzx = 0;
                                            if (rc.right >= 0) {
                                                int maxzx5 = nxz - 1;
                                                maxzx = Math.min((rc.right / 512) + 1, maxzx5);
                                            }
                                            zx = minzx;
                                            while (zx <= maxzx) {
                                                int maxzx6 = maxzx;
                                                maxzx2 = (zy * nxz) + zx;
                                                pZone = pZones2.get(maxzx2);
                                                if (pZone == null) {
                                                    pZone2 = new CArrayList<>();
                                                    pZones2.setAtGrow(maxzx2, pZone2);
                                                } else {
                                                    pZone2 = pZone;
                                                }
                                                pZone2.add(Integer.valueOf(pLayer.nFirstLOIndex + i2));
                                                zx++;
                                                pZones2 = pZones2;
                                                maxzx = maxzx6;
                                            }
                                            zy++;
                                            minzy = minzy4;
                                            plo1 = plo1;
                                        }
                                        pZones = pZones2;
                                    }
                                } else {
                                    pZones = pZones2;
                                    nLOs = nLOs;
                                }
                            }
                        } else {
                            pZones = pZones2;
                            nLOs = nLOs;
                        }
                    }
                }
                i2++;
                plo1 = this.rhFrame.LOList.getLOFromIndex((short) (pLayer.nFirstLOIndex + i2));
                v = i;
                nLOs = nLOs;
                pZones2 = pZones;
            }
        }
        return pZones2;
    }

    public void activeToBackdrop(CObject hoPtr, int nTypeObst, boolean bTrueObject) {
        CBkd2 toadd = new CBkd2();
        toadd.img = hoPtr.roc.rcImage;
        CImage ifo = this.rhApp.imageBank.getImageFromHandle(toadd.img);
        toadd.loHnd = (short) 0;
        toadd.oiHnd = (short) 0;
        toadd.x = hoPtr.hoX;
        toadd.y = hoPtr.hoY;
        toadd.width = 1;
        toadd.height = 1;
        if (ifo != null) {
            toadd.x -= ifo.getXSpot();
            toadd.y -= ifo.getYSpot();
            toadd.width = ifo.getWidth();
            toadd.height = ifo.getHeight();
            toadd.antialias = ifo.getResampling();
        }
        toadd.spriteFlag = 4194304;
        toadd.nLayer = (short) hoPtr.hoLayer;
        toadd.body = null;
        toadd.obstacleType = (short) nTypeObst;
        toadd.colMode = (short) 1;
        if ((hoPtr.ros.rsCreaFlags & 256) != 0) {
            toadd.colMode = (short) 0;
        }
        Arrays.fill(toadd.pSpr, (Object) null);
        toadd.inkEffect = hoPtr.ros.rsEffect;
        toadd.inkEffectParam = hoPtr.ros.rsEffectParam;
        if (hoPtr.ros.rsEffectShader != -1) {
            COI poi = this.rhApp.OIList.getOIFromHandle(hoPtr.hoOi);
            toadd.bkdEffectShader = toadd.checkOrCreateEffectIfNeeded(this.rhApp, poi);
        }
        addBackdrop2(toadd);
        if (nTypeObst == 0 && toadd.nLayer == 0 && this.rhFrame.colMask != null && ifo != null) {
            if (toadd.colMode == 0) {
                this.rhFrame.colMask.fillRectangle(toadd.x, toadd.y, toadd.x + toadd.width, toadd.y + toadd.height, nTypeObst);
            } else {
                CMask mask = ifo.getMask(0, 0, 1.0d, 1.0d);
                if (mask != null) {
                    this.rhFrame.colMask.orMask(mask, toadd.x, toadd.y, 3, nTypeObst);
                }
            }
        }
        if (toadd.nLayer == 0) {
            this.rh3Scrolling = (char) (this.rh3Scrolling | 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0323  */
    public void addBackdrop2(CBkd2 toadd) {
        boolean bWrap;
        int dxLayer;
        int dyLayer;
        int nSprite;
        int dwWrapFlags;
        int i;
        int nPlayfieldWidth;
        int nPlayfieldHeight;
        int img;
        int x2edit;
        int obst;
        int dwFlags;
        int dwWrapFlags2;
        int dwWrapFlags3;
        if (toadd.nLayer < 0 || toadd.nLayer >= this.rhFrame.nLayers) {
            return;
        }
        CLayer pLayer = this.rhFrame.layers[toadd.nLayer];
        if (pLayer.pBkd2 != null) {
            int pLayer_pBkd2_size = pLayer.pBkd2.size();
            for (int i2 = 0; i2 < pLayer_pBkd2_size; i2++) {
                CBkd2 pbkd = pLayer.pBkd2.get(i2);
                if (pbkd.x == toadd.x && pbkd.y == toadd.y && pbkd.nLayer == toadd.nLayer && pbkd.img == toadd.img && (pbkd.inkEffect & 65535) == 0) {
                    if (i2 != pLayer_pBkd2_size - 1) {
                        for (int j = 0; j < 4; j++) {
                            if (pbkd.pSpr[j] != null) {
                                this.spriteGen.moveSpriteToFront(pbkd.pSpr[j]);
                            }
                        }
                        pLayer.pBkd2.remove(i2);
                        pLayer.pBkd2.add(pbkd);
                        pLayer.pBkd2.size();
                    }
                    pbkd.colMode = toadd.colMode;
                    pbkd.obstacleType = toadd.obstacleType;
                    if (pbkd.inkEffect != toadd.inkEffect || pbkd.inkEffectParam != toadd.inkEffectParam) {
                        pbkd.inkEffect = toadd.inkEffect;
                        pbkd.inkEffectParam = toadd.inkEffectParam;
                        for (int j2 = 0; j2 < 4; j2++) {
                            if (pbkd.pSpr[j2] != null) {
                                this.spriteGen.modifSpriteEffect(pbkd.pSpr[j2], pbkd.inkEffect, pbkd.inkEffectParam, pbkd.bkdEffectShader);
                            }
                        }
                    }
                    return;
                }
            }
            if (pLayer.pBkd2.size() >= this.rhFrame.maxObjects) {
                return;
            }
        } else {
            pLayer.pBkd2 = new ArrayList<>();
        }
        int nIdx = pLayer.pBkd2.size();
        pLayer.pBkd2.add(toadd);
        int i3 = 2;
        int i4 = 1;
        if (this.rh4Box2DObject.booleanValue() && this.rh4Box2DBase != null && (toadd.obstacleType == 1 || toadd.obstacleType == 2)) {
            toadd.body = this.rh4Box2DBase.rAddABackdrop(toadd.x, toadd.y, toadd.img, toadd.obstacleType);
        }
        CRect rc = new CRect();
        boolean bTotalColMask = (this.rhFrame.leFlags & 32) != 0;
        int dxLayer2 = this.rhFrame.leX;
        int dyLayer2 = this.rhFrame.leY;
        boolean bWrapHorz = (pLayer.dwOptions & 32) != 0;
        boolean bWrapVert = (pLayer.dwOptions & 64) != 0;
        if (!bWrapHorz && !bWrapVert) {
            bWrap = false;
        } else {
            bWrap = true;
        }
        int nPlayfieldWidth2 = this.rhFrame.leWidth;
        int nPlayfieldHeight2 = this.rhFrame.leHeight;
        int i5 = 4;
        int i6 = 3;
        if ((pLayer.dwOptions & 3) == 0) {
            i3 = 2;
        } else {
            if ((pLayer.dwOptions & 1) != 0) {
                dxLayer2 = (int) (dxLayer2 * pLayer.xCoef);
            }
            if ((pLayer.dwOptions & 2) != 0) {
                dyLayer2 = (int) (dyLayer2 * pLayer.yCoef);
            }
        }
        int dxLayer3 = dxLayer2 + pLayer.x;
        int dyLayer3 = dyLayer2 + pLayer.y;
        if (!bWrapHorz) {
            dxLayer = dxLayer3;
        } else {
            dxLayer = dxLayer3 % nPlayfieldWidth2;
        }
        if (!bWrapVert) {
            dyLayer = dyLayer3;
        } else {
            dyLayer = dyLayer3 % nPlayfieldHeight2;
        }
        boolean bLayerIsVisible = (pLayer.dwOptions & 131088) == 16;
        boolean bSaveBkd = (pLayer.dwOptions & 4) == 0;
        int dwWrapFlags4 = 0;
        int nSprite2 = 0;
        while (true) {
            int nCurSprite = nSprite2;
            rc.left = toadd.x - dxLayer;
            rc.top = toadd.y - dyLayer;
            int x2edit2 = this.rhFrame.leEditWinWidth - i4;
            int i7 = i4;
            int y2edit = this.rhFrame.leEditWinHeight - 1;
            int nPlayfieldWidth3 = i6;
            int v = toadd.img;
            int dwWrapFlags5 = dwWrapFlags4;
            int dwWrapFlags6 = rc.left;
            rc.right = dwWrapFlags6 + toadd.width;
            rc.bottom = rc.top + toadd.height;
            if (bWrap) {
                switch (nSprite2) {
                    case 0:
                        if (bWrapHorz && (rc.left < 0 || rc.right > nPlayfieldWidth2)) {
                            if (bWrapVert && (rc.top < 0 || rc.bottom > nPlayfieldHeight2)) {
                                nSprite2 = 3;
                                dwWrapFlags2 = dwWrapFlags5 | 7;
                            } else {
                                nSprite2 = 1;
                                dwWrapFlags2 = dwWrapFlags5 | 1;
                            }
                        } else if (bWrapVert && (rc.top < 0 || rc.bottom > nPlayfieldHeight2)) {
                            nSprite2 = 2;
                            dwWrapFlags2 = dwWrapFlags5 | 2;
                        } else {
                            dwWrapFlags2 = dwWrapFlags5;
                        }
                        if ((dwWrapFlags2 & 1) == 0) {
                            dwWrapFlags3 = dwWrapFlags2;
                            if (toadd.pSpr[i7] != null) {
                                this.spriteGen.delSprite(toadd.pSpr[i7]);
                                toadd.pSpr[i7] = null;
                            }
                        } else {
                            dwWrapFlags3 = dwWrapFlags2;
                        }
                        if ((dwWrapFlags3 & 2) == 0 && toadd.pSpr[i3] != null) {
                            this.spriteGen.delSprite(toadd.pSpr[i3]);
                            toadd.pSpr[i3] = null;
                        }
                        if ((dwWrapFlags3 & 4) == 0 && toadd.pSpr[nPlayfieldWidth3] != null) {
                            this.spriteGen.delSprite(toadd.pSpr[nPlayfieldWidth3]);
                            toadd.pSpr[nPlayfieldWidth3] = null;
                        }
                        dwWrapFlags = dwWrapFlags3;
                        nSprite = nSprite2;
                        break;
                    case 1:
                        int dwWrapFlags7 = rc.left;
                        if (dwWrapFlags7 < 0) {
                            int dx = nPlayfieldWidth2;
                            rc.left += dx;
                            rc.right += dx;
                        } else if (rc.right > nPlayfieldWidth2) {
                            int dx2 = nPlayfieldWidth2;
                            rc.left -= dx2;
                            rc.right -= dx2;
                        }
                        int dwWrapFlags8 = dwWrapFlags5 & (-2);
                        if ((dwWrapFlags8 & 2) == 0) {
                            dwWrapFlags = dwWrapFlags8;
                            nSprite = 0;
                        } else {
                            dwWrapFlags = dwWrapFlags8;
                            nSprite = 2;
                        }
                        break;
                    case 2:
                        int dwWrapFlags9 = rc.top;
                        if (dwWrapFlags9 < 0) {
                            int dy = nPlayfieldHeight2;
                            rc.top += dy;
                            rc.bottom += dy;
                        } else if (rc.bottom > nPlayfieldHeight2) {
                            int dy2 = nPlayfieldHeight2;
                            rc.top -= dy2;
                            rc.bottom -= dy2;
                        }
                        int dwWrapFlags10 = dwWrapFlags5 & (-3);
                        if ((dwWrapFlags10 & 1) == 0) {
                            dwWrapFlags = dwWrapFlags10;
                            nSprite = 0;
                        } else {
                            dwWrapFlags = dwWrapFlags10;
                            nSprite = 1;
                        }
                        break;
                    case 3:
                        if (rc.left < 0) {
                            int dx3 = nPlayfieldWidth2;
                            rc.left += dx3;
                            rc.right += dx3;
                        } else if (rc.right > nPlayfieldWidth2) {
                            int dx4 = nPlayfieldWidth2;
                            rc.left -= dx4;
                            rc.right -= dx4;
                        }
                        if (rc.top < 0) {
                            int dy3 = nPlayfieldHeight2;
                            rc.top += dy3;
                            rc.bottom += dy3;
                        } else if (rc.bottom > nPlayfieldHeight2) {
                            int dy4 = nPlayfieldHeight2;
                            rc.top -= dy4;
                            rc.bottom -= dy4;
                        }
                        dwWrapFlags = dwWrapFlags5 & (-5);
                        nSprite = 2;
                        break;
                    default:
                        nSprite = nSprite2;
                        dwWrapFlags = dwWrapFlags5;
                        break;
                }
            } else {
                nSprite = nSprite2;
                dwWrapFlags = dwWrapFlags5;
            }
            if (bTotalColMask || (rc.left < x2edit2 + 64 + 32 && rc.top < y2edit + 16)) {
                int v2 = toadd.obstacleType;
                if (v2 == nPlayfieldWidth3) {
                    int v3 = toadd.nLayer;
                    x2edit = x2edit2;
                    nPlayfieldHeight = nPlayfieldHeight2;
                    i = nPlayfieldWidth3;
                    img = v2;
                    nPlayfieldWidth = nPlayfieldWidth2;
                    y_Ladder_Add(v3, rc.left, rc.top, rc.right, rc.bottom);
                } else {
                    i = nPlayfieldWidth3;
                    nPlayfieldWidth = nPlayfieldWidth2;
                    nPlayfieldHeight = nPlayfieldHeight2;
                    img = v2;
                    x2edit = x2edit2;
                }
                if (bLayerIsVisible && rc.left <= x2edit && rc.top <= y2edit && rc.right >= 0 && rc.bottom >= 0) {
                    int dwFlags2 = 524296;
                    if (!bSaveBkd) {
                        dwFlags2 = 524296 | 512;
                    }
                    if (img == i7) {
                        dwFlags2 |= 65537;
                    }
                    if (img == i3) {
                        dwFlags2 |= 131073;
                    }
                    int dwFlags3 = dwFlags2 | toadd.spriteFlag;
                    if (!toadd.antialias) {
                        dwFlags = dwFlags3;
                    } else {
                        dwFlags = dwFlags3 | 536870912;
                    }
                    toadd.pSpr[nCurSprite] = this.spriteGen.addSprite(rc.left, rc.top, v, toadd.nLayer, (nIdx * 4) + 268435456 + nCurSprite, 0, dwFlags, null);
                    this.spriteGen.modifSpriteEffect(toadd.pSpr[nCurSprite], toadd.inkEffect, toadd.inkEffectParam, toadd.bkdEffectShader);
                }
                if (toadd.nLayer == 0 && img != i5) {
                    if (bTotalColMask) {
                        rc.left += dxLayer;
                        rc.top += dyLayer;
                        rc.right += dxLayer;
                        rc.bottom += dyLayer;
                    }
                    boolean flgColMaskEmpty = true;
                    if (img != 1) {
                        obst = 0;
                    } else {
                        flgColMaskEmpty = false;
                        obst = 3;
                    }
                    if (!flgColMaskEmpty) {
                        if (toadd.colMode == 0) {
                            this.rhFrame.colMask.fillRectangle(rc.left, rc.top, rc.right, rc.bottom, obst);
                        } else {
                            CMask mask = this.rhApp.imageBank.getImageFromHandle(v).getMask(0, 0, 1.0d, 1.0d);
                            this.rhFrame.colMask.orMask(mask, rc.left, rc.top, 3, obst);
                        }
                    }
                    if (img == 2) {
                        if (toadd.colMode != 0) {
                            CMask mask2 = this.rhApp.imageBank.getImageFromHandle(v).getMask(0, 0, 1.0d, 1.0d);
                            this.rhFrame.colMask.orPlatformMask(mask2, rc.left, rc.top);
                        } else {
                            this.rhFrame.colMask.fillRectangle(rc.left, rc.top, rc.right, Math.min(rc.top + CColMask.HEIGHT_PLATFORM, rc.bottom), 2);
                        }
                    }
                }
            } else {
                nPlayfieldHeight = nPlayfieldHeight2;
                pLayer = pLayer;
                i = nPlayfieldWidth3;
                nPlayfieldWidth = nPlayfieldWidth2;
            }
            if (dwWrapFlags != 0) {
                nPlayfieldWidth2 = nPlayfieldWidth;
                dwWrapFlags4 = dwWrapFlags;
                nSprite2 = nSprite;
                nPlayfieldHeight2 = nPlayfieldHeight;
                pLayer = pLayer;
                i6 = i;
                i4 = 1;
                i5 = 4;
                i3 = 2;
            } else {
                return;
            }
        }
    }

    public void deleteAllBackdrop2(int nLayer) {
        if (nLayer < 0 || nLayer >= this.rhFrame.nLayers) {
            return;
        }
        CLayer pLayer = this.rhFrame.layers[nLayer];
        if (pLayer.pBkd2 != null) {
            int pLayer_pBkd2_size = pLayer.pBkd2.size();
            for (int i = 0; i < pLayer_pBkd2_size; i++) {
                CBkd2 pbkd = pLayer.pBkd2.get(i);
                for (int ns = 0; ns < 4; ns++) {
                    if (pbkd.pSpr[ns] != null) {
                        if (pbkd.pSpr[ns].sprEffectShader != -1) {
                            GLRenderer.inst.removeShader(pbkd.pSpr[ns].sprEffectShader);
                        }
                        this.spriteGen.delSprite(pbkd.pSpr[ns]);
                        pbkd.pSpr[ns] = null;
                    }
                }
                if (this.rh4Box2DObject.booleanValue() && this.rh4Box2DBase != null && pbkd.body != null) {
                    this.rh4Box2DBase.rSubABackdrop(pbkd.body);
                }
            }
            pLayer.pBkd2.clear();
            pLayer.pBkd2 = null;
            pLayer.dwOptions |= 65536;
            this.rh3Scrolling = (char) (this.rh3Scrolling | 2);
        }
    }

    public void deleteBackdrop2At(int nLayer, int x, int y, boolean bFineDetection) {
        int dwWrapFlags;
        int i = nLayer;
        if (i < 0 || i >= this.rhFrame.nLayers) {
            return;
        }
        CLayer pLayer = this.rhFrame.layers[i];
        if (pLayer.pBkd2 != null) {
            boolean bWrapHorz = (pLayer.dwOptions & 32) != 0;
            boolean bWrapVert = (pLayer.dwOptions & 64) != 0;
            boolean bWrap = bWrapHorz | bWrapVert;
            int nPlayfieldWidth = this.rhFrame.leWidth;
            int nPlayfieldHeight = this.rhFrame.leHeight;
            int dxLayer = this.rhFrame.leX;
            int dyLayer = this.rhFrame.leY;
            if ((pLayer.dwOptions & 3) != 0) {
                if ((pLayer.dwOptions & 1) != 0) {
                    dxLayer = (int) (dxLayer * pLayer.xCoef);
                }
                if ((pLayer.dwOptions & 2) != 0) {
                    dyLayer = (int) (dyLayer * pLayer.yCoef);
                }
            }
            int dxLayer2 = dxLayer + pLayer.x;
            int dyLayer2 = dyLayer + pLayer.y;
            if (bWrapHorz) {
                dxLayer2 %= nPlayfieldWidth;
            }
            if (bWrapVert) {
                dyLayer2 %= nPlayfieldHeight;
            }
            int dwWrapFlags2 = 0;
            int nSprite = 0;
            int pLayer_pBkd2_size = pLayer.pBkd2.size();
            boolean bSomethingDeleted = false;
            int i2 = 0;
            while (i2 < pLayer_pBkd2_size) {
                boolean bWrapHorz2 = bWrapHorz;
                CBkd2 pbkd = pLayer.pBkd2.get(i2);
                int dwWrapFlags3 = dwWrapFlags2;
                int dwWrapFlags4 = pbkd.nLayer;
                if (dwWrapFlags4 != i) {
                    dwWrapFlags2 = dwWrapFlags3;
                } else {
                    if (this.rh4Box2DObject.booleanValue() && this.rh4Box2DBase != null && pbkd.body != null) {
                        this.rh4Box2DBase.rSubABackdrop(pbkd.body);
                    }
                    CRect rc = new CRect();
                    boolean cm_box = pbkd.colMode == 0;
                    boolean cm_box2 = cm_box;
                    rc.left = pbkd.x - dxLayer2;
                    rc.top = pbkd.y - dyLayer2;
                    rc.right = rc.left + pbkd.width;
                    rc.bottom = rc.top + pbkd.height;
                    if (bWrap) {
                        switch (nSprite) {
                            case 0:
                                if (bWrapHorz2 && (rc.left < 0 || rc.right > nPlayfieldWidth)) {
                                    if (bWrapVert && (rc.top < 0 || rc.bottom > nPlayfieldHeight)) {
                                        nSprite = 3;
                                        dwWrapFlags = dwWrapFlags3 | 7;
                                    } else {
                                        nSprite = 1;
                                        dwWrapFlags = dwWrapFlags3 | 1;
                                    }
                                } else if (!bWrapVert) {
                                    dwWrapFlags = dwWrapFlags3;
                                } else if (rc.top < 0 || rc.bottom > nPlayfieldHeight) {
                                    nSprite = 2;
                                    dwWrapFlags = dwWrapFlags3 | 2;
                                } else {
                                    dwWrapFlags = dwWrapFlags3;
                                }
                                break;
                            case 1:
                                int dwWrapFlags5 = rc.left;
                                if (dwWrapFlags5 < 0) {
                                    int dx = rc.left;
                                    rc.left = dx + nPlayfieldWidth;
                                    rc.right += nPlayfieldWidth;
                                } else if (rc.right > nPlayfieldWidth) {
                                    int dx2 = rc.left;
                                    rc.left = dx2 - nPlayfieldWidth;
                                    rc.right -= nPlayfieldWidth;
                                }
                                dwWrapFlags = dwWrapFlags3 & (-2);
                                nSprite = 0;
                                if ((dwWrapFlags & 2) != 0) {
                                    nSprite = 2;
                                }
                                break;
                            case 2:
                                int dwWrapFlags6 = rc.top;
                                if (dwWrapFlags6 < 0) {
                                    int dy = rc.top;
                                    rc.top = dy + nPlayfieldHeight;
                                    rc.bottom += nPlayfieldHeight;
                                } else if (rc.bottom > nPlayfieldHeight) {
                                    int dy2 = rc.top;
                                    rc.top = dy2 - nPlayfieldHeight;
                                    rc.bottom -= nPlayfieldHeight;
                                }
                                dwWrapFlags = dwWrapFlags3 & (-3);
                                nSprite = 0;
                                if ((dwWrapFlags & 1) != 0) {
                                    nSprite = 1;
                                }
                                break;
                            case 3:
                                if (rc.left < 0) {
                                    int dx3 = rc.left;
                                    rc.left = dx3 + nPlayfieldWidth;
                                    rc.right += nPlayfieldWidth;
                                } else if (rc.right > nPlayfieldWidth) {
                                    int dx4 = rc.left;
                                    rc.left = dx4 - nPlayfieldWidth;
                                    rc.right -= nPlayfieldWidth;
                                }
                                if (rc.top < 0) {
                                    int dy3 = rc.top;
                                    rc.top = dy3 + nPlayfieldHeight;
                                    rc.bottom += nPlayfieldHeight;
                                } else if (rc.bottom > nPlayfieldHeight) {
                                    int dy4 = rc.top;
                                    rc.top = dy4 - nPlayfieldHeight;
                                    rc.bottom -= nPlayfieldHeight;
                                }
                                dwWrapFlags = dwWrapFlags3 & (-5);
                                nSprite = 2;
                                break;
                            default:
                                dwWrapFlags = dwWrapFlags3;
                                break;
                        }
                    } else {
                        dwWrapFlags = dwWrapFlags3;
                    }
                    boolean bFound = false;
                    int dwWrapFlags7 = dwWrapFlags;
                    int dwWrapFlags8 = rc.left;
                    if (x >= dwWrapFlags8 && y >= rc.top && x < rc.right && y < rc.bottom) {
                        if (!bFineDetection || cm_box2) {
                            bFound = true;
                        } else {
                            CMask pMask = this.rhApp.imageBank.getImageFromHandle(pbkd.img).getMask(0, 0, 1.0d, 1.0d);
                            if (pMask != null && pMask.testPoint(x - rc.left, y - rc.top)) {
                                bFound = true;
                            }
                        }
                    }
                    if (bFound) {
                        int ns = 0;
                        while (ns < 4) {
                            if (pbkd.pSpr[ns] != null) {
                                this.spriteGen.delSprite(pbkd.pSpr[ns]);
                                pbkd.pSpr[ns] = null;
                            }
                            ns++;
                            rc = rc;
                        }
                        pLayer.pBkd2.remove(i2);
                        dwWrapFlags2 = 0;
                        i2--;
                        pLayer_pBkd2_size = pLayer.pBkd2.size();
                        bSomethingDeleted = true;
                    } else {
                        dwWrapFlags2 = dwWrapFlags7;
                    }
                    if (dwWrapFlags2 != 0) {
                        i2--;
                    }
                }
                i2++;
                i = nLayer;
                bWrapHorz = bWrapHorz2;
            }
            if (bSomethingDeleted) {
                pLayer.dwOptions |= 65536;
                this.rh3Scrolling = (char) (this.rh3Scrolling | 2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0323  */
    /* JADX WARN: Code duplicated, block: B:169:0x0326  */
    /* JADX WARN: Code duplicated, block: B:172:0x032d  */
    /* JADX WARN: Code duplicated, block: B:173:0x035e  */
    /* JADX WARN: Code duplicated, block: B:213:0x0481  */
    /* JADX WARN: Code duplicated, block: B:240:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:242:0x050a  */
    /* JADX WARN: Code duplicated, block: B:244:0x0519  */
    /* JADX WARN: Code duplicated, block: B:245:0x0522  */
    public void displayBkd2Layer(CLayer pLayer, int nLayer, int flags, int x2edit, int y2edit, boolean flgColMaskEmpty) {
        boolean bUpdateColMask;
        int i;
        int dxLayer;
        int dyLayer;
        int nPlayfieldHeight;
        int nPlayfieldWidth;
        int i2;
        int nPlayfieldHeight2;
        int nSprite;
        int nSprite2;
        int screenPosX;
        int screenPosY;
        int v;
        int i3;
        int i4;
        int screenPosX2;
        int screenPosY2;
        int dxLayer2;
        int i5;
        int dwFlags;
        int obst;
        CMask mask;
        int dwWrapFlags;
        int nSprite3;
        int nSprite4;
        int ns;
        CRun cRun = this;
        CLayer cLayer = pLayer;
        CRect rc = new CRect();
        boolean bTotalColMask = (cRun.rhFrame.leFlags & 32) != 0;
        boolean bUpdateColMask2 = (flags & 16) == 0;
        if (cRun.rhFrame.colMask != null) {
            bUpdateColMask = bUpdateColMask2;
        } else {
            bUpdateColMask = false;
        }
        int dxLayer3 = cRun.rhFrame.leX;
        int dyLayer2 = cRun.rhFrame.leY;
        boolean bWrapHorz = (cLayer.dwOptions & 32) != 0;
        boolean bWrapVert = (cLayer.dwOptions & 64) != 0;
        boolean bWrap = bWrapHorz || bWrapVert;
        int nPlayfieldWidth2 = cRun.rhFrame.leWidth;
        int img = cRun.rhFrame.leHeight;
        int i6 = 3;
        int i7 = 1;
        if ((cLayer.dwOptions & 3) == 0) {
            i = 2;
        } else {
            if ((cLayer.dwOptions & 1) == 0) {
                i = 2;
            } else {
                i = 2;
                dxLayer3 = (int) (dxLayer3 * cLayer.xCoef);
            }
            if ((cLayer.dwOptions & 2) != 0) {
                dyLayer2 = (int) (dyLayer2 * cLayer.yCoef);
            }
        }
        int dxLayer4 = dxLayer3 + cLayer.x;
        int dyLayer3 = dyLayer2 + cLayer.y;
        if (!bWrapHorz) {
            dxLayer = dxLayer4;
        } else {
            dxLayer = dxLayer4 % nPlayfieldWidth2;
        }
        if (!bWrapVert) {
            dyLayer = dyLayer3;
        } else {
            dyLayer = dyLayer3 % img;
        }
        int i8 = 4;
        if ((cLayer.dwOptions & 131072) != 0) {
            int pLayer_pBkd2_size = cLayer.pBkd2.size();
            int i9 = 0;
            while (i9 < pLayer_pBkd2_size) {
                int i10 = i6;
                CBkd2 pbkd = cLayer.pBkd2.get(i9);
                int pLayer_pBkd2_size2 = pLayer_pBkd2_size;
                int ns2 = 0;
                while (ns2 < i8) {
                    int i11 = i8;
                    if (pbkd.pSpr[ns2] == null) {
                        ns = ns2;
                    } else {
                        ns = ns2;
                        if (pbkd.pSpr[ns2].sprEffectShader != -1) {
                            GLRenderer.inst.removeShader(pbkd.pSpr[ns].sprEffectShader);
                        }
                        cRun.spriteGen.delSprite(pbkd.pSpr[ns]);
                        pbkd.pSpr[ns] = null;
                    }
                    ns2 = ns + 1;
                    i8 = i11;
                }
                i9++;
                i6 = i10;
                pLayer_pBkd2_size = pLayer_pBkd2_size2;
            }
            nPlayfieldHeight = i8;
            nPlayfieldWidth = i6;
        } else {
            nPlayfieldHeight = 4;
            nPlayfieldWidth = 3;
        }
        if ((cLayer.dwOptions & 131072) == 0) {
            boolean bSaveBkd = (cLayer.dwOptions & 4) == 0;
            int dwWrapFlags2 = 0;
            int nSprite5 = 0;
            int pLayer_pBkd2_size3 = cLayer.pBkd2.size();
            int i12 = 0;
            boolean flgColMaskEmpty2 = flgColMaskEmpty;
            while (i12 < pLayer_pBkd2_size3) {
                int dwWrapFlags3 = dwWrapFlags2;
                CBkd2 pbkd2 = cLayer.pBkd2.get(i12);
                int nCurSprite = nSprite5;
                int nSprite6 = nSprite5;
                int nSprite7 = pbkd2.x;
                int pLayer_pBkd2_size4 = pLayer_pBkd2_size3;
                int pLayer_pBkd2_size5 = pbkd2.y;
                rc.left = nSprite7 - dxLayer;
                rc.top = pLayer_pBkd2_size5 - dyLayer;
                int img2 = pbkd2.img;
                CImage pImg = cRun.rhApp.imageBank.getImageFromHandle(img2);
                if (pImg != null && (pbkd2.spriteFlag & 4194304) == 0) {
                    rc.left -= pImg.getXSpot();
                    rc.top -= pImg.getYSpot();
                }
                rc.right = rc.left + pbkd2.width;
                rc.bottom = rc.top + pbkd2.height;
                if (!bTotalColMask && !bWrap) {
                    if (rc.left >= x2edit + 64 + 32 || rc.top >= y2edit + 16 || rc.right <= -96 || rc.bottom <= -16) {
                        if (pbkd2.pSpr[nCurSprite] != null) {
                            cRun.spriteGen.delSprite(pbkd2.pSpr[nCurSprite]);
                            pbkd2.pSpr[nCurSprite] = null;
                        }
                        nPlayfieldHeight2 = img;
                        i12 = i12;
                        dxLayer = dxLayer;
                        bTotalColMask = bTotalColMask;
                        i2 = nPlayfieldWidth;
                        nSprite5 = nSprite6;
                        nPlayfieldWidth2 = nPlayfieldWidth2;
                        dwWrapFlags2 = dwWrapFlags3;
                    }
                    i7 = 1;
                    cLayer = pLayer;
                    i12++;
                    nPlayfieldWidth2 = nPlayfieldWidth2;
                    img = nPlayfieldHeight2;
                    pLayer_pBkd2_size3 = pLayer_pBkd2_size4;
                    dxLayer = dxLayer;
                    bTotalColMask = bTotalColMask;
                    nPlayfieldWidth = i2;
                    i = 2;
                    nPlayfieldHeight = 4;
                }
                if (bWrap) {
                    switch (nSprite6) {
                        case 0:
                            if (bWrapHorz && (rc.left < 0 || rc.right > nPlayfieldWidth2)) {
                                if (bWrapVert && (rc.top < 0 || rc.bottom > img)) {
                                    nSprite3 = 3;
                                    dwWrapFlags = dwWrapFlags3 | 7;
                                } else {
                                    nSprite3 = 1;
                                    dwWrapFlags = dwWrapFlags3 | 1;
                                }
                            } else if (bWrapVert && (rc.top < 0 || rc.bottom > img)) {
                                nSprite3 = 2;
                                dwWrapFlags = dwWrapFlags3 | 2;
                            } else {
                                dwWrapFlags = dwWrapFlags3;
                                nSprite3 = nSprite6;
                            }
                            int nSprite8 = dwWrapFlags & 1;
                            if (nSprite8 == 0) {
                                nSprite4 = nSprite3;
                                if (pbkd2.pSpr[i7] != null) {
                                    cRun.spriteGen.delSprite(pbkd2.pSpr[i7]);
                                    pbkd2.pSpr[i7] = null;
                                }
                            } else {
                                nSprite4 = nSprite3;
                            }
                            int nSprite9 = dwWrapFlags & 2;
                            if (nSprite9 == 0 && pbkd2.pSpr[i] != null) {
                                cRun.spriteGen.delSprite(pbkd2.pSpr[i]);
                                pbkd2.pSpr[i] = null;
                            }
                            if ((dwWrapFlags & 4) == 0 && pbkd2.pSpr[nPlayfieldWidth] != null) {
                                cRun.spriteGen.delSprite(pbkd2.pSpr[nPlayfieldWidth]);
                                pbkd2.pSpr[nPlayfieldWidth] = null;
                            }
                            nSprite = nSprite4;
                            nSprite2 = dwWrapFlags;
                            break;
                        case 1:
                            int dwWrapFlags4 = rc.left;
                            if (dwWrapFlags4 < 0) {
                                int dx = nPlayfieldWidth2;
                                rc.left += dx;
                                rc.right += dx;
                            } else if (rc.right > nPlayfieldWidth2) {
                                int dx2 = nPlayfieldWidth2;
                                rc.left -= dx2;
                                rc.right -= dx2;
                            }
                            int dx3 = dwWrapFlags3 & (-2);
                            int nSprite10 = dx3 & 2;
                            if (nSprite10 == 0) {
                                nSprite2 = dx3;
                                nPlayfieldWidth2 = nPlayfieldWidth2;
                                nSprite = 0;
                            } else {
                                nSprite2 = dx3;
                                nPlayfieldWidth2 = nPlayfieldWidth2;
                                nSprite = 2;
                            }
                            break;
                        case 2:
                            int dwWrapFlags5 = rc.top;
                            if (dwWrapFlags5 < 0) {
                                int dy = img;
                                rc.top += dy;
                                rc.bottom += dy;
                            } else if (rc.bottom > img) {
                                int dy2 = img;
                                rc.top -= dy2;
                                rc.bottom -= dy2;
                            }
                            int dy3 = dwWrapFlags3 & (-3);
                            int nSprite11 = dy3 & 1;
                            if (nSprite11 == 0) {
                                nSprite2 = dy3;
                                nPlayfieldWidth2 = nPlayfieldWidth2;
                                nSprite = 0;
                            } else {
                                nSprite2 = dy3;
                                nPlayfieldWidth2 = nPlayfieldWidth2;
                                nSprite = 1;
                            }
                            break;
                        case 3:
                            if (rc.left < 0) {
                                int dx4 = nPlayfieldWidth2;
                                rc.left += dx4;
                                rc.right += dx4;
                            } else if (rc.right > nPlayfieldWidth2) {
                                int dx5 = nPlayfieldWidth2;
                                rc.left -= dx5;
                                rc.right -= dx5;
                            }
                            if (rc.top < 0) {
                                int dy4 = img;
                                rc.top += dy4;
                                rc.bottom += dy4;
                            } else if (rc.bottom > img) {
                                int dy5 = img;
                                rc.top -= dy5;
                                rc.bottom -= dy5;
                            }
                            nSprite2 = dwWrapFlags3 & (-5);
                            nPlayfieldWidth2 = nPlayfieldWidth2;
                            nSprite = 2;
                            break;
                        default:
                            break;
                    }
                    screenPosX = rc.left;
                    screenPosY = rc.top;
                    v = pbkd2.obstacleType;
                    if (pbkd2.colMode == 0) {
                        i3 = i7;
                    } else {
                        i3 = 0;
                    }
                    i4 = i3;
                    i2 = nPlayfieldWidth;
                    if (v == i2) {
                        int screenPosX3 = rc.left;
                        int screenPosY3 = rc.top;
                        int nPlayfieldHeight3 = img;
                        int nPlayfieldHeight4 = rc.right;
                        screenPosX2 = screenPosX;
                        screenPosY2 = screenPosY;
                        nPlayfieldHeight2 = nPlayfieldHeight3;
                        dxLayer2 = v;
                        cRun = this;
                        cRun.y_Ladder_Add(nLayer, screenPosX3, screenPosY3, nPlayfieldHeight4, rc.bottom);
                        i5 = 1;
                    } else {
                        screenPosX2 = screenPosX;
                        screenPosY2 = screenPosY;
                        cRun = this;
                        nPlayfieldHeight2 = img;
                        dxLayer2 = v;
                        i5 = i4;
                    }
                    if (nLayer != 0 && bUpdateColMask && dxLayer2 != nPlayfieldHeight) {
                        if (bTotalColMask != 0 || ((rc.right >= -96 && rc.bottom >= -16) || (rc.left <= x2edit + 64 + 32 && rc.top <= y2edit + 16))) {
                            if (bTotalColMask != 0) {
                                rc.left += dxLayer;
                                rc.top += dyLayer;
                                rc.right += dxLayer;
                                rc.bottom += dyLayer;
                            }
                            if (dxLayer2 != i7) {
                                obst = 0;
                            } else {
                                flgColMaskEmpty2 = false;
                                obst = 3;
                            }
                            CMask mask2 = null;
                            if (flgColMaskEmpty2) {
                                i5 = i5;
                            } else {
                                if (i5 == 0) {
                                    mask2 = cRun.rhApp.imageBank.getImageFromHandle(img2).getMask(0, 0, 1.0d, 1.0d);
                                }
                                if (mask2 == null) {
                                    cRun.rhFrame.colMask.fillRectangle(rc.left, rc.top, rc.right, rc.bottom, obst);
                                    mask = mask2;
                                } else {
                                    mask = mask2;
                                    cRun.rhFrame.colMask.orMask(mask, rc.left, rc.top, 3, obst);
                                }
                                mask2 = mask;
                            }
                            if (dxLayer2 == i) {
                                flgColMaskEmpty2 = false;
                                if (i5 == 0) {
                                    mask2 = cRun.rhApp.imageBank.getImageFromHandle(img2).getMask(0, 0, 1.0d, 1.0d);
                                }
                                if (mask2 == null) {
                                    cRun.rhFrame.colMask.fillRectangle(rc.left, rc.top, rc.right, Math.min(rc.top + CColMask.HEIGHT_PLATFORM, rc.bottom), 2);
                                } else {
                                    cRun.rhFrame.colMask.orPlatformMask(mask2, rc.left, rc.top);
                                }
                            }
                            if (bTotalColMask) {
                                rc.left -= dxLayer;
                                rc.top -= dyLayer;
                                rc.right -= dxLayer;
                                rc.bottom -= dyLayer;
                            }
                        }
                    }
                    if (rc.left > x2edit && rc.top <= y2edit && rc.right >= 0 && rc.bottom >= 0) {
                        int dwFlags2 = 524296;
                        if (!bSaveBkd) {
                            dwFlags2 = 524296 | 512;
                        }
                        if (dxLayer2 == 1) {
                            dwFlags2 |= 65537;
                        }
                        if (dxLayer2 == 2) {
                            dwFlags2 |= 131073;
                        }
                        int dwFlags3 = dwFlags2 | pbkd2.spriteFlag;
                        if (pbkd2.pSpr[nCurSprite] == null) {
                            if (!pbkd2.antialias) {
                                dwFlags = dwFlags3;
                            } else {
                                dwFlags = dwFlags3 | 536870912;
                            }
                            pbkd2.pSpr[nCurSprite] = cRun.spriteGen.addSprite(screenPosX2, screenPosY2, img2, pbkd2.nLayer, (i12 * 4) + 268435456 + nCurSprite, 0, dwFlags, null);
                            cRun.spriteGen.modifSpriteEffect(pbkd2.pSpr[nCurSprite], pbkd2.inkEffect, pbkd2.inkEffectParam, pbkd2.bkdEffectShader);
                        } else {
                            cRun.spriteGen.modifSprite(pbkd2.pSpr[nCurSprite], screenPosX2, screenPosY2, img2);
                        }
                    } else if (pbkd2.pSpr[nCurSprite] != null) {
                        cRun.spriteGen.delSprite(pbkd2.pSpr[nCurSprite]);
                        pbkd2.pSpr[nCurSprite] = null;
                    }
                    if (nSprite2 != 0) {
                        dwWrapFlags2 = nSprite2;
                        nSprite5 = nSprite;
                    } else {
                        i12--;
                        dwWrapFlags2 = nSprite2;
                        nSprite5 = nSprite;
                    }
                    i7 = 1;
                    cLayer = pLayer;
                    i12++;
                    nPlayfieldWidth2 = nPlayfieldWidth2;
                    img = nPlayfieldHeight2;
                    pLayer_pBkd2_size3 = pLayer_pBkd2_size4;
                    dxLayer = dxLayer;
                    bTotalColMask = bTotalColMask;
                    nPlayfieldWidth = i2;
                    i = 2;
                    nPlayfieldHeight = 4;
                }
                nSprite = nSprite6;
                nSprite2 = dwWrapFlags3;
                screenPosX = rc.left;
                screenPosY = rc.top;
                v = pbkd2.obstacleType;
                if (pbkd2.colMode == 0) {
                    i3 = i7;
                } else {
                    i3 = 0;
                }
                i4 = i3;
                i2 = nPlayfieldWidth;
                if (v == i2) {
                    int screenPosX4 = rc.left;
                    int screenPosY4 = rc.top;
                    int nPlayfieldHeight5 = img;
                    int nPlayfieldHeight6 = rc.right;
                    screenPosX2 = screenPosX;
                    screenPosY2 = screenPosY;
                    nPlayfieldHeight2 = nPlayfieldHeight5;
                    dxLayer2 = v;
                    cRun = this;
                    cRun.y_Ladder_Add(nLayer, screenPosX4, screenPosY4, nPlayfieldHeight6, rc.bottom);
                    i5 = 1;
                } else {
                    screenPosX2 = screenPosX;
                    screenPosY2 = screenPosY;
                    cRun = this;
                    nPlayfieldHeight2 = img;
                    dxLayer2 = v;
                    i5 = i4;
                }
                if (nLayer != 0) {
                }
                if (rc.left > x2edit) {
                    if (pbkd2.pSpr[nCurSprite] != null) {
                        cRun.spriteGen.delSprite(pbkd2.pSpr[nCurSprite]);
                        pbkd2.pSpr[nCurSprite] = null;
                    }
                } else if (pbkd2.pSpr[nCurSprite] != null) {
                    cRun.spriteGen.delSprite(pbkd2.pSpr[nCurSprite]);
                    pbkd2.pSpr[nCurSprite] = null;
                }
                if (nSprite2 != 0) {
                    dwWrapFlags2 = nSprite2;
                    nSprite5 = nSprite;
                } else {
                    i12--;
                    dwWrapFlags2 = nSprite2;
                    nSprite5 = nSprite;
                }
                i7 = 1;
                cLayer = pLayer;
                i12++;
                nPlayfieldWidth2 = nPlayfieldWidth2;
                img = nPlayfieldHeight2;
                pLayer_pBkd2_size3 = pLayer_pBkd2_size4;
                dxLayer = dxLayer;
                bTotalColMask = bTotalColMask;
                nPlayfieldWidth = i2;
                i = 2;
                nPlayfieldHeight = 4;
            }
        }
    }

    public void addBackDrawRoutine(CBackDraw routine) {
        if (this.rh4BackDrawRoutines == null) {
            this.rh4BackDrawRoutines = new ArrayList<>();
        }
        this.rh4BackDrawRoutines.add(routine);
    }

    public void callBackDrawRoutines() {
        if (this.rh4BackDrawRoutines != null) {
            for (CBackDraw routine : this.rh4BackDrawRoutines) {
                routine.execute(this);
            }
            this.rh4BackDrawRoutines.clear();
        }
    }

    public void razBackDrawRoutines() {
        if (this.rh4BackDrawRoutines != null) {
            this.rh4BackDrawRoutines.clear();
        }
    }

    public void updateFrameDimensions(int width, int height) {
        if (width > 0) {
            this.rhLevelSx = width;
            this.rh3WindowSx = width;
            this.rh3XMaximumKill = this.rhLevelSx + 480;
            int wx = this.rhWindowX + this.rh3WindowSx + 64;
            if (wx > this.rhLevelSx) {
                wx = this.rh3XMaximumKill;
            }
            this.rh3XMaximum = wx;
        }
        if (height > 0) {
            this.rhLevelSy = height;
            this.rh3WindowSy = height;
            this.rh3YMaximumKill = this.rhLevelSy + MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION;
            int wy = this.rhWindowY + this.rh3WindowSy + 16;
            if (wy > this.rhLevelSy) {
                wy = this.rh3YMaximumKill;
            }
            this.rh3YMaximum = wy;
        }
    }

    public void f_InitLoop() {
        long tick = System.currentTimeMillis();
        this.rhTimerOld = tick;
        this.rhTimer = 0L;
        this.pauseEOLCount = -1;
        this.rhLoopCount = 0;
        this.rh4LoopTheoric = 0;
        this.rhVBLOld = this.rhApp.newGetCptVbl() - 1;
        this.rh4VBLDelta = 0;
        this.rhQuit = (short) 0;
        this.rhQuitBis = (short) 0;
        this.rhDestroyPos = (short) 0;
        for (int n = 0; n < (this.rhMaxObjects + 31) / 32; n++) {
            this.rhDestroyList[n] = 0;
        }
        this.rh3WindowSx = this.rhFrame.leEditWinWidth;
        this.rh3WindowSy = this.rhFrame.leEditWinHeight;
        this.rh3XMinimumKill = -480;
        this.rh3YMinimumKill = -300;
        this.rh3XMaximumKill = this.rhLevelSx + 480;
        this.rh3YMaximumKill = this.rhLevelSy + MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION;
        int dx = this.rhWindowX;
        this.rh3DisplayX = dx;
        int dx2 = dx - 64;
        if (dx2 < 0) {
            dx2 = this.rh3XMinimumKill;
        }
        this.rh3XMinimum = dx2;
        int dy = this.rhWindowY;
        this.rh3DisplayY = dy;
        int dy2 = dy - 16;
        if (dy2 < 0) {
            dy2 = this.rh3YMinimumKill;
        }
        this.rh3YMinimum = dy2;
        int wx = this.rhWindowX + this.rh3WindowSx + 64;
        if (wx > this.rhLevelSx) {
            wx = this.rh3XMaximumKill;
        }
        this.rh3XMaximum = wx;
        int wy = this.rhWindowY + this.rh3WindowSy + 16;
        if (wy > this.rhLevelSy) {
            wy = this.rh3YMaximumKill;
        }
        this.rh3YMaximum = wy;
        this.rh3Scrolling = (char) 0;
        this.rh4DoUpdate = (char) 0;
        this.rh4EventCount = 0;
        this.rh4TimeOut = 0;
        this.rh2PauseCompteur = 0;
        this.rh4FakeKey = (short) 0;
        Arrays.fill(this.rhPlayer, (byte) 0);
        Arrays.fill(this.rh2OldPlayer, (byte) 0);
        Arrays.fill(this.rh2InputMask, (byte) -1);
        this.rh2MouseKeys = (byte) 0;
        this.rhEvtProg.rh2ActionEndRoutine = false;
        this.rh4OnCloseCount = -1;
        this.rh4EndOfPause = -1;
        this.rh4LoadCount = -1;
        this.rhEvtProg.rh4CheckDoneInstart = false;
        this.rh4PauseKey = 0;
        this.bodiesCreated = false;
        this.rh4Box2DSearched = false;
        this.rh4Box2DBase = null;
        this.rh4TimerEvents = null;
        this.rh4ForEachs = null;
        this.rh4CurrentForEach = null;
        this.rh4CurrentForEach2 = null;
        this.rh4CurrentFastLoop = null;
        this.rh4CurrentIndexedFastLoop = -1;
        for (int n2 = 0; n2 < 10; n2++) {
            this.rh4FrameRateArray[n2] = 20;
        }
        this.rh4FrameRatePos = 0;
        razBackDrawRoutines();
        if (this.rhApp.parentApp == null) {
            if (this.rhFrame.joystick == 3) {
                this.rhApp.createJoystick(false, 0);
                this.rhApp.createJoystickAcc(false);
                return;
            }
            Log.Log("iPhoneOptions are " + ((int) this.rhFrame.iPhoneOptions));
            int flags = 0;
            if ((this.rhFrame.iPhoneOptions & 1) != 0) {
                Log.Log("Setting JFLAG_FIRE1");
                flags = 2;
            }
            if ((this.rhFrame.iPhoneOptions & 2) != 0) {
                flags |= 4;
            }
            if ((this.rhFrame.iPhoneOptions & 4) != 0) {
                flags |= 8;
            }
            if ((this.rhFrame.iPhoneOptions & 512) != 0) {
                flags |= 16;
            }
            if (this.rhFrame.joystick == 1) {
                flags |= 1;
            }
            if ((flags & 7) == 0) {
                this.rhApp.createJoystick(false, 0);
            } else {
                this.rhApp.createJoystick(true, flags);
            }
            if (this.rhFrame.joystick != 2) {
                this.rhApp.createJoystickAcc(false);
            } else {
                this.rhApp.createJoystickAcc(true);
            }
        }
    }

    public int f_GameLoop() {
        if (this.rhFrame == null) {
            return 0;
        }
        if (this.rhApp.modalSubApp != null) {
            this.rhApp.modalSubApp.handle();
            screen_Update();
            return 0;
        }
        if (this.rh2PauseCompteur != 0) {
            screen_Update();
            return 0;
        }
        if (this.returnPausedEvent != 0 && this.rh4EventCount - this.returnPausedEvent > 0) {
            this.returnPausedEvent = 0;
            this.rh4PauseKey = -1;
            this.rhQuit = (short) 5;
            this.bPaused = true;
        }
        if (this.rh4Box2DObject.booleanValue() && !this.bodiesCreated.booleanValue()) {
            CreateBodies();
            this.bodiesCreated = true;
        }
        int i = 4;
        if (this.rhApp.parentApp == null) {
            if ((this.rhGameFlags & 2) != 0) {
                if (this.rh4VBLDelta <= 0) {
                    int vbl = this.rhApp.newGetCptVbl();
                    int delta_eax = vbl - this.rhVBLOld;
                    if (delta_eax == 0) {
                        if (this.rhQuit == 0) {
                            return this.rhQuitBis;
                        }
                        if (this.rhQuit == 1 || this.rhQuit == 2 || this.rhQuit == -2 || this.rhQuit == 3 || this.rhQuit == 100 || this.rhQuit == 4) {
                            this.rhEvtProg.handle_GlobalEvents(-65539);
                        }
                        return this.rhQuit;
                    }
                    this.rhVBLOld = vbl;
                    int delta_eax2 = delta_eax + this.rh4LoopTheoric;
                    int delta_ebx = delta_eax2;
                    int delta_eax3 = delta_eax2 - this.rhLoopCount;
                    if (delta_eax3 > 3) {
                        delta_eax3 = 3;
                        delta_ebx = this.rhLoopCount + 3;
                    }
                    this.rh4LoopTheoric = delta_ebx;
                    this.rh4VBLDelta = delta_eax3;
                }
            } else {
                int wVbl = this.rhApp.newGetCptVbl();
                this.rhVBLOld = wVbl;
                this.rh4VBLDelta = 1;
            }
        }
        long timerBase = System.currentTimeMillis();
        long delta = timerBase - this.rhTimerOld;
        long oldtimer = this.rhTimer;
        this.rhTimer = delta;
        long delta2 = delta - oldtimer;
        this.rhTimerDelta = (int) delta2;
        this.rh4TimeOut = (int) (((long) this.rh4TimeOut) + delta2);
        this.rhLoopCount++;
        this.rh4MvtTimerCoef = (((double) this.rhTimerDelta) * ((double) this.rhFrame.m_dwMvtTimerBase)) / 1000.0d;
        this.rh4FrameRateArray[this.rh4FrameRatePos] = (int) delta2;
        this.rh4FrameRatePos++;
        if (this.rh4FrameRatePos >= 10) {
            this.rh4FrameRatePos = 0;
        }
        CRunApp app = this.rhApp;
        while (app.parentApp != null && (app.parentOptions & 524288) != 0) {
            app = app.parentApp;
        }
        this.rh2OldPlayer = (byte[]) this.rhPlayer.clone();
        Arrays.fill(this.rhPlayer, (byte) 0);
        if (!MMFRuntime.OUYA && !MMFRuntime.FIRETV && !MMFRuntime.NEXUSTV && !MMFRuntime.joystickEmul) {
            joyTest(app);
        }
        if (this.rhMouseUsed != 0) {
            this.rh2MouseKeys = (byte) 0;
            if (app.getKeyState(0)) {
                this.rh2MouseKeys = (byte) (this.rh2MouseKeys | CEvent.EVFLAGS_NOTDONEINSTART);
            }
            byte mouseUsed = this.rhMouseUsed;
            if ((mouseUsed & 1) != 0) {
                byte key = (byte) (this.rhPlayer[0] & 207);
                this.rhPlayer[0] = (byte) (this.rh2MouseKeys | key);
            }
        }
        if (!MMFRuntime.OUYA && !MMFRuntime.FIRETV && !MMFRuntime.NEXUSTV && !MMFRuntime.joystickEmul) {
            this.rhPlayer[0] = 0;
            if (this.rhMouseUsed != 0) {
                this.rhPlayer[0] = this.rh2MouseKeys;
            }
            if (app.joystick != null) {
                this.rhPlayer[0] = (byte) app.joystick.joystick;
            }
            if (app.joystickAcc != null) {
                this.rhPlayer[0] = (byte) ((this.rhPlayer[0] & 240) | app.joystickAcc.joystick);
            }
            byte[] bArr = this.rhPlayer;
            bArr[0] = (byte) (bArr[0] & ((byte) this.rhJoystickMask));
        }
        if (MMFRuntime.joystickEmul) {
            this.rhPlayer = (byte[]) CJoystickEmulated.rhPlayer.clone();
        }
        if (MMFRuntime.OUYA) {
            this.rhPlayer = (byte[]) CJoystickOUYA.rhPlayer.clone();
        }
        if (MMFRuntime.FIRETV) {
            this.rhPlayer = (byte[]) CJoystickFIRETV.rhPlayer.clone();
        }
        if (MMFRuntime.NEXUSTV) {
            this.rhPlayer = (byte[]) CJoystickNEXUSTV.rhPlayer.clone();
        }
        int n = 0;
        while (n < i) {
            byte[] bArr2 = this.rhPlayer;
            int i2 = i;
            bArr2[n] = (byte) (plMasks[this.rhNPlayers][n] & bArr2[n]);
            byte[] bArr3 = this.rhPlayer;
            bArr3[n] = (byte) (bArr3[n] & this.rh2InputMask[n]);
            byte b = (byte) (this.rh2OldPlayer[n] ^ ((byte) (this.rh2InputMask[n] & this.rhPlayer[n])));
            this.rh2NewPlayer[n] = b;
            if (b != 0) {
                byte b2 = (byte) (this.rhPlayer[n] & b);
                if ((b2 & 240) == 0) {
                    int num = this.rhEvtProg.listPointers[this.rhEvtProg.rhEvents[7] + 4];
                    if (num != 0) {
                        this.rhEvtProg.rhCurParam0 = b2;
                        this.rhEvtProg.computeEventList(num, null);
                    }
                } else {
                    this.rhEvtProg.rhCurOi = (short) n;
                    byte b3 = this.rh2NewPlayer[n];
                    if ((b3 & 240) != 0) {
                        this.rhEvtProg.rhCurParam0 = b3;
                        this.rhEvtProg.handle_GlobalEvents(-196615);
                    }
                    if ((b3 & 15) != 0) {
                        this.rhEvtProg.rhCurParam0 = b3;
                        this.rhEvtProg.handle_GlobalEvents(-196615);
                    }
                }
            }
            n++;
            i = i2;
        }
        if (this.rhNObjects != 0) {
            int cptObject = this.rhNObjects;
            int count = 0;
            do {
                this.rh4ObjectAddCreate = 0;
                while (this.rhObjectList[count] == null) {
                    count++;
                }
                CObject pObject = this.rhObjectList[count];
                pObject.hoPrevNoRepeat = pObject.hoBaseNoRepeat;
                pObject.hoBaseNoRepeat = null;
                if (pObject.hoCallRoutine) {
                    this.rh4ObjectCurCreate = count;
                    pObject.handle();
                }
                count++;
                cptObject = (cptObject + this.rh4ObjectAddCreate) - 1;
            } while (cptObject != 0);
        }
        int cptObject2 = this.rh3CollisionCount;
        this.rh3CollisionCount = (short) (cptObject2 + 1);
        this.rhEvtProg.compute_TimerEvents();
        this.rhEvtProg.handle_TimerEvents();
        if (this.rhEvtProg.rhEventAlways && (this.rhGameFlags & 16) == 0) {
            this.rhEvtProg.computeEventList(0, null);
        }
        this.rhEvtProg.handle_PushedEvents();
        modif_ChangedObjects();
        eoglList_call();
        destroy_List();
        this.rhEvtProg.rh2CurrentClick = (short) -1;
        this.rhEvtProg.rh3CurrentMenu = 0;
        this.rh4EventCount++;
        this.rh4FakeKey = (short) 0;
        this.rh4VBLDelta--;
        if ((this.rhGameFlags & 16) == 0 && this.rhApp != null && this.rhApp.parentApp == null) {
            screen_Update();
        }
        if (this.rhQuit == 0) {
            return this.rhQuitBis;
        }
        if (this.rhQuit == 1 || this.rhQuit == 2 || this.rhQuit == -2 || this.rhQuit == 3 || this.rhQuit == 100) {
            this.rhEvtProg.handle_GlobalEvents(-65539);
        }
        if (this.pauseEOLCount != -1 && this.rh4EventCount - this.pauseEOLCount < 2) {
            this.pauseEOLCount = -1;
            pause();
        }
        return this.rhQuit;
    }

    public void modif_ChangedObjects() {
        int count = 0;
        CObject[] localObjectList = this.rhObjectList;
        for (CObject pHo : localObjectList) {
            if (pHo != null) {
                count++;
                if ((pHo.hoOEFlags & 560) != 0 && pHo.roc.rcChanged) {
                    pHo.modif();
                    pHo.roc.rcChanged = false;
                }
                if (count >= this.rhNObjects) {
                    return;
                }
            }
        }
    }

    void joyTest(CRunApp app) {
        int[][] ctrlKeys = app.getCtrlKeys();
        for (int i = 0; i < 4; i++) {
            this.rhPlayer[i] = 0;
        }
        for (int k = 0; k < 8; k++) {
            if (app.getKeyState(ctrlKeys[0][k])) {
                byte[] bArr = this.rhPlayer;
                bArr[0] = (byte) (bArr[0] | ((byte) (1 << k)));
            }
        }
    }

    public int getMouseFrameX() {
        return this.rhApp.mouseX + this.rhWindowX;
    }

    public int getMouseFrameY() {
        return this.rhApp.mouseY + this.rhWindowY;
    }

    public void newHandle_Collisions(CObject pHo) {
        CRun cRun;
        CObject pHo2;
        short[] pOiColList;
        int cadran2;
        int chgDir;
        pHo.rom.rmMoveFlag = false;
        pHo.rom.rmEventFlags = (short) 0;
        if ((pHo.hoLimitFlags & 1024) != 0) {
            int cadran1 = quadran_In(pHo.roc.rcOldX1, pHo.roc.rcOldY1, pHo.roc.rcOldX2, pHo.roc.rcOldY2);
            if (cadran1 != 0 && (cadran2 = quadran_In(pHo.hoX - pHo.hoImgXSpot, pHo.hoY - pHo.hoImgYSpot, (pHo.hoX - pHo.hoImgXSpot) + pHo.hoImgWidth, (pHo.hoY - pHo.hoImgYSpot) + pHo.hoImgHeight)) == 0 && (chgDir = cadran1 ^ cadran2) != 0) {
                CRMvt cRMvt = pHo.rom;
                cRMvt.rmEventFlags = (short) (cRMvt.rmEventFlags | 1);
                this.rhEvtProg.rhCurParam0 = chgDir;
                this.rhEvtProg.handle_Event(pHo, (pHo.hoType & 65535) | (-720896));
            }
            int cadran3 = pHo.hoX;
            int cadran = quadran_In(cadran3 - pHo.hoImgXSpot, pHo.hoY - pHo.hoImgYSpot, (pHo.hoX - pHo.hoImgXSpot) + pHo.hoImgWidth, (pHo.hoY - pHo.hoImgYSpot) + pHo.hoImgHeight);
            if ((pHo.rom.rmWrapping & cadran) != 0) {
                boolean oldMoveFlag = pHo.rom.rmMoveFlag;
                if ((cadran & 1) != 0) {
                    pHo.rom.rmMovement.setXPosition(pHo.hoX + this.rhLevelSx);
                } else if ((cadran & 2) != 0) {
                    pHo.rom.rmMovement.setXPosition(pHo.hoX - this.rhLevelSx);
                }
                if ((cadran & 4) != 0) {
                    pHo.rom.rmMovement.setYPosition(pHo.hoY + this.rhLevelSy);
                } else if ((cadran & 8) != 0) {
                    pHo.rom.rmMovement.setYPosition(pHo.hoY - this.rhLevelSy);
                }
                if (pHo.roc.rcMovementType != 9 && pHo.roc.rcMovementType != 14) {
                    pHo.rom.rmMoveFlag = oldMoveFlag;
                }
            }
            int cadran4 = quadran_Out(pHo.roc.rcOldX1, pHo.roc.rcOldY1, pHo.roc.rcOldX2, pHo.roc.rcOldY2);
            if (cadran4 != 15) {
                int cadran5 = quadran_Out(pHo.hoX - pHo.hoImgXSpot, pHo.hoY - pHo.hoImgYSpot, (pHo.hoX - pHo.hoImgXSpot) + pHo.hoImgWidth, (pHo.hoY - pHo.hoImgYSpot) + pHo.hoImgHeight);
                int chgDir2 = (~cadran4) & cadran5;
                if (chgDir2 != 0) {
                    CRMvt cRMvt2 = pHo.rom;
                    cRMvt2.rmEventFlags = (short) (cRMvt2.rmEventFlags | 2);
                    this.rhEvtProg.rhCurParam0 = chgDir2;
                    this.rhEvtProg.handle_Event(pHo, (pHo.hoType & 65535) | (-786432));
                }
            }
        }
        if ((pHo.hoLimitFlags & 512) == 0) {
            cRun = this;
            pHo2 = pHo;
        } else if (pHo.roc.rcMovementType == 9) {
            CMovePlatform platform = (CMovePlatform) pHo.rom.rmMovement;
            platform.mpHandle_Background();
            cRun = this;
            pHo2 = pHo;
        } else {
            cRun = this;
            pHo2 = pHo;
            int cond = cRun.colMask_TestObject_IXY(pHo2, pHo.roc.rcImage, pHo.roc.rcAngle, pHo.roc.rcScaleX, pHo.roc.rcScaleY, pHo.hoX, pHo.hoY, 0, 1);
            if (cond != 0) {
                cRun.rhEvtProg.handle_Event(pHo2, cond);
            }
        }
        if ((pHo2.hoLimitFlags & 128) != 0) {
            if (pHo2.hoOiList == null) {
                pOiColList = null;
            } else {
                short[] pOiColList2 = pHo2.hoOiList.oilColList;
                pOiColList = pOiColList2;
            }
            ArrayList<CObject> cnt = cRun.objectAllCol_IXY(pHo2, pHo2.roc.rcImage, pHo2.roc.rcAngle, pHo2.roc.rcScaleX, pHo2.roc.rcScaleY, pHo2.hoX, pHo2.hoY, pOiColList);
            if (cnt != null) {
                int cnt_size = cnt.size();
                for (int obj = 0; obj < cnt_size; obj++) {
                    CObject pHox = cnt.get(obj);
                    if ((pHox.hoFlags & 1) == 0) {
                        short type = pHo2.hoType;
                        CObject pHo_esi = pHo2;
                        CObject pHo_ebx = pHox;
                        if (pHo_esi.hoType > pHo_ebx.hoType) {
                            pHo_esi = pHox;
                            pHo_ebx = pHo2;
                            type = pHo_esi.hoType;
                        }
                        cRun.rhEvtProg.rhCurParam0 = pHo_ebx.hoOi;
                        cRun.rhEvtProg.rh1stObjectNumber = pHo_ebx.hoNumber;
                        cRun.rhEvtProg.handle_Event(pHo_esi, (-917504) | (type & 65535));
                    }
                }
            }
        }
    }

    public ArrayList<CObject> objectAllCol_IXY(CObject pHo, int newImg, float newAngle, float newScaleX, float newScaleY, int newX, int newY, short[] oilColList) {
        short nOIL;
        short nOIL2;
        ArrayList<CObject> list;
        short nOIL3;
        short[] sArr = oilColList;
        ArrayList<CObject> list2 = null;
        CObject[] localObjectList = this.rhObjectList;
        int i = 0;
        if ((pHo.hoFlags & 36) != 0) {
            if (pHo.roc.rcSprite != null) {
                if (sArr != null) {
                    if (this.rhTempSprColList == null) {
                        this.rhTempSprColList = new ArrayList<>();
                    }
                    for (int i2 = 1; i2 < sArr.length && (nOIL3 = sArr[i2]) >= 0; i2 += 2) {
                        CObjInfo poil = this.rhOiList[nOIL3];
                        if (poil.oilNObjects != 0) {
                            short nObl = poil.oilObject;
                            do {
                                CObject pHo2 = this.rhObjectList[nObl];
                                if ((pHo2.hoOEFlags & 560) != 0 && (pHo2.hoFlags & 1) == 0 && pHo2.hoLayer == pHo.hoLayer && pHo2.roc.rcSprite != null && (pHo2.hoFlags & 1) == 0) {
                                    this.rhTempSprColList.add(pHo2.roc.rcSprite);
                                }
                                nObl = pHo2.hoNumNext;
                            } while (nObl >= 0);
                        }
                    }
                }
                if (sArr == null || this.rhTempSprColList.size() != 0) {
                    list2 = this.spriteGen.spriteCol_TestSprite_All(pHo.roc.rcSprite, newImg, newX - this.rhWindowX, newY - this.rhWindowY, newAngle, newScaleX, newScaleY, 0, sArr == null ? null : this.rhTempSprColList);
                    if (this.rhTempSprColList != null) {
                        this.rhTempSprColList.clear();
                    }
                }
            }
            if ((pHo.hoLimitFlags & 4096) != 0) {
                short oldHoFlags = pHo.hoFlags;
                pHo.hoFlags = (short) (pHo.hoFlags | 8192);
                int rectX1 = newX - pHo.hoImgXSpot;
                int rectX2 = pHo.hoImgWidth + rectX1;
                int rectY1 = newY - pHo.hoImgYSpot;
                int rectY2 = pHo.hoImgHeight + rectY1;
                if (sArr != null) {
                    for (int i3 = 1; i3 < sArr.length && (nOIL2 = sArr[i3]) >= 0; i3 += 2) {
                        CObjInfo poil2 = this.rhOiList[nOIL2];
                        if (poil2.oilNObjects != 0) {
                            short nObl2 = poil2.oilObject;
                            do {
                                CObject pHox = this.rhObjectList[nObl2];
                                if ((pHox.hoFlags & 8229) != 0) {
                                    list = list2;
                                } else {
                                    list = list2;
                                    if (pHox.hoX - pHox.hoImgXSpot <= rectX2 && (pHox.hoX - pHox.hoImgXSpot) + pHox.hoImgWidth >= rectX1 && pHox.hoY - pHox.hoImgYSpot <= rectY2 && (pHox.hoY - pHox.hoImgYSpot) + pHox.hoImgHeight >= rectY1) {
                                        if (list != null) {
                                            list2 = list;
                                        } else {
                                            list2 = new ArrayList<>();
                                        }
                                        list2.add(pHox);
                                    }
                                    nObl2 = pHox.hoNumNext;
                                }
                                list2 = list;
                                nObl2 = pHox.hoNumNext;
                            } while (nObl2 >= 0);
                        }
                    }
                } else {
                    int count = this.rhNObjects;
                    int length = localObjectList.length;
                    while (i < length) {
                        CObject pHox2 = localObjectList[i];
                        if (pHox2 != null) {
                            count--;
                            if ((pHox2.hoFlags & 8229) == 0 && pHox2.hoX - pHox2.hoImgXSpot <= rectX2 && (pHox2.hoX - pHox2.hoImgXSpot) + pHox2.hoImgWidth >= rectX1 && pHox2.hoY - pHox2.hoImgYSpot <= rectY2 && (pHox2.hoY - pHox2.hoImgYSpot) + pHox2.hoImgHeight >= rectY1) {
                                if (list2 == null) {
                                    list2 = new ArrayList<>();
                                }
                                list2.add(pHox2);
                            }
                            if (count == 0) {
                                break;
                            }
                        }
                        i++;
                    }
                }
                pHo.hoFlags = oldHoFlags;
            }
        } else if ((pHo.hoFlags & 8192) == 0) {
            short oldHoFlags2 = pHo.hoFlags;
            pHo.hoFlags = (short) (pHo.hoFlags | 8192);
            int rectX3 = newX - pHo.hoImgXSpot;
            int rectX4 = pHo.hoImgWidth + rectX3;
            int rectY3 = newY - pHo.hoImgYSpot;
            int rectY4 = pHo.hoImgHeight + rectY3;
            if (sArr != null) {
                int i4 = 1;
                while (i4 < sArr.length && (nOIL = sArr[i4]) >= 0) {
                    CObjInfo poil3 = this.rhOiList[nOIL];
                    if (poil3.oilNObjects != 0) {
                        short nObl3 = poil3.oilObject;
                        do {
                            CObject pHox3 = this.rhObjectList[nObl3];
                            if ((pHox3.hoFlags & 8193) == 0 && (pHox3.hoLimitFlags & 256) != 0 && pHox3.hoX - pHox3.hoImgXSpot <= rectX4 && (pHox3.hoX - pHox3.hoImgXSpot) + pHox3.hoImgWidth >= rectX3 && pHox3.hoY - pHox3.hoImgYSpot <= rectY4 && (pHox3.hoY - pHox3.hoImgYSpot) + pHox3.hoImgHeight >= rectY3) {
                                if (list2 == null) {
                                    list2 = new ArrayList<>();
                                }
                                list2.add(pHox3);
                            }
                            nObl3 = pHox3.hoNumNext;
                        } while (nObl3 >= 0);
                    }
                    i4 += 2;
                    sArr = oilColList;
                }
            } else {
                int count2 = this.rhNObjects;
                int length2 = localObjectList.length;
                while (i < length2) {
                    CObject pHox4 = localObjectList[i];
                    if (pHox4 != null) {
                        count2--;
                        if ((pHox4.hoFlags & 8193) == 0 && (pHox4.hoLimitFlags & 256) != 0 && pHox4.hoX - pHox4.hoImgXSpot <= rectX4 && (pHox4.hoX - pHox4.hoImgXSpot) + pHox4.hoImgWidth >= rectX3 && pHox4.hoY - pHox4.hoImgYSpot <= rectY4 && (pHox4.hoY - pHox4.hoImgYSpot) + pHox4.hoImgHeight >= rectY3) {
                            if (list2 == null) {
                                list2 = new ArrayList<>();
                            }
                            list2.add(pHox4);
                        }
                        if (count2 == 0) {
                            break;
                        }
                    }
                    i++;
                }
            }
            pHo.hoFlags = oldHoFlags2;
        }
        return list2;
    }

    public int colMask_TestObject_IXY(CObject pHo, int newImg, float newAngle, float newScaleX, float newScaleY, int newX, int newY, int htfoot, int plan) {
        int x = newX - this.rhWindowX;
        int y = newY - this.rhWindowY;
        boolean bSprite = false;
        if ((pHo.hoFlags & 36) != 0 && (pHo.ros.rsCreaFlags & 256) == 0) {
            bSprite = true;
        }
        if (bSprite) {
            CSprite pSpr = pHo.roc.rcSprite;
            if (pSpr == null || !this.rhFrame.bkdCol_TestSprite(pSpr, newImg, x, y, newAngle, newScaleX, newScaleY, htfoot, plan)) {
                return 0;
            }
            int res = (pHo.hoType & 65535) | (-851968);
            return res;
        }
        int x2 = x - pHo.hoImgXSpot;
        int y2 = y - pHo.hoImgYSpot;
        if (htfoot != 0) {
            if (!this.rhFrame.bkdCol_TestRect(x2, (y2 + pHo.hoImgHeight) - htfoot, pHo.hoImgWidth, htfoot, pHo.hoLayer, plan)) {
                return 0;
            }
            int res2 = (pHo.hoType & 65535) | (-851968);
            return res2;
        }
        if (!this.rhFrame.bkdCol_TestRect(x2, y2, pHo.hoImgWidth, pHo.hoImgHeight, pHo.hoLayer, plan)) {
            return 0;
        }
        int res3 = (pHo.hoType & 65535) | (-851968);
        return res3;
    }

    public int quadran_Out(int x1, int y1, int x2, int y2) {
        int cadran = 0;
        if (x1 < 0) {
            cadran = 0 | 1;
        }
        if (y1 < 0) {
            cadran |= 4;
        }
        if (x2 > this.rhLevelSx) {
            cadran |= 2;
        }
        if (y2 > this.rhLevelSy) {
            cadran |= 8;
        }
        return this.Table_InOut[cadran];
    }

    public int quadran_In(int x1, int y1, int x2, int y2) {
        int cadran = 15;
        if (x1 < this.rhLevelSx) {
            cadran = 15 & (-3);
        }
        if (y1 < this.rhLevelSy) {
            cadran &= -9;
        }
        if (x2 > 0) {
            cadran &= -2;
        }
        if (y2 > 0) {
            cadran &= -5;
        }
        return this.Table_InOut[cadran];
    }

    public int random(short wMax) {
        int iMax = wMax & 65535;
        int calcul = ((this.rh3Graine * 31415) + 1) & 65535;
        this.rh3Graine = calcul;
        return 65535 & ((calcul * iMax) >>> 16);
    }

    public int get_Direction(int dir) {
        if (dir == 0 || dir == -1) {
            return random((short) 32);
        }
        int found = 0;
        int count = 0;
        int dirShift = dir;
        for (int loop = 0; loop < 32; loop++) {
            if ((dirShift & 1) != 0) {
                count++;
                found = loop;
            }
            dirShift >>>= 1;
        }
        if (count == 1) {
            return found;
        }
        int count2 = random((short) count);
        int dirShift2 = dir;
        for (int loop2 = 0; loop2 < 32; loop2++) {
            if ((dirShift2 & 1) != 0 && (count2 = count2 - 1) < 0) {
                return loop2;
            }
            dirShift2 >>>= 1;
        }
        return 0;
    }

    public CValue get_EventExpressionAny(CParamExpression pExp) {
        this.rh4Tokens = pExp.tokens;
        this.rh4CurToken = 0;
        return new CValue(getExpression());
    }

    public CValue get_EventExpressionAny_WithoutNewValue(CParamExpression pExp) {
        this.rh4Tokens = pExp.tokens;
        this.rh4CurToken = 0;
        return getExpression();
    }

    public int get_EventExpressionInt(CParamExpression pExp) {
        this.rh4Tokens = pExp.tokens;
        this.rh4CurToken = 0;
        return getExpression().getInt();
    }

    public double get_EventExpressionDouble(CParamExpression pExp) {
        this.rh4Tokens = pExp.tokens;
        this.rh4CurToken = 0;
        return getExpression().getDouble();
    }

    public String get_EventExpressionString(CParamExpression pExp) {
        this.rh4Tokens = pExp.tokens;
        this.rh4CurToken = 0;
        return getExpression().getString();
    }

    public String get_EventExpressionStringLowercase(CParamExpression pExp) {
        if (pExp.tokens.length == 2 && (pExp.tokens[0] instanceof EXP_STRING)) {
            return ((EXP_STRING) pExp.tokens[0]).getLowercase();
        }
        return get_EventExpressionString(pExp).toLowerCase();
    }

    public int get_ExpressionInt() {
        return getExpression().getInt();
    }

    public double get_ExpressionDouble() {
        return getExpression().getDouble();
    }

    public String get_ExpressionString() {
        return getExpression().getString();
    }

    public CValue get_ExpressionAny() {
        return new CValue(getExpression());
    }

    public void evaluateAsLowercase(CExp token) {
        if (token instanceof EXP_STRING) {
            ((EXP_STRING) token).evaluateAsLowercase(this);
            return;
        }
        token.evaluate(this);
        CValue currentResult = this.rh4Results[this.rh4PosPile];
        if (currentResult.type == 2) {
            currentResult.forceString(currentResult.getString().toLowerCase());
        }
    }

    public String get_ExpressionStringLowercase() {
        int pileStart = this.rh4PosPile;
        this.rh4Operators[this.rh4PosPile] = this.rh4OpeNull;
        do {
            this.rh4PosPile++;
            this.bOperande = true;
            evaluateAsLowercase(this.rh4Tokens[this.rh4CurToken]);
            this.bOperande = false;
            this.rh4CurToken++;
            while (true) {
                CExp ope = this.rh4Tokens[this.rh4CurToken];
                if (ope.code > 0 && ope.code < 1310720) {
                    if (ope.code > this.rh4Operators[this.rh4PosPile - 1].code) {
                        this.rh4Operators[this.rh4PosPile] = ope;
                        this.rh4CurToken++;
                        this.rh4PosPile++;
                        this.bOperande = true;
                        evaluateAsLowercase(this.rh4Tokens[this.rh4CurToken]);
                        this.bOperande = false;
                        this.rh4CurToken++;
                    } else {
                        this.rh4PosPile--;
                        evaluateAsLowercase(this.rh4Operators[this.rh4PosPile]);
                    }
                } else {
                    this.rh4PosPile--;
                    if (this.rh4PosPile == pileStart) {
                        break;
                    }
                    evaluateAsLowercase(this.rh4Operators[this.rh4PosPile]);
                }
            }
        } while (this.rh4PosPile > pileStart + 1);
        return this.rh4Results[pileStart + 1].getString();
    }

    public CValue getExpression() {
        int pileStart = this.rh4PosPile;
        this.rh4Operators[this.rh4PosPile] = this.rh4OpeNull;
        do {
            this.rh4PosPile++;
            this.bOperande = true;
            this.rh4Tokens[this.rh4CurToken].evaluate(this);
            this.bOperande = false;
            this.rh4CurToken++;
            while (true) {
                CExp ope = this.rh4Tokens[this.rh4CurToken];
                if (ope.code > 0 && ope.code < 1310720) {
                    if (ope.code > this.rh4Operators[this.rh4PosPile - 1].code) {
                        this.rh4Operators[this.rh4PosPile] = ope;
                        this.rh4CurToken++;
                        this.rh4PosPile++;
                        this.bOperande = true;
                        this.rh4Tokens[this.rh4CurToken].evaluate(this);
                        this.bOperande = false;
                        this.rh4CurToken++;
                    } else {
                        this.rh4PosPile--;
                        this.rh4Operators[this.rh4PosPile].evaluate(this);
                    }
                } else {
                    this.rh4PosPile--;
                    if (this.rh4PosPile == pileStart) {
                        break;
                    }
                    this.rh4Operators[this.rh4PosPile].evaluate(this);
                }
            }
        } while (this.rh4PosPile > pileStart + 1);
        return this.rh4Results[pileStart + 1];
    }

    public CValue getPreviousResult() {
        return this.rh4Results[this.rh4PosPile - 1];
    }

    public CValue getNextResult() {
        return this.rh4Results[this.rh4PosPile + 1];
    }

    public static boolean compareTo(CValue pValue1, CValue pValue2, short comp) {
        switch (comp) {
            case 0:
                return pValue1.equal(pValue2);
            case 1:
                return pValue1.notEqual(pValue2);
            case 2:
                return pValue1.lower(pValue2);
            case 3:
                return pValue1.lowerThan(pValue2);
            case 4:
                return pValue1.greater(pValue2);
            case 5:
                return pValue1.greaterThan(pValue2);
            default:
                return false;
        }
    }

    public static boolean compareTer(int value1, int value2, short comparaison) {
        switch (comparaison) {
            case 0:
                return value1 == value2;
            case 1:
                return value1 != value2;
            case 2:
                return value1 <= value2;
            case 3:
                return value1 < value2;
            case 4:
                return value1 >= value2;
            case 5:
                return value1 > value2;
            default:
                return false;
        }
    }

    public static boolean compareTerFloat(float value1, float value2, short comparaison) {
        switch (comparaison) {
            case 0:
                return value1 == value2;
            case 1:
                return value1 != value2;
            case 2:
                return value1 <= value2;
            case 3:
                return value1 < value2;
            case 4:
                return value1 >= value2;
            case 5:
                return value1 > value2;
            default:
                return false;
        }
    }

    public static boolean compareIntTo(int value, CValue pValue2, short comp) {
        switch (comp) {
            case 0:
                return pValue2.equal(value);
            case 1:
                return pValue2.notEqual(value);
            case 2:
                return pValue2.greater(value);
            case 3:
                return pValue2.greaterThan(value);
            case 4:
                return pValue2.lower(value);
            case 5:
                return pValue2.lowerThan(value);
            default:
                return false;
        }
    }

    public static boolean compareToInt(CValue pValue1, int value2, short comp) {
        switch (comp) {
            case 0:
                return pValue1.equal(value2);
            case 1:
                return pValue1.notEqual(value2);
            case 2:
                return pValue1.lower(value2);
            case 3:
                return pValue1.lowerThan(value2);
            case 4:
                return pValue1.greater(value2);
            case 5:
                return pValue1.greaterThan(value2);
            default:
                return false;
        }
    }

    public static boolean compareToDouble(CValue pValue1, double value2, short comp) {
        switch (comp) {
            case 0:
                return pValue1.equal(value2);
            case 1:
                return pValue1.notEqual(value2);
            case 2:
                return pValue1.lower(value2);
            case 3:
                return pValue1.lowerThan(value2);
            case 4:
                return pValue1.greater(value2);
            case 5:
                return pValue1.greaterThan(value2);
            default:
                return false;
        }
    }

    public static boolean compareStringToString(String str1, String str2, short comp) {
        int cmpResult = str1.compareTo(str2);
        switch (comp) {
            case 0:
                return cmpResult == 0;
            case 1:
                return cmpResult != 0;
            case 2:
                return cmpResult <= 0;
            case 3:
                return cmpResult < 0;
            case 4:
                return cmpResult >= 0;
            case 5:
                return cmpResult > 0;
            default:
                return false;
        }
    }

    public void update_PlayerObjects(int joueur, short type, int value) {
        int joueur2 = joueur + 1;
        int count = 0;
        for (int no = 0; no < this.rhNObjects; no++) {
            while (this.rhObjectList[count] == null) {
                count++;
            }
            CObject pHo = this.rhObjectList[count];
            if (pHo.hoType == type) {
                switch (type) {
                    case 5:
                        CScore pScore = (CScore) pHo;
                        if (pScore.rsPlayer == joueur2) {
                            pScore.rsValue.forceInt(value);
                        }
                        break;
                    case 6:
                        CLives pLife = (CLives) pHo;
                        if (pLife.rsPlayer == joueur2) {
                            pLife.rsValue.forceInt(value);
                        }
                        break;
                }
                pHo.roc.rcChanged = true;
                pHo.modif();
            }
            count++;
        }
    }

    public void actPla_FinishLives(int joueur, int live) {
        int joueur2;
        int[] lives = this.rhApp.getLives();
        if (live == lives[joueur]) {
            return;
        }
        if (live != 0 || lives[joueur] == 0) {
            joueur2 = joueur;
        } else {
            joueur2 = joueur;
            this.rhEvtProg.push_Event(0, -262151, joueur2, null, (short) joueur);
        }
        lives[joueur2] = live;
        update_PlayerObjects(joueur2, (short) 6, live);
    }

    public boolean getMouseOnObjectsEDX(short oiList, boolean nega) {
        boolean z;
        boolean z2;
        CObject pHo = this.rhEvtProg.evt_FirstObject(oiList);
        boolean z3 = false;
        boolean z4 = true;
        if (pHo == null) {
            return nega;
        }
        int cpt = this.rhEvtProg.evtNSelectedObjects;
        int x = this.rhApp.mouseX;
        int y = this.rhApp.mouseY;
        ArrayList<CObject> list = new ArrayList<>();
        CSprite curSpr = this.spriteGen.spriteCol_TestPoint(null, (short) -1, x, y, 0);
        while (curSpr != null) {
            CObject pHoFound = curSpr.sprExtraInfo;
            if ((pHoFound.hoFlags & 1) == 0) {
                list.add(pHoFound);
            }
            curSpr = this.spriteGen.spriteCol_TestPoint(curSpr, (short) -1, x, y, 0);
        }
        int count = 0;
        int no = 0;
        while (no < this.rhNObjects) {
            while (this.rhObjectList[count] == null) {
                count++;
            }
            CObject pHoFound2 = this.rhObjectList[count];
            count++;
            if ((pHoFound2.hoFlags & 8196) == 0) {
                int x1 = (pHoFound2.hoX - this.rhWindowX) - pHoFound2.hoImgXSpot;
                int x2 = pHoFound2.hoImgWidth + x1;
                z = z3;
                int y1 = (pHoFound2.hoY - this.rhWindowY) - pHoFound2.hoImgYSpot;
                int y2 = pHoFound2.hoImgHeight + y1;
                if (x < x1 || x >= x2 || y < y1 || y >= y2) {
                    z2 = z4;
                } else {
                    z2 = z4;
                    if ((pHoFound2.hoFlags & 1) == 0) {
                        list.add(pHoFound2);
                    }
                }
            } else {
                z = z3;
                z2 = z4;
            }
            no++;
            z3 = z;
            z4 = z2;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        if (list.size() == 0) {
            if (nega) {
                return z6;
            }
            return z5;
        }
        if (!nega) {
            do {
                int list_size = list.size();
                int count2 = 0;
                while (count2 < list_size) {
                    CObject pHoFound3 = list.get(count2);
                    if (pHoFound3 == pHo) {
                        break;
                    }
                    count2++;
                }
                if (count2 == list.size()) {
                    cpt--;
                    this.rhEvtProg.evt_DeleteCurrentObject();
                }
                pHo = this.rhEvtProg.evt_NextObject();
            } while (pHo != null);
            return cpt != 0 ? z6 : z5;
        }
        do {
            int list_size2 = list.size();
            for (int count3 = 0; count3 < list_size2; count3++) {
                CObject pHoFound4 = list.get(count3);
                if (pHoFound4 == pHo) {
                    return z5;
                }
            }
            pHo = this.rhEvtProg.evt_NextObject();
        } while (pHo != null);
        return z6;
    }

    public int txtDisplay(CEvent pe, short oi, int txtNumber) {
        PARAM_CREATE pEvp = (PARAM_CREATE) pe.evtParams[0];
        CPositionInfo pInfo = new CPositionInfo();
        if (pEvp.read_Position(this, 16, pInfo)) {
            int count = 0;
            CObject[] localObjectList = this.rhObjectList;
            for (CObject pHo : localObjectList) {
                if (pHo != null) {
                    count++;
                    if (pHo.hoType == 3 && pHo.hoOi == oi && pHo.hoX == pInfo.x && pHo.hoY == pInfo.y) {
                        pHo.ros.obShow();
                        pHo.hoFlags = (short) (pHo.hoFlags & (-8193));
                        CText pText = (CText) pHo;
                        pText.rsMini = -2;
                        pText.txtChange(txtNumber);
                        pHo.roc.rcChanged = true;
                        pHo.display();
                        pHo.ros.rsFlash = 0;
                        CRSpr cRSpr = pHo.ros;
                        cRSpr.rsFlags = (short) (cRSpr.rsFlags | 32);
                        return pHo.hoNumber;
                    }
                    if (count >= this.rhNObjects) {
                        break;
                    }
                }
            }
            int num = f_CreateObject((short) -1, oi, pInfo.x, pInfo.y, 0, (short) 0, this.rhFrame.nLayers - 1, -1);
            if (num >= 0) {
                ((CText) this.rhObjectList[num]).txtChange(txtNumber);
                return num;
            }
            return -1;
        }
        return -1;
    }

    public int txtDoDisplay(CEvent pe, int txtNumber) {
        short noi;
        if (pe.evtOiList >= 0) {
            return txtDisplay(pe, pe.evtOi, txtNumber);
        }
        if (pe.evtOiList == -1) {
            return -1;
        }
        int qoi = pe.evtOiList & 32767;
        CQualToOiList qoil = this.rhEvtProg.qualToOiList[qoi];
        for (int count = 0; count < qoil.qoiList.length && (noi = qoil.qoiList[count]) >= 0; count += 2) {
            txtDisplay(pe, noi, txtNumber);
        }
        return -1;
    }

    public static CFontInfo getObjectFont(CObject hoPtr) {
        CFontInfo info = null;
        if (hoPtr.hoType >= 32) {
            CExtension e = (CExtension) hoPtr;
            info = e.ext.getRunObjectFont();
        } else {
            switch (hoPtr.hoType) {
                case 3:
                    CText pText = (CText) hoPtr;
                    info = pText.getFont();
                    break;
                case 5:
                    CScore pScore = (CScore) hoPtr;
                    info = pScore.getFont();
                    break;
                case 6:
                    CLives pLives = (CLives) hoPtr;
                    info = pLives.getFont();
                    break;
                case 7:
                    CCounter pCounter = (CCounter) hoPtr;
                    info = pCounter.getFont();
                    break;
            }
        }
        if (info == null) {
            CFontInfo info2 = new CFontInfo();
            return info2;
        }
        return info;
    }

    public static void setObjectFont(CObject hoPtr, CFontInfo pLf, CRect pNewSize) {
        if (hoPtr.hoType >= 32) {
            CExtension e = (CExtension) hoPtr;
            e.ext.setRunObjectFont(pLf, pNewSize);
            return;
        }
        switch (hoPtr.hoType) {
            case 3:
                CText pText = (CText) hoPtr;
                pText.setFont(pLf, pNewSize);
                break;
            case 5:
                CScore pScore = (CScore) hoPtr;
                pScore.setFont(pLf, pNewSize);
                break;
            case 6:
                CLives pLives = (CLives) hoPtr;
                pLives.setFont(pLf, pNewSize);
                break;
            case 7:
                CCounter pCounter = (CCounter) hoPtr;
                pCounter.setFont(pLf, pNewSize);
                break;
        }
    }

    public static int getObjectTextColor(CObject hoPtr) {
        if (hoPtr.hoType >= 32) {
            CExtension e = (CExtension) hoPtr;
            return e.ext.getRunObjectTextColor();
        }
        switch (hoPtr.hoType) {
            case 3:
                CText pText = (CText) hoPtr;
                return pText.getFontColor();
            case 4:
            default:
                return 0;
            case 5:
                CScore pScore = (CScore) hoPtr;
                return pScore.getFontColor();
            case 6:
                CLives pLives = (CLives) hoPtr;
                return pLives.getFontColor();
            case 7:
                CCounter pCounter = (CCounter) hoPtr;
                return pCounter.getFontColor();
        }
    }

    public static void setObjectTextColor(CObject hoPtr, int rgb) {
        if (hoPtr.hoType >= 32) {
            CExtension e = (CExtension) hoPtr;
            e.ext.setRunObjectTextColor(rgb);
            return;
        }
        switch (hoPtr.hoType) {
            case 3:
                CText pText = (CText) hoPtr;
                pText.setFontColor(rgb);
                break;
            case 5:
                CScore pScore = (CScore) hoPtr;
                pScore.setFontColor(rgb);
                break;
            case 6:
                CLives pLives = (CLives) hoPtr;
                pLives.setFontColor(rgb);
                break;
            case 7:
                CCounter pCounter = (CCounter) hoPtr;
                pCounter.setFontColor(rgb);
                break;
        }
    }

    public static void setXPosition(CObject hoPtr, int x) {
        if (hoPtr.rom != null) {
            hoPtr.rom.rmMovement.setXPosition(x);
            return;
        }
        if (hoPtr.hoX != x) {
            hoPtr.hoX = x;
            if (hoPtr.roc != null) {
                hoPtr.roc.rcChanged = true;
                hoPtr.roc.rcCheckCollides = true;
            }
        }
    }

    public static void setYPosition(CObject hoPtr, int y) {
        if (hoPtr.rom != null) {
            hoPtr.rom.rmMovement.setYPosition(y);
            return;
        }
        if (hoPtr.hoY != y) {
            hoPtr.hoY = y;
            if (hoPtr.roc != null) {
                hoPtr.roc.rcChanged = true;
                hoPtr.roc.rcCheckCollides = true;
            }
        }
    }

    public static int get_DirFromPente(int x, int y) {
        if (x == 0) {
            if (y < 0) {
                return 8;
            }
            return 24;
        }
        if (y == 0) {
            if (x >= 0) {
                return 0;
            }
            return 16;
        }
        boolean flagX = false;
        boolean flagY = false;
        if (x < 0) {
            flagX = true;
            x = -x;
        }
        if (y < 0) {
            flagY = true;
            y = -y;
        }
        int d = (x * 256) / y;
        int index = 0;
        while (d < CMove.CosSurSin32[index]) {
            index += 2;
        }
        int dir = CMove.CosSurSin32[index + 1];
        if (flagY) {
            dir = ((-dir) + 32) & 31;
        }
        if (flagX) {
            return (((-((dir - 8) & 31)) & 31) + 8) & 31;
        }
        return dir;
    }

    public void init_Disappear(CObject hoPtr) {
        if ((hoPtr.hoOEFlags & 32) != 0 && hoPtr.roa.anim_Exist(4)) {
            if (hoPtr.roc.rcSprite != null) {
                hoPtr.roc.rcSprite.setSpriteColFlag(0);
            }
            if (hoPtr.rom != null) {
                hoPtr.rom.initSimple(hoPtr, 11, false);
                hoPtr.roc.rcSpeed = 0;
            }
            hoPtr.roa.animation_Force(4);
            hoPtr.roa.animation_OneLoop();
            return;
        }
        hoPtr.hoCallRoutine = false;
        destroy_Add(hoPtr.hoNumber);
    }

    public CExtStorage getStorage(int id) {
        if (this.rhApp.extensionStorage != null) {
            int rhApp_extensionStorage_size = this.rhApp.extensionStorage.size();
            for (int n = 0; n < rhApp_extensionStorage_size; n++) {
                CExtStorage e = this.rhApp.extensionStorage.get(n);
                if (e.id == id) {
                    return e;
                }
            }
            return null;
        }
        return null;
    }

    public void delStorage(int id) {
        if (this.rhApp.extensionStorage != null) {
            int rhApp_extensionStorage_size = this.rhApp.extensionStorage.size();
            int n = 0;
            while (n < rhApp_extensionStorage_size) {
                CExtStorage e = this.rhApp.extensionStorage.get(n);
                if (e.id == id) {
                    this.rhApp.extensionStorage.remove(n);
                    rhApp_extensionStorage_size = this.rhApp.extensionStorage.size();
                    n--;
                }
                n++;
            }
        }
    }

    public void addStorage(CExtStorage data, int id) {
        CExtStorage e = getStorage(id);
        if (e == null) {
            if (this.rhApp.extensionStorage == null) {
                this.rhApp.extensionStorage = new ArrayList<>();
            }
            data.id = id;
            this.rhApp.extensionStorage.add(data);
        }
    }

    public boolean isMouseOn() {
        return true;
    }

    public static void objectHide(CObject pHo) {
        if (pHo.ros != null) {
            pHo.ros.obHide();
            CRSpr cRSpr = pHo.ros;
            cRSpr.rsFlags = (short) (cRSpr.rsFlags & (-33));
            pHo.ros.rsFlash = 0;
        }
    }

    public static void objectShow(CObject pHo) {
        if (pHo.ros != null) {
            pHo.ros.obShow();
            CRSpr cRSpr = pHo.ros;
            cRSpr.rsFlags = (short) (cRSpr.rsFlags | 32);
            pHo.ros.rsFlash = 0;
        }
    }

    public void setFrameRate(int value) {
        if (value >= 1 && value <= 1000) {
            CRunApp app = this.rhApp;
            while (app.parentApp != null) {
                app = app.parentApp;
            }
            app.gaFrameRate = value;
            app.refTime = System.currentTimeMillis() - ((long) ((int) ((((double) this.rhVBLOld) * 1000.0d) / ((double) app.gaFrameRate))));
            MMFRuntime.inst.setFrameRate(value);
        }
    }

    public int getRGBAt(CObject hoPtr, int x, int y) {
        CImage image;
        if (hoPtr.roc.rcImage == -1 || (image = this.rhApp.imageBank.getImageFromHandle(hoPtr.roc.rcImage)) == null) {
            return 0;
        }
        int rgb = image.getPixel(x, y);
        return rgb;
    }

    public String getTempPath() {
        return MMFRuntime.inst.getCacheDir().getAbsolutePath();
    }

    public void reinitDisplay() {
        if (SurfaceView.hasSurface) {
            SurfaceView.inst.makeCurrentIfNecessary();
        } else if (SurfaceView.inst.eglSurface == null) {
            Log.Log("No Surface from pause ...");
        }
        if (this.rhApp.joystick != null) {
            this.rhApp.joystick.loadImages();
        }
        this.rhApp.imageBank.load();
        if (this.rhNObjects != 0) {
            int cptObject = this.rhNObjects;
            for (CObject hoPtr : this.rhObjectList) {
                if (hoPtr != null) {
                    hoPtr.reinitDisplay();
                    cptObject--;
                    if (cptObject == 0) {
                        return;
                    }
                }
            }
        }
    }

    public int getDir(CObject hoPtr) {
        if (hoPtr.rom != null) {
            return hoPtr.rom.rmMovement.getDir();
        }
        return hoPtr.roc.rcDir;
    }

    public void CreateBodies() {
        CRunBaseParent pBase = GetBase();
        if (pBase == null) {
            return;
        }
        int nObjects = this.rhNObjects;
        CObject[] localObjectList = this.rhObjectList;
        for (CObject pHo : localObjectList) {
            if (pHo != null) {
                nObjects--;
                if (pHo.hoType >= 32 && (pHo.hoCommon.ocIdentifier == 1110591041 || pHo.hoCommon.ocIdentifier == 1110594637 || pHo.hoCommon.ocIdentifier == 1110600435 || pHo.hoCommon.ocIdentifier == 1110634490 || pHo.hoCommon.ocIdentifier == 1110874198 || pHo.hoCommon.ocIdentifier == 1110590791)) {
                    CRunBaseParent pBaseParent = (CRunBaseParent) ((CExtension) pHo).ext;
                    pBaseParent.rStartObject();
                }
                if (nObjects == 0) {
                    break;
                }
            }
        }
        int nObjects2 = this.rhNObjects;
        for (CObject pHo2 : localObjectList) {
            if (pHo2 != null) {
                nObjects2--;
                if ((pHo2.hoOEFlags & 16) != 0) {
                    Boolean flag = false;
                    if (pHo2.roc.rcMovementType == 14) {
                        CMoveDefExtension mvPtr = (CMoveDefExtension) pHo2.hoCommon.ocMovements.moveList[pHo2.rom.rmMvtNum];
                        if (mvPtr.isPhysics) {
                            CMoveExtension pMoveExtension = (CMoveExtension) pHo2.rom.rmMovement;
                            CRunMBase pRunMBase = (CRunMBase) pMoveExtension.movement;
                            pRunMBase.CreateBody();
                            flag = true;
                        }
                    }
                    if (!flag.booleanValue() && pHo2.hoType == 2) {
                        pBase.rAddNormalObject(pHo2);
                    }
                }
                if (nObjects2 == 0) {
                    break;
                }
            }
        }
        int nObjects3 = this.rhNObjects;
        for (CObject pHo3 : localObjectList) {
            if (pHo3 != null) {
                nObjects3--;
                if ((pHo3.hoOEFlags & 16) != 0 && pHo3.roc.rcMovementType == 14) {
                    CMoveDefExtension mvPtr2 = (CMoveDefExtension) pHo3.hoCommon.ocMovements.moveList[pHo3.rom.rmMvtNum];
                    if (mvPtr2.isPhysics) {
                        CMoveExtension pMoveExtension2 = (CMoveExtension) pHo3.rom.rmMovement;
                        CRunMBase pRunMBase2 = (CRunMBase) pMoveExtension2.movement;
                        pRunMBase2.CreateJoint();
                    }
                }
                if (nObjects3 == 0) {
                    return;
                }
            }
        }
    }

    public CRunBaseParent GetBase() {
        if (!this.rh4Box2DSearched.booleanValue()) {
            this.rh4Box2DSearched = true;
            this.rh4Box2DBase = null;
            int nObjects = this.rhNObjects;
            CObject[] localObjectList = this.rhObjectList;
            for (CObject pHo : localObjectList) {
                if (pHo != null) {
                    nObjects--;
                    if (pHo.hoType >= 32 && pHo.hoCommon.ocIdentifier == 1110590791) {
                        this.rh4Box2DBase = (CRunBaseParent) ((CExtension) pHo).ext;
                        break;
                    }
                    if (nObjects == 0) {
                        break;
                    }
                }
            }
        }
        return this.rh4Box2DBase;
    }

    public CRunMBase GetMBase(CObject pHo) {
        if (this.rh4Box2DObject.booleanValue() && pHo != null && (pHo.hoFlags & 1) == 0 && (pHo.hoOEFlags & 16) != 0 && pHo.roc.rcMovementType == 14) {
            CMoveDefExtension mvPtr = (CMoveDefExtension) pHo.hoCommon.ocMovements.moveList[pHo.rom.rmMvtNum];
            if (mvPtr.isPhysics) {
                return (CRunMBase) ((CMoveExtension) pHo.rom.rmMovement).movement;
            }
            return null;
        }
        return null;
    }
}
