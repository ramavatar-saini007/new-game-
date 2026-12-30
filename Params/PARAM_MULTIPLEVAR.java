package Params;

import Application.CRunApp;
import Expressions.CValue;
import Objects.CObject;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_MULTIPLEVAR extends CParam {
    public int flagMasks;
    public int flagValues;
    public int flags;
    public MultiVar[] values;

    @Override // Params.CParam
    public void load(CRunApp app) {
        this.flags = app.file.readAInt();
        this.flagMasks = app.file.readAInt();
        this.flagValues = app.file.readAInt();
        int mask = 1;
        int nValues = 0;
        while (nValues < 4 && (this.flags & mask) != 0) {
            mask <<= 4;
            nValues++;
        }
        this.values = new MultiVar[nValues];
        int maskGlobal = 2;
        int maskDouble = 4;
        for (int i = 0; i < nValues; i++) {
            boolean z = false;
            boolean z2 = (this.flags & maskGlobal) != 0;
            if ((this.flags & maskDouble) != 0) {
                z = true;
            }
            MultiVar value = new MultiVar(app, z2, z);
            maskGlobal <<= 4;
            maskDouble <<= 4;
            this.values[i] = value;
        }
    }

    public boolean evaluate(CObject pHo) {
        CValue v;
        if (pHo.rov == null) {
            return false;
        }
        if (this.flagMasks != 0 && (pHo.rov.rvValueFlags & this.flagMasks) != this.flagValues) {
            return false;
        }
        for (int i = 0; i < this.values.length; i++) {
            MultiVar value = this.values[i];
            if (value.global) {
                v = pHo.hoAdRunHeader.rhApp.getGlobalValueAt(value.index);
            } else {
                if (value.index >= pHo.rov.rvNumberOfValues && !pHo.rov.extendValues(value.index + 10)) {
                    return false;
                }
                v = pHo.rov.getValue(value.index);
            }
            if (!CRun.compareTo(v, value.val, (short) value.op)) {
                return false;
            }
        }
        return true;
    }

    public boolean evaluateNoGlobal(CObject pHo) {
        if (pHo.rov == null) {
            return false;
        }
        if (this.flagMasks != 0 && (pHo.rov.rvValueFlags & this.flagMasks) != this.flagValues) {
            return false;
        }
        for (int i = 0; i < this.values.length; i++) {
            MultiVar value = this.values[i];
            if (value.index >= pHo.rov.rvNumberOfValues && !pHo.rov.extendValues(value.index + 10)) {
                return false;
            }
            CValue v = pHo.rov.getValue(value.index);
            if (!CRun.compareTo(v, value.val, (short) value.op)) {
                return false;
            }
        }
        return true;
    }
}
