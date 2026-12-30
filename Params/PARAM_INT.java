package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_INT extends CParam {
    public int value;
    public int value2;

    @Override // Params.CParam
    public void load(CRunApp app) {
        this.value = app.file.readAInt();
        this.value2 = 0;
    }
}
