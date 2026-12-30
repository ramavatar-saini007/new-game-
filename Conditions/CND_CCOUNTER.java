package Conditions;

import Expressions.CValue;
import Objects.CCounter;
import Objects.CObject;
import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_CCOUNTER extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.evt_FirstObject(this.evtOiList);
        int cpt = rhPtr.rhEvtProg.evtNSelectedObjects;
        while (pHo != null) {
            CValue value1 = ((CCounter) pHo).cpt_GetValue();
            CValue value2 = rhPtr.get_EventExpressionAny_WithoutNewValue((CParamExpression) this.evtParams[0]);
            if (!CRun.compareTo(value1, value2, ((CParamExpression) this.evtParams[0]).comparaison)) {
                cpt--;
                rhPtr.rhEvtProg.evt_DeleteCurrentObject();
            }
            pHo = rhPtr.rhEvtProg.evt_NextObject();
        }
        return cpt != 0;
    }
}
