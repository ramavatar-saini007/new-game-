package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_GROUPOINTER extends CParam {
    public short id;
    public short pointer;

    @Override // Params.CParam
    public void load(CRunApp app) {
        app.file.skipBytes(4);
        this.id = app.file.readAShort();
    }
}
