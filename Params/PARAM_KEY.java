package Params;

import Application.CKeyConvert;
import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_KEY extends CParam {
    public int key;

    @Override // Params.CParam
    public void load(CRunApp app) {
        this.key = app.file.readAShort();
        this.key = CKeyConvert.getJavaKey(this.key);
    }
}
