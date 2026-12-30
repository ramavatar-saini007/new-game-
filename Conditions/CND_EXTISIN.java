package Conditions;

import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CND_EXTISIN extends CCnd implements IEvaObject {
    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject hoPtr) {
        return evaObject(rhPtr, this);
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        return evaObject(rhPtr, this);
    }

    @Override // Conditions.IEvaObject
    public boolean evaObjectRoutine(CObject pHo) {
        int x1 = pHo.hoX - pHo.hoImgXSpot;
        int x2 = pHo.hoImgWidth + x1;
        int y1 = pHo.hoY - pHo.hoImgYSpot;
        int y2 = pHo.hoImgHeight + y1;
        if (pHo.hoAdRunHeader.quadran_In(x1, y1, x2, y2) != 0) {
            return negaFALSE();
        }
        return negaTRUE();
    }
}
