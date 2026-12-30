package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_TIME extends CParam {
    public int loops;
    public int timer;

    @Override // Params.CParam
    public void load(CRunApp app) {
        this.timer = app.file.readAInt();
        this.loops = app.file.readAInt();
    }
}
