package Actions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_ADDVARGINT extends CAct {
    int value;
    int varNum;

    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        rhPtr.rhApp.getGlobalValueAt(this.varNum).add(this.value);
    }
}
