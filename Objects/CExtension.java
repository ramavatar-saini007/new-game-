package Objects;

import Actions.CActExtension;
import Application.CRunApp;
import Banks.CImageBank;
import Conditions.CCndExtension;
import Events.CEventGroup;
import Expressions.CNativeExpInstance;
import Expressions.CValue;
import Extensions.CRunExtension;
import Extensions.CRunNativeExtension;
import Extensions.CRunViewExtension;
import Movements.CMoveExtension;
import OI.CObjectCommon;
import RunLoop.CCreateObjectInfo;
import RunLoop.CRun;
import Runtime.CrashReporter;
import Runtime.MMFRuntime;
import Services.CBinaryFile;
import Sprites.CMask;
import Sprites.CSprite;
import android.content.Context;

/* JADX INFO: loaded from: classes13.dex */
public class CExtension extends CObject {
    public boolean bAntialias;
    public CRunExtension ext;
    public int objectCount;
    public int objectNumber;
    boolean noHandle = false;
    public int privateData = 0;

    public CExtension(int type, CRun rhPtr) {
        this.ext = rhPtr.rhApp.extLoader.loadRunObject(type);
        if (this.ext != null) {
            CrashReporter.addInfo("Extension", this.ext.getClass().getName());
        }
    }

    public Context getControlsContext() {
        return this.hoAdRunHeader.rhApp.controlView.getContext();
    }

    @Override // Objects.CObject
    public void init(CObjectCommon ocPtr, CCreateObjectInfo cob) {
        this.ext.init(this);
        CBinaryFile file = null;
        if (ocPtr.ocExtension != null) {
            file = new CBinaryFile(ocPtr.ocExtension, this.hoAdRunHeader.rhApp.bUnicode);
        }
        this.privateData = ocPtr.ocPrivate;
        this.ext.createRunObject(file, cob, ocPtr.ocVersion);
    }

    @Override // Objects.CObject
    public void handle() {
        this.bAntialias = (MMFRuntime.inst.app.hdr2Options & 4096) != 0;
        if ((this.hoOEFlags & 512) != 0) {
            this.ros.handle();
        } else if ((this.hoOEFlags & 48) == 16 || (this.hoOEFlags & 48) == 48) {
            this.rom.move();
        } else if ((this.hoOEFlags & 48) == 32) {
            this.roa.animate();
        }
        int ret = 0;
        if (!this.noHandle) {
            ret = this.ext.handleRunObject();
        }
        if ((ret & 2) != 0) {
            this.noHandle = true;
        }
        if (this.roc != null && this.roc.rcChanged) {
            ret |= 1;
            this.roc.rcChanged = false;
        }
        if ((ret & 1) != 0) {
            modif();
        }
    }

    @Override // Objects.CObject
    public void modif() {
        if (this.ros != null) {
            this.ros.modifRoutine();
        } else if ((this.hoOEFlags & 2) != 0) {
            this.hoAdRunHeader.modif_RedrawLevel(this);
        } else {
            this.bAntialias = (MMFRuntime.inst.app.hdr2Options & 4096) != 0;
            this.ext.displayRunObject();
        }
    }

    @Override // Objects.CObject
    public void display() {
    }

    @Override // Objects.CObject
    public void kill(boolean bFast) {
        this.ext.destroyRunObject(bFast);
        this.ext = null;
    }

    @Override // Objects.CObject
    public void getZoneInfos() {
        this.ext.getZoneInfos();
        this.hoRect.left = (this.hoX - this.hoAdRunHeader.rhWindowX) - this.hoImgXSpot;
        this.hoRect.right = this.hoRect.left + this.hoImgWidth;
        this.hoRect.top = (this.hoY - this.hoAdRunHeader.rhWindowY) - this.hoImgYSpot;
        this.hoRect.bottom = this.hoRect.top + this.hoImgHeight;
    }

    @Override // Objects.CObject
    public CMask getCollisionMask(int flags) {
        return this.ext.getRunObjectCollisionMask(flags);
    }

    @Override // Objects.CObject
    public void draw() {
        this.bAntialias = (MMFRuntime.inst.app.hdr2Options & 4096) != 0;
        this.ext.displayRunObject();
    }

    @Override // Objects.CObject, Sprites.IDrawable
    public void spriteDraw(CSprite spr, CImageBank bank, int x, int y) {
        this.ext.displayRunObject();
    }

    @Override // Objects.CObject, Sprites.IDrawable
    public CMask spriteGetMask() {
        return this.ext.getRunObjectCollisionMask(0);
    }

    public boolean condition(int num, CCndExtension cnd) {
        if (this.ext != null) {
            return this.ext.condition(num, cnd);
        }
        return false;
    }

    public void action(int num, CActExtension act) {
        if (this.ext != null) {
            this.ext.action(num, act);
        }
    }

    public CValue expression(int num) {
        if (this.ext != null) {
            if (this.ext instanceof CRunNativeExtension) {
                CNativeExpInstance inst = new CNativeExpInstance(this);
                ((CRunNativeExtension) this.ext).nativeExpression(num, inst);
                return inst.result;
            }
            return this.ext.expression(num);
        }
        return new CValue(0);
    }

    @Override // Objects.CObject
    public void reinitDisplay() {
        this.ext.reinitDisplay();
    }

    public CRunApp getApplication() {
        return this.hoAdRunHeader.rhApp;
    }

    public void loadImageList(int[] list, boolean bAntialias) {
        this.hoAdRunHeader.rhApp.imageBank.loadImageList(list, bAntialias);
    }

    public void loadImageList(int[] list) {
        this.hoAdRunHeader.rhApp.imageBank.loadImageList(list, this.hoOiList.oilAntialias);
    }

    public void loadImageByHandle(int handle, boolean bAntialias) {
        int img_handle = this.hoAdRunHeader.rhApp.imageBank.enumerate(handle);
        if (img_handle != -1) {
            this.hoAdRunHeader.rhApp.imageBank.loadImageByHandle(handle, bAntialias);
        }
    }

    public void loadImageByHandle(int handle) {
        this.hoAdRunHeader.rhApp.imageBank.loadImageByHandle(handle, this.hoOiList.oilAntialias);
    }

    public CImageBank getImageBank() {
        return this.hoAdRunHeader.rhApp.imageBank;
    }

    public int getX() {
        return this.hoX;
    }

    public int getY() {
        return this.hoY;
    }

    public int getWidth() {
        return this.hoImgWidth;
    }

    public int getHeight() {
        return this.hoImgHeight;
    }

    public void setX(int x) {
        if (this.rom != null) {
            this.rom.rmMovement.setXPosition(x);
        } else {
            this.hoX = x;
            if (this.roc != null) {
                this.roc.rcChanged = true;
                this.roc.rcCheckCollides = true;
            }
        }
        if (this.ext instanceof CRunViewExtension) {
            ((CRunViewExtension) this.ext).setViewX(x);
        }
    }

    public void setY(int y) {
        if (this.rom != null) {
            this.rom.rmMovement.setYPosition(y);
        } else {
            this.hoY = y;
            if (this.roc != null) {
                this.roc.rcChanged = true;
                this.roc.rcCheckCollides = true;
            }
        }
        if (this.ext instanceof CRunViewExtension) {
            ((CRunViewExtension) this.ext).setViewY(y);
        }
    }

    public void setWidth(int width) {
        this.hoImgWidth = width;
        this.hoRect.right = this.hoRect.left + width;
        if (this.ext instanceof CRunViewExtension) {
            ((CRunViewExtension) this.ext).setViewWidth(this.hoImgWidth);
        }
    }

    public void setHeight(int height) {
        this.hoImgHeight = height;
        this.hoRect.bottom = this.hoRect.top + height;
        if (this.ext instanceof CRunViewExtension) {
            ((CRunViewExtension) this.ext).setViewHeight(this.hoImgHeight);
        }
    }

    public void setSize(int width, int height) {
        this.hoImgWidth = width;
        this.hoImgHeight = height;
        this.hoRect.right = this.hoRect.left + width;
        this.hoRect.bottom = this.hoRect.top + height;
        if (this.ext instanceof CRunViewExtension) {
            ((CRunViewExtension) this.ext).setViewSize(this.hoImgWidth, this.hoImgHeight);
        }
    }

    public boolean isInBounds(int left, int top, int right, int bottom) {
        if (left >= this.hoX && right <= this.hoX + this.hoImgWidth && top >= this.hoY && bottom <= this.hoY + this.hoImgHeight) {
            return true;
        }
        return false;
    }

    public boolean isPointInBoundsRelative(int x, int y) {
        if (x >= this.hoX - this.hoAdRunHeader.rhWindowX && x <= (this.hoX - this.hoAdRunHeader.rhWindowX) + this.hoImgWidth && y >= this.hoY - this.hoAdRunHeader.rhWindowY && y <= (this.hoY - this.hoAdRunHeader.rhWindowY) + this.hoImgHeight) {
            return true;
        }
        return false;
    }

    public int scaleX(int x) {
        return this.hoAdRunHeader.scaleX(x);
    }

    public int scaleY(int y) {
        return this.hoAdRunHeader.scaleY(y);
    }

    public void reHandle() {
        this.noHandle = false;
    }

    public void generateEvent(int code, int param) {
        synchronized (this.hoAdRunHeader) {
            if (this.hoAdRunHeader.rh2PauseCompteur == 0 && this.hoAdRunHeader.rhEvtProg.bReady) {
                int p0 = this.hoAdRunHeader.rhEvtProg.rhCurParam0;
                this.hoAdRunHeader.rhEvtProg.rhCurParam0 = param;
                CEventGroup eventGroup = this.hoAdRunHeader.rhEvtProg.rhEventGroup;
                int curToken = this.hoAdRunHeader.rh4CurToken;
                boolean saveActionOn = this.hoAdRunHeader.rhEvtProg.rh2ActionOn;
                this.hoAdRunHeader.rhEvtProg.rh2ActionOn = false;
                this.hoAdRunHeader.rhEvtProg.handle_Event(this, ((-((code + 80) + 1)) << 16) | (this.hoType & 65535));
                this.hoAdRunHeader.rhEvtProg.rh2ActionOn = saveActionOn;
                this.hoAdRunHeader.rh4CurToken = curToken;
                this.hoAdRunHeader.rhEvtProg.rhEventGroup = eventGroup;
                this.hoAdRunHeader.rhEvtProg.rhCurParam0 = p0;
            }
        }
    }

    public void pushEvent(int code, int param) {
        if (this.hoAdRunHeader.rh2PauseCompteur == 0 && this.hoAdRunHeader.rhEvtProg.bReady) {
            this.hoAdRunHeader.rhEvtProg.push_Event(1, ((-((code + 80) + 1)) << 16) | (this.hoType & 65535), param, this, this.hoOi);
        }
    }

    public void activityEvent(int code, int param) {
        if (this.hoAdRunHeader.rh2PauseCompteur != 0 && this.hoAdRunHeader.rhEvtProg.bReady) {
            this.hoAdRunHeader.rhEvtProg.push_Event(1, ((-((code + 80) + 1)) << 16) | (this.hoType & 65535), param, this, this.hoOi);
        }
    }

    public void pause() {
        this.hoAdRunHeader.pause();
    }

    public void resume() {
        this.hoAdRunHeader.resume();
    }

    public void redisplay() {
        this.hoAdRunHeader.ohRedrawLevel(true);
    }

    public void redraw() {
        modif();
        if ((this.hoOEFlags & 560) != 0) {
            this.roc.rcChanged = true;
        }
    }

    public void destroy() {
        this.hoAdRunHeader.destroy_Add(this.hoNumber);
    }

    public void execProgram(String filename, String commandLine, short flags) {
        String[] command = {filename, commandLine};
        try {
            Process process = Runtime.getRuntime().exec(command);
            if ((flags & 1) != 0) {
                this.hoAdRunHeader.pause();
                try {
                    process.waitFor();
                } catch (InterruptedException e) {
                }
                this.hoAdRunHeader.resume();
            }
        } catch (Throwable th) {
        }
    }

    public void setPosition(int x, int y) {
        if (this.rom != null) {
            this.rom.rmMovement.setXPosition(x);
            this.rom.rmMovement.setYPosition(y);
        } else {
            this.hoX = x;
            this.hoY = y;
            if (this.roc != null) {
                this.roc.rcChanged = true;
                this.roc.rcCheckCollides = true;
            }
        }
        if (this.ext instanceof CRunViewExtension) {
            ((CRunViewExtension) this.ext).setViewPosition(x, y);
        }
    }

    public int getExtUserData() {
        return this.privateData;
    }

    public void setExtUserData(int data) {
        this.privateData = data;
    }

    public int getEventCount() {
        return this.hoAdRunHeader.rh4EventCount;
    }

    public CValue getExpParam() {
        this.hoAdRunHeader.rh4CurToken++;
        return this.hoAdRunHeader.getExpression();
    }

    public int getEventParam() {
        return this.hoAdRunHeader.rhEvtProg.rhCurParam0;
    }

    public double callMovement(CObject hoPtr, int action, double param) {
        if ((hoPtr.hoOEFlags & 16) != 0 && hoPtr.roc.rcMovementType == 14) {
            CMoveExtension mvPtr = (CMoveExtension) hoPtr.rom.rmMovement;
            return mvPtr.callMovement(action, param);
        }
        return 0.0d;
    }

    public CValue callExpression(CObject hoPtr, int action, int param) {
        CExtension pExtension = (CExtension) hoPtr;
        pExtension.privateData = param;
        return pExtension.expression(action);
    }

    public int getExpressionParam() {
        return this.privateData;
    }

    public CObject getFirstObject() {
        this.objectCount = 0;
        this.objectNumber = 0;
        return getNextObject();
    }

    public CObject getNextObject() {
        if (this.objectNumber < this.hoAdRunHeader.rhNObjects) {
            while (this.hoAdRunHeader.rhObjectList[this.objectCount] == null) {
                this.objectCount++;
            }
            CObject hoPtr = this.hoAdRunHeader.rhObjectList[this.objectCount];
            this.objectCount++;
            this.objectNumber++;
            return hoPtr;
        }
        return null;
    }

    public CObject getObjectFromFixed(int fixed) {
        int count = 0;
        for (int number = 0; number < this.hoAdRunHeader.rhNObjects; number++) {
            while (this.hoAdRunHeader.rhObjectList[count] == null) {
                count++;
            }
            CObject hoPtr = this.hoAdRunHeader.rhObjectList[count];
            count++;
            int id = (hoPtr.hoCreationId << 16) | (hoPtr.hoNumber & 65535);
            if (id == fixed) {
                return hoPtr;
            }
        }
        return null;
    }

    public CRunApp.HFile openHFile(String path) {
        CRunApp.HFile hfile = this.hoAdRunHeader.rhApp.openHFile(path);
        return hfile;
    }

    public void retrieveHFile(String path, CRunApp.FileRetrievedHandler handler) {
        this.hoAdRunHeader.rhApp.retrieveHFile(path, handler);
    }

    public void closeHFile(CRunApp.HFile file) {
        file.close();
    }

    @Override // Sprites.IDrawable
    public void spriteKill(CSprite spr) {
    }
}
