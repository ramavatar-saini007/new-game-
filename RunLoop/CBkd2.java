package RunLoop;

import Application.CEffectEx;
import Application.CRunApp;
import Banks.CImage;
import OI.COI;
import Sprites.CSprite;
import android.util.Log;
import com.badlogic.gdx.physics.box2d.Body;

/* JADX INFO: loaded from: classes11.dex */
public class CBkd2 {
    public boolean antialias;
    public CEffectEx bkdEffect;
    public short colMode;
    public int height;
    public int img;
    public int inkEffect;
    public int inkEffectParam;
    public short loHnd;
    public short nLayer;
    public short obstacleType;
    public short oiHnd;
    public int spriteFlag;
    public int width;
    public int x;
    public int y;
    public CSprite[] pSpr = new CSprite[4];
    public int bkdEffectShader = -1;
    public Body body = null;

    public int checkOrCreateEffectIfNeeded(CRunApp app, COI oi) {
        if (this.bkdEffect == null) {
            this.bkdEffect = new CEffectEx(app);
            if (this.bkdEffect.initialize(oi.oiIndexEffect, oi.oiInkEffectParam)) {
                fillEffectData(oi);
                return this.bkdEffect.getIndexShader();
            }
            return -1;
        }
        return this.bkdEffect.getIndexShader();
    }

    public void fillEffectData(COI oiPtr) {
        if (oiPtr.oiEffectOffset != 0 && this.bkdEffect != null && oiPtr.oiEffectData != null && !this.bkdEffect.setEffectData(oiPtr.oiEffectData)) {
            Log.d(CImage.TAG, "Values/Parameters do not match, check layer with shader: " + this.bkdEffect.getName());
        }
    }
}
