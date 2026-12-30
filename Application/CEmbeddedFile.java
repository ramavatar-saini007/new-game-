package Application;

import Runtime.MMFRuntime;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class CEmbeddedFile {
    CRunApp app;
    public String extractedTo;
    int length;
    long offset;
    String path;

    public CEmbeddedFile(CRunApp a) {
        this.app = a;
    }

    public void preLoad() {
        short l = this.app.file.readAShort();
        this.path = this.app.file.readAString(l);
        this.length = this.app.file.readAInt();
        this.offset = this.app.file.getFilePointer();
        this.app.file.skipBytes(this.length);
    }

    public String getPath() {
        return this.path;
    }

    public int getLength() {
        return this.length;
    }

    public InputStream getInputStream() {
        this.app.file.seek(this.offset);
        return this.app.file.getInputStream(this.length);
    }

    public void extract() {
        String filename = "mmf-" + this.offset + ".tmp";
        MMFRuntime.inst.inputStreamToFile(getInputStream(), filename);
        this.extractedTo = MMFRuntime.inst.getFilesDir() + "/" + filename;
    }

    public void deleteExtracted() {
        MMFRuntime.inst.deleteFile(this.extractedTo.substring(this.extractedTo.lastIndexOf("/") + 1));
    }
}
