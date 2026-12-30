package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_PROGRAM extends CParam {
    public static final short PRGFLAGS_HIDE = 2;
    public static final short PRGFLAGS_WAIT = 1;
    public String command;
    public String filename;
    public short flags;

    @Override // Params.CParam
    public void load(CRunApp app) {
        this.flags = app.file.readAShort();
        long debut = app.file.getFilePointer();
        this.filename = app.file.readAString();
        app.file.seek(260 + debut);
        this.command = app.file.readAString();
    }
}
