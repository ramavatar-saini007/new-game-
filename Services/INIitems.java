package Services;

/* JADX INFO: loaded from: classes7.dex */
public class INIitems {
    private String szItemName;
    private String szValue;

    public INIitems(String Name, String Value) {
        this.szItemName = Name;
        this.szValue = Value;
    }

    public String getItemName() {
        return this.szItemName;
    }

    public String getItemValue() {
        return this.szValue;
    }

    public void setItemName(String Name) {
        this.szItemName = Name;
    }

    public void setItemValue(String Value) {
        this.szValue = Value;
    }

    public String toString() {
        String strRet = "" + this.szItemName + "=" + this.szValue;
        return strRet;
    }
}
