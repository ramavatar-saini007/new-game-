package Application;

import Banks.CSound;
import Banks.CSoundChannel;
import Banks.SoundPoolSounds;
import Runtime.Log;
import Runtime.MMFRuntime;
import android.content.pm.PackageManager;
import android.media.AudioAttributes;
import android.media.AudioManager;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class CSoundPlayer {
    public static final boolean ENABLED_AUDIOFOCUS = detectAudioFocus();
    public static final int NCHANNELS = 48;
    public static final int SNDF_LOADONCALL = 16;
    public static final int SNDF_PLAYFROMDISK = 32;
    public static final int STREAM_DELAY = 10;
    private boolean AudioFocus;
    public int actMediaSound;
    public int actSoundPool;
    public final CRunApp app;
    public AudioAttributes attributes;
    public AudioFocusFusion audioFocusFusion;
    protected AudioManager audioMgr;
    protected final CSoundChannel[] channels;
    public int maxMediaSound;
    public int maxSoundPool;
    public SoundPoolSounds soundPoolSound;
    protected ExecutorService threadPool;
    final boolean bOn = true;
    public boolean bMultipleSounds = true;
    private float mainVolume = 1.0f;
    private float mainPan = 0.0f;
    protected boolean threadDisposed = false;

    public void runBg(Runnable block) {
        try {
            this.threadPool.execute(block);
        } catch (Exception e) {
            Log.Log("Status " + this.threadDisposed + " Rejected ...");
        }
    }

    private boolean runBgBoolean(Callable<Boolean> block) {
        try {
            return ((Boolean) this.threadPool.submit(block).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e) {
            return false;
        }
    }

    private int runBgInteger(Callable<Integer> block) {
        try {
            return ((Integer) this.threadPool.submit(block).get()).intValue();
        } catch (InterruptedException | ExecutionException e) {
            return 0;
        }
    }

    private float runBgFloat(Callable<Float> block) {
        try {
            return ((Float) this.threadPool.submit(block).get()).floatValue();
        } catch (InterruptedException | ExecutionException e) {
            return 0.0f;
        }
    }

    public void setVolume(float volume) {
        if (volume > 1.0f) {
            volume = 1.0f;
        }
        if (volume < 0.0f) {
            volume = 0.0f;
        }
        if (volume == this.mainVolume) {
            return;
        }
        this.mainVolume = volume;
        for (CSoundChannel channel : this.channels) {
            if (channel.currentSound != null) {
                channel.currentSound.updateVolume(channel.currentSound.volume);
            }
        }
    }

    public float getVolume() {
        return this.mainVolume;
    }

    public void setPan(float pan) {
        if (pan > 1.0f) {
            pan = 1.0f;
        }
        if (pan < -1.0f) {
            pan = -1.0f;
        }
        this.mainPan = pan;
        for (CSoundChannel channel : this.channels) {
            if (channel.currentSound != null) {
                channel.currentSound.updatePan();
            }
        }
    }

    public float getPan() {
        return this.mainPan;
    }

    public CSoundPlayer(CRunApp a) {
        this.app = a;
        boolean hasLowLatencyFeature = MMFRuntime.inst.getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
        boolean hasAudioProFeature = MMFRuntime.inst.getPackageManager().hasSystemFeature("android.hardware.audio.pro");
        Log.Log("Device has Low latency: " + (hasLowLatencyFeature ? "yes" : "no"));
        Log.Log("Device has AudioPro: " + (hasAudioProFeature ? "yes" : "no"));
        String packageCodePath = MMFRuntime.inst.getPackageCodePath();
        Log.Log("Package code path: " + packageCodePath);
        this.attributes = null;
        this.attributes = new AudioAttributes.Builder().setUsage(14).setContentType(4).setLegacyStreamType(3).build();
        if (this.audioMgr == null) {
            this.audioMgr = (AudioManager) MMFRuntime.inst.getApplicationContext().getSystemService("audio");
        }
        Log.Log("Sample rate for device: " + this.audioMgr.getProperty("android.media.property.OUTPUT_SAMPLE_RATE"));
        if (ENABLED_AUDIOFOCUS) {
            this.audioFocusFusion = new AudioFocusFusion(MMFRuntime.inst, this.attributes);
            AudioFocusFusion.AudioFocusListener audioflistener = new AudioFocusFusion.AudioFocusListener() { // from class: Application.CSoundPlayer$$ExternalSyntheticLambda0
                @Override // Application.AudioFocusFusion.AudioFocusListener
                public final void callback(boolean z) {
                    this.f$0.m0lambda$new$0$ApplicationCSoundPlayer(z);
                }
            };
            this.audioFocusFusion.setAudioFocusListener(audioflistener);
            this.AudioFocus = this.audioFocusFusion.getAudioFocus();
            if (!this.AudioFocus) {
                this.AudioFocus = this.audioFocusFusion.requestAudioFocus();
            }
        } else {
            this.AudioFocus = true;
        }
        this.soundPoolSound = new SoundPoolSounds(this.app);
        this.channels = new CSoundChannel[48];
        for (int i = 0; i < this.channels.length; i++) {
            this.channels[i] = new CSoundChannel();
        }
        this.threadPool = new ThreadPoolExecutor(1, 48, 110L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque());
        getVolume();
    }

    /* JADX INFO: renamed from: lambda$new$0$Application-CSoundPlayer, reason: not valid java name */
    /* synthetic */ void m0lambda$new$0$ApplicationCSoundPlayer(boolean result) {
        this.AudioFocus = result;
    }

    public void play(short handle, int nLoops, int channel, boolean bPrio, int _volume, int _pan, int _freq) {
        boolean withChannel = channel != -1;
        CSound sound = this.app.soundBank.newSoundFromHandle(handle);
        if (sound == null) {
            return;
        }
        if (!this.bMultipleSounds) {
            channel = 0;
        }
        if (channel < 0) {
            int n = 0;
            while (n < 48 && (this.channels[n].currentSound != null || this.channels[n].locked)) {
                n++;
            }
            if (n == 48) {
                n = 0;
                while (n < 48 && (this.channels[n].locked || !this.channels[n].stop(false))) {
                    n++;
                }
            }
            channel = n;
        }
        if (channel < 0 || channel >= 48 || !this.channels[channel].stop(bPrio)) {
            return;
        }
        if (this.channels[channel].currentSound != null) {
            this.channels[channel].currentSound.release();
        }
        sound.setUninterruptible(bPrio);
        sound.setLoopCount(nLoops);
        this.channels[channel].currentSound = sound;
        if (_volume != -1) {
            this.channels[channel].volume = _volume / 100.0f;
            this.channels[channel].pan = _pan / 100.0f;
            this.channels[channel].frequency = _freq;
        } else if (!withChannel) {
            this.channels[channel].volume = 1.0f;
            this.channels[channel].pan = 0.0f;
            this.channels[channel].frequency = -1;
        }
        this.channels[channel].currentSound.setVolume(this.channels[channel].volume);
        this.channels[channel].currentSound.setPan(this.channels[channel].pan);
        if (this.channels[channel].frequency > 0) {
            this.channels[channel].currentSound.setPitch(this.channels[channel].frequency);
        }
        if (ENABLED_AUDIOFOCUS && !this.AudioFocus) {
            this.AudioFocus = this.audioFocusFusion.requestAudioFocus();
        }
        if (this.AudioFocus) {
            this.channels[channel].currentSound.start(channel);
        }
    }

    public void playFile(String filename, int nLoops, int channel, boolean bPrio, int _volume, int _pan, int _freq) {
        boolean withChannel = channel != -1;
        try {
            CSound sound = new CSound(this, filename);
            if (!this.bMultipleSounds) {
                channel = 0;
            }
            if (channel < 0) {
                int n = 0;
                while (n < 48 && (this.channels[n].currentSound != null || this.channels[n].locked)) {
                    n++;
                }
                if (n == 48) {
                    n = 0;
                    while (n < 48 && (this.channels[n].locked || !this.channels[n].stop(false))) {
                        n++;
                    }
                }
                channel = n;
            }
            if (channel < 0 || channel >= 48 || !this.channels[channel].stop(false)) {
                return;
            }
            this.channels[channel].currentSound = sound;
            sound.setUninterruptible(bPrio);
            sound.setLoopCount(nLoops);
            if (_volume != -1) {
                this.channels[channel].volume = _volume / 100.0f;
                this.channels[channel].pan = _pan / 100.0f;
                this.channels[channel].frequency = _freq;
            } else if (!withChannel) {
                this.channels[channel].volume = 1.0f;
                this.channels[channel].pan = 0.0f;
                this.channels[channel].frequency = -1;
            }
            this.channels[channel].currentSound.setVolume(this.channels[channel].volume);
            this.channels[channel].currentSound.setPan(this.channels[channel].pan);
            if (this.channels[channel].frequency > 0) {
                this.channels[channel].currentSound.setPitch(this.channels[channel].frequency);
            }
            if (ENABLED_AUDIOFOCUS && !this.AudioFocus) {
                this.AudioFocus = this.audioFocusFusion.requestAudioFocus();
            }
            if (this.AudioFocus) {
                this.channels[channel].currentSound.start(channel);
            }
        } catch (Throwable th) {
        }
    }

    public void setMultipleSounds(boolean bMultiple) {
        this.bMultipleSounds = bMultiple;
    }

    public void stopAllSounds() {
        for (CSoundChannel channel : this.channels) {
            if (channel.currentSound != null) {
                channel.stop(true);
            }
        }
    }

    public void release() {
        if (this.soundPoolSound != null) {
            this.soundPoolSound.release();
        }
        if (this.audioFocusFusion != null) {
            this.audioFocusFusion.abandonAudioFocus();
            this.audioFocusFusion.dispose();
        }
    }

    public void stop(short handle) {
        for (CSoundChannel channel : this.channels) {
            if (channel.currentSound != null && channel.currentSound.handle == handle) {
                channel.stop(true);
            }
        }
    }

    public boolean isSoundPlaying() {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null && this.channels[n].currentSound.isPlaying()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSamplePlaying(short handle) {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null && this.channels[n].currentSound.handle == handle && this.channels[n].currentSound.isPlaying()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSamplePaused(short handle) {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null && this.channels[n].currentSound.handle == handle && this.channels[n].currentSound.isPaused()) {
                return true;
            }
        }
        return false;
    }

    public boolean isChannelPlaying(int channel) {
        if (channel >= 0 && channel < 48 && this.channels[channel].currentSound != null) {
            return this.channels[channel].currentSound.isPlaying();
        }
        return false;
    }

    public boolean isChannelPaused(int channel) {
        if (channel >= 0 && channel < 48 && this.channels[channel].currentSound != null) {
            return this.channels[channel].currentSound.isPaused();
        }
        return false;
    }

    public void pause(short handle) {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null && this.channels[n].currentSound.handle == handle) {
                this.channels[n].currentSound.pause();
            }
        }
    }

    public void resume(short handle) {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null && this.channels[n].currentSound.handle == handle) {
                this.channels[n].currentSound.resume();
            }
        }
    }

    public void pause() {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null) {
                this.channels[n].currentSound.pause();
            }
        }
    }

    public void pause2() {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null) {
                this.channels[n].currentSound.pause2();
            }
        }
        if (ENABLED_AUDIOFOCUS && this.AudioFocus) {
            this.audioFocusFusion.abandonAudioFocus();
            this.AudioFocus = false;
        }
    }

    public void pauseAllChannels() {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null) {
                this.channels[n].currentSound.pause();
            }
        }
    }

    public void resume() {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null) {
                this.channels[n].currentSound.resume();
            }
        }
    }

    public void resume2() {
        if (ENABLED_AUDIOFOCUS && !this.AudioFocus) {
            this.AudioFocus = this.audioFocusFusion.requestAudioFocus();
        }
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null) {
                this.channels[n].currentSound.resume2();
            }
        }
    }

    public void resumeAllChannels() {
        if (ENABLED_AUDIOFOCUS && !this.AudioFocus) {
            this.AudioFocus = this.audioFocusFusion.requestAudioFocus();
        }
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null) {
                this.channels[n].currentSound.resume();
            }
        }
    }

    public void pauseChannel(int channel) {
        if (channel >= 0 && channel < 48 && this.channels[channel].currentSound != null) {
            this.channels[channel].currentSound.pause();
        }
    }

    public void stopChannel(int channel) {
        if (channel >= 0 && channel < 48) {
            this.channels[channel].stop(true);
        }
    }

    public void resumeChannel(int channel) {
        if (channel >= 0 && channel < 48 && this.channels[channel].currentSound != null) {
            this.channels[channel].currentSound.resume();
        }
    }

    public int getChannel(String name) {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null && name.contentEquals(this.channels[n].currentSound.soundName)) {
                return n;
            }
        }
        return -1;
    }

    public String getChannelSampleName(int channel) {
        if (channel < 0 || channel >= 48 || this.channels[channel].currentSound == null) {
            return "";
        }
        if (this.channels[channel].currentSound.isPlaying() || this.channels[channel].currentSound.isPaused()) {
            return this.channels[channel].currentSound.soundName;
        }
        return "";
    }

    public int getChannelDuration(int channel) {
        if (channel >= 0 && channel < 48 && this.channels[channel].currentSound != null) {
            return this.channels[channel].currentSound.getDuration();
        }
        return 0;
    }

    public int getSampleDuration(String name) {
        int channel = getChannel(name);
        if (channel >= 0) {
            return this.channels[channel].currentSound.getDuration();
        }
        return 0;
    }

    public void setPositionChannel(int channel, int pos) {
        if (channel >= 0 && channel < 48 && this.channels[channel].currentSound != null) {
            this.channels[channel].currentSound.setPosition(pos);
        }
    }

    public int getPositionChannel(int channel) {
        if (channel >= 0 && channel < 48 && this.channels[channel].currentSound != null) {
            return this.channels[channel].currentSound.getPosition();
        }
        return 0;
    }

    public int getSamplePosition(String name) {
        int channel = getChannel(name);
        if (channel >= 0) {
            return this.channels[channel].currentSound.getPosition();
        }
        return 0;
    }

    public void setFrequencyChannel(int channel, int frequency) {
        if (channel >= 0 && channel < 48) {
            this.channels[channel].frequency = frequency;
            if (this.channels[channel].currentSound != null) {
                this.channels[channel].currentSound.frequency = frequency;
                this.channels[channel].currentSound.updatePitch();
            }
        }
    }

    public void setVolumeChannel(int channel, float volume) {
        if (channel >= 0 && channel < 48) {
            this.channels[channel].volume = Math.max(0.0f, Math.min(1.0f, volume));
            if (this.channels[channel].currentSound != null) {
                this.channels[channel].currentSound.updateVolume(this.channels[channel].volume);
            }
        }
    }

    public float getVolumeChannel(int channel) {
        if (channel >= 0 && channel < 48) {
            return this.channels[channel].volume;
        }
        return 0.0f;
    }

    public float getSampleVolume(String name) {
        int channel = getChannel(name);
        if (channel >= 0) {
            return this.channels[channel].currentSound.volume;
        }
        return 0.0f;
    }

    public void setPanChannel(int channel, float pan) {
        if (channel >= 0 && channel < 48) {
            float pan2 = Math.max(-1.0f, Math.min(1.0f, pan));
            this.channels[channel].pan = pan2;
            if (this.channels[channel].currentSound != null) {
                this.channels[channel].currentSound.pan = pan2;
                this.channels[channel].currentSound.updatePan();
            }
        }
    }

    public float getPanChannel(int channel) {
        if (channel >= 0 && channel < 48) {
            return this.channels[channel].pan;
        }
        return 0.0f;
    }

    public float getSamplePan(String name) {
        int channel = getChannel(name);
        if (channel >= 0) {
            if (this.channels[channel].currentSound != null) {
                return this.channels[channel].currentSound.pan;
            }
            return this.channels[channel].pan;
        }
        return 0.0f;
    }

    public void setPosition(short handle, int pos) {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null && this.channels[n].currentSound.handle == handle) {
                this.channels[n].currentSound.setPosition(pos);
            }
        }
    }

    public void setVolume(short handle, float volume) {
        float clampedVolume = Math.max(0.0f, Math.min(1.0f, volume));
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null && this.channels[n].currentSound.handle == handle) {
                this.channels[n].currentSound.volume = clampedVolume;
                this.channels[n].currentSound.updateVolume(clampedVolume);
            }
        }
    }

    public void setFrequency(short handle, int frequency) {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null && this.channels[n].currentSound.handle == handle) {
                this.channels[n].currentSound.frequency = frequency;
                this.channels[n].frequency = frequency;
                this.channels[n].currentSound.updatePitch();
            }
        }
    }

    public int getFrequency(int channel) {
        if (channel >= 0 && channel < 48) {
            if (this.channels[channel].frequency > 0) {
                return this.channels[channel].frequency;
            }
            if (this.channels[channel].currentSound != null) {
                return this.channels[channel].currentSound.frequency;
            }
            return 0;
        }
        return 0;
    }

    public int getSampleFrequency(String name) {
        int channel = getChannel(name);
        if (channel >= 0 && this.channels[channel].currentSound != null) {
            return this.channels[channel].currentSound.frequency;
        }
        return 0;
    }

    public void setPan(short handle, float pan) {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound != null && this.channels[n].currentSound.handle == handle) {
                pan = Math.max(-1.0f, Math.min(1.0f, pan));
                this.channels[n].currentSound.pan = pan;
                this.channels[n].currentSound.updatePan();
            }
        }
    }

    public void removeSound(CSound sound) {
        for (int n = 0; n < 48; n++) {
            if (this.channels[n].currentSound == sound) {
                this.channels[n].stop(true);
                return;
            }
        }
    }

    public void removeChannel(int channel) {
        if (channel >= 0 && channel < 48) {
            this.channels[channel].stop(true);
        }
    }

    public void lockChannel(int channel) {
        if (channel >= 0 && channel < 48) {
            this.channels[channel].locked = true;
        }
    }

    public void unlockChannel(int channel) {
        if (channel >= 0 && channel < 48) {
            this.channels[channel].locked = false;
        }
    }

    public void tick() {
        for (int i = 0; i < 48; i++) {
            if (this.channels[i].currentSound != null) {
                this.channels[i].currentSound.tick();
            }
        }
    }

    public void dispose() {
        this.threadPool.shutdown();
        this.threadDisposed = true;
    }

    private static boolean detectAudioFocus() {
        PackageManager pm = MMFRuntime.inst.getPackageManager();
        if (pm.hasSystemFeature("android.hardware.type.pc") || pm.hasSystemFeature("org.chromium.arc") || pm.hasSystemFeature("org.chromium.arc.device_management")) {
            return false;
        }
        return MMFRuntime.inst.getResourceID("bool/AUDIO_FOCUS") == 0 || MMFRuntime.inst.getResources().getBoolean(MMFRuntime.inst.getResourceID("bool/AUDIO_FOCUS"));
    }
}
