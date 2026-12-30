package Extensions;

import Actions.CActExtension;
import Params.CPositionInfo;
import java.util.Calendar;

/* JADX INFO: loaded from: classes13.dex */
public class kcclockActs {
    static final int ACT_HIDE = 12;
    static final int ACT_RESETCHRONO = 8;
    static final int ACT_SETCENTIEMES = 0;
    static final int ACT_SETCOUNTDOWN = 14;
    static final int ACT_SETDAYOFMONTH = 5;
    static final int ACT_SETDAYOFWEEK = 4;
    static final int ACT_SETHOURS = 3;
    static final int ACT_SETMINUTES = 2;
    static final int ACT_SETMONTH = 6;
    static final int ACT_SETPOSITION = 13;
    static final int ACT_SETSECONDES = 1;
    static final int ACT_SETXPOSITION = 17;
    static final int ACT_SETXSIZE = 19;
    static final int ACT_SETYEAR = 7;
    static final int ACT_SETYPOSITION = 18;
    static final int ACT_SETYSIZE = 20;
    static final int ACT_SHOW = 11;
    static final int ACT_STARTCHRONO = 9;
    static final int ACT_STARTCOUNTDOWN = 15;
    static final int ACT_STOPCHRONO = 10;
    static final int ACT_STOPCOUNTDOWN = 16;
    CRunkcclock thisObject;

    public kcclockActs(CRunkcclock object) {
        this.thisObject = object;
    }

    public void action(int num, CActExtension act) {
        switch (num) {
            case 0:
                SetCentiemes(act.getParamExpression(this.thisObject.rh, 0));
                break;
            case 1:
                SetSeconds(act.getParamExpression(this.thisObject.rh, 0));
                break;
            case 2:
                SetMinutes(act.getParamExpression(this.thisObject.rh, 0));
                break;
            case 3:
                SetHours(act.getParamExpression(this.thisObject.rh, 0));
                break;
            case 4:
                SetDayOfWeek(act.getParamExpression(this.thisObject.rh, 0));
                break;
            case 5:
                SetDayOfMonth(act.getParamExpression(this.thisObject.rh, 0));
                break;
            case 6:
                SetMonth(act.getParamExpression(this.thisObject.rh, 0));
                break;
            case 7:
                SetYear(act.getParamExpression(this.thisObject.rh, 0));
                break;
            case 8:
                ResetChrono();
                break;
            case 9:
                StartChrono();
                break;
            case 10:
                StopChrono();
                break;
            case 11:
                Show();
                break;
            case 12:
                Hide();
                break;
            case 13:
                SetPosition(act.getParamPosition(this.thisObject.rh, 0));
                break;
            case 14:
                SetCountdown(act.getParamTime(this.thisObject.rh, 0));
                break;
            case 15:
                StartCountdown();
                break;
            case 16:
                StopCountdown();
                break;
            case 17:
                SetXPosition(act.getParamExpression(this.thisObject.rh, 0));
                break;
            case 18:
                SetYPosition(act.getParamExpression(this.thisObject.rh, 0));
                break;
            case 19:
                SetXSize(act.getParamExpression(this.thisObject.rh, 0));
                break;
            case 20:
                SetYSize(act.getParamExpression(this.thisObject.rh, 0));
                break;
        }
    }

    private void SetCentiemes(int hundredths) {
        if (hundredths >= 0 && hundredths < 100) {
            Calendar c = this.thisObject.getCurrentTime();
            c.set(14, hundredths * 10);
            this.thisObject.changeTime(c.getTime());
            this.thisObject.ho.redraw();
        }
    }

    private void SetSeconds(int secs) {
        if (secs >= 0 && secs < 60) {
            Calendar c = this.thisObject.getCurrentTime();
            c.set(13, secs);
            this.thisObject.changeTime(c.getTime());
            this.thisObject.ho.redraw();
        }
    }

    private void SetMinutes(int mins) {
        if (mins >= 0 && mins < 60) {
            Calendar c = this.thisObject.getCurrentTime();
            c.set(12, mins);
            this.thisObject.changeTime(c.getTime());
            this.thisObject.ho.redraw();
        }
    }

    private void SetHours(int hours) {
        if (hours >= 0 && hours < 24) {
            Calendar c = this.thisObject.getCurrentTime();
            if (hours >= 12) {
                c.set(9, 1);
                hours -= 12;
            } else {
                c.set(9, 0);
            }
            c.set(10, hours);
            this.thisObject.changeTime(c.getTime());
            this.thisObject.ho.redraw();
        }
    }

    private void SetDayOfWeek(int day) {
        if (day >= 0 && day < 7) {
            Calendar c = this.thisObject.getCurrentTime();
            c.set(7, day + 1);
            this.thisObject.changeTime(c.getTime());
            this.thisObject.ho.redraw();
        }
    }

    private void SetDayOfMonth(int day) {
        if (day >= 1 && day < 32) {
            Calendar c = this.thisObject.getCurrentTime();
            c.set(5, day);
            this.thisObject.changeTime(c.getTime());
            this.thisObject.ho.redraw();
        }
    }

    private void SetMonth(int month) {
        if (month >= 1 && month < 13) {
            Calendar c = this.thisObject.getCurrentTime();
            c.set(2, month - 1);
            this.thisObject.changeTime(c.getTime());
            this.thisObject.ho.redraw();
        }
    }

    private void SetYear(int year) {
        if (year > 1979 && year < 2100) {
            Calendar c = this.thisObject.getCurrentTime();
            c.set(1, year);
            this.thisObject.changeTime(c.getTime());
            this.thisObject.ho.redraw();
        }
    }

    private void ResetChrono() {
        this.thisObject.dChronoStart = 0.0d;
        this.thisObject.lChrono = 0;
        this.thisObject.ho.redraw();
    }

    private void StartChrono() {
        if (this.thisObject.dChronoStart == 0.0d) {
            Calendar c = this.thisObject.getCurrentTime();
            this.thisObject.dChronoStart = this.thisObject.months[c.get(2)] + ((double) (c.get(5) * 8640000)) + ((double) (c.get(11) * 360000)) + ((double) (c.get(12) * 6000)) + ((double) (c.get(13) * 100)) + ((double) (c.get(14) / 10));
        }
    }

    private void StopChrono() {
        if (this.thisObject.dChronoStart != 0.0d) {
            Calendar c = this.thisObject.getCurrentTime();
            double dChronoStop = this.thisObject.months[c.get(2)] + ((double) (c.get(5) * 8640000)) + ((double) (c.get(11) * 360000)) + ((double) (c.get(12) * 6000)) + ((double) (c.get(13) * 100)) + ((double) (c.get(14) / 10));
            CRunkcclock cRunkcclock = this.thisObject;
            cRunkcclock.lChrono = (int) (((double) cRunkcclock.lChrono) + (dChronoStop - this.thisObject.dChronoStart));
            this.thisObject.dChronoStart = 0.0d;
        }
    }

    private void Show() {
        if (!this.thisObject.sVisible) {
            this.thisObject.sVisible = true;
            this.thisObject.ho.redraw();
        }
    }

    private void Hide() {
        if (this.thisObject.sVisible) {
            this.thisObject.sVisible = false;
            this.thisObject.ho.redraw();
        }
    }

    private void SetPosition(CPositionInfo pos) {
        this.thisObject.ho.setPosition(pos.x, pos.y);
        this.thisObject.ho.redraw();
    }

    private void SetCountdown(int time) {
        this.thisObject.lCountdownStart = time / 10;
        this.thisObject.dChronoStart = 0.0d;
        this.thisObject.lChrono = 0;
        this.thisObject.ho.redraw();
    }

    private void StartCountdown() {
        if (this.thisObject.dChronoStart == 0.0d) {
            Calendar c = this.thisObject.getCurrentTime();
            this.thisObject.dChronoStart = this.thisObject.months[c.get(2)] + ((double) (c.get(5) * 8640000)) + ((double) (c.get(11) * 360000)) + ((double) (c.get(12) * 6000)) + ((double) (c.get(13) * 100)) + ((double) (c.get(14) / 10));
        }
    }

    private void StopCountdown() {
        if (this.thisObject.dChronoStart != 0.0d) {
            Calendar c = this.thisObject.getCurrentTime();
            double dChronoStop = this.thisObject.months[c.get(2)] + ((double) (c.get(5) * 8640000)) + ((double) (c.get(11) * 360000)) + ((double) (c.get(12) * 6000)) + ((double) (c.get(13) * 100)) + ((double) (c.get(14) / 10));
            CRunkcclock cRunkcclock = this.thisObject;
            cRunkcclock.lChrono = (int) (((double) cRunkcclock.lChrono) + (dChronoStop - this.thisObject.dChronoStart));
            this.thisObject.dChronoStart = 0.0d;
        }
    }

    private void SetXPosition(int x) {
        this.thisObject.ho.setX(x);
        this.thisObject.ho.redraw();
    }

    private void SetYPosition(int y) {
        this.thisObject.ho.setY(y);
        this.thisObject.ho.redraw();
    }

    private void SetXSize(int w) {
        this.thisObject.ho.setWidth(w);
        this.thisObject.ho.redraw();
    }

    private void SetYSize(int h) {
        this.thisObject.ho.setHeight(h);
        this.thisObject.ho.redraw();
    }
}
