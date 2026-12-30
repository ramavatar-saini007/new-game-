package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_EVERY extends CParam {
    public int compteur;
    public int delay;

    @Override // Params.CParam
    public void load(CRunApp app) {
        this.delay = app.file.readAInt();
        this.compteur = app.file.readAInt();
    }
}
