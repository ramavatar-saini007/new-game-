package OI;

import Application.CEffectEx;
import Application.CRunApp;
import Banks.IEnum;
import Runtime.Log;
import Services.CFile;
import Sprites.CSprite;
import Sprites.IDrawable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class COC implements IDrawable {
    public static final short OBSTACLE_LADDER = 3;
    public static final short OBSTACLE_NONE = 0;
    public static final short OBSTACLE_PLATFORM = 2;
    public static final short OBSTACLE_SOLID = 1;
    public static final short OBSTACLE_TRANSPARENT = 4;
    public short ocColMode;
    public int ocCx;
    public int ocCy;
    public CEffectEx ocEffect;
    public int ocEffectShader;
    public short ocObstacleType;

    abstract void enumElements(IEnum iEnum, IEnum iEnum2);

    abstract void load(CFile cFile, short s, COI coi);

    @Override // Sprites.IDrawable
    public void spriteKill(CSprite spr) {
    }

    public int checkOrCreateEffectIfNeeded(CRunApp app, COI oi) {
        if (app.effectBank.isEmpty()) {
            return -1;
        }
        if (this.ocEffect == null) {
            this.ocEffect = new CEffectEx(app);
            if (!this.ocEffect.initialize(oi.oiIndexEffect, oi.oiInkEffectParam)) {
                return -1;
            }
            fillEffectData(oi);
            return this.ocEffect.getIndexShader();
        }
        return this.ocEffect.getIndexShader();
    }

    public void fillEffectData(COI oiPtr) {
        if (oiPtr.oiEffectOffset != 0 && this.ocEffect != null && oiPtr.oiEffectData != null && !this.ocEffect.setEffectData(oiPtr.oiEffectData)) {
            Log.Log("Values/Parameters do not match, check background with shader: " + this.ocEffect.getName());
        }
    }
}
