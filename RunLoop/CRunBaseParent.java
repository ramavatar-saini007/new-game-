package RunLoop;

import Actions.CActExtension;
import Conditions.CCndExtension;
import Expressions.CValue;
import Extensions.CRunBox2DBasePosAndAngle;
import Extensions.CRunExtension;
import Objects.CObject;
import Services.CBinaryFile;
import Services.CFontInfo;
import Services.CRect;
import Sprites.CMask;
import com.badlogic.gdx.physics.box2d.Body;

/* JADX INFO: loaded from: classes11.dex */
public class CRunBaseParent extends CRunExtension {
    public float RunFactor = 0.283f;
    public int identifier;

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return 0;
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        return false;
    }

    @Override // Extensions.CRunExtension
    public int handleRunObject() {
        return 2;
    }

    @Override // Extensions.CRunExtension
    public void displayRunObject() {
    }

    @Override // Extensions.CRunExtension
    public void reinitDisplay() {
    }

    @Override // Extensions.CRunExtension
    public void destroyRunObject(boolean bFast) {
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
        return false;
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
    }

    @Override // Extensions.CRunExtension
    public CValue expression(int num) {
        return new CValue(0);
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

    public boolean rStartObject() {
        return false;
    }

    public void rAddNormalObject(CObject pHo) {
    }

    public void rAddObject(CRunMBase mBase) {
    }

    public void rRemoveObject(CRunMBase mBase) {
    }

    public void AddPhysicsAttractor(CObject pHo) {
    }

    public Body rCreateBullet(float angle, float speed, CRunMBase pMBase) {
        return null;
    }

    public void rDestroyBody(Body body) {
    }

    public void rGetBodyPosition(Body pBody, CRunBox2DBasePosAndAngle o) {
    }

    public Body rAddABackdrop(int x, int y, int img, short colType) {
        return null;
    }

    public void rSubABackdrop(Body body) {
    }

    public boolean isPaused() {
        return false;
    }
}
