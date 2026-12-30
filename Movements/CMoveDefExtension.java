package Movements;

import Services.CFile;

/* JADX INFO: loaded from: classes3.dex */
public class CMoveDefExtension extends CMoveDef {
    public byte[] data;
    public boolean isPhysics = false;
    public String moduleName;
    public int mvtID;

    @Override // Movements.CMoveDef
    public void load(CFile file, int length) {
        file.skipBytes(14);
        this.data = new byte[length - 14];
        file.read(this.data);
    }

    public void setModuleName(String name, int id) {
        this.moduleName = new String(name);
        this.mvtID = id;
        if (this.moduleName.equalsIgnoreCase("box2d8directions") || this.moduleName.equalsIgnoreCase("box2dspring") || this.moduleName.equalsIgnoreCase("box2dspaceship") || this.moduleName.equalsIgnoreCase("box2dstatic") || this.moduleName.equalsIgnoreCase("box2dracecar") || this.moduleName.equalsIgnoreCase("box2daxial") || this.moduleName.equalsIgnoreCase("box2dplatform") || this.moduleName.equalsIgnoreCase("box2dbouncingball") || this.moduleName.equalsIgnoreCase("box2dbackground")) {
            this.isPhysics = true;
        }
    }
}
