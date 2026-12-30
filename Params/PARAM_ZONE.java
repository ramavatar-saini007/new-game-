package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_ZONE extends CParam {
    public int x1;
    public int x2;
    public int y1;
    public int y2;

    @Override // Params.CParam
    public void load(CRunApp app) {
        this.x1 = app.file.readAShort();
        this.y1 = app.file.readAShort();
        this.x2 = app.file.readAShort();
        this.y2 = app.file.readAShort();
    }
}
