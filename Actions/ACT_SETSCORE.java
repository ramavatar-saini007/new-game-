package Actions;

import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SETSCORE extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int value = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        int joueur = this.evtOi;
        int[] scores = rhPtr.rhApp.getScores();
        scores[joueur] = value;
        rhPtr.update_PlayerObjects(joueur, (short) 5, scores[joueur]);
    }
}
