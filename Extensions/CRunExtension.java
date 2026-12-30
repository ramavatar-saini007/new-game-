package Extensions;

import Actions.CActExtension;
import Conditions.CCndExtension;
import Expressions.CValue;
import Objects.CExtension;
import RunLoop.CCreateObjectInfo;
import RunLoop.CRun;
import Services.CBinaryFile;
import Services.CFontInfo;
import Services.CRect;
import Sprites.CMask;
import android.content.Intent;
import android.view.Menu;

/* JADX INFO: loaded from: classes13.dex */
public abstract class CRunExtension {
    public static final int REFLAG_DISPLAY = 1;
    public static final int REFLAG_ONESHOT = 2;
    public CExtension ho;
    public CRun rh;

    public void init(CExtension hoPtr) {
        this.ho = hoPtr;
        this.rh = hoPtr.hoAdRunHeader;
    }

    public int getNumberOfConditions() {
        return 0;
    }

    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        return false;
    }

    public int handleRunObject() {
        return 2;
    }

    public void displayRunObject() {
    }

    public void reinitDisplay() {
    }

    public void destroyRunObject(boolean bFast) {
    }

    public void pauseRunObject() {
    }

    public void continueRunObject() {
    }

    public void getZoneInfos() {
    }

    public boolean condition(int num, CCndExtension cnd) {
        return false;
    }

    public void action(int num, CActExtension act) {
    }

    public CValue expression(int num) {
        return new CValue(0);
    }

    public CMask getRunObjectCollisionMask(int flags) {
        return null;
    }

    public CFontInfo getRunObjectFont() {
        return null;
    }

    public void setRunObjectFont(CFontInfo fi, CRect rc) {
    }

    public int getRunObjectTextColor() {
        return 0;
    }

    public void setRunObjectTextColor(int rgb) {
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        return false;
    }

    public void onEndOfGameLoop() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void onDestroy() {
    }

    public boolean onBackPressed() {
        return true;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
    }

    public boolean onPrepareOptionsMenu(Menu menu) {
        return false;
    }

    public void onNewIntent(Intent intent) {
    }
}
