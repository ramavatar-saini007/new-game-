package Services;

import Runtime.MMFRuntime;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class FontUtils {
    private IgnoreCaseMap InternalFonts;
    private IgnoreCaseMap PackedFonts;
    private final Hashtable<String, Typeface> mCacheFonts = new Hashtable<>();
    public boolean packed;

    public FontUtils() {
        this.packed = false;
        this.PackedFonts = null;
        this.InternalFonts = null;
        this.InternalFonts = enumInternalFonts();
        if (MMFRuntime.FONTPACK) {
            this.PackedFonts = enumPackedFonts();
            if (this.PackedFonts != null) {
                this.packed = true;
            }
        }
    }

    public Typeface loadFontFromAssets(String fontName, int italic, int weight, int style) throws Throwable {
        String name;
        Typeface typeface;
        String name2 = fontName;
        if (weight >= 500) {
            name2 = name2 + " Bold";
        }
        if (italic == 0) {
            name = name2;
        } else {
            name = name2 + " Italic";
        }
        synchronized (this.mCacheFonts) {
            try {
                try {
                    if (!this.mCacheFonts.containsKey(name)) {
                        Typeface typeface2 = Typeface.DEFAULT;
                        if (this.PackedFonts == null) {
                            typeface = Typeface.DEFAULT;
                        } else if (this.PackedFonts.containsKey(name)) {
                            typeface = Typeface.createFromAsset(MMFRuntime.inst.getAssets(), "fonts/" + this.PackedFonts.get(name));
                        } else {
                            String fontRegular = fontName;
                            if (this.PackedFonts.get(fontRegular) == null) {
                                fontRegular = fontRegular + " Regular";
                            }
                            Typeface tmpFont = Typeface.DEFAULT;
                            if (!this.PackedFonts.containsKey(fontRegular)) {
                                for (Map.Entry<String, String> set : this.PackedFonts.entrySet()) {
                                    String fontfacename = set.getKey().toLowerCase();
                                    if (fontfacename.contains(fontRegular.toLowerCase())) {
                                        tmpFont = Typeface.createFromAsset(MMFRuntime.inst.getAssets(), "fonts/" + this.PackedFonts.get(fontfacename));
                                        break;
                                    }
                                }
                            } else {
                                tmpFont = Typeface.createFromAsset(MMFRuntime.inst.getAssets(), "fonts/" + this.PackedFonts.get(fontRegular));
                            }
                            typeface = Typeface.create(tmpFont, style);
                        }
                        this.mCacheFonts.put(name, typeface);
                    }
                    return this.mCacheFonts.get(name);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    public static IgnoreCaseMap enumInternalFonts() {
        File[] files;
        String[] fontdirs = {"/system/fonts", "/system/font", "/data/fonts"};
        IgnoreCaseMap fonts = new IgnoreCaseMap();
        TTFReader reader = new TTFReader();
        for (String fontdir : fontdirs) {
            File dir = new File(fontdir);
            if (dir.exists() && (files = dir.listFiles()) != null) {
                for (File file : files) {
                    String fontname = reader.getTTFname(file.getAbsolutePath());
                    if (fontname != null) {
                        fonts.put(fontname.trim(), file.getAbsolutePath());
                    }
                }
            }
        }
        if (fonts.isEmpty()) {
            return null;
        }
        return fonts;
    }

    public static IgnoreCaseMap enumPackedFonts() {
        IgnoreCaseMap fonts = new IgnoreCaseMap();
        Resources resources = MMFRuntime.inst.getResources();
        AssetManager assetmanager = resources.getAssets();
        try {
            String[] assetList = assetmanager.list("fonts");
            if (assetList != null) {
                for (int i = 0; i < assetList.length; i++) {
                    String fontname = assetList[i].substring(0, assetList[i].lastIndexOf(46));
                    if (fontname != null) {
                        fonts.put(fontname.trim(), assetList[i]);
                    }
                }
            }
        } catch (IOException e) {
            if (MMFRuntime.isDebuggable) {
                e.printStackTrace();
            }
        }
        if (fonts.isEmpty()) {
            return null;
        }
        return fonts;
    }

    public boolean isFontInternal(String name) {
        if (this.InternalFonts != null && this.InternalFonts.containsKey(name)) {
            return true;
        }
        return false;
    }

    public boolean isFontPacked(String name) {
        if (this.PackedFonts != null && this.PackedFonts.containsKey(name)) {
            return true;
        }
        String lowerName = name.toLowerCase();
        for (String key : this.PackedFonts.keySet()) {
            if (key.startsWith(lowerName)) {
                return true;
            }
        }
        return false;
    }

    public String InternalFontPath(String name) {
        if (this.InternalFonts != null && this.InternalFonts.containsKey(name)) {
            return this.InternalFonts.get(name);
        }
        return null;
    }

    private static class IgnoreCaseMap extends HashMap<String, String> {
        private IgnoreCaseMap() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public String put(String key, String value) {
            return (String) super.put(key.toLowerCase(), value);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return super.isEmpty();
        }

        public String remove(String key) {
            return (String) super.remove((Object) key.toLowerCase());
        }

        public String get(String key) {
            return (String) super.get((Object) key.toLowerCase());
        }

        public boolean containsKey(String key) {
            return super.containsKey((Object) key.toLowerCase());
        }
    }
}
