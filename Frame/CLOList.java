package Frame;

import Application.CRunApp;
import OI.COI;

/* JADX INFO: loaded from: classes5.dex */
public class CLOList {
    public short[] handleToIndex;
    public CLO[] list;
    int loFranIndex;
    public int nIndex;

    public void load(CRunApp app) {
        this.nIndex = app.file.readAInt();
        this.list = new CLO[this.nIndex];
        int i = 0;
        for (int n = 0; n < this.nIndex; n++) {
            this.list[n] = new CLO();
            this.list[n].load(app.file);
            if (this.list[n].loHandle + 1 > i) {
                i = (short) (this.list[n].loHandle + 1);
            }
            COI pOI = app.OIList.getOIFromHandle(this.list[n].loOiHandle);
            this.list[n].loType = pOI.oiType;
        }
        this.handleToIndex = new short[i];
        for (int n2 = 0; n2 < this.nIndex; n2++) {
            this.handleToIndex[this.list[n2].loHandle] = (short) n2;
        }
    }

    public CLO getLOFromIndex(short index) {
        return this.list[index];
    }

    public CLO getLOFromHandle(short handle) {
        if (handle < this.handleToIndex.length) {
            return this.list[this.handleToIndex[handle]];
        }
        return null;
    }

    public CLO next_LevObj() {
        if (this.loFranIndex < this.nIndex) {
            do {
                CLO[] cloArr = this.list;
                int i = this.loFranIndex;
                this.loFranIndex = i + 1;
                CLO plo = cloArr[i];
                if (plo.loType >= 2) {
                    return plo;
                }
            } while (this.loFranIndex < this.nIndex);
            return null;
        }
        return null;
    }

    public CLO first_LevObj() {
        this.loFranIndex = 0;
        return next_LevObj();
    }
}
