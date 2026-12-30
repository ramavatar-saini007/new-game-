package Conditions;

import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_SCORE extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        int[] scores = rhPtr.rhApp.getScores();
        return compareCondition(rhPtr, 0, scores[this.evtOi]);
    }
}
