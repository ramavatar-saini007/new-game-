package Objects;

import Application.CRunApp;
import Banks.CImageBank;
import Expressions.CValue;
import OI.CDefCCA;
import OI.CObjectCommon;
import OpenGL.GLRenderer;
import RunLoop.CCreateObjectInfo;
import RunLoop.CRun;
import Runtime.Log;
import Sprites.CMask;
import Sprites.CSprite;

/* JADX INFO: loaded from: classes13.dex */
public class CCCA extends CObject {
    public static final int CCAF_BORDER = 256;
    public static final int CCAF_CAPTION = 64;
    public static final int CCAF_CLIPSIBLINGS = 262144;
    public static final int CCAF_CUSTOMSIZE = 65536;
    public static final int CCAF_DIALOGFRAME = 8192;
    public static final int CCAF_DISABLECLOSE = 2048;
    public static final int CCAF_DOCKED = 2097152;
    public static final int CCAF_DOCKED_BOTTOM = 12582912;
    public static final int CCAF_DOCKED_LEFT = 0;
    public static final int CCAF_DOCKED_RIGHT = 8388608;
    public static final int CCAF_DOCKED_TOP = 4194304;
    public static final int CCAF_DOCKING_AREA = 12582912;
    public static final int CCAF_HIDDENATSTART = 67108864;
    public static final int CCAF_HIDEONCLOSE = 32768;
    public static final int CCAF_INTERNAL = 16384;
    public static final int CCAF_INTERNALABOUTBOX = 131072;
    public static final int CCAF_MDICHILD = 1048576;
    public static final int CCAF_MDIRUNEVENIFNOTACTIVE = 33554432;
    public static final int CCAF_MODAL = 4096;
    public static final int CCAF_POPUP = 32;
    public static final int CCAF_REOPEN = 16777216;
    public static final int CCAF_SHARE_GLOBALVALUES = 1;
    public static final int CCAF_SHARE_LIVES = 2;
    public static final int CCAF_SHARE_PLAYERCTRLS = 524288;
    public static final int CCAF_SHARE_SCORES = 4;
    public static final int CCAF_SHARE_WINATTRIB = 8;
    public static final int CCAF_STRETCH = 16;
    public static final int CCAF_SYSMENU = 1024;
    public static final int CCAF_TOOLCAPTION = 128;
    public static final int CCAF_WINRESIZE = 512;
    boolean bVisible;
    int oldHeight;
    int oldWidth;
    int oldX;
    int oldY;
    int flags = 0;
    int odOptions = 0;
    public CRunApp subApp = null;
    int level = 0;
    int oldLevel = 0;
    int nWindowUpdate = -1;

    void startCCA(String filename, CObjectCommon ocPtr, boolean bInit, int nStartFrame) {
        Log.Log("Start subapp");
        CDefCCA defCCA = (CDefCCA) ocPtr.ocObject;
        this.hoImgWidth = defCCA.odCx;
        this.hoImgHeight = defCCA.odCy;
        this.odOptions = defCCA.odOptions;
        if ((this.odOptions & 16) != 0) {
            this.odOptions |= 65536;
        }
        if (bInit && (this.odOptions & 32) != 0 && this.hoAdRunHeader.rhApp != null) {
            this.hoX += this.hoAdRunHeader.rhWindowX;
            this.hoY += this.hoAdRunHeader.rhWindowY;
        }
        if (nStartFrame == -1) {
            nStartFrame = 0;
            if ((this.odOptions & 16384) != 0) {
                nStartFrame = defCCA.odNStartFrame;
            }
        }
        if (filename == null) {
            filename = defCCA.odName;
        }
        String filename2 = setCCJ(filename);
        if ((filename2 == null || (filename2 != null && filename2.length() == 0)) && ((this.odOptions & 16384) == 0 || nStartFrame >= this.hoAdRunHeader.rhApp.gaNbFrames || nStartFrame == this.hoAdRunHeader.rhApp.currentFrame)) {
            return;
        }
        this.bVisible = true;
        this.odOptions &= -67108865;
        if ((ocPtr.ocFlags2 & 8) == 0) {
            this.odOptions |= 67108864;
            this.bVisible = false;
        }
        if ((this.odOptions & 4096) != 0 && this.hoAdRunHeader.rhApp.modalSubApp == null) {
            this.hoAdRunHeader.rhApp.modalSubApp = this;
        }
        this.subApp = new CRunApp();
        this.subApp.setParentApp(this.hoAdRunHeader.rhApp, nStartFrame, this.odOptions, this);
        this.subApp.createControlView();
        this.subApp.gaFlags = this.hoAdRunHeader.rhApp.gaFlags;
        this.subApp.gaNewFlags = this.hoAdRunHeader.rhApp.gaNewFlags;
        this.subApp.gaCxWin = this.hoImgWidth;
        this.subApp.gaCyWin = this.hoImgHeight;
        this.subApp.updateWindowDimensions(this.hoImgWidth, this.hoImgHeight);
        this.oldX = this.hoX;
        this.oldY = this.hoY;
        this.oldWidth = -1;
        this.oldHeight = -1;
        if ((this.odOptions & 16384) == 0) {
            this.subApp.load(filename2);
        } else {
            this.subApp.load(null);
        }
        if (this.subApp.startApplication()) {
            if (!this.subApp.playApplication(true)) {
                this.subApp.endApplication();
                this.subApp = null;
                return;
            }
            return;
        }
        this.subApp.endApplication();
        this.subApp = null;
    }

    @Override // Objects.CObject
    public void init(CObjectCommon ocPtr, CCreateObjectInfo cob) {
        startCCA(null, ocPtr, true, -1);
    }

    String setCCJ(String filename) {
        String name2 = filename.toLowerCase();
        if (name2.endsWith(".ccn")) {
            String name3 = filename.substring(0, filename.length() - 3) + "ccj";
            return name3;
        }
        return filename;
    }

    @Override // Objects.CObject
    public void handle() {
        this.rom.move();
        if (this.subApp != null) {
            if (this.oldX != this.hoX || this.oldY != this.hoY || this.oldWidth != this.hoImgWidth || this.oldHeight != this.hoImgHeight || this.nWindowUpdate != this.hoAdRunHeader.rhApp.nWindowUpdate) {
                this.subApp.updateWindowDimensions(this.hoImgWidth, this.hoImgHeight);
                this.subApp.updateWindowPos();
                if (this.hoImgWidth != this.oldWidth || this.hoImgHeight != this.oldHeight) {
                    this.subApp.changeWindowDimensions(this.hoImgWidth, this.hoImgHeight);
                    this.oldWidth = this.hoImgWidth;
                    this.oldHeight = this.hoImgHeight;
                }
                this.nWindowUpdate = this.hoAdRunHeader.rhApp.nWindowUpdate;
                this.oldX = this.hoX;
                this.oldY = this.hoY;
            }
            if (!this.subApp.playApplication(false)) {
                this.subApp.endApplication();
                this.subApp = null;
                if ((this.odOptions & 4096) != 0 && this.hoAdRunHeader.rhApp.modalSubApp == this) {
                    this.hoAdRunHeader.rhApp.modalSubApp = null;
                    return;
                }
                return;
            }
            this.oldLevel = this.level;
            this.level = this.subApp.currentFrame;
            return;
        }
        this.hoAdRunHeader.rhApp.nWindowUpdate = 0;
        this.nWindowUpdate = 0;
    }

    public void setDockedPosition() {
        if (this.subApp != null) {
            int i = this.subApp.parentOptions;
        }
    }

    @Override // Objects.CObject
    public void reinitDisplay() {
        if (this.subApp != null && this.subApp.run != null && this.subApp.run.rhNObjects != 0) {
            int cptObject = this.subApp.run.rhNObjects;
            for (CObject hoPtr : this.subApp.run.rhObjectList) {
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

    @Override // Objects.CObject
    public void kill(boolean bFast) {
        if (this.subApp != null) {
            switch (this.subApp.appRunningState) {
                case 2:
                    if (!this.subApp.loopFrameFadeIn()) {
                        this.subApp.endFrameFadeIn();
                        this.subApp.endFrame();
                    }
                    break;
                case 3:
                    this.subApp.endFrame();
                    break;
                case 4:
                    this.subApp.endFrameFadeOut();
                    break;
            }
            this.subApp.endApplication();
            this.subApp = null;
        }
        if ((this.odOptions & 4096) != 0 && this.hoAdRunHeader.rhApp.modalSubApp == this) {
            this.hoAdRunHeader.rhApp.modalSubApp = null;
        }
    }

    public void restartApp() {
        if (this.subApp != null) {
            if (this.subApp.run != null) {
                this.subApp.run.rhQuit = (short) 4;
                return;
            }
            kill(true);
        }
        startCCA(null, this.hoCommon, false, -1);
    }

    public void endApp() {
        if (this.subApp != null && this.subApp.run != null) {
            this.subApp.run.rhQuit = (short) -2;
        }
    }

    public void hide() {
        if (this.subApp != null) {
            this.subApp.bVisible = false;
            this.bVisible = false;
            this.ros.obHide();
            if (this.subApp.controlView != null) {
                this.subApp.controlView.setVisibility(4);
            }
        }
    }

    public void show() {
        if (this.subApp != null) {
            this.subApp.bVisible = true;
            this.bVisible = true;
            this.ros.obShow();
            if (this.subApp.controlView != null) {
                this.subApp.controlView.setVisibility(0);
            }
        }
    }

    public void jumpFrame(int frame) {
        if (this.subApp != null && this.subApp.run != null && frame >= 0 && frame < 4096) {
            this.subApp.run.rhQuit = (short) 3;
            this.subApp.run.rhQuitParam = 32768 | frame;
        }
    }

    public void nextFrame() {
        if (this.subApp != null && this.subApp.run != null) {
            this.subApp.run.rhQuit = (short) 1;
        }
    }

    public void previousFrame() {
        if (this.subApp != null && this.subApp.run != null) {
            this.subApp.run.rhQuit = (short) 2;
        }
    }

    public void restartFrame() {
        if (this.subApp != null && this.subApp.run != null) {
            this.subApp.run.rhQuit = CRun.LOOPEXIT_RESTART;
        }
    }

    public void pause() {
        if (this.subApp != null && this.subApp.run != null) {
            this.subApp.run.pause();
        }
    }

    public void resume() {
        if (this.subApp != null && this.subApp.run != null) {
            this.subApp.run.resume();
        }
    }

    public void setGlobalValue(int number, CValue value) {
        if (this.subApp != null) {
            this.subApp.setGlobalValueAt(number, value);
        }
    }

    public void setWidth(int width) {
        if (this.subApp != null) {
            this.hoImgWidth = width;
        }
    }

    public void setHeight(int height) {
        if (this.subApp != null) {
            this.hoImgHeight = height;
        }
    }

    public void setGlobalString(int number, String value) {
        if (this.subApp != null) {
            this.subApp.setGlobalStringAt(number, value);
        }
    }

    public boolean isPaused() {
        return (this.subApp == null || this.subApp.run == null || this.subApp.run.rh2PauseCompteur == 0) ? false : true;
    }

    public boolean appFinished() {
        return this.subApp == null;
    }

    public boolean isVisible() {
        if (this.subApp != null) {
            return this.subApp.bVisible;
        }
        return false;
    }

    public boolean frameChanged() {
        return this.level != this.oldLevel;
    }

    public String getGlobalString(int num) {
        if (this.subApp != null) {
            return this.subApp.getGlobalStringAt(num);
        }
        return "";
    }

    public CValue getGlobalValue(int num) {
        if (this.subApp != null) {
            return this.subApp.getGlobalValueAt(num);
        }
        return new CValue(0);
    }

    public int getFrameNumber() {
        return this.level + 1;
    }

    @Override // Objects.CObject
    public void getZoneInfos() {
    }

    @Override // Objects.CObject
    public void draw() {
        if (this.subApp != null && this.subApp.run != null && this.bVisible) {
            GLRenderer.inst.pushScene(this.hoX - this.hoAdRunHeader.rhWindowX, this.hoY - this.hoAdRunHeader.rhWindowY, this.hoImgWidth, this.hoImgHeight);
            this.subApp.run.screen_Update();
            GLRenderer.inst.popScene();
        }
    }

    @Override // Objects.CObject
    public CMask getCollisionMask(int flags) {
        return null;
    }

    @Override // Objects.CObject, Sprites.IDrawable
    public void spriteDraw(CSprite spr, CImageBank bank, int x, int y) {
        draw();
    }

    @Override // Objects.CObject, Sprites.IDrawable
    public CMask spriteGetMask() {
        return null;
    }

    @Override // Sprites.IDrawable
    public void spriteKill(CSprite spr) {
    }
}
