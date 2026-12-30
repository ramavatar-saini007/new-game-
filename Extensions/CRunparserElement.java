package Extensions;

/* JADX INFO: loaded from: classes13.dex */
public class CRunparserElement {
    int endIndex;
    int index;
    String text;

    public CRunparserElement(String text, int index) {
        this.text = text;
        this.index = index;
        this.endIndex = this.text.length() + index;
    }
}
