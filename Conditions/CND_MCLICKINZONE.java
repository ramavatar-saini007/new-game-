package Conditions;

import Objects.CObject;
import Params.PARAM_SHORT;
import Params.PARAM_ZONE;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_MCLICKINZONE extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        short key = (short) rhPtr.rhEvtProg.rhCurParam0;
        if (((PARAM_SHORT) this.evtParams[0]).value == key) {
            rhPtr.rhEvtProg.updateZoneCoordinates(this.evtParams, 1);
            PARAM_ZONE p = (PARAM_ZONE) this.evtParams[1];
            int mx = rhPtr.getMouseFrameX();
            int my = rhPtr.getMouseFrameY();
            if (mx >= p.x1 && mx < p.x2 && my >= p.y1 && my < p.y2) {
                return true;
            }
        }
        return false;
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        if (((PARAM_SHORT) this.evtParams[0]).value == rhPtr.rhEvtProg.rh2CurrentClick) {
            rhPtr.rhEvtProg.updateZoneCoordinates(this.evtParams, 1);
            PARAM_ZONE p = (PARAM_ZONE) this.evtParams[1];
            int mx = rhPtr.getMouseFrameX();
            int my = rhPtr.getMouseFrameY();
            if (mx >= p.x1 && mx < p.x2 && my >= p.y1 && my < p.y2) {
                return true;
            }
        }
        return false;
    }
}
