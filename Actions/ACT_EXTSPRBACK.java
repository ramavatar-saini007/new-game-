package Actions;

import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTSPRBACK extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo != null && pHo.roc.rcSprite != null) {
            rhPtr.spriteGen.moveSpriteToBack(pHo.roc.rcSprite);
        }
    }
}
