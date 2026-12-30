package Params;

import Application.CRunApp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: loaded from: classes11.dex */
public abstract class CParam {
    public static final short PARAM_EXPRESSION = 22;
    public short code;

    public abstract void load(CRunApp cRunApp);

    public static CParam create(CRunApp app) {
        long debut = app.file.getFilePointer();
        CParam param = null;
        short size = app.file.readAShort();
        short c = app.file.readAShort();
        switch (c) {
            case 1:
                param = new PARAM_OBJECT();
                break;
            case 2:
                param = new PARAM_TIME();
                break;
            case 3:
                param = new PARAM_SHORT();
                break;
            case 4:
                param = new PARAM_SHORT();
                break;
            case 5:
                param = new PARAM_INT();
                break;
            case 6:
                param = new PARAM_SAMPLE();
                break;
            case 7:
                param = new PARAM_SAMPLE();
                break;
            case 9:
                param = new PARAM_CREATE();
                break;
            case 10:
                param = new PARAM_SHORT();
                break;
            case 11:
                param = new PARAM_SHORT();
                break;
            case 12:
                param = new PARAM_SHORT();
                break;
            case 13:
                param = new PARAM_EVERY();
                break;
            case 14:
                param = new PARAM_KEY();
                break;
            case 15:
                param = new PARAM_EXPRESSION();
                break;
            case 16:
                param = new PARAM_POSITION();
                break;
            case 17:
                param = new PARAM_SHORT();
                break;
            case 18:
                param = new PARAM_SHOOT();
                break;
            case 19:
                param = new PARAM_ZONE();
                break;
            case 21:
                param = new PARAM_CREATE();
                break;
            case 22:
                param = new PARAM_EXPRESSION();
                break;
            case 23:
                param = new PARAM_EXPRESSION();
                break;
            case 24:
                param = new PARAM_COLOUR();
                break;
            case 25:
                param = new PARAM_INT();
                break;
            case 26:
                param = new PARAM_SHORT();
                break;
            case 27:
                param = new PARAM_EXPRESSION();
                break;
            case 28:
                param = new PARAM_EXPRESSION();
                break;
            case 29:
                param = new PARAM_INT();
                break;
            case 31:
                param = new PARAM_SHORT();
                break;
            case 32:
                param = new PARAM_SHORT();
                break;
            case 34:
                param = new PARAM_INT();
                break;
            case 35:
                param = new PARAM_SAMPLE();
                break;
            case 36:
                param = new PARAM_SAMPLE();
                break;
            case 37:
                param = new PARAM_SHORT();
                break;
            case 38:
                param = new PARAM_GROUP();
                break;
            case 39:
                param = new PARAM_GROUPOINTER();
                break;
            case 40:
                param = new PARAM_STRING();
                break;
            case 41:
                param = new PARAM_STRING();
                break;
            case 42:
                param = new PARAM_CMPTIME();
                break;
            case 43:
                param = new PARAM_SHORT();
                break;
            case 44:
                param = new PARAM_KEY();
                break;
            case 45:
                param = new PARAM_EXPRESSION();
                break;
            case 46:
                param = new PARAM_EXPRESSION();
                break;
            case 47:
                param = new PARAM_2SHORTS();
                break;
            case 48:
                param = new PARAM_INT();
                break;
            case 49:
                param = new PARAM_SHORT();
                break;
            case 50:
                param = new PARAM_SHORT();
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                param = new PARAM_2SHORTS();
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                param = new PARAM_EXPRESSION();
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                param = new PARAM_EXPRESSION();
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                param = new PARAM_EXPRESSION();
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                param = new PARAM_EXTENSION();
                break;
            case 56:
                param = new PARAM_INT();
                break;
            case 57:
                param = new PARAM_SHORT();
                break;
            case 58:
                param = new PARAM_SHORT();
                break;
            case 59:
                param = new PARAM_EXPRESSION();
                break;
            case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                param = new PARAM_SHORT();
                break;
            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                param = new PARAM_SHORT();
                break;
            case 62:
                param = new PARAM_EXPRESSION();
                break;
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                param = new PARAM_STRING();
                break;
            case 64:
                param = new PARAM_STRING();
                break;
            case 67:
                param = new PARAM_SHORT();
                break;
            case 68:
                param = new PARAM_MULTIPLEVAR();
                break;
            case 69:
                param = new PARAM_CHILDEVENT();
                break;
            case 72:
                param = new PARAM_ZONE();
                break;
        }
        param.code = c;
        param.load(app);
        app.file.seek(((long) size) + debut);
        return param;
    }
}
