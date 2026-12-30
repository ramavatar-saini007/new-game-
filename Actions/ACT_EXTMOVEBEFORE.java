package Actions;

import Objects.CObject;
import Params.PARAM_OBJECT;
import RunLoop.CRun;
import Sprites.CSprite;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTMOVEBEFORE extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo2;
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null || pHo.ros == null || (pHo2 = rhPtr.rhEvtProg.get_ParamActionObjects(((PARAM_OBJECT) this.evtParams[0]).oiList, this)) == null) {
            return;
        }
        CSprite pSpr = pHo.roc.rcSprite;
        CSprite pSpr2 = pHo2.roc.rcSprite;
        if (pSpr != null && pSpr2 != null) {
            rhPtr.spriteGen.moveSpriteBefore(pSpr, pSpr2);
        }
    }
}
