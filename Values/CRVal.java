package Values;

import Expressions.CValue;
import OI.CObjectCommon;
import Objects.CObject;
import RunLoop.CCreateObjectInfo;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public class CRVal {
    public static final int STRINGS_NUMBEROF_ALTERABLE_DEFAULT = 10;
    public static final int VALUES_NUMBEROF_ALTERABLE_DEFAULT = 26;
    public int rvNumberOfStrings;
    public int rvNumberOfValues;
    public String[] rvStrings;
    public int rvValueFlags;
    public CValue[] rvValues;

    public void init(CObject ho, CObjectCommon ocPtr, CCreateObjectInfo cob) {
        this.rvNumberOfValues = 26;
        this.rvNumberOfStrings = 10;
        this.rvValueFlags = 0;
        if (ocPtr.ocValues != null && ocPtr.ocValues.nValues > this.rvNumberOfValues) {
            this.rvNumberOfValues = ocPtr.ocValues.nValues;
        }
        this.rvValues = new CValue[this.rvNumberOfValues];
        if (ocPtr.ocStrings != null && ocPtr.ocStrings.nStrings > this.rvNumberOfStrings) {
            this.rvNumberOfStrings = ocPtr.ocStrings.nStrings;
        }
        this.rvStrings = new String[this.rvNumberOfStrings];
        for (int n = 0; n < this.rvNumberOfValues; n++) {
            this.rvValues[n] = null;
        }
        for (int n2 = 0; n2 < this.rvNumberOfStrings; n2++) {
            this.rvStrings[n2] = null;
        }
        if (ocPtr.ocValues != null) {
            for (int n3 = 0; n3 < ocPtr.ocValues.nValues; n3++) {
                CValue value = getValue(n3);
                value.forceInt(ocPtr.ocValues.values[n3]);
            }
            this.rvValueFlags = ocPtr.ocValues.flags;
        }
        if (ocPtr.ocStrings != null) {
            for (int n4 = 0; n4 < ocPtr.ocStrings.nStrings; n4++) {
                this.rvStrings[n4] = ocPtr.ocStrings.strings[n4];
            }
        }
    }

    public void kill(boolean bFast) {
        for (int n = 0; n < this.rvNumberOfValues; n++) {
            this.rvValues[n] = null;
        }
        for (int n2 = 0; n2 < this.rvNumberOfStrings; n2++) {
            this.rvStrings[n2] = null;
        }
    }

    public CValue getValue(int n) {
        if (this.rvValues[n] == null) {
            this.rvValues[n] = new CValue();
        }
        return this.rvValues[n];
    }

    public String getString(int n) {
        if (this.rvStrings[n] == null) {
            this.rvStrings[n] = "";
        }
        return this.rvStrings[n];
    }

    public void setString(int n, String s) {
        this.rvStrings[n] = new String(s);
    }

    public boolean extendValues(int newNumber) {
        CValue[] cValueArr = new CValue[this.rvNumberOfValues];
        CValue[] rvValuesTemp = (CValue[]) Arrays.copyOf(this.rvValues, this.rvNumberOfValues);
        this.rvValues = new CValue[newNumber];
        this.rvValues = (CValue[]) Arrays.copyOf(rvValuesTemp, newNumber);
        if (newNumber == this.rvValues.length) {
            this.rvNumberOfValues = newNumber;
            return true;
        }
        return false;
    }

    public boolean extendStrings(int newNumber) {
        String[] strArr = new String[this.rvNumberOfStrings];
        String[] rvStringsTemp = (String[]) Arrays.copyOf(this.rvStrings, this.rvNumberOfStrings);
        this.rvStrings = new String[newNumber];
        this.rvStrings = (String[]) Arrays.copyOf(rvStringsTemp, newNumber);
        if (newNumber == this.rvStrings.length) {
            this.rvNumberOfStrings = newNumber;
            return true;
        }
        return false;
    }
}
