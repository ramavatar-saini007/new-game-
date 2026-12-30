package Banks;

import Services.CFile;
import Sprites.CMask;

/* JADX INFO: loaded from: classes9.dex */
public class CImageShape {
    public int[] xArray;
    public int[] yArray;
    public int image = 0;
    public int count = 0;

    public void load(CFile f) {
        this.image = f.readAInt();
        this.count = f.readAInt();
        this.xArray = null;
        this.yArray = null;
        if (this.count != 0) {
            this.xArray = new int[this.count];
            this.yArray = new int[this.count];
            for (int i = 0; i < this.count; i++) {
                this.xArray[i] = f.readAInt();
                this.yArray[i] = f.readAInt();
            }
        }
    }

    public void CreateShape(CImageBank bank, int img) {
        CImage imageObject = bank.getImageFromHandle(img);
        CMask pMask = imageObject.getMask(0, 0, 1.0d, 1.0d);
        this.image = img;
        int width = pMask.getWidth();
        int height = pMask.getHeight();
        this.count = 0;
        this.xArray = new int[10];
        this.yArray = new int[10];
        int y = height - 1;
        int xPos = -1;
        int yPos = 0;
        for (int xPos2 = y; xPos2 >= 0; xPos2--) {
            for (int x = width - 1; x >= 0; x--) {
                if (pMask.testPoint(x, xPos2)) {
                    if (x <= xPos) {
                        break;
                    }
                    xPos = x;
                    yPos = xPos2;
                    break;
                }
            }
        }
        if (xPos >= 0) {
            this.xArray[this.count] = xPos;
            this.yArray[this.count] = yPos;
            this.count++;
            int y2 = 0;
            int xPos3 = -1;
            int yPos2 = yPos;
            while (y2 < height) {
                for (int x2 = width - 1; x2 >= 0; x2--) {
                    if (pMask.testPoint(x2, y2)) {
                        if (x2 <= xPos3) {
                            break;
                        }
                        xPos3 = x2;
                        yPos2 = y2;
                        break;
                    }
                }
                y2++;
            }
            CPointTest angle = new CPointTest();
            angle.angle = 1000.0f;
            if (PointOK(xPos3, yPos2, xPos, yPos, angle)) {
                int c = 0;
                while (c < this.count && (this.xArray[c] != xPos3 || this.yArray[c] != yPos2)) {
                    c++;
                }
                if (c == this.count) {
                    this.xArray[this.count] = xPos3;
                    xPos = xPos3;
                    int[] iArr = this.yArray;
                    int i = this.count;
                    this.count = i + 1;
                    iArr[i] = yPos2;
                    yPos = yPos2;
                }
            }
            int yPos3 = 10000;
            for (int x3 = width - 1; x3 >= 0; x3--) {
                y2 = 0;
                while (y2 < height) {
                    if (!pMask.testPoint(x3, y2)) {
                        y2++;
                    } else {
                        if (y2 >= yPos3) {
                            break;
                        }
                        xPos3 = x3;
                        yPos3 = y2;
                        break;
                    }
                }
            }
            int c2 = 0;
            while (c2 < this.count && (this.xArray[c2] != xPos3 || this.yArray[c2] != yPos3)) {
                c2++;
            }
            if (c2 == this.count) {
                if (!PointOK(xPos3, yPos3, xPos, yPos, angle)) {
                    this.count--;
                }
                this.xArray[this.count] = xPos3;
                xPos = xPos3;
                int[] iArr2 = this.yArray;
                int i2 = this.count;
                int xPos4 = i2 + 1;
                this.count = xPos4;
                iArr2[i2] = yPos3;
                yPos = yPos3;
            }
            int yPos4 = 10000;
            int xPos5 = xPos3;
            for (int y3 = 0; y3 < width; y3++) {
                for (int y4 = 0; y4 < height; y4++) {
                    if (pMask.testPoint(y3, y4)) {
                        if (y4 >= yPos4) {
                            break;
                        }
                        xPos5 = y3;
                        yPos4 = y4;
                        break;
                    }
                }
            }
            int c3 = 0;
            while (c3 < this.count && (this.xArray[c3] != xPos5 || this.yArray[c3] != yPos4)) {
                c3++;
            }
            if (c3 == this.count) {
                if (!PointOK(xPos5, yPos4, xPos, yPos, angle)) {
                    this.count--;
                }
                this.xArray[this.count] = xPos5;
                xPos = xPos5;
                int[] iArr3 = this.yArray;
                int i3 = this.count;
                int xPos6 = i3 + 1;
                this.count = xPos6;
                iArr3[i3] = yPos4;
                yPos = yPos4;
            }
            int xPos7 = 10000;
            for (int x4 = 0; x4 < height; x4++) {
                for (int x5 = 0; x5 < width; x5++) {
                    if (pMask.testPoint(x5, x4)) {
                        if (x5 >= xPos7) {
                            break;
                        }
                        xPos7 = x5;
                        yPos4 = x4;
                        break;
                    }
                }
            }
            int c4 = 0;
            while (c4 < this.count && (this.xArray[c4] != xPos7 || this.yArray[c4] != yPos4)) {
                c4++;
            }
            if (c4 == this.count) {
                if (!PointOK(xPos7, yPos4, xPos, yPos, angle)) {
                    this.count--;
                }
                this.xArray[this.count] = xPos7;
                xPos = xPos7;
                int[] iArr4 = this.yArray;
                int i4 = this.count;
                int xPos8 = i4 + 1;
                this.count = xPos8;
                iArr4[i4] = yPos4;
                yPos = yPos4;
            }
            int xPos9 = height - 1;
            int y5 = xPos9;
            int xPos10 = 10000;
            while (y5 >= 0) {
                for (int x6 = 0; x6 < width; x6++) {
                    if (pMask.testPoint(x6, y5)) {
                        if (x6 >= xPos10) {
                            break;
                        }
                        xPos10 = x6;
                        yPos4 = y5;
                        break;
                    }
                }
                y5--;
            }
            int c5 = 0;
            while (c5 < this.count && (this.xArray[c5] != xPos10 || this.yArray[c5] != yPos4)) {
                c5++;
            }
            if (c5 == this.count) {
                if (!PointOK(xPos10, yPos4, xPos, yPos, angle)) {
                    this.count--;
                }
                this.xArray[this.count] = xPos10;
                xPos = xPos10;
                int[] iArr5 = this.yArray;
                int i5 = this.count;
                int xPos11 = i5 + 1;
                this.count = xPos11;
                iArr5[i5] = yPos4;
                yPos = yPos4;
            }
            int yPos5 = -1;
            int y6 = y5;
            int xPos12 = xPos10;
            for (int y7 = 0; y7 < width; y7++) {
                y6 = height - 1;
                while (y6 >= 0) {
                    if (!pMask.testPoint(y7, y6)) {
                        y6--;
                    } else {
                        if (y6 <= yPos5) {
                            break;
                        }
                        xPos12 = y7;
                        yPos5 = y6;
                        break;
                    }
                }
            }
            int c6 = 0;
            while (c6 < this.count && (this.xArray[c6] != xPos12 || this.yArray[c6] != yPos5)) {
                c6++;
            }
            if (c6 == this.count) {
                if (!PointOK(xPos12, yPos5, xPos, yPos, angle)) {
                    this.count--;
                }
                this.xArray[this.count] = xPos12;
                xPos = xPos12;
                int[] iArr6 = this.yArray;
                int i6 = this.count;
                int xPos13 = i6 + 1;
                this.count = xPos13;
                iArr6[i6] = yPos5;
                yPos = yPos5;
            }
            int xPos14 = width - 1;
            int yPos6 = -1;
            int xPos15 = xPos12;
            for (int x7 = xPos14; x7 >= 0; x7--) {
                y6 = height - 1;
                while (y6 >= 0) {
                    if (!pMask.testPoint(x7, y6)) {
                        y6--;
                    } else {
                        if (y6 <= yPos6) {
                            break;
                        }
                        xPos15 = x7;
                        yPos6 = y6;
                        break;
                    }
                }
            }
            int c7 = 0;
            while (c7 < this.count && (this.xArray[c7] != xPos15 || this.yArray[c7] != yPos6)) {
                c7++;
            }
            if (c7 == this.count) {
                if (!PointOK(xPos15, yPos6, xPos, yPos, angle)) {
                    this.count--;
                }
                this.xArray[this.count] = xPos15;
                int[] iArr7 = this.yArray;
                int i7 = this.count;
                int xPos16 = i7 + 1;
                this.count = xPos16;
                iArr7[i7] = yPos6;
            }
        }
    }

    private boolean PointOK(int xNew, int yNew, int xOld, int yOld, CPointTest angle) {
        int deltaX = xNew - xOld;
        int deltaY = yNew - yOld;
        float a = angle.angle;
        angle.angle = (float) (Math.atan2(deltaY, deltaX) * 57.2957795d);
        if (a == angle.angle) {
            return false;
        }
        return true;
    }
}
