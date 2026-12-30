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
public class CRunFIRETV extends CRunExtension {
    public static final int ACTSTARTFRAME = 0;
    public static final int CNDISDEVICEFTV = 0;
    public static final int CND_LAST = 40;
    public static final int EXPCURRENTPLAYER = 0;
    public static final int EXPL2CP = 5;
    public static final int EXPL2PN = 11;
    public static final int EXPLEFTSTICKXCP = 1;
    public static final int EXPLEFTSTICKXPN = 7;
    public static final int EXPLEFTSTICKYCP = 2;
    public static final int EXPLEFTSTICKYPN = 8;
    public static final int EXPR2CP = 6;
    public static final int EXPR2PN = 12;
    public static final int EXPRIGHTSTICKXCP = 3;
    public static final int EXPRIGHTSTICKXPN = 9;
    public static final int EXPRIGHTSTICKYCP = 4;
    public static final int EXPRIGHTSTICKYPN = 10;
    private CValue expRet = new CValue();
    private int lastButtonPress;
    private int lastButtonReleased;

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return 40;
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        return true;
    }

    public boolean keyDown(int keyCode, KeyEvent msg) {
        return false;
    }

    public boolean keyUp(int keyCode, KeyEvent msg) {
        return false;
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
        return (-1) - 1;
    }

    public static int getControllerPlayerNum(MotionEvent msg) {
        return (-1) - 1;
    }
}
