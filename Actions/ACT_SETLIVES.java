package Actions;

import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SETLIVES extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int value = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        int joueur = this.evtOi;
        rhPtr.actPla_FinishLives(joueur, value);
    }
}
