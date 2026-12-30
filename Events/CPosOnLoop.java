package Events;

/* JADX INFO: loaded from: classes8.dex */
public class CPosOnLoop {
    private int STEP;
    public boolean m_bOR;
    private int m_length;
    public String m_name;
    public CEventGroup[] m_pointers;
    private int m_position;

    public CPosOnLoop() {
        this.m_bOR = false;
        this.STEP = 4;
    }

    public CPosOnLoop(String name) {
        this.m_bOR = false;
        this.STEP = 4;
        this.m_name = name;
        this.m_length = 1;
        this.m_position = 0;
        this.m_pointers = new CEventGroup[this.m_length + 1];
    }

    public void addOnLoop(CEventGroup evgPtr) {
        if (this.m_position >= this.m_length) {
            this.m_length += this.STEP;
            CEventGroup[] temp = new CEventGroup[this.m_length + 1];
            for (int n = 0; n < this.m_position + 1; n++) {
                temp[n] = this.m_pointers[n];
            }
            this.m_pointers = temp;
        }
        CEventGroup[] temp2 = this.m_pointers;
        int i = this.m_position;
        this.m_position = i + 1;
        temp2[i] = evgPtr;
        this.m_pointers[this.m_position] = null;
    }

    public boolean hasEvents() {
        return this.m_position != 0;
    }
}
