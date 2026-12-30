package Actions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_SETVARGDBL extends CAct {
    double value;
    int varNum;

    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        rhPtr.rhApp.getGlobalValueAt(this.varNum).forceDouble(this.value);
    }
}
