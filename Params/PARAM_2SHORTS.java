package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_2SHORTS extends CParam {
    public short value1;
    public short value2;

    @Override // Params.CParam
    public void load(CRunApp app) {
        this.value1 = app.file.readAShort();
        this.value2 = app.file.readAShort();
    }
}
