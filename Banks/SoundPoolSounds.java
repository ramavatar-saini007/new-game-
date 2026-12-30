package Banks;

import Application.CRunApp;
import Runtime.Log;
import Runtime.MMFRuntime;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.SoundPool;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class SoundPoolSounds {
    private static Map<Integer, OnLoadCompleteCallback> mHandleToCallbackMap;
    private final CRunApp app;
    private Map<Integer, Integer> mHandleToSoundIdMap;
    private SoundPool mSoundPool;
    private int nSounds;
    private long startPreLoad;

    public interface OnLoadCompleteCallback {
        void onLoadComplete(int i, int i2);
    }

    static /* synthetic */ int access$310(SoundPoolSounds x0) {
        int i = x0.nSounds;
        x0.nSounds = i - 1;
        return i;
    }

    public SoundPoolSounds(CRunApp a) {
        this.app = a;
    }

    protected void createSoundPoolWithBuilder(AudioAttributes attributes, int max_stream) {
        this.mSoundPool = new SoundPool.Builder().setAudioAttributes(attributes).setMaxStreams(max_stream).build();
    }

    protected void createSoundPoolWithConstructor(int max_stream) {
        this.mSoundPool = new SoundPool(max_stream, 3, 0);
    }

    public SoundPool getSoundPool() {
        return this.mSoundPool;
    }

    public void startPoolSound(AudioAttributes attributes, int max_sounds) {
        if (this.mSoundPool != null) {
            this.mSoundPool.release();
        }
        createSoundPoolWithBuilder(attributes, max_sounds);
        if (this.mSoundPool == null) {
            throw new RuntimeException("Audio: failed to create SoundPool");
        }
        this.mHandleToSoundIdMap = new HashMap(max_sounds);
        mHandleToCallbackMap = new HashMap(max_sounds);
        this.nSounds = 0;
        this.app.allSoundsPreLoaded = false;
        this.mSoundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: Banks.SoundPoolSounds.1
            @Override // android.media.SoundPool.OnLoadCompleteListener
            public void onLoadComplete(SoundPool soundPool, int soundId, int status) {
                OnLoadCompleteCallback callback;
                if (status == 0) {
                    if (!SoundPoolSounds.this.app.WAIT4ALL) {
                        int handle = SoundPoolSounds.this.toHandle(soundId);
                        if (handle != -1 && (callback = (OnLoadCompleteCallback) SoundPoolSounds.mHandleToCallbackMap.get(Integer.valueOf(handle))) != null) {
                            callback.onLoadComplete(handle, soundId);
                            SoundPoolSounds.mHandleToCallbackMap.remove(Integer.valueOf(handle));
                            return;
                        }
                        return;
                    }
                    SoundPoolSounds.access$310(SoundPoolSounds.this);
                    if (SoundPoolSounds.this.nSounds <= 0) {
                        SoundPoolSounds.this.app.allSoundsPreLoaded = true;
                        if (MMFRuntime.inst.app != null && MMFRuntime.inst.app.frame != null) {
                            Log.Log("All loaded in frame: " + MMFRuntime.inst.app.frame.frame_number + " and took: " + (System.currentTimeMillis() - SoundPoolSounds.this.startPreLoad) + " (msecs) ...");
                            return;
                        }
                        return;
                    }
                    return;
                }
                Log.Log("A preload sound with ID: " + soundId + " failed to preload ...");
            }
        });
    }

    public void setStartTime() {
        this.startPreLoad = System.currentTimeMillis();
    }

    public void initPreLoad(int pendingSounds) {
        this.app.allSoundsPreLoaded = !this.app.WAIT4ALL || pendingSounds == 0;
        this.nSounds = pendingSounds;
        if (this.app.WAIT4ALL && pendingSounds == 0) {
            Log.Log("All loaded in frame: " + MMFRuntime.inst.app.frame.frame_number + " and took: " + (System.currentTimeMillis() - this.startPreLoad) + " (msecs) ...");
        }
    }

    public int load(int handle, int priority, OnLoadCompleteCallback callback) {
        AssetFileDescriptor fd = null;
        int soundId = -1;
        try {
            if (MMFRuntime.inst.assetsAvailable) {
                fd = MMFRuntime.inst.getSoundFromAssets(String.format(Locale.US, "s%04d", Integer.valueOf(handle)));
            } else if (MMFRuntime.inst.obbAvailable) {
                fd = MMFRuntime.inst.getSoundFromOBB(String.format(Locale.US, "res/raw/s%04d", Integer.valueOf(handle)));
            }
            if (fd == null) {
                fd = MMFRuntime.inst.getResources().openRawResourceFd(MMFRuntime.inst.getResourceID(String.format(Locale.US, "raw/s%04d", Integer.valueOf(handle))));
            }
            soundId = this.mSoundPool.load(fd, priority);
            fd.close();
            this.mHandleToSoundIdMap.put(Integer.valueOf(handle), Integer.valueOf(soundId));
            if (!this.app.WAIT4ALL && callback != null) {
                mHandleToCallbackMap.put(Integer.valueOf(handle), callback);
            }
        } catch (Throwable th) {
            Log.Log("Error during load ...");
        }
        return soundId;
    }

    public void setOnLoadListener(int handle, OnLoadCompleteCallback callback) {
        mHandleToCallbackMap.put(Integer.valueOf(handle), callback);
    }

    public void unload(int soundID) {
        if (this.mSoundPool == null) {
            return;
        }
        this.mSoundPool.unload(soundID);
    }

    public void release() {
        if (this.mSoundPool != null) {
            this.mSoundPool.release();
        }
        this.mSoundPool = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int toHandle(int soundId) {
        for (Map.Entry<Integer, Integer> handleId : this.mHandleToSoundIdMap.entrySet()) {
            if (handleId.getValue().intValue() == soundId) {
                return handleId.getKey().intValue();
            }
        }
        return -1;
    }
}
