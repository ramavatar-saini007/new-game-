package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_MUSIC extends CParam {
    public short sndFlags;
    public short sndHandle;

    @Override // Params.CParam
    public void load(CRunApp app) {
        this.sndHandle = app.file.readAShort();
        this.sndFlags = app.file.readAShort();
    }
}
