package Banks;

import Services.CFile;
import Services.CFontInfo;

/* JADX INFO: loaded from: classes9.dex */
public class CFontBank implements IEnum {
    CFile file;
    short[] handleToIndex;
    int[] offsetsToFonts;
    short[] useCount;
    public CFont[] fonts = null;
    int nFonts = 0;
    int maxHandlesReel = 0;
    int maxHandlesTotal = 0;
    CFont nullFont = null;

    public void preLoad(CFile file) {
        int number = file.readAInt();
        this.maxHandlesReel = 0;
        long debut = file.getFilePointer();
        CFont temp = new CFont();
        for (int n = 0; n < number; n++) {
            temp.loadHandle(file);
            this.maxHandlesReel = Math.max(this.maxHandlesReel, temp.handle + 1);
        }
        file.seek(debut);
        this.offsetsToFonts = new int[this.maxHandlesReel];
        for (int n2 = 0; n2 < number; n2++) {
            long debut2 = file.getFilePointer();
            temp.loadHandle(file);
            this.offsetsToFonts[temp.handle] = (int) debut2;
        }
        this.useCount = new short[this.maxHandlesReel];
        resetToLoad();
        this.handleToIndex = null;
        this.maxHandlesTotal = this.maxHandlesReel;
        this.nFonts = 0;
        this.fonts = null;
    }

    public void load(CFile file) {
        this.nFonts = 0;
        for (int n = 0; n < this.maxHandlesReel; n++) {
            if (this.useCount[n] != 0) {
                this.nFonts++;
            }
        }
        CFont[] newFonts = new CFont[this.nFonts];
        int count = 0;
        for (int h = 0; h < this.maxHandlesReel; h++) {
            if (this.useCount[h] != 0) {
                if (this.fonts != null && this.handleToIndex[h] != -1 && this.fonts[this.handleToIndex[h]] != null) {
                    newFonts[count] = this.fonts[this.handleToIndex[h]];
                    newFonts[count].useCount = this.useCount[h];
                } else {
                    newFonts[count] = new CFont();
                    file.seek(this.offsetsToFonts[h]);
                    newFonts[count].load(file);
                    newFonts[count].useCount = this.useCount[h];
                }
                count++;
            }
        }
        this.fonts = newFonts;
        this.handleToIndex = new short[this.maxHandlesReel];
        for (int n2 = 0; n2 < this.maxHandlesReel; n2++) {
            this.handleToIndex[n2] = -1;
        }
        for (int n3 = 0; n3 < this.nFonts; n3++) {
            this.handleToIndex[this.fonts[n3].handle] = (short) n3;
        }
        this.maxHandlesTotal = this.maxHandlesReel;
        resetToLoad();
    }

    public CFont getFontFromHandle(short handle) {
        if (handle == -1) {
            return this.nullFont;
        }
        if (handle >= 0 && handle < this.maxHandlesTotal && this.handleToIndex[handle] != -1) {
            return this.fonts[this.handleToIndex[handle]];
        }
        return null;
    }

    public CFont getFontFromIndex(short index) {
        if (index >= 0 && index < this.nFonts) {
            return this.fonts[index];
        }
        return null;
    }

    public CFontInfo getFontInfoFromHandle(short handle) {
        CFont font = getFontFromHandle(handle);
        return font.getFontInfo();
    }

    public void resetToLoad() {
        for (int n = 0; n < this.maxHandlesReel; n++) {
            this.useCount[n] = 0;
        }
    }

    public void setToLoad(short handle) {
        if (handle == -1) {
            if (this.nullFont == null) {
                this.nullFont = new CFont();
                this.nullFont.createDefaultFont();
                return;
            }
            return;
        }
        short[] sArr = this.useCount;
        sArr[handle] = (short) (sArr[handle] + 1);
    }

    @Override // Banks.IEnum
    public int enumerate(int num) {
        setToLoad((short) num);
        return -1;
    }

    public short addFont(CFontInfo info) {
        int n = 0;
        while (n < this.nFonts && (this.fonts[n] == null || this.fonts[n].lfHeight != info.lfHeight || this.fonts[n].lfWeight != info.lfWeight || this.fonts[n].lfItalic != info.lfItalic || this.fonts[n].lfUnderline != info.lfUnderline || this.fonts[n].lfStrikeOut != info.lfStrikeOut || !this.fonts[n].lfFaceName.equalsIgnoreCase(info.lfFaceName))) {
            n++;
        }
        if (n < this.nFonts) {
            return this.fonts[n].handle;
        }
        short hFound = -1;
        for (int h = this.maxHandlesReel; h < this.maxHandlesTotal; h++) {
            if (this.handleToIndex[h] == -1) {
                hFound = (short) h;
                break;
            }
        }
        if (hFound == -1) {
            short[] newHToI = new short[this.maxHandlesTotal + 10];
            int h2 = 0;
            while (h2 < this.maxHandlesTotal) {
                newHToI[h2] = this.handleToIndex[h2];
                h2++;
            }
            while (h2 < this.maxHandlesTotal + 10) {
                newHToI[h2] = -1;
                h2++;
            }
            hFound = (short) this.maxHandlesTotal;
            this.maxHandlesTotal += 10;
            this.handleToIndex = newHToI;
        }
        int fFound = -1;
        for (int f = 0; f < this.nFonts; f++) {
            if (this.fonts[f] == null) {
                fFound = f;
                break;
            }
        }
        if (fFound == -1) {
            CFont[] newFonts = new CFont[this.nFonts + 10];
            int f2 = 0;
            while (f2 < this.nFonts) {
                newFonts[f2] = this.fonts[f2];
                f2++;
            }
            while (f2 < this.nFonts + 10) {
                newFonts[f2] = null;
                f2++;
            }
            fFound = this.nFonts;
            this.nFonts += 10;
            this.fonts = newFonts;
        }
        this.handleToIndex[hFound] = (short) fFound;
        this.fonts[fFound] = new CFont();
        this.fonts[fFound].handle = hFound;
        this.fonts[fFound].lfHeight = info.lfHeight;
        this.fonts[fFound].lfWeight = info.lfWeight;
        this.fonts[fFound].lfItalic = info.lfItalic;
        this.fonts[fFound].lfUnderline = info.lfUnderline;
        this.fonts[fFound].lfStrikeOut = info.lfStrikeOut;
        this.fonts[fFound].lfFaceName = new String(info.lfFaceName);
        return hFound;
    }
}
