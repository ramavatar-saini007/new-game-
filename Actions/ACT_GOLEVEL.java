package Actions;

import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_GOLEVEL extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        short level;
        if (this.evtParams[0].code == 26) {
            level = ((PARAM_SHORT) this.evtParams[0]).value;
            if (rhPtr.rhApp.HCellToNCell(level) == -1) {
                return;
            }
        } else {
            short level2 = (short) (rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]) - 1);
            if (level2 < 0 || level2 >= 4096) {
                return;
            } else {
                level = (short) (Short.MIN_VALUE | ((short) (rhPtr.rhApp.frameOffset + level2)));
            }
        }
        rhPtr.rhQuit = (short) 3;
        rhPtr.rhQuitParam = level;
    }
}
