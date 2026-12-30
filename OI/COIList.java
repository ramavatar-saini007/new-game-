package OI;

import Banks.IEnum;
import Services.CChunk;
import Services.CFile;

/* JADX INFO: loaded from: classes10.dex */
public class COIList {
    int currentOI;
    public short[] oiHandleToIndex;
    public byte[] oiLoaded;
    public short oiMaxHandle;
    public short oiMaxIndex;
    public byte[] oiToLoad;
    public COI[] ois;

    public void preLoad(CFile file) {
        this.oiMaxIndex = (short) file.readAInt();
        this.ois = new COI[this.oiMaxIndex];
        this.oiMaxHandle = (short) 0;
        for (int index = 0; index < this.oiMaxIndex; index++) {
            CChunk chk = new CChunk();
            while (chk.chID != CChunk.CHUNK_LAST) {
                chk.readHeader(file);
                if (chk.chSize != 0) {
                    long posEnd = file.getFilePointer() + chk.chSize;
                    switch (chk.chID) {
                        case 17476:
                            this.ois[index] = new COI();
                            this.ois[index].loadHeader(file);
                            if (this.ois[index].oiHandle >= this.oiMaxHandle) {
                                this.oiMaxHandle = (short) (this.ois[index].oiHandle + 1);
                            }
                            break;
                        case 17477:
                            this.ois[index].oiName = file.readAString();
                            break;
                        case 17478:
                            this.ois[index].oiFileOffset = file.getFilePointer();
                            break;
                        case 17480:
                            this.ois[index].oiEffectOffset = file.getFilePointer();
                            if (this.ois[index].oiEffectOffset != 0) {
                                this.ois[index].loadEffectData(file);
                            }
                            break;
                    }
                    file.seek(posEnd);
                }
            }
        }
        this.oiHandleToIndex = new short[this.oiMaxHandle];
        for (int index2 = 0; index2 < this.oiMaxIndex; index2++) {
            this.oiHandleToIndex[this.ois[index2].oiHandle] = (short) index2;
        }
        this.oiToLoad = new byte[this.oiMaxHandle];
        this.oiLoaded = new byte[this.oiMaxHandle];
        for (int n = 0; n < this.oiMaxHandle; n++) {
            this.oiToLoad[n] = 0;
            this.oiLoaded[n] = 0;
        }
    }

    public COI getOIFromHandle(short handle) {
        return this.ois[this.oiHandleToIndex[handle]];
    }

    public COI getOIFromIndex(short index) {
        return this.ois[index];
    }

    public void resetOICurrent() {
        for (int n = 0; n < this.oiMaxIndex; n++) {
            COI coi = this.ois[n];
            coi.oiFlags = (short) (coi.oiFlags & (-17));
        }
    }

    public void setOICurrent(int handle) {
        COI coi = this.ois[this.oiHandleToIndex[handle]];
        coi.oiFlags = (short) (coi.oiFlags | 16);
    }

    public COI getFirstOI() {
        for (int n = 0; n < this.oiMaxIndex; n++) {
            if ((this.ois[n].oiFlags & 16) != 0) {
                this.currentOI = n;
                return this.ois[n];
            }
        }
        return null;
    }

    public COI getNextOI() {
        if (this.currentOI < this.oiMaxIndex) {
            int n = this.currentOI;
            do {
                n++;
                if (n >= this.oiMaxIndex) {
                    return null;
                }
            } while ((this.ois[n].oiFlags & 16) == 0);
            this.currentOI = n;
            return this.ois[n];
        }
        return null;
    }

    public void resetToLoad() {
        for (int n = 0; n < this.oiMaxHandle; n++) {
            this.oiToLoad[n] = 0;
        }
    }

    public void setToLoad(int n) {
        this.oiToLoad[n] = 1;
    }

    public void load(CFile file) {
        for (int h = 0; h < this.oiMaxHandle; h++) {
            if (this.oiToLoad[h] != 0) {
                if (this.oiLoaded[h] == 0 || (this.oiLoaded[h] != 0 && (this.ois[this.oiHandleToIndex[h]].oiLoadFlags & 32) != 0)) {
                    this.ois[this.oiHandleToIndex[h]].load(file);
                    this.oiLoaded[h] = 1;
                }
            } else if (this.oiLoaded[h] != 0) {
                this.ois[this.oiHandleToIndex[h]].unLoad();
                this.oiLoaded[h] = 0;
            }
        }
        resetToLoad();
    }

    public void enumElements(IEnum enumImages, IEnum enumFonts) {
        for (int h = 0; h < this.oiMaxHandle; h++) {
            if (this.oiLoaded[h] != 0) {
                this.ois[this.oiHandleToIndex[h]].enumElements(enumImages, enumFonts);
            }
        }
    }
}
