package Actions;

import Events.CEventGroup;
import Events.CPosOnLoop;
import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_STARTLOOP extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CParamExpression pExp;
        CLoop pLoop;
        CPosOnLoop posOnLoop;
        CLoop pLoop2;
        String name = "";
        boolean gotNameExp = false;
        int loopNumber = 0;
        boolean bIndexedFastLoops = rhPtr.rhEvtProg.numberOfIndexedFastLoops != 0;
        if (bIndexedFastLoops) {
            loopNumber = ((PARAM_SHORT) this.evtParams[0]).value;
            if (loopNumber <= 0 || loopNumber >= rhPtr.rhEvtProg.numberOfIndexedFastLoops + 1) {
                return;
            } else {
                gotNameExp = true;
            }
        } else if (!rhPtr.rhEvtProg.complexOnLoop && rhPtr.rh4PosOnLoop != null && (loopNumber = (pExp = (CParamExpression) this.evtParams[0]).comparaison) == 0) {
            name = rhPtr.get_EventExpressionStringLowercase(pExp);
            gotNameExp = true;
            if (name.length() != 0) {
                for (int nOnLoop = 0; nOnLoop < rhPtr.rh4PosOnLoop.size(); nOnLoop++) {
                    if (name.equalsIgnoreCase(rhPtr.rh4PosOnLoop.get(nOnLoop).m_name)) {
                        loopNumber = nOnLoop + 1;
                        break;
                    }
                }
            }
        }
        if (loopNumber != 0 && (posOnLoop = rhPtr.rh4PosOnLoop.get(loopNumber - 1)) != null && !posOnLoop.m_bOR) {
            if (!posOnLoop.hasEvents()) {
                return;
            }
            String name2 = posOnLoop.m_name;
            int number = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[1]);
            boolean bInfinite = false;
            if (bIndexedFastLoops) {
                pLoop2 = rhPtr.getFastLoop(loopNumber - 1);
            } else {
                pLoop2 = rhPtr.addFastLoop(name2);
            }
            if (pLoop2 == null) {
                return;
            }
            pLoop2.flags = (short) (pLoop2.flags & (-2));
            if (number < 0) {
                bInfinite = true;
                number = 10;
            }
            String save = rhPtr.rh4CurrentFastLoop;
            int saveIndex = rhPtr.rh4CurrentIndexedFastLoop;
            boolean actionLoop = rhPtr.rhEvtProg.rh2ActionLoop;
            int actionLoopCount = rhPtr.rhEvtProg.rh2ActionLoopCount;
            CEventGroup eventGroup = rhPtr.rhEvtProg.rhEventGroup;
            pLoop2.index = 0;
            while (pLoop2.index < number) {
                if (bIndexedFastLoops) {
                    rhPtr.rh4CurrentIndexedFastLoop = loopNumber - 1;
                } else {
                    rhPtr.rh4CurrentFastLoop = name2;
                }
                String name3 = name2;
                rhPtr.rhEvtProg.rh2ActionOn = false;
                rhPtr.rhEvtProg.computeEventFastLoopList(posOnLoop.m_pointers);
                if ((pLoop2.flags & 1) != 0) {
                    break;
                }
                if (bInfinite) {
                    number = pLoop2.index + 10;
                }
                pLoop2.index++;
                name2 = name3;
            }
            rhPtr.rhEvtProg.rhEventGroup = eventGroup;
            rhPtr.rhEvtProg.rh2ActionLoopCount = actionLoopCount;
            rhPtr.rhEvtProg.rh2ActionLoop = actionLoop;
            rhPtr.rh4CurrentIndexedFastLoop = saveIndex;
            rhPtr.rh4CurrentFastLoop = save;
            rhPtr.rhEvtProg.rh2ActionOn = true;
            return;
        }
        if (!gotNameExp) {
            name = rhPtr.get_EventExpressionStringLowercase((CParamExpression) this.evtParams[0]);
        }
        if (bIndexedFastLoops) {
            if (!rhPtr.rh4PosOnLoop.get(loopNumber - 1).hasEvents()) {
                return;
            } else {
                pLoop = rhPtr.getFastLoop(loopNumber - 1);
            }
        } else if (name == null || name.isEmpty()) {
            return;
        } else {
            pLoop = rhPtr.addFastLoop(name);
        }
        int number2 = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[1]);
        if (number2 == 0) {
            return;
        }
        boolean bInfinite2 = false;
        pLoop.flags = (short) (pLoop.flags & (-2));
        if (number2 < 0) {
            bInfinite2 = true;
            number2 = 10;
        }
        String save2 = rhPtr.rh4CurrentFastLoop;
        int saveIndex2 = rhPtr.rh4CurrentIndexedFastLoop;
        boolean actionLoop2 = rhPtr.rhEvtProg.rh2ActionLoop;
        int actionLoopCount2 = rhPtr.rhEvtProg.rh2ActionLoopCount;
        CEventGroup eventGroup2 = rhPtr.rhEvtProg.rhEventGroup;
        int i = 0;
        while (true) {
            pLoop.index = i;
            if (pLoop.index >= number2) {
                break;
            }
            if (bIndexedFastLoops) {
                rhPtr.rh4CurrentIndexedFastLoop = loopNumber - 1;
            } else {
                rhPtr.rh4CurrentFastLoop = name;
            }
            rhPtr.rhEvtProg.rh2ActionOn = false;
            rhPtr.rhEvtProg.handle_GlobalEvents(-983041);
            if ((pLoop.flags & 1) != 0) {
                break;
            }
            if (bInfinite2) {
                number2 = pLoop.index + 10;
            }
            i = pLoop.index + 1;
        }
        rhPtr.rhEvtProg.rhEventGroup = eventGroup2;
        rhPtr.rhEvtProg.rh2ActionLoopCount = actionLoopCount2;
        rhPtr.rhEvtProg.rh2ActionLoop = actionLoop2;
        rhPtr.rh4CurrentIndexedFastLoop = saveIndex2;
        rhPtr.rh4CurrentFastLoop = save2;
        rhPtr.rhEvtProg.rh2ActionOn = true;
    }
}
