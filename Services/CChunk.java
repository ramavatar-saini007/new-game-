package Services;

/* JADX INFO: loaded from: classes7.dex */
public class CChunk {
    public static short CHUNK_LAST = 32639;
    public short chID = 0;
    public short chFlags = 0;
    public int chSize = 0;

    public short readHeader(CFile file) {
        this.chID = file.readAShort();
        this.chFlags = file.readAShort();
        this.chSize = file.readAInt();
        return this.chID;
    }

    public void skipChunk(CFile file) {
        file.skipBytes(this.chSize);
    }
}
