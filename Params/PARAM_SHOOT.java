package Params;

import Application.CRunApp;

/* JADX INFO: loaded from: classes11.dex */
public class PARAM_SHOOT extends CCreate {
    public short shtSpeed;

    @Override // Params.CCreate, Params.CPosition, Params.CParam
    public void load(CRunApp app) {
        this.posOINUMParent = app.file.readAShort();
        this.posFlags = app.file.readAShort();
        this.posX = app.file.readAShort();
        this.posY = app.file.readAShort();
        this.posSlope = app.file.readAShort();
        this.posAngle = app.file.readAShort();
        this.posDir = app.file.readAInt();
        this.posTypeParent = app.file.readAShort();
        this.posOiList = app.file.readAShort();
        this.posLayer = app.file.readAShort();
        this.cdpHFII = app.file.readAShort();
        this.cdpOi = app.file.readAShort();
        app.file.skipBytes(4);
        this.shtSpeed = app.file.readAShort();
    }
}
