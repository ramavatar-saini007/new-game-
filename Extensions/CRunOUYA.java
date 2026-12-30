package Extensions;

import Actions.CActExtension;
import Conditions.CCndExtension;
import Expressions.CValue;
import RunLoop.CCreateObjectInfo;
import Services.CBinaryFile;
import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes13.dex */
public class CRunOUYA extends CRunExtension {
    private CValue expRet = new CValue();

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return 57;
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        return true;
    }

    public void OnSystemTapped(int flag) {
    }

    public boolean keyDown(int keyCode, KeyEvent msg) {
        return true;
    }

    public boolean keyUp(int keyCode, KeyEvent msg) {
        return true;
    }

    @Override // Extensions.CRunExtension
    public boolean condition(int num, CCndExtension cnd) {
        return false;
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
    }

    @Override // Extensions.CRunExtension
    public CValue expression(int num) {
        return null;
    }

    public int getDefTouchPad() {
        return -1;
    }

    public static void init(Context context) {
    }

    public static int keyDownAtPlayerNumber(int keyCode, KeyEvent msg) {
        return getControllerPlayerNum(msg);
    }

    public static int keyUpAtPlayerNumber(int keyCode, KeyEvent msg) {
        return getControllerPlayerNum(msg);
    }

    public static int onMotionEvent(MotionEvent event) {
        return getControllerPlayerNum(event);
    }

    public static int getControllerPlayerNum(KeyEvent msg) {
        return -1;
    }

    public static int getControllerPlayerNum(MotionEvent msg) {
        return -1;
    }
}
