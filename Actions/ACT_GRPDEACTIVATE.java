package Actions;

import Events.CEvent;
import Events.CEventGroup;
import Params.PARAM_GROUP;
import Params.PARAM_GROUPOINTER;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_GRPDEACTIVATE extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        PARAM_GROUPOINTER p = (PARAM_GROUPOINTER) this.evtParams[0];
        int evg = p.pointer;
        CEventGroup evgPtr = rhPtr.rhEvtProg.events[evg];
        CEvent evtPtr = evgPtr.evgEvents[0];
        PARAM_GROUP grpPtr = (PARAM_GROUP) evtPtr.evtParams[0];
        boolean bFlag = (grpPtr.grpFlags & 8) == 0;
        grpPtr.grpFlags = (short) (grpPtr.grpFlags | 8);
        if (bFlag && (grpPtr.grpFlags & 4) == 0) {
            grpDeactivate(rhPtr, evg);
        }
    }

    int grpDeactivate(CRun rhPtr, int evg) {
        CEventGroup evgPtr = rhPtr.rhEvtProg.events[evg];
        evgPtr.evgFlags = (short) (evgPtr.evgFlags | 16384);
        int evg2 = evg + 1;
        boolean bQuit = false;
        int cpt = 1;
        while (true) {
            CEventGroup evgPtr2 = rhPtr.rhEvtProg.events[evg2];
            CEvent evtPtr = evgPtr2.evgEvents[0];
            switch (evtPtr.evtCode) {
                case -655361:
                    cpt--;
                    if (cpt == 0) {
                        evgPtr2.evgFlags = (short) (evgPtr2.evgFlags | 16384);
                        bQuit = true;
                        evg2++;
                    }
                    break;
                case -589825:
                    PARAM_GROUP grpPtr = (PARAM_GROUP) evtPtr.evtParams[0];
                    boolean bFlag = (grpPtr.grpFlags & 4) == 0;
                    if (cpt == 1) {
                        grpPtr.grpFlags = (short) (grpPtr.grpFlags | 4);
                    }
                    if (bFlag && (grpPtr.grpFlags & 8) == 0) {
                        evg2 = grpDeactivate(rhPtr, evg2);
                    } else {
                        cpt++;
                    }
                    break;
                default:
                    if (cpt == 1) {
                        evgPtr2.evgFlags = (short) (evgPtr2.evgFlags | 16384);
                    }
                    break;
            }
            if (!bQuit) {
                evg2++;
            } else {
                return evg2;
            }
        }
    }
}
