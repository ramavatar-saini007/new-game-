package Extensions;

import Actions.CActExtension;
import Conditions.CCndExtension;
import Expressions.CNativeExpInstance;
import RunLoop.CCreateObjectInfo;
import Runtime.CrashReporter;
import Runtime.Native;
import Services.CBinaryFile;
import Services.CFontInfo;
import Services.CRect;
import Sprites.CMask;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes13.dex */
public class CRunNativeExtension extends CRunExtension {
    private String extName;
    private long handle;

    CRunNativeExtension(String extName) {
        this.extName = extName;
        CrashReporter.addInfo("Native Extension", extName);
    }

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return Native.getNumberOfConditions(this.extName);
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        ByteBuffer edPtr = null;
        if (file != null) {
            edPtr = ByteBuffer.allocateDirect(file.data.length);
            edPtr.put(file.data);
            edPtr.position(0);
        }
        this.handle = Native.createRunObject(this.rh, this.ho, this.extName, edPtr, version);
        return false;
    }

    @Override // Extensions.CRunExtension
    public int handleRunObject() {
        return Native.handleRunObject(this.handle);
    }

    @Override // Extensions.CRunExtension
    public void displayRunObject() {
    }

    @Override // Extensions.CRunExtension
    public void destroyRunObject(boolean bFast) {
        Native.destroyRunObject(this.handle);
    }

    @Override // Extensions.CRunExtension
    public void pauseRunObject() {
    }

    @Override // Extensions.CRunExtension
    public void continueRunObject() {
    }

    @Override // Extensions.CRunExtension
    public void getZoneInfos() {
    }

    @Override // Extensions.CRunExtension
    public boolean condition(int num, CCndExtension cnd) {
        return Native.condition(this.handle, num, cnd);
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
        Native.action(this.handle, num, act);
    }

    public void nativeExpression(int num, CNativeExpInstance exp) {
        Native.expression(this.handle, num, exp);
    }

    @Override // Extensions.CRunExtension
    public CMask getRunObjectCollisionMask(int flags) {
        return null;
    }

    @Override // Extensions.CRunExtension
    public CFontInfo getRunObjectFont() {
        return null;
    }

    @Override // Extensions.CRunExtension
    public void setRunObjectFont(CFontInfo fi, CRect rc) {
    }

    @Override // Extensions.CRunExtension
    public int getRunObjectTextColor() {
        return 0;
    }

    @Override // Extensions.CRunExtension
    public void setRunObjectTextColor(int rgb) {
    }
}
