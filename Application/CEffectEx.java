package Application;

import Banks.CEffect;
import Banks.CEffectParam;
import Banks.CImage;
import Expressions.CValue;
import OpenGL.GLRenderer;

/* JADX INFO: loaded from: classes4.dex */
public class CEffectEx {
    public static final int EFFECTPARAM_FLOAT = 1;
    public static final int EFFECTPARAM_INT = 0;
    public static final int EFFECTPARAM_INTFLOAT4 = 2;
    public static final int EFFECTPARAM_SURFACE = 3;
    CRunApp app;
    CEffectParam[] eParams;
    String fragData;
    public int handle;
    String vertexData;
    int indexShader = -1;
    int blendColor = -1;
    int nParams = 0;
    public boolean hasExtras = false;
    public boolean hasBackground = false;
    public boolean hasPixelSize = false;
    String name = null;

    public CEffectEx(CRunApp ap) {
        this.app = ap;
    }

    public void destroy() {
        if (this.eParams != null) {
            for (int i = 0; i < this.nParams; i++) {
                this.eParams[i].destroy(this.app);
            }
        }
        int i2 = this.indexShader;
        if (i2 != -1) {
            GLRenderer.inst.removeShader(this.indexShader);
        }
    }

    public boolean initialize(int index, int rgba) {
        CEffect e = this.app.effectBank.getEffectFromIndex(index);
        if (e == null) {
            return false;
        }
        this.handle = index;
        this.blendColor = rgba;
        this.name = e.name;
        this.nParams = e.nParams;
        this.vertexData = e.vertexData;
        this.fragData = e.fragData;
        this.eParams = e.copyParams();
        this.hasBackground = (e.options & 15) != 0;
        this.hasPixelSize = (e.options & 512) != 0;
        return initializeShader();
    }

    public boolean initialize(String effectName, int rgba) {
        CEffect e = this.app.effectBank.getEffectByName(effectName);
        if (e == null) {
            return false;
        }
        this.handle = e.handle;
        this.blendColor = rgba;
        this.name = e.name;
        this.nParams = e.nParams;
        this.vertexData = e.vertexData;
        this.fragData = e.fragData;
        this.eParams = e.copyParams();
        this.hasBackground = (e.options & 15) != 0;
        this.hasPixelSize = (e.options & 512) != 0;
        return initializeShader();
    }

    public boolean initializeShader() {
        String[] vars = new String[this.nParams];
        for (int i = 0; i < this.nParams; i++) {
            String name = this.eParams[i].name;
            vars[i] = name;
        }
        int i2 = this.indexShader;
        if (i2 != -1) {
            GLRenderer.inst.removeShader(this.indexShader);
        }
        if (!this.vertexData.isEmpty() && !this.fragData.isEmpty()) {
            this.indexShader = GLRenderer.inst.addShaderFromString(this.name, this.vertexData, this.fragData, vars, true, false);
        } else {
            this.indexShader = -1;
        }
        if (this.indexShader != -1) {
            if (this.hasBackground) {
                GLRenderer.inst.setBackgroundUse(this.indexShader);
            }
            if (this.hasPixelSize) {
                GLRenderer.inst.setPixelSizeUse(this.indexShader);
                return true;
            }
            return true;
        }
        return false;
    }

    public boolean setEffectData(int[] values) {
        if (values.length != this.nParams) {
            return false;
        }
        for (int i = 0; i < values.length; i++) {
            switch (this.eParams[i].nValueType) {
                case 1:
                    this.eParams[i].fValue = Float.intBitsToFloat(values[i]);
                    break;
                case 2:
                default:
                    this.eParams[i].nValue = values[i];
                    break;
                case 3:
                    this.eParams[i].img_handle = this.app.imageBank.enumerate(values[i]);
                    if (this.eParams[i].img_handle != -1) {
                        this.hasExtras = true;
                        this.app.imageBank.loadImageByHandle(this.eParams[i].img_handle, false);
                    }
                    break;
            }
        }
        updateShader();
        return true;
    }

    public boolean removeShader() {
        if (this.indexShader != -1) {
            GLRenderer.inst.removeShader(this.indexShader);
            return true;
        }
        return false;
    }

    public boolean destroyShader() {
        if (this.indexShader != -1) {
            GLRenderer.inst.removeShader(this.indexShader);
            this.indexShader = -1;
            return true;
        }
        return false;
    }

    public void destroyAllShaders() {
        GLRenderer.inst.removeAllShaders();
    }

    public String getName() {
        return this.name;
    }

    public int getRGBA() {
        return this.blendColor;
    }

    public void setRGBA(int color) {
        this.blendColor = color;
    }

    public int getIndexShader() {
        return this.indexShader;
    }

    public int getParamType(int paramIdx) {
        if (this.eParams != null && paramIdx >= 0 && paramIdx < this.eParams.length) {
            return this.eParams[paramIdx].nValueType;
        }
        return -1;
    }

    public int getParamIndex(String name) {
        for (int i = 0; i < this.nParams; i++) {
            if (this.eParams[i].name.contentEquals(name)) {
                int index = i;
                return index;
            }
        }
        return -1;
    }

    public String getParamName(int paramIdx) {
        if (this.eParams != null && paramIdx >= 0 && paramIdx < this.eParams.length) {
            return this.eParams[paramIdx].name;
        }
        return null;
    }

    public int getParamInt(int paramIdx) {
        if (this.eParams != null && paramIdx >= 0 && paramIdx < this.eParams.length) {
            return this.eParams[paramIdx].nValue;
        }
        return -1;
    }

    public float getParamFloat(int paramIdx) {
        if (this.eParams != null && paramIdx >= 0 && paramIdx < this.eParams.length) {
            return this.eParams[paramIdx].fValue;
        }
        return -1.0f;
    }

    public boolean setParamValue(int index, CValue value) {
        if (this.indexShader == -1 || index < 0 || index >= this.nParams) {
            return false;
        }
        GLRenderer.inst.setEffectShader(this.indexShader);
        switch (this.eParams[index].nValueType) {
            case 1:
                this.eParams[index].fValue = (float) value.doubleValue;
                GLRenderer.inst.updateVariable1f(this.eParams[index].name, this.eParams[index].fValue);
                break;
            case 2:
                this.eParams[index].nValue = value.intValue;
                float[] float4f = new float[4];
                int color = this.eParams[index].nValue;
                for (int i = 0; i < 4; i++) {
                    float4f[i] = (color & 255) / 255.0f;
                    color >>= 8;
                }
                GLRenderer.inst.updateVariable4f(this.eParams[index].name, float4f[0], float4f[1], float4f[2], float4f[3]);
                break;
            default:
                this.eParams[index].nValue = value.intValue;
                GLRenderer.inst.updateVariable1i(this.eParams[index].name, this.eParams[index].nValue);
                break;
        }
        GLRenderer.inst.removeEffectShader();
        return true;
    }

    public void setParamInt(int paramIdx, int value) {
        if (this.eParams != null && paramIdx >= 0 && paramIdx < this.eParams.length) {
            this.eParams[paramIdx].nValue = value;
            if (this.indexShader != -1) {
                GLRenderer.inst.setEffectShader(this.indexShader);
                GLRenderer.inst.updateVariable1i(this.eParams[paramIdx].name, this.eParams[paramIdx].nValue);
                GLRenderer.inst.removeEffectShader();
            }
        }
    }

    public void setParamFloat(int paramIdx, float value) {
        if (this.eParams != null && paramIdx >= 0 && paramIdx < this.eParams.length) {
            this.eParams[paramIdx].fValue = value;
            if (this.indexShader != -1) {
                GLRenderer.inst.setEffectShader(this.indexShader);
                GLRenderer.inst.updateVariable1f(this.eParams[paramIdx].name, this.eParams[paramIdx].fValue);
                GLRenderer.inst.removeEffectShader();
            }
        }
    }

    public void setParamFloat4(int paramIdx, int value) {
        if (this.eParams != null && paramIdx >= 0 && paramIdx < this.eParams.length) {
            this.eParams[paramIdx].nValue = value;
            if (this.indexShader != -1 && this.eParams[paramIdx].nValueType == 2) {
                float[] float4f = new float[4];
                int color = this.eParams[paramIdx].nValue;
                for (int i = 0; i < 4; i++) {
                    float4f[i] = (color & 255) / 255.0f;
                    color >>= 8;
                }
                GLRenderer.inst.setEffectShader(this.indexShader);
                GLRenderer.inst.updateVariable4f(this.eParams[paramIdx].name, float4f[0], float4f[1], float4f[2], float4f[3]);
                GLRenderer.inst.removeEffectShader();
            }
        }
    }

    public void setParamTexture(int paramIdx, int img_handle) {
        if (this.eParams != null && paramIdx >= 0 && paramIdx < this.eParams.length && this.indexShader != -1 && this.eParams[paramIdx].nValueType == 3) {
            if (this.eParams[paramIdx].img_handle != -1) {
                this.app.imageBank.removeImageWithHandle(this.eParams[paramIdx].img_handle);
            }
            this.eParams[paramIdx].img_handle = img_handle;
            CImage img = this.app.imageBank.getImageFromHandle(this.eParams[paramIdx].img_handle);
            if (img != null) {
                int index = 0 + 1;
                img.setRepeatMode(index);
                GLRenderer.inst.setEffectShader(this.indexShader);
                GLRenderer.inst.setSurfaceTextureAtIndex(img, this.eParams[paramIdx].name, index, false);
                GLRenderer.inst.removeEffectShader();
            }
        }
    }

    public void setParamTexture(String name, int img_handle) {
        if (this.eParams == null || this.indexShader == -1 || this.nParams == 0) {
            return;
        }
        GLRenderer.inst.setEffectShader(this.indexShader);
        int index = 0;
        for (int n = 0; n < this.nParams; n++) {
            switch (this.eParams[n].nValueType) {
                case 3:
                    if (this.eParams[n].name.contentEquals(name)) {
                        if (this.eParams[n].img_handle != -1) {
                            this.app.imageBank.removeImageWithHandle(img_handle);
                        }
                        this.eParams[n].img_handle = img_handle;
                        CImage img = this.app.imageBank.getImageFromHandle(this.eParams[n].img_handle);
                        if (img != null) {
                            index++;
                            GLRenderer.inst.setSurfaceTextureRepeatAtIndex(img, this.eParams[n].name, index, true, false);
                        }
                    }
                    break;
            }
        }
        GLRenderer.inst.removeEffectShader();
    }

    public boolean updateShader() {
        CImage img;
        if (this.eParams == null || this.indexShader == -1 || this.nParams == 0) {
            return false;
        }
        GLRenderer.inst.setEffectShader(this.indexShader);
        int index = 0;
        for (int n = 0; n < this.nParams; n++) {
            switch (this.eParams[n].nValueType) {
                case 1:
                    GLRenderer.inst.updateVariable1f(this.eParams[n].name, this.eParams[n].fValue);
                    break;
                case 2:
                    float[] float4f = new float[4];
                    int color = this.eParams[n].nValue;
                    for (int i = 0; i < 4; i++) {
                        float4f[i] = (color & 255) / 255.0f;
                        color >>= 8;
                    }
                    GLRenderer.inst.updateVariable4f(this.eParams[n].name, float4f[0], float4f[1], float4f[2], float4f[3]);
                    break;
                case 3:
                    if (this.eParams[n].img_handle != -1 && (img = this.app.imageBank.getImageFromHandle(this.eParams[n].img_handle)) != null) {
                        index++;
                        GLRenderer.inst.setSurfaceTextureRepeatAtIndex(img, this.eParams[n].name, index, true, false);
                    }
                    break;
                default:
                    GLRenderer.inst.updateVariable1i(this.eParams[n].name, this.eParams[n].nValue);
                    break;
            }
        }
        GLRenderer.inst.removeEffectShader();
        return true;
    }

    public boolean updateParamTexture() {
        if (this.nParams == 0 || !this.hasExtras || this.eParams == null || this.indexShader == -1) {
            return false;
        }
        for (int n = 0; n < this.nParams; n++) {
            if (this.eParams[n].nValueType == 3 && this.eParams[n].img_handle != -1) {
                CImage img = this.app.imageBank.getImageFromHandle(this.eParams[n].img_handle);
                if (img == null) {
                    this.app.imageBank.loadImageByHandle(this.eParams[n].img_handle, false);
                }
            }
        }
        return true;
    }

    public boolean refreshParamSurface() {
        CImage img;
        if (GLRenderer.inst == null || this.nParams == 0 || !this.hasExtras || this.eParams == null || this.indexShader == -1) {
            return false;
        }
        GLRenderer.inst.setEffectShader(this.indexShader);
        int index = 0;
        for (int n = 0; n < this.nParams; n++) {
            if (this.eParams[n].nValueType == 3 && this.eParams[n].img_handle != -1 && (img = this.app.imageBank.getImageFromHandle(this.eParams[n].img_handle)) != null) {
                index++;
                GLRenderer.inst.setSurfaceTextureRepeatAtIndex(img, this.eParams[n].name, index, true, false);
            }
        }
        GLRenderer.inst.removeEffectShader();
        return true;
    }
}
