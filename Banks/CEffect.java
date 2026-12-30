package Banks;

import Services.CFile;

/* JADX INFO: loaded from: classes9.dex */
public class CEffect implements Cloneable {
    public static final int EFFECTFLAG_HASTEXTUREPARAMS = 268435456;
    public static final int EFFECTFLAG_INTERNALMASK = -268435456;
    public static final int EFFECTFLAG_MODIFIED = 4;
    public static final int EFFECTFLAG_WANTSMATRIX = 2;
    public static final int EFFECTFLAG_WANTSPIXELSIZE = 1;
    public static final int EFFECTOPT_BKDTEXTUREMASK = 15;
    public static final int EFFECTOPT_WANTSPIXELSIZE = 512;
    public static final int EFFECTOPT_ZBUFFER = 256;
    public static final int EFFECTPARAM_FLOAT = 1;
    public static final int EFFECTPARAM_INT = 0;
    public static final int EFFECTPARAM_INTFLOAT4 = 2;
    public static final int EFFECTPARAM_SURFACE = 3;
    public CEffectParam[] effectParams;
    public String fragData;
    public int handle;
    public int nParams;
    public String name;
    public int options;
    public String vertexData;

    public void fillParams(CFile file, long paramOffset, int paramNameOffset, int paramTypeOffset) {
        if (this.nParams == 0) {
            return;
        }
        this.effectParams = new CEffectParam[this.nParams];
        for (int i = 0; i < this.nParams; i++) {
            this.effectParams[i] = new CEffectParam();
        }
        file.seek(((long) paramTypeOffset) + paramOffset);
        for (int i2 = 0; i2 < this.nParams; i2++) {
            this.effectParams[i2].nValueType = file.readByte();
        }
        file.seek(((long) paramNameOffset) + paramOffset);
        for (int i3 = 0; i3 < this.nParams; i3++) {
            this.effectParams[i3].name = file.readAString();
        }
    }

    public void fillValues(CFile file, int fileOffset) {
        long debut = file.getFilePointer();
        file.seek(fileOffset);
        int number = file.readAInt();
        if (number == this.nParams) {
            for (int i = 0; i < this.nParams; i++) {
                switch (this.effectParams[i].nValueType) {
                    case 1:
                        this.effectParams[i].fValue = file.readAFloat();
                        break;
                    default:
                        this.effectParams[i].nValue = file.readAInt();
                        break;
                }
            }
        }
        file.seek(debut);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CEffect m1clone() {
        try {
            return (CEffect) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    public CEffectParam[] copyParams() {
        if (this.effectParams == null) {
            return null;
        }
        CEffectParam[] copy = new CEffectParam[this.effectParams.length];
        for (int n = 0; n < this.effectParams.length; n++) {
            copy[n] = new CEffectParam();
            copy[n].name = this.effectParams[n].name;
            copy[n].nValueType = this.effectParams[n].nValueType;
            copy[n].nValue = this.effectParams[n].nValue;
            copy[n].fValue = this.effectParams[n].fValue;
        }
        int n2 = copy.length;
        if (n2 == this.effectParams.length) {
            return copy;
        }
        return null;
    }
}
