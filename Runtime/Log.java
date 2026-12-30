package Runtime;

import Banks.CImage;
import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class Log extends Writer {
    private static boolean notNormallyEnded;
    private String output;

    public static void Log(String s) {
        android.util.Log.i(CImage.TAG, s);
    }

    public static void DEBUG(String s) {
        if (MMFRuntime.inst.DEBUG) {
            android.util.Log.d(CImage.TAG, s);
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        Log("[OpenGL] " + this.output);
        this.output = "";
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer
    public void write(char[] buf, int offset, int c) {
        for (int i = offset; i < buf.length; i++) {
            this.output += buf[i];
        }
    }

    public static void CleanLogcat() {
        try {
            Runtime.getRuntime().exec("logcat -c ");
        } catch (IOException e) {
            Log("I/O error when cleaning logcat");
        }
    }

    public static void GenerateLogcat() {
        GenerateLogcat(MMFRuntime.inst);
    }

    public static void GenerateLogcat(Context context) {
        SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd_MM_yyyy_HH_mm_ss", Locale.US);
        dateFormatGmt.setTimeZone(TimeZone.getTimeZone("GMT"));
        File directory = new File(context.getFilesDir() + "/reports");
        if (!directory.isDirectory()) {
            directory.mkdirs();
        }
        File outputFile = new File(context.getFilesDir() + "/reports", String.format(Locale.ENGLISH, "logcat_%s.txt", dateFormatGmt.format(new Date())));
        try {
            Runtime.getRuntime().exec("logcat -f " + outputFile.getAbsolutePath());
        } catch (IOException e) {
            Log("I/O error when making logcat");
        }
    }

    public static void CrashLogcat(Throwable e) {
        SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd_MM_yyyy_HH_mm_ss", Locale.US);
        dateFormatGmt.setTimeZone(TimeZone.getTimeZone("GMT"));
        File directory = new File(MMFRuntime.inst.getFilesDir() + "/reports");
        if (!directory.isDirectory()) {
            directory.mkdirs();
        }
        File outputFile = new File(MMFRuntime.inst.getFilesDir() + "/reports", String.format(Locale.ENGLISH, "crash_%s.txt", dateFormatGmt.format(new Date())));
        if (MMFRuntime.isDebuggable) {
            e.printStackTrace();
        }
        String report = MMFRuntime.version + " : " + e.toString();
        StackTraceElement[] stack = e.getStackTrace();
        Log("Stack has " + stack.length + " elements");
        try {
            FileOutputStream fOut = new FileOutputStream(outputFile);
            OutputStreamWriter outWriter = new OutputStreamWriter(fOut);
            for (StackTraceElement stackTraceElement : stack) {
                report = report + "\r\n    " + stackTraceElement.toString();
            }
            outWriter.append((CharSequence) report);
            outWriter.close();
            fOut.flush();
            fOut.close();
        } catch (IOException el) {
            Log("File write failed: " + el.toString());
        }
        GenerateLogcat();
    }

    public static boolean isEnabledReport(Context context) {
        SharedPreferences loggerInfo = context.getSharedPreferences("logger_report_info", 0);
        if (loggerInfo == null) {
            return false;
        }
        if (loggerInfo.getBoolean("logger_cleanAtStart", false)) {
            try {
                Runtime.getRuntime().exec("logcat -c ");
            } catch (IOException e) {
                Log("I/O error when cleaning logcat");
            }
        }
        boolean enabled = loggerInfo.getBoolean("logger_enabled", false);
        notNormallyEnded = loggerInfo.getBoolean("logger_setAtStart", false);
        if (enabled && notNormallyEnded) {
            GenerateLogcat(context);
            CleanLogcat();
        }
        return enabled;
    }

    public static boolean WasNormallyEnded() {
        return !notNormallyEnded;
    }

    public static void AboutToStart(Context context) {
        SharedPreferences loggerInfo = context.getSharedPreferences("logger_report_info", 0);
        if (loggerInfo != null) {
            SharedPreferences.Editor editor = loggerInfo.edit();
            editor.putBoolean("logger_setAtStart", true);
            editor.apply();
        }
    }

    public static void ResetAtStart(Context context) {
        SharedPreferences loggerInfo = context.getSharedPreferences("logger_report_info", 0);
        if (loggerInfo != null) {
            SharedPreferences.Editor editor = loggerInfo.edit();
            editor.remove("logger_setAtStart");
            editor.apply();
        }
    }
}
