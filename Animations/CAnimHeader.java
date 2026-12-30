package Animations;

import Banks.IEnum;
import Services.CFile;

/* JADX INFO: loaded from: classes8.dex */
public class CAnimHeader {
    static final short[][] tableApprox = {new short[]{3, 1, 2, 0}, new short[]{2, 0, 0, 0}, new short[]{1, 0, 0, 0}, new short[]{0, 1, 2, 0}, new short[]{0, 0, 0, 0}, new short[]{0, 1, 2, 0}, new short[]{0, 1, 2, 0}, new short[]{1, 2, 0, 0}, new short[]{0, 1, 2, 0}, new short[]{1, 2, 0, 0}, new short[]{0, 1, 2, 0}, new short[]{0, 1, 2, 0}, new short[]{0, 0, 0, 0}, new short[]{0, 0, 0, 0}, new short[]{0, 0, 0, 0}, new short[]{0, 0, 0, 0}};
    public byte[] ahAnimExists;
    public int ahAnimMax;
    public CAnim[] ahAnims;

    public void load(CFile file) {
        long debut = file.getFilePointer();
        file.skipBytes(2);
        this.ahAnimMax = file.readAShort();
        int[] offsets = new int[this.ahAnimMax];
        for (int n = 0; n < this.ahAnimMax; n++) {
            offsets[n] = file.readAUnsignedShort();
        }
        this.ahAnims = new CAnim[this.ahAnimMax];
        this.ahAnimExists = new byte[this.ahAnimMax];
        for (int n2 = 0; n2 < this.ahAnimMax; n2++) {
            this.ahAnims[n2] = null;
            this.ahAnimExists[n2] = 0;
            if (offsets[n2] != 0) {
                this.ahAnims[n2] = new CAnim();
                file.seek(((long) offsets[n2]) + debut);
                this.ahAnims[n2].load(file);
                this.ahAnimExists[n2] = 1;
            }
        }
        for (int cptAnim = 0; cptAnim < this.ahAnimMax; cptAnim++) {
            if (this.ahAnimExists[cptAnim] == 0) {
                boolean bFlag = false;
                if (cptAnim < 12) {
                    for (int n3 = 0; n3 < 4; n3++) {
                        byte a = this.ahAnimExists[tableApprox[cptAnim][n3]];
                        if (a != 0) {
                            this.ahAnims[cptAnim] = this.ahAnims[tableApprox[cptAnim][n3]];
                            bFlag = true;
                            break;
                        }
                    }
                }
                if (!bFlag) {
                    for (int n4 = 0; n4 < this.ahAnimMax; n4++) {
                        if (this.ahAnimExists[n4] != 0) {
                            this.ahAnims[cptAnim] = this.ahAnims[n4];
                            break;
                        }
                    }
                }
            } else {
                this.ahAnims[cptAnim].approximate(cptAnim);
            }
        }
    }

    public void enumElements(IEnum enumImages) {
        for (int n = 0; n < this.ahAnimMax; n++) {
            if (this.ahAnimExists[n] != 0) {
                this.ahAnims[n].enumElements(enumImages);
            }
        }
    }
}
