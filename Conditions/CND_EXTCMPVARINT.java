package Conditions;

import Expressions.CValue;
import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTCMPVARINT extends CCnd {
    private final CValue valueZero = new CValue(0);

    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        CValue value1;
        CObject pHo = rhPtr.rhEvtProg.evt_FirstObject(this.evtOiList);
        if (pHo == null) {
            return false;
        }
        int cpt = rhPtr.rhEvtProg.evtNSelectedObjects;
        int num = ((PARAM_SHORT) this.evtParams[0]).value;
        CParamExpression p = (CParamExpression) this.evtParams[1];
        int value2 = p.tokens[0].getInt();
        if (num >= 0) {
            do {
                if (pHo.rov != null) {
                    if (num < pHo.rov.rvNumberOfValues) {
                        value1 = pHo.rov.getValue(num);
                    } else {
                        value1 = this.valueZero;
                    }
                    if (!CRun.compareToInt(value1, value2, p.comparaison)) {
                        cpt--;
                        rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                    }
                } else {
                    cpt--;
                    rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                }
                pHo = rhPtr.rhEvtProg.evt_NextObject();
            } while (pHo != null);
        } else {
            do {
                cpt--;
                rhPtr.rhEvtProg.evt_DeleteCurrentObject();
            } while (rhPtr.rhEvtProg.evt_NextObject() != null);
        }
        return cpt != 0;
    }
}
