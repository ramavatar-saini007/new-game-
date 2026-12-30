package Extensions;

import Application.CRunApp;
import Services.CFile;

/* JADX INFO: loaded from: classes13.dex */
public class CExtLoader {
    public static final int KPX_BASE = 32;
    CRunApp app;
    int extMaxHandles;
    CExtLoad[] extensions = null;
    short[] numOfConditions;

    public CExtLoader(CRunApp a) {
        this.app = a;
    }

    public void loadList(CFile file) {
        int extCount = file.readAShort();
        this.extMaxHandles = file.readAShort();
        this.extensions = new CExtLoad[this.extMaxHandles];
        this.numOfConditions = new short[this.extMaxHandles];
        for (int n = 0; n < this.extMaxHandles; n++) {
            this.extensions[n] = null;
        }
        if (extCount == 0 && this.extMaxHandles != 0) {
            for (int n2 = 0; n2 < this.extMaxHandles; n2++) {
                if (this.extensions[n2] != null) {
                    CRunExtension ext = this.extensions[n2].loadRunObject();
                    if (ext != null) {
                        this.numOfConditions[n2] = (short) ext.getNumberOfConditions();
                    } else {
                        this.extensions[n2] = null;
                    }
                }
            }
            return;
        }
        for (int n3 = 0; n3 < extCount; n3++) {
            CExtLoad e = new CExtLoad();
            e.loadInfo(file);
            CRunExtension ext2 = e.loadRunObject();
            if (ext2 != null) {
                this.extensions[e.handle] = e;
                this.numOfConditions[e.handle] = (short) ext2.getNumberOfConditions();
            }
        }
    }

    public CRunExtension loadRunObject(int type) {
        int type2 = type - 32;
        if (type2 >= this.extensions.length || this.extensions[type2] == null) {
            return null;
        }
        CRunExtension ext = this.extensions[type2].loadRunObject();
        return ext;
    }

    public int getNumberOfConditions(int type) {
        int type2 = type - 32;
        if (type2 < this.extensions.length) {
            return this.numOfConditions[type2];
        }
        return 0;
    }
}
