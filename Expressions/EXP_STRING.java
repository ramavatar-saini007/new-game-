package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_STRING extends CExp {
    public String lowercase;
    public String string;

    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceString(this.string);
    }

    public void evaluateAsLowercase(CRun rhPtr) {
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceString(getLowercase());
    }

    public String getLowercase() {
        if (this.lowercase == null) {
            this.lowercase = this.string.toLowerCase();
        }
        return this.lowercase;
    }
}
