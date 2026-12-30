package Actions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SETVARGINT extends CAct {
    int value;
    int varNum;

    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        rhPtr.rhApp.getGlobalValueAt(this.varNum).forceInt(this.value);
    }
}
