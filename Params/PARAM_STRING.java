package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_STRING extends CParam {
    public String string;

    @Override // Params.CParam
    public void load(CRunApp app) {
        this.string = app.file.readAString();
    }
}
