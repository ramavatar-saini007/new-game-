package Services;

import Application.CEmbeddedFile;
import Objects.CExtension;
import Runtime.Log;
import Runtime.MMFRuntime;
import Runtime.PermissionsResultAction;
import android.content.ContentResolver;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.NetworkOnMainThreadException;
import android.os.StrictMode;
import android.webkit.URLUtil;
import androidx.core.content.FileProvider;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes7.dex */
public class INIFile {
    private static final int INI_DONTWRITECHANGES = 64;
    private static final int INI_UTF8 = 8;
    private String currentFile;
    private int flags;
    private CExtension ho;
    private String iniExt;
    private String iniType;
    private boolean saved;
    private boolean saving;
    private final Object iniLock = new Object();
    private GroupInsensitiveMap IniGroups = new GroupInsensitiveMap();
    private boolean modified = false;
    private boolean enabled_perms = false;

    public INIFile(CExtension oho, String FullName, int oflag) {
        this.currentFile = FullName;
        this.flags = oflag;
        this.ho = oho;
        loadFromPermission();
    }

    public String getFileName() {
        return this.currentFile;
    }

    public void setFileName(String filename) {
        if (!this.IniGroups.isEmpty()) {
            saveFromPermision();
        }
        clear();
        this.IniGroups = null;
        this.currentFile = filename;
        this.IniGroups = new GroupInsensitiveMap();
        loadFromPermission();
    }

    public String getStringItem(String Group, String Item) {
        String szRet = "";
        INIgroups inigroup = this.IniGroups.get(Group);
        if (inigroup != null) {
            INIitems iniItem = inigroup.getItem(Item);
            if (iniItem != null) {
                szRet = iniItem.getItemValue();
            }
        }
        return szRet;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0030 A[PHI: r3
  0x0030: PHI (r3v4 'intRet' int) = (r3v0 'intRet' int), (r3v5 'intRet' int) binds: [B:14:0x0027, B:19:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    public Integer getIntegerItem(String Group, String Item) {
        int intRet = 0;
        INIgroups inigroup = this.IniGroups.get(Group);
        if (inigroup != null) {
            INIitems iniItem = inigroup.getItem(Item);
            if (iniItem != null) {
                try {
                    try {
                        String strVal = iniItem.getItemValue();
                        if (strVal != null) {
                            intRet = CServices.parseInt(strVal);
                        }
                        if (iniItem != null) {
                        }
                    } catch (NumberFormatException e) {
                        Log.Log("Number incorrectly formated ...");
                        if (iniItem != null) {
                        }
                        return Integer.valueOf(intRet);
                    }
                } catch (Throwable th) {
                    if (iniItem != null) {
                    }
                    throw th;
                }
            } else if (iniItem != null) {
            }
        }
        return Integer.valueOf(intRet);
    }

    public void addSection(String Group) {
        INIgroups inigroup = this.IniGroups.get(Group);
        if (inigroup == null) {
            INIgroups inigroup2 = new INIgroups(Group);
            this.IniGroups.put(Group, inigroup2);
        }
        this.modified = true;
    }

    public void setStringItem(String Group, String Item, String Value) {
        if (this.IniGroups == null) {
            return;
        }
        INIgroups inigroup = this.IniGroups.get(Group);
        if (inigroup == null) {
            inigroup = new INIgroups(Group);
            this.IniGroups.put(Group, inigroup);
        }
        inigroup.setItem(Item, Value);
        this.modified = true;
    }

    public void setIntegerItem(String Group, String Item, int Value) {
        if (this.IniGroups == null) {
            return;
        }
        INIgroups inigroup = this.IniGroups.get(Group);
        if (inigroup == null) {
            inigroup = new INIgroups(Group);
            this.IniGroups.put(Group, inigroup);
        }
        inigroup.setItem(Item, Integer.toString(Value));
        this.modified = true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038 A[PHI: r1
  0x0038: PHI (r1v2 'strArr' java.lang.String[]) = (r1v1 'strArr' java.lang.String[]), (r1v0 'strArr' java.lang.String[]) binds: [B:15:0x0036, B:8:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    public String[] getAllSectionNames() {
        Iterator<String> iterator = null;
        String[] strArr = null;
        int i = 0;
        try {
            if (!this.IniGroups.isEmpty()) {
                strArr = new String[this.IniGroups.size()];
                iterator = this.IniGroups.keySet().iterator();
                while (true) {
                    strArr[i] = iterator.next();
                    i++;
                    iterator.hasNext();
                }
            } else if (0 != 0) {
            }
        } catch (NoSuchElementException e) {
            if (iterator != null) {
            }
        } catch (Throwable th) {
            if (iterator != null) {
            }
            throw th;
        }
        return strArr;
    }

    public String[] getItemNames(String Group) {
        INIgroups inigroup = this.IniGroups.get(Group);
        if (inigroup == null) {
            return null;
        }
        String[] strArr = inigroup.getItemNames();
        return strArr;
    }

    public Map<String, INIitems> getItems(String Group) {
        INIgroups inigroup = this.IniGroups.get(Group);
        if (inigroup == null) {
            return null;
        }
        Map<String, INIitems> map = inigroup.getItems();
        return map;
    }

    public void removeItem(String Group, String Item) {
        INIgroups inigroup = this.IniGroups.get(Group);
        if (inigroup != null) {
            inigroup.removeItem(Item);
        }
        this.modified = true;
    }

    public void removeGroup(String Group) {
        if (this.IniGroups.containsKey(Group)) {
            INIgroups inigroup = this.IniGroups.get(Group);
            if (inigroup != null) {
                inigroup.delItemsGroup();
                inigroup.setGroup(null);
            }
            this.IniGroups.remove(Group);
        }
        this.modified = true;
    }

    public boolean saveFromPermision() {
        if (this.currentFile == null || this.currentFile.isEmpty()) {
            return false;
        }
        String checkname = makeFile(this.currentFile);
        if ((this.flags & 64) != 0) {
            return false;
        }
        if (!this.enabled_perms && checkname != null && !checkname.contains(MMFRuntime.packageName) && Build.VERSION.SDK_INT < 33 && !MMFRuntime.inst.hasPermissionGranted("android.permission.WRITE_EXTERNAL_STORAGE")) {
            MMFRuntime.inst.askForPermission(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, new PermissionsResultAction() { // from class: Services.INIFile.1
                @Override // Runtime.PermissionsResultAction
                public void onGranted() {
                    INIFile.this.enabled_perms = true;
                    INIFile.this.saved = INIFile.this.save();
                }

                @Override // Runtime.PermissionsResultAction
                public void onDenied(String permission) {
                    INIFile.this.enabled_perms = false;
                    if (Build.VERSION.SDK_INT > 29) {
                        INIFile.this.saved = INIFile.this.save();
                    }
                }
            });
        } else {
            this.saved = save();
        }
        return this.saved;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01ca A[Catch: Exception -> 0x01f1, TRY_LEAVE, TryCatch #9 {Exception -> 0x01f1, blocks: (B:105:0x018e, B:107:0x0194, B:117:0x01b3, B:119:0x01ca), top: B:155:0x018e }] */
    /* JADX WARN: Code duplicated, block: B:129:0x01e5  */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0113: MOVE (r5 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY] A[D('fs' java.io.OutputStream)]), block:B:73:0x0113 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public boolean save() {
        OutputStream fs;
        String internalPath;
        String filePath;
        OutputStream fs2;
        boolean bRet;
        BufferedWriter iniWriter;
        OutputStream fs3;
        if (!this.modified) {
            return true;
        }
        Iterator<String> iterator = null;
        boolean bRet2 = false;
        File file = null;
        ContentResolver contentResolver = MMFRuntime.resolver;
        String str = MMFRuntime.packageName;
        String filename = makeFile(this.currentFile);
        String tempname = filename + ".tmp";
        try {
            if (filename == null) {
                if (0 != 0) {
                    closeWriter(null);
                }
                return false;
            }
            try {
                if (this.IniGroups == null || this.IniGroups.isEmpty()) {
                    if (CServices.allowWriteFileMode(tempname)) {
                        file = new File(tempname);
                        if (file.exists()) {
                            file.delete();
                        }
                        if (!file.getParentFile().isDirectory()) {
                            file.mkdirs();
                        }
                        fs2 = new FileOutputStream(file);
                    } else {
                        fs2 = CServices.saveFile(MMFRuntime.inst, new File(filename));
                    }
                    if (fs2 == null) {
                        throw new IOException();
                    }
                    OutputStreamWriter ow = new OutputStreamWriter(fs2, (this.flags & 8) != 0 ? "UTF-8" : CFile.charset);
                    BufferedWriter iniWriter2 = new BufferedWriter(ow, 8192);
                    iniWriter2.write(IOUtils.LINE_SEPARATOR_WINDOWS);
                    bRet = true;
                    fs = fs2;
                    iniWriter = iniWriter2;
                } else {
                    synchronized (this.iniLock) {
                        try {
                            this.saving = true;
                            iterator = this.IniGroups.keySet().iterator();
                            if (!iterator.hasNext()) {
                                this.saving = false;
                                if (0 != 0) {
                                    closeWriter(null);
                                }
                                return false;
                            }
                            if (CServices.allowWriteFileMode(tempname)) {
                                file = new File(tempname);
                                if (file.exists()) {
                                    file.delete();
                                }
                                if (!file.getParentFile().isDirectory()) {
                                    file.mkdirs();
                                }
                                fs3 = new FileOutputStream(file);
                            } else {
                                fs3 = CServices.saveFile(MMFRuntime.inst, new File(filename));
                            }
                            try {
                                if (fs3 == null) {
                                    throw new IOException();
                                }
                                try {
                                    OutputStreamWriter ow2 = new OutputStreamWriter(fs3, (this.flags & 8) != 0 ? "UTF-8" : CFile.charset);
                                    OutputStream fs4 = fs3;
                                    iniWriter = new BufferedWriter(ow2, 8192);
                                    boolean rnFlag = false;
                                    while (iterator.hasNext()) {
                                        try {
                                            String Name = iterator.next();
                                            INIgroups inigroup = this.IniGroups.get(Name);
                                            if (inigroup != null) {
                                                String Temp = inigroup.toString();
                                                if (Temp == null || inigroup.getItems().isEmpty()) {
                                                    rnFlag = false;
                                                } else {
                                                    if (rnFlag) {
                                                        iniWriter.write(IOUtils.LINE_SEPARATOR_WINDOWS);
                                                    }
                                                    iniWriter.write(Temp);
                                                    rnFlag = true;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                    }
                                    try {
                                        bRet = true;
                                        fs = fs4;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    }
                }
                closeWriter(iniWriter);
                bRet2 = bRet;
            } catch (IOException e) {
                Log.Log("Writer error: IO exception");
                if (0 != 0) {
                    closeWriter(null);
                }
                fs = null;
            }
            if (file != null) {
                try {
                    if (file.exists()) {
                        File fileINI = new File(filename);
                        if (CServices.allowWriteFileMode(tempname)) {
                            try {
                                if (fileINI.exists()) {
                                    fileINI.delete();
                                }
                                file.renameTo(fileINI);
                                this.modified = false;
                                internalPath = MMFRuntime.inst.getFilesDir().getAbsolutePath();
                                filePath = fileINI.getAbsolutePath();
                                if (!filePath.startsWith(internalPath)) {
                                    try {
                                        try {
                                            MediaScannerConnection.scanFile(MMFRuntime.inst, new String[]{fileINI.toString()}, null, null);
                                        } catch (Exception e2) {
                                            Log.Log("Replace INI tmp error: other exception");
                                        }
                                    } catch (Exception e3) {
                                    }
                                }
                            } catch (Exception e4) {
                                Log.Log("Replace INI tmp error: other exception");
                                this.saving = false;
                                return bRet2;
                            }
                        } else {
                            this.modified = false;
                            internalPath = MMFRuntime.inst.getFilesDir().getAbsolutePath();
                            filePath = fileINI.getAbsolutePath();
                            if (!filePath.startsWith(internalPath)) {
                                MediaScannerConnection.scanFile(MMFRuntime.inst, new String[]{fileINI.toString()}, null, null);
                            }
                        }
                    }
                } catch (Exception e5) {
                }
            }
            this.saving = false;
            return bRet2;
        } catch (Throwable th6) {
            if (0 != 0) {
                closeWriter(null);
            }
            throw th6;
        }
    }

    private void loadFromPermission() {
        if (this.currentFile.isEmpty()) {
            return;
        }
        String checkname = makeFile(this.currentFile);
        if (!this.enabled_perms && checkname != null && !checkname.contains(MMFRuntime.packageName)) {
            if (Build.VERSION.SDK_INT < 33 && !MMFRuntime.inst.hasPermissionGranted("android.permission.READ_EXTERNAL_STORAGE")) {
                MMFRuntime.inst.askForPermission(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, new PermissionsResultAction() { // from class: Services.INIFile.2
                    @Override // Runtime.PermissionsResultAction
                    public void onGranted() {
                        INIFile.this.enabled_perms = true;
                        INIFile.this.loadFile();
                    }

                    @Override // Runtime.PermissionsResultAction
                    public void onDenied(String permission) {
                        INIFile.this.enabled_perms = false;
                        Log.Log("Read storage non granted... ");
                    }
                });
                return;
            } else {
                loadFile();
                return;
            }
        }
        loadFile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadFile() {
        String group;
        String filename = this.currentFile;
        INIgroups inigroup = null;
        if (this.ho != null && !this.saving) {
            try {
                try {
                    IniFile file = openINIFile(filename);
                    if (file != null) {
                        UnicodeReader ur = new UnicodeReader(file.stream, (this.flags & 8) != 0 ? "UTF-8" : CFile.charset);
                        BufferedReader reader = new BufferedReader(ur, 8192);
                        if (!this.IniGroups.isEmpty()) {
                            this.IniGroups.clear();
                        }
                        for (String s = reader.readLine(); s != null; s = reader.readLine()) {
                            try {
                                if (!s.isEmpty() && s.charAt(0) != ';') {
                                    if (!s.trim().isEmpty() && s.trim().charAt(0) == '[' && s.trim().endsWith("]")) {
                                        inigroup = null;
                                        if (!s.contentEquals("[]")) {
                                            group = s.split("\\[")[1].split("]")[0];
                                        } else {
                                            group = "";
                                        }
                                        if (0 == 0) {
                                            inigroup = new INIgroups(group);
                                        }
                                        this.IniGroups.put(group, inigroup);
                                    } else {
                                        int eq = s.indexOf("=");
                                        if (eq != -1) {
                                            String Item = s.substring(0, eq);
                                            String value = s.substring(eq + 1);
                                            if (inigroup != null) {
                                                inigroup.setItem(Item, value);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                Log.Log(e.toString());
                                this.IniGroups.clear();
                            }
                        }
                        closeReader(reader);
                        file.close();
                    }
                } catch (Exception e2) {
                    Log.Log(e2.toString());
                    this.IniGroups.clear();
                }
            } finally {
                this.modified = false;
            }
        }
    }

    private void closeReader(Reader reader) {
        if (reader == null) {
            return;
        }
        try {
            reader.close();
        } catch (IOException e) {
            Log.Log("Error closing INI when reading...");
        }
    }

    private void closeWriter(Writer writer) {
        if (writer == null) {
            return;
        }
        try {
            writer.close();
        } catch (IOException e) {
            Log.Log("Error closing INI when writing...");
        }
    }

    private String makeFile(String cFile) {
        String filename = null;
        this.iniType = "external";
        if (cFile.isEmpty()) {
            return null;
        }
        if (!cFile.contains("/")) {
            if (!cFile.contains("\\")) {
                filename = MMFRuntime.inst.getFilesDir().toString() + "/" + this.currentFile;
            } else if (cFile.contains("\\") || (this.flags & 4) != 0) {
                String fullpath = cFile.replace(IOUtils.DIR_SEPARATOR_WINDOWS, IOUtils.DIR_SEPARATOR_UNIX);
                int lastSlash = fullpath.lastIndexOf(47);
                if (lastSlash != -1) {
                    filename = fullpath.substring(lastSlash + 1, fullpath.length() - 1);
                }
                filename = MMFRuntime.inst.getFilesDir().toString() + "/" + filename;
            }
            this.iniType = "internal";
            return filename;
        }
        return cFile;
    }

    private boolean checkFile(String filename) {
        File file = null;
        boolean bRet = true;
        if (URLUtil.isHttpUrl(filename) || URLUtil.isHttpsUrl(filename)) {
            return true;
        }
        try {
            file = new File(filename);
            if (!file.exists() || !file.isFile()) {
                bRet = false;
            }
        } catch (Exception e) {
            bRet = false;
            if (file != null) {
            }
            return bRet;
        } catch (Throwable th) {
            if (file != null) {
            }
            throw th;
        }
        return bRet;
    }

    public void clear() {
        this.IniGroups.clear();
    }

    public class IniFile {
        public HttpURLConnection connection;
        public InputStream stream;

        public IniFile() {
        }

        public void close() {
            if (this.stream != null) {
                try {
                    this.stream.close();
                } catch (IOException e) {
                }
                this.stream = null;
            }
            if (this.connection != null) {
                this.connection.disconnect();
                this.connection = null;
            }
        }

        protected void finalize() {
            close();
        }
    }

    public IniFile openINIFile(String filename) {
        IniFile file = new IniFile();
        if (filename != null && !filename.isEmpty()) {
            if (!checkFile(makeFile(filename))) {
                CEmbeddedFile embed = this.ho.hoAdRunHeader.rhApp.getEmbeddedFile(filename);
                if (embed != null) {
                    file.stream = embed.getInputStream();
                    return file;
                }
            } else {
                String path = makeFile(filename);
                if (URLUtil.isHttpUrl(path) || URLUtil.isHttpsUrl(path)) {
                    while (true) {
                        try {
                            URL url = new URL(path);
                            file.connection = (HttpURLConnection) url.openConnection();
                            file.connection.setInstanceFollowRedirects(false);
                            file.connection.setUseCaches(false);
                            if (file.connection.getResponseCode() != 200) {
                                throw new IOException();
                            }
                            file.stream = new BufferedInputStream(file.connection.getInputStream());
                            return file;
                        } catch (Exception e) {
                            if (e instanceof NetworkOnMainThreadException) {
                                StrictMode.ThreadPolicy fsPolicy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
                                StrictMode.setThreadPolicy(fsPolicy);
                            } else {
                                return null;
                            }
                        }
                    }
                } else {
                    try {
                        File l_file = new File(path);
                        file.connection = null;
                        if (CServices.canFusionRead(path)) {
                            if (l_file.exists()) {
                                file.stream = new FileInputStream(path);
                            } else {
                                Uri uri = CServices.getUriFromFile(MMFRuntime.inst, l_file);
                                if (uri == null) {
                                    uri = FileProvider.getUriForFile(MMFRuntime.inst, MMFRuntime.inst.getPackageName() + ".provider", l_file);
                                }
                                file.stream = MMFRuntime.resolver.openInputStream(uri);
                            }
                        } else {
                            Uri uri2 = CServices.getUriFromFile(MMFRuntime.inst, l_file);
                            if (uri2 == null) {
                                uri2 = FileProvider.getUriForFile(MMFRuntime.inst, MMFRuntime.packageName + ".provider", l_file);
                            }
                            file.stream = MMFRuntime.resolver.openInputStream(uri2);
                        }
                        return file;
                    } catch (Exception e2) {
                        Log.Log(e2.toString());
                    }
                }
            }
        }
        return null;
    }

    private class GroupInsensitiveMap extends LinkedHashMap<String, INIgroups> {
        private static final long serialVersionUID = 122398735;

        private GroupInsensitiveMap() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public INIgroups put(String key, INIgroups groups) {
            return (INIgroups) super.put(key.toLowerCase(), groups);
        }

        public INIgroups get(String key) {
            return (INIgroups) super.get((Object) key.toLowerCase());
        }

        public void remove(String key) {
            super.remove((Object) key.toLowerCase());
        }

        public boolean containsKey(String key) {
            return super.containsKey((Object) key.toLowerCase());
        }
    }
}
