package Params;

import Application.CRunApp;
import Expressions.CExp;
import Services.CFile;

/* JADX INFO: loaded from: classes11.dex */
public abstract class CParamExpression extends CParam {
    public short comparaison;
    public CExp[] tokens = null;

    @Override // Params.CParam
    public abstract void load(CRunApp cRunApp);

    public void load(CRunApp app, CFile file) {
        long debut = file.getFilePointer();
        int count = 0;
        while (true) {
            count++;
            int code = file.readAInt();
            if (code == 0) {
                break;
            }
            short size = file.readAShort();
            if (size > 6) {
                file.skipBytes(size - 6);
            }
        }
        file.seek(debut);
        this.tokens = new CExp[count];
        for (int n = 0; n < count; n++) {
            this.tokens[n] = CExp.create(app, file);
        }
    }
}
