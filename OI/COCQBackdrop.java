package OI;

import Application.CEffectEx;
import Banks.CImage;
import Banks.CImageBank;
import Banks.IEnum;
import OpenGL.GLRenderer;
import Services.CFile;
import Sprites.CMask;
import Sprites.CSprite;
import Sprites.IDrawable;

/* JADX INFO: loaded from: classes10.dex */
public class COCQBackdrop extends COC implements IDrawable {
    public static final short FILLTYPE_GRADIENT = 2;
    public static final short FILLTYPE_MOTIF = 3;
    public static final short FILLTYPE_NONE = 0;
    public static final short FILLTYPE_SOLID = 1;
    public static final short GRADIENT_HORIZONTAL = 0;
    public static final short GRADIENT_VERTICAL = 1;
    public static final short LINEF_INVX = 1;
    public static final short LINEF_INVY = 2;
    public static final short SHAPE_ELLIPSE = 3;
    public static final short SHAPE_LINE = 1;
    public static final short SHAPE_NONE = 0;
    public static final short SHAPE_RECTANGLE = 2;
    private final Object mLock = new Object();
    public int ocBorderColor;
    public short ocBorderSize;
    public int ocColor1;
    public int ocColor2;
    private CEffectEx ocEffect;
    public int ocEffectShader;
    public short ocFillType;
    public int ocGradientFlags;
    public int ocImage;
    public short ocLineFlags;
    public short ocShape;
    public COI pCOI;

    @Override // OI.COC
    public void load(CFile file, short type, COI pOi) {
        this.pCOI = pOi;
        file.skipBytes(4);
        this.ocObstacleType = file.readAShort();
        this.ocColMode = file.readAShort();
        this.ocCx = file.readAInt();
        this.ocCy = file.readAInt();
        this.ocBorderSize = file.readAShort();
        this.ocBorderColor = file.readAColor();
        this.ocShape = file.readAShort();
        this.ocFillType = file.readAShort();
        if (this.ocShape == 1) {
            this.ocLineFlags = file.readAShort();
            return;
        }
        switch (this.ocFillType) {
            case 1:
                int aColor = file.readAColor();
                this.ocColor2 = aColor;
                this.ocColor1 = aColor;
                break;
            case 2:
                this.ocColor1 = file.readAColor();
                this.ocColor2 = file.readAColor();
                this.ocGradientFlags = file.readAInt();
                break;
            case 3:
                this.ocImage = file.readImageHandle();
                break;
        }
    }

    @Override // OI.COC
    public void enumElements(IEnum enumImages, IEnum enumFonts) {
        int num;
        if (this.ocFillType == 3 && enumImages != null && (num = enumImages.enumerate(this.ocImage)) != -1) {
            this.ocImage = num;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0099 A[Catch: all -> 0x00e4, TryCatch #0 {all -> 0x00e4, blocks: (B:4:0x0011, B:5:0x0016, B:35:0x0095, B:37:0x0099, B:38:0x009b, B:40:0x009f, B:41:0x00ad, B:7:0x001b, B:8:0x0025, B:10:0x0029, B:14:0x003b, B:21:0x005a, B:23:0x005f, B:27:0x0070, B:28:0x0078, B:30:0x007e, B:34:0x008e), top: B:63:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x009f A[Catch: all -> 0x00e4, TryCatch #0 {all -> 0x00e4, blocks: (B:4:0x0011, B:5:0x0016, B:35:0x0095, B:37:0x0099, B:38:0x009b, B:40:0x009f, B:41:0x00ad, B:7:0x001b, B:8:0x0025, B:10:0x0029, B:14:0x003b, B:21:0x005a, B:23:0x005f, B:27:0x0070, B:28:0x0078, B:30:0x007e, B:34:0x008e), top: B:63:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad A[Catch: all -> 0x00e4, TRY_LEAVE, TryCatch #0 {all -> 0x00e4, blocks: (B:4:0x0011, B:5:0x0016, B:35:0x0095, B:37:0x0099, B:38:0x009b, B:40:0x009f, B:41:0x00ad, B:7:0x001b, B:8:0x0025, B:10:0x0029, B:14:0x003b, B:21:0x005a, B:23:0x005f, B:27:0x0070, B:28:0x0078, B:30:0x007e, B:34:0x008e), top: B:63:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00de  */
    @Override // Sprites.IDrawable
    public void spriteDraw(CSprite spr, CImageBank bank, int x, int y) throws Throwable {
        int cy;
        int effectShader;
        int effect;
        int x2;
        int y2;
        int cx = this.ocCx;
        int cy2 = this.ocCy;
        int effectParam = spr.sprEffectShader;
        int effect2 = spr.sprEffect;
        int effectParam2 = spr.sprEffectParam;
        synchronized (this.mLock) {
            try {
                try {
                    switch (this.ocFillType) {
                        case 1:
                        case 2:
                            if (this.ocShape != 2) {
                                if (this.ocShape == 3) {
                                    GLRenderer.inst.renderGradientEllipse(x, y, cx, cy2, this.ocColor1, this.ocColor2, (this.ocGradientFlags & 1) != 0, effectParam, effect2, effectParam2);
                                }
                            } else {
                                GLRenderer.inst.renderGradient(x, y, cx, cy2, this.ocColor1, this.ocColor2, (this.ocGradientFlags & 1) != 0, effectParam, effect2, effectParam2);
                            }
                            if (this.ocBorderSize > 0) {
                                switch (this.ocShape) {
                                    case 1:
                                        if ((this.ocLineFlags & 1) == 0) {
                                            x2 = x;
                                        } else {
                                            int x3 = x + cx;
                                            cx = -cx;
                                            x2 = x3;
                                        }
                                        try {
                                            if ((this.ocLineFlags & 2) == 0) {
                                                y2 = y;
                                            } else {
                                                int y3 = y + cy2;
                                                cy2 = -cy2;
                                                y2 = y3;
                                            }
                                            GLRenderer.inst.renderLine(x2, y2, x2 + cx, y2 + cy2, this.ocBorderColor, this.ocBorderSize);
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                        break;
                                    case 2:
                                        GLRenderer.inst.renderRect(x, y, cx, cy2, this.ocBorderColor, this.ocBorderSize);
                                        break;
                                    default:
                                        break;
                                }
                                throw th;
                            }
                            return;
                        case 3:
                            CImage image = bank.getImageFromHandle(this.ocImage);
                            try {
                                switch (this.ocShape) {
                                    case 2:
                                        cy = cy2;
                                        effectShader = effectParam;
                                        effect = effect2;
                                        GLRenderer.inst.renderPattern(image, x, y, cx, cy, effectShader, effect, effectParam2);
                                        cx = cx;
                                        cy2 = cy;
                                        effectParam = effectShader;
                                        if (this.ocBorderSize > 0) {
                                            switch (this.ocShape) {
                                                case 1:
                                                    if ((this.ocLineFlags & 1) == 0) {
                                                        x2 = x;
                                                    } else {
                                                        int x4 = x + cx;
                                                        cx = -cx;
                                                        x2 = x4;
                                                    }
                                                    if ((this.ocLineFlags & 2) == 0) {
                                                        y2 = y;
                                                    } else {
                                                        int y4 = y + cy2;
                                                        cy2 = -cy2;
                                                        y2 = y4;
                                                    }
                                                    GLRenderer.inst.renderLine(x2, y2, x2 + cx, y2 + cy2, this.ocBorderColor, this.ocBorderSize);
                                                    break;
                                                case 2:
                                                    GLRenderer.inst.renderRect(x, y, cx, cy2, this.ocBorderColor, this.ocBorderSize);
                                                    break;
                                                default:
                                                    break;
                                            }
                                            throw th;
                                        }
                                        return;
                                    case 3:
                                        cy = cy2;
                                        effectShader = effectParam;
                                        effect = effect2;
                                        GLRenderer.inst.renderPatternEllipse(image, x, y, cx, cy, effectShader, effect, effectParam2);
                                        cx = cx;
                                        cy2 = cy;
                                        effectParam = effectShader;
                                        if (this.ocBorderSize > 0) {
                                            switch (this.ocShape) {
                                                case 1:
                                                    if ((this.ocLineFlags & 1) == 0) {
                                                        x2 = x;
                                                    } else {
                                                        int x5 = x + cx;
                                                        cx = -cx;
                                                        x2 = x5;
                                                    }
                                                    if ((this.ocLineFlags & 2) == 0) {
                                                        y2 = y;
                                                    } else {
                                                        int y5 = y + cy2;
                                                        cy2 = -cy2;
                                                        y2 = y5;
                                                    }
                                                    GLRenderer.inst.renderLine(x2, y2, x2 + cx, y2 + cy2, this.ocBorderColor, this.ocBorderSize);
                                                    break;
                                                case 2:
                                                    GLRenderer.inst.renderRect(x, y, cx, cy2, this.ocBorderColor, this.ocBorderSize);
                                                    break;
                                                default:
                                                    break;
                                            }
                                            throw th;
                                        }
                                        return;
                                    default:
                                        if (this.ocBorderSize > 0) {
                                            switch (this.ocShape) {
                                                case 1:
                                                    if ((this.ocLineFlags & 1) == 0) {
                                                        x2 = x;
                                                    } else {
                                                        int x6 = x + cx;
                                                        cx = -cx;
                                                        x2 = x6;
                                                    }
                                                    if ((this.ocLineFlags & 2) == 0) {
                                                        y2 = y;
                                                    } else {
                                                        int y6 = y + cy2;
                                                        cy2 = -cy2;
                                                        y2 = y6;
                                                    }
                                                    GLRenderer.inst.renderLine(x2, y2, x2 + cx, y2 + cy2, this.ocBorderColor, this.ocBorderSize);
                                                    break;
                                                case 2:
                                                    GLRenderer.inst.renderRect(x, y, cx, cy2, this.ocBorderColor, this.ocBorderSize);
                                                    break;
                                                default:
                                                    break;
                                            }
                                            throw th;
                                        }
                                        return;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            break;
                        default:
                            if (this.ocBorderSize > 0) {
                                switch (this.ocShape) {
                                    case 1:
                                        if ((this.ocLineFlags & 1) == 0) {
                                            x2 = x;
                                        } else {
                                            int x7 = x + cx;
                                            cx = -cx;
                                            x2 = x7;
                                        }
                                        if ((this.ocLineFlags & 2) == 0) {
                                            y2 = y;
                                        } else {
                                            int y7 = y + cy2;
                                            cy2 = -cy2;
                                            y2 = y7;
                                        }
                                        GLRenderer.inst.renderLine(x2, y2, x2 + cx, y2 + cy2, this.ocBorderColor, this.ocBorderSize);
                                        break;
                                    case 2:
                                        GLRenderer.inst.renderRect(x, y, cx, cy2, this.ocBorderColor, this.ocBorderSize);
                                        break;
                                    default:
                                        break;
                                }
                                throw th;
                            }
                            return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // Sprites.IDrawable
    public CMask spriteGetMask() {
        return null;
    }
}
