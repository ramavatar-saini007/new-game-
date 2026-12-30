package Conditions;

import Objects.CObject;
import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTANIMENDOF extends CCnd implements IEvaExpObject, IEvaObject {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        int ani;
        if (this.evtParams[0].code == 10) {
            ani = ((PARAM_SHORT) this.evtParams[0]).value;
        } else {
            ani = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        }
        if (ani != rhPtr.rhEvtProg.rhCurParam0) {
            return false;
        }
        rhPtr.rhEvtProg.evt_AddCurrentObject(hoPtr);
        return true;
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        if (this.evtParams[0].code == 10) {
            return evaObject(rhPtr, this);
        }
        return evaExpObject(rhPtr, this);
    }

    @Override // Conditions.IEvaExpObject
    public boolean evaExpRoutine(CObject hoPtr, int value, short comp) {
        return value == hoPtr.roa.raAnimOn && hoPtr.roa.raAnimNumberOfFrame == 0;
    }

    @Override // Conditions.IEvaObject
    public boolean evaObjectRoutine(CObject hoPtr) {
        short anim = ((PARAM_SHORT) this.evtParams[0]).value;
        return anim == hoPtr.roa.raAnimOn && hoPtr.roa.raAnimNumberOfFrame == 0;
    }
}
