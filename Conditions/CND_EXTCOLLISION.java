package Conditions;

import Events.CQualToOiList;
import Objects.CObject;
import Params.PARAM_OBJECT;
import RunLoop.CRun;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTCOLLISION extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject pHo) {
        CObject pHo1 = rhPtr.rhObjectList[rhPtr.rhEvtProg.rh1stObjectNumber];
        short oiEvent = this.evtOi;
        PARAM_OBJECT p = (PARAM_OBJECT) this.evtParams[0];
        short oiParam = p.oi;
        if (oiEvent == pHo.hoOi) {
            if (oiParam != pHo1.hoOi && (oiParam >= 0 || !colGetList(rhPtr, p.oiList, pHo1.hoOi))) {
                return false;
            }
        } else if (oiParam == pHo.hoOi) {
            if (oiEvent != pHo1.hoOi && (oiEvent >= 0 || !colGetList(rhPtr, this.evtOiList, pHo1.hoOi))) {
                return false;
            }
        } else if (oiEvent < 0) {
            if (oiParam < 0) {
                if (colGetList(rhPtr, this.evtOiList, pHo.hoOi)) {
                    if (!colGetList(rhPtr, p.oiList, pHo1.hoOi) && (!colGetList(rhPtr, p.oiList, pHo.hoOi) || !colGetList(rhPtr, this.evtOiList, pHo1.hoOi))) {
                        return false;
                    }
                } else if (!colGetList(rhPtr, this.evtOiList, pHo1.hoOi)) {
                    return false;
                }
            } else if (oiParam != pHo1.hoOi) {
                return false;
            }
        } else if (oiParam >= 0 || oiEvent != pHo1.hoOi) {
            return false;
        }
        int id = (pHo1.hoCreationId << 16) | (this.evtIdentifier & 65535);
        if (!compute_NoRepeatCol(id, pHo)) {
            if ((rhPtr.rhEvtProg.rhEventGroup.evgFlags & 2048) == 0) {
                return false;
            }
            rhPtr.rhEvtProg.rh3DoStop = true;
        }
        int id2 = (pHo.hoCreationId << 16) | (65535 & this.evtIdentifier);
        if (!compute_NoRepeatCol(id2, pHo1)) {
            if ((rhPtr.rhEvtProg.rhEventGroup.evgFlags & 2048) == 0) {
                return false;
            }
            rhPtr.rhEvtProg.rh3DoStop = true;
        }
        if (oiEvent < 0) {
            rhPtr.rhEvtProg.evt_DeleteCurrentQualifier(this.evtOiList);
        }
        if (oiParam < 0) {
            rhPtr.rhEvtProg.evt_DeleteCurrentQualifier(p.oiList);
        }
        rhPtr.rhEvtProg.evt_AddCurrentObject(pHo);
        rhPtr.rhEvtProg.evt_AddCurrentObject(pHo1);
        if (pHo1.rom.rmMovement.rmCollisionCount == rhPtr.rh3CollisionCount) {
            pHo.rom.rmMovement.rmCollisionCount = rhPtr.rh3CollisionCount;
        } else if (pHo.rom.rmMovement.rmCollisionCount == rhPtr.rh3CollisionCount) {
            pHo1.rom.rmMovement.rmCollisionCount = rhPtr.rh3CollisionCount;
        }
        return true;
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        return isColliding(rhPtr);
    }

    boolean colGetList(CRun rhPtr, short oiList, short lookFor) {
        short noi;
        if (oiList == -1) {
            return false;
        }
        CQualToOiList qoil = rhPtr.rhEvtProg.qualToOiList[oiList & ShortCompanionObject.MAX_VALUE];
        for (int index = 0; index < qoil.qoiList.length && (noi = qoil.qoiList[index]) >= 0; index += 2) {
            if (noi == lookFor) {
                return true;
            }
        }
        return false;
    }
}
