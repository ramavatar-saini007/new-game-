package Banks;

import Application.CRunApp;

/* JADX INFO: loaded from: classes9.dex */
public class CEffectParam {
    public float fValue;
    public int img_handle = -1;
    public int nValue;
    public int nValueType;
    public String name;

    public void destroy(CRunApp app) {
        CImage img;
        if (this.img_handle != -1 && (img = app.imageBank.getImageFromHandle(this.img_handle)) != null) {
            img.destroy();
        }
    }
}
