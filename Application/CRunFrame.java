package Application;

import Banks.CImage;
import Events.CEventProgram;
import Frame.CLO;
import Frame.CLOList;
import Frame.CLayer;
import OI.COC;
import OI.COCBackground;
import OI.COI;
import OI.CObjectCommon;
import Objects.CObject;
import RunLoop.CBkd2;
import RunLoop.CRun;
import Runtime.Log;
import Services.CArrayList;
import Services.CChunk;
import Services.CRect;
import Sprites.CColMask;
import Sprites.CMask;
import Sprites.CSprite;
import Transitions.CTrans;
import Transitions.CTransitionData;

/* JADX INFO: loaded from: classes4.dex */
public class CRunFrame {
    public static final int ANDROIDFOPT_ADBOTTOM = 128;
    public static final int ANDROIDFOPT_ADOVERFRAME = 256;
    public static final int ANDROIDFOPT_FRAMEAD = 64;
    public static final int ANDROIDFOPT_HOLDUNTILSOUNDSLOADED = 1024;
    public static final int ANDROIDFOPT_JOYSTICK_DPAD = 512;
    public static final int IPHONEOPT_IPHONEFRAMEIAD = 32;
    public static final int IPHONEOPT_JOYSTICK_FIRE1 = 1;
    public static final int IPHONEOPT_JOYSTICK_FIRE2 = 2;
    public static final int IPHONEOPT_JOYSTICK_LEFTHAND = 4;
    public static final int IPHONEOPT_MULTITOUCH = 8;
    public static final int IPHONEOPT_SCREENLOCKING = 16;
    public static final int JOYSTICK_ACCELEROMETER = 2;
    public static final int JOYSTICK_EXT = 3;
    public static final int JOYSTICK_NONE = 0;
    public static final int JOYSTICK_TOUCH = 1;
    public static final int LEF_DISPLAYNAME = 1;
    public static final int LEF_GRABDESKTOP = 2;
    public static final int LEF_KEEPDISPLAY = 4;
    public static final int LEF_NOSURFACE = 2048;
    public static final int LEF_RESIZEATSTART = 256;
    public static final int LEF_TIMEDMVTS = 32768;
    public static final int LEF_TOTALCOLMASK = 32;
    public CLOList LOList;
    CRunApp app;
    public int dwColMaskBits;
    public int[] effectData;
    public CEffectEx effectEx;
    public CEventProgram evtProg;
    public long fadeTimerDelta;
    public int fadeVblDelta;
    public int frame_number;
    public boolean hasFrameEffect;
    public boolean hasLayerEffects;
    public short iPhoneOptions;
    public short joystick;
    public CLayer[] layers;
    public int leBackground;
    public int leEditWinHeight;
    public int leEditWinWidth;
    public int leFlags;
    public int leHeight;
    public int leLastScrlX;
    public int leLastScrlY;
    public CRect leVirtualRect;
    public int leWidth;
    public int leX;
    public int leY;
    public int levelQuit;
    public int m_dwMvtTimerBase;
    public short m_wRandomSeed;
    public short maxObjects;
    public int nLayers;
    public boolean rhOK;
    public CRun rhPtr;
    public int startLeX;
    public int startLeY;
    public String frameName = null;
    public boolean fade = false;
    public CColMask colMask = null;
    public int frameAlpha = 0;
    public int keyTimeOut = 500;
    public int effect = 0;
    public int effectParam = 0;
    public int effectIndex = -1;
    public int effectNParams = 0;
    public int effectShader = -1;
    public CTransitionData fadeIn = null;
    public CTransitionData fadeOut = null;
    public CTrans pTrans = null;
    public boolean haveUpdatedViewport = false;

    public CRunFrame() {
    }

    public CRunFrame(CRunApp pApp) {
        this.app = pApp;
    }

    public boolean loadFullFrame(int index) {
        this.frame_number = index + 1;
        Log.Log("loading frame #:" + this.frame_number);
        this.app.file.seek((int) this.app.frameOffsets[index]);
        this.evtProg = new CEventProgram();
        this.LOList = new CLOList();
        this.leVirtualRect = new CRect();
        CChunk chk = new CChunk();
        int nOldFrameWidth = 0;
        int nOldFrameHeight = 0;
        this.m_wRandomSeed = (short) -1;
        while (chk.chID != 32639) {
            chk.readHeader(this.app.file);
            if (chk.chSize != 0) {
                long posEnd = this.app.file.getFilePointer() + chk.chSize;
                switch (chk.chID) {
                    case 13108:
                        loadHeader();
                        if ((this.leFlags & 256) != 0) {
                            nOldFrameWidth = this.leWidth;
                            nOldFrameHeight = this.leHeight;
                            this.leWidth = this.app.gaCxWin;
                            this.leHeight = this.app.gaCyWin;
                            CRect cRect = this.leVirtualRect;
                            this.leVirtualRect.top = 0;
                            cRect.left = 0;
                            this.leVirtualRect.right = this.leWidth;
                            this.leVirtualRect.bottom = this.leHeight;
                        }
                        initSize();
                        updateSize();
                        break;
                    case 13109:
                        this.frameName = this.app.file.readAString();
                        break;
                    case 13112:
                        this.LOList.load(this.app);
                        break;
                    case 13117:
                        this.evtProg.load(this.app);
                        this.maxObjects = this.evtProg.maxObjects;
                        break;
                    case 13121:
                        loadLayers();
                        break;
                    case 13122:
                        this.leVirtualRect.load(this.app.file);
                        if ((this.leFlags & 256) != 0) {
                            if (this.leVirtualRect.right - this.leVirtualRect.left == nOldFrameWidth || this.leVirtualRect.right - this.leVirtualRect.left < this.leWidth) {
                                this.leVirtualRect.right = this.leVirtualRect.left + this.leWidth;
                            }
                            if (this.leVirtualRect.bottom - this.leVirtualRect.top == nOldFrameHeight || this.leVirtualRect.bottom - this.leVirtualRect.top < this.leHeight) {
                                this.leVirtualRect.bottom = this.leVirtualRect.top + this.leHeight;
                            }
                        }
                        break;
                    case 13124:
                        this.m_wRandomSeed = this.app.file.readAShort();
                        break;
                    case 13125:
                        loadLayerEffects();
                        break;
                    case 13126:
                        this.frameAlpha = this.app.file.readAInt();
                        this.keyTimeOut = this.app.file.readAInt();
                        break;
                    case 13127:
                        this.m_dwMvtTimerBase = this.app.file.readAInt();
                        break;
                    case 13129:
                        this.effect = this.app.file.readAInt();
                        this.effectParam = this.app.file.readAInt();
                        this.effectIndex = this.app.file.readAInt();
                        this.effectNParams = this.app.file.readAInt();
                        int number_params = this.effectNParams;
                        if (number_params > 0) {
                            this.effectData = new int[number_params];
                            for (int i = 0; i < number_params; i++) {
                                this.effectData[i] = this.app.file.readAInt();
                            }
                        }
                        break;
                    case 13130:
                        this.joystick = this.app.file.readAShort();
                        this.iPhoneOptions = this.app.file.readAShort();
                        if ((this.iPhoneOptions & 1024) != 0) {
                            this.app.WAIT4ALL = true;
                        } else {
                            this.app.WAIT4ALL = false;
                        }
                        break;
                }
                this.app.file.seek((int) posEnd);
            }
        }
        this.app.OIList.resetToLoad();
        for (int n = 0; n < this.LOList.nIndex; n++) {
            this.app.OIList.setToLoad(this.LOList.getLOFromIndex((short) n).loOiHandle);
        }
        this.app.imageBank.resetToLoad();
        this.app.fontBank.resetToLoad();
        this.app.OIList.load(this.app.file);
        this.evtProg.enumSounds(this.app.musicBank, this.app.soundBank);
        this.app.soundBank.load(this.app);
        this.app.musicBank.load(this.app);
        this.app.OIList.enumElements(this.app.imageBank, this.app.fontBank);
        this.app.imageBank.load();
        this.app.fontBank.load(this.app.file);
        this.app.OIList.resetOICurrent();
        for (int n2 = 0; n2 < this.LOList.nIndex; n2++) {
            CLO lo = this.LOList.list[n2];
            if (lo.loType >= 2) {
                this.app.OIList.setOICurrent(lo.loOiHandle);
            }
        }
        if ((this.app.hdr2Options2 & 2) != 0) {
            for (int n3 = 0; n3 < this.app.OIList.oiMaxIndex; n3++) {
                COI poi = this.app.OIList.ois[n3];
                if (poi != null && poi.oiOC != null && poi.oiType == 1) {
                    COCBackground poc = (COCBackground) poi.oiOC;
                    short v = poc.ocObstacleType;
                    if (poc.ocColMode != 0 && (v == 1 || v == 2)) {
                        poc.ocColMode = (short) 0;
                        int imgHandle = poc.ocImage;
                        CImage img = this.app.imageBank.getImageFromHandle(imgHandle);
                        if (img != null) {
                            img.setOpaqueMask(true);
                        }
                    }
                }
            }
        }
        if ((this.effect & 65535) == 13) {
            createFrameEffect();
        }
        checkLayerEffects();
        return true;
    }

    public void initSize() {
        if ((this.app.gaFlags & 16) != 0 && (this.app.widthSetting > this.leWidth || this.app.heightSetting > this.leHeight)) {
            this.app.gaCxWin = this.leWidth;
            this.app.gaCyWin = this.leHeight;
            return;
        }
        this.app.gaCxWin = this.app.widthSetting;
        this.app.gaCyWin = this.app.heightSetting;
    }

    public void updateSize() {
        if ((this.leFlags & 256) != 0) {
            this.leEditWinWidth = this.app.gaCxWin;
            this.leEditWinHeight = this.app.gaCyWin;
        } else {
            this.leEditWinWidth = Math.min(this.app.gaCxWin, this.leWidth);
            this.leEditWinHeight = Math.min(this.app.gaCyWin, this.leHeight);
        }
    }

    public void loadLayers() {
        this.nLayers = this.app.file.readAInt();
        this.layers = new CLayer[this.nLayers];
        for (int n = 0; n < this.nLayers; n++) {
            this.layers[n] = new CLayer();
            this.layers[n].load(this.app.file);
        }
    }

    public void loadLayerEffects() {
        int start_block = this.app.file.getFilePointer();
        for (int n = 0; n < this.nLayers; n++) {
            this.layers[n].effect = this.app.file.readAInt();
            this.layers[n].effectParam = this.app.file.readAInt();
            this.layers[n].effectIndex = this.app.file.readAInt();
            this.layers[n].effectNParams = this.app.file.readAInt();
            this.layers[n].effectPOffset = this.app.file.readAInt() + start_block;
        }
        for (int n2 = 0; n2 < this.nLayers; n2++) {
            int number_params = this.layers[n2].effectNParams;
            if (number_params > 0) {
                this.layers[n2].effectData = new int[number_params];
                this.app.file.seek(this.layers[n2].effectPOffset);
                for (int i = 0; i < number_params; i++) {
                    this.layers[n2].effectData[i] = this.app.file.readAInt();
                }
            }
        }
    }

    public void checkLayerEffects() {
        this.hasLayerEffects = false;
        for (int n = 0; n < this.nLayers; n++) {
            if (this.layers[n].effect != 0 && this.layers[n].effect != 4096) {
                this.hasLayerEffects = true;
                return;
            }
        }
    }

    public void createFrameEffect() {
        this.hasFrameEffect = false;
        this.effectShader = checkOrCreateEffectIfNeeded(this.effectIndex, this.effectParam);
        if (this.effectShader != -1) {
            this.hasFrameEffect = true;
        }
    }

    public int checkOrCreateEffectIfNeeded(int index, int rgba) {
        if (this.app.effectBank.isEmpty()) {
            return -1;
        }
        if (this.effectEx == null) {
            this.effectEx = new CEffectEx(this.app);
            if (!this.effectEx.initialize(index, rgba)) {
                return -1;
            }
            if (this.effectData != null && !this.effectEx.setEffectData(this.effectData)) {
                Log.Log("Values/Parameters do not match, check the frame with shader: " + this.effectEx.getName());
            }
            return this.effectEx.getIndexShader();
        }
        return this.effectEx.getIndexShader();
    }

    public void loadHeader() {
        this.leWidth = this.app.file.readAInt();
        this.leHeight = this.app.file.readAInt();
        this.leBackground = this.app.file.readAColor();
        this.leFlags = this.app.file.readAInt();
    }

    public int getMaskBits() {
        int flgs = 0;
        for (int n = 0; n < this.LOList.nIndex; n++) {
            CLO lo = this.LOList.getLOFromIndex((short) n);
            if (lo.loLayer <= 0) {
                COI poi = this.app.OIList.getOIFromHandle(lo.loOiHandle);
                if (poi.oiType < 2) {
                    COC poc = poi.oiOC;
                    switch (poc.ocObstacleType) {
                        case 1:
                            flgs |= 1;
                            break;
                        case 2:
                            flgs |= 2;
                            break;
                    }
                } else {
                    CObjectCommon pCommon = (CObjectCommon) poi.oiOC;
                    if ((2 & pCommon.ocOEFlags) != 0) {
                        switch ((pCommon.ocFlags2 & 48) >> 4) {
                            case 1:
                                flgs |= 1;
                                break;
                            case 2:
                                flgs |= 2;
                                break;
                        }
                    }
                }
            } else {
                return flgs;
            }
        }
        return flgs;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0247  */
    /* JADX WARN: Code duplicated, block: B:103:0x0256  */
    /* JADX WARN: Code duplicated, block: B:104:0x0262  */
    /* JADX WARN: Code duplicated, block: B:106:0x0266  */
    /* JADX WARN: Code duplicated, block: B:108:0x0277  */
    /* JADX WARN: Code duplicated, block: B:110:0x027d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0289  */
    /* JADX WARN: Code duplicated, block: B:113:0x028d  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:117:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:120:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:125:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:126:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:139:0x02ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:145:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:183:0x037a  */
    /* JADX WARN: Code duplicated, block: B:184:0x037d  */
    /* JADX WARN: Code duplicated, block: B:261:0x0500  */
    /* JADX WARN: Code duplicated, block: B:93:0x0228  */
    /* JADX WARN: Code duplicated, block: B:94:0x022b  */
    /* JADX WARN: Code duplicated, block: B:95:0x022f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0233  */
    /* JADX WARN: Code duplicated, block: B:98:0x0241  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [int] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [int] */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v12 */
    /* JADX WARN: Type inference failed for: r25v13 */
    /* JADX WARN: Type inference failed for: r25v14 */
    /* JADX WARN: Type inference failed for: r25v20 */
    /* JADX WARN: Type inference failed for: r25v21 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r5v117 */
    /* JADX WARN: Type inference failed for: r5v155 */
    /* JADX WARN: Type inference failed for: r5v170 */
    public boolean bkdLevObjCol_TestPoint(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        CArrayList<CArrayList<Integer>> cArrayList;
        CArrayList<Integer> cArrayList2;
        int size;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        CObject cObject;
        int i16;
        ?? r5;
        ?? r25;
        int i17;
        int i18;
        ?? r26;
        CRunFrame cRunFrame = this;
        CRect cRect = new CRect();
        boolean z = false;
        boolean z2 = true;
        if (i3 == -1) {
            i6 = 1;
            i5 = cRunFrame.nLayers - 1;
        } else {
            if (i3 >= cRunFrame.nLayers) {
                return false;
            }
            i5 = i3;
            i6 = i3;
        }
        int i19 = cRunFrame.leWidth;
        int i20 = cRunFrame.leHeight;
        int i21 = i6;
        while (i21 <= i5) {
            CLayer cLayer = cRunFrame.layers[i21];
            boolean z3 = (cLayer.dwOptions & 32) != 0 ? z2 : z;
            boolean z4 = (cLayer.dwOptions & 64) != 0 ? z2 : z;
            boolean z5 = z3 | z4;
            boolean z6 = z;
            int i22 = cRunFrame.leX;
            boolean z7 = z2;
            int i23 = cRunFrame.leY;
            if ((cLayer.dwOptions & 3) == 0) {
                i7 = 2;
            } else {
                i7 = 2;
                if ((cLayer.dwOptions & 1) != 0) {
                    i22 = (int) (cLayer.xCoef * i22);
                }
                if ((cLayer.dwOptions & 2) != 0) {
                    i23 = (int) (cLayer.yCoef * i23);
                }
            }
            int i24 = i22 + cLayer.x;
            int i25 = i23 + cLayer.y;
            if (z3) {
                i24 %= i19;
            }
            if (z4) {
                i25 %= i20;
            }
            int i26 = 0;
            int i27 = 0;
            int i28 = cLayer.nBkdLOs;
            ?? r23 = z6;
            ?? r24 = z6;
            if (z5) {
                cArrayList = null;
            } else {
                CArrayList<CArrayList<Integer>> layerZones = cRunFrame.app.run.getLayerZones(i21);
                int i29 = (((cRunFrame.app.frame.leWidth + 512) - 1) / 512) + 2;
                cArrayList = layerZones;
                r23 = (((cRunFrame.app.frame.leHeight + 512) - 1) / 512) + 2;
                r24 = i29;
            }
            if (cArrayList == null) {
                i6 = i6;
                i24 = i24;
                cArrayList2 = null;
                size = i28;
            } else {
                int iMin = 0;
                if (i2 + i25 >= 0) {
                    iMin = Math.min(((i2 + i25) / 512) + 1, r23 - 1);
                }
                int iMin2 = 0;
                if (i + i24 >= 0) {
                    iMin2 = Math.min(((i + i24) / 512) + 1, r24 - 1);
                }
                CArrayList<Integer> cArrayList3 = cArrayList.get((iMin * r24) + iMin2);
                if (cArrayList3 != null) {
                    cArrayList2 = cArrayList3;
                    size = cArrayList3.size();
                } else {
                    cArrayList2 = cArrayList3;
                    size = 0;
                }
            }
            int i30 = 0;
            while (true) {
                i8 = i25;
                if (i30 < size) {
                    int i31 = size;
                    CLO lOFromIndex = cRunFrame.LOList.getLOFromIndex((short) (cLayer.nFirstLOIndex + i30));
                    if (cArrayList2 != null) {
                        lOFromIndex = cRunFrame.app.frame.LOList.getLOFromIndex(cArrayList2.get(i30).shortValue());
                    }
                    CArrayList<Integer> cArrayList4 = cArrayList2;
                    COI oIFromHandle = cRunFrame.app.OIList.getOIFromHandle(lOFromIndex.loOiHandle);
                    if (oIFromHandle == null || oIFromHandle.oiOC == null) {
                        i14 = i5;
                    } else {
                        COC coc = oIFromHandle.oiOC;
                        short s = oIFromHandle.oiType;
                        cRect.left = lOFromIndex.loX - i24;
                        cRect.top = lOFromIndex.loY - i8;
                        if (s < i7) {
                            short s2 = coc.ocObstacleType;
                            if (s2 != 0) {
                                i14 = i5;
                                if (s2 != 3 && s2 != 4) {
                                    short s3 = coc.ocColMode;
                                    cRect.right = cRect.left + coc.ocCx;
                                    cRect.bottom = cRect.top + coc.ocCy;
                                    r5 = s3;
                                    i16 = s2;
                                    cObject = null;
                                    if (z5) {
                                        r25 = r5;
                                    } else {
                                        switch (i26) {
                                            case 0:
                                                r25 = r5;
                                                if (!z3 && (cRect.left < 0 || cRect.right > i19)) {
                                                    if (z4 && (cRect.top < 0 || cRect.bottom > i20)) {
                                                        i26 = 3;
                                                        i27 |= 7;
                                                    } else {
                                                        i26 = 1;
                                                        i27 |= 1;
                                                    }
                                                } else if (z4 && (cRect.top < 0 || cRect.bottom > i20)) {
                                                    i26 = 2;
                                                    i27 |= 2;
                                                }
                                                break;
                                            case 1:
                                                r25 = r5;
                                                if (cRect.left < 0) {
                                                    cRect.left += i19;
                                                    cRect.right += i19;
                                                } else if (cRect.right > i19) {
                                                    cRect.left -= i19;
                                                    cRect.right -= i19;
                                                }
                                                i27 &= -2;
                                                i26 = 0;
                                                if ((i27 & 2) != 0) {
                                                    i26 = 2;
                                                }
                                                break;
                                            case 2:
                                                r25 = r5;
                                                if (cRect.top < 0) {
                                                    cRect.top += i20;
                                                    cRect.bottom += i20;
                                                } else if (cRect.bottom > i20) {
                                                    cRect.top -= i20;
                                                    cRect.bottom -= i20;
                                                }
                                                i27 &= -3;
                                                i26 = 0;
                                                if ((i27 & 1) != 0) {
                                                    i26 = 1;
                                                }
                                                break;
                                            case 3:
                                                if (cRect.left < 0) {
                                                    r25 = r5;
                                                    cRect.left += i19;
                                                    cRect.right += i19;
                                                } else {
                                                    r26 = r5;
                                                    r25 = r26;
                                                    if (cRect.right > i19) {
                                                        cRect.left -= i19;
                                                        cRect.right -= i19;
                                                        r25 = r26;
                                                    }
                                                }
                                                if (cRect.top < 0) {
                                                    cRect.top += i20;
                                                    cRect.bottom += i20;
                                                } else if (cRect.bottom > i20) {
                                                    cRect.top -= i20;
                                                    cRect.bottom -= i20;
                                                }
                                                i27 &= -5;
                                                i26 = 2;
                                                break;
                                            default:
                                                r25 = r5;
                                                break;
                                        }
                                    }
                                    if (i < cRect.left && i2 >= cRect.top && i < cRect.right && i2 < cRect.bottom && (i16 != 2 || i4 != 0)) {
                                        if (r25 != 0) {
                                            return z7;
                                        }
                                        if (i16 != 2) {
                                            i17 = 0;
                                        } else {
                                            i17 = 1;
                                        }
                                        CMask collisionMask = null;
                                        if (s < 2) {
                                            CImage imageFromHandle = cRunFrame.app.imageBank.getImageFromHandle(((COCBackground) coc).ocImage);
                                            if (imageFromHandle == null) {
                                                i18 = i17;
                                            } else {
                                                collisionMask = imageFromHandle.getMask(i17, 0, 1.0d, 1.0d);
                                                i18 = i17;
                                            }
                                        } else {
                                            i18 = i17;
                                            collisionMask = cObject.getCollisionMask(i18);
                                        }
                                        if (collisionMask == null) {
                                            return z7;
                                        }
                                        if (collisionMask != null && collisionMask.testPoint(i - cRect.left, i2 - cRect.top)) {
                                            return z7;
                                        }
                                    }
                                    if (i27 != 0) {
                                        i15 = i30;
                                    } else {
                                        i15 = i30 - 1;
                                    }
                                }
                            } else {
                                i14 = i5;
                            }
                        } else {
                            i14 = i5;
                            CObjectCommon cObjectCommon = (CObjectCommon) coc;
                            if ((cObjectCommon.ocOEFlags & 2) != 0) {
                                CObject cObjectFind_HeaderObject = cRunFrame.rhPtr.find_HeaderObject(lOFromIndex.loHandle);
                                cObject = cObjectFind_HeaderObject;
                                if (cObjectFind_HeaderObject != null) {
                                    int i32 = (cObjectCommon.ocFlags2 & 48) >> 4;
                                    if (i32 != 0 && i32 != 3) {
                                        if (i32 != 4) {
                                            boolean z8 = (cObjectCommon.ocFlags2 & 4) != 0 ? z7 : z6;
                                            cRect.left = (cObject.hoX - cRunFrame.leX) - cObject.hoImgXSpot;
                                            cRect.top = (cObject.hoY - cRunFrame.leY) - cObject.hoImgYSpot;
                                            cRect.right = cRect.left + cObject.hoImgWidth;
                                            cRect.bottom = cRect.top + cObject.hoImgHeight;
                                            i16 = i32;
                                            r5 = z8;
                                            if (z5) {
                                                r25 = r5;
                                            } else {
                                                switch (i26) {
                                                    case 0:
                                                        r25 = r5;
                                                        if (!z3) {
                                                            if (z4) {
                                                                i26 = 2;
                                                                i27 |= 2;
                                                            }
                                                        } else if (z4) {
                                                            i26 = 2;
                                                            i27 |= 2;
                                                        }
                                                        break;
                                                    case 1:
                                                        r25 = r5;
                                                        if (cRect.left < 0) {
                                                            cRect.left += i19;
                                                            cRect.right += i19;
                                                        } else if (cRect.right > i19) {
                                                            cRect.left -= i19;
                                                            cRect.right -= i19;
                                                        }
                                                        i27 &= -2;
                                                        i26 = 0;
                                                        if ((i27 & 2) != 0) {
                                                            i26 = 2;
                                                        }
                                                        break;
                                                    case 2:
                                                        r25 = r5;
                                                        if (cRect.top < 0) {
                                                            cRect.top += i20;
                                                            cRect.bottom += i20;
                                                        } else if (cRect.bottom > i20) {
                                                            cRect.top -= i20;
                                                            cRect.bottom -= i20;
                                                        }
                                                        i27 &= -3;
                                                        i26 = 0;
                                                        if ((i27 & 1) != 0) {
                                                            i26 = 1;
                                                        }
                                                        break;
                                                    case 3:
                                                        if (cRect.left < 0) {
                                                            r25 = r5;
                                                            cRect.left += i19;
                                                            cRect.right += i19;
                                                        } else {
                                                            r26 = r5;
                                                            r25 = r26;
                                                            if (cRect.right > i19) {
                                                                cRect.left -= i19;
                                                                cRect.right -= i19;
                                                                r25 = r26;
                                                            }
                                                        }
                                                        if (cRect.top < 0) {
                                                            cRect.top += i20;
                                                            cRect.bottom += i20;
                                                        } else if (cRect.bottom > i20) {
                                                            cRect.top -= i20;
                                                            cRect.bottom -= i20;
                                                        }
                                                        i27 &= -5;
                                                        i26 = 2;
                                                        break;
                                                    default:
                                                        r25 = r5;
                                                        break;
                                                }
                                            }
                                            if (i < cRect.left) {
                                            }
                                            if (i27 != 0) {
                                                i15 = i30;
                                            } else {
                                                i15 = i30 - 1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i30 = i15 + 1;
                        i25 = i8;
                        size = i31;
                        cArrayList2 = cArrayList4;
                        i5 = i14;
                        i7 = 2;
                    }
                    i15 = i30;
                    i30 = i15 + 1;
                    i25 = i8;
                    size = i31;
                    cArrayList2 = cArrayList4;
                    i5 = i14;
                    i7 = 2;
                }
            }
            int i33 = i5;
            if (cLayer.pBkd2 != null) {
                int i34 = 0;
                int i35 = 0;
                int size2 = cLayer.pBkd2.size();
                int i36 = 0;
                while (i36 < size2) {
                    CBkd2 cBkd2 = cLayer.pBkd2.get(i36);
                    if (cBkd2 == null) {
                        i9 = i34;
                        i10 = i35;
                    } else {
                        i9 = i34;
                        cRect.left = cBkd2.x - i24;
                        cRect.top = cBkd2.y - i8;
                        short s4 = cBkd2.obstacleType;
                        if (s4 != 0) {
                            i10 = i35;
                            if (s4 != 3 && s4 != 4) {
                                boolean z9 = cBkd2.colMode == 0 ? z7 : z6;
                                cRect.right = cRect.left + cBkd2.width;
                                cRect.bottom = cRect.top + cBkd2.height;
                                if (z5) {
                                    switch (i10) {
                                        case 0:
                                            if (z3 && (cRect.left < 0 || cRect.right > i19)) {
                                                if (z4 && (cRect.top < 0 || cRect.bottom > i20)) {
                                                    int i37 = i9 | 7;
                                                    i12 = 3;
                                                    i11 = i37;
                                                } else {
                                                    int i38 = i9 | 1;
                                                    i12 = 1;
                                                    i11 = i38;
                                                }
                                            } else if (z4 && (cRect.top < 0 || cRect.bottom > i20)) {
                                                int i39 = i9 | 2;
                                                i12 = 2;
                                                i11 = i39;
                                            } else {
                                                i11 = i9;
                                                i12 = i10;
                                            }
                                            break;
                                        case 1:
                                            if (cRect.left < 0) {
                                                cRect.left += i19;
                                                cRect.right += i19;
                                            } else if (cRect.right > i19) {
                                                cRect.left -= i19;
                                                cRect.right -= i19;
                                            }
                                            i11 = i9 & (-2);
                                            i12 = 0;
                                            if ((i11 & 2) != 0) {
                                                i12 = 2;
                                            }
                                            break;
                                        case 2:
                                            if (cRect.top < 0) {
                                                cRect.top += i20;
                                                cRect.bottom += i20;
                                            } else if (cRect.bottom > i20) {
                                                cRect.top -= i20;
                                                cRect.bottom -= i20;
                                            }
                                            i11 = i9 & (-3);
                                            i12 = 0;
                                            if ((i11 & 1) != 0) {
                                                i12 = 1;
                                            }
                                            break;
                                        case 3:
                                            if (cRect.left < 0) {
                                                cRect.left += i19;
                                                cRect.right += i19;
                                            } else if (cRect.right > i19) {
                                                cRect.left -= i19;
                                                cRect.right -= i19;
                                            }
                                            if (cRect.top < 0) {
                                                cRect.top += i20;
                                                cRect.bottom += i20;
                                            } else if (cRect.bottom > i20) {
                                                cRect.top -= i20;
                                                cRect.bottom -= i20;
                                            }
                                            i11 = i9 & (-5);
                                            i12 = 2;
                                            break;
                                        default:
                                            i11 = i9;
                                            i12 = i10;
                                            break;
                                    }
                                } else {
                                    i11 = i9;
                                    i12 = i10;
                                }
                                int i40 = i11;
                                if (i >= cRect.left && i2 >= cRect.top && i < cRect.right && i2 < cRect.bottom && (s4 != 2 || i4 != 0)) {
                                    if (z9) {
                                        return z7;
                                    }
                                    if (s4 != 2) {
                                        i13 = 0;
                                    } else {
                                        i13 = 1;
                                    }
                                    CMask mask = cRunFrame.app.imageBank.getImageFromHandle(cBkd2.img).getMask(i13, 0, 1.0d, 1.0d);
                                    if (mask == null) {
                                        return z7;
                                    }
                                    if (mask.testPoint(i - cRect.left, i2 - cRect.top)) {
                                        return z7;
                                    }
                                }
                                if (i40 == 0) {
                                    i35 = i12;
                                    i34 = i40;
                                } else {
                                    i36--;
                                    i35 = i12;
                                    i34 = i40;
                                }
                            }
                            i36++;
                            cRunFrame = this;
                            i = i;
                        } else {
                            i10 = i35;
                        }
                    }
                    i34 = i9;
                    i35 = i10;
                    i36++;
                    cRunFrame = this;
                    i = i;
                }
            }
            i21++;
            cRunFrame = this;
            z = z6;
            z2 = z7;
            i6 = i6;
            i5 = i33;
        }
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x0287  */
    /* JADX WARN: Code duplicated, block: B:113:0x028c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0290  */
    /* JADX WARN: Code duplicated, block: B:116:0x029c  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:121:0x02af  */
    /* JADX WARN: Code duplicated, block: B:122:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:124:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:128:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:134:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:135:0x0300  */
    /* JADX WARN: Code duplicated, block: B:136:0x0306  */
    /* JADX WARN: Code duplicated, block: B:138:0x030a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0316  */
    /* JADX WARN: Code duplicated, block: B:141:0x031a  */
    /* JADX WARN: Code duplicated, block: B:144:0x032c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0332  */
    /* JADX WARN: Code duplicated, block: B:146:0x0337  */
    /* JADX WARN: Code duplicated, block: B:158:0x035b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x035d  */
    /* JADX WARN: Code duplicated, block: B:180:0x038c  */
    /* JADX WARN: Code duplicated, block: B:182:0x0390  */
    /* JADX WARN: Code duplicated, block: B:183:0x0394  */
    /* JADX WARN: Code duplicated, block: B:185:0x0398  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:188:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:189:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:192:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:198:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:199:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:278:0x0597  */
    /* JADX WARN: Code duplicated, block: B:322:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x03c6 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [int] */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [int] */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v5 */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r31v5 */
    /* JADX WARN: Type inference failed for: r31v6 */
    /* JADX WARN: Type inference failed for: r31v7 */
    /* JADX WARN: Type inference failed for: r31v8 */
    /* JADX WARN: Type inference failed for: r31v9 */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r34v18 */
    /* JADX WARN: Type inference failed for: r34v19 */
    /* JADX WARN: Type inference failed for: r34v20 */
    /* JADX WARN: Type inference failed for: r34v21 */
    /* JADX WARN: Type inference failed for: r34v22 */
    /* JADX WARN: Type inference failed for: r34v23 */
    /* JADX WARN: Type inference failed for: r35v1 */
    /* JADX WARN: Type inference failed for: r36v1 */
    /* JADX WARN: Type inference failed for: r36v2 */
    /* JADX WARN: Type inference failed for: r36v3, types: [int] */
    /* JADX WARN: Type inference failed for: r36v4 */
    /* JADX WARN: Type inference failed for: r37v2 */
    /* JADX WARN: Type inference failed for: r37v3 */
    /* JADX WARN: Type inference failed for: r37v4 */
    /* JADX WARN: Type inference failed for: r5v101 */
    /* JADX WARN: Type inference failed for: r5v102 */
    /* JADX WARN: Type inference failed for: r5v103 */
    /* JADX WARN: Type inference failed for: r5v104 */
    /* JADX WARN: Type inference failed for: r5v131 */
    /* JADX WARN: Type inference failed for: r5v137 */
    /* JADX WARN: Type inference failed for: r5v143 */
    /* JADX WARN: Type inference failed for: r5v148 */
    /* JADX WARN: Type inference failed for: r5v154 */
    /* JADX WARN: Type inference failed for: r5v160 */
    /* JADX WARN: Type inference failed for: r5v161 */
    /* JADX WARN: Type inference failed for: r5v162 */
    /* JADX WARN: Type inference failed for: r5v163 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r6v16, types: [int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v82 */
    /* JADX WARN: Type inference failed for: r6v87 */
    /* JADX WARN: Type inference failed for: r6v88 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    public boolean bkdLevObjCol_TestRect(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        int i9;
        CArrayList<CArrayList<Integer>> cArrayList;
        ?? Min;
        ?? r27;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        CMask mask;
        ?? r33;
        ?? Min2;
        ?? r31;
        ?? r34;
        CArrayList<Integer> cArrayList2;
        int size;
        ?? r36;
        int i16;
        int i17;
        int i18;
        CObject cObject;
        int i19;
        ?? r37;
        int i20;
        int i21;
        CMask collisionMask;
        CImage imageFromHandle;
        int i22;
        int i23;
        CRect cRect = new CRect();
        CMask cMask = null;
        boolean z = false;
        boolean z2 = true;
        if (i5 == -1) {
            i8 = 1;
            i7 = this.nLayers - 1;
        } else {
            if (i5 >= this.nLayers) {
                return false;
            }
            i7 = i5;
            i8 = i5;
        }
        int i24 = this.leWidth;
        int i25 = this.leHeight;
        int i26 = i8;
        while (i26 <= i7) {
            CLayer cLayer = this.layers[i26];
            boolean z3 = (cLayer.dwOptions & 32) != 0 ? z2 : z;
            boolean z4 = (cLayer.dwOptions & 64) != 0 ? z2 : z;
            boolean z5 = z3 | z4;
            boolean z6 = z;
            int i27 = this.leX;
            boolean z7 = z2;
            int i28 = this.leY;
            if ((cLayer.dwOptions & 3) == 0) {
                i9 = 2;
            } else {
                i9 = 2;
                if ((cLayer.dwOptions & 1) != 0) {
                    i27 = (int) (cLayer.xCoef * i27);
                }
                if ((cLayer.dwOptions & 2) != 0) {
                    i28 = (int) (cLayer.yCoef * i28);
                }
            }
            int i29 = i27 + cLayer.x;
            int i30 = i28 + cLayer.y;
            if (z3) {
                i29 %= i24;
            }
            if (z4) {
                i30 %= i25;
            }
            int i31 = 0;
            int i32 = 0;
            int i33 = cLayer.nBkdLOs;
            CArrayList<Integer> cArrayList3 = null;
            ?? r24 = z6;
            ?? r25 = z6;
            if (!z5) {
                CArrayList<CArrayList<Integer>> layerZones = this.app.run.getLayerZones(i26);
                int i34 = (((this.app.frame.leWidth + 512) - 1) / 512) + 2;
                cArrayList = layerZones;
                r24 = (((this.app.frame.leHeight + 512) - 1) / 512) + 2;
                r25 = i34;
            } else {
                cArrayList = null;
            }
            boolean z8 = z6;
            if (cArrayList == null) {
                cMask = cMask;
                i8 = i8;
                Min = z6;
                r27 = z8;
            } else {
                ?? Min3 = i2 + i30 >= 0 ? Math.min(((i2 + i30) / 512) + 1, r24 - 1) : z8;
                if (((i2 + i4) - 1) + i30 < 0) {
                    Min = z6;
                    r27 = Min3;
                } else {
                    Min = Math.min(((((i2 + i4) - 1) + i30) / 512) + 1, r24 - 1);
                    r27 = Min3;
                }
            }
            ?? r6 = r27;
            ?? r5 = Min;
            while (true) {
                i10 = i29;
                if (r6 <= r5) {
                    boolean z9 = z6;
                    if (cArrayList == null) {
                        r33 = r5 == true ? 1 : 0;
                        Min2 = z6;
                        r31 = z9;
                    } else {
                        ?? Min4 = i + i10 >= 0 ? Math.min(((i + i10) / 512) + 1, r25 - 1) : z9;
                        if (((i + i3) - 1) + i10 < 0) {
                            Min2 = z6;
                            r31 = Min4;
                            r33 = r5;
                        } else {
                            Min2 = Math.min(((((i + i3) - 1) + i10) / 512) + 1, r25 - 1);
                            r31 = Min4;
                            r33 = r5;
                        }
                    }
                    ?? r7 = r31;
                    ?? r8 = Min2;
                    ?? r9 = r6;
                    int i35 = i32;
                    while (r7 <= r8) {
                        if (cArrayList == null) {
                            r34 = r8;
                            cArrayList2 = cArrayList3;
                            size = i33;
                        } else {
                            r34 = r8;
                            cArrayList3 = cArrayList.get((r9 * r25) + (r7 == true ? 1 : 0));
                            if (cArrayList3 == null) {
                                cArrayList = cArrayList;
                                r36 = r7 == true ? 1 : 0;
                                i16 = i30;
                            } else {
                                cArrayList2 = cArrayList3;
                                size = cArrayList3.size();
                                r34 = r34;
                            }
                            cArrayList = cArrayList;
                            r8 = r34;
                            r9 = r9;
                            i30 = i16;
                            i9 = 2;
                            r7 = r36 + 1;
                            i35 = i35;
                        }
                        int i36 = 0;
                        ?? r10 = r7;
                        i35 = i35;
                        while (i36 < size) {
                            int i37 = size;
                            ?? r38 = r10;
                            CLO lOFromIndex = this.LOList.getLOFromIndex((short) (cLayer.nFirstLOIndex + i36));
                            if (cArrayList2 != null) {
                                lOFromIndex = this.app.frame.LOList.getLOFromIndex(cArrayList2.get(i36).shortValue());
                            }
                            int i38 = i36;
                            COI oIFromHandle = this.app.OIList.getOIFromHandle(lOFromIndex.loOiHandle);
                            if (oIFromHandle == null || oIFromHandle.oiOC == null) {
                                i17 = i30;
                            } else {
                                COC coc = oIFromHandle.oiOC;
                                short s = oIFromHandle.oiType;
                                cRect.left = lOFromIndex.loX - i10;
                                cRect.top = lOFromIndex.loY - i30;
                                if (s < i9) {
                                    short s2 = coc.ocObstacleType;
                                    if (s2 != 0) {
                                        i17 = i30;
                                        if (s2 != 3 && s2 != 4) {
                                            short s3 = coc.ocColMode;
                                            cRect.right = cRect.left + coc.ocCx;
                                            cRect.bottom = cRect.top + coc.ocCy;
                                            r37 = s3;
                                            cObject = null;
                                            i20 = s2;
                                            if (z5) {
                                                switch (i31) {
                                                    case 0:
                                                        if (!z3 && (cRect.left < 0 || cRect.right > i24)) {
                                                            if (z4 && (cRect.top < 0 || cRect.bottom > i25)) {
                                                                i31 = 3;
                                                                i35 |= 7;
                                                            } else {
                                                                i31 = 1;
                                                                i35 |= 1;
                                                            }
                                                        } else if (z4 && (cRect.top < 0 || cRect.bottom > i25)) {
                                                            i31 = 2;
                                                            i35 |= 2;
                                                        }
                                                        break;
                                                    case 1:
                                                        if (cRect.left < 0) {
                                                            cRect.left += i24;
                                                            cRect.right += i24;
                                                        } else if (cRect.right > i24) {
                                                            cRect.left -= i24;
                                                            cRect.right -= i24;
                                                        }
                                                        i22 = i35 & (-2);
                                                        if ((i22 & 2) != 0) {
                                                            i35 = i22;
                                                            i31 = 0;
                                                        } else {
                                                            i35 = i22;
                                                            i31 = 2;
                                                        }
                                                        break;
                                                    case 2:
                                                        if (cRect.top < 0) {
                                                            cRect.top += i25;
                                                            cRect.bottom += i25;
                                                        } else if (cRect.bottom > i25) {
                                                            cRect.top -= i25;
                                                            cRect.bottom -= i25;
                                                        }
                                                        i23 = i35 & (-3);
                                                        if ((i23 & 1) != 0) {
                                                            i35 = i23;
                                                            i31 = 0;
                                                        } else {
                                                            i35 = i23;
                                                            i31 = 1;
                                                        }
                                                        break;
                                                    case 3:
                                                        if (cRect.left < 0) {
                                                            cRect.left += i24;
                                                            cRect.right += i24;
                                                        } else if (cRect.right > i24) {
                                                            cRect.left -= i24;
                                                            cRect.right -= i24;
                                                        }
                                                        if (cRect.top < 0) {
                                                            cRect.top += i25;
                                                            cRect.bottom += i25;
                                                        } else if (cRect.bottom > i25) {
                                                            cRect.top -= i25;
                                                            cRect.bottom -= i25;
                                                        }
                                                        i35 &= -5;
                                                        i31 = 2;
                                                        break;
                                                }
                                            }
                                            if (i + i3 > cRect.left && i2 + i4 > cRect.top && i < cRect.right && i2 < cRect.bottom && (i20 != 2 || i6 != 0)) {
                                                if (r37 != 0) {
                                                    return z7;
                                                }
                                                if (i20 == 2) {
                                                    i21 = 0;
                                                } else {
                                                    i21 = 1;
                                                }
                                                if (s < 2) {
                                                    imageFromHandle = this.app.imageBank.getImageFromHandle(((COCBackground) coc).ocImage);
                                                    if (imageFromHandle != null) {
                                                        collisionMask = imageFromHandle.getMask(i21, 0, 1.0d, 1.0d);
                                                    } else {
                                                        collisionMask = cMask;
                                                    }
                                                } else {
                                                    collisionMask = cObject.getCollisionMask(i21);
                                                }
                                                if (collisionMask == null) {
                                                    return z7;
                                                }
                                                if (collisionMask == null && collisionMask.testRect(0, i - cRect.left, i2 - cRect.top, i3, i4)) {
                                                    return z7;
                                                }
                                                cMask = collisionMask;
                                            }
                                            if (i35 != 0) {
                                                i18 = i38;
                                            } else {
                                                i18 = i38 - 1;
                                            }
                                        }
                                    } else {
                                        i17 = i30;
                                    }
                                } else {
                                    i17 = i30;
                                    CObjectCommon cObjectCommon = (CObjectCommon) coc;
                                    if ((cObjectCommon.ocOEFlags & 2) != 0) {
                                        CObject cObjectFind_HeaderObject = this.rhPtr.find_HeaderObject(lOFromIndex.loHandle);
                                        cObject = cObjectFind_HeaderObject;
                                        if (cObjectFind_HeaderObject != null && (i19 = (cObjectCommon.ocFlags2 & 48) >> 4) != 0 && i19 != 3 && i19 != 4) {
                                            r37 = (cObjectCommon.ocFlags2 & 4) != 0 ? z7 : z6;
                                            cRect.left = (cObject.hoX - this.leX) - cObject.hoImgXSpot;
                                            cRect.top = (cObject.hoY - this.leY) - cObject.hoImgYSpot;
                                            cRect.right = cRect.left + cObject.hoImgWidth;
                                            cRect.bottom = cRect.top + cObject.hoImgHeight;
                                            i20 = i19;
                                            if (z5) {
                                                switch (i31) {
                                                    case 0:
                                                        if (!z3) {
                                                            if (z4) {
                                                                i31 = 2;
                                                                i35 |= 2;
                                                            }
                                                        } else if (z4) {
                                                            i31 = 2;
                                                            i35 |= 2;
                                                        }
                                                        break;
                                                    case 1:
                                                        if (cRect.left < 0) {
                                                            cRect.left += i24;
                                                            cRect.right += i24;
                                                        } else if (cRect.right > i24) {
                                                            cRect.left -= i24;
                                                            cRect.right -= i24;
                                                        }
                                                        i22 = i35 & (-2);
                                                        if ((i22 & 2) != 0) {
                                                            i35 = i22;
                                                            i31 = 0;
                                                        } else {
                                                            i35 = i22;
                                                            i31 = 2;
                                                        }
                                                        break;
                                                    case 2:
                                                        if (cRect.top < 0) {
                                                            cRect.top += i25;
                                                            cRect.bottom += i25;
                                                        } else if (cRect.bottom > i25) {
                                                            cRect.top -= i25;
                                                            cRect.bottom -= i25;
                                                        }
                                                        i23 = i35 & (-3);
                                                        if ((i23 & 1) != 0) {
                                                            i35 = i23;
                                                            i31 = 0;
                                                        } else {
                                                            i35 = i23;
                                                            i31 = 1;
                                                        }
                                                        break;
                                                    case 3:
                                                        if (cRect.left < 0) {
                                                            cRect.left += i24;
                                                            cRect.right += i24;
                                                        } else if (cRect.right > i24) {
                                                            cRect.left -= i24;
                                                            cRect.right -= i24;
                                                        }
                                                        if (cRect.top < 0) {
                                                            cRect.top += i25;
                                                            cRect.bottom += i25;
                                                        } else if (cRect.bottom > i25) {
                                                            cRect.top -= i25;
                                                            cRect.bottom -= i25;
                                                        }
                                                        i35 &= -5;
                                                        i31 = 2;
                                                        break;
                                                }
                                            }
                                            if (i + i3 > cRect.left) {
                                                if (r37 != 0) {
                                                    return z7;
                                                }
                                                if (i20 == 2) {
                                                    i21 = 0;
                                                } else {
                                                    i21 = 1;
                                                }
                                                if (s < 2) {
                                                    imageFromHandle = this.app.imageBank.getImageFromHandle(((COCBackground) coc).ocImage);
                                                    if (imageFromHandle != null) {
                                                        collisionMask = imageFromHandle.getMask(i21, 0, 1.0d, 1.0d);
                                                    } else {
                                                        collisionMask = cMask;
                                                    }
                                                } else {
                                                    collisionMask = cObject.getCollisionMask(i21);
                                                }
                                                if (collisionMask == null) {
                                                    return z7;
                                                }
                                                if (collisionMask == null) {
                                                }
                                                cMask = collisionMask;
                                            }
                                            if (i35 != 0) {
                                                i18 = i38;
                                            } else {
                                                i18 = i38 - 1;
                                            }
                                        }
                                    }
                                }
                                i36 = i18 + 1;
                                size = i37;
                                r10 = r38 == true ? 1 : 0;
                                cArrayList2 = cArrayList2;
                                i30 = i17;
                                i9 = 2;
                                i35 = i35;
                            }
                            i18 = i38;
                            i36 = i18 + 1;
                            size = i37;
                            r10 = r38 == true ? 1 : 0;
                            cArrayList2 = cArrayList2;
                            i30 = i17;
                            i9 = 2;
                            i35 = i35;
                        }
                        r36 = r10;
                        i16 = i30;
                        i33 = size;
                        cArrayList3 = cArrayList2;
                        cArrayList = cArrayList;
                        r8 = r34;
                        r9 = r9;
                        i30 = i16;
                        i9 = 2;
                        r7 = r36 + 1;
                        i35 = i35;
                    }
                    boolean z10 = r7 == true ? 1 : 0;
                    i29 = i10;
                    r5 = r33;
                    i9 = 2;
                    r6 = (r9 == true ? 1 : 0) + 1;
                    i32 = i35;
                }
            }
            boolean z11 = r5 == true ? 1 : 0;
            boolean z12 = r6 == true ? 1 : 0;
            int i39 = i30;
            if (cLayer.pBkd2 != null) {
                int i40 = 0;
                int i41 = 0;
                int size2 = cLayer.pBkd2.size();
                int i42 = 0;
                while (i42 < size2) {
                    CBkd2 cBkd2 = cLayer.pBkd2.get(i42);
                    if (cBkd2 == null) {
                        i11 = i40;
                        i12 = i41;
                    } else {
                        i11 = i40;
                        cRect.left = cBkd2.x - i10;
                        cRect.top = cBkd2.y - i39;
                        short s4 = cBkd2.obstacleType;
                        if (s4 != 0) {
                            i12 = i41;
                            if (s4 != 3 && s4 != 4) {
                                boolean z13 = cBkd2.colMode == 0 ? z7 : z6;
                                cRect.right = cRect.left + cBkd2.width;
                                cRect.bottom = cRect.top + cBkd2.height;
                                if (z5) {
                                    switch (i12) {
                                        case 0:
                                            if (z3 && (cRect.left < 0 || cRect.right > i24)) {
                                                if (z4 && (cRect.top < 0 || cRect.bottom > i25)) {
                                                    int i43 = i11 | 7;
                                                    i14 = 3;
                                                    i13 = i43;
                                                } else {
                                                    int i44 = i11 | 1;
                                                    i14 = 1;
                                                    i13 = i44;
                                                }
                                            } else if (z4 && (cRect.top < 0 || cRect.bottom > i25)) {
                                                int i45 = i11 | 2;
                                                i14 = 2;
                                                i13 = i45;
                                            } else {
                                                i13 = i11;
                                                i14 = i12;
                                            }
                                            break;
                                        case 1:
                                            if (cRect.left < 0) {
                                                cRect.left += i24;
                                                cRect.right += i24;
                                            } else if (cRect.right > i24) {
                                                cRect.left -= i24;
                                                cRect.right -= i24;
                                            }
                                            i13 = i11 & (-2);
                                            i14 = 0;
                                            if ((i13 & 2) != 0) {
                                                i14 = 2;
                                            }
                                            break;
                                        case 2:
                                            if (cRect.top < 0) {
                                                cRect.top += i25;
                                                cRect.bottom += i25;
                                            } else if (cRect.bottom > i25) {
                                                cRect.top -= i25;
                                                cRect.bottom -= i25;
                                            }
                                            i13 = i11 & (-3);
                                            i14 = 0;
                                            if ((i13 & 1) != 0) {
                                                i14 = 1;
                                            }
                                            break;
                                        case 3:
                                            if (cRect.left < 0) {
                                                cRect.left += i24;
                                                cRect.right += i24;
                                            } else if (cRect.right > i24) {
                                                cRect.left -= i24;
                                                cRect.right -= i24;
                                            }
                                            if (cRect.top < 0) {
                                                cRect.top += i25;
                                                cRect.bottom += i25;
                                            } else if (cRect.bottom > i25) {
                                                cRect.top -= i25;
                                                cRect.bottom -= i25;
                                            }
                                            i13 = i11 & (-5);
                                            i14 = 2;
                                            break;
                                        default:
                                            i13 = i11;
                                            i14 = i12;
                                            break;
                                    }
                                } else {
                                    i13 = i11;
                                    i14 = i12;
                                }
                                int i46 = i13;
                                size2 = size2;
                                if (i + i3 > cRect.left && i2 + i4 > cRect.top && i < cRect.right && i2 < cRect.bottom && (s4 != 2 || i6 != 0)) {
                                    if (z13) {
                                        return z7;
                                    }
                                    if (s4 != 2) {
                                        i15 = 0;
                                    } else {
                                        i15 = 1;
                                    }
                                    CImage imageFromHandle2 = this.app.imageBank.getImageFromHandle(cBkd2.img);
                                    if (imageFromHandle2 == null) {
                                        mask = cMask;
                                    } else {
                                        mask = imageFromHandle2.getMask(i15, 0, 1.0d, 1.0d);
                                    }
                                    if (mask == null) {
                                        return z7;
                                    }
                                    if (!mask.testRect(0, i - cRect.left, i2 - cRect.top, i3, i4)) {
                                        cMask = mask;
                                    } else {
                                        return z7;
                                    }
                                }
                                if (i46 == 0) {
                                    i41 = i14;
                                    i40 = i46;
                                } else {
                                    i42--;
                                    i41 = i14;
                                    i40 = i46;
                                }
                            }
                            i42++;
                            size2 = size2;
                        } else {
                            i12 = i41;
                        }
                    }
                    i40 = i11;
                    i41 = i12;
                    i42++;
                    size2 = size2;
                }
            }
            cMask = cMask;
            i26++;
            z = z6;
            z2 = z7;
            i8 = i8;
        }
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:139:0x0416  */
    /* JADX WARN: Code duplicated, block: B:140:0x0419  */
    /* JADX WARN: Code duplicated, block: B:141:0x0423  */
    /* JADX WARN: Code duplicated, block: B:143:0x0427  */
    /* JADX WARN: Code duplicated, block: B:144:0x0436  */
    /* JADX WARN: Code duplicated, block: B:146:0x043e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0451  */
    /* JADX WARN: Code duplicated, block: B:150:0x0466  */
    /* JADX WARN: Code duplicated, block: B:152:0x046e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0484  */
    /* JADX WARN: Code duplicated, block: B:156:0x0490  */
    /* JADX WARN: Code duplicated, block: B:157:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:159:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:162:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:163:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:164:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:166:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:167:0x04df  */
    /* JADX WARN: Code duplicated, block: B:169:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:172:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:173:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:174:0x0500  */
    /* JADX WARN: Code duplicated, block: B:187:0x052a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x052c  */
    /* JADX WARN: Code duplicated, block: B:193:0x053b  */
    /* JADX WARN: Code duplicated, block: B:197:0x054f  */
    /* JADX WARN: Code duplicated, block: B:257:0x06ed A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:259:0x0701  */
    /* JADX WARN: Code duplicated, block: B:260:0x070c  */
    /* JADX WARN: Code duplicated, block: B:344:0x0972  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v178 */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r1v81 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2, types: [int] */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [int] */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v4 */
    /* JADX WARN: Type inference failed for: r31v5 */
    /* JADX WARN: Type inference failed for: r31v6 */
    /* JADX WARN: Type inference failed for: r31v7 */
    /* JADX WARN: Type inference failed for: r31v8 */
    /* JADX WARN: Type inference failed for: r34v31 */
    /* JADX WARN: Type inference failed for: r34v33 */
    /* JADX WARN: Type inference failed for: r34v34 */
    /* JADX WARN: Type inference failed for: r39v3 */
    /* JADX WARN: Type inference failed for: r39v4 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r41v1 */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r42v1 */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r42v3 */
    /* JADX WARN: Type inference failed for: r42v4 */
    /* JADX WARN: Type inference failed for: r43v10 */
    /* JADX WARN: Type inference failed for: r43v11 */
    /* JADX WARN: Type inference failed for: r43v12 */
    /* JADX WARN: Type inference failed for: r43v13 */
    /* JADX WARN: Type inference failed for: r43v14 */
    /* JADX WARN: Type inference failed for: r43v15 */
    /* JADX WARN: Type inference failed for: r47v30, types: [int] */
    /* JADX WARN: Type inference failed for: r47v31 */
    /* JADX WARN: Type inference failed for: r47v4 */
    /* JADX WARN: Type inference failed for: r50v0 */
    /* JADX WARN: Type inference failed for: r50v1 */
    /* JADX WARN: Type inference failed for: r50v10 */
    /* JADX WARN: Type inference failed for: r50v11 */
    /* JADX WARN: Type inference failed for: r50v12 */
    /* JADX WARN: Type inference failed for: r50v13 */
    /* JADX WARN: Type inference failed for: r50v14 */
    /* JADX WARN: Type inference failed for: r50v15 */
    /* JADX WARN: Type inference failed for: r50v16 */
    /* JADX WARN: Type inference failed for: r50v17 */
    /* JADX WARN: Type inference failed for: r50v18 */
    /* JADX WARN: Type inference failed for: r50v19 */
    /* JADX WARN: Type inference failed for: r50v2 */
    /* JADX WARN: Type inference failed for: r50v20 */
    /* JADX WARN: Type inference failed for: r50v3 */
    /* JADX WARN: Type inference failed for: r50v4 */
    /* JADX WARN: Type inference failed for: r50v5 */
    /* JADX WARN: Type inference failed for: r50v6 */
    /* JADX WARN: Type inference failed for: r50v7 */
    /* JADX WARN: Type inference failed for: r50v8 */
    /* JADX WARN: Type inference failed for: r50v9 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v69 */
    /* JADX WARN: Type inference failed for: r6v92 */
    public boolean bkdLevObjCol_TestSprite(CSprite cSprite, int i, int i2, int i3, float f, float f2, float f3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        CRect cRect;
        int i10;
        int i11;
        boolean z;
        int i12;
        int height;
        int i13;
        CMask cMask;
        CArrayList<CArrayList<Integer>> cArrayList;
        ?? Min;
        ?? r31;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        ?? r41;
        ?? Min2;
        ?? r42;
        ?? r43;
        int size;
        CArrayList<Integer> cArrayList2;
        CArrayList<CArrayList<Integer>> cArrayList3;
        int i22;
        int i23;
        ?? r47;
        int i24;
        int i25;
        int i26;
        CArrayList<Integer> cArrayList4;
        int i27;
        int i28;
        int i29;
        int i30;
        CObject cObject;
        int i31;
        int i32;
        int i33;
        ?? r1;
        ?? r50;
        int i34;
        ?? r51;
        char c;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        CMask cMask2;
        ?? r52;
        int i41;
        ?? r53;
        int i42;
        ?? r54;
        ?? r55;
        CRunFrame cRunFrame = this;
        int i43 = i4;
        CRect cRect2 = new CRect();
        int i44 = cSprite.sprLayer / 2;
        CLayer cLayer = cRunFrame.layers[i44];
        boolean z2 = (cLayer.dwOptions & 32) != 0;
        boolean z3 = (cLayer.dwOptions & 64) != 0;
        boolean z4 = z2 | z3;
        int i45 = cRunFrame.leWidth;
        int i46 = cRunFrame.leHeight;
        int i47 = cRunFrame.leX;
        int i48 = cRunFrame.leY;
        if ((cLayer.dwOptions & 3) != 0) {
            if ((cLayer.dwOptions & 1) != 0) {
                i47 = (int) (i47 * cLayer.xCoef);
            }
            if ((cLayer.dwOptions & 2) != 0) {
                i48 = (int) (i48 * cLayer.yCoef);
            }
        }
        int i49 = i47 + cLayer.x;
        int i50 = i48 + cLayer.y;
        if (!z2) {
            i6 = i49;
        } else {
            i6 = i49 % i45;
        }
        if (!z3) {
            i7 = i50;
        } else {
            i7 = i50 % i46;
        }
        int i51 = cSprite.sprFlags;
        boolean z5 = (i51 & 256) != 0;
        CRect cRect3 = new CRect();
        int i52 = i;
        cRect3.left = i2;
        cRect3.top = i3;
        if (i == 0) {
            i52 = cSprite.sprImg;
        }
        int i53 = 0;
        if (!z5) {
            i8 = i45;
            i9 = i46;
            i10 = i52;
            z = false;
            i11 = 2;
            cRect = cRect3;
            i12 = i51;
            CMask spriteMask = cRunFrame.rhPtr.spriteGen.getSpriteMask(cSprite, i10, 4096, f, f2, f3);
            if (spriteMask == null) {
                cRect.left = cSprite.sprX1new;
                cRect.right = cSprite.sprX2new;
                cRect.top = cSprite.sprY1new;
                cRect.bottom = cSprite.sprY2new;
                int i54 = cRect.right - cRect.left;
                height = cRect.bottom - cRect.top;
                z5 = true;
                i13 = i54;
                cMask = spriteMask;
            } else {
                if ((cSprite.sprFlags & 4194304) == 0) {
                    cRect.left -= spriteMask.getSpotX();
                    cRect.top -= spriteMask.getSpotY();
                }
                int width = spriteMask.getWidth();
                height = spriteMask.getHeight();
                cRect.right = cRect.left + width;
                cRect.bottom = cRect.top + height;
                i13 = width;
                cMask = spriteMask;
            }
        } else {
            i8 = i45;
            i9 = i46;
            cRect = cRect3;
            i10 = i52;
            i11 = 2;
            z = false;
            i12 = i51;
            if (i10 == 0 || i10 == cSprite.sprImg || (i12 & 8192) != 0) {
                cRect.left = cSprite.sprX1new;
                cRect.right = cSprite.sprX2new;
                cRect.top = cSprite.sprY1new;
                cRect.bottom = cSprite.sprY2new;
                int i55 = cRect.right - cRect.left;
                height = cRect.bottom - cRect.top;
                i13 = i55;
                cMask = null;
            } else {
                CImage imageFromHandle = cRunFrame.app.imageBank.getImageFromHandle(i10);
                if (imageFromHandle != null) {
                    cRect.left -= imageFromHandle.getXSpot();
                    cRect.top -= imageFromHandle.getYSpot();
                    int width2 = imageFromHandle.getWidth();
                    int height2 = imageFromHandle.getHeight();
                    cRect.right = cRect.left + width2;
                    cRect.bottom = cRect.top + height2;
                    i13 = width2;
                    height = height2;
                    cMask = null;
                } else {
                    cRect.left = cSprite.sprX1new;
                    cRect.right = cSprite.sprX2new;
                    cRect.top = cSprite.sprY1new;
                    cRect.bottom = cSprite.sprY2new;
                    i13 = cRect.right - cRect.left;
                    height = cRect.bottom - cRect.top;
                    cMask = null;
                }
            }
        }
        if (i43 != 0) {
            if (i43 > height) {
                i43 = height;
            }
            cRect.top += height - i43;
            if (cMask != null) {
                i53 = height - i43;
            }
            height = i43;
        }
        int i56 = cLayer.nBkdLOs;
        ?? r23 = z;
        ?? r26 = z;
        if (z4) {
            cArrayList = null;
        } else {
            CArrayList<CArrayList<Integer>> layerZones = cRunFrame.app.run.getLayerZones(i44);
            int i57 = (((cRunFrame.app.frame.leWidth + 512) - 1) / 512) + 2;
            cArrayList = layerZones;
            r23 = (((cRunFrame.app.frame.leHeight + 512) - 1) / 512) + 2;
            r26 = i57;
        }
        boolean z6 = z;
        boolean z7 = z;
        if (cArrayList != null) {
            ?? Min3 = cRect.top + i7 >= 0 ? Math.min(((cRect.top + i7) / 512) + 1, r23 - 1) : z7;
            if (cRect.bottom + i7 < 0) {
                Min = z6;
                r31 = Min3;
            } else {
                Min = Math.min(((cRect.bottom + i7) / 512) + 1, r23 - 1);
                r31 = Min3;
            }
        } else {
            Min = z6;
            r31 = z7;
        }
        int i58 = i53;
        CArrayList<Integer> cArrayList5 = null;
        int i59 = i58;
        CMask mask = null;
        int i60 = i56;
        char c2 = 0;
        int i61 = r31 == true ? 1 : 0;
        int i62 = 0;
        ?? r2 = Min;
        while (true) {
            char c3 = c2;
            if (i61 <= r2) {
                boolean z8 = z;
                boolean z9 = z;
                if (cArrayList == null) {
                    r41 = r2 == true ? 1 : 0;
                    Min2 = z8;
                    r42 = z9;
                } else {
                    ?? Min4 = cRect.left + i6 >= 0 ? Math.min(((cRect.left + i6) / 512) + 1, r26 - 1) : z9;
                    if (cRect.right + i6 < 0) {
                        Min2 = z8;
                        r42 = Min4;
                        r41 = r2;
                    } else {
                        Min2 = Math.min(((cRect.right + i6) / 512) + 1, r26 - 1);
                        r42 = Min4;
                        r41 = r2;
                    }
                }
                ?? r6 = r42;
                CArrayList<Integer> cArrayList6 = cArrayList5;
                int i63 = i60;
                int i64 = i43;
                int i65 = i59;
                CMask cMask3 = mask;
                char c4 = c3;
                ?? r3 = Min2;
                int i66 = i62;
                while (r6 <= r3) {
                    if (cArrayList == null) {
                        r43 = r3;
                        size = i63;
                        cArrayList2 = cArrayList6;
                    } else {
                        r43 = r3;
                        cArrayList6 = cArrayList.get(((i61 == true ? 1 : 0) * r26) + (r6 == true ? 1 : 0));
                        if (cArrayList6 == null) {
                            cArrayList3 = cArrayList;
                            i22 = i61 == true ? 1 : 0;
                            r47 = r6 == true ? 1 : 0;
                            i23 = i8;
                            i24 = height;
                            i25 = i12;
                            i26 = i9;
                        } else {
                            size = cArrayList6.size();
                            cArrayList2 = cArrayList6;
                            r43 = r43;
                        }
                        height = i24;
                        i9 = i26;
                        i12 = i25;
                        r3 = r43;
                        i61 = i22;
                        i11 = 2;
                        i8 = i23;
                        r6 = r47 + 1;
                        cArrayList = cArrayList3;
                        i66 = i66;
                        c4 = c4;
                    }
                    int i67 = i65;
                    int i68 = 0;
                    i66 = i66;
                    c4 = c4;
                    ?? r39 = r6;
                    while (i68 < size) {
                        CArrayList<CArrayList<Integer>> cArrayList7 = cArrayList;
                        int i69 = size;
                        CLO lOFromIndex = cRunFrame.LOList.getLOFromIndex((short) (cLayer.nFirstLOIndex + i68));
                        if (cArrayList2 != null) {
                            lOFromIndex = cRunFrame.app.frame.LOList.getLOFromIndex(cArrayList2.get(i68).shortValue());
                        }
                        int i70 = i66;
                        COI oIFromHandle = cRunFrame.app.OIList.getOIFromHandle(lOFromIndex.loOiHandle);
                        if (oIFromHandle == null || oIFromHandle.oiOC == null) {
                            cArrayList4 = cArrayList2;
                            i27 = height;
                        } else {
                            COC coc = oIFromHandle.oiOC;
                            cArrayList4 = cArrayList2;
                            short s = oIFromHandle.oiType;
                            cRect2.left = lOFromIndex.loX - i6;
                            cRect2.top = lOFromIndex.loY - i7;
                            if (s < i11) {
                                short s2 = coc.ocObstacleType;
                                if (s2 != 0) {
                                    i30 = height;
                                    if (s2 != 3) {
                                        if (s2 == 4) {
                                            cArrayList4 = cArrayList4;
                                            i27 = i30;
                                        } else {
                                            short s3 = coc.ocColMode;
                                            cRect2.right = cRect2.left + coc.ocCx;
                                            cRect2.bottom = cRect2.top + coc.ocCy;
                                            r1 = s3;
                                            cObject = null;
                                            i33 = s2;
                                            i32 = 4;
                                            if (z4) {
                                                r50 = r1;
                                                i34 = i8;
                                                i12 = i12;
                                                i9 = i9;
                                            } else {
                                                switch (c4) {
                                                    case 0:
                                                        r50 = r1;
                                                        i34 = i8;
                                                        i12 = i12;
                                                        i9 = i9;
                                                        if (!z2 && (cRect2.left < 0 || cRect2.right > i34)) {
                                                            if (z3 && (cRect2.top < 0 || cRect2.bottom > i9)) {
                                                                c = 3;
                                                                i35 = i70 | 7;
                                                                r51 = r50;
                                                            } else {
                                                                c = 1;
                                                                i35 = i70 | 1;
                                                                r51 = r50;
                                                            }
                                                            break;
                                                        } else if (!z3 && (cRect2.top < 0 || cRect2.bottom > i9)) {
                                                            c = 2;
                                                            i35 = i70 | 2;
                                                            r51 = r50;
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        r52 = r1;
                                                        i34 = i8;
                                                        i12 = i12;
                                                        i9 = i9;
                                                        if (cRect2.left < 0) {
                                                            cRect2.left += i34;
                                                            cRect2.right += i34;
                                                        } else if (cRect2.right > i34) {
                                                            cRect2.left -= i34;
                                                            cRect2.right -= i34;
                                                        }
                                                        i41 = i70 & (-2);
                                                        if ((i41 & 2) != 0) {
                                                            c = 0;
                                                            i35 = i41;
                                                            r51 = r52;
                                                        } else {
                                                            c = 2;
                                                            i35 = i41;
                                                            r51 = r52;
                                                        }
                                                        break;
                                                    case 2:
                                                        r53 = r1;
                                                        i34 = i8;
                                                        i12 = i12;
                                                        i9 = i9;
                                                        if (cRect2.top < 0) {
                                                            cRect2.top += i9;
                                                            cRect2.bottom += i9;
                                                        } else if (cRect2.bottom > i9) {
                                                            cRect2.top -= i9;
                                                            cRect2.bottom -= i9;
                                                        }
                                                        i42 = i70 & (-3);
                                                        if ((i42 & 1) != 0) {
                                                            c = 0;
                                                            i35 = i42;
                                                            r51 = r53;
                                                        } else {
                                                            c = 1;
                                                            i35 = i42;
                                                            r51 = r53;
                                                        }
                                                        break;
                                                    case 3:
                                                        if (cRect2.left < 0) {
                                                            i34 = i8;
                                                            r55 = r1;
                                                            cRect2.left += i34;
                                                            cRect2.right += i34;
                                                        } else {
                                                            r54 = r1;
                                                            i34 = i8;
                                                            r55 = r54;
                                                            if (cRect2.right > i34) {
                                                                cRect2.left -= i34;
                                                                cRect2.right -= i34;
                                                                r55 = r54;
                                                            }
                                                        }
                                                        if (cRect2.top < 0) {
                                                            int i71 = i9;
                                                            cRect2.top += i71;
                                                            cRect2.bottom += i71;
                                                            i12 = i12;
                                                            i9 = i9;
                                                        } else {
                                                            i12 = i12;
                                                            i9 = i9;
                                                            if (cRect2.bottom > i9) {
                                                                cRect2.top -= i9;
                                                                cRect2.bottom -= i9;
                                                            }
                                                        }
                                                        c = 2;
                                                        i35 = i70 & (-5);
                                                        r51 = r55;
                                                        break;
                                                    default:
                                                        r50 = r1;
                                                        i34 = i8;
                                                        i12 = i12;
                                                        i9 = i9;
                                                        break;
                                                }
                                                i36 = i35;
                                                if (cRect.right > cRect2.left || cRect.bottom <= cRect2.top || cRect.left >= cRect2.right || cRect.top >= cRect2.bottom) {
                                                    i37 = i64;
                                                    i27 = i30;
                                                } else if (i33 == 2 && i5 == 0) {
                                                    i37 = i64;
                                                    i27 = i30;
                                                } else if (r51 != 0) {
                                                    if (z5) {
                                                        return true;
                                                    }
                                                    if ((cMask == null && cMask == null) || cMask.testRect(i67, cRect2.left - cRect.left, cRect2.top - cRect.top, cRect2.right - cRect2.left, cRect2.bottom - cRect2.top)) {
                                                        return true;
                                                    }
                                                    i37 = i64;
                                                    i27 = i30;
                                                } else {
                                                    if (i33 != 2) {
                                                        i38 = 0;
                                                    } else {
                                                        i38 = 1;
                                                    }
                                                    CMask collisionMask = null;
                                                    if (s < 2) {
                                                        CImage imageFromHandle2 = cRunFrame.app.imageBank.getImageFromHandle(((COCBackground) coc).ocImage);
                                                        if (imageFromHandle2 == null) {
                                                            i39 = i38;
                                                        } else {
                                                            collisionMask = imageFromHandle2.getMask(i38, 0, 1.0d, 1.0d);
                                                            i39 = i38;
                                                        }
                                                    } else {
                                                        i39 = i38;
                                                        collisionMask = cObject.getCollisionMask(i39);
                                                    }
                                                    if (z5) {
                                                        if (collisionMask == null) {
                                                            return true;
                                                        }
                                                        CMask cMask4 = collisionMask;
                                                        int i72 = cRect.left - cRect2.left;
                                                        int i73 = cRect.top - cRect2.top;
                                                        i37 = i64;
                                                        int i74 = i30;
                                                        if (cMask4.testRect(0, i72, i73, i13, i74)) {
                                                            return true;
                                                        }
                                                        cMask3 = cMask4;
                                                        i27 = i74;
                                                    } else {
                                                        CMask cMask5 = collisionMask;
                                                        i37 = i64;
                                                        i27 = i30;
                                                        if (i37 == 0) {
                                                            i40 = 0;
                                                        } else {
                                                            if (i37 > i27) {
                                                                i37 = i27;
                                                            }
                                                            i40 = i27 - i37;
                                                        }
                                                        if (cMask5 == null) {
                                                            int i75 = i40;
                                                            i40 = i75;
                                                            if (cMask.testRect(i75, cRect2.left - cRect.left, cRect2.top - cRect.top, cRect2.right - cRect2.left, cRect2.bottom - cRect2.top)) {
                                                                return true;
                                                            }
                                                            cMask2 = cMask5;
                                                        } else if (cMask == null) {
                                                            cMask2 = cMask5;
                                                            if (cMask5.testRect(0, cRect.left - cRect2.left, cRect.top - cRect2.top, i13, i27)) {
                                                                return true;
                                                            }
                                                        } else {
                                                            CMask cMask6 = cMask;
                                                            cMask2 = cMask5;
                                                            cMask = cMask6;
                                                            if (cMask5.testMask(0, cRect2.left, cRect2.top, cMask6, i40, cRect.left, cRect.top)) {
                                                                return true;
                                                            }
                                                        }
                                                        cMask3 = cMask2;
                                                        i67 = i40;
                                                    }
                                                }
                                                if (i36 != 0) {
                                                    i8 = i34;
                                                    i28 = i68;
                                                    c4 = c;
                                                    i29 = i36;
                                                    i64 = i37;
                                                } else {
                                                    i28 = i68 - 1;
                                                    i64 = i37;
                                                    i8 = i34;
                                                    c4 = c;
                                                    i29 = i36;
                                                }
                                            }
                                            i35 = i70;
                                            c = c4;
                                            r51 = r50;
                                            i36 = i35;
                                            if (cRect.right > cRect2.left) {
                                                i37 = i64;
                                                i27 = i30;
                                            } else {
                                                i37 = i64;
                                                i27 = i30;
                                            }
                                            if (i36 != 0) {
                                                i8 = i34;
                                                i28 = i68;
                                                c4 = c;
                                                i29 = i36;
                                                i64 = i37;
                                            } else {
                                                i28 = i68 - 1;
                                                i64 = i37;
                                                i8 = i34;
                                                c4 = c;
                                                i29 = i36;
                                            }
                                        }
                                    }
                                } else {
                                    i30 = height;
                                }
                                cArrayList4 = cArrayList4;
                                i27 = i30;
                            } else {
                                i30 = height;
                                CObjectCommon cObjectCommon = (CObjectCommon) coc;
                                if ((cObjectCommon.ocOEFlags & 2) != 0) {
                                    CObject cObjectFind_HeaderObject = cRunFrame.rhPtr.find_HeaderObject(lOFromIndex.loHandle);
                                    cObject = cObjectFind_HeaderObject;
                                    if (cObjectFind_HeaderObject == null || (i31 = (cObjectCommon.ocFlags2 & 48) >> 4) == 0 || i31 == 3 || i31 == 4) {
                                        cArrayList4 = cArrayList4;
                                        i27 = i30;
                                    } else {
                                        i32 = 4;
                                        boolean z10 = (cObjectCommon.ocFlags2 & 4) != 0 ? true : z;
                                        cRect2.left = (cObject.hoX - cRunFrame.leX) - cObject.hoImgXSpot;
                                        cRect2.top = (cObject.hoY - cRunFrame.leY) - cObject.hoImgYSpot;
                                        cRect2.right = cRect2.left + cObject.hoImgWidth;
                                        cRect2.bottom = cRect2.top + cObject.hoImgHeight;
                                        i33 = i31;
                                        r1 = z10;
                                        if (z4) {
                                            r50 = r1;
                                            i34 = i8;
                                            i12 = i12;
                                            i9 = i9;
                                        } else {
                                            switch (c4) {
                                                case 0:
                                                    r50 = r1;
                                                    i34 = i8;
                                                    i12 = i12;
                                                    i9 = i9;
                                                    if (!z2) {
                                                        if (!z3) {
                                                        }
                                                    } else if (!z3) {
                                                    }
                                                    break;
                                                case 1:
                                                    r52 = r1;
                                                    i34 = i8;
                                                    i12 = i12;
                                                    i9 = i9;
                                                    if (cRect2.left < 0) {
                                                        cRect2.left += i34;
                                                        cRect2.right += i34;
                                                    } else if (cRect2.right > i34) {
                                                        cRect2.left -= i34;
                                                        cRect2.right -= i34;
                                                    }
                                                    i41 = i70 & (-2);
                                                    if ((i41 & 2) != 0) {
                                                        c = 0;
                                                        i35 = i41;
                                                        r51 = r52;
                                                    } else {
                                                        c = 2;
                                                        i35 = i41;
                                                        r51 = r52;
                                                    }
                                                    break;
                                                case 2:
                                                    r53 = r1;
                                                    i34 = i8;
                                                    i12 = i12;
                                                    i9 = i9;
                                                    if (cRect2.top < 0) {
                                                        cRect2.top += i9;
                                                        cRect2.bottom += i9;
                                                    } else if (cRect2.bottom > i9) {
                                                        cRect2.top -= i9;
                                                        cRect2.bottom -= i9;
                                                    }
                                                    i42 = i70 & (-3);
                                                    if ((i42 & 1) != 0) {
                                                        c = 0;
                                                        i35 = i42;
                                                        r51 = r53;
                                                    } else {
                                                        c = 1;
                                                        i35 = i42;
                                                        r51 = r53;
                                                    }
                                                    break;
                                                case 3:
                                                    if (cRect2.left < 0) {
                                                        i34 = i8;
                                                        r55 = r1;
                                                        cRect2.left += i34;
                                                        cRect2.right += i34;
                                                    } else {
                                                        r54 = r1;
                                                        i34 = i8;
                                                        r55 = r54;
                                                        if (cRect2.right > i34) {
                                                            cRect2.left -= i34;
                                                            cRect2.right -= i34;
                                                            r55 = r54;
                                                        }
                                                    }
                                                    if (cRect2.top < 0) {
                                                        int i76 = i9;
                                                        cRect2.top += i76;
                                                        cRect2.bottom += i76;
                                                        i12 = i12;
                                                        i9 = i9;
                                                    } else {
                                                        i12 = i12;
                                                        i9 = i9;
                                                        if (cRect2.bottom > i9) {
                                                            cRect2.top -= i9;
                                                            cRect2.bottom -= i9;
                                                        }
                                                    }
                                                    c = 2;
                                                    i35 = i70 & (-5);
                                                    r51 = r55;
                                                    break;
                                                default:
                                                    r50 = r1;
                                                    i34 = i8;
                                                    i12 = i12;
                                                    i9 = i9;
                                                    break;
                                            }
                                            i36 = i35;
                                            if (cRect.right > cRect2.left) {
                                                i37 = i64;
                                                i27 = i30;
                                            } else {
                                                i37 = i64;
                                                i27 = i30;
                                            }
                                            if (i36 != 0) {
                                                i8 = i34;
                                                i28 = i68;
                                                c4 = c;
                                                i29 = i36;
                                                i64 = i37;
                                            } else {
                                                i28 = i68 - 1;
                                                i64 = i37;
                                                i8 = i34;
                                                c4 = c;
                                                i29 = i36;
                                            }
                                        }
                                        i35 = i70;
                                        c = c4;
                                        r51 = r50;
                                        i36 = i35;
                                        if (cRect.right > cRect2.left) {
                                            i37 = i64;
                                            i27 = i30;
                                        } else {
                                            i37 = i64;
                                            i27 = i30;
                                        }
                                        if (i36 != 0) {
                                            i8 = i34;
                                            i28 = i68;
                                            c4 = c;
                                            i29 = i36;
                                            i64 = i37;
                                        } else {
                                            i28 = i68 - 1;
                                            i64 = i37;
                                            i8 = i34;
                                            c4 = c;
                                            i29 = i36;
                                        }
                                    }
                                } else {
                                    cArrayList4 = cArrayList4;
                                    i27 = i30;
                                }
                            }
                            i68 = i28 + 1;
                            height = i27;
                            i9 = i9;
                            size = i69;
                            i12 = i12;
                            cArrayList = cArrayList7;
                            i61 = i61;
                            r39 = r39;
                            i11 = 2;
                            i8 = i8;
                            cArrayList2 = cArrayList4;
                            i66 = i29;
                            c4 = c4;
                        }
                        i29 = i70;
                        i28 = i68;
                        i64 = i64;
                        i68 = i28 + 1;
                        height = i27;
                        i9 = i9;
                        size = i69;
                        i12 = i12;
                        cArrayList = cArrayList7;
                        i61 = i61;
                        r39 = r39;
                        i11 = 2;
                        i8 = i8;
                        cArrayList2 = cArrayList4;
                        i66 = i29;
                        c4 = c4;
                    }
                    cArrayList3 = cArrayList;
                    i63 = size;
                    i22 = i61;
                    CArrayList<Integer> cArrayList8 = cArrayList2;
                    i23 = i8;
                    r47 = r39;
                    i24 = height;
                    i25 = i12;
                    i26 = i9;
                    i64 = i64;
                    i65 = i67;
                    cArrayList6 = cArrayList8;
                    height = i24;
                    i9 = i26;
                    i12 = i25;
                    r3 = r43;
                    i61 = i22;
                    i11 = 2;
                    i8 = i23;
                    r6 = r47 + 1;
                    cArrayList = cArrayList3;
                    i66 = i66;
                    c4 = c4;
                }
                boolean z11 = i61 == true ? 1 : 0;
                boolean z12 = r6 == true ? 1 : 0;
                i12 = i12;
                r2 = r41;
                i11 = 2;
                i61 = (z11 ? 1 : 0) + 1;
                i8 = i8;
                c2 = c4;
                mask = cMask3;
                i59 = i65;
                i43 = i64;
                i60 = i63;
                cArrayList5 = cArrayList6;
                cArrayList = cArrayList;
                i62 = i66;
            } else {
                boolean z13 = r2 == true ? 1 : 0;
                boolean z14 = i61 == true ? 1 : 0;
                int i77 = i8;
                int i78 = height;
                int i79 = i9;
                if (cLayer.pBkd2 != null) {
                    int size2 = cLayer.pBkd2.size();
                    int i80 = 0;
                    int i81 = 0;
                    int i82 = i59;
                    int i83 = 0;
                    while (i83 < size2) {
                        CBkd2 cBkd2 = cLayer.pBkd2.get(i83);
                        if (cBkd2 == null) {
                            i14 = i81;
                            i15 = i80;
                        } else {
                            i14 = i81;
                            cRect2.left = cBkd2.x - i6;
                            cRect2.top = cBkd2.y - i7;
                            short s4 = cBkd2.obstacleType;
                            if (s4 != 0) {
                                int i84 = i80;
                                if (s4 == 3 || s4 == 4) {
                                    i15 = i84;
                                } else {
                                    boolean z15 = cBkd2.colMode == 0 ? true : z;
                                    cRect2.right = cRect2.left + cBkd2.width;
                                    cRect2.bottom = cRect2.top + cBkd2.height;
                                    if (z4) {
                                        switch (i14) {
                                            case 0:
                                                if (z2 && (cRect2.left < 0 || cRect2.right > i77)) {
                                                    if (z3 && (cRect2.top < 0 || cRect2.bottom > i79)) {
                                                        i16 = 3;
                                                        i17 = i84 | 7;
                                                    } else {
                                                        i16 = 1;
                                                        i17 = i84 | 1;
                                                    }
                                                } else if (z3 && (cRect2.top < 0 || cRect2.bottom > i79)) {
                                                    i16 = 2;
                                                    i17 = i84 | 2;
                                                } else {
                                                    i16 = i14;
                                                    i17 = i84;
                                                }
                                                break;
                                            case 1:
                                                if (cRect2.left < 0) {
                                                    int i85 = i77;
                                                    cRect2.left += i85;
                                                    cRect2.right += i85;
                                                } else if (cRect2.right > i77) {
                                                    int i86 = i77;
                                                    cRect2.left -= i86;
                                                    cRect2.right -= i86;
                                                }
                                                int i87 = i84 & (-2);
                                                if ((i87 & 2) == 0) {
                                                    i17 = i87;
                                                    i16 = 0;
                                                } else {
                                                    i17 = i87;
                                                    i16 = 2;
                                                }
                                                break;
                                            case 2:
                                                if (cRect2.top < 0) {
                                                    cRect2.top += i79;
                                                    cRect2.bottom += i79;
                                                } else if (cRect2.bottom > i79) {
                                                    cRect2.top -= i79;
                                                    cRect2.bottom -= i79;
                                                }
                                                int i88 = i84 & (-3);
                                                if ((i88 & 1) == 0) {
                                                    i17 = i88;
                                                    i16 = 0;
                                                } else {
                                                    i17 = i88;
                                                    i16 = 1;
                                                }
                                                break;
                                            case 3:
                                                if (cRect2.left < 0) {
                                                    int i89 = i77;
                                                    cRect2.left += i89;
                                                    cRect2.right += i89;
                                                } else if (cRect2.right > i77) {
                                                    int i90 = i77;
                                                    cRect2.left -= i90;
                                                    cRect2.right -= i90;
                                                }
                                                if (cRect2.top < 0) {
                                                    cRect2.top += i79;
                                                    cRect2.bottom += i79;
                                                } else if (cRect2.bottom > i79) {
                                                    cRect2.top -= i79;
                                                    cRect2.bottom -= i79;
                                                }
                                                i17 = i84 & (-5);
                                                i16 = 2;
                                                break;
                                            default:
                                                i16 = i14;
                                                i17 = i84;
                                                break;
                                        }
                                    } else {
                                        i16 = i14;
                                        i17 = i84;
                                    }
                                    int i91 = i16;
                                    size2 = size2;
                                    if (cRect.right > cRect2.left && cRect.bottom > cRect2.top && cRect.left < cRect2.right && cRect.top < cRect2.bottom && (s4 != 2 || i5 != 0)) {
                                        if (!z15) {
                                            if (s4 != 2) {
                                                i21 = 0;
                                            } else {
                                                i21 = 1;
                                            }
                                            CImage imageFromHandle3 = cRunFrame.app.imageBank.getImageFromHandle(cBkd2.img);
                                            if (imageFromHandle3 != null) {
                                                mask = imageFromHandle3.getMask(i21, 0, 1.0d, 1.0d);
                                            }
                                        }
                                        if (z15 || mask == null) {
                                            if (z5 || cMask == null) {
                                                return true;
                                            }
                                            if (i43 == 0) {
                                                i43 = i43;
                                                i20 = 0;
                                            } else {
                                                if (i43 <= i78) {
                                                    i43 = i43;
                                                } else {
                                                    i43 = i78;
                                                }
                                                i20 = i78 - i43;
                                            }
                                            if (cMask.testRect(i20, cRect2.left - cRect.left, cRect2.top - cRect.top, cRect2.right - cRect2.left, cRect2.bottom - cRect2.top)) {
                                                return true;
                                            }
                                            i82 = i20;
                                        } else {
                                            if (z5) {
                                                CMask cMask7 = mask;
                                                int i92 = i78;
                                                i77 = i77;
                                                CMask cMask8 = cMask;
                                                i78 = i92;
                                                if (cMask7.testRect(0, cRect.left - cRect2.left, cRect.top - cRect2.top, i13, i92)) {
                                                    return true;
                                                }
                                                mask = cMask7;
                                                cMask = cMask8;
                                            } else {
                                                i77 = i77;
                                                CMask cMask9 = cMask;
                                                CMask cMask10 = mask;
                                                if (cMask9 == null && cMask9 == null) {
                                                    return true;
                                                }
                                                boolean zTestMask = cMask10.testMask(0, cRect2.left, cRect2.top, cMask9, i82, cRect.left, cRect.top);
                                                mask = cMask10;
                                                cMask = cMask9;
                                                if (zTestMask) {
                                                    return true;
                                                }
                                            }
                                            i43 = i43;
                                        }
                                    } else {
                                        i43 = i43;
                                    }
                                    if (i17 == 0) {
                                        i81 = i91;
                                        i18 = i83;
                                        i19 = i17;
                                    } else {
                                        i18 = i83 - 1;
                                        i81 = i91;
                                        i19 = i17;
                                    }
                                }
                                i83 = i18 + 1;
                                cRunFrame = this;
                                i77 = i77;
                                size2 = size2;
                                i80 = i19;
                            } else {
                                i15 = i80;
                            }
                        }
                        i81 = i14;
                        i18 = i83;
                        i43 = i43;
                        i19 = i15;
                        i83 = i18 + 1;
                        cRunFrame = this;
                        i77 = i77;
                        size2 = size2;
                        i80 = i19;
                    }
                }
                return z;
            }
        }
    }

    public boolean bkdCol_TestPoint(int x, int y, int nLayer, int nPlane) {
        int dwFlags;
        int dwFlags2;
        if (nLayer != -1) {
            if (nLayer == 0) {
                CLayer pLayer = this.layers[0];
                if ((this.leFlags & 32) == 0 || (pLayer.dwOptions & 96) == 0) {
                    return this.colMask != null && this.colMask.testPoint(x, y, nPlane);
                }
                return bkdLevObjCol_TestPoint(x, y, 0, nPlane);
            }
            if (this.nLayers == 1) {
                return false;
            }
            if ((this.leFlags & 32) != 0) {
                return bkdLevObjCol_TestPoint(x, y, nLayer, nPlane);
            }
            if (nPlane == 1) {
                int dwFlags3 = 8 | 2;
                dwFlags = dwFlags3;
            } else {
                int dwFlags4 = 8 | 1;
                dwFlags = dwFlags4;
            }
            return this.rhPtr.spriteGen.spriteCol_TestPoint(null, (short) -1, x, y, dwFlags) != null;
        }
        CLayer pLayer2 = this.layers[0];
        if ((this.leFlags & 32) != 0 && (pLayer2.dwOptions & 96) != 0) {
            return bkdLevObjCol_TestPoint(x, y, 0, nPlane);
        }
        if (this.colMask != null && this.colMask.testPoint(x, y, nPlane)) {
            return true;
        }
        if (this.nLayers == 1) {
            return false;
        }
        if ((this.leFlags & 32) != 0) {
            return bkdLevObjCol_TestPoint(x, y, nLayer, nPlane);
        }
        if (nPlane == 1) {
            int dwFlags5 = 8 | 2;
            dwFlags2 = dwFlags5;
        } else {
            int dwFlags6 = 8 | 1;
            dwFlags2 = dwFlags6;
        }
        return this.rhPtr.spriteGen.spriteCol_TestPoint(null, (short) nLayer, x, y, dwFlags2) != null;
    }

    public boolean bkdCol_TestRect(int x, int y, int nWidth, int nHeight, int nLayer, int nPlane) {
        int dwFlags;
        int i;
        int dwFlags2;
        if (nLayer != -1) {
            if (nLayer == 0) {
                CLayer pLayer = this.layers[0];
                if ((this.leFlags & 32) == 0 || (pLayer.dwOptions & 96) == 0) {
                    return this.colMask != null && this.colMask.testRect(x, y, nWidth, nHeight, nPlane);
                }
                return bkdLevObjCol_TestRect(x, y, nWidth, nHeight, 0, nPlane);
            }
            if (this.nLayers == 1) {
                return false;
            }
            if ((this.leFlags & 32) != 0) {
                return bkdLevObjCol_TestRect(x, y, nWidth, nHeight, nLayer, nPlane);
            }
            if (nPlane == 1) {
                int dwFlags3 = 8 | 2;
                dwFlags = dwFlags3;
            } else {
                int dwFlags4 = 8 | 1;
                dwFlags = dwFlags4;
            }
            return this.rhPtr.spriteGen.spriteCol_TestRect(null, -1, x, y, nWidth, nHeight, dwFlags) != null;
        }
        CLayer pLayer2 = this.layers[0];
        if ((this.leFlags & 32) != 0 && (pLayer2.dwOptions & 96) != 0) {
            return bkdLevObjCol_TestRect(x, y, nWidth, nHeight, 0, nPlane);
        }
        if (this.colMask != null) {
            i = nPlane;
            if (this.colMask.testRect(x, y, nWidth, nHeight, nPlane)) {
                return true;
            }
        } else {
            i = nPlane;
        }
        if (this.nLayers == 1) {
            return false;
        }
        if ((this.leFlags & 32) != 0) {
            return bkdLevObjCol_TestRect(x, y, nWidth, nHeight, nLayer, nPlane);
        }
        if (i == 1) {
            dwFlags2 = 8 | 2;
        } else {
            dwFlags2 = 8 | 1;
        }
        return this.rhPtr.spriteGen.spriteCol_TestRect(null, nLayer, x, y, nWidth, nHeight, dwFlags2) != null;
    }

    public boolean bkdCol_TestSprite(CSprite pSpr, int newImg, int newX, int newY, float newAngle, float newScaleX, float newScaleY, int subHt, int nPlane) {
        int dwFlags;
        int dwLayer = pSpr.sprLayer / 2;
        if (dwLayer == 0) {
            CLayer pLayer = this.layers[0];
            if ((this.leFlags & 32) != 0 && (pLayer.dwOptions & 96) != 0) {
                return bkdLevObjCol_TestSprite(pSpr, newImg, newX, newY, newAngle, newScaleX, newScaleY, subHt, nPlane);
            }
            return colMask_TestSprite(pSpr, newImg, newX, newY, newAngle, newScaleX, newScaleY, subHt, nPlane);
        }
        if (this.nLayers == 1) {
            return false;
        }
        if ((this.leFlags & 32) != 0) {
            return bkdLevObjCol_TestSprite(pSpr, newImg, newX, newY, newAngle, newScaleX, newScaleY, subHt, nPlane);
        }
        if (nPlane == 1) {
            int dwFlags2 = 8 | 2;
            dwFlags = dwFlags2;
        } else {
            int dwFlags3 = 8 | 1;
            dwFlags = dwFlags3;
        }
        return this.rhPtr.spriteGen.spriteCol_TestSprite(pSpr, newImg, newX, newY, newAngle, newScaleX, newScaleY, subHt, dwFlags) != null;
    }

    boolean colMask_TestSprite(CSprite pSpr, int newImg, int newX, int newY, float newAngle, float newScaleX, float newScaleY, int subHt, int nPlane) {
        int nImg;
        int nWidth;
        int nHeight;
        int x1;
        int nHeight2;
        int y1;
        int x2;
        int yMaskBits;
        int y2;
        int subHt2;
        int subHt3 = subHt;
        if (pSpr != null && this.colMask != null) {
            int x3 = newX;
            int y3 = newY;
            int nColMode = this.rhPtr.spriteGen.colMode;
            if (newImg != 0) {
                nImg = newImg;
            } else {
                int nImg2 = pSpr.sprImg;
                nImg = nImg2;
            }
            if (nColMode != 0 && (pSpr.sprFlags & 256) == 0) {
                CMask pMask = this.rhPtr.spriteGen.getSpriteMask(pSpr, nImg, 4096, newAngle, newScaleX, newScaleY);
                if (pMask == null) {
                    int x4 = x3 - (pSpr.sprX - pSpr.sprX1);
                    y3 -= pSpr.sprY - pSpr.sprY1;
                    nWidth = pSpr.sprX2 - pSpr.sprX1;
                    nHeight = pSpr.sprY2 - pSpr.sprY1;
                    x2 = x4;
                } else {
                    int nWidth2 = pSpr.sprFlags;
                    if ((nWidth2 & 4194304) == 0) {
                        x3 -= pMask.getSpotX();
                        y3 -= pMask.getSpotY();
                    }
                    nWidth = pMask.getWidth();
                    nHeight = pMask.getHeight();
                    x2 = x3;
                }
                if (pMask != null) {
                    if (subHt3 == 0) {
                        yMaskBits = 0;
                        y2 = y3;
                    } else {
                        if (subHt3 <= nHeight) {
                            subHt2 = subHt3;
                        } else {
                            subHt2 = nHeight;
                        }
                        int yMaskBits2 = nHeight - subHt2;
                        yMaskBits = yMaskBits2;
                        y2 = y3 + (nHeight - subHt2);
                    }
                    return this.colMask.testMask(pMask, yMaskBits, x2, y2, nPlane);
                }
                x1 = x2;
            } else if (nImg == 0 || nImg == pSpr.sprImg || (pSpr.sprFlags & 8192) != 0) {
                int x5 = x3 - (pSpr.sprX - pSpr.sprX1);
                y3 -= pSpr.sprY - pSpr.sprY1;
                nWidth = pSpr.sprX2 - pSpr.sprX1;
                nHeight = pSpr.sprY2 - pSpr.sprY1;
                x1 = x5;
            } else {
                CImage pei = this.app.imageBank.getImageFromHandle(nImg);
                if (pei != null) {
                    int x6 = x3 - pei.getXSpot();
                    y3 -= pei.getYSpot();
                    int nWidth3 = pei.getWidth();
                    int height = pei.getHeight();
                    nWidth = nWidth3;
                    nHeight = height;
                    x1 = x6;
                } else {
                    int nWidth4 = pSpr.sprX;
                    int x7 = x3 - (nWidth4 - pSpr.sprX1);
                    y3 -= pSpr.sprY - pSpr.sprY1;
                    int nWidth5 = pSpr.sprX2 - pSpr.sprX1;
                    nWidth = nWidth5;
                    nHeight = pSpr.sprY2 - pSpr.sprY1;
                    x1 = x7;
                }
            }
            if (subHt3 == 0) {
                nHeight2 = nHeight;
                y1 = y3;
            } else {
                if (subHt3 > nHeight) {
                    subHt3 = nHeight;
                }
                int y4 = y3 + (nHeight - subHt3);
                int nHeight3 = subHt3;
                nHeight2 = nHeight3;
                y1 = y4;
            }
            return this.colMask.testRect(x1, y1, nWidth, nHeight2, nPlane);
        }
        return false;
    }
}
