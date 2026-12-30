package Extensions;

import Runtime.Log;
import Runtime.MMFRuntime;
import Services.CFile;

/* JADX INFO: loaded from: classes13.dex */
public class CExtLoad {
    short handle;
    String name;
    String subType;

    public CExtLoad() {
    }

    public CExtLoad(short eHandle, String eName, String eSubType) {
        this.handle = eHandle;
        this.name = eName;
        this.subType = eSubType;
    }

    public void loadInfo(CFile file) {
        long debut = file.getFilePointer();
        short size = (short) Math.abs((int) file.readAShort());
        this.handle = file.readAShort();
        file.skipBytes(12);
        this.name = file.readAString();
        int pos = this.name.lastIndexOf(46);
        this.name = this.name.substring(0, pos);
        int index = this.name.indexOf(45);
        while (index > 0) {
            this.name = this.name.substring(0, index) + '_' + this.name.substring(index + 1);
            index = this.name.indexOf(45);
        }
        int index2 = this.name.indexOf(32);
        while (index2 > 0) {
            this.name = this.name.substring(0, index2) + '_' + this.name.substring(index2 + 1);
            index2 = this.name.indexOf(32);
        }
        this.subType = file.readAString();
        file.seek(((long) size) + debut);
    }

    public CRunExtension loadRunObject() {
        CRunExtension object;
        CRunExtension object2 = null;
        if (MMFRuntime.nativeExtensions.contains("CRun" + this.name)) {
            object = new CRunNativeExtension("CRun" + this.name);
        } else if (this.name.compareToIgnoreCase("Android") == 0) {
            object = new CRunAndroid();
        } else if (this.name.compareToIgnoreCase("OUYA") == 0) {
            object = new CRunOUYA();
        } else {
            if (this.name.compareToIgnoreCase("ScreenZoom") == 0) {
                object2 = new CRunScreenZoom();
            }
            if (this.name.compareToIgnoreCase("Layer") == 0) {
                object2 = new CRunLayer();
            }
            if (this.name.compareToIgnoreCase("Get") == 0) {
                object2 = new CRunGet();
            }
            if (this.name.compareToIgnoreCase("kcclock") == 0) {
                object2 = new CRunkcclock();
            }
            if (this.name.compareToIgnoreCase("Android") == 0) {
                object2 = new CRunAndroid();
            }
            if (this.name.compareToIgnoreCase("VideoAndroid") == 0) {
                object2 = new CRunVideoAndroid();
            }
            if (this.name.compareToIgnoreCase("kcfile") == 0) {
                object2 = new CRunkcfile();
            }
            if (this.name.compareToIgnoreCase("clickteam_movement_controller") == 0) {
                object2 = new CRunclickteam_movement_controller();
            }
            if (this.name.compareToIgnoreCase("kcini") == 0) {
                object2 = new CRunkcini();
            }
            if (this.name.compareToIgnoreCase("ActiveBackdrop") == 0) {
                object2 = new CRunActiveBackdrop();
            }
            if (this.name.compareToIgnoreCase("parser") != 0) {
                object = object2;
            } else {
                object = new CRunparser();
            }
            if (this.name.compareToIgnoreCase("MultipleTouch") == 0) {
                object = new CRunMultipleTouch();
            }
        }
        if (object != null) {
            Log.Log("Created extension: " + this.name);
            return object;
        }
        Log.Log("*** MISSING EXTENSION: " + this.name);
        return null;
    }
}
