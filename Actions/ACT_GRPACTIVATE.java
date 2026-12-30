package Actions;

import Events.CEvent;
import Events.CEventGroup;
import Params.PARAM_GROUP;
import Params.PARAM_GROUPOINTER;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_GRPACTIVATE extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        PARAM_GROUPOINTER p = (PARAM_GROUPOINTER) this.evtParams[0];
        int evg = p.pointer;
        CEventGroup evgPtr = rhPtr.rhEvtProg.events[evg];
        CEvent evtPtr = evgPtr.evgEvents[0];
        PARAM_GROUP grpPtr = (PARAM_GROUP) evtPtr.evtParams[0];
        boolean bFlag = (grpPtr.grpFlags & 8) != 0;
        grpPtr.grpFlags = (short) (grpPtr.grpFlags & (-9));
        if (bFlag) {
            grpActivate(rhPtr, evg);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1 A[LOOP:1: B:26:0x008b->B:36:0x00b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0 A[SYNTHETIC] */
    int grpActivate(CRun rhPtr, int evg) {
        int evg2;
        CEventGroup evgPtr = rhPtr.rhEvtProg.events[evg];
        CEvent evtPtr = evgPtr.evgEvents[0];
        if ((((PARAM_GROUP) evtPtr.evtParams[0]).grpFlags & 4) == 0) {
            evgPtr.evgFlags = (short) (evgPtr.evgFlags & (-16385));
            evg2 = evg + 1;
            boolean bQuit = false;
            int cpt = 1;
            while (true) {
                CEventGroup evgPtr2 = rhPtr.rhEvtProg.events[evg2];
                CEvent evtPtr2 = evgPtr2.evgEvents[0];
                switch (evtPtr2.evtCode) {
                    case -2686977:
                        evgPtr2.evgFlags = (short) (evgPtr2.evgFlags | 16384);
                        if (!bQuit) {
                            evg2++;
                        }
                        break;
                    case -1441793:
                        if (cpt == 1) {
                            evgPtr2.evgFlags = (short) (evgPtr2.evgFlags & (-16385));
                            evgPtr2.evgFlags = (short) (evgPtr2.evgFlags & (-2));
                        }
                        if (!bQuit) {
                            evg2++;
                        }
                        break;
                    case -655361:
                        cpt--;
                        if (cpt == 0) {
                            evgPtr2.evgFlags = (short) (evgPtr2.evgFlags & (-16385));
                            bQuit = true;
                            evg2++;
                        }
                        if (!bQuit) {
                            evg2++;
                        }
                        break;
                    case -589825:
                        PARAM_GROUP grpPtr = (PARAM_GROUP) evtPtr2.evtParams[0];
                        if (cpt == 1) {
                            grpPtr.grpFlags = (short) (grpPtr.grpFlags & (-5));
                        }
                        if ((grpPtr.grpFlags & 8) == 0) {
                            evg2 = grpActivate(rhPtr, evg2);
                        } else {
                            cpt++;
                            if (!bQuit) {
                                evg2++;
                            }
                        }
                        break;
                    default:
                        if (cpt == 1) {
                            evgPtr2.evgFlags = (short) (evgPtr2.evgFlags & (-16385));
                        }
                        if (!bQuit) {
                            evg2++;
                        }
                        break;
                }
            }
        } else {
            evg2 = evg + 1;
            boolean bQuit2 = false;
            int cpt2 = 1;
            while (true) {
                CEventGroup evgPtr3 = rhPtr.rhEvtProg.events[evg2];
                CEvent evtPtr3 = evgPtr3.evgEvents[0];
                switch (evtPtr3.evtCode) {
                    case -2686977:
                        evgPtr3.evgFlags = (short) (evgPtr3.evgFlags | 16384);
                        if (bQuit2) {
                            evg2++;
                        }
                        break;
                    case -655361:
                        cpt2--;
                        if (cpt2 == 0) {
                            bQuit2 = true;
                            evg2++;
                        }
                        if (bQuit2) {
                            evg2++;
                        }
                        break;
                    case -589825:
                        cpt2++;
                        if (bQuit2) {
                            evg2++;
                        }
                        break;
                    default:
                        if (bQuit2) {
                            evg2++;
                        }
                        break;
                }
            }
        }
        return evg2;
    }
}
