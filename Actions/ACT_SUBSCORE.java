package Actions;

import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SUBSCORE extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        int value = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        int joueur = this.evtOi;
        int[] scores = rhPtr.rhApp.getScores();
        scores[joueur] = scores[joueur] - value;
        if (scores[joueur] < 0) {
            scores[joueur] = 0;
        }
        rhPtr.update_PlayerObjects(joueur, (short) 5, scores[joueur]);
    }
}
