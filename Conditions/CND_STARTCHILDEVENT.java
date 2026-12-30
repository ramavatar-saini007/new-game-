package Conditions;

import Objects.CObject;
import Params.PARAM_CHILDEVENT;
import RunLoop.CObjInfo;
import RunLoop.CRun;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class CND_STARTCHILDEVENT extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        PARAM_CHILDEVENT childEventParam = (PARAM_CHILDEVENT) this.evtParams[0];
        if (childEventParam.ois.length != 0 && rhPtr.rhEvtProg.childEventSelectionStack.size() != 0) {
            Map<CObjInfo, ArrayList<Integer>> selectedObjects = rhPtr.rhEvtProg.childEventSelectionStack.get(rhPtr.rhEvtProg.childEventSelectionStack.size() - 1);
            rhPtr.rhEvtProg.evt_RestoreSelectedObjects(childEventParam.ois, selectedObjects);
        }
        return negaTRUE();
    }
}
