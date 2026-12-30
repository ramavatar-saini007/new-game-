package Sprites;

import Banks.CImageBank;

/* JADX INFO: loaded from: classes13.dex */
public interface IDrawable {
    void spriteDraw(CSprite cSprite, CImageBank cImageBank, int i, int i2);

    CMask spriteGetMask();

    void spriteKill(CSprite cSprite);
}
