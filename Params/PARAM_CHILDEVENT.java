package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_CHILDEVENT extends CParam {
    public int evgOffsetList;
    public short[] ois;

    @Override // Params.CParam
    public void load(CRunApp app) {
        int nOIs = app.file.readAInt();
        this.evgOffsetList = 0;
        this.ois = new short[nOIs * 2];
        for (int i = 0; i < nOIs * 2; i++) {
            this.ois[i] = app.file.readAShort();
        }
        app.file.skipBytes(4);
    }
}
