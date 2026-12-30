package Runtime;

import android.os.Build;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import kotlin.text.Typography;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes7.dex */
public class CrashReporter implements Thread.UncaughtExceptionHandler {
    private static final StringBuilder info = new StringBuilder();
    private HashMap<String, String> postData;

    public static void addInfo(String subject, String data) {
        if (info.length() > 0) {
            info.append(IOUtils.LINE_SEPARATOR_WINDOWS);
        }
        info.append("    ").append(subject).append(" : ").append(data);
    }

    private String makePostDataString(HashMap<String, String> params) throws UnsupportedEncodingException {
        StringBuilder result = new StringBuilder();
        boolean first = true;
        for (Map.Entry<String, String> entry : params.entrySet()) {
            if (first) {
                first = false;
            } else {
                result.append(Typography.amp);
            }
            result.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
            result.append('=');
            result.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
        }
        return result.toString();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread t, Throwable e) {
        if (MMFRuntime.inst.enableLoggerReporting) {
            Log.CrashLogcat(e);
        }
        if (!MMFRuntime.inst.enableCrashReporting) {
            Log.Log("Crash reporting disabled");
            Thread.getDefaultUncaughtExceptionHandler().uncaughtException(t, e);
            return;
        }
        addInfo("Device ID", "no available");
        Log.Log("Reporting exception ...");
        if (MMFRuntime.isDebuggable) {
            e.printStackTrace();
        }
        StringBuilder report = new StringBuilder(MMFRuntime.version + " : " + e);
        report.append("Events line: ");
        StackTraceElement[] stack = e.getStackTrace();
        Log.Log("Stack has " + stack.length + " elements");
        for (StackTraceElement stackTraceElement : stack) {
            report.append("\r\n    ").append(stackTraceElement.toString());
        }
        String info_str = info.toString();
        if (!info_str.isEmpty()) {
            report.append("\r\n\r\n");
            report.append(info_str);
        }
        report.append(IOUtils.LINE_SEPARATOR_WINDOWS);
        report.append(Build.PRODUCT);
        report.append(IOUtils.LINE_SEPARATOR_WINDOWS);
        report.append(Build.MODEL);
        this.postData.put("report", report.toString());
        StringBuilder response = new StringBuilder();
        try {
            URL url = new URL("http://bugs.clickteam.com/report.php");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setReadTimeout(15000);
            conn.setConnectTimeout(15000);
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            conn.setRequestMethod("POST");
            conn.setDoInput(true);
            conn.setDoOutput(true);
            OutputStream os = conn.getOutputStream();
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, StandardCharsets.UTF_8));
            writer.write(makePostDataString(this.postData));
            writer.flush();
            writer.close();
            os.close();
            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                while (true) {
                    String line = br.readLine();
                    if (line == null) {
                        break;
                    } else {
                        response.append(line);
                    }
                }
                br.close();
            } else {
                new StringBuilder();
            }
        } catch (Exception e1) {
            if (MMFRuntime.isDebuggable) {
                e1.printStackTrace();
            }
        }
        Log.Log("Reported exception: " + e);
        Thread.getDefaultUncaughtExceptionHandler().uncaughtException(t, e);
    }
}
