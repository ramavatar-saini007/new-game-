package Services;

import Objects.CExtension;
import Objects.CObject;

/* JADX INFO: loaded from: classes7.dex */
public class CINI {
    String currentGroup = "Group";
    String currentItem = "Item";
    int flags;
    CExtension ho;
    INIFile inifile;

    public CINI(CExtension ho, String filename, int flags) {
        this.flags = flags;
        this.ho = ho;
        this.inifile = new INIFile(ho, filename, flags);
    }

    public void close() {
        if (this.inifile != null) {
            this.inifile.saveFromPermision();
            this.inifile.clear();
            this.inifile = null;
        }
    }

    public void update() {
        if (this.inifile != null) {
            this.inifile.saveFromPermision();
        }
    }

    public void setCurrentGroup(String group) {
        this.currentGroup = group;
    }

    public void setCurrentItem(String item) {
        this.currentItem = item;
    }

    public void setCurrentFile(String filename) {
        if (this.inifile != null) {
            this.inifile.setFileName(filename);
        }
    }

    public void setValue(int value) {
        if (this.inifile != null) {
            this.inifile.setIntegerItem(this.currentGroup, this.currentItem, value);
        }
    }

    public void saveObjectPos(CObject object) {
        String item = "pos." + object.hoOiList.oilName;
        String value = object.hoX + "," + object.hoY;
        if (this.inifile != null) {
            this.inifile.setStringItem(this.currentGroup, item, value);
        }
    }

    public void loadObjectPos(CObject object) {
        String item = "pos." + object.hoOiList.oilName;
        String value = "";
        if (this.inifile != null) {
            value = this.inifile.getStringItem(this.currentGroup, item);
        }
        if (value.isEmpty()) {
            return;
        }
        String[] tokens = value.split("\\,");
        object.hoX = CServices.parseInt(tokens[0]);
        object.hoY = CServices.parseInt(tokens[1]);
        object.roc.rcChanged = true;
        object.roc.rcCheckCollides = true;
    }

    public void setString(String s) {
        if (this.inifile != null) {
            this.inifile.setStringItem(this.currentGroup, this.currentItem, s);
        }
    }

    public void setItemValue(String item, int value) {
        if (this.inifile != null) {
            this.inifile.setIntegerItem(this.currentGroup, item, value);
        }
    }

    public void setGroupItemValue(String group, String item, int value) {
        if (this.inifile != null) {
            this.inifile.setIntegerItem(group, item, value);
        }
    }

    public void setItemString(String item, String s) {
        if (this.inifile != null) {
            this.inifile.setStringItem(this.currentGroup, item, s);
        }
    }

    public void setGroupItemString(String group, String item, String s) {
        if (this.inifile != null) {
            this.inifile.setStringItem(group, item, s);
        }
    }

    public void deleteItem(String item) {
        if (this.inifile != null) {
            this.inifile.removeItem(this.currentGroup, item);
        }
    }

    public void deleteGroupItem(String group, String item) {
        if (this.inifile != null) {
            this.inifile.removeItem(group, item);
        }
    }

    public void deleteGroup(String group) {
        if (this.inifile != null) {
            this.inifile.removeGroup(group);
        }
    }

    public int getValue() {
        if (this.inifile == null) {
            return 0;
        }
        return this.inifile.getIntegerItem(this.currentGroup, this.currentItem).intValue();
    }

    public String getString() {
        if (this.inifile == null) {
            return "";
        }
        return this.inifile.getStringItem(this.currentGroup, this.currentItem);
    }

    public int getItemValue(String item) {
        if (this.inifile == null) {
            return 0;
        }
        return this.inifile.getIntegerItem(this.currentGroup, item).intValue();
    }

    public int getGroupItemValue(String group, String item) {
        if (this.inifile == null) {
            return 0;
        }
        return this.inifile.getIntegerItem(group, item).intValue();
    }

    public String getItemString(String item) {
        if (this.inifile == null) {
            return "";
        }
        return this.inifile.getStringItem(this.currentGroup, item);
    }

    public String getGroupItemString(String group, String item) {
        if (this.inifile == null) {
            return "";
        }
        return this.inifile.getStringItem(group, item);
    }
}
