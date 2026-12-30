package Services;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class CArrayList<T> extends ArrayList<T> {
    private static final long serialVersionUID = 12346573489L;

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T get(int i) {
        try {
            return (T) super.get(i);
        } catch (IndexOutOfBoundsException e) {
            return null;
        }
    }

    public void setAtGrow(int index, T value) {
        ensureCapacity(index + 1);
        while (size() <= index) {
            add(null);
        }
        set(index, value);
    }
}
