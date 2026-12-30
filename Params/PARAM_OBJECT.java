package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_OBJECT extends CParam {
    public short oi;
    public short oiList;
    public short type;

    @Override // Params.CParam
    public void load(CRunApp app) {
        try {
            this.oiList = app.file.readAShort();
            this.oi = app.file.readAShort();
            this.type = app.file.readAShort();
        } catch (Throwable th) {
        }
    }
}
