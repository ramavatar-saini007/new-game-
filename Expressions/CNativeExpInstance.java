package Expressions;

import Objects.CExtension;

/* JADX INFO: loaded from: classes3.dex */
public class CNativeExpInstance {
    CExtension ho;
    public CValue result = new CValue(0);

    public CNativeExpInstance(CExtension ho) {
        this.ho = ho;
    }

    public int getParamInt() {
        return this.ho.getExpParam().getInt();
    }

    public String getParamString() {
        return this.ho.getExpParam().getString();
    }

    public float getParamFloat() {
        return (float) this.ho.getExpParam().getDouble();
    }

    public void setReturnInt(int value) {
        this.result.forceInt(value);
    }

    public void setReturnString(String value) {
        this.result.forceString(value);
    }

    public void setReturnFloat(float value) {
        this.result.forceDouble(value);
    }
}
