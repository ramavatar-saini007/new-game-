package Animations;

import Banks.IEnum;
import Services.CFile;

/* JADX INFO: loaded from: classes8.dex */
public class CAnimDir {
    public int[] adFrames;
    public byte adMaxSpeed;
    public byte adMinSpeed;
    public short adNumberOfFrame;
    public short adRepeat;
    public short adRepeatFrame;

    public void load(CFile file) {
        this.adMinSpeed = file.readByte();
        this.adMaxSpeed = file.readByte();
        this.adRepeat = file.readAShort();
        this.adRepeatFrame = file.readAShort();
        this.adNumberOfFrame = file.readAShort();
        this.adFrames = new int[this.adNumberOfFrame];
        for (int n = 0; n < this.adNumberOfFrame; n++) {
            this.adFrames[n] = file.readImageHandle();
        }
    }

    public void enumElements(IEnum enumImages) {
        int num;
        for (int n = 0; n < this.adNumberOfFrame; n++) {
            if (enumImages != null && (num = enumImages.enumerate(this.adFrames[n])) != -1) {
                this.adFrames[n] = num;
            }
        }
    }
}
