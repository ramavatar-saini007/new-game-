package Frame;

import Application.CEffectEx;
import Application.CRunApp;
import Banks.CImage;
import RunLoop.CBkd2;
import Services.CArrayList;
import Services.CFile;
import Services.CRect;
import android.opengl.Matrix;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class CLayer {
    public static final int FLOPT_NOSAVEBKD = 4;
    public static final int FLOPT_PREVIOUSEFFECT = 128;
    public static final int FLOPT_REDRAW = 65536;
    public static final int FLOPT_TOHIDE = 131072;
    public static final int FLOPT_TOSHOW = 262144;
    public static final int FLOPT_VISIBLE = 16;
    public static final int FLOPT_WRAP_HORZ = 32;
    public static final int FLOPT_WRAP_VERT = 64;
    public static final int FLOPT_XCOEF = 1;
    public static final int FLOPT_YCOEF = 2;
    public static final int WLF_PREVIOUSEFFECT = 1;
    public int backUp_dwOptions;
    public int backUp_nBkdLOs;
    public int backUp_nFirstLOIndex;
    public float backUp_xCoef;
    public float backUp_yCoef;
    public int dwLayerOptions;
    public int dwOptions;
    public int dx;
    public int dy;
    public int effect;
    public int[] effectData;
    public CEffectEx effectEx;
    public int effectIndex;
    public int effectNParams;
    public int effectPOffset;
    public int effectParam;
    public boolean hasTransformation;
    public CArrayList<CArrayList<Integer>> m_loZones;
    public int nBkdLOs;
    public int nFirstLOIndex;
    public int nZOrderMax;
    public boolean needBackground;
    public String pName;
    public int x;
    public float xCoef;
    public int xDest;
    public int xSpot;
    public int y;
    public float yCoef;
    public int yDest;
    public int ySpot;
    public ArrayList<CBkd2> pBkd2 = null;
    public ArrayList<CRect> pLadders = null;
    public float angle = 0.0f;
    public float scale = 1.0f;
    public float scaleX = 1.0f;
    public float scaleY = 1.0f;
    public float[] transform = new float[16];
    public int effectShader = -1;

    public CLayer() {
        this.effectEx = null;
        this.effectEx = null;
    }

    public void load(CFile file) {
        this.dwOptions = file.readAInt();
        this.xCoef = file.readAFloat();
        this.yCoef = file.readAFloat();
        this.nBkdLOs = file.readAInt();
        this.nFirstLOIndex = file.readAInt();
        this.pName = file.readAString();
        this.backUp_dwOptions = this.dwOptions;
        this.backUp_xCoef = this.xCoef;
        this.backUp_yCoef = this.yCoef;
        this.backUp_nBkdLOs = this.nBkdLOs;
        this.backUp_nFirstLOIndex = this.nFirstLOIndex;
        Matrix.setIdentityM(this.transform, 0);
        this.hasTransformation = false;
        this.needBackground = false;
    }

    public void calculateTransformation(CRunApp app) {
        double radian = (((double) (app.scAngle + this.angle)) * 3.141592653589793d) / 180.0d;
        float cosA = (float) Math.cos(radian);
        float sinA = (float) Math.sin(radian);
        float sX = app.scScaleX * this.scaleX;
        float sY = app.scScaleY * this.scaleY;
        int posX = (app.scXDest + this.xDest) - this.dx;
        int posY = (app.scYDest + this.yDest) - this.dy;
        int hoX = app.scXSpot + this.xSpot;
        int hoY = app.scYSpot + this.ySpot;
        this.transform[0] = sX * cosA;
        this.transform[1] = (-sY) * sinA;
        this.transform[2] = 0.0f;
        this.transform[3] = 0.0f;
        this.transform[4] = sX * sinA;
        this.transform[5] = sY * cosA;
        this.transform[6] = 0.0f;
        this.transform[7] = 0.0f;
        this.transform[8] = 0.0f;
        this.transform[9] = 0.0f;
        this.transform[10] = 1.0f;
        this.transform[11] = 0.0f;
        this.transform[12] = (posX - ((hoX * sX) * cosA)) - ((hoY * sX) * sinA);
        this.transform[13] = (posY - ((hoY * sY) * cosA)) + (hoX * sY * sinA);
        this.transform[14] = 0.0f;
        this.transform[15] = 1.0f;
        if (!isIdentity(this.transform)) {
            this.hasTransformation = true;
        }
    }

    public int checkOrCreateEffectIfNeeded(CRunApp app) {
        if (!app.effectBank.isEmpty()) {
            if (this.effectEx == null) {
                this.effectEx = new CEffectEx(app);
                if (this.effectEx.initialize(this.effectIndex, this.effectParam)) {
                    if (this.effectData != null && !this.effectEx.setEffectData(this.effectData)) {
                        Log.d(CImage.TAG, "Values/Parameters do not match, check layer with shader: " + this.effectEx.getName());
                    }
                    this.effectShader = this.effectEx.getIndexShader();
                } else {
                    this.effectShader = -1;
                }
            } else {
                this.effectShader = this.effectEx.getIndexShader();
            }
        } else {
            this.effectShader = -1;
        }
        return this.effectShader;
    }

    public int checkOrCreateEffectIfNeeded(CRunApp app, int idx) {
        if (!app.effectBank.isEmpty()) {
            if (this.effectEx != null && this.effectEx.handle == idx) {
                this.effectShader = this.effectEx.getIndexShader();
            } else {
                if (this.effectEx != null) {
                    this.effectEx.destroy();
                }
                this.effectEx = new CEffectEx(app);
                if (this.effectEx.initialize(idx, this.effectParam)) {
                    this.effectShader = this.effectEx.getIndexShader();
                } else {
                    this.effectShader = -1;
                }
            }
        } else {
            this.effectShader = -1;
        }
        return this.effectShader;
    }

    private boolean isIdentity(float[] matrix) {
        float[] identity = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        for (int i = 0; i < 16; i++) {
            if (Math.abs(matrix[i] - identity[i]) > 1.0E-6d) {
                return false;
            }
        }
        return true;
    }
}
