package Conditions;

import Events.CQualToOiList;
import Objects.CObject;
import RunLoop.CObjInfo;
import RunLoop.CRun;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTNOMOREOBJECT extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        if (hoPtr == null) {
            return eva2(rhPtr);
        }
        if (this.evtOi >= 0) {
            return hoPtr.hoOi == this.evtOi;
        }
        return evaNoMoreObject(rhPtr, 1);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        return evaNoMoreObject(rhPtr, 0);
    }

    boolean evaNoMoreObject(CRun rhPtr, int sub) {
        short oil = this.evtOiList;
        if (oil >= 0) {
            CObjInfo poil = rhPtr.rhOiList[oil];
            return poil.oilNObjects == 0;
        }
        if (oil == -1) {
            return false;
        }
        CQualToOiList pqoi = rhPtr.rhEvtProg.qualToOiList[oil & ShortCompanionObject.MAX_VALUE];
        int count = 0;
        int pqoi_qoiList_length = pqoi.qoiList.length;
        for (int qoi = 0; qoi < pqoi_qoiList_length; qoi += 2) {
            short noil = pqoi.qoiList[qoi + 1];
            if (noil < 0) {
                break;
            }
            CObjInfo poil2 = rhPtr.rhOiList[noil];
            count += poil2.oilNObjects;
        }
        return count - sub == 0;
    }
}
