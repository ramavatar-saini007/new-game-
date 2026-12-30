package Services;

import Runtime.Log;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes7.dex */
public class INIgroups {
    private String GroupName;
    private ItemInsensitiveMap mItems = new ItemInsensitiveMap();

    public INIgroups(String Group) {
        this.GroupName = Group;
    }

    public String getGroup() {
        return this.GroupName;
    }

    public void setGroup(String Group) {
        this.GroupName = Group;
    }

    public void removeItem(String Item) {
        if (this.mItems != null && this.mItems.containsKey(Item)) {
            this.mItems.remove(Item);
        }
    }

    public void delItemsGroup() {
        if (this.mItems != null) {
            this.mItems.clear();
        }
    }

    public void setItem(String Item, String Value) {
        if (this.mItems != null) {
            this.mItems.put(Item, new INIitems(Item, Value));
        }
    }

    public Map<String, INIitems> getItems() {
        return Collections.unmodifiableMap(this.mItems);
    }

    public String[] getItemNames() {
        String[] strArray = null;
        int iCntr = 0;
        try {
            if (this.mItems.size() > 0) {
                strArray = new String[this.mItems.size()];
                Iterator<String> iterator = this.mItems.keySet().iterator();
                while (iterator.hasNext()) {
                    strArray[iCntr] = iterator.next();
                    iCntr++;
                }
            }
            return strArray;
        } catch (NoSuchElementException e) {
            Log.Log("No such element error ...");
            return null;
        }
    }

    public INIitems getItem(String Item) {
        if (!this.mItems.containsKey(Item)) {
            return null;
        }
        INIitems iniItem = this.mItems.get(Item);
        return iniItem;
    }

    public String toString() {
        StringBuffer strBuf = new StringBuffer();
        if (this.GroupName == null) {
            return null;
        }
        strBuf.append("[" + this.GroupName + "]\r\n");
        Set<String> colKeys = this.mItems.keySet();
        if (colKeys != null) {
            Iterator<String> iterator = colKeys.iterator();
            if (iterator != null) {
                while (iterator.hasNext()) {
                    INIitems iniItem = this.mItems.get(iterator.next());
                    strBuf.append(iniItem.toString());
                    strBuf.append(IOUtils.LINE_SEPARATOR_WINDOWS);
                }
            }
        }
        String strRet = strBuf.toString();
        return strRet;
    }

    private class ItemInsensitiveMap extends LinkedHashMap<String, INIitems> {
        private ItemInsensitiveMap() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public INIitems put(String key, INIitems items) {
            return (INIitems) super.put(key.toLowerCase(), items);
        }

        public INIitems remove(String key) {
            return (INIitems) super.remove((Object) key.toLowerCase());
        }

        public INIitems get(String key) {
            return (INIitems) super.get((Object) key.toLowerCase());
        }

        public boolean containsKey(String key) {
            return super.containsKey((Object) key.toLowerCase());
        }
    }
}
