package Conditions;

import Expressions.CValue;
import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTCMPVAR extends CCnd {
    CValue valueZero = new CValue();

    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        CValue value1;
        CValue value2;
        CObject pHo = rhPtr.rhEvtProg.evt_FirstObject(this.evtOiList);
        if (pHo == null) {
            return false;
        }
        int cpt = rhPtr.rhEvtProg.evtNSelectedObjects;
        CParamExpression p = (CParamExpression) this.evtParams[1];
        if ((this.evtFlags2 & 32) != 0) {
            int num = this.evtParams[0].code == 53 ? rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]) : ((PARAM_SHORT) this.evtParams[0]).value;
            CValue value3 = rhPtr.get_EventExpressionAny_WithoutNewValue(p);
            do {
                if (num >= 0 && pHo.rov != null) {
                    if (num < pHo.rov.rvNumberOfValues) {
                        value2 = pHo.rov.getValue(num);
                    } else {
                        value2 = this.valueZero;
                    }
                    if (!CRun.compareTo(value2, value3, p.comparaison)) {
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
                int num2 = this.evtParams[0].code == 53 ? rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]) : ((PARAM_SHORT) this.evtParams[0]).value;
                if (num2 >= 0 && pHo.rov != null) {
                    if (num2 < pHo.rov.rvNumberOfValues) {
                        value1 = pHo.rov.getValue(num2);
                    } else {
                        value1 = this.valueZero;
                    }
                    CValue value4 = rhPtr.get_EventExpressionAny_WithoutNewValue(p);
                    if (!CRun.compareTo(value1, value4, p.comparaison)) {
                        cpt--;
                        rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                    }
                } else {
                    cpt--;
                    rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                }
                pHo = rhPtr.rhEvtProg.evt_NextObject();
            } while (pHo != null);
        }
        return cpt != 0;
    }
}
