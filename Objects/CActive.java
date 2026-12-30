package Objects;

import Banks.CImageBank;
import OI.CObjectCommon;
import RunLoop.CCreateObjectInfo;
import Sprites.CMask;
import Sprites.CSprite;

/* JADX INFO: loaded from: classes13.dex */
public class CActive extends CObject {
    @Override // Objects.CObject
    public void init(CObjectCommon ocPtr, CCreateObjectInfo cob) {
    }

    @Override // Objects.CObject
    public void handle() {
        this.ros.handle();
        if (this.roc.rcChanged) {
            this.roc.rcChanged = false;
            modif();
        }
    }

    @Override // Objects.CObject
    public void modif() {
        this.ros.modifRoutine();
    }

    @Override // Objects.CObject
    public void display() {
    }

    @Override // Objects.CObject
    public void kill(boolean bFast) {
    }

    @Override // Objects.CObject
    public void getZoneInfos() {
    }

    @Override // Objects.CObject
    public void draw() {
    }

    @Override // Objects.CObject
    public CMask getCollisionMask(int flags) {
        return null;
    }

    @Override // Objects.CObject, Sprites.IDrawable
    public void spriteDraw(CSprite spr, CImageBank bank, int x, int y) {
    }

    @Override // Objects.CObject, Sprites.IDrawable
    public CMask spriteGetMask() {
        return null;
    }

    @Override // Sprites.IDrawable
    public void spriteKill(CSprite spr) {
    }
}
