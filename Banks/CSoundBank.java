package Banks;

import Application.CRunApp;
import Application.CSoundPlayer;
import Runtime.Log;
import Services.CFile;

/* JADX INFO: loaded from: classes9.dex */
public class CSoundBank implements IEnum {
    public static CSoundPlayer sPlayer;
    public boolean[] handleIsReady;
    public short[] handleToFlags;
    public int[] handleToFrequency;
    public int[] handleToLength;
    public int[] handleToSoundID;
    public String[] handleToSoundName;
    public int nHandlesReel;
    public int nHandlesTotal;
    public CSound[] sounds = null;
    short[] useCount;

    public CSoundBank(CSoundPlayer p) {
        sPlayer = p;
    }

    public void preLoad(CFile f) {
        this.nHandlesReel = f.readAShort();
        Log.Log("nHandlesReel: " + this.nHandlesReel);
        this.handleToLength = new int[this.nHandlesReel];
        this.handleToFrequency = new int[this.nHandlesReel];
        this.handleToFlags = new short[this.nHandlesReel];
        this.handleToSoundID = new int[this.nHandlesReel];
        this.handleIsReady = new boolean[this.nHandlesReel];
        this.handleToSoundName = new String[this.nHandlesReel];
        int numberOfSounds = f.readAShort();
        Log.Log("numberOfSounds: " + numberOfSounds);
        int max_sounds = 0;
        for (int i = 0; i < numberOfSounds; i++) {
            int handle = f.readAShort();
            this.handleToFlags[handle] = f.readAShort();
            this.handleToLength[handle] = f.readAInt();
            this.handleToFrequency[handle] = f.readAInt();
            if ((this.handleToFlags[handle] & 256) != 0) {
                int l = f.readAShort();
                this.handleToSoundName[handle] = f.readAString(l);
            }
            if ((this.handleToFlags[handle] & 255 & 48) == 0) {
                max_sounds++;
            }
            this.handleToSoundID[handle] = -1;
            this.handleIsReady[handle] = false;
        }
        int i2 = this.nHandlesReel;
        this.useCount = new short[i2];
        if ((sPlayer.app.gaNewFlags & 1) != 0) {
            Log.DEBUG("Max sounds over frame detected: " + max_sounds);
            sPlayer.soundPoolSound.startPoolSound(sPlayer.attributes, 24);
        }
        resetToLoad();
        this.sounds = null;
    }

    public CSound newSoundFromHandle(short handle) {
        if (this.sounds != null && handle >= 0 && handle < this.nHandlesReel && this.sounds[handle] != null) {
            CSound sound = this.sounds[handle];
            return new CSound(sound);
        }
        return null;
    }

    public int getSoundHandleFromName(String soundName) {
        if (this.sounds != null) {
            for (int h = 0; h < this.nHandlesReel; h++) {
                if (this.handleToSoundName[h] != null && this.handleToSoundName[h].equalsIgnoreCase(soundName)) {
                    return h;
                }
            }
            return -1;
        }
        return -1;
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
        String name;
        int max_sounds = 0;
        for (int h = 0; h < this.nHandlesReel; h++) {
            if ((sPlayer.app.gaNewFlags & 1) == 0) {
                if (this.handleToSoundID[h] != -1) {
                    sPlayer.soundPoolSound.unload(this.handleToSoundID[h]);
                    this.handleToSoundID[h] = -1;
                }
                if (this.sounds != null && this.sounds[h] != null) {
                    this.sounds[h].release();
                    this.sounds = null;
                }
            }
            if (this.useCount[h] != 0) {
                if ((this.handleToFlags[h] & 48) == 0) {
                    max_sounds++;
                }
            } else if ((sPlayer.app.gaNewFlags & 1) != 0) {
                if (this.sounds != null && this.sounds[h] != null) {
                    this.sounds[h].release();
                    this.sounds[h] = null;
                }
                if (this.handleToSoundID[h] != -1) {
                    sPlayer.soundPoolSound.unload(this.handleToSoundID[h]);
                    this.handleToSoundID[h] = -1;
                }
            }
        }
        Log.DEBUG("Max. preload sounds at frame detected: " + max_sounds);
        if ((sPlayer.app.gaNewFlags & 1) == 0) {
            sPlayer.soundPoolSound.startPoolSound(sPlayer.attributes, 24);
        }
        sPlayer.maxMediaSound = 0;
        sPlayer.maxSoundPool = 0;
        sPlayer.actMediaSound = 0;
        sPlayer.actSoundPool = 0;
        CSound[] newSounds = new CSound[this.nHandlesReel];
        int okLoaded = 0;
        sPlayer.soundPoolSound.setStartTime();
        for (int h2 = 0; h2 < this.nHandlesReel; h2++) {
            if (this.useCount[h2] != 0) {
                if (this.sounds != null && this.sounds[h2] != null) {
                    newSounds[h2] = this.sounds[h2];
                    if (this.sounds[h2].soundID > 0) {
                        okLoaded++;
                        if ((sPlayer.app.gaNewFlags & 1) == 0) {
                            this.sounds[h2].resetSoundPool();
                        }
                    }
                } else {
                    String name2 = this.handleToSoundName[h2];
                    if (name2 != null) {
                        name = name2;
                    } else {
                        name = "";
                    }
                    newSounds[h2] = new CSound(sPlayer, name, (short) h2, this.handleToSoundID[h2], this.handleToFrequency[h2], this.handleToLength[h2], this.handleToFlags[h2]);
                    if (this.handleToSoundID[h2] == -1 && (this.handleToFlags[h2] & 48) == 0) {
                        this.handleToSoundID[h2] = newSounds[h2].load((short) h2, 1);
                    }
                    if (this.handleToSoundID[h2] == -1) {
                        newSounds[h2].load((short) h2, app);
                    }
                }
            }
        }
        sPlayer.soundPoolSound.initPreLoad(max_sounds - okLoaded);
        this.sounds = (CSound[]) newSounds.clone();
        this.nHandlesTotal = this.nHandlesReel;
        resetToLoad();
    }

    public void unloadAll() {
        for (int h = 0; h < this.nHandlesReel; h++) {
            if (this.handleToSoundID[h] != -1) {
                sPlayer.soundPoolSound.unload(this.handleToSoundID[h]);
                this.handleToSoundID[h] = -1;
            }
            if (this.sounds != null && this.sounds[h] != null) {
                this.sounds[h].release();
                this.sounds[h] = null;
            }
        }
    }
}
