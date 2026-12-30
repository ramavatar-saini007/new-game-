package Extensions;

import Actions.CActExtension;
import Application.CRunApp;
import Conditions.CCndExtension;
import Expressions.CValue;
import RunLoop.CCreateObjectInfo;
import Runtime.MMFRuntime;
import Runtime.PermissionsResultAction;
import Services.CBinaryFile;
import Services.CServices;
import Services.UnicodeReader;
import androidx.core.view.InputDeviceCompat;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.StringTokenizer;
import kotlin.UByte;

/* JADX INFO: loaded from: classes13.dex */
public class CRunparser extends CRunExtension {
    static final int ACT_ADDDELIM = 6;
    static final int ACT_APPENDFROMFILE = 4;
    static final int ACT_APPENDTOFILE = 3;
    static final int ACT_CASEINSENSITIVE = 18;
    static final int ACT_CASESENSITIVE = 19;
    static final int ACT_DELETEDELIM = 9;
    static final int ACT_DELETEDELIMINDEX = 8;
    static final int ACT_LOADFROMCSV = 13;
    static final int ACT_LOADFROMDYNAMICARRAY = 17;
    static final int ACT_LOADFROMFILE = 2;
    static final int ACT_LOADFROMINI = 23;
    static final int ACT_LOADFROMMMFARRAY = 15;
    static final int ACT_RESETDELIMS = 5;
    static final int ACT_SAVEASCSV = 12;
    static final int ACT_SAVEASDYNAMICARRAY = 16;
    static final int ACT_SAVEASINI = 22;
    static final int ACT_SAVEASMMFARRAY = 14;
    static final int ACT_SAVETOFILE = 1;
    static final int ACT_SEARCHLITERAL = 20;
    static final int ACT_SEARCHWILDCARDS = 21;
    static final int ACT_SETDEFDELIM = 11;
    static final int ACT_SETDEFDELIMINDEX = 10;
    static final int ACT_SETDELIM = 7;
    static final int ACT_SETSTRING = 0;
    public static final int CASE_INSENSITIVE = 0;
    static final int CND_ISURLSAFE = 0;
    static final int EXP_ASC = 17;
    static final int EXP_ASCLIST = 18;
    static final int EXP_CHR = 16;
    static final int EXP_GETDEFDELIM = 22;
    static final int EXP_GETDEFDELIMINDEX = 23;
    static final int EXP_GETDELIM = 20;
    static final int EXP_GETDELIMINDEX = 21;
    static final int EXP_GETLENGTH = 1;
    static final int EXP_GETMD5 = 41;
    static final int EXP_GETSTRING = 0;
    static final int EXP_INDEXOFFIRSTSUB = 7;
    static final int EXP_INDEXOFLASTSUB = 8;
    static final int EXP_INDEXOFSUB = 6;
    static final int EXP_INSERT = 11;
    static final int EXP_LEFT = 2;
    static final int EXP_LISTAPPEND = 27;
    static final int EXP_LISTCHANGEDELIMS = 38;
    static final int EXP_LISTCONTAINS = 33;
    static final int EXP_LISTCOUNT = 24;
    static final int EXP_LISTDELETEAT = 34;
    static final int EXP_LISTFIND = 32;
    static final int EXP_LISTFIRST = 30;
    static final int EXP_LISTGETAT = 29;
    static final int EXP_LISTINSERTAT = 26;
    static final int EXP_LISTLAST = 31;
    static final int EXP_LISTPREPEND = 28;
    static final int EXP_LISTSETAT = 25;
    static final int EXP_LISTSORTASC = 36;
    static final int EXP_LISTSORTDESC = 37;
    static final int EXP_LISTSWAP = 35;
    static final int EXP_LOWERCASE = 14;
    static final int EXP_MIDDLE = 4;
    static final int EXP_NUMBEROFDELIMS = 19;
    static final int EXP_NUMBEROFSUBS = 5;
    static final int EXP_REMOVE = 9;
    static final int EXP_REPLACE = 10;
    static final int EXP_REVERSE = 12;
    static final int EXP_RIGHT = 3;
    static final int EXP_SETSTRING = 39;
    static final int EXP_SETVALUE = 40;
    static final int EXP_UPPERCASE = 13;
    static final int EXP_URLENCODE = 15;
    public static final int SEARCH_LITERAL = 0;
    boolean caseSensitive;
    String defaultDelim;
    private boolean enabled_perms;
    boolean wildcards;
    String source = "";
    String sourceToWork = "";
    ArrayList<String> delims = new ArrayList<>();
    ArrayList<CRunparserElement> tokensE = new ArrayList<>();
    private CValue expRet = new CValue(0);

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return 1;
    }

    private String fixString(String input) {
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) < '\n') {
                return input.substring(0, i);
            }
        }
        return input;
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        file.setUnicode(false);
        file.skipBytes(4);
        this.source = fixString(file.readString(InputDeviceCompat.SOURCE_GAMEPAD));
        short nComparison = file.readShort();
        if (nComparison == 0) {
            this.caseSensitive = false;
            this.sourceToWork = this.source.toLowerCase();
        } else {
            this.caseSensitive = true;
            this.sourceToWork = this.source;
        }
        short nSearchMode = file.readShort();
        if (nSearchMode == 0) {
            this.wildcards = false;
        } else {
            this.wildcards = true;
        }
        this.delims.clear();
        this.defaultDelim = "";
        this.enabled_perms = false;
        this.enabled_perms = MMFRuntime.inst.hasAllPermissionsGranted(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"});
        return true;
    }

    public void redoTokens() {
        this.tokensE.clear();
        String sourceToTest = this.sourceToWork;
        String sourceToIndex = this.source;
        if (!sourceToTest.equals("")) {
            int lastTokenLocation = 0;
            boolean work = true;
            while (work) {
                ArrayList<CRunparserElement> aTokenE = new ArrayList<>();
                ArrayList<String> aDelim = new ArrayList<>();
                for (int j = 0; j < this.delims.size(); j++) {
                    String delim = this.delims.get(j);
                    int index = getSubstringIndex(sourceToTest, delim, 0);
                    if (index != -1) {
                        aTokenE.add(new CRunparserElement(sourceToIndex.substring(0, index), lastTokenLocation));
                        aDelim.add(delim);
                    }
                }
                int smallestC = Integer.MAX_VALUE;
                int smallest = -1;
                for (int j2 = 0; j2 < aTokenE.size(); j2++) {
                    if (aTokenE.get(j2).text.length() < smallestC) {
                        smallestC = aTokenE.get(j2).text.length();
                        smallest = j2;
                    }
                }
                if (smallest != -1 && sourceToIndex.length() > 0) {
                    this.tokensE.add(aTokenE.get(smallest));
                    sourceToTest = sourceToTest.substring(aTokenE.get(smallest).text.length() + aDelim.get(smallest).length());
                    sourceToIndex = sourceToIndex.substring(aTokenE.get(smallest).text.length() + aDelim.get(smallest).length());
                    lastTokenLocation += aTokenE.get(smallest).text.length() + aDelim.get(smallest).length();
                } else {
                    this.tokensE.add(new CRunparserElement(sourceToIndex, lastTokenLocation));
                    work = false;
                }
            }
            int i = 0;
            while (i < this.tokensE.size()) {
                CRunparserElement e = this.tokensE.get(i);
                if (e.text.equals("")) {
                    this.tokensE.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public int getSubstringIndex(String source, String find, int occurance) {
        String find2;
        if (source == null || find == null || find.length() == 0) {
            return -1;
        }
        if (this.caseSensitive) {
            find2 = find;
        } else {
            find2 = find.toLowerCase();
        }
        if (this.wildcards) {
            StringTokenizer st = new StringTokenizer(find2, "*");
            int ct = st.countTokens();
            String[] asteriskless = new String[ct];
            for (int i = 0; i < ct; i++) {
                asteriskless[i] = st.nextToken();
            }
            int lastOccurance = -1;
            for (int occ = 0; occ <= occurance; occ++) {
                int[] asterisklessLocation = new int[ct];
                for (int asterisk = 0; asterisk < ct; asterisk++) {
                    int i2 = 0;
                    while (i2 < source.length()) {
                        String findThis = asteriskless[asterisk];
                        for (int j = 0; j < findThis.length(); j++) {
                            if (findThis.substring(j, j + 1).equals("?") && i2 + j < source.length()) {
                                findThis = findThis.substring(0, j) + source.substring(i2 + j, i2 + j + 1) + findThis.substring(j + 1);
                            }
                        }
                        if (asterisk == 0 || asterisklessLocation[asterisk - 1] == -1) {
                            asterisklessLocation[asterisk] = source.indexOf(findThis, lastOccurance + 1);
                        } else {
                            asterisklessLocation[asterisk] = source.indexOf(findThis, asterisklessLocation[asterisk - 1]);
                        }
                        if (asterisklessLocation[asterisk] != -1) {
                            i2 = source.length();
                        }
                        i2++;
                    }
                }
                int last = -1;
                int i3 = 0;
                while (i3 < ct) {
                    if (asterisklessLocation[i3] > last) {
                        last = asterisklessLocation[i3];
                    } else {
                        lastOccurance = -1;
                        i3 = ct;
                    }
                    i3++;
                }
                if (occ == 0 || lastOccurance != -1) {
                    if (asterisklessLocation.length > 0) {
                        lastOccurance = asterisklessLocation[0];
                    } else {
                        lastOccurance = -1;
                    }
                }
            }
            return lastOccurance;
        }
        int lastIndex = -find2.length();
        for (int i4 = 0; i4 <= occurance; i4++) {
            lastIndex = source.indexOf(find2, find2.length() + lastIndex);
        }
        return lastIndex;
    }

    public boolean substringMatches(String source, String find) {
        String find2;
        if (this.caseSensitive) {
            find2 = find;
        } else {
            find2 = find.toLowerCase();
        }
        int i = 0;
        if (!this.wildcards) {
            return source.length() == find2.length() && source.indexOf(find2, 0) == 0;
        }
        StringTokenizer st = new StringTokenizer(find2, "*");
        int ct = st.countTokens();
        String[] asteriskless = new String[ct];
        for (int i2 = 0; i2 < ct; i2++) {
            asteriskless[i2] = st.nextToken();
        }
        int[] asterisklessLocation = new int[ct];
        int asterisk = 0;
        while (asterisk < ct) {
            int i3 = 0;
            while (i3 < source.length()) {
                String findThis = asteriskless[asterisk];
                int j = 0;
                while (j < findThis.length()) {
                    if (findThis.substring(j, j + 1).equals("?") && i3 + j < source.length()) {
                        findThis = findThis.substring(i, j) + source.substring(i3 + j, i3 + j + 1) + findThis.substring(j + 1);
                    }
                    j++;
                    i = 0;
                }
                if (asterisk == 0 || asterisklessLocation[asterisk - 1] == -1) {
                    asterisklessLocation[asterisk] = source.indexOf(findThis);
                } else {
                    asterisklessLocation[asterisk] = source.indexOf(findThis, asterisklessLocation[asterisk - 1]);
                }
                if (asterisklessLocation[asterisk] != -1) {
                    i3 = source.length();
                }
                i3++;
                i = 0;
            }
            asterisk++;
            i = 0;
        }
        int last = -1;
        boolean ok = true;
        int i4 = 0;
        while (i4 < ct) {
            if (asterisklessLocation[i4] > last) {
                last = asterisklessLocation[i4];
            } else {
                i4 = ct;
                ok = false;
            }
            i4++;
        }
        if (ok && find2.length() > 0 && asterisklessLocation.length > 0 && getSubstringIndex(source, find2, 1) == -1) {
            if (find2.substring(0, 1).equals("*")) {
                if (find2.substring(find2.length() - 1).equals("*") || asterisklessLocation[ct - 1] + asteriskless[ct - 1].length() == source.length()) {
                    return true;
                }
            } else if (asterisklessLocation[0] == 0 && (find2.substring(find2.length() - 1).equals("*") || asterisklessLocation[ct - 1] + asteriskless[ct - 1].length() == source.length())) {
                return true;
            }
        }
        return false;
    }

    @Override // Extensions.CRunExtension
    public void destroyRunObject(boolean bFast) {
    }

    @Override // Extensions.CRunExtension
    public int handleRunObject() {
        return 2;
    }

    @Override // Extensions.CRunExtension
    public void pauseRunObject() {
    }

    @Override // Extensions.CRunExtension
    public void continueRunObject() {
    }

    @Override // Extensions.CRunExtension
    public boolean condition(int num, CCndExtension cnd) {
        if (num != 0) {
            return false;
        }
        int index = 0;
        while (index < this.source.length()) {
            if (!Character.isLetterOrDigit(this.source.charAt(index)) && this.source.charAt(index) != '+') {
                if (this.source.charAt(index) != '%' || this.source.length() <= index + 2 || !Character.isLetterOrDigit(this.source.charAt(index + 1)) || !Character.isLetterOrDigit(this.source.charAt(index + 2))) {
                    return false;
                }
                index += 2;
            }
            index++;
        }
        return true;
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
        switch (num) {
            case 0:
                this.source = act.getParamExpString(this.rh, 0);
                if (!this.caseSensitive) {
                    this.sourceToWork = this.source.toLowerCase();
                } else {
                    this.sourceToWork = this.source;
                }
                redoTokens();
                break;
            case 1:
                SP_saveToFile(act);
                break;
            case 2:
                SP_loadFromFile(act);
                break;
            case 3:
                SP_appendToFile(act);
                break;
            case 4:
                SP_appendFromFile(act);
                break;
            case 5:
                this.delims.clear();
                break;
            case 6:
                SP_addDelim(act.getParamExpString(this.rh, 0));
                break;
            case 7:
                SP_setDelim(act.getParamExpString(this.rh, 0), act.getParamExpression(this.rh, 1));
                break;
            case 8:
                SP_deleteDelimIndex(act.getParamExpression(this.rh, 0));
                break;
            case 9:
                SP_deleteDelim(act.getParamExpString(this.rh, 0));
                break;
            case 10:
                SP_setDefDelimIndex(act.getParamExpression(this.rh, 0));
                break;
            case 11:
                SP_setDefDelim(act.getParamExpString(this.rh, 0));
                break;
            case 18:
                this.caseSensitive = false;
                this.sourceToWork = this.source.toLowerCase();
                redoTokens();
                break;
            case 19:
                this.caseSensitive = true;
                this.sourceToWork = this.source;
                redoTokens();
                break;
            case 20:
                this.wildcards = false;
                redoTokens();
                break;
            case 21:
                this.wildcards = true;
                redoTokens();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveParserToFile(String filename, boolean append) {
        try {
            FileOutputStream file = new FileOutputStream(filename, append);
            file.write(this.source.getBytes(MMFRuntime.inst.charSet));
            file.flush();
            file.close();
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadParserFromFile(String filename, boolean append) {
        try {
            CRunApp.HFile file = this.ho.openHFile(filename);
            if (file != null) {
                UnicodeReader ur = new UnicodeReader(file.stream, MMFRuntime.inst.charSet);
                BufferedReader reader = new BufferedReader(ur);
                try {
                    StringBuilder sb = new StringBuilder();
                    for (String line = reader.readLine(); line != null; line = reader.readLine()) {
                        sb.append(line);
                    }
                    if (append) {
                        this.source += sb.toString();
                    } else {
                        this.source = sb.toString();
                    }
                    if (!this.caseSensitive) {
                        this.sourceToWork = this.source.toLowerCase();
                    } else {
                        this.sourceToWork = this.source;
                    }
                    redoTokens();
                    reader.close();
                    file.close();
                } catch (Throwable th) {
                    reader.close();
                    throw th;
                }
            }
        } catch (Exception e) {
        }
    }

    private void SP_saveToFile(CActExtension act) {
        final String filename = act.getParamExpString(this.rh, 0);
        if (filename.length() == 0) {
            return;
        }
        if (CServices.allowWriteFileMode(filename)) {
            saveParserToFile(filename, false);
        } else {
            MMFRuntime.inst.askForPermission(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, new PermissionsResultAction() { // from class: Extensions.CRunparser.1
                @Override // Runtime.PermissionsResultAction
                public void onGranted() {
                    CRunparser.this.saveParserToFile(filename, false);
                }

                @Override // Runtime.PermissionsResultAction
                public void onDenied(String permission) {
                }
            });
        }
    }

    private void SP_loadFromFile(CActExtension act) {
        final String filename = act.getParamExpString(this.rh, 0);
        if (filename.length() == 0) {
            return;
        }
        if (CServices.canFusionRead(filename)) {
            loadParserFromFile(filename, false);
        } else {
            MMFRuntime.inst.askForPermission(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, new PermissionsResultAction() { // from class: Extensions.CRunparser.2
                @Override // Runtime.PermissionsResultAction
                public void onGranted() {
                    CRunparser.this.loadParserFromFile(filename, false);
                }

                @Override // Runtime.PermissionsResultAction
                public void onDenied(String permission) {
                }
            });
        }
    }

    private void SP_appendToFile(CActExtension act) {
        final String filename = act.getParamExpString(this.rh, 0);
        if (filename.length() == 0) {
            return;
        }
        if (CServices.allowWriteFileMode(filename)) {
            saveParserToFile(filename, true);
        } else {
            MMFRuntime.inst.askForPermission(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, new PermissionsResultAction() { // from class: Extensions.CRunparser.3
                @Override // Runtime.PermissionsResultAction
                public void onGranted() {
                    CRunparser.this.saveParserToFile(filename, true);
                }

                @Override // Runtime.PermissionsResultAction
                public void onDenied(String permission) {
                }
            });
        }
    }

    private void SP_appendFromFile(CActExtension act) {
        final String filename = act.getParamExpString(this.rh, 0);
        boolean local_perms = this.enabled_perms;
        if (filename.contains(MMFRuntime.inst.getFilesDir().toString())) {
            local_perms = true;
        }
        if (filename.length() == 0) {
            return;
        }
        if (local_perms) {
            loadParserFromFile(filename, true);
        } else {
            MMFRuntime.inst.askForPermission(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, new PermissionsResultAction() { // from class: Extensions.CRunparser.4
                @Override // Runtime.PermissionsResultAction
                public void onGranted() {
                    CRunparser.this.loadParserFromFile(filename, true);
                }

                @Override // Runtime.PermissionsResultAction
                public void onDenied(String permission) {
                }
            });
        }
    }

    private void SP_addDelim(String delim) {
        if (!delim.equals("")) {
            boolean exists = false;
            for (int i = 0; i < this.delims.size(); i++) {
                String thisDelim = this.delims.get(i);
                if (getSubstringIndex(thisDelim, delim, 0) >= 0) {
                    exists = true;
                }
            }
            if (!exists) {
                this.delims.add(delim);
                redoTokens();
                this.defaultDelim = delim;
            }
        }
    }

    private void SP_setDelim(String delim, int index) {
        if (this.delims.size() > 0 && index >= 0 && this.delims.size() < index) {
            this.delims.remove(index);
        }
        this.delims.add(delim);
        this.defaultDelim = delim;
        redoTokens();
    }

    private void SP_deleteDelimIndex(int index) {
        if (this.delims.size() > 0 && index >= 0 && this.delims.size() < index) {
            this.delims.remove(index);
            if (index < this.delims.size()) {
                this.defaultDelim = this.delims.get(index);
            } else {
                this.defaultDelim = null;
            }
            redoTokens();
        }
    }

    private void SP_deleteDelim(String delim) {
        for (int i = 0; i < this.delims.size(); i++) {
            if (this.delims.get(i).equals(delim)) {
                this.delims.remove(i);
                if (i < this.delims.size()) {
                    this.defaultDelim = this.delims.get(i);
                } else {
                    this.defaultDelim = null;
                }
                redoTokens();
                return;
            }
        }
    }

    private void SP_setDefDelimIndex(int index) {
        if (this.delims.size() > 0 && index >= 0 && index < this.delims.size()) {
            this.defaultDelim = this.delims.get(index);
        }
    }

    private void SP_setDefDelim(String delim) {
        for (int i = 0; i < this.delims.size(); i++) {
            if (this.delims.get(i).equals(delim)) {
                this.defaultDelim = this.delims.get(i);
                return;
            }
        }
        this.delims.add(delim);
        this.defaultDelim = delim;
        redoTokens();
    }

    @Override // Extensions.CRunExtension
    public CValue expression(int num) {
        String str = "";
        switch (num) {
            case 0:
                this.expRet.forceString(this.source);
                return this.expRet;
            case 1:
                this.expRet.forceInt(this.source.length());
                return this.expRet;
            case 2:
                return SP_left(this.ho.getExpParam().getInt());
            case 3:
                return SP_right(this.ho.getExpParam().getInt());
            case 4:
                return SP_middle(this.ho.getExpParam().getInt(), this.ho.getExpParam().getInt());
            case 5:
                return SP_numberOfSubs(this.ho.getExpParam().getString());
            case 6:
                return SP_indexOfSub(this.ho.getExpParam().getString(), this.ho.getExpParam().getInt());
            case 7:
                return SP_indexOfFirstSub(this.ho.getExpParam().getString());
            case 8:
                return SP_indexOfLastSub(this.ho.getExpParam().getString());
            case 9:
                return SP_remove(this.ho.getExpParam().getString());
            case 10:
                return SP_replace(this.ho.getExpParam().getString(), this.ho.getExpParam().getString());
            case 11:
                return SP_insert(this.ho.getExpParam().getString(), this.ho.getExpParam().getInt());
            case 12:
                return SP_reverse();
            case 13:
                this.expRet.forceString(this.source.toUpperCase());
                return this.expRet;
            case 14:
                this.expRet.forceString(this.source.toLowerCase());
                return this.expRet;
            case 15:
                return SP_urlEncode();
            case 16:
                return SP_chr(this.ho.getExpParam().getInt());
            case 17:
                return SP_asc(this.ho.getExpParam().getString());
            case 18:
                return SP_ascList(this.ho.getExpParam().getString());
            case 19:
                this.expRet.forceInt(this.delims.size());
                return this.expRet;
            case 20:
                return SP_getDelim(this.ho.getExpParam().getInt());
            case 21:
                return SP_getDelimIndex(this.ho.getExpParam().getString());
            case 22:
                return SP_getDefDelim();
            case 23:
                return SP_getDefDelimIndex();
            case 24:
                this.expRet.forceInt(this.tokensE.size());
                return this.expRet;
            case 25:
                return SP_listSetAt(this.ho.getExpParam().getString(), this.ho.getExpParam().getInt());
            case 26:
                return SP_listInsertAt(this.ho.getExpParam().getString(), this.ho.getExpParam().getInt());
            case 27:
                CValue cValue = this.expRet;
                StringBuilder sbAppend = new StringBuilder().append(this.source);
                if (this.delims.size() > 0 && this.source.length() > 0) {
                    str = this.delims.get(0);
                }
                cValue.forceString(sbAppend.append(str).append(this.ho.getExpParam().getString()).toString());
                return this.expRet;
            case 28:
                CValue cValue2 = this.expRet;
                StringBuilder sbAppend2 = new StringBuilder().append(this.ho.getExpParam().getString());
                if (this.delims.size() > 0 && this.source.length() > 0) {
                    str = this.delims.get(0);
                }
                cValue2.forceString(sbAppend2.append(str).append(this.source).toString());
                return this.expRet;
            case 29:
                return SP_listGetAt(this.ho.getExpParam().getInt());
            case 30:
                return SP_listFirst();
            case 31:
                return SP_listLast();
            case 32:
                return SP_listFind(this.ho.getExpParam().getString(), this.ho.getExpParam().getInt());
            case 33:
                return SP_listContains(this.ho.getExpParam().getString(), this.ho.getExpParam().getInt());
            case 34:
                return SP_listDeleteAt(this.ho.getExpParam().getInt());
            case 35:
                return SP_listSwap(this.ho.getExpParam().getInt(), this.ho.getExpParam().getInt());
            case 36:
                return SP_listSortAsc();
            case 37:
                return SP_listSortDesc();
            case 38:
                return SP_listChangeDelims(this.ho.getExpParam().getString());
            case 39:
                return SP_setStringEXP(this.ho.getExpParam().getString());
            case 40:
                return SP_setValueEXP(this.ho.getExpParam().getString());
            case 41:
                return SP_getMD5();
            default:
                this.expRet.forceInt(0);
                return this.expRet;
        }
    }

    private CValue SP_left(int i) {
        this.expRet.forceString("");
        if (i >= 0 && i <= this.source.length()) {
            this.expRet.forceString(this.source.substring(0, i));
        }
        return this.expRet;
    }

    private CValue SP_right(int i) {
        this.expRet.forceString("");
        if (i >= 0 && i <= this.source.length()) {
            this.expRet.forceString(this.source.substring(this.source.length() - i));
        }
        return this.expRet;
    }

    private CValue SP_middle(int i, int length) {
        this.expRet.forceString("");
        int length2 = Math.max(0, length);
        if (i >= 0 && i + length2 <= this.source.length()) {
            this.expRet.forceString(this.source.substring(i, i + length2));
        }
        return this.expRet;
    }

    private CValue SP_numberOfSubs(String sub) {
        int count = 0;
        String sourceToTest = this.source;
        if (!this.caseSensitive) {
            sourceToTest = sourceToTest.toLowerCase();
        }
        while (getSubstringIndex(sourceToTest, sub, count) != -1) {
            count++;
        }
        this.expRet.forceInt(count);
        return this.expRet;
    }

    private CValue SP_indexOfSub(String sub, int occurance) {
        int occurance2 = Math.max(1, occurance);
        String sourceToTest = this.source;
        if (!this.caseSensitive) {
            sourceToTest = sourceToTest.toLowerCase();
        }
        this.expRet.forceInt(getSubstringIndex(sourceToTest, sub, occurance2 - 1));
        return this.expRet;
    }

    private CValue SP_indexOfFirstSub(String sub) {
        String sourceToTest = this.source;
        if (!this.caseSensitive) {
            sourceToTest = sourceToTest.toLowerCase();
        }
        this.expRet.forceInt(getSubstringIndex(sourceToTest, sub, 0));
        return this.expRet;
    }

    private CValue SP_indexOfLastSub(String sub) {
        int n = Math.max(1, SP_numberOfSubs(sub).getInt());
        String sourceToTest = this.source;
        if (!this.caseSensitive) {
            sourceToTest = sourceToTest.toLowerCase();
        }
        this.expRet.forceInt(getSubstringIndex(sourceToTest, sub, n - 1));
        return this.expRet;
    }

    private CValue SP_remove(String sub) {
        int count = 0;
        ArrayList<Integer> parts = new ArrayList<>();
        String sourceToTest = this.source;
        if (!this.caseSensitive) {
            sourceToTest = sourceToTest.toLowerCase();
        }
        int index = getSubstringIndex(sourceToTest, sub, 0);
        while (index != -1) {
            parts.add(Integer.valueOf(index));
            count++;
            index = getSubstringIndex(sourceToTest, sub, count);
        }
        if (parts.size() == 0) {
            this.expRet.forceString(this.source);
            return this.expRet;
        }
        int last = 0;
        String r = "";
        for (int i = 0; i < parts.size(); i++) {
            r = r + this.source.substring(last, parts.get(i).intValue());
            last = parts.get(i).intValue() + sub.length();
            if (i == parts.size() - 1) {
                r = r + this.source.substring(last);
            }
        }
        this.expRet.forceString(r);
        return this.expRet;
    }

    private CValue SP_replace(String old, String newString) {
        int count = 0;
        ArrayList<Integer> parts = new ArrayList<>();
        String sourceToTest = this.source;
        if (!this.caseSensitive) {
            sourceToTest = sourceToTest.toLowerCase();
        }
        int index = getSubstringIndex(sourceToTest, old, 0);
        while (index != -1) {
            parts.add(Integer.valueOf(index));
            count++;
            index = getSubstringIndex(sourceToTest, old, count);
        }
        if (parts.size() == 0) {
            this.expRet.forceString(this.source);
            return this.expRet;
        }
        int last = 0;
        String r = "";
        for (int i = 0; i < parts.size(); i++) {
            r = r + this.source.substring(last, parts.get(i).intValue()) + newString;
            last = parts.get(i).intValue() + old.length();
            if (i == parts.size() - 1) {
                r = r + this.source.substring(last);
            }
        }
        this.expRet.forceString(r);
        return this.expRet;
    }

    private CValue SP_insert(String insert, int index) {
        this.expRet.forceString("");
        if (index >= 1 && index <= this.source.length()) {
            this.expRet.forceString(this.source.substring(0, index - 1) + insert + this.source.substring(index - 1));
        }
        return this.expRet;
    }

    private CValue SP_reverse() {
        String r = "";
        for (int i = this.source.length() - 1; i >= 0; i--) {
            r = r + this.source.substring(i, i + 1);
        }
        this.expRet.forceString(r);
        return this.expRet;
    }

    private CValue SP_urlEncode() {
        String r = "";
        int i = 0;
        while (i < this.source.length()) {
            if (Character.isLetterOrDigit(this.source.charAt(i))) {
                r = r + this.source.substring(i, i + 1);
            } else if (Character.isSpaceChar(this.source.codePointAt(i))) {
                r = r + "+";
            } else if (this.source.codePointAt(i) == 13) {
                r = r + "+";
                i++;
            } else {
                r = ((r + "%") + Integer.toHexString(this.source.charAt(i) >> 4)) + Integer.toHexString(this.source.charAt(i) % 16);
            }
            i++;
        }
        this.expRet.forceString(r);
        return this.expRet;
    }

    private CValue SP_chr(int value) {
        this.expRet.forceString("");
        try {
            String r = new String(new char[]{(char) value});
            this.expRet.forceString(r);
        } catch (Exception e) {
        }
        return this.expRet;
    }

    private CValue SP_asc(String value) {
        this.expRet.forceInt(0);
        if (value.length() > 0) {
            try {
                int r = value.charAt(0);
                this.expRet.forceInt(r);
                return this.expRet;
            } catch (Exception e) {
            }
        }
        return this.expRet;
    }

    private CValue SP_ascList(String delim) {
        String r = "";
        this.expRet.forceString("");
        for (int i = 0; i < this.source.length(); i++) {
            try {
                String r2 = r + Integer.valueOf(this.source.charAt(i)).toString();
                String r3 = this.source;
                if (i >= r3.length() - 1) {
                    r = r2;
                } else {
                    r = r2 + delim;
                }
            } catch (Exception e) {
            }
        }
        this.expRet.forceString(r);
        return this.expRet;
    }

    private CValue SP_getDelim(int i) {
        this.expRet.forceString("");
        if (i >= 0 && i < this.delims.size()) {
            this.expRet.forceString(this.delims.get(i));
        }
        return this.expRet;
    }

    private CValue SP_getDelimIndex(String delim) {
        this.expRet.forceInt(-1);
        for (int i = 0; i < this.delims.size(); i++) {
            String thisDelim = this.delims.get(i);
            if (getSubstringIndex(thisDelim, delim, 0) >= 0) {
                this.expRet.forceInt(i);
            }
        }
        return this.expRet;
    }

    private CValue SP_getDefDelim() {
        this.expRet.forceString("");
        if (this.defaultDelim != null) {
            this.expRet.forceString(this.defaultDelim);
        }
        return this.expRet;
    }

    private CValue SP_getDefDelimIndex() {
        this.expRet.forceInt(-1);
        if (this.defaultDelim != null) {
            for (int i = 0; i < this.delims.size(); i++) {
                String thisDelim = this.delims.get(i);
                if (getSubstringIndex(thisDelim, this.defaultDelim, 0) >= 0) {
                    this.expRet.forceInt(i);
                }
            }
        }
        return this.expRet;
    }

    private CValue SP_listSetAt(String replace, int index) {
        CRunparserElement e;
        this.expRet.forceString("");
        if (index >= 1 && index <= this.tokensE.size() && (e = this.tokensE.get(index - 1)) != null) {
            String r = this.source.substring(0, e.index) + replace + this.source.substring(e.endIndex);
            this.expRet.forceString(r);
        }
        return this.expRet;
    }

    private CValue SP_listInsertAt(String insert, int index) {
        CRunparserElement e;
        this.expRet.forceString("");
        if (index >= 1 && index <= this.tokensE.size() && (e = this.tokensE.get(index - 1)) != null) {
            String r = this.source.substring(0, e.index) + insert + this.source.substring(e.index);
            this.expRet.forceString(r);
        }
        return this.expRet;
    }

    private CValue SP_listGetAt(int index) {
        CRunparserElement e;
        this.expRet.forceString("");
        if (index >= 1 && index <= this.tokensE.size() && (e = this.tokensE.get(index - 1)) != null) {
            this.expRet.forceString(e.text);
        }
        return this.expRet;
    }

    private CValue SP_listFirst() {
        CRunparserElement e;
        this.expRet.forceString("");
        if (this.tokensE.size() > 0 && (e = this.tokensE.get(0)) != null) {
            this.expRet.forceString(e.text);
        }
        return this.expRet;
    }

    private CValue SP_listLast() {
        CRunparserElement e;
        this.expRet.forceString("");
        if (this.tokensE.size() > 0 && (e = this.tokensE.get(this.tokensE.size() - 1)) != null) {
            this.expRet.forceString(e.text);
        }
        return this.expRet;
    }

    private CValue SP_listFind(String find, int occurance) {
        this.expRet.forceInt(0);
        if (occurance > 0 && find.length() > 0) {
            int occuranceCount = 0;
            for (int i = 0; i < this.tokensE.size(); i++) {
                CRunparserElement e = this.tokensE.get(i);
                if (e == null) {
                    return this.expRet;
                }
                String toLookup = e.text;
                if (!this.caseSensitive) {
                    toLookup = toLookup.toLowerCase();
                }
                if (substringMatches(toLookup, find) && (occuranceCount = occuranceCount + 1) == occurance) {
                    this.expRet.forceInt(i + 1);
                    break;
                }
            }
        }
        return this.expRet;
    }

    private CValue SP_listContains(String find, int occurance) {
        this.expRet.forceInt(0);
        if (occurance > 0 && find.length() > 0) {
            int occuranceCount = 0;
            for (int i = 0; i < this.tokensE.size(); i++) {
                CRunparserElement e = this.tokensE.get(i);
                if (e != null) {
                    String toLookup = e.text;
                    if (!this.caseSensitive) {
                        toLookup = toLookup.toLowerCase();
                    }
                    if (getSubstringIndex(toLookup, find, 0) != -1 && (occuranceCount = occuranceCount + 1) == occurance) {
                        this.expRet.forceInt(i + 1);
                        break;
                    }
                }
            }
        }
        return this.expRet;
    }

    private CValue SP_listDeleteAt(int index) {
        this.expRet.forceString("");
        if (index >= 1 && index <= this.tokensE.size()) {
            CRunparserElement e = this.tokensE.get(index - 1);
            if (e != null) {
                String r = this.source.substring(0, e.index) + this.source.substring(e.endIndex);
                this.expRet.forceString(r);
            }
            return this.expRet;
        }
        this.expRet.forceString(this.source);
        return this.expRet;
    }

    private CValue SP_listSwap(int i1, int i2) {
        String r;
        this.expRet.forceString("");
        if (i1 >= 1 && i2 >= 1 && i1 <= this.tokensE.size() && i2 <= this.tokensE.size()) {
            if (i1 == i2) {
                this.expRet.forceString(this.source);
                return this.expRet;
            }
            CRunparserElement e1 = this.tokensE.get(i1 - 1);
            CRunparserElement e2 = this.tokensE.get(i2 - 1);
            if (e1 == null || e2 == null) {
                this.expRet.forceString("");
                return this.expRet;
            }
            if (i1 > i2) {
                String r2 = "" + this.source.substring(0, e2.index);
                r = (((r2 + this.source.substring(e1.index, e1.endIndex)) + this.source.substring(e2.endIndex, e1.index)) + this.source.substring(e2.index, e2.endIndex)) + this.source.substring(e1.endIndex);
            } else {
                String r3 = "" + this.source.substring(0, e1.index);
                r = (((r3 + this.source.substring(e2.index, e2.endIndex)) + this.source.substring(e1.endIndex, e2.index)) + this.source.substring(e1.index, e1.endIndex)) + this.source.substring(e2.endIndex);
            }
            this.expRet.forceString(r);
        }
        return this.expRet;
    }

    private CValue SP_listSortAsc() {
        String r;
        ArrayList<CRunparserElement> sorted = new ArrayList<>();
        for (int i = 0; i < this.tokensE.size(); i++) {
            CRunparserElement e = this.tokensE.get(i);
            if (e != null) {
                if (sorted.size() == 0) {
                    sorted.add(e);
                } else {
                    int index = 0;
                    for (int j = 0; j < sorted.size(); j++) {
                        CRunparserElement element = sorted.get(j);
                        if (this.caseSensitive) {
                            if (e.text.compareTo(element.text) >= 0) {
                                index = j + 1;
                            }
                        } else if (e.text.compareToIgnoreCase(element.text) >= 0) {
                            index = j + 1;
                        }
                    }
                    sorted.add(index, e);
                }
            }
        }
        String r2 = "";
        for (int i2 = 0; i2 < sorted.size(); i2++) {
            CRunparserElement e2 = sorted.get(i2);
            CRunparserElement oe = this.tokensE.get(i2);
            if (e2 != null && oe != null) {
                if (i2 == 0) {
                    r = r2 + this.source.substring(0, oe.index);
                } else {
                    CRunparserElement lastOrigE = this.tokensE.get(i2 - 1);
                    r = r2 + this.source.substring(lastOrigE.endIndex, oe.index);
                }
                r2 = r + this.source.substring(e2.index, e2.endIndex);
                if (i2 == sorted.size() - 1) {
                    r2 = r2 + this.source.substring(oe.endIndex);
                }
            }
        }
        this.expRet.forceString(r2);
        return this.expRet;
    }

    private CValue SP_listSortDesc() {
        String r;
        ArrayList<CRunparserElement> sorted = new ArrayList<>();
        for (int i = 0; i < this.tokensE.size(); i++) {
            CRunparserElement e = this.tokensE.get(i);
            if (e != null) {
                if (sorted.size() == 0) {
                    sorted.add(e);
                } else {
                    int index = sorted.size();
                    for (int j = sorted.size() - 1; j >= 0; j--) {
                        CRunparserElement element = sorted.get(j);
                        if (this.caseSensitive) {
                            if (e.text.compareTo(element.text) >= 0) {
                                index = j;
                            }
                        } else if (e.text.compareToIgnoreCase(element.text) >= 0) {
                            index = j;
                        }
                    }
                    sorted.add(index, e);
                }
            }
        }
        String r2 = "";
        for (int i2 = 0; i2 < sorted.size(); i2++) {
            CRunparserElement e2 = sorted.get(i2);
            CRunparserElement oe = this.tokensE.get(i2);
            if (e2 != null && oe != null) {
                if (i2 == 0) {
                    r = r2 + this.source.substring(0, oe.index);
                } else {
                    CRunparserElement lastOrigE = this.tokensE.get(i2 - 1);
                    r = r2 + this.source.substring(lastOrigE.endIndex, oe.index);
                }
                r2 = r + this.source.substring(e2.index, e2.endIndex);
                if (i2 == sorted.size() - 1) {
                    r2 = r2 + this.source.substring(oe.endIndex);
                }
            }
        }
        this.expRet.forceString(r2);
        return this.expRet;
    }

    private CValue SP_listChangeDelims(String changeDelim) {
        String r;
        this.expRet.forceString("");
        if (this.defaultDelim != null) {
            String r2 = "";
            for (int i = 0; i < this.tokensE.size(); i++) {
                CRunparserElement e = this.tokensE.get(i);
                if (e != null) {
                    int here = e.index - this.defaultDelim.length();
                    if (here >= 0 && this.source.substring(here, e.index).equals(this.defaultDelim)) {
                        r = r2 + changeDelim;
                    } else if (i == 0) {
                        r = r2 + this.source.substring(0, e.index);
                    } else {
                        CRunparserElement lastOrigE = this.tokensE.get(i - 1);
                        r = r2 + this.source.substring(lastOrigE.endIndex, e.index);
                    }
                    r2 = r + this.source.substring(e.index, e.endIndex);
                    if (i == this.tokensE.size() - 1) {
                        if (this.source.substring(e.endIndex).equals(this.defaultDelim)) {
                            r2 = r2 + changeDelim;
                        } else {
                            r2 = r2 + this.source.substring(e.endIndex);
                        }
                    }
                }
            }
            this.expRet.forceString(r2);
        }
        return this.expRet;
    }

    private CValue SP_setStringEXP(String newSource) {
        this.source = newSource;
        redoTokens();
        this.expRet.forceString("");
        return this.expRet;
    }

    private CValue SP_setValueEXP(String newSource) {
        this.source = newSource;
        redoTokens();
        this.expRet.forceInt(0);
        return this.expRet;
    }

    private CValue SP_getMD5() throws NoSuchAlgorithmException {
        MessageDigest md = null;
        try {
            md = MessageDigest.getInstance("MD5");
        } catch (Exception e) {
        }
        String r = "";
        if (md != null) {
            md.reset();
            md.update(this.source.getBytes());
            byte[] messageDigest = md.digest();
            for (byte b : messageDigest) {
                r = r + String.format("%02x", Integer.valueOf(b & UByte.MAX_VALUE));
            }
        }
        this.expRet.forceString(r);
        return this.expRet;
    }
}
