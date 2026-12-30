package Actions;

import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_EXTSETVARINT extends CAct {
    int value;
    int varNum;

    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo != null && pHo.rov != null) {
            if (this.varNum >= pHo.rov.rvNumberOfValues && !pHo.rov.extendValues(this.varNum + 10)) {
                return;
            }
            pHo.rov.getValue(this.varNum).forceInt(this.value);
        }
    }
}
