package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_COLOUR extends CParam {
    public int color;

    @Override // Params.CParam
    public void load(CRunApp app) {
        this.color = app.file.readAColor();
    }
}
