package Application;

import Actions.CAct;
import Banks.CEffectBank;
import Banks.CFontBank;
import Banks.CImageBank;
import Banks.CImageShape;
import Banks.CMusicBank;
import Banks.CSoundBank;
import Expressions.CValue;
import Extensions.CExtLoader;
import Extensions.CExtStorage;
import Extensions.CRunAndroid;
import Extensions.CRunFIRETV;
import Extensions.CRunNEXUSTV;
import Extensions.CRunOUYA;
import Frame.CLayer;
import OI.COI;
import OI.COIList;
import Objects.CCCA;
import OpenGL.GLRenderer;
import RunLoop.CRun;
import RunLoop.CSaveGlobal;
import Runtime.CTouchManager;
import Runtime.ControlView;
import Runtime.ITouchAware;
import Runtime.Log;
import Runtime.MMFRuntime;
import Runtime.MainView;
import Runtime.SurfaceView;
import Services.CChunk;
import Services.CFile;
import Services.CServices;
import Sprites.CColMask;
import Sprites.CMask;
import Transitions.CTransitionManager;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.view.MenuItem;
import android.view.View;
import android.webkit.URLUtil;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.content.FileProvider;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes4.dex */
public class CRunApp implements ITouchAware {
    public static final int AH2OPT2_ANDROID_ENABLELOADONCALL = 1;
    public static final int AH2OPT2_PREMULTIPLIEDIMAGES = 8;
    public static final int AH2OPT2_SELECTDELETEDOBJECTSINCHILDEVENTS = 4;
    public static final int AH2OPT2_WINDOWSLIKEBOXCOLLISIONS = 2;
    public static final int AH2OPT_ANTIALIASED = 4096;
    public static final int AH2OPT_AUTOEND = 1024;
    public static final int AH2OPT_CRASHREPORTING = 8192;
    public static final int AH2OPT_DESTROYIFNOINACTIVATE = 67108864;
    public static final int AH2OPT_DISABLEBACKBUTTON = 2048;
    public static final int AH2OPT_ENABLEAD = 256;
    public static final int AH2OPT_GLOBALREFRESH = 8;
    public static final int AH2OPT_KEEPSCREENRATIO = 1;
    public static final int AH2OPT_KEYBOVERAPPWINDOW = 2097152;
    public static final int AH2OPT_OPENGL1 = 65536;
    public static final int AH2OPT_OPENGL30 = 131072;
    public static final int AH2OPT_OPENGL31 = 262144;
    public static final int AH2OPT_REQUIREGPU = 16384;
    public static final int AH2OPT_STATUSLINE = 64;
    public static final int AH2OPT_SYSTEMFONT = 524288;
    public static final short ARF_INGAMELOOP = 4;
    public static final short CTRLTYPE_JOY1 = 1;
    public static final short CTRLTYPE_JOY2 = 2;
    public static final short CTRLTYPE_JOY3 = 3;
    public static final short CTRLTYPE_JOY4 = 4;
    public static final short CTRLTYPE_KEYBOARD = 5;
    public static final short CTRLTYPE_MOUSE = 0;
    public static final int DISPLAY_APPLET = 4;
    public static final int DISPLAY_FULLSCREEN = 2;
    public static final int DISPLAY_PANEL = 3;
    public static final int DISPLAY_SWING = 1;
    public static final int DISPLAY_WINDOW = 0;
    public static final int DOUBLECLICKTIME = 200;
    public static final int FILEINFO_APPNAME = 4;
    public static final int FILEINFO_DIR = 1;
    public static final int FILEINFO_DRIVE = 0;
    public static final int FILEINFO_PATH = 3;
    public static final int FILEINFO_TEMPPATH = 2;
    public static final short GANF_DISABLE_CLOSE = 512;
    public static final short GANF_DONOTCENTERFRAME = 128;
    public static final short GANF_HIDDENATSTART = 1024;
    public static final short GANF_MDI = 16384;
    public static final short GANF_NOTHICKFRAME = 64;
    public static final short GANF_RUNFRAME = 4;
    public static final short GANF_SAMPLESEVENIFNOTFOCUS = 8;
    public static final short GANF_SAMPLESOVERFRAMES = 1;
    public static final short GAOF_JAVAAPPLET = 8192;
    public static final short GAOF_JAVASWING = 4096;
    public static final short GA_FULLSCREENATSTART = 2048;
    public static final short GA_MAXIMISE = 512;
    public static final short GA_MENUBAR = 256;
    public static final short GA_MENUHIDDEN = 128;
    public static final short GA_MIX = 1024;
    public static final short GA_NOHEADING = 2;
    public static final short GA_SPEEDINDEPENDANT = 8;
    public static final short GA_STRETCH = 16;
    public static final short MAX_KEY = 8;
    public static final short MAX_PLAYER = 4;
    public static final int RUNTIME_CM = 1;
    public static final short RUNTIME_VERSION = 770;
    public static final short SL_ENDFRAME = 5;
    public static final short SL_FRAMEFADEINLOOP = 2;
    public static final short SL_FRAMEFADEOUTLOOP = 4;
    public static final short SL_FRAMELOOP = 3;
    public static final short SL_PRELOAD = 7;
    public static final short SL_QUIT = 6;
    public static final short SL_RESTART = 0;
    public static final short SL_STARTFRAME = 1;
    public static final short VIEWMODE_ADJUSTWINDOW = 1;
    public static final short VIEWMODE_CENTER = 0;
    public static final short VIEWMODE_FITINSIDE_ADJUSTWINDOW = 3;
    public static final short VIEWMODE_FITINSIDE_BORDERS = 2;
    public static final short VIEWMODE_FITOUTSIDE = 4;
    public static final short VIEWMODE_SQUARE = 6;
    public static final short VIEWMODE_SQUARE_ADJUSTWINDOW = 7;
    public static final short VIEWMODE_STRETCH = 5;
    public COIList OIList;
    public int absoluteX;
    public int absoluteY;
    public MenuEntry[] androidMenu;
    public Set<CRunAndroid> androidObjects;
    public String appName;
    public int appRunningState;
    public boolean bZoom;
    public int codePage;
    public ControlView controlView;
    public int currentFrame;
    public int cx;
    public int cy;
    public CEffectBank effectBank;
    public Set<CRunFIRETV> firetvObjects;
    public CMask firstMask;
    public CFontBank fontBank;
    public short[] frameHandleToIndex;
    public short frameMaxHandle;
    public long[] frameOffsets;
    public ArrayList<String> gStrings;
    public ArrayList<CValue> gValues;
    public int gaAppBorderColour;
    public int gaBorderColour;
    public int gaCxWin;
    public int gaCyWin;
    public short gaFlags;
    public int gaFrameRate;
    public int gaLivesInit;
    public byte gaMDIWindowMenu;
    public short gaMode;
    public int gaNbFrames;
    public short gaNewFlags;
    public short gaOtherFlags;
    public int gaScoreInit;
    public String[] globalStringsInit;
    public int[] globalValuesInit;
    public byte[] globalValuesInitTypes;
    public int heightSetting;
    public CImageBank imageBank;
    public CJoystick joystick;
    public CJoystickAcc joystickAcc;
    public int keyGame;
    public int[] lives;
    public int mouseX;
    public int mouseY;
    public CMusicBank musicBank;
    public CMusicPlayer musicPlayer;
    public short nGlobalStringsInit;
    public short nGlobalValuesInit;
    public int nextFrame;
    public Set<CRunNEXUSTV> nexustvObjects;
    public Set<CRunOUYA> ouyaObjects;
    public int parentOptions;
    public String[] playerNames;
    public long refTime;
    public float scAngle;
    public float scScale;
    public float scScaleX;
    public float scScaleY;
    public int scXDest;
    public int scXSpot;
    public int scYDest;
    public int scYSpot;
    public int[] scores;
    public CMask secondMask;
    public CSoundBank soundBank;
    public CSoundPlayer soundPlayer;
    public CValue tempGValue;
    public Thread thread;
    public boolean threadNeedsStarting;
    public short viewMode;
    public int widthSetting;
    public CCCA modalSubApp = null;
    public int counter = 0;
    public int frameMaxIndex = 0;
    public int startFrame = 0;
    public CRunFrame frame = null;
    public CFile file = null;
    public CRunApp parentApp = null;
    public CRun run = null;
    public short[] pcCtrlType = new short[4];
    public int[][] pcCtrlKeys = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 4, 8);
    public byte[] keyBuffer = new byte[CKeyConvert.MAX_VK];
    public short appRunFlags = 0;
    public ArrayList<CSaveGlobal> adGO = null;
    boolean quit = false;
    public CExtLoader extLoader = null;
    public boolean m_bLoading = false;
    public boolean bVisible = true;
    public int xOffset = 0;
    public int yOffset = 0;
    public int frameOffset = 0;
    public String pLoadFilename = null;
    public ArrayList<CExtStorage> extensionStorage = null;
    public CEmbeddedFile[] embeddedFiles = null;
    public CTransitionManager transitionManager = null;
    public int hdr2Options = 0;
    public int hdr2Options2 = 0;
    public long mouseTime = 0;
    public boolean bUnicode = false;
    public CCCA container = null;
    long doubleClickTimer = 0;
    public boolean WAIT4ALL = true;
    public boolean allSoundsPreLoaded = false;
    public int nWindowUpdate = 0;
    boolean init = true;
    public int touchCount = 0;
    private int touchID = -1;
    private ClipboardManager Clipboard = null;
    public ArrayList<CImageShape> imageShapes = new ArrayList<>();
    boolean surfaceEnabled = true;

    public static abstract class FileRetrievedHandler {
        public abstract void onFailure();

        public abstract void onRetrieved(HFile hFile, InputStream inputStream);
    }

    public class MenuEntry {
        public boolean disabled;
        public String id;
        public MenuItem item;
        public String title;

        public MenuEntry() {
        }
    }

    public CRunApp() {
        this.androidObjects = null;
        this.ouyaObjects = null;
        this.firetvObjects = null;
        this.nexustvObjects = null;
        this.androidObjects = new HashSet();
        this.ouyaObjects = new HashSet();
        this.firetvObjects = new HashSet();
        this.nexustvObjects = new HashSet();
    }

    public void createControlView() {
        this.controlView = new ControlView(this);
        MMFRuntime.inst.mainView.addView(this.controlView);
        MMFRuntime.inst.mainView.bringChildToFront(this.controlView);
    }

    public void updateWindowDimensions(int width, int height) {
        this.nWindowUpdate++;
        Log.Log("Updating window dimensions to " + width + "x" + height + " (scaled " + MMFRuntime.inst.scaleX + ", " + MMFRuntime.inst.scaleY + ")");
        int x = MMFRuntime.inst.viewportX;
        int y = MMFRuntime.inst.viewportY;
        for (CCCA c = this.container; c != null; c = c.hoAdRunHeader.rhApp.container) {
            x += (int) ((c.hoX - c.hoAdRunHeader.rhWindowX) * MMFRuntime.inst.scaleX);
            y += (int) ((c.hoY - c.hoAdRunHeader.rhWindowY) * MMFRuntime.inst.scaleY);
        }
        int controlViewWidth = Math.round(this.gaCxWin * MMFRuntime.inst.scaleX);
        int controlViewHeight = Math.round(this.gaCyWin * MMFRuntime.inst.scaleY);
        this.controlView.setLayoutParams(new MainView.LayoutParams(controlViewWidth, controlViewHeight, x, y));
        int widthMeasureSpec = View.MeasureSpec.makeMeasureSpec(controlViewWidth, BasicMeasure.EXACTLY);
        int heightMeasureSpec = View.MeasureSpec.makeMeasureSpec(controlViewHeight, BasicMeasure.EXACTLY);
        this.controlView.measure(widthMeasureSpec, heightMeasureSpec);
        this.controlView.invalidate();
        this.controlView.getParent().requestLayout();
    }

    public void updateWindowPos() {
        this.absoluteX = 0;
        this.absoluteY = 0;
        if (this.container != null) {
            this.absoluteX += (this.parentApp.absoluteX + this.container.hoX) - this.parentApp.run.rhWindowX;
            this.absoluteY += (this.parentApp.absoluteY + this.container.hoY) - this.parentApp.run.rhWindowY;
        }
    }

    public void setSurfaceEnabled(boolean enabled) {
        if (this.container != null) {
            return;
        }
        if (enabled) {
            if (!this.init && this.surfaceEnabled) {
                return;
            }
            this.init = false;
            this.surfaceEnabled = true;
            this.thread = null;
            SurfaceView surfaceView = new SurfaceView(MMFRuntime.inst);
            MMFRuntime.inst.mainView.addView(surfaceView, 0);
            surfaceView.setLayoutParams(new MainView.LayoutParams(-1, -1, 0, 0));
            surfaceView.setFocusable(true);
            surfaceView.setFocusableInTouchMode(true);
            surfaceView.setPreserveContextOnPause(true);
        }
        if (this.init) {
            this.init = false;
        }
    }

    public void setParentApp(CRunApp pApp, int sFrame, int options, CCCA c) {
        this.parentApp = pApp;
        this.parentOptions = options;
        this.startFrame = sFrame;
        this.container = c;
    }

    public boolean load(String ccnFilename) {
        Log.Log("CRunApp/load");
        if (MMFRuntime.inst.touchManager == null) {
            MMFRuntime.inst.touchManager = new CTouchManager();
        }
        try {
            if (ccnFilename == null) {
                String fileName = "raw/application";
                if (MMFRuntime.inst.obbAvailable) {
                    fileName = "res/raw/application";
                }
                this.file = new CFile(MMFRuntime.inst.getResourceID(fileName), false);
                this.file.mmap();
            } else {
                this.file = new CFile(ccnFilename);
                this.file.mmap();
            }
            byte[] name = new byte[4];
            this.file.read(name);
            boolean bOK = false;
            if (name[0] == 80 && name[1] == 65 && name[2] == 77 && name[3] == 69) {
                bOK = true;
                this.bUnicode = false;
            }
            if (name[0] == 80 && name[1] == 65 && name[2] == 77 && name[3] == 85) {
                bOK = true;
                this.bUnicode = true;
            }
            if (!bOK) {
                return false;
            }
            this.file.setUnicode(this.bUnicode);
            short s = this.file.readAShort();
            if (s != 770) {
                return false;
            }
            this.file.readAShort();
            this.file.skipBytes(4);
            this.file.skipBytes(4);
            this.OIList = new COIList();
            this.imageBank = new CImageBank(this);
            this.fontBank = new CFontBank();
            this.soundPlayer = new CSoundPlayer(this);
            this.soundBank = new CSoundBank(this.soundPlayer);
            this.musicPlayer = new CMusicPlayer(this);
            this.musicBank = new CMusicBank(this.musicPlayer);
            this.effectBank = new CEffectBank();
            this.viewMode = (short) 0;
            CChunk chk = new CChunk();
            while (chk.chID != CChunk.CHUNK_LAST) {
                chk.readHeader(this.file);
                if (chk.chSize != 0) {
                    long posEnd = this.file.getFilePointer() + chk.chSize;
                    switch (chk.chID) {
                        case 8739:
                            Log.Log("Got CHUNK_APPHEADER");
                            loadAppHeader();
                            this.frameOffsets = new long[this.gaNbFrames];
                            break;
                        case 8740:
                            this.appName = this.file.readAString();
                            break;
                        case 8745:
                        case 8767:
                            this.OIList.preLoad(this.file);
                            if ((this.hdr2Options2 & 1) == 0) {
                                COI oi = this.OIList.getFirstOI();
                                while (oi != null) {
                                    oi.oiFlags = (short) (oi.oiFlags & (-2));
                                    oi = this.OIList.getNextOI();
                                }
                            }
                            break;
                        case 8747:
                            loadFrameHandles(chk.chSize);
                            break;
                        case 8754:
                            loadGlobalValues();
                            break;
                        case 8755:
                            loadGlobalStrings();
                            break;
                        case 8756:
                            this.extLoader = new CExtLoader(this);
                            this.extLoader.loadList(this.file);
                            break;
                        case 8760:
                            int nFiles = this.file.readAInt();
                            this.embeddedFiles = new CEmbeddedFile[nFiles];
                            for (int n = 0; n < nFiles; n++) {
                                this.embeddedFiles[n] = new CEmbeddedFile(this);
                                this.embeddedFiles[n].preLoad();
                            }
                            break;
                        case 8771:
                            this.effectBank.preLoad(this.file);
                            break;
                        case 8773:
                            loadAppHeader2();
                            break;
                        case 8774:
                            this.codePage = this.file.readAInt();
                            break;
                        case 8775:
                            this.frameOffset = this.file.readAInt();
                            break;
                        case 8776:
                            MMFRuntime.inst.adMobID = this.file.readAString();
                            MMFRuntime.inst.adMobTestDeviceID = this.file.readAString();
                            break;
                        case 8779:
                            this.androidMenu = new MenuEntry[this.file.readAShort()];
                            int androidMenu_length = this.androidMenu.length;
                            for (int i = 0; i < androidMenu_length; i++) {
                                MenuEntry entry = new MenuEntry();
                                entry.id = this.file.readAString();
                                entry.title = this.file.readAString();
                                this.androidMenu[i] = entry;
                            }
                            break;
                        case 8789:
                            LoadGlobalOIEffects();
                            break;
                        case 13107:
                            this.frameOffsets[this.frameMaxIndex] = this.file.getFilePointer();
                            CChunk frChk = new CChunk();
                            while (frChk.chID != 32639) {
                                frChk.readHeader(this.file);
                                if (frChk.chSize != 0) {
                                    long frPosEnd = this.file.getFilePointer() + frChk.chSize;
                                    this.file.seek(frPosEnd);
                                }
                            }
                            this.frameMaxIndex++;
                            break;
                        case CAct.NACT_EXTSETELASTICITY /* 17664 */:
                            loadImageShapes(this.file);
                            break;
                        case 26214:
                            this.imageBank.preLoad(this.file);
                            break;
                        case 26215:
                            this.fontBank.preLoad(this.file);
                            break;
                        case 26216:
                            this.soundBank.preLoad(this.file);
                            break;
                        case 26217:
                            this.musicBank.preLoad(this.file);
                            break;
                    }
                    this.file.seek(posEnd);
                }
            }
            this.soundPlayer.setMultipleSounds((this.gaFlags & 1024) != 0);
            return true;
        } catch (Throwable e) {
            Log.Log("*** Application load failed: " + e);
            return false;
        }
    }

    public boolean startApplication() {
        this.appRunningState = 0;
        this.currentFrame = -2;
        Log.Log("CRunApp/addTouchAware");
        MMFRuntime.inst.touchManager.addTouchAware(this);
        return true;
    }

    public void centerDisplay() {
        if ((this.gaNewFlags & 128) != 0) {
            this.xOffset = 0;
            this.yOffset = 0;
        } else {
            int cxLog = Math.min(this.widthSetting, this.frame.leWidth);
            int cyLog = Math.min(this.heightSetting, this.frame.leHeight);
            this.xOffset = (this.widthSetting / 2) - (cxLog / 2);
            this.yOffset = (this.heightSetting / 2) - (cyLog / 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2  */
    public boolean playApplication(boolean bOnlyRestartApp) {
        Runnable r;
        if (this.parentApp == null) {
            while (true) {
                synchronized (MMFRuntime.inst.toRun) {
                    r = MMFRuntime.inst.toRun.poll();
                }
                if (r == null) {
                    break;
                }
                r.run();
            }
        }
        if (this.run != null) {
            this.run.rh3WindowSx = this.gaCxWin;
            this.run.rh3WindowSy = this.gaCyWin;
            if (this.run.rhFrame != null) {
                this.run.rhFrame.leEditWinWidth = Math.min(this.gaCxWin, this.run.rhFrame.leWidth);
                this.run.rhFrame.leEditWinHeight = Math.min(this.gaCyWin, this.run.rhFrame.leHeight);
            }
        }
        int error = 0;
        boolean bLoop = true;
        boolean bContinue = true;
        do {
            switch (this.appRunningState) {
                case 0:
                    initGlobal();
                    this.nextFrame = this.startFrame;
                    this.appRunningState = 1;
                    killGlobalData();
                    if (bOnlyRestartApp) {
                        bLoop = false;
                    }
                    break;
                case 1:
                    error = startTheFrame();
                    Log.Log("startTheFrame() called");
                    bLoop = false;
                    break;
                case 2:
                    if (!loopFrameFadeIn()) {
                        endFrameFadeIn();
                        if (this.appRunningState == 6 || this.appRunningState == 0) {
                            endFrame();
                        }
                    } else {
                        bLoop = false;
                    }
                    break;
                case 3:
                    if (!loopFrame()) {
                        if (startFrameFadeOut()) {
                            this.appRunningState = 4;
                        } else {
                            endFrame();
                        }
                    } else {
                        bLoop = false;
                    }
                    break;
                case 4:
                    if (!loopFrameFadeOut()) {
                        endFrameFadeOut();
                        if (this.appRunningState == 6 || this.appRunningState == 0) {
                            endFrame();
                        }
                    } else {
                        bLoop = false;
                    }
                    break;
                case 5:
                    endFrame();
                    break;
                case 6:
                default:
                    bLoop = false;
                    break;
                case 7:
                    if (this.WAIT4ALL && this.allSoundsPreLoaded) {
                        if (this.run != null) {
                            this.run.resetTimer();
                        }
                        newResetCptVbl();
                        followToFades();
                    }
                    bLoop = false;
                    break;
            }
            if (!bLoop || error != 0) {
            }
            if (error != 0) {
                this.appRunningState = 6;
            }
            if (this.appRunningState == 6) {
                bContinue = false;
            }
            if (bContinue && this.threadNeedsStarting) {
                this.threadNeedsStarting = false;
                this.thread.start();
            }
            return bContinue;
        } while (!this.quit);
        if (error != 0) {
            this.appRunningState = 6;
        }
        if (this.appRunningState == 6) {
            bContinue = false;
        }
        if (bContinue) {
            this.threadNeedsStarting = false;
            this.thread.start();
        }
        return bContinue;
    }

    public void endApplication() {
        Log.Log("CRunApp/removeTouchAware");
        MMFRuntime.inst.touchManager.removeTouchAware(this);
        this.soundPlayer.stopAllSounds();
        if (this.parentApp == null) {
            this.soundBank.unloadAll();
            this.soundPlayer.dispose();
        }
        this.musicPlayer.stopAllMusics();
        if (this.file != null) {
            this.file.close();
            this.file = null;
        }
    }

    public void changeWindowDimensions(int width, int height) {
        if (width >= 0) {
            this.gaCxWin = width;
        }
        if (height > 0) {
            this.gaCyWin = height;
        }
        if (this.frame != null) {
            if (width > 0) {
                this.frame.leEditWinWidth = width;
                this.frame.leWidth = width;
                this.frame.leVirtualRect.right = width;
            }
            if (height > 0) {
                this.frame.leEditWinHeight = height;
                this.frame.leHeight = height;
                this.frame.leVirtualRect.bottom = height;
            }
            if (this.run != null) {
                this.run.updateFrameDimensions(width, height);
            }
        }
    }

    public void initScreenZoom() {
        this.bZoom = false;
        this.scAngle = 0.0f;
        this.scScaleY = 1.0f;
        this.scScaleX = 1.0f;
        this.scScale = 1.0f;
        int i = this.gaCxWin / 2;
        this.scXDest = i;
        this.scXSpot = i;
        int i2 = this.gaCyWin / 2;
        this.scYDest = i2;
        this.scYSpot = i2;
    }

    public int startTheFrame() {
        int error = 0;
        if (this.nextFrame != this.currentFrame) {
            this.gaBorderColour = this.nextFrame < this.frameOffset ? 0 : this.gaAppBorderColour;
            this.frame = new CRunFrame(this);
            if (!this.frame.loadFullFrame(this.nextFrame)) {
                error = -1;
            } else {
                this.currentFrame = this.nextFrame;
                return 0;
            }
        } else {
            Log.Log("Starting new frame");
            CRunFrame cRunFrame = this.frame;
            this.frame.leY = 0;
            cRunFrame.leX = 0;
            CRunFrame cRunFrame2 = this.frame;
            this.frame.leLastScrlY = 0;
            cRunFrame2.leLastScrlX = 0;
            this.frame.rhOK = false;
            this.frame.levelQuit = 0;
            initScreenZoom();
            int cxLog = Math.min(this.gaCxWin, this.frame.leWidth);
            int cyLog = Math.min(this.gaCyWin, this.frame.leHeight);
            this.frame.leEditWinWidth = cxLog;
            this.frame.leEditWinHeight = cyLog;
            centerDisplay();
            if (!this.frame.haveUpdatedViewport) {
                this.frame.haveUpdatedViewport = true;
                MMFRuntime.inst.updateViewport();
            }
            int flags = this.frame.evtProg.getCollisionFlags() | this.frame.getMaskBits();
            this.frame.leFlags |= 32;
            this.frame.colMask = null;
            if ((this.frame.leFlags & 32) != 0 && (flags & 3) != 0) {
                this.frame.colMask = CColMask.create(-64, -16, this.frame.leWidth + 64, this.frame.leHeight + 16, flags);
            }
            newResetCptVbl();
            if (!this.WAIT4ALL || (this.WAIT4ALL && this.allSoundsPreLoaded)) {
                this.appRunningState = 3;
            } else if (this.WAIT4ALL && !this.allSoundsPreLoaded) {
                this.appRunningState = 7;
            }
        }
        centerDisplay();
        CreateLayerEffects(this.frame);
        flushKeyboard();
        this.run = new CRun(this);
        this.run.initRunLoop(this.frame.fadeIn != null);
        this.frame.rhPtr = this.run;
        if (this.WAIT4ALL && !this.allSoundsPreLoaded) {
            this.appRunningState = 7;
        }
        if (!this.WAIT4ALL || (this.WAIT4ALL && this.allSoundsPreLoaded)) {
            followToFades();
        }
        if (error != 0) {
            this.appRunningState = 6;
        }
        return error;
    }

    private void followToFades() {
        if (this.frame.fadeIn != null) {
            if (!loopFrame()) {
                this.appRunningState = 5;
            }
            if (!startFrameFadeIn()) {
                this.appRunningState = 3;
                return;
            }
            return;
        }
        this.appRunningState = 3;
    }

    public boolean loopFrame() {
        if (this.frame.levelQuit == 0) {
            this.frame.levelQuit = this.run.doRunLoop();
        }
        return this.frame.levelQuit == 0;
    }

    public void endFrame() {
        int ul = this.run.killRunLoop(this.frame.levelQuit, false);
        if ((this.gaNewFlags & 4) != 0) {
            this.appRunningState = 6;
        } else {
            switch (CServices.LOWORD(ul)) {
                case 1:
                    this.nextFrame = this.currentFrame + 1;
                    this.appRunningState = 1;
                    break;
                case 2:
                    this.nextFrame = Math.max(this.frameOffset, this.currentFrame - 1);
                    this.appRunningState = 1;
                    break;
                case 3:
                    this.appRunningState = 1;
                    if ((CServices.HIWORD(ul) & 32768) != 0) {
                        this.nextFrame = CServices.HIWORD(ul) & 32767;
                        if (this.nextFrame >= this.gaNbFrames) {
                            this.nextFrame = this.gaNbFrames - 1;
                        }
                        if (this.nextFrame < 0) {
                            this.nextFrame = 0;
                        }
                    } else if (CServices.HIWORD(ul) < this.frameMaxHandle) {
                        this.nextFrame = this.frameHandleToIndex[CServices.HIWORD(ul)];
                        if (this.nextFrame == -1) {
                            this.nextFrame = this.currentFrame + 1;
                        }
                    } else {
                        this.nextFrame = this.currentFrame + 1;
                    }
                    break;
                case 4:
                    this.appRunningState = 0;
                    this.nextFrame = this.startFrame;
                    break;
                default:
                    this.appRunningState = 6;
                    break;
            }
        }
        if (this.appRunningState == 1 && (this.nextFrame < 0 || this.nextFrame >= this.gaNbFrames)) {
            this.appRunningState = 6;
        }
        flushKeyboard();
        if (this.appRunningState != 1 || this.nextFrame != this.currentFrame) {
            if (this.frame.colMask != null) {
                this.frame.colMask.destroy();
                this.frame.colMask = null;
            }
            if ((this.frame.effect & 65535) == 13 && this.frame.effectEx != null) {
                this.frame.effectEx.destroy();
                this.frame.effectShader = -1;
            }
            for (int i = 0; i < this.frame.nLayers; i++) {
                CLayer pLayer = this.frame.layers[i];
                if ((pLayer.effect & 65535) == 13 && pLayer.effectEx != null) {
                    pLayer.effectEx.destroy();
                    pLayer.effectShader = -1;
                }
            }
            if (GLRenderer.inst != null) {
                GLRenderer.inst.removeAllShaders();
                GLRenderer.inst.clearPoolTexture();
                GLRenderer.inst.clearPoolRenderTexture();
                GLRenderer.inst.clearGLPoolTexture();
            }
            this.frame = null;
            this.run = null;
            this.currentFrame = -1;
        }
        Log.Log("MaxStream: # of played simultaneously by SoundPool: " + this.soundPlayer.maxSoundPool);
        Log.Log("MaxStream: # of played simultaneously by MediaPlayer: " + this.soundPlayer.maxMediaSound);
    }

    public void killGlobalData() {
        this.adGO = null;
    }

    public boolean startFrameFadeIn() {
        return false;
    }

    public boolean loopFrameFadeIn() {
        return false;
    }

    public boolean endFrameFadeIn() {
        return true;
    }

    public boolean startFrameFadeOut() {
        return false;
    }

    public boolean loopFrameFadeOut() {
        return true;
    }

    public boolean endFrameFadeOut() {
        return true;
    }

    public void CreateLayerEffects(CRunFrame frame) {
        int nLayers = frame.nLayers;
        for (int i = 0; i < nLayers; i++) {
            CLayer pLayer = frame.layers[i];
            if ((pLayer.dwOptions & 128) != 0) {
                pLayer.dwLayerOptions |= 1;
                frame.hasLayerEffects = true;
            }
            if ((pLayer.effect & 65535) == 13) {
                if (pLayer.effectShader == -1) {
                    pLayer.checkOrCreateEffectIfNeeded(this);
                }
                frame.hasLayerEffects = true;
            }
        }
    }

    public void newResetCptVbl() {
        this.refTime = System.currentTimeMillis();
    }

    public int newGetCptVbl() {
        return (int) (((System.currentTimeMillis() - this.refTime) * ((double) this.gaFrameRate)) / 1000.0d);
    }

    public void initGlobal() {
        if (this.parentApp == null || (this.parentApp != null && (this.parentOptions & 2) == 0)) {
            this.lives = new int[4];
            for (int n = 0; n < 4; n++) {
                this.lives[n] = ~this.gaLivesInit;
            }
        } else {
            this.lives = null;
        }
        if (this.parentApp == null || (this.parentApp != null && (this.parentOptions & 4) == 0)) {
            this.scores = new int[4];
            for (int n2 = 0; n2 < 4; n2++) {
                this.scores[n2] = ~this.gaScoreInit;
            }
        } else {
            this.scores = null;
        }
        this.playerNames = new String[4];
        for (int n3 = 0; n3 < 4; n3++) {
            this.playerNames[n3] = "";
        }
        if (this.parentApp == null || (this.parentApp != null && (this.parentOptions & 1) == 0)) {
            this.gValues = new ArrayList<>();
            for (int n4 = 0; n4 < this.nGlobalValuesInit; n4++) {
                this.gValues.add(new CValue(this.globalValuesInit[n4]));
            }
        } else {
            this.gValues = null;
        }
        this.tempGValue = new CValue();
        if (this.parentApp == null || (this.parentApp != null && (this.parentOptions & 1) == 0)) {
            this.gStrings = new ArrayList<>();
            for (int n5 = 0; n5 < this.nGlobalStringsInit; n5++) {
                this.gStrings.add(this.globalStringsInit[n5]);
            }
            return;
        }
        this.gStrings = null;
    }

    public int[] getLives() {
        CRunApp app = this;
        while (app.lives == null) {
            app = app.parentApp;
        }
        return app.lives;
    }

    public int[] getScores() {
        CRunApp app = this;
        while (app.scores == null) {
            app = app.parentApp;
        }
        return app.scores;
    }

    public short[] getCtrlType() {
        CRunApp app = this;
        while (app.parentApp != null && (app.parentOptions & 524288) != 0) {
            app = app.parentApp;
        }
        return app.pcCtrlType;
    }

    public int[][] getCtrlKeys() {
        CRunApp app = this;
        while (app.parentApp != null && (app.parentOptions & 524288) != 0) {
            app = app.parentApp;
        }
        return app.pcCtrlKeys;
    }

    public ArrayList<CValue> getGlobalValues() {
        CRunApp app = this;
        while (app.gValues == null) {
            app = app.parentApp;
        }
        return app.gValues;
    }

    public int getNGlobalValues() {
        if (this.gValues != null) {
            return this.gValues.size();
        }
        return 0;
    }

    public ArrayList<String> getGlobalStrings() {
        CRunApp app = this;
        while (app.gStrings == null) {
            app = app.parentApp;
        }
        return app.gStrings;
    }

    public int getNGlobalStrings() {
        if (this.gStrings != null) {
            return this.gStrings.size();
        }
        return 0;
    }

    public ArrayList<CValue> checkGlobalValue(int num) {
        ArrayList<CValue> values = getGlobalValues();
        if (num < 0 || num > 1000) {
            return null;
        }
        int oldSize = values.size();
        if (num >= oldSize) {
            values.ensureCapacity(num);
            for (int n = oldSize; n <= num; n++) {
                values.add(new CValue());
            }
        }
        return values;
    }

    public CValue getGlobalValueAt(int num) {
        if (this.gValues != null && num >= 0 && num < this.gValues.size()) {
            return this.gValues.get(num);
        }
        ArrayList<CValue> values = checkGlobalValue(num);
        if (values != null) {
            return values.get(num);
        }
        return this.tempGValue;
    }

    public void setGlobalValueAt(int num, CValue value) {
        if (this.gValues != null && num >= 0 && num < this.gValues.size()) {
            this.gValues.get(num).forceValue(value);
            return;
        }
        ArrayList<CValue> values = checkGlobalValue(num);
        if (values != null) {
            values.get(num).forceValue(value);
        }
    }

    public ArrayList<String> checkGlobalString(int num) {
        ArrayList<String> strings = getGlobalStrings();
        if (num < 0 || num > 1000) {
            return null;
        }
        int oldSize = strings.size();
        if (num >= oldSize) {
            strings.ensureCapacity(num);
            for (int n = oldSize; n <= num; n++) {
                strings.add("");
            }
        }
        return strings;
    }

    public String getGlobalStringAt(int num) {
        if (this.gStrings != null && num < this.gStrings.size()) {
            return this.gStrings.get(num);
        }
        ArrayList<String> strings = checkGlobalString(num);
        if (strings != null) {
            return strings.get(num);
        }
        return "";
    }

    public void setGlobalStringAt(int num, String value) {
        if (this.gStrings != null && num < this.gStrings.size()) {
            this.gStrings.set(num, new String(value));
            return;
        }
        ArrayList<String> strings = checkGlobalString(num);
        if (strings != null) {
            strings.set(num, new String(value));
        }
    }

    public void loadAppHeader() {
        this.file.skipBytes(4);
        this.gaFlags = this.file.readAShort();
        this.gaNewFlags = this.file.readAShort();
        this.gaMode = this.file.readAShort();
        this.gaOtherFlags = this.file.readAShort();
        this.widthSetting = this.file.readAShort();
        this.heightSetting = this.file.readAShort();
        this.gaCxWin = this.widthSetting;
        this.gaCyWin = this.heightSetting;
        this.gaScoreInit = this.file.readAInt();
        this.gaLivesInit = this.file.readAInt();
        for (int n = 0; n < 4; n++) {
            this.pcCtrlType[n] = this.file.readAShort();
        }
        for (int n2 = 0; n2 < 4; n2++) {
            for (int m = 0; m < 8; m++) {
                this.pcCtrlKeys[n2][m] = CKeyConvert.getJavaKey(this.file.readAShort());
            }
        }
        this.gaAppBorderColour = this.file.readAColor();
        this.gaBorderColour = this.gaAppBorderColour;
        this.gaNbFrames = this.file.readAInt();
        this.gaFrameRate = this.file.readAInt();
        this.gaMDIWindowMenu = this.file.readByte();
        this.file.skipBytes(3);
    }

    public void loadAppHeader2() {
        this.hdr2Options = this.file.readAInt();
        this.file.skipBytes(10);
        this.file.readAShort();
        this.viewMode = this.file.readAShort();
        this.hdr2Options2 = this.file.readAShort();
        if (this.parentApp == null) {
            if (!MMFRuntime.inst.enableCrashReporting) {
                MMFRuntime.inst.enableCrashReporting = (this.hdr2Options & 8192) != 0;
            }
            if ((this.hdr2Options & 131072) != 0) {
                SurfaceView.ES = 3;
            } else if ((this.hdr2Options & 65536) != 0) {
                SurfaceView.ES = 1;
            } else {
                SurfaceView.ES = 2;
            }
        }
    }

    public void LoadGlobalOIEffects() {
    }

    public void loadGlobalValues() {
        this.nGlobalValuesInit = this.file.readAShort();
        this.globalValuesInit = new int[this.nGlobalValuesInit];
        this.globalValuesInitTypes = new byte[this.nGlobalValuesInit];
        for (int n = 0; n < this.nGlobalValuesInit; n++) {
            this.globalValuesInit[n] = this.file.readAInt();
        }
        this.file.read(this.globalValuesInitTypes);
    }

    public void loadGlobalStrings() {
        this.nGlobalStringsInit = (short) this.file.readAInt();
        this.globalStringsInit = new String[this.nGlobalStringsInit];
        for (int n = 0; n < this.nGlobalStringsInit; n++) {
            this.globalStringsInit[n] = this.file.readAString();
        }
    }

    public void loadFrameHandles(int size) {
        this.frameMaxHandle = (short) (size / 2);
        this.frameHandleToIndex = new short[this.frameMaxHandle];
        for (int n = 0; n < this.frameMaxHandle; n++) {
            this.frameHandleToIndex[n] = this.file.readAShort();
        }
    }

    public short HCellToNCell(short hCell) {
        if (this.frameHandleToIndex == null || hCell == -1 || hCell >= this.frameMaxHandle) {
            return (short) -1;
        }
        return this.frameHandleToIndex[hCell];
    }

    public CEmbeddedFile getEmbeddedFile(String path) {
        if (this.embeddedFiles == null || path == null) {
            return null;
        }
        String normPath = path.replace(IOUtils.DIR_SEPARATOR_WINDOWS, IOUtils.DIR_SEPARATOR_UNIX);
        String[] parts = normPath.split("/");
        int len = parts.length;
        for (int i = 0; i < len; i++) {
            StringBuilder suffixBuilder = new StringBuilder();
            for (int j = i; j < len; j++) {
                if (suffixBuilder.length() > 0) {
                    suffixBuilder.append(IOUtils.DIR_SEPARATOR_UNIX);
                }
                suffixBuilder.append(parts[j]);
            }
            String suffix = suffixBuilder.toString().toLowerCase();
            for (CEmbeddedFile file : this.embeddedFiles) {
                if (file != null && file.path != null) {
                    String embeddedPath = file.path.replace(IOUtils.DIR_SEPARATOR_WINDOWS, IOUtils.DIR_SEPARATOR_UNIX).toLowerCase();
                    if (embeddedPath.endsWith(suffix)) {
                        return file;
                    }
                }
            }
        }
        return null;
    }

    public class HFile {
        public HttpURLConnection connection;
        public InputStream stream;

        public HFile() {
        }

        public void close() {
            if (this.stream != null) {
                try {
                    this.stream.close();
                } catch (IOException e) {
                }
                this.stream = null;
            }
            if (this.connection != null) {
                this.connection.disconnect();
                this.connection = null;
            }
        }

        public void finalize() {
            close();
        }
    }

    public HFile openHFile(String path) {
        Uri uri;
        HFile file = new HFile();
        String str = MMFRuntime.packageName;
        if (path != null && !path.isEmpty()) {
            if (URLUtil.isHttpUrl(path) || URLUtil.isHttpsUrl(path)) {
                try {
                    URL url = new URL(path);
                    file.connection = (HttpURLConnection) url.openConnection();
                    if (file.connection.getResponseCode() != 200) {
                        throw new IOException();
                    }
                    file.stream = new BufferedInputStream(file.connection.getInputStream());
                    return file;
                } catch (Exception e) {
                    return null;
                }
            }
            CEmbeddedFile embed = null;
            File lfile = new File(path);
            if (!lfile.exists()) {
                embed = getEmbeddedFile(path);
            }
            if (embed != null) {
                file.stream = embed.getInputStream();
                return file;
            }
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    Log.Log("Is Legacy: " + (Environment.isExternalStorageLegacy() ? "yes" : "no"));
                } else {
                    Log.Log("Legacy implied");
                }
                if (URLUtil.isAssetUrl(path)) {
                    if (MMFRuntime.inst.obbAvailable) {
                        file.stream = MMFRuntime.inst.getInputStreamFromOBB(path);
                        if (file.stream != null) {
                            return file;
                        }
                        throw new IOException();
                    }
                    if (URLUtil.isFileUrl(path)) {
                        uri = Uri.parse(path);
                    } else {
                        uri = Uri.fromFile(lfile);
                    }
                    String assetName = uri.getLastPathSegment();
                    AssetManager am = MMFRuntime.inst.getAssets();
                    file.connection = null;
                    file.stream = am.open(assetName);
                } else if (URLUtil.isContentUrl(path)) {
                    Uri uri2 = Uri.parse(path);
                    file.connection = null;
                    file.stream = MMFRuntime.resolver.openInputStream(uri2);
                } else if (!path.contains(MMFRuntime.packageName)) {
                    file.connection = null;
                    if (Build.VERSION.SDK_INT <= 29 && MMFRuntime.inst.hasPermissionGranted("android.permission.READ_EXTERNAL_STORAGE")) {
                        if (Build.VERSION.SDK_INT == 29 && Environment.isExternalStorageLegacy()) {
                            file.stream = new FileInputStream(path);
                        } else if (Build.VERSION.SDK_INT < 29 && lfile.exists()) {
                            file.stream = new FileInputStream(path);
                        } else {
                            Uri uri3 = CServices.getUriFromFile(MMFRuntime.inst, lfile);
                            if (uri3 == null) {
                                uri3 = FileProvider.getUriForFile(MMFRuntime.inst, MMFRuntime.inst.getPackageName() + ".provider", lfile);
                            }
                            file.stream = MMFRuntime.resolver.openInputStream(uri3);
                        }
                    } else {
                        Uri uri4 = CServices.getUriFromFile(MMFRuntime.inst, lfile);
                        if (uri4 == null) {
                            uri4 = FileProvider.getUriForFile(MMFRuntime.inst, MMFRuntime.packageName + ".provider", lfile);
                        }
                        file.stream = MMFRuntime.resolver.openInputStream(uri4);
                    }
                } else if (path.contains(MMFRuntime.packageName) && lfile.exists()) {
                    file.connection = null;
                    if (CServices.allowReadFileMode(path)) {
                        file.stream = new FileInputStream(path);
                    } else {
                        file.stream = MMFRuntime.resolver.openInputStream(FileProvider.getUriForFile(MMFRuntime.inst, MMFRuntime.packageName + ".provider", lfile));
                    }
                } else {
                    file.connection = null;
                    file.stream = null;
                }
                return file;
            } catch (Exception ae) {
                Log.Log(ae.toString());
            }
        }
        return null;
    }

    public void retrieveHFile(final String path, final FileRetrievedHandler handler) {
        Runnable r = new Runnable() { // from class: Application.CRunApp.1
            @Override // java.lang.Runnable
            public void run() {
                final HFile file = CRunApp.this.openHFile(path);
                if (file == null) {
                    MMFRuntime.inst.runOnRuntimeThread(new Runnable() { // from class: Application.CRunApp.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            handler.onFailure();
                        }
                    });
                    return;
                }
                final String id = "HFile-" + file.hashCode();
                if (!MMFRuntime.inst.inputStreamToFile(file.stream, id)) {
                    MMFRuntime.inst.runOnRuntimeThread(new Runnable() { // from class: Application.CRunApp.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            handler.onFailure();
                        }
                    });
                }
                MMFRuntime.inst.runOnRuntimeThread(new Runnable() { // from class: Application.CRunApp.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            handler.onRetrieved(file, new FileInputStream(MMFRuntime.inst.getFilesDir() + "/" + id));
                        } catch (IOException e) {
                            handler.onFailure();
                        }
                        MMFRuntime.inst.deleteFile(id);
                    }
                });
            }
        };
        ExecutorService taskExecutor = Executors.newSingleThreadExecutor();
        taskExecutor.execute(r);
    }

    public String getBinTempName(String path) {
        CEmbeddedFile embed;
        if (path == null || path.isEmpty() || (embed = getEmbeddedFile(path)) == null) {
            return path;
        }
        return embed.extractedTo;
    }

    public void setCursorPos(int x, int y) {
        this.mouseX = x;
        this.mouseY = y;
    }

    public void keyDown(int keyCode) {
        if (keyCode < 0 || keyCode >= this.keyBuffer.length) {
            return;
        }
        if (keyCode == 4 && (this.hdr2Options & 2048) != 0) {
            for (CRunAndroid ext : this.androidObjects) {
                ext.backButtonEvent = ext.ho.getEventCount();
                ext.ho.generateEvent(10, 0);
            }
        } else if (keyCode == 82) {
            for (CRunAndroid ext2 : this.androidObjects) {
                ext2.menuButtonEvent = ext2.ho.getEventCount();
                ext2.ho.generateEvent(12, 0);
            }
        }
        this.keyBuffer[keyCode] = 1;
        if (this.run != null && this.run.rhEvtProg != null) {
            this.run.rhEvtProg.onKeyDown(keyCode);
        }
        if (this.androidObjects.size() > 0) {
            Iterator<CRunAndroid> it = this.androidObjects.iterator();
            while (it.hasNext()) {
                it.next().lastKeyPressed = keyCode;
            }
        }
    }

    public void keyUp(int keyCode) {
        if (keyCode < 0 || keyCode >= this.keyBuffer.length) {
            return;
        }
        this.keyBuffer[keyCode] = 0;
    }

    public void trackballMove(int dx, int dy) {
        this.mouseX += dx;
        if (this.mouseX < 0) {
            this.mouseX = 0;
        }
        if (this.mouseX >= this.gaCxWin) {
            this.mouseX = this.gaCxWin - 1;
        }
        this.mouseY += dy;
        if (this.mouseY < 0) {
            this.mouseY = 0;
        }
        if (this.mouseY >= this.gaCyWin) {
            this.mouseY = this.gaCyWin - 1;
        }
    }

    @Override // Runtime.ITouchAware
    public void newTouch(int id, float x, float y) {
        if (this.modalSubApp == null && this.container != null) {
            this.container.resume();
        }
        if (this.touchID != -1) {
            return;
        }
        int i = this.touchCount + 1;
        this.touchCount = i;
        if (i == 1) {
            this.keyBuffer[CKeyConvert.VK_LBUTTON] = 1;
        }
        this.touchID = id;
        this.mouseX = (int) x;
        this.mouseY = (int) y;
        if (this.container != null) {
            this.mouseX -= this.absoluteX;
            this.mouseY -= this.absoluteY;
        }
        if (this.mouseX < 0 || this.mouseY < 0 || this.mouseX > this.gaCxWin || this.mouseY > this.gaCyWin || this.run == null || this.run.rhEvtProg == null) {
            return;
        }
        if (System.currentTimeMillis() - this.doubleClickTimer < 200) {
            this.run.rhEvtProg.onMouseButton(0, 2);
            this.doubleClickTimer = 0L;
        } else {
            this.run.rhEvtProg.onMouseButton(0, 1);
            this.doubleClickTimer = System.currentTimeMillis();
        }
    }

    @Override // Runtime.ITouchAware
    public void touchMoved(int id, float x, float y) {
        if (this.touchCount != 0 && id == this.touchID) {
            this.mouseX = (int) x;
            this.mouseY = (int) y;
            if (this.container != null) {
                this.mouseX -= this.absoluteX;
                this.mouseY -= this.absoluteY;
            }
        }
    }

    @Override // Runtime.ITouchAware
    public void endTouch(int id) {
        if (id == this.touchID) {
            int i = this.touchCount - 1;
            this.touchCount = i;
            if (i <= 0) {
                this.keyBuffer[CKeyConvert.VK_LBUTTON] = 0;
                this.touchCount = 0;
                this.touchID = -1;
            }
        }
    }

    public void flushKeyboard() {
        for (int k = 0; k < CKeyConvert.MAX_VK; k++) {
            this.keyBuffer[k] = 0;
        }
    }

    public boolean getKeyState(int keyCode) {
        return keyCode < CKeyConvert.MAX_VK && this.keyBuffer[keyCode] != 0;
    }

    public void createJoystick(boolean bCreate, int flags) {
        if (bCreate) {
            if (this.joystick == null) {
                this.joystick = new CJoystick(this, flags);
                MMFRuntime.inst.touchManager.addTouchAware(this.joystick);
            }
            this.joystick.reset(flags);
            return;
        }
        if (this.joystick != null) {
            MMFRuntime.inst.touchManager.removeTouchAware(this.joystick);
            this.joystick = null;
        }
    }

    public void createJoystickAcc(boolean bCreate) {
        if (bCreate) {
            if (this.joystickAcc == null) {
                this.joystickAcc = new CJoystickAcc(this);
            }
        } else if (this.joystickAcc != null) {
            this.joystickAcc.deactivate();
            this.joystickAcc = null;
        }
    }

    public void destroyJoystick() {
        this.joystick = null;
        this.joystickAcc = null;
    }

    public void clipboard(String s) {
        if (this.Clipboard == null) {
            this.Clipboard = (ClipboardManager) MMFRuntime.inst.getSystemService("clipboard");
        }
        if (this.Clipboard != null) {
            ClipData clipdata = ClipData.newPlainText("clip_text", s);
            this.Clipboard.setPrimaryClip(clipdata);
        }
    }

    public String clipboard() {
        if (this.Clipboard == null) {
            this.Clipboard = (ClipboardManager) MMFRuntime.inst.getSystemService("clipboard");
        }
        if (this.Clipboard == null || !this.Clipboard.hasPrimaryClip()) {
            return "";
        }
        ClipDescription description = this.Clipboard.getPrimaryClipDescription();
        ClipData data = this.Clipboard.getPrimaryClip();
        if (data == null || description == null || !description.hasMimeType("text/plain")) {
            return "";
        }
        String ret = String.valueOf(data.getItemAt(0).getText());
        return ret;
    }

    private void loadImageShapes(CFile f) {
        int nshapes = f.readAInt();
        for (int i = 0; i < nshapes; i++) {
            CImageShape shape = new CImageShape();
            shape.load(f);
            this.imageShapes.add(shape);
        }
        Log.Log("Number of shapes: " + nshapes);
    }
}
