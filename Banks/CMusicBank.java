package Banks;

import Application.CMusicPlayer;
import Application.CRunApp;
import Services.CFile;

/* JADX INFO: loaded from: classes9.dex */
public class CMusicBank implements IEnum {
    short[] handleToIndex;
    public CMusicPlayer mPlayer;
    public CMusic[] musics = null;
    public int nHandlesReel;
    public int nMusics;
    short[] useCount;

    public CMusicBank(CMusicPlayer m) {
        this.mPlayer = m;
    }

    public void preLoad(CFile f) {
        this.nHandlesReel = f.readAShort();
        this.handleToIndex = new short[this.nHandlesReel];
        for (int n = 0; n < this.nHandlesReel; n++) {
            this.handleToIndex[n] = -1;
        }
        this.useCount = new short[this.nHandlesReel];
        resetToLoad();
        this.nMusics = 0;
        this.musics = null;
    }

    public CMusic getMusicFromHandle(short handle) {
        if (this.musics != null && handle >= 0 && handle < this.nHandlesReel && this.handleToIndex[handle] != -1) {
            return this.musics[this.handleToIndex[handle]];
        }
        return null;
    }

    public CMusic getMusicFromIndex(short index) {
        if (this.musics != null && index >= 0 && index < this.nMusics) {
            return this.musics[index];
        }
        return null;
    }

    public void resetToLoad() {
        for (int n = 0; n < this.nHandlesReel; n++) {
            this.useCount[n] = 0;
        }
    }

    public void setToLoad(short handle) {
        short[] sArr = this.useCount;
        sArr[handle] = (short) (sArr[handle] + 1);
    }

    @Override // Banks.IEnum
    public int enumerate(int num) {
        setToLoad((short) num);
        return -1;
    }

    public void load(CRunApp app) {
        this.nMusics = 0;
        for (int h = 0; h < this.nHandlesReel; h++) {
            if (this.useCount[h] != 0) {
                this.nMusics++;
            } else if (this.handleToIndex[h] != -1 && this.musics[this.handleToIndex[h]] != null) {
                this.musics[this.handleToIndex[h]].release();
            }
        }
        CMusic[] newMusics = new CMusic[this.nMusics];
        int count = 0;
        for (int h2 = 0; h2 < this.nHandlesReel; h2++) {
            if (this.useCount[h2] != 0) {
                if (this.musics != null && this.handleToIndex[h2] != -1 && this.musics[this.handleToIndex[h2]] != null) {
                    newMusics[count] = this.musics[this.handleToIndex[h2]];
                } else {
                    newMusics[count] = new CMusic(this.mPlayer);
                    newMusics[count].load((short) h2, app);
                }
                count++;
            }
        }
        this.musics = newMusics;
        this.handleToIndex = new short[this.nHandlesReel];
        for (int h3 = 0; h3 < this.nHandlesReel; h3++) {
            this.handleToIndex[h3] = -1;
        }
        for (int h4 = 0; h4 < this.nMusics; h4++) {
            this.handleToIndex[this.musics[h4].handle] = (short) h4;
        }
        resetToLoad();
    }

    public void unLoad() {
        if (this.nMusics == 0) {
            return;
        }
        for (CMusic music : this.musics) {
            if (music != null) {
                music.stop();
            }
        }
    }
}
