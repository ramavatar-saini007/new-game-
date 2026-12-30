package Extensions;

import Actions.CActExtension;
import Expressions.CValue;
import RunLoop.CCreateObjectInfo;
import Services.CBinaryFile;
import Services.CINI;
import java.io.File;

/* JADX INFO: loaded from: classes13.dex */
public class CRunkcini extends CRunExtension {
    CINI INI;
    String filename = null;
    int flags = 0;
    CValue expRet = new CValue(0);

    public boolean isFileInternal(String fileName) {
        String path = this.ho.getControlsContext().getFilesDir().getAbsolutePath() + "/" + fileName;
        File file = new File(path);
        return file.exists();
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        this.flags = file.readShort();
        this.filename = file.readString();
        this.INI = new CINI(this.ho, this.filename, this.flags);
        return false;
    }

    @Override // Extensions.CRunExtension
    public int handleRunObject() {
        return 2;
    }

    @Override // Extensions.CRunExtension
    public void destroyRunObject(boolean bFast) {
        if (this.INI != null) {
            this.INI.close();
            this.INI = null;
        }
    }

    @Override // Extensions.CRunExtension
    public void pauseRunObject() {
        if (this.INI != null) {
            this.INI.update();
        }
    }

    @Override // Extensions.CRunExtension
    public void continueRunObject() {
        if (this.INI == null) {
            this.INI = new CINI(this.ho, this.filename, this.flags);
        }
    }

    @Override // Extensions.CRunExtension
    public void onEndOfGameLoop() {
        if (this.INI != null) {
            this.INI.update();
        }
    }

    @Override // Extensions.CRunExtension
    public void onDestroy() {
        if (this.INI != null) {
            this.INI = null;
        }
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
        switch (num) {
            case 0:
                if (this.INI != null) {
                    this.INI.setCurrentGroup(act.getParamExpString(this.rh, 0));
                }
                break;
            case 1:
                if (this.INI != null) {
                    this.INI.setCurrentItem(act.getParamExpString(this.rh, 0));
                }
                break;
            case 2:
                if (this.INI != null) {
                    this.INI.setValue(act.getParamExpression(this.rh, 0));
                }
                this.rh.eoglList_addObject(this);
                break;
            case 3:
                if (this.INI != null) {
                    this.INI.saveObjectPos(act.getParamObject(this.rh, 0));
                }
                this.rh.eoglList_addObject(this);
                break;
            case 4:
                if (this.INI != null) {
                    this.INI.loadObjectPos(act.getParamObject(this.rh, 0));
                }
                break;
            case 5:
                if (this.INI != null) {
                    this.INI.setString(act.getParamExpString(this.rh, 0));
                }
                this.rh.eoglList_addObject(this);
                break;
            case 6:
                if (this.INI != null) {
                    this.INI.setCurrentFile(act.getParamExpString(this.rh, 0));
                }
                break;
            case 7:
                if (this.INI != null) {
                    this.INI.setItemValue(act.getParamExpString(this.rh, 0), act.getParamExpression(this.rh, 1));
                }
                this.rh.eoglList_addObject(this);
                break;
            case 8:
                if (this.INI != null) {
                    this.INI.setGroupItemValue(act.getParamExpString(this.rh, 0), act.getParamExpString(this.rh, 1), act.getParamExpression(this.rh, 2));
                }
                this.rh.eoglList_addObject(this);
                break;
            case 9:
                if (this.INI != null) {
                    this.INI.setItemString(act.getParamExpString(this.rh, 0), act.getParamExpString(this.rh, 1));
                }
                this.rh.eoglList_addObject(this);
                break;
            case 10:
                if (this.INI != null) {
                    this.INI.setGroupItemString(act.getParamExpString(this.rh, 0), act.getParamExpString(this.rh, 1), act.getParamExpString(this.rh, 2));
                }
                this.rh.eoglList_addObject(this);
                break;
            case 11:
                if (this.INI != null) {
                    this.INI.deleteItem(act.getParamExpString(this.rh, 0));
                }
                this.rh.eoglList_addObject(this);
                break;
            case 12:
                if (this.INI != null) {
                    this.INI.deleteGroupItem(act.getParamExpString(this.rh, 0), act.getParamExpString(this.rh, 1));
                }
                this.rh.eoglList_addObject(this);
                break;
            case 13:
                if (this.INI != null) {
                    this.INI.deleteGroup(act.getParamExpString(this.rh, 0));
                }
                this.rh.eoglList_addObject(this);
                break;
        }
    }

    @Override // Extensions.CRunExtension
    public CValue expression(int num) {
        switch (num) {
            case 0:
                this.expRet.forceInt(0);
                if (this.INI != null) {
                    this.expRet.forceInt(this.INI.getValue());
                }
                break;
            case 1:
                this.expRet.forceString("");
                if (this.INI != null) {
                    this.expRet.forceString(this.INI.getString());
                }
                break;
            case 2:
                this.expRet.forceInt(0);
                if (this.INI != null) {
                    this.expRet.forceInt(this.INI.getItemValue(this.ho.getExpParam().getString()));
                }
                break;
            case 3:
                String group = this.ho.getExpParam().getString();
                String item = this.ho.getExpParam().getString();
                this.expRet.forceInt(0);
                if (this.INI != null) {
                    this.expRet.forceInt(this.INI.getGroupItemValue(group, item));
                }
                break;
            case 4:
                String item2 = this.ho.getExpParam().getString();
                this.expRet.forceString("");
                if (this.INI != null) {
                    this.expRet.forceString(this.INI.getItemString(item2));
                }
                break;
            case 5:
                String group2 = this.ho.getExpParam().getString();
                String item3 = this.ho.getExpParam().getString();
                this.expRet.forceString("");
                if (this.INI != null) {
                    this.expRet.forceString(this.INI.getGroupItemString(group2, item3));
                }
                break;
        }
        return this.expRet;
    }
}
