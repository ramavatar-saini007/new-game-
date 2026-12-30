package Services;

import Runtime.Log;
import Runtime.MMFRuntime;
import android.app.Activity;
import android.app.Instrumentation;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.hardware.SensorEvent;
import android.media.MediaScannerConnection;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.core.view.ViewCompat;
import com.android.vending.expansion.zipfile.APEZProvider;
import com.google.android.material.timepicker.TimeModel;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Typography;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes7.dex */
public class CServices {
    private DynamicLayout dynamicLayout;
    public static short DT_LEFT = 0;
    public static short DT_TOP = 0;
    public static short DT_CENTER = 1;
    public static short DT_RIGHT = 2;
    public static short DT_BOTTOM = 8;
    public static short DT_VCENTER = 4;
    public static short DT_SINGLELINE = 32;
    public static short DT_CALCRECT = 1024;
    public static short DT_VALIGN = 2048;
    public static short CPTDISPFLAG_INTNDIGITS = 15;
    public static short CPTDISPFLAG_FLOATNDIGITS = 240;
    public static short CPTDISPFLAG_FLOATNDIGITS_SHIFT = 4;
    public static int CPTDISPFLAG_FLOATNDECIMALS = 61440;
    public static short CPTDISPFLAG_FLOATNDECIMALS_SHIFT = 12;
    public static short CPTDISPFLAG_FLOAT_FORMAT = 512;
    public static short CPTDISPFLAG_FLOAT_USENDECIMALS = 1024;
    public static short CPTDISPFLAG_FLOAT_PADD = 2048;

    public static Layout.Alignment textAlignment(int flags, boolean RTL) {
        if ((DT_CENTER & flags) != 0) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (!RTL) {
            if ((DT_RIGHT & flags) != 0) {
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if ((DT_RIGHT & flags) != 0) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_OPPOSITE;
    }

    public static boolean containsRtlChars(String text) {
        for (int i = 0; i < text.length(); i++) {
            int c = text.codePointAt(i);
            int direction = Character.getDirectionality(c);
            if (direction == 1 || direction == 2 || direction == 16 || direction == 17) {
                return true;
            }
        }
        return false;
    }

    static String wildcardToRegex(String wildcard) {
        if (wildcard.equals("*.*")) {
            return "";
        }
        if (wildcard.contains("*.")) {
            return wildcard.toLowerCase().replace("*.", ".");
        }
        return wildcard.toLowerCase().replace(".", "\\.").replace("*", "[a-z0-9]*");
    }

    public static File[] getFiles(String pathWithPattern) {
        String path;
        String lowerCase;
        String pathWithPattern2 = pathWithPattern.replace(IOUtils.DIR_SEPARATOR_WINDOWS, IOUtils.DIR_SEPARATOR_UNIX);
        int lastSlash = pathWithPattern2.lastIndexOf(47);
        if (lastSlash == -1) {
            path = pathWithPattern2;
        } else {
            path = pathWithPattern2.substring(0, lastSlash + 1);
        }
        if (lastSlash != -1 && lastSlash < pathWithPattern2.length() - 1) {
            lowerCase = pathWithPattern2.substring(lastSlash + 1).toLowerCase();
        } else {
            lowerCase = "";
        }
        final String pattern = wildcardToRegex(lowerCase);
        File directory = new File(path);
        return directory.listFiles(new FilenameFilter() { // from class: Services.CServices.1
            @Override // java.io.FilenameFilter
            public boolean accept(File dir, String name) {
                String lowercaseName = name.toLowerCase();
                if (pattern.equals("") || lowercaseName.contains(pattern)) {
                    return true;
                }
                return lowercaseName.matches(pattern);
            }
        });
    }

    public static void filterAccelerometer(SensorEvent e, double[] direct, double[] filtered, double[] instant, float nominalG) {
        switch (getActualOrientation()) {
            case 0:
                direct[0] = -(e.values[0] / nominalG);
                direct[1] = -(e.values[1] / nominalG);
                direct[2] = e.values[2] / nominalG;
                break;
            case 1:
                direct[0] = e.values[1] / nominalG;
                direct[1] = -(e.values[0] / nominalG);
                direct[2] = e.values[2] / nominalG;
                break;
            case 2:
                direct[0] = e.values[0] / nominalG;
                direct[1] = e.values[1] / nominalG;
                direct[2] = e.values[2] / nominalG;
                break;
            case 3:
                direct[0] = -(e.values[1] / nominalG);
                direct[1] = e.values[0] / nominalG;
                direct[2] = e.values[2] / nominalG;
                break;
        }
        filtered[0] = (direct[0] * 0.10000000149011612d) + (filtered[0] * 0.8999999985098839d);
        filtered[1] = (direct[1] * 0.10000000149011612d) + (filtered[1] * 0.8999999985098839d);
        filtered[2] = (direct[2] * 0.10000000149011612d) + (filtered[2] * 0.8999999985098839d);
        instant[0] = direct[0] - ((direct[0] * 0.10000000149011612d) + (instant[0] * 0.8999999985098839d));
        instant[1] = direct[1] - ((direct[1] * 0.10000000149011612d) + (instant[1] * 0.8999999985098839d));
        instant[2] = direct[2] - ((direct[2] * 0.10000000149011612d) + (instant[2] * 0.8999999985098839d));
    }

    public static String loadFile(String filename) {
        String s = "";
        try {
            if (!allowReadFileMode(filename)) {
                return "";
            }
            FileInputStream stream = new FileInputStream(filename);
            BufferedReader reader = new BufferedReader(new InputStreamReader(stream, Charset.forName(MMFRuntime.inst.charSet)));
            StringBuilder builder = new StringBuilder();
            char[] buffer = new char[16384];
            while (true) {
                int cpt = reader.read(buffer, 0, buffer.length);
                if (cpt > 0) {
                    builder.append(buffer, 0, cpt);
                } else {
                    s = builder.toString();
                    reader.close();
                    stream.close();
                    return s;
                }
            }
        } catch (Throwable th) {
            return s;
        }
    }

    public static boolean allowFileMode(String path) {
        return (MMFRuntime.inst.hasManifestPermission("android.permission.WRITE_EXTERNAL_STORAGE") && isExternalStorageWritable()) || path.contains(MMFRuntime.packageName);
    }

    public static boolean allowReadFileMode(String path) {
        return (MMFRuntime.inst.hasManifestPermission("android.permission.READ_EXTERNAL_STORAGE") && isExternalStorageReadable()) || path.contains(MMFRuntime.packageName);
    }

    public static boolean allowWriteFileMode(String path) {
        return (Build.VERSION.SDK_INT <= 29 && MMFRuntime.inst.hasManifestPermission("android.permission.WRITE_EXTERNAL_STORAGE") && MMFRuntime.inst.hasPermissionGranted("android.permission.WRITE_EXTERNAL_STORAGE")) || path.contains(MMFRuntime.packageName);
    }

    public static boolean canFusionRead(String path) {
        return MMFRuntime.inst.hasPermissionGranted("android.permission.READ_EXTERNAL_STORAGE") || MMFRuntime.inst.hasPermissionGranted("android.permission.READ_MEDIA_IMAGES") || MMFRuntime.inst.hasPermissionGranted("android.permission.READ_MEDIA_AUDIO") || MMFRuntime.inst.hasPermissionGranted("android.permission.READ_MEDIA_VIDEO") || !path.contains("/") || path.contains(MMFRuntime.packageName) || URLUtil.isNetworkUrl(path);
    }

    public static void saveFile(Context context, String path, String s) {
        context.getPackageName();
        try {
            if (allowWriteFileMode(path)) {
                FileOutputStream file = new FileOutputStream(path, false);
                file.write(s.getBytes(MMFRuntime.inst.charSet));
                file.flush();
                file.close();
            } else {
                File f = new File(path);
                OutputStream fos = saveFile(context, f);
                fos.write(s.getBytes(MMFRuntime.inst.charSet));
                fos.close();
            }
        } catch (Throwable t) {
            Log.Log("problem saving " + t.getMessage());
        }
    }

    public static OutputStream saveFile(Context context, File file) {
        Uri uri;
        String relative_path = getRelativePath(context, file);
        String file_name = file.getName();
        Uri contentUri = MediaStore.Files.getContentUri("external");
        if (file.exists()) {
            try {
                String[] selectionArgs = {relative_path};
                Cursor cursor = context.getContentResolver().query(contentUri, null, "relative_path=?", selectionArgs, null);
                if (cursor.getCount() == 0) {
                    Log.Log("No file found in " + relative_path);
                } else {
                    while (true) {
                        if (!cursor.moveToNext()) {
                            uri = null;
                            break;
                        }
                        String fileName = cursor.getString(cursor.getColumnIndex("_display_name"));
                        if (fileName.contentEquals(file_name)) {
                            long id = cursor.getLong(cursor.getColumnIndex(APEZProvider.FILEID));
                            Uri uri2 = ContentUris.withAppendedId(contentUri, id);
                            uri = uri2;
                            break;
                        }
                    }
                    if (uri == null) {
                        Log.Log(file.getName() + "not found");
                    } else {
                        try {
                            OutputStream outputStream = context.getContentResolver().openOutputStream(uri, "rwt");
                            Log.Log("File opened successfully ...");
                            return outputStream;
                        } catch (IOException e) {
                            Log.Log("Fail to write file ...");
                        }
                    }
                }
            } catch (Exception e2) {
                Log.Log("Fail to read file ...");
            }
        } else {
            Uri uri3 = null;
            try {
                ContentValues values = new ContentValues();
                values.put("_display_name", file_name);
                if (Build.VERSION.SDK_INT >= 29) {
                    values.put("relative_path", relative_path);
                } else {
                    values.put("_data", file.getPath());
                }
                String extension = getFileExtension(file_name);
                String mime = getMimeTypeFromExtension(extension);
                if (mime == null) {
                    values.put("mime_type", "*/*");
                } else {
                    values.put("mime_type", mime);
                }
                uri3 = context.getContentResolver().insert(contentUri, values);
                OutputStream outputStream2 = context.getContentResolver().openOutputStream(uri3);
                Log.Log("File created successfully ...");
                return outputStream2;
            } catch (IOException | NullPointerException e3) {
                Log.Log("Fail to create file ...");
                if (uri3 != null) {
                    context.getContentResolver().delete(uri3, null, null);
                }
            }
        }
        return null;
    }

    public static String readFile(Context context, File file) {
        String relative_path = getRelativePath(context, file);
        Uri contentUri = MediaStore.Files.getContentUri("external");
        String[] selectionArgs = {relative_path};
        Cursor cursor = context.getContentResolver().query(contentUri, null, "relative_path=?", selectionArgs, null);
        Uri uri = null;
        if (cursor != null) {
            try {
                if (cursor.moveToFirst()) {
                    do {
                        String fileName = cursor.getString(cursor.getColumnIndex("_display_name"));
                        if (fileName.equals(file.getName())) {
                            long id = cursor.getLong(cursor.getColumnIndex(APEZProvider.FILEID));
                            uri = ContentUris.withAppendedId(contentUri, id);
                            break;
                        }
                    } while (cursor.moveToNext());
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        if (uri == null) {
            Log.Log(file.getName() + " not found");
            return null;
        }
        try {
            InputStream inputStream = new BufferedInputStream(context.getContentResolver().openInputStream(uri));
            try {
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                try {
                    byte[] buffer = new byte[4096];
                    while (true) {
                        int bytesRead = inputStream.read(buffer);
                        if (bytesRead != -1) {
                            outputStream.write(buffer, 0, bytesRead);
                        } else {
                            String string = outputStream.toString(MMFRuntime.inst.charSet);
                            outputStream.close();
                            inputStream.close();
                            return string;
                        }
                        try {
                            inputStream.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        outputStream.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            } catch (Throwable th5) {
                inputStream.close();
                throw th5;
            }
        } catch (IOException e) {
            Log.Log("Fail to read file: " + e.getMessage());
            return null;
        }
    }

    public static boolean deleteFile(Context context, File file) {
        if (file.exists()) {
            String relative_path = getRelativePath(context, file);
            Uri contentUri = MediaStore.Files.getContentUri("external");
            String[] selectionArgs = {relative_path};
            Cursor cursor = null;
            try {
                Cursor cursor2 = context.getContentResolver().query(contentUri, null, "relative_path=?", selectionArgs, null);
                Uri uri = null;
                if (cursor2 == null) {
                    throw new RuntimeException("is null");
                }
                if (cursor2.getCount() == 0) {
                    Log.Log("No file found in " + relative_path);
                } else {
                    while (cursor2.moveToNext()) {
                        String fileName = cursor2.getString(cursor2.getColumnIndex("_display_name"));
                        if (fileName.equals(file.getName())) {
                            long id = cursor2.getLong(cursor2.getColumnIndex(APEZProvider.FILEID));
                            uri = ContentUris.withAppendedId(contentUri, id);
                            break;
                        }
                    }
                    if (uri == null) {
                        Log.Log(file.getName() + " not found");
                    } else {
                        int result = context.getContentResolver().delete(uri, null, null);
                        if (result > 0) {
                            if (cursor2 == null) {
                                return true;
                            }
                            cursor2.close();
                            return true;
                        }
                    }
                }
                if (cursor2 != null) {
                    cursor2.close();
                    return false;
                }
                return false;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }
        return false;
    }

    public static void saveImage(Context context, Bitmap bitmap, String path) throws IOException {
        OutputStream fos = null;
        File imageFile = null;
        String name = getFileFullName(path);
        String mime = getMimeTypeFromExtension(getFileExtension(path).replaceAll("\\.", ""));
        String relative_path = getRelativePath(context, new File(path));
        try {
            try {
                if (allowWriteFileMode(path)) {
                    imageFile = new File(path);
                    if (!imageFile.getParentFile().isDirectory()) {
                        imageFile.getParentFile().mkdirs();
                    }
                    fos = new FileOutputStream(imageFile);
                } else {
                    ContentResolver resolver = context.getContentResolver();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", name);
                    contentValues.put("mime_type", mime);
                    if (Build.VERSION.SDK_INT >= 29) {
                        contentValues.put("relative_path", relative_path);
                    } else {
                        contentValues.put("_data", path);
                    }
                    Uri uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    if (uri == null) {
                        throw new IOException("Failed to create new MediaStore record.");
                    }
                    fos = resolver.openOutputStream(uri);
                }
                if (mime.contains("png")) {
                    if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos)) {
                        throw new IOException("Failed to save bitmap.");
                    }
                } else if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos)) {
                    throw new IOException("Failed to save bitmap.");
                }
                fos.flush();
                if (fos != null) {
                    fos.close();
                }
            } catch (IOException e) {
                if (0 != 0) {
                    context.getContentResolver().delete(null, null, null);
                }
                if (0 != 0) {
                }
            }
            if (imageFile != null) {
                MediaScannerConnection.scanFile(context, new String[]{imageFile.toString()}, null, null);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                fos.close();
            }
            throw th;
        }
    }

    public static void makeFileVisible(Context context, File file) {
        MediaScannerConnection.scanFile(context, new String[]{file.toString()}, null, null);
    }

    public static int parseInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            NumberFormat USFormat = NumberFormat.getNumberInstance(Locale.US);
            try {
                return USFormat.parse(s).intValue();
            } catch (ParseException e2) {
                return 0;
            }
        }
    }

    public static Uri filenameToURI(String filename) {
        File file = new File(filename);
        if (Build.VERSION.SDK_INT < 24) {
            if (!filename.contains("android.")) {
                Uri uri = Uri.fromFile(file);
                return uri;
            }
            Uri uri2 = Uri.parse(filename);
            return uri2;
        }
        Context context = MMFRuntime.inst.getApplicationContext();
        Uri uri3 = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".provider", file);
        return uri3;
    }

    public static boolean isInternetConnected(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        if (activeNetwork != null) {
            return activeNetwork.getType() == 1 || activeNetwork.getType() == 0;
        }
        return false;
    }

    public static int HIWORD(int ul) {
        return ul >> 16;
    }

    public static int LOWORD(int ul) {
        return 65535 & ul;
    }

    public static int MAKELONG(int lo, int hi) {
        return (hi << 16) | (65535 & lo);
    }

    public static int getRValueJava(int rgb) {
        return (rgb >>> 16) & 255;
    }

    public static int getGValueJava(int rgb) {
        return (rgb >>> 8) & 255;
    }

    public static int getBValueJava(int rgb) {
        return rgb & 255;
    }

    public static int RGBJava(int r, int g, int b) {
        return ((r & 255) << 16) | ((g & 255) << 8) | (b & 255);
    }

    public static int swapRGB(int rgb) {
        int r = (rgb >>> 16) & 255;
        int g = (rgb >>> 8) & 255;
        int b = rgb & 255;
        return ((b & 255) << 16) | ((g & 255) << 8) | (r & 255);
    }

    public static int SemiTranspToAlpha(int semi) {
        if (semi == 128) {
            return 0;
        }
        return 255 - (semi * 2);
    }

    public static int AlphaToSemiTransp(int alpha) {
        if (alpha == 0) {
            return 128;
        }
        return (255 - alpha) / 2;
    }

    public static String getWord(String s, int start) {
        char c = ' ';
        if (s.charAt(start) == '\"') {
            c = Typography.quote;
            start++;
        }
        int n = start;
        while (n < s.length() && s.charAt(n) != c) {
            n++;
        }
        return s.substring(start, n);
    }

    public static Bitmap replaceColor(Bitmap imgSource, int oldColor, int newColor) {
        int width = imgSource.getWidth();
        int height = imgSource.getHeight();
        int[] pixels = new int[width * height];
        imgSource.getPixels(pixels, 0, width, 0, 0, width, height);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if ((pixels[(y * width) + x] & ViewCompat.MEASURED_SIZE_MASK) == oldColor) {
                    pixels[(y * width) + x] = (pixels[(y * width) + x] & ViewCompat.MEASURED_STATE_MASK) | newColor;
                }
            }
        }
        Bitmap imgDest = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        imgDest.setPixels(pixels, 0, width, 0, 0, width, height);
        return imgDest;
    }

    public static String intToString(int value, int displayFlags) {
        StringBuilder sb = new StringBuilder();
        if ((CPTDISPFLAG_INTNDIGITS & displayFlags) != 0) {
            int nDigits = CPTDISPFLAG_INTNDIGITS & displayFlags;
            String valueStr = Integer.toString(value);
            int length = valueStr.length();
            if (length < nDigits) {
                for (int i = 0; i < nDigits - length; i++) {
                    sb.append('0');
                }
            }
            sb.append(valueStr.substring(0, Math.min(length, nDigits)));
        } else {
            sb.append(value);
        }
        return sb.toString();
    }

    public static String doubleToString(double value, int displayFlags) {
        boolean bRemoveTrailingZeros = false;
        StringBuilder s = new StringBuilder();
        Formatter formatter = new Formatter(s, Locale.US);
        if ((CPTDISPFLAG_FLOAT_FORMAT & displayFlags) == 0) {
            int int_value = (int) value;
            if (value == int_value) {
                formatter.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(int_value));
            } else {
                formatter.format("%g", Double.valueOf(value));
            }
        } else {
            int nDigits = ((CPTDISPFLAG_FLOATNDIGITS & displayFlags) >> CPTDISPFLAG_FLOATNDIGITS_SHIFT) + 1;
            int nDecimals = -1;
            if ((CPTDISPFLAG_FLOAT_USENDECIMALS & displayFlags) != 0) {
                nDecimals = (CPTDISPFLAG_FLOATNDECIMALS & displayFlags) >> CPTDISPFLAG_FLOATNDECIMALS_SHIFT;
            } else if (value > -1.0d && value < 1.0d) {
                nDecimals = nDigits;
                bRemoveTrailingZeros = true;
            }
            StringBuilder fmtBuilder = new StringBuilder();
            if ((CPTDISPFLAG_FLOAT_PADD & displayFlags) != 0) {
                if (nDecimals > 0) {
                    nDigits++;
                }
                if (nDecimals >= 0) {
                    fmtBuilder.append("%0").append(nDigits).append('.').append(nDecimals).append("f");
                } else {
                    fmtBuilder.append("%0").append(nDigits).append("g");
                    bRemoveTrailingZeros = true;
                }
            } else if (nDecimals >= 0) {
                fmtBuilder.append("%.").append(nDecimals).append("f");
            } else {
                fmtBuilder.append("%g");
                bRemoveTrailingZeros = true;
            }
            String fmt = fmtBuilder.toString();
            formatter.format(fmt, Double.valueOf(value));
            if (bRemoveTrailingZeros && s.indexOf(".") != -1) {
                int len = s.length();
                while (len > 0 && (s.charAt(len - 1) == '0' || s.charAt(len - 1) == '.')) {
                    len--;
                }
                s.setLength(len);
            }
        }
        return s.toString();
    }

    public static void drawRegion(Canvas g, Paint p, Bitmap source, int sourceX, int sourceY, int sx, int sy, int destX, int destY) {
        int width = source.getWidth();
        int height = source.getHeight();
        if (sourceX < 0) {
            destX -= sourceX;
            sx += sourceX;
            sourceX = 0;
        }
        if (sourceX + sx > width) {
            sx = width - sourceX;
        }
        if (sourceY < 0) {
            destY -= sourceY;
            sy += sourceY;
            sourceY = 0;
        }
        if (sourceY + sy > height) {
            sy = height - sourceY;
        }
        if (sx > 0 && sy > 0) {
            Rect srcRect = new Rect(sourceX, sourceY, sourceX + sx, sourceY + sy);
            Rect dstRect = new Rect(destX, destY, destX + sx, destY + sy);
            g.drawBitmap(source, srcRect, dstRect, p);
        }
    }

    public static int paintTextHeight(Paint p) {
        return (int) (Math.ceil(-p.ascent()) + Math.ceil(p.descent()));
    }

    public static int paintTextHeight2(Paint p) {
        return (int) Math.ceil(p.getFontMetrics().bottom - p.getFontMetrics().top);
    }

    public static int[] getBitmapPixels(Bitmap img) {
        if (img == null) {
            return null;
        }
        int width = img.getWidth();
        int height = img.getHeight();
        if (width == 0 || height == 0) {
            return null;
        }
        int[] pixels = new int[width * height];
        img.getPixels(pixels, 0, width, 0, 0, width, height);
        return pixels;
    }

    public static int getActualOrientation() {
        Display display = MMFRuntime.inst.getWindow().getWindowManager().getDefaultDisplay();
        return display.getRotation();
    }

    public static double deviceDPI(Activity activity) {
        DisplayMetrics matrix = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(matrix);
        return ((double) matrix.densityDpi) * 1.0d;
    }

    public static float deviceDensity() {
        DisplayMetrics matrix = new DisplayMetrics();
        MMFRuntime.inst.getWindowManager().getDefaultDisplay().getMetrics(matrix);
        return matrix.density;
    }

    public static float getDPFromPixels(float pixels) {
        DisplayMetrics metrics = new DisplayMetrics();
        MMFRuntime.inst.getWindowManager().getDefaultDisplay().getMetrics(metrics);
        return pixels / metrics.density;
    }

    public static double getSPFromPixels(double pixels) {
        return (int) TypedValue.applyDimension(2, (float) pixels, MMFRuntime.inst.getResources().getDisplayMetrics());
    }

    public static float getHeightFromFontSize(int font_size, int min, float scale) {
        TextView text = new TextView(MMFRuntime.inst);
        text.setTypeface(Typeface.DEFAULT);
        text.setTextSize(0, font_size * scale);
        text.setMinHeight(min);
        return text.getTextSize();
    }

    public static float getHeightFromFont(CFontInfo font, float scale) {
        TextPaint text = new TextPaint();
        text.setTypeface(Typeface.DEFAULT);
        text.setTextSize(font.lfHeight * scale);
        text.setSubpixelText(true);
        text.setAntiAlias(true);
        StaticLayout layout = FStaticLayoutNew("WAQJYyaqjmw", text, 2048, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        float height = layout.getHeight();
        return height;
    }

    public static StaticLayout FSStaticLayout(CharSequence source, TextPaint paint, int width, Layout.Alignment alignment, float spacingmult, float spacingadd, boolean includepad) {
        StaticLayout retLayout = FStaticLayoutNew(source, paint, width, alignment, spacingmult, spacingadd, includepad);
        if (retLayout == null) {
            return FStaticLayoutOld(source, paint, width, alignment, spacingmult, spacingadd, includepad);
        }
        return retLayout;
    }

    private static StaticLayout FStaticLayoutNew(CharSequence source, TextPaint paint, int width, Layout.Alignment alignment, float spacingmult, float spacingadd, boolean includepad) {
        StaticLayout.Builder sb = StaticLayout.Builder.obtain(source, 0, source.length(), paint, width);
        sb.setAlignment(alignment);
        sb.setLineSpacing(spacingadd, spacingmult);
        sb.setIncludePad(includepad);
        StaticLayout layout = sb.build();
        return layout;
    }

    @Deprecated
    private static StaticLayout FStaticLayoutOld(CharSequence source, TextPaint paint, int width, Layout.Alignment alignment, float spacingmult, float spacingadd, boolean includepad) {
        StaticLayout layout = new StaticLayout(source, paint, width, alignment, spacingmult, spacingadd, includepad);
        return layout;
    }

    @Deprecated
    private static DynamicLayout FSDynamicLayout(CharSequence source, TextPaint paint, int width, Layout.Alignment alignment, float spacingmult, float spacingadd, boolean includepad) {
        DynamicLayout layout = new DynamicLayout(source, paint, width, alignment, spacingmult, spacingadd, includepad);
        return layout;
    }

    public static double deviceSizeInch() {
        DisplayMetrics matrix = new DisplayMetrics();
        MMFRuntime.inst.getWindowManager().getDefaultDisplay().getMetrics(matrix);
        int width = matrix.widthPixels;
        int height = matrix.heightPixels;
        float xdpi = matrix.xdpi;
        float ydpi = matrix.ydpi;
        float screenSizeWidth = width / xdpi;
        float screenSizeHeight = height / ydpi;
        double display = Math.sqrt((screenSizeWidth * screenSizeWidth) + (screenSizeHeight * screenSizeHeight));
        return display;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Services.CServices$2] */
    public static void simulateKey(final int KeyCode) {
        new Thread() { // from class: Services.CServices.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Instrumentation inst = new Instrumentation();
                    inst.sendKeyDownUpSync(KeyCode);
                } catch (Exception e) {
                    Log.Log("Exception when sendKeyDownUpSync " + e.toString());
                }
            }
        }.start();
    }

    public static boolean checkBitmapFitsInMemory(long bmpwidth, long bmpheight, int bmpdensity) {
        long reqsize = bmpwidth * bmpheight * ((long) bmpdensity);
        long allocNativeHeap = Debug.getNativeHeapAllocatedSize();
        Runtime runtime = Runtime.getRuntime();
        if (runtime.freeMemory() > 2 * reqsize) {
            return true;
        }
        long heapPad = (long) Math.max(4194304.0d, runtime.maxMemory() * 0.1d);
        String s = String.format("(MB) Max mem. available %.3f HeapPad: %.3f AllocNativeHeap: %.3f", Double.valueOf((runtime.maxMemory() / 1024.0d) / 1024.0d), Double.valueOf((heapPad / 1024.0d) / 1024.0d), Double.valueOf((allocNativeHeap / 1024.0d) / 1024.0d));
        Log.Log(s);
        return (reqsize + allocNativeHeap) + heapPad < runtime.maxMemory();
    }

    public static boolean checkFitsInMemoryAndCollect(long reqsize) {
        long allocNativeHeap = Debug.getNativeHeapAllocatedSize();
        Runtime runtime = Runtime.getRuntime();
        if (runtime.freeMemory() > 2 * reqsize) {
            return true;
        }
        long heapPad = (long) Math.max(4194304.0d, runtime.maxMemory() * 0.1d);
        String s = String.format(Locale.US, "(MB) Max mem. available %.3f HeapPad: %.3f AllocNativeHeap: %.3f", Double.valueOf((runtime.maxMemory() / 1024.0d) / 1024.0d), Double.valueOf((heapPad / 1024.0d) / 1024.0d), Double.valueOf((allocNativeHeap / 1024.0d) / 1024.0d));
        Log.Log(s);
        return (reqsize + allocNativeHeap) + heapPad < runtime.maxMemory();
    }

    public static int getTotalMegaRAM() {
        try {
            RandomAccessFile reader = new RandomAccessFile("/proc/meminfo", "r");
            String load = reader.readLine();
            Pattern p = Pattern.compile("(\\d+)");
            Matcher m = p.matcher(load);
            String value = "";
            while (m.find()) {
                value = m.group(1);
            }
            reader.close();
            double totRam = Double.parseDouble(value);
            int memTotalRAM = (int) (totRam / 1024.0d);
            return memTotalRAM;
        } catch (IOException e) {
            Log.Log("Error: " + e.toString());
            return 0;
        }
    }

    public static boolean stringContainsAnyItemFromList(String inputStr, String[] items) {
        List<String> list = Arrays.asList(items);
        for (String word : list) {
            boolean bFound = inputStr.contains(word);
            if (bFound) {
                return bFound;
            }
        }
        return false;
    }

    public static class ResolvedFile {
        public String path;
        public Uri uri;

        public ResolvedFile(String path, Uri uri) {
            this.path = path;
            this.uri = uri;
        }
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static boolean isGooglePhotosUri(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    public static String getContentType(Context context, Uri uri) {
        return context.getContentResolver().getType(uri);
    }

    public static ResolvedFile resolveSelectedFileUri(Context context, Uri selectedFileUri) {
        if (selectedFileUri == null) {
            return null;
        }
        String resolvedPath = getPath(context, selectedFileUri);
        if (resolvedPath != null && new File(resolvedPath).exists()) {
            return new ResolvedFile(resolvedPath, Uri.fromFile(new File(resolvedPath)));
        }
        return new ResolvedFile(null, selectedFileUri);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x00db  */
    public static String getPath(Context context, Uri uri) {
        if (DocumentsContract.isDocumentUri(context, uri)) {
            if (isExternalStorageDocument(uri)) {
                String docId = DocumentsContract.getDocumentId(uri);
                String[] split = docId.split(":");
                String type = split[0];
                if ("primary".equalsIgnoreCase(type)) {
                    return Environment.getExternalStorageDirectory() + "/" + split[1];
                }
                return "/storage/" + type + "/" + split[1];
            }
            if (isDownloadsDocument(uri)) {
                String id = DocumentsContract.getDocumentId(uri);
                if (id != null && id.startsWith("raw:")) {
                    return id.substring(4);
                }
                try {
                    Uri contentUri = ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(id));
                    return getDataColumn(context, contentUri, null, null);
                } catch (NumberFormatException e) {
                    Log.Log("DownloadsProvider: unexpected ID format: " + id);
                }
            } else if (isMediaDocument(uri)) {
                String docId2 = DocumentsContract.getDocumentId(uri);
                String[] split2 = docId2.split(":");
                Uri contentUri2 = null;
                switch (split2[0]) {
                    case "image":
                        contentUri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        break;
                    case "video":
                        contentUri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                        break;
                    case "audio":
                        contentUri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                        break;
                }
                String[] selectionArgs = {split2[1]};
                return getDataColumn(context, contentUri2, "_id=?", selectionArgs);
            }
        } else {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                if (isGooglePhotosUri(uri)) {
                    return getDataColumn(context, uri, null, null);
                }
                return getDataColumn(context, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:? A[SYNTHETIC] */
    public static String getDataColumn(Context context, Uri uri, String selection, String[] selectionArgs) throws Throwable {
        Throwable th;
        Exception e;
        int columnIndex;
        Cursor cursor = null;
        String[] projection = {"_data"};
        try {
            try {
                try {
                    cursor = context.getContentResolver().query(uri, projection, selection, selectionArgs, null);
                    if (cursor != null && cursor.moveToFirst() && (columnIndex = cursor.getColumnIndex("_data")) != -1) {
                        String string = cursor.getString(columnIndex);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return string;
                    }
                    if (cursor == null) {
                        return null;
                    }
                } catch (Exception e2) {
                    e = e2;
                    Log.Log("Failed to resolve file path: " + e.getMessage());
                    if (cursor == null) {
                        return null;
                    }
                }
            } catch (Exception e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
            cursor.close();
            return null;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                throw th;
            }
            cursor.close();
            throw th;
        }
    }

    public static Uri getUriFromName(Context context, String name) {
        String[] projection = {APEZProvider.FILEID, "title", "relative_path", "_display_name"};
        Log.Log("display name: " + name);
        Uri externalUri = MediaStore.Files.getContentUri("external");
        Cursor cursor = context.getContentResolver().query(externalUri, projection, "_display_name LIKE ?", new String[]{name}, null);
        if (cursor != null && cursor.getCount() == 1) {
            cursor.moveToFirst();
            int index = cursor.getColumnIndex(projection[0]);
            long fileId = cursor.getLong(index);
            cursor.close();
            return Uri.parse(externalUri.toString() + "/" + fileId);
        }
        if (cursor != null) {
            cursor.close();
            return null;
        }
        return null;
    }

    public static Uri getUriFromFile(Context context, File filename) {
        String[] projection;
        String relPath = getRelativePath(context, filename);
        if (Build.VERSION.SDK_INT > 28) {
            projection = new String[]{APEZProvider.FILEID, "title", "relative_path", "_display_name"};
        } else {
            projection = new String[]{APEZProvider.FILEID, "title", "_data", "_display_name"};
        }
        Log.Log("display name: " + filename.getName());
        Uri externalUri = MediaStore.Files.getContentUri("external");
        Cursor cursor = context.getContentResolver().query(externalUri, projection, "_display_name LIKE ?", new String[]{filename.getName()}, null);
        if (cursor != null) {
            if (cursor.getCount() == 1) {
                cursor.moveToFirst();
                int index = cursor.getColumnIndex(projection[0]);
                long fileId = cursor.getLong(index);
                cursor.close();
                return Uri.parse(externalUri.toString() + "/" + fileId);
            }
            if (cursor.getCount() <= 1) {
                return null;
            }
            while (cursor.moveToNext()) {
                int index2 = cursor.getColumnIndex(projection[0]);
                int path_index = cursor.getColumnIndex(projection[2]);
                long fileId2 = cursor.getLong(index2);
                String path = cursor.getString(path_index);
                if (relPath.contentEquals(path)) {
                    cursor.close();
                    return Uri.parse(externalUri.toString() + "/" + fileId2);
                }
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    public static String getRelativePath(Context context, File file) {
        String path = file.getAbsolutePath();
        String root = context.getExternalFilesDir(null).getAbsolutePath();
        if (!path.contains(root)) {
            root = Environment.getExternalStorageDirectory().getAbsolutePath();
        }
        String name = file.getName();
        if (!path.contains(root)) {
            return null;
        }
        return path.substring(root.length() + 1, path.length() - name.length());
    }

    public static String getFileExtension(String path) {
        if (path.lastIndexOf(".") == -1) {
            return "";
        }
        String ext = path.substring(path.lastIndexOf("."));
        return ext;
    }

    public static String getFileFullName(String path) {
        if (path.lastIndexOf("/") == -1) {
            return path;
        }
        String name = path.substring(path.lastIndexOf("/") + 1);
        return name;
    }

    public static String getFileName(String path) {
        String name = path;
        if (path.lastIndexOf("/") != -1) {
            name = path.substring(path.lastIndexOf("/") + 1);
        }
        int dot = name.lastIndexOf(46);
        return dot == -1 ? name : name.substring(0, dot);
    }

    public static String getFileExtensionFromUri(Context context, Uri uri) {
        MimeTypeMap mimeTypeMap = MimeTypeMap.getSingleton();
        String extension = mimeTypeMap.getExtensionFromMimeType(context.getContentResolver().getType(uri));
        return extension;
    }

    public static String getMimeTypeFromUri(Context context, Uri uri) {
        MimeTypeMap mimeTypeMap = MimeTypeMap.getSingleton();
        String extension = mimeTypeMap.getExtensionFromMimeType(context.getContentResolver().getType(uri));
        String mimeType = mimeTypeMap.getMimeTypeFromExtension(extension);
        return mimeType;
    }

    public static String getMimeTypeFromExtension(String extension) {
        MimeTypeMap mimeTypeMap = MimeTypeMap.getSingleton();
        String mimeType = mimeTypeMap.getMimeTypeFromExtension(extension.replace(".", ""));
        return mimeType;
    }

    public static boolean isExternalStorageWritable() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public static boolean isExternalStorageReadable() {
        return Environment.getExternalStorageState().equals("mounted") || Environment.getExternalStorageState().equals("mounted_ro");
    }

    public static boolean containsIgnoreCase(String str, String searchStr) {
        if (str == null || searchStr == null) {
            return false;
        }
        return Pattern.compile(Pattern.quote(searchStr), 2).matcher(str).find();
    }

    public static boolean IsDataStoragePath(String filePath) {
        File file = new File(filePath);
        String directoryPath = file.getParent();
        if (directoryPath == null) {
            return false;
        }
        return Environment.getExternalStorageDirectory().getPath().contains(directoryPath) || Environment.getDownloadCacheDirectory().getPath().contains(directoryPath) || Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath().contains(directoryPath) || directoryPath.contains(getAppInternalCacheDir()) || directoryPath.contains(getAppInternalFilesDir()) || directoryPath.contains(getAppExternalFilesDir());
    }

    private static String getAppInternalCacheDir() {
        return MMFRuntime.inst.getCacheDir().getPath();
    }

    private static String getAppInternalFilesDir() {
        return MMFRuntime.inst.getFilesDir().getPath();
    }

    private static String getAppExternalFilesDir() {
        return MMFRuntime.inst.getExternalFilesDir(null).getAbsolutePath();
    }

    public static ArrayList<String> getListOfFilesFromAsset(String path, Context context) {
        ArrayList<String> listOfAudioFiles = new ArrayList<>();
        try {
            String[] files = context.getAssets().list(path);
            if (files != null) {
                for (String file : files) {
                    ArrayList<String> innerFiles = getListOfFilesFromAsset(path + "/" + file, context);
                    if (innerFiles.isEmpty()) {
                        listOfAudioFiles.add(path + "/" + file);
                    } else {
                        listOfAudioFiles.addAll(innerFiles);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return listOfAudioFiles;
    }
}
