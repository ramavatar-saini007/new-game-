package OI;

import Banks.CImageBank;
import Banks.IEnum;
import Services.CFile;
import Sprites.CMask;
import Sprites.CSprite;

/* JADX INFO: loaded from: classes10.dex */
public class COCBackground extends COC {
    public int ocImage;

    @Override // OI.COC
    public void load(CFile file, short type, COI pOi) {
        file.skipBytes(4);
        this.ocObstacleType = file.readAShort();
        this.ocColMode = file.readAShort();
        this.ocCx = file.readAInt();
        this.ocCy = file.readAInt();
        this.ocImage = file.readImageHandle();
    }

    @Override // OI.COC
    public void enumElements(IEnum enumImages, IEnum enumFonts) {
        int num;
        if (enumImages != null && (num = enumImages.enumerate(this.ocImage)) != -1) {
            this.ocImage = num;
        }
    }

    @Override // Sprites.IDrawable
    public CMask spriteGetMask() {
        return null;
    }

    @Override // Sprites.IDrawable
    public void spriteDraw(CSprite spr, CImageBank bank, int x, int y) {
    }
}
