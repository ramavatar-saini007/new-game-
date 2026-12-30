package Conditions;

import Events.CQualToOiList;
import Objects.CObject;
import Params.PARAM_OBJECT;
import Params.PARAM_SHORT;
import RunLoop.CRun;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: loaded from: classes14.dex */
public class CND_MCLICKONOBJECT extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        PARAM_SHORT p = (PARAM_SHORT) this.evtParams[0];
        if (rhPtr.rhEvtProg.rhCurParam0 != p.value) {
            return false;
        }
        short oi = (short) rhPtr.rhEvtProg.rhCurParam1;
        PARAM_OBJECT po = (PARAM_OBJECT) this.evtParams[1];
        if (oi == po.oi) {
            rhPtr.rhEvtProg.evt_AddCurrentObject(rhPtr.rhEvtProg.rh4_2ndObject);
            return true;
        }
        short oil = po.oiList;
        if (oil >= 0) {
            return false;
        }
        CQualToOiList qoil = rhPtr.rhEvtProg.qualToOiList[oil & ShortCompanionObject.MAX_VALUE];
        for (int qoi = 0; qoi < qoil.qoiList.length && qoil.qoiList[qoi] >= 0; qoi += 2) {
            if (qoil.qoiList[qoi] == oi) {
                rhPtr.rhEvtProg.evt_AddCurrentQualifier(oil);
                rhPtr.rhEvtProg.evt_AddCurrentObject(rhPtr.rhEvtProg.rh4_2ndObject);
                return true;
            }
        }
        return false;
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        PARAM_SHORT p = (PARAM_SHORT) this.evtParams[0];
        if (rhPtr.rhEvtProg.rh2CurrentClick != p.value) {
            return false;
        }
        PARAM_OBJECT po = (PARAM_OBJECT) this.evtParams[1];
        return rhPtr.getMouseOnObjectsEDX(po.oiList, false);
    }
}
