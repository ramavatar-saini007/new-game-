package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_EXTENSION extends CParam {
    public byte[] data = null;

    @Override // Params.CParam
    public void load(CRunApp app) {
        short size = app.file.readAShort();
        app.file.skipBytes(4);
        if (size > 6) {
            this.data = new byte[size - 6];
            app.file.read(this.data);
        }
    }
}
