package Animations;

import Banks.IEnum;
import Events.CEvent;
import Services.CFile;

/* JADX INFO: loaded from: classes8.dex */
public class CAnim {
    public static final short ANIMID_APPEAR = 3;
    public static final short ANIMID_BOUNCE = 5;
    public static final short ANIMID_CLIMB = 9;
    public static final short ANIMID_CROUCH = 10;
    public static final short ANIMID_DISAPPEAR = 4;
    public static final short ANIMID_FALL = 8;
    public static final short ANIMID_JUMP = 7;
    public static final short ANIMID_RUN = 2;
    public static final short ANIMID_SHOOT = 6;
    public static final short ANIMID_STOP = 0;
    public static final short ANIMID_UNCROUCH = 11;
    public static final short ANIMID_USER1 = 12;
    public static final short ANIMID_WALK = 1;
    public static final byte[] tableAnimTwoSpeeds = {0, 1, 1, 0, 0, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1};
    public byte[] anAntiTrigo;
    public CAnimDir[] anDirs;
    public byte[] anTrigo;

    public void load(CFile file) {
        long debut = file.getFilePointer();
        short[] offsets = new short[32];
        for (int n = 0; n < 32; n++) {
            offsets[n] = file.readAShort();
        }
        this.anDirs = new CAnimDir[32];
        this.anTrigo = new byte[32];
        this.anAntiTrigo = new byte[32];
        for (int n2 = 0; n2 < 32; n2++) {
            this.anDirs[n2] = null;
            this.anTrigo[n2] = 0;
            this.anAntiTrigo[n2] = 0;
            if (offsets[n2] != 0) {
                this.anDirs[n2] = new CAnimDir();
                file.seek(((long) offsets[n2]) + debut);
                this.anDirs[n2].load(file);
            }
        }
    }

    public void enumElements(IEnum enumImages) {
        for (int n = 0; n < 32; n++) {
            if (this.anDirs[n] != null) {
                this.anDirs[n].enumElements(enumImages);
            }
        }
    }

    public void approximate(int nAnim) {
        for (int d = 0; d < 32; d++) {
            if (this.anDirs[d] == null) {
                int d2 = 0;
                int cpt1 = d + 1;
                while (d2 < 32) {
                    cpt1 &= 31;
                    if (this.anDirs[cpt1] == null) {
                        d2++;
                        cpt1++;
                    } else {
                        this.anTrigo[d] = (byte) cpt1;
                        break;
                    }
                }
                int d3 = 0;
                int cpt2 = d - 1;
                while (d3 < 32) {
                    cpt2 &= 31;
                    if (this.anDirs[cpt2] == null) {
                        d3++;
                        cpt2--;
                    } else {
                        this.anAntiTrigo[d] = (byte) cpt2;
                        break;
                    }
                }
                if (cpt1 == cpt2 || d2 < d3) {
                    byte[] bArr = this.anTrigo;
                    bArr[d] = (byte) (bArr[d] | CEvent.EVFLAGS_BAD);
                } else if (d3 < d2) {
                    byte[] bArr2 = this.anAntiTrigo;
                    bArr2[d] = (byte) (bArr2[d] | CEvent.EVFLAGS_BAD);
                }
            } else if (nAnim < 16 && tableAnimTwoSpeeds[nAnim] == 0) {
                this.anDirs[d].adMinSpeed = this.anDirs[d].adMaxSpeed;
            }
        }
    }
}
