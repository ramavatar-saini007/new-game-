package Extensions;

import Conditions.CCndExtension;
import java.util.Calendar;

/* JADX INFO: loaded from: classes13.dex */
public class kcclockCnds {
    static final int CND_CMPCHRONO = 0;
    static final int CND_CMPCOUNTDOWN = 7;
    static final int CND_NEWDAY = 4;
    static final int CND_NEWHOUR = 3;
    static final int CND_NEWMINUTE = 2;
    static final int CND_NEWMONTH = 5;
    static final int CND_NEWSECOND = 1;
    static final int CND_NEWYEAR = 6;
    static final int CND_VISIBLE = 8;
    CRunkcclock thisObject;

    public kcclockCnds(CRunkcclock object) {
        this.thisObject = object;
    }

    public boolean get(int num, CCndExtension cnd) {
        switch (num) {
            case 0:
                return CmpChrono(cnd);
            case 1:
                return NewSecond();
            case 2:
                return NewSecond();
            case 3:
                return NewSecond();
            case 4:
                return NewSecond();
            case 5:
                return NewSecond();
            case 6:
                return NewSecond();
            case 7:
                return CmpCountdown(cnd);
            case 8:
                return IsVisible();
            default:
                return false;
        }
    }

    private boolean CmpChrono(CCndExtension cnd) {
        if (this.thisObject.dChronoStart != 0.0d) {
            Calendar c = this.thisObject.getCurrentTime();
            double dChronoStop = this.thisObject.months[c.get(2)] + ((double) (c.get(5) * 8640000)) + ((double) (c.get(11) * 360000)) + ((double) (c.get(12) * 6000)) + ((double) (c.get(13) * 100)) + ((double) (c.get(14) / 10));
            return cnd.compareTime(this.thisObject.rh, 0, (this.thisObject.lChrono + ((int) (dChronoStop - this.thisObject.dChronoStart))) * 10);
        }
        return cnd.compareTime(this.thisObject.rh, 0, this.thisObject.lChrono * 10);
    }

    private boolean NewSecond() {
        return (this.thisObject.ho.hoFlags & 2) != 0 || this.thisObject.rh.rh4EventCount == this.thisObject.sEventCount;
    }

    private boolean CmpCountdown(CCndExtension cnd) {
        if (this.thisObject.dChronoStart != 0.0d) {
            Calendar c = this.thisObject.getCurrentTime();
            double dChronoStop = this.thisObject.months[c.get(2)] + ((double) (c.get(5) * 8640000)) + ((double) (c.get(11) * 360000)) + ((double) (c.get(12) * 6000)) + ((double) (c.get(13) * 100)) + ((double) (c.get(14) / 10));
            int lCurrentChrono = this.thisObject.lCountdownStart - (this.thisObject.lChrono + ((int) (dChronoStop - this.thisObject.dChronoStart)));
            if (lCurrentChrono < 0) {
                lCurrentChrono = 0;
            }
            return cnd.compareTime(this.thisObject.rh, 0, lCurrentChrono * 10);
        }
        return cnd.compareTime(this.thisObject.rh, 0, (this.thisObject.lCountdownStart - this.thisObject.lChrono) * 10);
    }

    private boolean IsVisible() {
        return this.thisObject.sVisible;
    }
}
