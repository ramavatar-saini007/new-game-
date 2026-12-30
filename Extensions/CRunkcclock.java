package Extensions;

import Actions.CActExtension;
import Conditions.CCndExtension;
import Expressions.CValue;
import OpenGL.CTextSurface;
import OpenGL.GLRenderer;
import RunLoop.CCreateObjectInfo;
import RunLoop.CRun;
import Services.CBinaryFile;
import Services.CFontInfo;
import Services.CRect;
import Services.CServices;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Typeface;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes13.dex */
public class CRunkcclock extends CRunExtension {
    public static final int ANALOG_CLOCK = 0;
    public static final int CALENDAR = 3;
    public static final int CLOCK = 0;
    public static final int COUNTDOWN = 2;
    public static final int DIGITAL_CLOCK = 1;
    public static final int FIXEDDATE = 2;
    public static final int INVISIBLE = 2;
    public static final int LONGDATE = 1;
    public static final int SHORTDATE = 0;
    public static final int STOPWATCH = 1;
    kcclockActs actions;
    kcclockCnds conditions;
    int crAnalogClockHours;
    int crAnalogClockMinutes;
    int crAnalogClockSeconds;
    int crFont;
    Calendar currentTime;
    double dChronoCounter;
    double dChronoStart;
    kcclockExpr expressions;
    Calendar initialTime;
    int lChrono;
    int lCountdownStart;
    Calendar lastRecordedTime;
    boolean sAnalogClockHours;
    boolean sAnalogClockLines;
    short sAnalogClockMarkerType;
    boolean sAnalogClockMinutes;
    boolean sAnalogClockSeconds;
    short sCalendarFormat;
    short sCalendarType;
    short sCenterX;
    short sCenterY;
    boolean sClockBorder;
    short sClockMode;
    short sDigitalClockType;
    boolean sDisplay;
    short sEventCount;
    CFontInfo sFont;
    short sHourX;
    short sHourY;
    short sMinHeight;
    short sMinWidth;
    short sMinuteX;
    short sMinuteY;
    short sSecondX;
    short sSecondY;
    short sType;
    short sUpdateCounter;
    boolean sVisible;
    Calendar startTimer;
    int textHeight;
    CTextSurface textSurface;
    int textWidth;
    public boolean updateAnalog;
    double[] months = {0.0d, 2.6784E8d, 5.0976E8d, 7.776E8d, 1.1232E9d, 1.30464E9d, 1.56384E9d, 1.83168E9d, 2.09952E9d, 2.35872E9d, 2.62656E9d, 2.88576E9d};
    String[] szRoman = {"I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X", "XI", "XII"};
    String[] FORMAT = {"dd/MM/yy", "d MMMM yyyy", "d MMMM, yyyy", "MMMM d, yyyy", "dd-MMM-yy", "MMMM, yy", "MMM-yy"};
    int ADJ = 3;
    public CValue tempValue = new CValue();

    String pad(String what, int l) {
        if (l < what.length()) {
            l = what.length();
        }
        return "0000000".substring(0, l - what.length()) + what;
    }

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return 9;
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        this.actions = new kcclockActs(this);
        this.conditions = new kcclockCnds(this);
        this.expressions = new kcclockExpr(this);
        this.ho.setX(cob.cobX);
        this.ho.setY(cob.cobY);
        this.ho.hoImgXSpot = 0;
        this.ho.hoImgYSpot = 0;
        this.ho.setWidth(file.readShort());
        this.ho.setHeight(file.readShort());
        file.skipBytes(64);
        this.sType = file.readShort();
        this.sClockMode = file.readShort();
        this.sClockBorder = file.readShort() != 0;
        this.sAnalogClockLines = file.readShort() != 0;
        this.sAnalogClockMarkerType = file.readShort();
        CFontInfo font = file.readLogFont();
        if (font.lfHeight == 8 && font.lfFaceName.toUpperCase(Locale.US).equals("SYSTEM")) {
            font.lfHeight = 13;
            font.lfWeight = 700;
        }
        this.sFont = font;
        this.crFont = file.readColor();
        file.readString(40);
        this.sAnalogClockSeconds = file.readShort() != 0;
        this.crAnalogClockSeconds = file.readColor();
        this.sAnalogClockMinutes = file.readShort() != 0;
        this.crAnalogClockMinutes = file.readColor();
        this.sAnalogClockHours = file.readShort() != 0;
        this.crAnalogClockHours = file.readColor();
        this.sDigitalClockType = file.readShort();
        this.sCalendarType = file.readShort();
        this.sCalendarFormat = file.readShort();
        file.readString(40);
        short sCountDownHours = file.readShort();
        short sCountDownMinutes = file.readShort();
        short sCountDownSeconds = file.readShort();
        this.lCountdownStart = (360000 * sCountDownHours) + (sCountDownMinutes * 6000) + (sCountDownSeconds * 100);
        this.sMinWidth = file.readShort();
        this.sMinHeight = file.readShort();
        switch (this.sType) {
            case 0:
            case 1:
            case 3:
                this.sFont = font;
                break;
        }
        this.sVisible = true;
        this.initialTime = Calendar.getInstance();
        this.startTimer = Calendar.getInstance();
        this.lastRecordedTime = Calendar.getInstance();
        this.currentTime = Calendar.getInstance();
        this.dChronoStart = 0.0d;
        this.lChrono = 0;
        this.sDisplay = true;
        this.textSurface = new CTextSurface(this.ho.hoAdRunHeader.rhApp, this.ho.hoImgWidth, this.ho.hoImgHeight);
        this.updateAnalog = true;
        return true;
    }

    @Override // Extensions.CRunExtension
    public void destroyRunObject(boolean bFast) {
        if (this.sVisible) {
            this.ho.redisplay();
        }
        if (this.textSurface != null) {
            this.textSurface.recycle();
        }
    }

    public Calendar getCurrentTime() {
        this.currentTime.setTimeInMillis((this.initialTime.getTimeInMillis() + System.currentTimeMillis()) - this.startTimer.getTimeInMillis());
        Calendar c = Calendar.getInstance();
        c.setTime(this.currentTime.getTime());
        return c;
    }

    public void changeTime(Date date) {
        this.initialTime.setTime(date);
        this.lastRecordedTime.setTime(date);
        this.startTimer = Calendar.getInstance();
    }

    @Override // Extensions.CRunExtension
    public int handleRunObject() {
        this.sUpdateCounter = (short) 0;
        Calendar cTime = getCurrentTime();
        double dCurrentChronoCounter = this.months[cTime.get(2)] + (((double) cTime.get(5)) * 8640000.0d) + (((double) cTime.get(11)) * 360000.0d) + (((double) cTime.get(12)) * 6000.0d) + (((double) cTime.get(13)) * 100.0d) + ((double) (cTime.get(14) / 10.0f));
        if ((dCurrentChronoCounter < this.dChronoCounter || (dCurrentChronoCounter > this.dChronoCounter + 200.0d && this.dChronoCounter != 0.0d)) && this.dChronoStart != 0.0d) {
            this.lChrono = (int) (((long) this.lChrono) + ((long) Math.abs((int) (this.dChronoCounter - this.dChronoStart))));
            this.dChronoStart = dCurrentChronoCounter;
        }
        this.dChronoCounter = dCurrentChronoCounter;
        switch (this.sType) {
            case 0:
            case 1:
            case 2:
                if (this.lastRecordedTime.get(13) != cTime.get(13)) {
                    this.sEventCount = (short) this.rh.rh4EventCount;
                    this.lastRecordedTime.set(13, cTime.get(13));
                    this.ho.pushEvent(1, this.ho.getEventParam());
                    if (this.lastRecordedTime.get(12) != cTime.get(12)) {
                        this.sEventCount = (short) this.rh.rh4EventCount;
                        this.lastRecordedTime.set(12, cTime.get(12));
                        this.ho.pushEvent(2, this.ho.getEventParam());
                        if (this.lastRecordedTime.get(10) != cTime.get(10)) {
                            this.sEventCount = (short) this.rh.rh4EventCount;
                            this.lastRecordedTime.set(10, cTime.get(10));
                            this.ho.pushEvent(3, this.ho.getEventParam());
                        }
                    }
                }
                break;
            case 3:
                if (this.lastRecordedTime.get(10) != cTime.get(10)) {
                    this.lastRecordedTime.set(10, cTime.get(10));
                    if (this.lastRecordedTime.get(5) != cTime.get(5)) {
                        this.sEventCount = (short) this.rh.rh4EventCount;
                        this.lastRecordedTime.set(5, cTime.get(5));
                        this.ho.pushEvent(4, this.ho.getEventParam());
                        if (this.lastRecordedTime.get(2) != cTime.get(2)) {
                            this.sEventCount = (short) this.rh.rh4EventCount;
                            this.lastRecordedTime.set(2, cTime.get(2));
                            this.ho.pushEvent(5, this.ho.getEventParam());
                            if (this.lastRecordedTime.get(1) != cTime.get(1)) {
                                this.sEventCount = (short) this.rh.rh4EventCount;
                                this.lastRecordedTime.set(1, cTime.get(1));
                                this.ho.pushEvent(6, this.ho.getEventParam());
                            }
                        }
                    }
                }
                break;
        }
        this.lastRecordedTime.setTime(cTime.getTime());
        return 1;
    }

    @Override // Extensions.CRunExtension
    public void displayRunObject() {
        GLRenderer renderer;
        int lCurrentChrono;
        int lCurrentChrono2;
        int hour;
        short minute;
        int lCurrentChrono3;
        int lCurrentChrono4;
        int lCurrentChrono5;
        int lCurrentChrono6;
        GLRenderer renderer2 = GLRenderer.inst;
        CRun rhPtr = this.ho.hoAdRunHeader;
        CRect rc = new CRect();
        if (this.sVisible) {
            rc.left = this.ho.hoX - rhPtr.rhWindowX;
            rc.right = rc.left + this.ho.hoImgWidth;
            rc.top = this.ho.hoY - rhPtr.rhWindowY;
            rc.bottom = rc.top + this.ho.hoImgHeight;
            renderer2.pushBase(rc.left, rc.top, rc.right - rc.left, rc.bottom - rc.top);
            int ampm = this.lastRecordedTime.get(9);
            short hour2 = (short) this.lastRecordedTime.get(11);
            short hsecond = (short) (this.lastRecordedTime.get(14) / 10);
            short minute2 = (short) this.lastRecordedTime.get(12);
            short second = (short) this.lastRecordedTime.get(13);
            short day = (short) this.lastRecordedTime.get(5);
            short year = (short) this.lastRecordedTime.get(1);
            short month = (short) (this.lastRecordedTime.get(2) + 1);
            short dayofweek = (short) (this.lastRecordedTime.get(7) - 1);
            short hour3 = (hour2 != 0 || this.sDigitalClockType >= 2) ? hour2 : (short) 12;
            switch (this.sType) {
                case 0:
                    renderer = renderer2;
                    if (this.sClockMode == 0) {
                        if (hour3 <= 11) {
                            hour = hour3;
                        } else {
                            hour = (short) (hour3 - 12);
                        }
                        if (this.sAnalogClockMarkerType != 2) {
                            CRect rcNewRect = new CRect();
                            rcNewRect.left = this.sMinWidth / 2;
                            rcNewRect.right = (rc.right - rc.left) - (this.sMinWidth / 2);
                            rcNewRect.top = this.sMinHeight / 2;
                            rcNewRect.bottom = (rc.bottom - rc.top) - (this.sMinHeight / 2);
                            RunDisplayAnalogTime(hour, minute2, second, rcNewRect, rc);
                            minute = minute2;
                        } else {
                            RunDisplayAnalogTime(hour, minute2, second, rc, rc);
                            minute = minute2;
                        }
                    } else {
                        if (this.dChronoStart != 0.0d) {
                            double dChronoStop = this.months[month - 1] + ((double) (day * 8640000)) + ((double) (hour3 * 360000)) + ((double) (minute2 * 6000)) + ((double) (second * 100)) + ((double) hsecond);
                            lCurrentChrono = this.lChrono + ((int) (dChronoStop - this.dChronoStart));
                        } else {
                            lCurrentChrono = this.lChrono;
                        }
                        if (2 != this.sClockMode) {
                            lCurrentChrono2 = lCurrentChrono;
                        } else {
                            int lCurrentChrono7 = this.lCountdownStart - lCurrentChrono;
                            if (lCurrentChrono7 >= 0) {
                                lCurrentChrono2 = lCurrentChrono7;
                            } else {
                                lCurrentChrono2 = 0;
                            }
                        }
                        int usHour = (int) (((long) lCurrentChrono2) / 360000);
                        if (usHour > 11) {
                            usHour -= 12;
                        }
                        int usMinute = (int) ((((long) lCurrentChrono2) - (((long) usHour) * 360000)) / 6000);
                        int usSecond = (int) (((((long) lCurrentChrono2) - (((long) usHour) * 360000)) - (((long) usMinute) * 6000)) / 100);
                        if (this.sAnalogClockMarkerType == 2) {
                            RunDisplayAnalogTime(usHour, usMinute, usSecond, rc, rc);
                        } else {
                            CRect rcNewRect2 = new CRect();
                            rcNewRect2.left = this.sMinWidth / 2;
                            rcNewRect2.right = (rc.right - rc.left) - (this.sMinWidth / 2);
                            rcNewRect2.top = this.sMinHeight / 2;
                            rcNewRect2.bottom = (rc.bottom - rc.top) - (this.sMinHeight / 2);
                            RunDisplayAnalogTime(usHour, usMinute, usSecond, rcNewRect2, rc);
                        }
                    }
                    break;
                case 1:
                    switch (this.sDigitalClockType) {
                        case 0:
                            renderer = renderer2;
                            if (this.sClockMode == 0) {
                                if (hour3 > 12) {
                                    hour3 = (short) (hour3 - 12);
                                }
                                String szTime = String.format("%02d:%02d %s", Short.valueOf(hour3), Short.valueOf(minute2), ampm == 0 ? "a.m. " : "p.m. ");
                                RunDisplayDigitalTime(szTime);
                            } else {
                                if (this.dChronoStart != 0.0d) {
                                    double dChronoStop2 = this.months[month - 1] + ((double) (day * 8640000)) + ((double) (hour3 * 360000)) + ((double) (minute2 * 6000)) + ((double) (second * 100)) + ((double) hsecond);
                                    lCurrentChrono3 = this.lChrono + ((int) (dChronoStop2 - this.dChronoStart));
                                } else {
                                    lCurrentChrono3 = this.lChrono;
                                }
                                if (2 == this.sClockMode && (lCurrentChrono3 = this.lCountdownStart - lCurrentChrono3) < 0) {
                                    lCurrentChrono3 = 0;
                                }
                                int usHour2 = (int) (((long) lCurrentChrono3) / 360000);
                                if (usHour2 > 11) {
                                    usHour2 -= 12;
                                }
                                String szTime2 = String.format("%02d:%02d", Integer.valueOf(usHour2), Integer.valueOf((int) ((((long) lCurrentChrono3) - (((long) usHour2) * 360000)) / 6000)));
                                RunDisplayDigitalTime(szTime2);
                            }
                            break;
                        case 1:
                            renderer = renderer2;
                            if (this.sClockMode == 0) {
                                if (hour3 > 12) {
                                    hour3 = (short) (hour3 - 12);
                                }
                                String szTime3 = String.format("%02d:%02d:%02d %s", Short.valueOf(hour3), Short.valueOf(minute2), Short.valueOf(second), ampm == 0 ? "a.m. " : "p.m. ");
                                RunDisplayDigitalTime(szTime3);
                            } else {
                                if (this.dChronoStart != 0.0d) {
                                    double dChronoStop3 = this.months[month - 1] + ((double) (day * 8640000)) + ((double) (hour3 * 360000)) + ((double) (minute2 * 6000)) + ((double) (second * 100)) + ((double) hsecond);
                                    lCurrentChrono4 = this.lChrono + ((int) (dChronoStop3 - this.dChronoStart));
                                } else {
                                    lCurrentChrono4 = this.lChrono;
                                }
                                if (2 == this.sClockMode && (lCurrentChrono4 = this.lCountdownStart - lCurrentChrono4) < 0) {
                                    lCurrentChrono4 = 0;
                                }
                                int usHour3 = (int) (((long) lCurrentChrono4) / 360000);
                                if (usHour3 > 11) {
                                    usHour3 -= 12;
                                }
                                int usMinute2 = (int) ((((long) lCurrentChrono4) - (((long) usHour3) * 360000)) / 6000);
                                int usSecond2 = (int) (((((long) lCurrentChrono4) - (((long) usHour3) * 360000)) - (((long) usMinute2) * 6000)) / 100);
                                if (usHour3 > 11) {
                                    usHour3 -= 12;
                                }
                                String szTime4 = String.format("%02d:%02d:%02d", Integer.valueOf(usHour3), Integer.valueOf(usMinute2), Integer.valueOf(usSecond2));
                                RunDisplayDigitalTime(szTime4);
                            }
                            break;
                        case 2:
                            renderer = renderer2;
                            if (this.sClockMode == 0) {
                                if (ampm != 0 && hour3 < 12) {
                                    hour3 = (short) (hour3 + 12);
                                }
                                String szTime5 = String.format("%02d:%02d", Short.valueOf(hour3), Short.valueOf(minute2));
                                RunDisplayDigitalTime(szTime5);
                            } else {
                                if (this.dChronoStart != 0.0d) {
                                    double dChronoStop4 = this.months[month - 1] + ((double) (day * 8640000)) + ((double) (hour3 * 360000)) + ((double) (minute2 * 6000)) + ((double) (second * 100)) + ((double) hsecond);
                                    lCurrentChrono5 = this.lChrono + ((int) (dChronoStop4 - this.dChronoStart));
                                } else {
                                    lCurrentChrono5 = this.lChrono;
                                }
                                if (2 == this.sClockMode && (lCurrentChrono5 = this.lCountdownStart - lCurrentChrono5) < 0) {
                                    lCurrentChrono5 = 0;
                                }
                                int usHour4 = (int) (((long) lCurrentChrono5) / 360000);
                                String szTime6 = String.format("%02d:%02d", Integer.valueOf(usHour4), Integer.valueOf((int) ((((long) lCurrentChrono5) - (((long) usHour4) * 360000)) / 6000)));
                                RunDisplayDigitalTime(szTime6);
                            }
                            break;
                        case 3:
                            if (this.sClockMode == 0) {
                                if (ampm != 0 && hour3 < 12) {
                                    hour3 = (short) (hour3 + 12);
                                }
                                String szTime7 = String.format("%02d:%02d:%02d", Short.valueOf(hour3), Short.valueOf(minute2), Short.valueOf(second));
                                RunDisplayDigitalTime(szTime7);
                                renderer = renderer2;
                            } else {
                                if (this.dChronoStart != 0.0d) {
                                    double dChronoStop5 = this.months[month - 1] + ((double) (day * 8640000)) + ((double) (hour3 * 360000)) + ((double) (minute2 * 6000)) + ((double) (second * 100)) + ((double) hsecond);
                                    lCurrentChrono6 = ((int) (dChronoStop5 - this.dChronoStart)) + this.lChrono;
                                } else {
                                    lCurrentChrono6 = this.lChrono;
                                }
                                if (2 == this.sClockMode && (lCurrentChrono6 = this.lCountdownStart - lCurrentChrono6) < 0) {
                                    lCurrentChrono6 = 0;
                                }
                                int usHour5 = (int) (((long) lCurrentChrono6) / 360000);
                                int usMinute3 = (int) ((((long) lCurrentChrono6) - (((long) usHour5) * 360000)) / 6000);
                                renderer = renderer2;
                                String szTime8 = String.format("%02d:%02d:%02d", Integer.valueOf(usHour5), Integer.valueOf(usMinute3), Integer.valueOf((int) (((((long) lCurrentChrono6) - (((long) usHour5) * 360000)) - (((long) usMinute3) * 6000)) / 100)));
                                RunDisplayDigitalTime(szTime8);
                            }
                            break;
                        default:
                            renderer = renderer2;
                            break;
                    }
                    break;
                case 2:
                default:
                    renderer = renderer2;
                    break;
                case 3:
                    switch (this.sCalendarType) {
                        case 0:
                            String szDate = ComputeDate(year, month, day, dayofweek, DateFormat.getDateInstance(3));
                            RunDisplayCalendar(szDate, rc);
                            renderer = renderer2;
                            break;
                        case 1:
                            String szDate2 = ComputeDate(year, month, day, dayofweek, DateFormat.getDateInstance(0));
                            RunDisplayCalendar(szDate2, rc);
                            renderer = renderer2;
                            break;
                        case 2:
                            DateFormat sdf = new SimpleDateFormat(this.FORMAT[this.sCalendarFormat], Locale.getDefault());
                            String szDate3 = ComputeDate(year, month, day, dayofweek, sdf);
                            RunDisplayCalendar(szDate3, rc);
                            renderer = renderer2;
                            break;
                        default:
                            renderer = renderer2;
                            break;
                    }
                    break;
            }
            renderer.popBase();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void RunDisplayAnalogTime(int sHour, int sMinutes, int sSeconds, CRect rc, CRect bRect) {
        int sRayon;
        Point[] pntPoints;
        int sRayon2;
        int i;
        String szString;
        GLRenderer renderer = GLRenderer.inst;
        int a = 0;
        char c = 1;
        Point[] pntPoints2 = {new Point(), new Point(), new Point()};
        short align = CServices.DT_CENTER;
        if (rc.right - rc.left > rc.bottom - rc.top) {
            sRayon = (rc.bottom - rc.top) / 2;
        } else {
            int sRayon3 = rc.right;
            sRayon = (sRayon3 - rc.left) / 2;
        }
        int sRayon4 = sRayon - 1;
        if (this.updateAnalog) {
            this.textHeight = getAnalogTextHeight(this.textSurface.textPaint, this.sFont.createFont());
            this.textWidth = getAnalogTextWidth(this.textSurface.textPaint, this.sFont.createFont(), "WW1");
        }
        pntPoints2[0].y = ((rc.bottom - rc.top) / 2) + this.textHeight + this.ADJ;
        pntPoints2[0].x = ((rc.right - rc.left) / 2) + ((this.textWidth * 2) / 4);
        this.sCenterX = (short) pntPoints2[0].x;
        this.sCenterY = (short) pntPoints2[0].y;
        if (true == this.sAnalogClockHours) {
            pntPoints = pntPoints2;
            pntPoints2[1].x = pntPoints2[0].x + ((int) (Math.cos(((((double) sHour) + (((double) sMinutes) / 60.0d)) * 0.523d) - 1.57d) * (((double) sRayon4) / 1.5d)));
            pntPoints[1].y = pntPoints[0].y + ((int) (Math.sin(((((double) sHour) + (((double) sMinutes) / 60.0d)) * 0.523d) - 1.57d) * (((double) sRayon4) / 1.5d)));
            this.sHourX = (short) pntPoints[1].x;
            this.sHourY = (short) pntPoints[1].y;
            sRayon2 = sRayon4;
            renderer.renderLine(pntPoints[0].x, pntPoints[0].y, pntPoints[1].x, pntPoints[1].y, this.crAnalogClockHours, 2);
        } else {
            pntPoints = pntPoints2;
            sRayon2 = sRayon4;
        }
        if (true == this.sAnalogClockMinutes) {
            pntPoints[1].x = pntPoints[0].x + ((int) (Math.cos((((double) sMinutes) * 0.104d) - 1.57d) * ((double) sRayon2)));
            pntPoints[1].y = pntPoints[0].y + ((int) (Math.sin((((double) sMinutes) * 0.104d) - 1.57d) * ((double) sRayon2)));
            this.sMinuteX = (short) pntPoints[1].x;
            this.sMinuteY = (short) pntPoints[1].y;
            renderer.renderLine(pntPoints[0].x, pntPoints[0].y, pntPoints[1].x, pntPoints[1].y, this.crAnalogClockMinutes, 2);
        }
        if (true == this.sAnalogClockSeconds) {
            pntPoints[1].x = pntPoints[0].x + ((int) (Math.cos((((double) sSeconds) * 0.104d) - 1.57d) * ((double) sRayon2)));
            pntPoints[1].y = pntPoints[0].y + ((int) (Math.sin((((double) sSeconds) * 0.104d) - 1.57d) * ((double) sRayon2)));
            this.sSecondX = (short) pntPoints[1].x;
            this.sSecondY = (short) pntPoints[1].y;
            renderer.renderLine(pntPoints[0].x, pntPoints[0].y, pntPoints[1].x, pntPoints[1].y, this.crAnalogClockSeconds, 2);
        }
        if (true != this.sAnalogClockLines) {
            i = 0;
        } else {
            int a2 = 1;
            while (a2 < 13) {
                int i2 = a;
                char c2 = c;
                pntPoints[c].x = pntPoints[a].x + ((int) (Math.cos((((double) a2) * 0.523d) - 1.57d) * ((double) sRayon2) * 0.9d));
                pntPoints[c2].y = pntPoints[i2].y + ((int) (Math.sin((((double) a2) * 0.523d) - 1.57d) * ((double) sRayon2) * 0.9d));
                pntPoints[r14].x = pntPoints[i2].x + ((int) (Math.cos((((double) a2) * 0.523d) - 1.57d) * ((double) sRayon2) * 1.0d));
                pntPoints[r14].y = pntPoints[i2].y + ((int) (Math.sin((((double) a2) * 0.523d) - 1.57d) * ((double) sRayon2) * 1.0d));
                renderer.renderLine(pntPoints[c2].x, pntPoints[c2].y, pntPoints[r14].x, pntPoints[r14].y, this.crFont, 2);
                a2++;
                a = i2;
                c = c2;
            }
            i = a;
        }
        if (!this.updateAnalog && this.sAnalogClockMarkerType != 2) {
            this.textSurface.draw(0, 0, -1, 0, -1);
            return;
        }
        if (this.sAnalogClockMarkerType != 2) {
            this.updateAnalog = i;
            CRect rcFont = new CRect();
            if (this.sFont == null) {
                return;
            }
            this.sFont.createFont();
            this.textSurface.manualClear(this.crFont);
            for (int a3 = 1; a3 < 13; a3++) {
                if (this.sAnalogClockMarkerType == 0) {
                    szString = Integer.valueOf(a3).toString();
                } else {
                    szString = this.szRoman[a3 - 1];
                }
                int x = pntPoints[0].x + ((int) (Math.cos((((double) a3) * 0.523d) - 1.57d) * ((double) sRayon2)));
                int y = pntPoints[0].y + ((int) (Math.sin((((double) a3) * 0.523d) - 1.57d) * ((double) sRayon2)));
                switch (a3) {
                    case 1:
                    case 2:
                        rcFont.left = x + 1;
                        rcFont.bottom = y + 1;
                        rcFont.right = rcFont.left + this.textWidth;
                        rcFont.top = rcFont.bottom - this.textHeight;
                        align = CServices.DT_LEFT;
                        break;
                    case 3:
                        rcFont.left = x + 2;
                        rcFont.top = y - (this.textHeight / 2);
                        rcFont.right = rcFont.left + this.textWidth;
                        rcFont.bottom = rcFont.top + this.textHeight;
                        align = CServices.DT_LEFT;
                        break;
                    case 4:
                    case 5:
                        rcFont.left = x;
                        rcFont.top = y;
                        rcFont.right = rcFont.left + this.textWidth;
                        rcFont.bottom = rcFont.top + this.textHeight;
                        align = CServices.DT_LEFT;
                        break;
                    case 6:
                        rcFont.left = x - (this.textWidth / 2);
                        rcFont.top = y + 1;
                        rcFont.right = rcFont.left + this.textWidth;
                        rcFont.bottom = rcFont.top + this.textHeight;
                        align = CServices.DT_CENTER;
                        break;
                    case 7:
                    case 8:
                        rcFont.right = x - 1;
                        rcFont.top = y - 1;
                        rcFont.left = rcFont.right - this.textWidth;
                        rcFont.bottom = rcFont.top + this.textHeight;
                        align = CServices.DT_CENTER;
                        break;
                    case 9:
                        rcFont.right = x;
                        rcFont.top = y - (this.textHeight / 2);
                        rcFont.left = rcFont.right - this.textWidth;
                        rcFont.bottom = rcFont.top + this.textHeight;
                        align = CServices.DT_CENTER;
                        break;
                    case 10:
                    case 11:
                        rcFont.right = x;
                        rcFont.bottom = y;
                        rcFont.left = rcFont.right - this.textWidth;
                        rcFont.top = rcFont.bottom - this.textHeight;
                        align = CServices.DT_CENTER;
                        break;
                    case 12:
                        rcFont.left = x - (this.textWidth / 2);
                        rcFont.bottom = y - 1;
                        rcFont.right = rcFont.left + this.textWidth;
                        rcFont.top = rcFont.bottom - this.textHeight;
                        align = CServices.DT_CENTER;
                        break;
                }
                CRect drawRc = new CRect();
                drawRc.left = (rcFont.left + ((rcFont.right - rcFont.left) / 2)) - (this.textWidth / 2);
                drawRc.top = (rcFont.top + ((rcFont.bottom - rcFont.top) / 2)) - (this.textHeight / 2);
                drawRc.right = drawRc.left + this.textWidth;
                drawRc.bottom = drawRc.top + this.textHeight + this.ADJ;
                this.textSurface.manualDrawText(szString, (short) (align | CServices.DT_VCENTER | CServices.DT_SINGLELINE), drawRc, this.crFont, this.sFont, false);
            }
            this.textSurface.updateTexture();
            this.textSurface.draw(0, 0, -1, 0, -1);
        }
    }

    private void RunDisplayDigitalTime(String szTime) {
        this.textSurface.setDimension(this.ho.hoImgWidth, this.ho.hoImgHeight);
        this.textSurface.resize(this.ho.hoImgWidth, this.ho.hoImgHeight, false);
        this.textSurface.setText(szTime, (short) (CServices.DT_CENTER | CServices.DT_VCENTER), this.crFont, this.sFont, false);
        this.textSurface.draw(0, 0, -1, 0, -1);
        if (this.sClockBorder) {
            GLRenderer.inst.renderRect(0, 0, this.ho.hoImgWidth - 2, this.ho.hoImgHeight - 2, this.crFont, 2);
        }
    }

    private String ComputeDate(short sYear, short sMonth, short sDayOfMonth, short sDayOfWeek, DateFormat df) {
        Calendar c = Calendar.getInstance();
        c.set(sYear, sMonth - 1, sDayOfMonth);
        return df.format(c.getTime());
    }

    private void RunDisplayCalendar(String szDate, CRect rc) {
        this.textSurface.setDimension(this.ho.hoImgWidth, this.ho.hoImgHeight);
        this.textSurface.resize(this.ho.hoImgWidth, this.ho.hoImgHeight, false);
        this.textSurface.setText(szDate, (short) (CServices.DT_CENTER | CServices.DT_VCENTER), this.crFont, this.sFont, false);
        this.textSurface.draw(0, 0, -1, 0, -1);
    }

    @Override // Extensions.CRunExtension
    public CFontInfo getRunObjectFont() {
        return this.sFont;
    }

    @Override // Extensions.CRunExtension
    public void setRunObjectFont(CFontInfo info, CRect pRc) {
        if (this.sType == 1 || this.sType == 3) {
            this.sFont = info;
            if (pRc != null) {
                this.ho.hoImgWidth = pRc.right - pRc.left;
                this.ho.hoImgHeight = pRc.bottom - pRc.top;
            }
            this.ho.modif();
            this.ho.roc.rcChanged = true;
        }
    }

    @Override // Extensions.CRunExtension
    public int getRunObjectTextColor() {
        return this.crFont;
    }

    @Override // Extensions.CRunExtension
    public void setRunObjectTextColor(int rgb) {
        this.crFont = rgb;
        this.ho.modif();
        this.ho.roc.rcChanged = true;
    }

    @Override // Extensions.CRunExtension
    public boolean condition(int num, CCndExtension cnd) {
        return this.conditions.get(num, cnd);
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
        this.actions.action(num, act);
    }

    @Override // Extensions.CRunExtension
    public CValue expression(int num) {
        return this.expressions.get(num);
    }

    private int getAnalogTextHeight(Paint p, Typeface t) {
        Paint p2 = this.textSurface.textPaint;
        p2.setTypeface(t);
        p2.setTextAlign(Paint.Align.CENTER);
        p2.setColor(this.crFont);
        return CServices.paintTextHeight(p2);
    }

    private int getAnalogTextWidth(Paint p, Typeface t, String s) {
        Paint p2 = this.textSurface.textPaint;
        p2.setTypeface(t);
        p2.setTextAlign(Paint.Align.LEFT);
        p2.setColor(this.crFont);
        return (int) p2.measureText(s);
    }
}
