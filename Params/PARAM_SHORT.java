package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_SHORT extends CParam {
    public short value;

    @Override // Params.CParam
    public void load(CRunApp app) {
        this.value = app.file.readAShort();
    }
}
