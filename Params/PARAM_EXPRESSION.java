package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_EXPRESSION extends CParamExpression {
    @Override // Params.CParamExpression, Params.CParam
    public void load(CRunApp app) {
        this.comparaison = app.file.readAShort();
        load(app, app.file);
    }
}
