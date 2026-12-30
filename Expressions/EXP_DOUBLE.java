package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_DOUBLE extends CExp {
    double value;

    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceDouble(this.value);
    }

    @Override // Expressions.CExp
    public boolean isNumericalConstant() {
        return true;
    }

    @Override // Expressions.CExp
    public int getInt() {
        return (int) this.value;
    }

    @Override // Expressions.CExp
    public double getDouble() {
        return this.value;
    }
}
