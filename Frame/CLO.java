package Frame;

import Services.CFile;
import Sprites.CSprite;

/* JADX INFO: loaded from: classes5.dex */
public class CLO {
    public static final short PARENT_FRAME = 1;
    public static final short PARENT_FRAMEITEM = 2;
    public static final short PARENT_NONE = 0;
    public static final short PARENT_QUALIFIER = 3;
    public short loHandle;
    public short loLayer;
    public short loOiHandle;
    public short loParentType;
    public CSprite[] loSpr = new CSprite[4];
    public short loType;
    public short loValue;
    public int loX;
    public int loY;

    public CLO() {
        for (int i = 0; i < 4; i++) {
            this.loSpr[i] = null;
        }
    }

    public void load(CFile file) {
        this.loHandle = file.readAShort();
        this.loOiHandle = file.readAShort();
        this.loX = file.readAInt();
        this.loY = file.readAInt();
        this.loParentType = file.readAShort();
        this.loValue = file.readAShort();
        this.loLayer = file.readAShort();
        file.skipBytes(2);
    }
}
