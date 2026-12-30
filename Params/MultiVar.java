package Params;

import Application.CRunApp;
import Expressions.CValue;

/* JADX INFO: loaded from: classes11.dex */
public class MultiVar {
    public boolean global;
    public int index;
    public int op;
    public CValue val;

    public MultiVar(CRunApp app, boolean _global, boolean _double) {
        this.index = app.file.readAInt();
        this.op = app.file.readAInt();
        this.global = _global;
        if (_double) {
            this.val = new CValue(0);
            this.val.forceDouble(app.file.readADouble());
        } else {
            this.val = new CValue(app.file.readAInt());
            app.file.skipBytes(4);
        }
    }
}
