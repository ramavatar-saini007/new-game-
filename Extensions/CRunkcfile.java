package Extensions;

import Actions.CActExtension;
import Banks.CImage;
import Conditions.CCndExtension;
import Expressions.CValue;
import RunLoop.CCreateObjectInfo;
import Runtime.MMFRuntime;
import Runtime.PermissionsResultAction;
import Services.CBinaryFile;
import Services.CServices;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
public class CRunkcfile extends CRunExtension {
    public static final int ACT_CLEARERROR = 11;
    public static final int ACT_DIRCREATE = 2;
    public static final int ACT_DIRDELETE = 3;
    public static final int ACT_DIRSET = 0;
    public static final int ACT_DIRSETORG = 1;
    public static final int ACT_FILEAPPEND = 7;
    public static final int ACT_FILECOPY = 8;
    public static final int ACT_FILECREATE = 4;
    public static final int ACT_FILEDELETE = 5;
    public static final int ACT_FILEMOVE = 9;
    public static final int ACT_FILERENAME = 6;
    public static final int ACT_FILEWRITE = 10;
    public static final int ACT_LAST = 23;
    public static final int ACT_OPENDIRSELECTOR = 22;
    public static final int ACT_OPENLOADFS = 18;
    public static final int ACT_OPENSAVEFS = 19;
    public static final int ACT_RESETFSFLAGS = 15;
    public static final int ACT_RUN = 12;
    public static final int ACT_SETFSEXT = 17;
    public static final int ACT_SETFSFILTER = 16;
    public static final int ACT_SETFSFLAGS = 14;
    public static final int ACT_SETFSMULTIPLESEL = 21;
    public static final int ACT_SETFSSINGLESEL = 20;
    public static final int ACT_SETFSTITLE = 13;
    public static final int CND_EXISTS = 1;
    public static final int CND_ISDIR = 5;
    public static final int CND_ISFILE = 4;
    public static final int CND_ISREADABLE = 2;
    public static final int CND_ISWRITABLE = 3;
    public static final int CND_LAST = 8;
    public static final int CND_OK = 0;
    public static final int CND_SELECTOR_CANCEL = 7;
    public static final int CND_SELECTOR_OK = 6;
    public static final int EXP_ACCESSDATE = 3;
    public static final int EXP_ALLOWBADFILE = 17;
    public static final int EXP_ALLOWBADPATH = 21;
    public static final int EXP_ALLUSERAPPDATADIR = 32;
    public static final int EXP_ALLUSERDIR = 30;
    public static final int EXP_ALLUSERDOCDIR = 31;
    public static final int EXP_APPDATADIR = 28;
    public static final int EXP_CHANGEDIR = 18;
    public static final int EXP_CREATEDATE = 1;
    public static final int EXP_CREATEPROMPT = 16;
    public static final int EXP_CURRENTDIR = 9;
    public static final int EXP_DIRNAME = 5;
    public static final int EXP_DRIVEDIRFROMLABEL = 25;
    public static final int EXP_DRIVENAME = 4;
    public static final int EXP_EXTNAME = 7;
    public static final int EXP_FILENAME = 6;
    public static final int EXP_FILEVERSIONLS = 11;
    public static final int EXP_FILEVERSIONMS = 10;
    public static final int EXP_GETFSDFILTER = 22;
    public static final int EXP_GETFSNUMBER = 23;
    public static final int EXP_GETFSRESULT = 15;
    public static final int EXP_GETFSRESULTAT = 24;
    public static final int EXP_LAST = 33;
    public static final int EXP_LASTERROR = 12;
    public static final int EXP_MODIFDATE = 2;
    public static final int EXP_MYDOCDIR = 27;
    public static final int EXP_NONETWORKBUTTON = 19;
    public static final int EXP_NOOVERWRITEPROMPT = 20;
    public static final int EXP_SIZE = 0;
    public static final int EXP_SYSDIR = 26;
    public static final int EXP_TEMPFILE = 13;
    public static final int EXP_TOTALNAME = 8;
    public static final int EXP_USERDIR = 29;
    public static final int EXP_WINDIR = 14;
    private File currentDirectory;
    private boolean enabled_perms;
    private String fcDefaultExtension;
    private int fcDefaultFilter;
    private String fcResultPath;
    private String fcSelectorTitle;
    private FusionFile ffileResult;
    private boolean fileselect;
    private long lastError;
    private short objOi;
    private File originalDirectory;
    private static int LOAD_FILE = 11177111;
    private static int CREATE_FILE = 11199111;
    private final String packageName = MMFRuntime.packageName;
    private boolean appEndOn = false;
    private CValue expRet = new CValue();

    static class FusionFile {
        String path;
        Uri uri;

        FusionFile(String p) {
            clean();
            this.path = p;
        }

        FusionFile(Uri u) {
            clean();
            this.uri = u;
        }

        FusionFile(String p, Uri u) {
            clean();
            this.path = p;
            this.uri = u;
        }

        FusionFile() {
            clean();
        }

        public void setPath(String p) {
            this.path = p;
        }

        public void setUri(Uri u) {
            this.uri = u;
        }

        public void clean() {
            this.path = null;
            this.uri = null;
        }
    }

    private void RestoreAutoEnd() {
        if (this.appEndOn) {
            this.appEndOn = false;
            MMFRuntime.inst.app.hdr2Options |= 1024;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void SuspendAutoEnd() {
        if (!this.appEndOn && MMFRuntime.inst.app != null && (MMFRuntime.inst.app.hdr2Options & 1024) != 0) {
            this.appEndOn = true;
            MMFRuntime.inst.app.hdr2Options &= -1025;
        }
    }

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return 8;
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        this.originalDirectory = new File(System.getProperty("user.dir"));
        this.currentDirectory = this.originalDirectory;
        this.lastError = 0L;
        this.ffileResult = new FusionFile();
        this.fcDefaultFilter = 0;
        this.fcDefaultExtension = "";
        this.fcResultPath = "";
        this.enabled_perms = false;
        this.enabled_perms = MMFRuntime.inst.hasAllPermissionsGranted(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"});
        return false;
    }

    @Override // Extensions.CRunExtension
    public void destroyRunObject(boolean bFast) {
    }

    @Override // Extensions.CRunExtension
    public void pauseRunObject() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnabledPerm(boolean mode) {
        this.enabled_perms = mode;
    }

    @Override // Extensions.CRunExtension
    public int handleRunObject() {
        return 2;
    }

    @Override // Extensions.CRunExtension
    public void continueRunObject() {
        Log.d(CImage.TAG, "start running again...");
    }

    public boolean saveRunObject(DataOutputStream stream) {
        return true;
    }

    public boolean loadRunObject(DataInputStream stream) {
        return true;
    }

    public void killBackground() {
    }

    @Override // Extensions.CRunExtension
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != LOAD_FILE && requestCode != CREATE_FILE) {
            return;
        }
        this.ffileResult.clean();
        if (this.objOi != this.ho.hoOi) {
            this.objOi = (short) -1;
            return;
        }
        if (data == null || data.getData() == null) {
            this.objOi = (short) -1;
            if (requestCode == LOAD_FILE) {
                this.ho.activityEvent(7, 0);
                return;
            }
            return;
        }
        if (resultCode == -1) {
            Uri selectedFile = data.getData();
            String filename = null;
            try {
                int takeFlags = data.getFlags() & 3;
                MMFRuntime.resolver.takePersistableUriPermission(selectedFile, takeFlags);
            } catch (IllegalArgumentException e) {
                Log.w("FileAccess", "URI does not support persistable permissions", e);
            } catch (SecurityException e2) {
                Log.w("FileAccess", "Failed to persist URI permission", e2);
            }
            CServices.ResolvedFile resolved = CServices.resolveSelectedFileUri(MMFRuntime.inst, selectedFile);
            if (resolved != null) {
                filename = resolved.path != null ? resolved.path : resolved.uri.toString();
                try {
                    InputStream is = MMFRuntime.resolver.openInputStream(resolved.uri);
                    if (is == null) {
                        try {
                            throw new IOException("Can't open URI");
                        } catch (Throwable th) {
                            if (is != null) {
                                try {
                                    is.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    }
                    if (is != null) {
                        is.close();
                    }
                } catch (Exception e3) {
                    Log.e(CImage.TAG, "Unable to access file by path ", e3);
                    filename = selectedFile.toString();
                }
            }
            if (filename != null) {
                this.fileselect = true;
                this.fcResultPath = filename;
                this.ffileResult.setUri(selectedFile);
                this.ffileResult.setPath(filename);
                if (requestCode == LOAD_FILE) {
                    this.ho.activityEvent(6, 0);
                }
            }
        } else {
            this.fileselect = false;
            this.fcResultPath = "";
            if (requestCode == LOAD_FILE) {
                this.ho.activityEvent(7, 0);
            }
        }
        this.objOi = (short) -1;
        RestoreAutoEnd();
    }

    @Override // Extensions.CRunExtension
    public boolean condition(int num, CCndExtension cnd) {
        switch (num) {
            case 0:
                return cndOK(cnd);
            case 1:
                return cndEXISTS(cnd);
            case 2:
                return cndISREADABLE(cnd);
            case 3:
                return cndISWRITABLE(cnd);
            case 4:
                return cndISFILE(cnd);
            case 5:
                return cndISDIR(cnd);
            case 6:
                return cndSelectorOK(cnd);
            case 7:
                return cndSelectorCancel(cnd);
            default:
                return false;
        }
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
        switch (num) {
            case 0:
                actDIRSET(act);
                break;
            case 1:
                actDIRSETORG(act);
                break;
            case 2:
                actDIRCREATE(act);
                break;
            case 3:
                actDIRDELETE(act);
                break;
            case 4:
                actFILECREATE(act);
                break;
            case 5:
                actFILEDELETE(act);
                break;
            case 6:
                actFILERENAME(act);
                break;
            case 7:
                actFILEAPPEND(act);
                break;
            case 8:
                actFILECOPY(act);
                break;
            case 9:
                actFILEMOVE(act);
                break;
            case 10:
                actFILEWRITE(act);
                break;
            case 11:
                actCLEARERROR(act);
                break;
            case 12:
                actRUN(act);
                break;
            case 13:
                actSETFSTITLE(act);
                break;
            case 14:
                actSETFSFLAGS(act);
                break;
            case 15:
                actRESETFSFLAGS(act);
                break;
            case 16:
                actSETFSFILTER(act);
                break;
            case 17:
                actSETFSEXT(act);
                break;
            case 18:
                actOPENLOADFS(act);
                break;
            case 19:
                actOPENSAVEFS(act);
                break;
            case 20:
                actSETFSSINGLESEL(act);
                break;
            case 21:
                actSETFSMULTIPLESEL(act);
                break;
            case 22:
                actOPENDIRSELECTOR(act);
                break;
        }
    }

    @Override // Extensions.CRunExtension
    public CValue expression(int num) {
        switch (num) {
            case 0:
                return expSIZE();
            case 1:
                return expCREATEDATE();
            case 2:
                return expMODIFDATE();
            case 3:
                return expACCESSDATE();
            case 4:
                return expDRIVENAME();
            case 5:
                return expDIRNAME();
            case 6:
                return expFILENAME();
            case 7:
                return expEXTNAME();
            case 8:
                return expTOTALNAME();
            case 9:
                return expCURRENTDIR();
            case 10:
                return expFILEVERSIONMS();
            case 11:
                return expFILEVERSIONLS();
            case 12:
                return expLASTERROR();
            case 13:
                return expTEMPFILE();
            case 14:
                return expWINDIR();
            case 15:
                return expGETFSRESULT();
            case 16:
                return expCREATEPROMPT();
            case 17:
                return expALLOWBADFILE();
            case 18:
                return expCHANGEDIR();
            case 19:
                return expNONETWORKBUTTON();
            case 20:
                return expNOOVERWRITEPROMPT();
            case 21:
                return expALLOWBADPATH();
            case 22:
                return expGETFSDFILTER();
            case 23:
                return expGETFSNUMBER();
            case 24:
                return expGETFSRESULTAT();
            case 25:
                return expDRIVEDIRFROMLABEL();
            case 26:
                return expSYSDIR();
            case 27:
                return expMYDOCDIR();
            case 28:
                return expAPPDATADIR();
            case 29:
                return expUSERDIR();
            case 30:
                return expALLUSERDIR();
            case 31:
                return expALLUSERDOCDIR();
            case 32:
                return expALLUSERAPPDATADIR();
            default:
                return null;
        }
    }

    File getAbsoluteFile(String path) {
        File f;
        if (path.contains("content:")) {
            f = new File(Uri.parse(path).getPath());
        } else {
            f = new File(path);
        }
        if (f.isAbsolute()) {
            return f;
        }
        return new File(this.currentDirectory, path);
    }

    private boolean cndOK(CCndExtension cnd) {
        return this.lastError == 0;
    }

    private boolean cndEXISTS(CCndExtension cnd) {
        try {
            return getAbsoluteFile(cnd.getParamExpString(this.rh, 0)).exists();
        } catch (Exception e) {
            return false;
        }
    }

    private boolean cndISREADABLE(CCndExtension cnd) {
        try {
            return getAbsoluteFile(cnd.getParamExpString(this.rh, 0)).canRead();
        } catch (Exception e) {
            return false;
        }
    }

    private boolean cndISWRITABLE(CCndExtension cnd) {
        try {
            return getAbsoluteFile(cnd.getParamExpString(this.rh, 0)).canWrite();
        } catch (Exception e) {
            return false;
        }
    }

    boolean cndISFILE(CCndExtension cnd) {
        try {
            return getAbsoluteFile(cnd.getParamExpString(this.rh, 0)).isFile();
        } catch (Exception e) {
            return false;
        }
    }

    private boolean cndISDIR(CCndExtension cnd) {
        try {
            return getAbsoluteFile(cnd.getParamExpString(this.rh, 0)).isDirectory();
        } catch (Exception e) {
            return false;
        }
    }

    private boolean cndSelectorOK(CCndExtension cnd) {
        return true;
    }

    private boolean cndSelectorCancel(CCndExtension cnd) {
        return true;
    }

    private void actDIRSET(CActExtension act) {
        File f = getAbsoluteFile(act.getParamExpString(this.rh, 0));
        try {
            if ((Build.VERSION.SDK_INT < 29 || f.getPath().contains(this.packageName)) && f.isDirectory()) {
                this.currentDirectory = f;
            }
        } catch (Exception e) {
            this.lastError = -1L;
            if (e instanceof IOException) {
                askForPermission();
            }
        }
    }

    private void actDIRSETORG(CActExtension act) {
        this.currentDirectory = this.originalDirectory;
    }

    private void actDIRCREATE(CActExtension act) {
        File f = getAbsoluteFile(act.getParamExpString(this.rh, 0));
        try {
            if ((Build.VERSION.SDK_INT < 29 || f.getPath().contains(this.packageName)) && f.mkdir()) {
                return;
            }
        } catch (Exception e) {
            if (e instanceof IOException) {
                askForPermission();
            }
        }
        this.lastError = -1L;
    }

    private void actDIRDELETE(CActExtension act) {
        File f = getAbsoluteFile(act.getParamExpString(this.rh, 0));
        try {
            if (Build.VERSION.SDK_INT < 29 || f.getPath().contains(this.packageName)) {
                if (f.isDirectory()) {
                    String[] infiles = f.list();
                    for (String str : infiles) {
                        new File(f, str).delete();
                    }
                }
                if (f.delete()) {
                    return;
                }
            }
        } catch (Exception e) {
            if (e instanceof IOException) {
                askForPermission();
            }
        }
        this.lastError = -1L;
    }

    private void actFILECREATE(CActExtension act) {
        File f = getAbsoluteFile(act.getParamExpString(this.rh, 0));
        try {
            if (Build.VERSION.SDK_INT >= 29 && !f.getPath().contains(this.packageName)) {
                createFile(f);
                return;
            }
            if (f.createNewFile()) {
                return;
            }
        } catch (Exception e) {
            if (e instanceof IOException) {
                askForPermission();
            }
        }
        this.lastError = -1L;
    }

    private void actFILEDELETE(CActExtension act) {
        File f = getAbsoluteFile(act.getParamExpString(this.rh, 0));
        try {
            if (Build.VERSION.SDK_INT < 29 || f.getPath().contains(this.packageName)) {
                if (f.delete()) {
                    return;
                }
            } else {
                Uri uri = FileProvider.getUriForFile(MMFRuntime.inst, MMFRuntime.inst.getPackageName() + ".provider", f);
                int result = MMFRuntime.inst.getContentResolver().delete(uri, null, null);
                if (result > 0) {
                    return;
                }
            }
        } catch (Exception e) {
            if (e instanceof IOException) {
                askForPermission();
            }
        }
        this.lastError = -1L;
    }

    private void actFILERENAME(CActExtension act) {
        File fOld = getAbsoluteFile(act.getParamExpString(this.rh, 0));
        File fNew = getAbsoluteFile(act.getParamExpString(this.rh, 1));
        try {
            if ((Build.VERSION.SDK_INT < 29 || (fOld.getPath().contains(this.packageName) && fNew.getPath().contains(this.packageName))) && fOld.renameTo(fNew)) {
                return;
            }
        } catch (Exception e) {
            if (e instanceof IOException) {
                askForPermission();
            }
        }
        this.lastError = -1L;
    }

    private boolean copyFile(File src, File dest, boolean append) {
        try {
            if (Build.VERSION.SDK_INT >= 29 && !dest.getPath().contains(this.packageName)) {
                return false;
            }
            FileInputStream input = null;
            if (src.getPath().contains(this.packageName)) {
                input = new FileInputStream(src);
            } else if (this.ffileResult.uri != null) {
                ParcelFileDescriptor pfd = MMFRuntime.resolver.openFileDescriptor(this.ffileResult.uri, "r", null);
                input = new FileInputStream(pfd.getFileDescriptor());
            }
            try {
                FileOutputStream output = new FileOutputStream(dest, append);
                try {
                    byte[] buffer = new byte[65536];
                    while (true) {
                        int bytesRead = input.read(buffer);
                        if (bytesRead != -1) {
                            output.write(buffer, 0, bytesRead);
                        } else {
                            output.close();
                            input.close();
                            return true;
                        }
                    }
                } catch (Throwable th) {
                    output.close();
                    throw th;
                }
            } catch (Throwable th2) {
                input.close();
                throw th2;
            }
        } catch (Exception e) {
            Log.d(CImage.TAG, "Error Input " + e.toString());
            if (e instanceof IOException) {
                askForPermission();
            }
        }
    }

    private void actFILEAPPEND(CActExtension act) {
        File fSrc = getAbsoluteFile(act.getParamExpString(this.rh, 0));
        File fDest = getAbsoluteFile(act.getParamExpString(this.rh, 1));
        if (!copyFile(fSrc, fDest, true)) {
            this.lastError = -1L;
        }
    }

    private void actFILECOPY(CActExtension act) {
        File fSrc = getAbsoluteFile(act.getParamExpString(this.rh, 0));
        File fDest = getAbsoluteFile(act.getParamExpString(this.rh, 1));
        if (!copyFile(fSrc, fDest, false)) {
            this.lastError = -1L;
        }
    }

    void actFILEMOVE(CActExtension act) {
        File fSrc = getAbsoluteFile(act.getParamExpString(this.rh, 0));
        File fDest = getAbsoluteFile(act.getParamExpString(this.rh, 1));
        if (fSrc.canRead()) {
            this.lastError = -1L;
        } else {
            if (fSrc.renameTo(fDest)) {
                return;
            }
            if (copyFile(fSrc, fDest, false) && fSrc.delete()) {
                return;
            }
            this.lastError = -1L;
        }
    }

    void actFILEWRITE(CActExtension act) {
        String text = act.getParamExpString(this.rh, 0);
        File fDest = getAbsoluteFile(act.getParamExpString(this.rh, 1));
        try {
            if (Build.VERSION.SDK_INT >= 29 && !fDest.getPath().contains(this.packageName)) {
                return;
            }
            FileWriter output = new FileWriter(fDest, true);
            try {
                output.write(text);
            } finally {
                output.close();
            }
        } catch (Exception e) {
            this.lastError = -1L;
        }
    }

    void actCLEARERROR(CActExtension act) {
        this.lastError = 0L;
    }

    void actRUN(CActExtension act) {
        String cmd = act.getParamExpString(this.rh, 0);
        String arg = act.getParamExpString(this.rh, 1);
        short flags = 0;
        Pattern p = Pattern.compile("^\\((WAIT|HIDE)?,?(WAIT|HIDE)?\\)(.*)", 2);
        Matcher m = p.matcher(arg);
        if (m.matches()) {
            if (m.group(1).equals("WAIT") || m.group(2).equals("WAIT")) {
                flags = (short) (0 | 1);
            }
            if (m.group(1).equals("HIDE") || m.group(2).equals("HIDE")) {
                flags = (short) (flags | 2);
            }
            arg = m.group(3);
        }
        this.ho.execProgram(cmd, arg, flags);
    }

    private void actSETFSTITLE(CActExtension act) {
        this.fcSelectorTitle = act.getParamExpString(this.rh, 0);
    }

    private void actSETFSFLAGS(CActExtension act) {
    }

    private void actRESETFSFLAGS(CActExtension act) {
    }

    private void actSETFSFILTER(CActExtension act) {
    }

    private void actSETFSEXT(CActExtension act) {
        this.fcDefaultExtension = act.getParamExpString(this.rh, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void DoOpenSelector(String defaultdir) {
        try {
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            String type = "*/*";
            if (!this.fcDefaultExtension.isEmpty()) {
                String extension = this.fcDefaultExtension.replace(".", "").toLowerCase(Locale.ROOT);
                String guessedType = MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension);
                if (guessedType != null) {
                    type = guessedType;
                }
            }
            intent.setType(type);
            if (Build.VERSION.SDK_INT >= 26) {
                Uri initialUri = DocumentsContract.buildDocumentUriUsingTree(Uri.parse("content://com.android.externalstorage.documents/tree/primary%3ADocuments"), "primary:Documents");
                intent.putExtra("android.provider.extra.INITIAL_URI", initialUri);
            }
            intent.setFlags(67);
            this.objOi = this.ho.hoOi;
            SuspendAutoEnd();
            MMFRuntime.inst.startActivityForResult(intent, LOAD_FILE);
        } catch (ActivityNotFoundException | IllegalArgumentException e) {
            Log.e(CImage.TAG, "Error in DoOpenSelector: " + e.getMessage());
        }
    }

    private void selectorFiles(String defaultdir) {
        if (defaultdir.isEmpty()) {
            defaultdir = MMFRuntime.inst.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath();
        }
        List<String> permissions = new ArrayList<>();
        if (Build.VERSION.SDK_INT < 33) {
            if (MMFRuntime.inst.hasManifestPermission("android.permission.READ_EXTERNAL_STORAGE")) {
                permissions.add("android.permission.READ_EXTERNAL_STORAGE");
            }
            if (MMFRuntime.inst.hasManifestPermission("android.permission.WRITE_EXTERNAL_STORAGE")) {
                permissions.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
        } else {
            if (MMFRuntime.inst.hasManifestPermission("android.permission.READ_MEDIA_IMAGES")) {
                permissions.add("android.permission.READ_MEDIA_IMAGES");
            }
            if (MMFRuntime.inst.hasManifestPermission("android.permission.READ_MEDIA_AUDIO")) {
                permissions.add("android.permission.READ_MEDIA_AUDIO");
            }
            if (MMFRuntime.inst.hasManifestPermission("android.permission.READ_MEDIA_VIDEO")) {
                permissions.add("android.permission.READ_MEDIA_VIDEO");
            }
        }
        String[] perms = new String[permissions.size()];
        permissions.toArray(perms);
        if (!this.enabled_perms && MMFRuntime.inst.hasAnyManifestPermissions(perms)) {
            if (!MMFRuntime.inst.hasAnyPermissionBlocked(perms)) {
                final String defdir = defaultdir;
                MMFRuntime.inst.askForPermission(perms, new PermissionsResultAction() { // from class: Extensions.CRunkcfile.1
                    @Override // Runtime.PermissionsResultAction
                    public void onGranted() {
                        CRunkcfile.this.setEnabledPerm(true);
                        CRunkcfile.this.DoOpenSelector(defdir);
                    }

                    @Override // Runtime.PermissionsResultAction
                    public void onDenied(String permission) {
                        CRunkcfile.this.setEnabledPerm(false);
                    }
                });
                return;
            }
            return;
        }
        DoOpenSelector(defaultdir);
    }

    private void createFile(final File file) {
        String[] perms = new String[2];
        if (MMFRuntime.inst.hasManifestPermission("android.permission.READ_EXTERNAL_STORAGE")) {
            perms[0] = "android.permission.READ_EXTERNAL_STORAGE";
        }
        if (MMFRuntime.inst.hasManifestPermission("android.permission.WRITE_EXTERNAL_STORAGE")) {
            perms[1] = "android.permission.WRITE_EXTERNAL_STORAGE";
        }
        if (!this.enabled_perms && MMFRuntime.inst.hasManifestPermission(perms[0])) {
            if (!MMFRuntime.inst.hasPermissionBlocked(perms[0])) {
                MMFRuntime.inst.askForPermission(perms, new PermissionsResultAction() { // from class: Extensions.CRunkcfile.2
                    @Override // Runtime.PermissionsResultAction
                    public void onGranted() {
                        CRunkcfile.this.setEnabledPerm(true);
                        try {
                            String relative_path = CServices.getRelativePath(MMFRuntime.inst, file);
                            String file_name = file.getName();
                            String mime = CServices.getMimeTypeFromExtension(CServices.getFileExtension(file_name));
                            Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
                            intent.addCategory("android.intent.category.OPENABLE");
                            if (mime != null) {
                                intent.setType(mime);
                            }
                            intent.putExtra("android.intent.extra.TITLE", file_name);
                            if (Build.VERSION.SDK_INT > 25) {
                                intent.putExtra("android.provider.extra.INITIAL_URI", relative_path);
                            }
                            CRunkcfile.this.SuspendAutoEnd();
                            MMFRuntime.inst.startActivityForResult(intent, CRunkcfile.CREATE_FILE);
                        } catch (ActivityNotFoundException e) {
                            Log.e(CImage.TAG, "Error:" + e.getMessage());
                        }
                    }

                    @Override // Runtime.PermissionsResultAction
                    public void onDenied(String permission) {
                        CRunkcfile.this.setEnabledPerm(false);
                    }
                });
                return;
            }
            return;
        }
        try {
            String relative_path = CServices.getRelativePath(MMFRuntime.inst, file);
            String file_name = file.getName();
            String mime = CServices.getMimeTypeFromExtension(CServices.getFileExtension(file_name));
            Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            if (mime != null) {
                intent.setType(mime);
            }
            intent.putExtra("android.intent.extra.TITLE", file_name);
            if (Build.VERSION.SDK_INT > 25) {
                intent.putExtra("android.provider.extra.INITIAL_URI", relative_path);
            }
            SuspendAutoEnd();
            MMFRuntime.inst.startActivityForResult(intent, CREATE_FILE);
        } catch (ActivityNotFoundException e) {
            Log.e(CImage.TAG, "Error:" + e.getMessage());
        }
    }

    private void actOPENLOADFS(CActExtension act) {
        selectorFiles(act.getParamExpString(this.rh, 0));
    }

    private void actOPENSAVEFS(CActExtension act) {
    }

    private void actSETFSSINGLESEL(CActExtension act) {
    }

    private void actSETFSMULTIPLESEL(CActExtension act) {
    }

    private void actOPENDIRSELECTOR(CActExtension act) {
    }

    private CValue expSIZE() {
        this.expRet.forceInt(0);
        File f = getAbsoluteFile(this.ho.getExpParam().getString());
        if (f != null) {
            this.expRet.forceInt((int) f.length());
        }
        return this.expRet;
    }

    private CValue expCREATEDATE() {
        this.expRet.forceString("");
        return this.expRet;
    }

    private CValue expMODIFDATE() {
        File f = getAbsoluteFile(this.ho.getExpParam().getString());
        if (f != null) {
            Date date = new Date(f.lastModified());
            DateFormat dateFormat = DateFormat.getDateInstance();
            this.expRet.forceString(dateFormat.format(date));
        } else {
            this.expRet.forceString("");
        }
        return this.expRet;
    }

    private CValue expACCESSDATE() {
        this.expRet.forceString("");
        return this.expRet;
    }

    private CValue expDRIVENAME() {
        this.expRet.forceString("");
        return this.expRet;
    }

    private CValue expDIRNAME() {
        this.expRet.forceString("");
        File f = getAbsoluteFile(this.ho.getExpParam().getString());
        if (f.isDirectory()) {
            this.expRet.forceString(f.getAbsolutePath());
        } else {
            this.expRet.forceString(f.getParentFile().getAbsolutePath());
        }
        return this.expRet;
    }

    private CValue expFILENAME() {
        this.expRet.forceString("");
        File f = getAbsoluteFile(this.ho.getExpParam().getString());
        if (f != null) {
            this.expRet.forceString(f.getName());
        }
        return this.expRet;
    }

    private CValue expEXTNAME() {
        String ext;
        int cutPos;
        this.expRet.forceString("");
        File f = getAbsoluteFile(this.ho.getExpParam().getString());
        if (f != null && (cutPos = (ext = f.getName()).lastIndexOf(46)) != -1) {
            this.expRet.forceString(ext.substring(cutPos + 1));
        }
        return this.expRet;
    }

    private CValue expTOTALNAME() {
        this.expRet.forceString("");
        File f = getAbsoluteFile(this.ho.getExpParam().getString());
        if (f != null) {
            this.expRet.forceString(f.getAbsolutePath());
        }
        return this.expRet;
    }

    private CValue expCURRENTDIR() {
        this.expRet.forceString(this.currentDirectory.getAbsolutePath());
        return this.expRet;
    }

    private CValue expFILEVERSIONMS() {
        this.expRet.forceInt(0);
        return this.expRet;
    }

    private CValue expFILEVERSIONLS() {
        this.expRet.forceInt(0);
        return this.expRet;
    }

    private CValue expLASTERROR() {
        this.expRet.forceInt((int) this.lastError);
        return this.expRet;
    }

    private CValue expTEMPFILE() {
        this.expRet.forceString("");
        try {
            File f = File.createTempFile(this.ho.getExpParam().getString(), null);
            this.expRet.forceString(f.getAbsolutePath());
        } catch (Exception e) {
        }
        return this.expRet;
    }

    private CValue expWINDIR() {
        this.expRet.forceString("");
        return this.expRet;
    }

    private CValue expGETFSRESULT() {
        this.expRet.forceString(this.fcResultPath);
        return this.expRet;
    }

    private CValue expCREATEPROMPT() {
        this.expRet.forceInt(0);
        return this.expRet;
    }

    private CValue expALLOWBADFILE() {
        this.expRet.forceInt(0);
        return this.expRet;
    }

    private CValue expCHANGEDIR() {
        this.expRet.forceInt(0);
        return this.expRet;
    }

    private CValue expNONETWORKBUTTON() {
        this.expRet.forceInt(0);
        return this.expRet;
    }

    private CValue expNOOVERWRITEPROMPT() {
        this.expRet.forceInt(0);
        return this.expRet;
    }

    private CValue expALLOWBADPATH() {
        this.expRet.forceInt(0);
        return this.expRet;
    }

    private CValue expGETFSDFILTER() {
        this.expRet.forceInt(this.fcDefaultFilter);
        return this.expRet;
    }

    private CValue expGETFSNUMBER() {
        this.expRet.forceInt(0);
        return this.expRet;
    }

    private CValue expGETFSRESULTAT() {
        this.expRet.forceString("");
        return this.expRet;
    }

    private CValue expDRIVEDIRFROMLABEL() {
        this.expRet.forceString("");
        return this.expRet;
    }

    private CValue expSYSDIR() {
        this.expRet.forceString("");
        return this.expRet;
    }

    private CValue expMYDOCDIR() {
        this.expRet.forceString(Environment.getExternalStoragePublicDirectory("Documents").getAbsolutePath());
        return this.expRet;
    }

    private CValue expAPPDATADIR() {
        this.expRet.forceString(MMFRuntime.inst.getFilesDir().getAbsolutePath());
        return this.expRet;
    }

    private CValue expUSERDIR() {
        this.expRet.forceString(System.getProperty("user.home"));
        return this.expRet;
    }

    private CValue expALLUSERDIR() {
        this.expRet.forceString("");
        return this.expRet;
    }

    private CValue expALLUSERDOCDIR() {
        this.expRet.forceString("");
        return this.expRet;
    }

    private CValue expALLUSERAPPDATADIR() {
        this.expRet.forceString("");
        return this.expRet;
    }

    private void askForPermission() {
        String[] perms = new String[2];
        if (MMFRuntime.inst.hasManifestPermission("android.permission.READ_EXTERNAL_STORAGE")) {
            perms[0] = "android.permission.READ_EXTERNAL_STORAGE";
        }
        if (MMFRuntime.inst.hasManifestPermission("android.permission.WRITE_EXTERNAL_STORAGE")) {
            perms[1] = "android.permission.WRITE_EXTERNAL_STORAGE";
        }
        if (!this.enabled_perms && MMFRuntime.inst.hasManifestPermission(perms[0]) && !MMFRuntime.inst.hasPermissionBlocked(perms[0])) {
            MMFRuntime.inst.askForPermission(perms, new PermissionsResultAction() { // from class: Extensions.CRunkcfile.3
                @Override // Runtime.PermissionsResultAction
                public void onGranted() {
                    CRunkcfile.this.setEnabledPerm(true);
                }

                @Override // Runtime.PermissionsResultAction
                public void onDenied(String permission) {
                    CRunkcfile.this.setEnabledPerm(false);
                }
            });
        }
    }
}
