package Banks;

import Application.CRunApp;
import Runtime.MMFRuntime;
import Runtime.SurfaceView;
import Services.CFile;
import Services.CServices;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class CImageBank implements IEnum {
    public final CRunApp app;
    private final Object bankLock = new Object();
    int bankSize;
    CFile file;
    public ArrayList<BankSlot> images;

    public class BankSlot {
        public boolean antialiased;
        public int dataOffset;
        public int handle;
        public CImageInfo info_backup;
        public boolean ispremultiply;
        public Bitmap source;
        public BankImage texture;
        public int useCount;
        public int useCountCopy;

        public BankSlot(int handle) {
            this.ispremultiply = (MMFRuntime.inst.app.hdr2Options2 & 8) != 0;
            this.handle = handle;
            this.useCount = 0;
            this.dataOffset = -1;
            this.useCountCopy = 0;
            this.source = null;
        }

        public void uploadTexture() {
            if (this.texture != null) {
                return;
            }
            if (this.dataOffset != -1) {
                CImageBank.this.file.seek(this.dataOffset);
                this.texture = CImageBank.this.new BankImage(this, CImageBank.this.file);
                if (this.info_backup != null) {
                    this.texture.setXAP(this.info_backup.xAP);
                    this.texture.setYAP(this.info_backup.yAP);
                    this.texture.setXSpot(this.info_backup.xSpot);
                    this.texture.setYSpot(this.info_backup.ySpot);
                    this.texture.setResampling(this.info_backup.antialias);
                    this.info_backup = null;
                    return;
                }
                return;
            }
            if (this.source != null) {
                this.texture = CImageBank.this.new BankImage(this, CServices.getBitmapPixels(this.source), this.info_backup.xSpot, this.info_backup.ySpot, this.info_backup.xAP, this.info_backup.yAP, this.source.getWidth(), this.source.getHeight());
            }
        }
    }

    class BankImage extends CImage {
        public BankSlot slot;

        public BankImage(BankSlot slot, CFile file) {
            this.slot = slot;
            allocNative4(file, this.slot.ispremultiply, SurfaceView.ES);
        }

        public BankImage(BankSlot slot, int[] img, int xSpot, int ySpot, int xAP, int yAP, int width, int height) {
            this.slot = slot;
            allocNative2(slot.handle, img, xSpot, ySpot, xAP, yAP, width, height, SurfaceView.ES);
        }

        @Override // Banks.CImage
        public void onDestroy() {
            try {
                CImageInfo info = new CImageInfo();
                info.xAP = getXAP();
                info.yAP = getYAP();
                info.xSpot = getXSpot();
                info.ySpot = getYSpot();
                info.antialias = getResampling();
                this.slot.info_backup = info;
            } finally {
                this.slot.texture = null;
            }
        }
    }

    public CImage getImageFromHandle(int handle) {
        BankSlot slot;
        BankImage bankImage;
        if (handle < 0 || handle >= this.images.size() || (slot = this.images.get(handle)) == null) {
            return null;
        }
        synchronized (this.bankLock) {
            slot.uploadTexture();
            bankImage = slot.texture;
        }
        return bankImage;
    }

    public boolean removeImageWithHandle(int handle) {
        BankSlot slot;
        if (handle >= 0 && handle < this.images.size() && (slot = this.images.get(handle)) != null && slot.useCount != 0) {
            slot.useCount--;
            if (slot.useCount == 0 && slot.texture != null) {
                if (slot.source != null) {
                    slot.source.recycle();
                    slot.source = null;
                }
                slot.texture.destroy();
                return slot.texture == null;
            }
        }
        return false;
    }

    public CImageBank(CRunApp a) {
        this.app = a;
    }

    public void preLoad(CFile f) {
        this.file = f;
        int nMaxHandle = this.file.readAUnsignedShort();
        this.images = new ArrayList<>(nMaxHandle);
        for (int i = 0; i < nMaxHandle; i++) {
            this.images.add(new BankSlot(i));
        }
        this.bankSize = nMaxHandle;
        int nImg = this.file.readAUnsignedShort();
        for (int n = 0; n < nImg; n++) {
            int offset = this.file.getFilePointer();
            int handle = this.file.readImageHandle();
            this.images.get(handle).dataOffset = offset;
            this.file.skipBytes(16);
            this.file.skipBytes(this.file.readAInt());
        }
        Log.v("Bank Image slot", "preloaded ...");
        this.bankSize = nImg;
    }

    @Override // Banks.IEnum
    public int enumerate(int handle) {
        if (handle < 0 || handle >= this.images.size()) {
            return -1;
        }
        this.images.get(handle).useCount++;
        return handle;
    }

    public void resetToLoad() {
        for (BankSlot b : this.images) {
            b.useCount = 0;
            b.useCountCopy = 0;
        }
    }

    public void copyUseCount() {
        for (BankSlot b : this.images) {
            b.useCountCopy = b.useCount;
        }
    }

    public void load() {
        for (BankSlot slot : this.images) {
            if (slot != null) {
                if (slot.useCount != 0) {
                    slot.uploadTexture();
                } else {
                    if (slot.texture != null && slot.dataOffset != -1) {
                        slot.texture.destroy();
                    }
                    if (slot.source != null) {
                        if (slot.texture != null) {
                            slot.texture.destroy();
                        }
                        slot.source.recycle();
                        slot.source = null;
                    }
                }
            }
        }
    }

    public void loadUnloaded() {
        for (BankSlot slot : this.images) {
            if (slot != null && slot.useCount > slot.useCountCopy && slot.texture == null && slot.dataOffset != -1) {
                slot.uploadTexture();
                slot.useCountCopy = slot.useCount;
            }
        }
    }

    public void unloadLoaded() {
        int discardCount;
        for (BankSlot slot : this.images) {
            if (slot != null && (discardCount = slot.useCount - slot.useCountCopy) != 0) {
                slot.useCount = slot.useCountCopy - discardCount;
                slot.useCountCopy = slot.useCount;
                if (slot.useCount == 0 && slot.texture != null) {
                    slot.texture.destroy();
                }
            }
        }
    }

    public int addImage(Bitmap img, short xSpot, short ySpot, short xAP, short yAP, boolean antialiased_flag) {
        BankSlot slot = new BankSlot(this.images.size());
        this.images.add(slot);
        slot.dataOffset = -1;
        slot.source = img;
        slot.useCount++;
        slot.texture = new BankImage(slot, CServices.getBitmapPixels(img), xSpot, ySpot, xAP, yAP, img.getWidth(), img.getHeight());
        slot.antialiased = antialiased_flag;
        slot.texture.setResampling(antialiased_flag);
        return slot.handle;
    }

    public void loadImageList(int[] handles, boolean antialiasFlag) {
        BankSlot slot;
        if (handles == null || this.images == null) {
            return;
        }
        for (int handle : handles) {
            if (handle >= 0 && handle < this.images.size() && (slot = this.images.get(handle)) != null) {
                synchronized (this.bankLock) {
                    slot.useCount++;
                    if (slot.texture == null && slot.dataOffset != -1) {
                        try {
                            this.file.seek(slot.dataOffset);
                            slot.antialiased = antialiasFlag;
                            slot.texture = new BankImage(slot, this.file);
                            slot.texture.setResampling(antialiasFlag);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    public void loadImageByHandle(int handle, boolean antialiasFlag) {
        BankSlot slot;
        if (handle < 0 || handle >= this.images.size() || (slot = this.images.get(handle)) == null) {
            return;
        }
        synchronized (this.bankLock) {
            slot.useCount++;
            if (slot.texture == null && slot.dataOffset != -1) {
                try {
                    this.file.seek(slot.dataOffset);
                    slot.antialiased = antialiasFlag;
                    slot.texture = new BankImage(slot, this.file);
                    slot.texture.setResampling(antialiasFlag);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public CImageInfo getImageInfoEx(int nImage, float nAngle, float fScaleX, float fScaleY) {
        BankSlot slot;
        if (nImage >= this.images.size() || nImage < 0 || (slot = this.images.get(nImage)) == null) {
            return null;
        }
        CImage image = slot.texture;
        if (image == null) {
            if (slot.useCount == 0) {
                return null;
            }
            slot.uploadTexture();
            image = slot.texture;
            if (image == null) {
                return null;
            }
        }
        CImageInfo info = new CImageInfo();
        image.getInfo(info, Math.round(nAngle), fScaleX, fScaleY);
        return info;
    }

    public boolean getImageInfoEx2(CImageInfo info, int nImage, float nAngle, float fScaleX, float fScaleY) {
        BankSlot slot;
        if (nImage >= this.images.size() || nImage < 0 || (slot = this.images.get(nImage)) == null) {
            return false;
        }
        CImage image = slot.texture;
        if (image == null) {
            if (slot.useCount == 0) {
                return false;
            }
            slot.uploadTexture();
            image = slot.texture;
            if (image == null) {
                return false;
            }
        }
        image.getInfo(info, Math.round(nAngle), fScaleX, fScaleY);
        return true;
    }
}
