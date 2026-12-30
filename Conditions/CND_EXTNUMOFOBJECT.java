package Conditions;

import Events.CQualToOiList;
import Objects.CObject;
import Params.CParamExpression;
import RunLoop.CObjInfo;
import RunLoop.CRun;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTNUMOFOBJECT extends CCnd {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return eva2(rhPtr);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        int count = 0;
        short oil = this.evtOiList;
        if (oil >= 0) {
            CObjInfo poil = rhPtr.rhOiList[oil];
            count = poil.oilNObjects;
        } else if (oil != -1) {
            CQualToOiList pqoi = rhPtr.rhEvtProg.qualToOiList[oil & ShortCompanionObject.MAX_VALUE];
            int pqoi_qoiList_length = pqoi.qoiList.length;
            for (int qoi = 0; qoi < pqoi_qoiList_length; qoi += 2) {
                short noil = pqoi.qoiList[qoi + 1];
                if (noil < 0) {
                    break;
                }
                CObjInfo poil2 = rhPtr.rhOiList[noil];
                count += poil2.oilNObjects;
            }
        }
        int value = rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[0]);
        return CRun.compareTer(count, value, ((CParamExpression) this.evtParams[0]).comparaison);
    }
}
