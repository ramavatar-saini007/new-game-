package Banks;

import Application.CRunApp;
import Application.CSoundPlayer;
import Runtime.Log;
import Runtime.MMFRuntime;
import android.media.SoundPool;
import android.os.Handler;

/* JADX INFO: loaded from: classes9.dex */
public class CSound {
    public CRunApp application;
    private int assignedChannel;
    protected boolean bGPaused;
    protected boolean bLoaded;
    protected boolean bPaused;
    protected boolean bPlaying;
    protected boolean bPrepared;
    protected boolean bToPlay;
    public boolean bUninterruptible;
    private final String filename;
    public int flags;
    public int frequency;
    public short handle;
    public float leftVolume;
    public int length;
    private long loadTime;
    private final Handler mHandlerOffPool;
    private SoundPool mSoundPool;
    public MediaSound mediaSound;
    private int mode;
    public int nLoops;
    public int origFrequency;
    public float pan;
    private final Runnable poolKiller;
    public int position;
    public boolean ready;
    public float rightVolume;
    public final CSoundPlayer sPlayer;
    private final Runnable setPostKiller;
    public int soundID;
    public String soundName;
    public final SoundPoolSounds.OnLoadCompleteCallback soundPoolLoadListener;
    public long streamAtPause;
    public long streamAtStart;
    public long streamDuration;
    public int streamID;
    public float streamRate;
    public float volume;

    /* JADX INFO: renamed from: Banks.CSound$3, reason: invalid class name */
    class AnonymousClass3 implements SoundPoolSounds.OnLoadCompleteCallback {
        AnonymousClass3() {
        }

        @Override // Banks.SoundPoolSounds.OnLoadCompleteCallback
        public void onLoadComplete(int handle, int soundId) {
            if (soundId == CSound.this.soundID) {
                Log.Log("Loaded Id: " + soundId + " and took: " + (System.currentTimeMillis() - CSound.this.loadTime) + " msecs");
                if (CSound.this.streamID <= 0 && !CSound.this.bLoaded && CSound.this.bToPlay) {
                    final float[] volumes = CSound.this.getVolumes(CSound.this.volume);
                    CSound.this.bLoaded = true;
                    CSound.this.bToPlay = false;
                    CSound.this.streamRate = CSound.this.getRate();
                    CSound.this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$3$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m20lambda$onLoadComplete$0$BanksCSound$3(volumes);
                        }
                    });
                }
            }
        }

        /* JADX INFO: renamed from: lambda$onLoadComplete$0$Banks-CSound$3, reason: not valid java name */
        /* synthetic */ void m20lambda$onLoadComplete$0$BanksCSound$3(float[] volumes) {
            CSound.this.streamID = CSound.this.mSoundPool.play(CSound.this.soundID, volumes[0], volumes[1], 1, CSound.this.nLoops <= 0 ? -1 : CSound.this.nLoops - 1, CSound.this.streamRate);
            CSound.this.setPostKiller.run();
            CSound.this.streamAtStart = CSound.this.nLoops == 0 ? -1L : System.currentTimeMillis();
            CSound.this.streamAtPause = CSound.this.nLoops == 0 ? -1 : 0;
            if (CSound.this.bPaused && CSound.this.streamID > 0) {
                CSound.this.mSoundPool.pause(CSound.this.streamID);
            }
        }
    }

    public float[] getVolumes(float sVolume) {
        float[] volumes = new float[2];
        float volume = this.sPlayer.getVolume() * sVolume;
        float pan = this.sPlayer.getPan() + this.pan;
        if (pan != 0.0f) {
            float leftMod = 1.0f;
            float pan2 = Math.min(1.0f, Math.max(-1.0f, pan));
            if (pan2 >= 0.0f) {
                leftMod = 1.0f - pan2;
            }
            float rightMod = pan2 <= 0.0f ? 1.0f - (-pan2) : 1.0f;
            volumes[0] = (float) (((double) volume) * Math.pow(leftMod, 2.71d));
            volumes[1] = (float) (((double) volume) * Math.pow(rightMod, 2.71d));
        } else {
            volumes[0] = volume;
            volumes[1] = volume;
        }
        this.volume = sVolume;
        this.leftVolume = volumes[0];
        this.rightVolume = volumes[1];
        return volumes;
    }

    public float getRate() {
        if (this.frequency <= 0) {
            return 1.0f;
        }
        float rate = this.frequency / this.origFrequency;
        if (rate < 0.5d) {
            rate = 0.5f;
        }
        if (rate > 2.0d) {
            return 2.0f;
        }
        return rate;
    }

    public void setVolume(float volume) {
        Log_DEBUG("Setting volume to : " + volume + " channel: " + (this.assignedChannel + 1));
        this.volume = volume;
    }

    public void setPan(float pan) {
        Log_DEBUG("Setting pan to : " + pan + " channel: " + (this.assignedChannel + 1));
        this.pan = pan;
    }

    public void setPitch(int frequency) {
        Log_DEBUG("Setting frequency to : " + frequency + " channel: " + (this.assignedChannel + 1));
        this.frequency = frequency;
    }

    public void updatePan() {
        final float[] volumes = getVolumes(this.volume);
        Log_DEBUG("Updating pan - soundPool volume to : left: " + volumes[0] + " right: " + volumes[1] + " on channel:" + (this.assignedChannel + 1));
        if (this.soundID == -1) {
            if (this.mediaSound != null) {
                this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m15lambda$updatePan$0$BanksCSound(volumes);
                    }
                });
            }
        } else if ((this.flags & 255) == 0) {
            this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m16lambda$updatePan$1$BanksCSound(volumes);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$updatePan$0$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m15lambda$updatePan$0$BanksCSound(float[] volumes) {
        this.mediaSound.setVolume(volumes);
    }

    /* JADX INFO: renamed from: lambda$updatePan$1$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m16lambda$updatePan$1$BanksCSound(float[] volumes) {
        this.mSoundPool.setVolume(this.streamID, volumes[0], volumes[1]);
    }

    public void updatePitch() {
        if (this.soundID != -1 && (this.flags & 255) == 0) {
            Log_DEBUG("Updating soundPool Pitch to : " + this.frequency);
            final float newRate = getRate();
            this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m17lambda$updatePitch$2$BanksCSound(newRate);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$updatePitch$2$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m17lambda$updatePitch$2$BanksCSound(float newRate) {
        if (this.streamAtStart != -1) {
            this.streamDuration = (long) (((1.0f / this.streamRate) * ((this.streamAtStart - (((long) this.length) * ((long) this.nLoops))) + 10)) / newRate);
        }
        this.streamRate = newRate;
        if (this.streamID != -1) {
            this.mSoundPool.setRate(this.streamID, newRate);
        }
        if (this.bPlaying) {
            this.setPostKiller.run();
        }
    }

    public void updateVolume(float volume) {
        final float[] volumes = getVolumes(volume);
        if (this.soundID == -1) {
            if (this.mediaSound != null) {
                this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m18lambda$updateVolume$3$BanksCSound(volumes);
                    }
                });
            }
        } else if ((this.flags & 255) == 0 && this.bPlaying && this.streamID != -1) {
            this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m19lambda$updateVolume$4$BanksCSound(volumes);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$updateVolume$3$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m18lambda$updateVolume$3$BanksCSound(float[] volumes) {
        this.mediaSound.setVolume(volumes);
    }

    /* JADX INFO: renamed from: lambda$updateVolume$4$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m19lambda$updateVolume$4$BanksCSound(float[] volumes) {
        this.mSoundPool.setVolume(this.streamID, volumes[0], volumes[1]);
    }

    public CSound(CSoundPlayer p, String name, short handle, int soundID, int frequency, int length, int flags) {
        this.handle = (short) -1;
        this.bUninterruptible = false;
        this.mediaSound = null;
        this.soundID = -1;
        this.assignedChannel = -1;
        this.streamID = -1;
        this.nLoops = 1;
        this.volume = 1.0f;
        this.pan = 0.0f;
        this.leftVolume = 1.0f;
        this.rightVolume = 1.0f;
        this.origFrequency = -1;
        this.frequency = -1;
        this.poolKiller = new Runnable() { // from class: Banks.CSound.1
            @Override // java.lang.Runnable
            public void run() {
                CSound.this.tick();
                CSound.this.bPlaying = false;
            }
        };
        this.setPostKiller = new Runnable() { // from class: Banks.CSound.2
            @Override // java.lang.Runnable
            public void run() {
                CSound.this.mHandlerOffPool.removeCallbacks(CSound.this.poolKiller);
                if (CSound.this.nLoops > 0) {
                    CSound.this.streamDuration = Math.round((1.0f / CSound.this.streamRate) * ((CSound.this.length * CSound.this.nLoops) + 10));
                } else {
                    CSound.this.streamDuration = 2147483647L;
                }
                CSound.this.mHandlerOffPool.postDelayed(CSound.this.poolKiller, CSound.this.streamDuration);
            }
        };
        this.soundPoolLoadListener = new AnonymousClass3();
        this.sPlayer = p;
        this.soundID = soundID;
        this.ready = false;
        this.length = length;
        this.volume = 1.0f;
        this.pan = 0.0f;
        this.frequency = frequency;
        this.origFrequency = frequency;
        this.handle = handle;
        this.soundName = name;
        this.flags = flags;
        this.assignedChannel = -1;
        this.filename = null;
        this.mHandlerOffPool = new Handler();
        initSoundsFlags();
    }

    public CSound(CSound sound) {
        this.handle = (short) -1;
        this.bUninterruptible = false;
        this.mediaSound = null;
        this.soundID = -1;
        this.assignedChannel = -1;
        this.streamID = -1;
        this.nLoops = 1;
        this.volume = 1.0f;
        this.pan = 0.0f;
        this.leftVolume = 1.0f;
        this.rightVolume = 1.0f;
        this.origFrequency = -1;
        this.frequency = -1;
        this.poolKiller = new Runnable() { // from class: Banks.CSound.1
            @Override // java.lang.Runnable
            public void run() {
                CSound.this.tick();
                CSound.this.bPlaying = false;
            }
        };
        this.setPostKiller = new Runnable() { // from class: Banks.CSound.2
            @Override // java.lang.Runnable
            public void run() {
                CSound.this.mHandlerOffPool.removeCallbacks(CSound.this.poolKiller);
                if (CSound.this.nLoops > 0) {
                    CSound.this.streamDuration = Math.round((1.0f / CSound.this.streamRate) * ((CSound.this.length * CSound.this.nLoops) + 10));
                } else {
                    CSound.this.streamDuration = 2147483647L;
                }
                CSound.this.mHandlerOffPool.postDelayed(CSound.this.poolKiller, CSound.this.streamDuration);
            }
        };
        this.soundPoolLoadListener = new AnonymousClass3();
        this.sPlayer = sound.sPlayer;
        this.nLoops = sound.nLoops;
        this.soundID = sound.soundID;
        this.ready = sound.ready;
        this.volume = sound.volume;
        this.pan = sound.pan;
        this.frequency = sound.frequency;
        this.origFrequency = sound.origFrequency;
        this.length = sound.length;
        this.soundName = sound.soundName;
        this.flags = sound.flags;
        this.bUninterruptible = sound.bUninterruptible;
        this.handle = sound.handle;
        this.loadTime = sound.loadTime;
        this.mode = sound.mode;
        this.assignedChannel = -1;
        this.filename = null;
        this.mHandlerOffPool = new Handler();
        initSoundsFlags();
    }

    public CSound(CSoundPlayer p, String filename) {
        this.handle = (short) -1;
        this.bUninterruptible = false;
        this.mediaSound = null;
        this.soundID = -1;
        this.assignedChannel = -1;
        this.streamID = -1;
        this.nLoops = 1;
        this.volume = 1.0f;
        this.pan = 0.0f;
        this.leftVolume = 1.0f;
        this.rightVolume = 1.0f;
        this.origFrequency = -1;
        this.frequency = -1;
        this.poolKiller = new Runnable() { // from class: Banks.CSound.1
            @Override // java.lang.Runnable
            public void run() {
                CSound.this.tick();
                CSound.this.bPlaying = false;
            }
        };
        this.setPostKiller = new Runnable() { // from class: Banks.CSound.2
            @Override // java.lang.Runnable
            public void run() {
                CSound.this.mHandlerOffPool.removeCallbacks(CSound.this.poolKiller);
                if (CSound.this.nLoops > 0) {
                    CSound.this.streamDuration = Math.round((1.0f / CSound.this.streamRate) * ((CSound.this.length * CSound.this.nLoops) + 10));
                } else {
                    CSound.this.streamDuration = 2147483647L;
                }
                CSound.this.mHandlerOffPool.postDelayed(CSound.this.poolKiller, CSound.this.streamDuration);
            }
        };
        this.soundPoolLoadListener = new AnonymousClass3();
        this.sPlayer = p;
        this.filename = filename;
        this.mHandlerOffPool = new Handler();
        initSoundsFlags();
    }

    public int load(short h, int priority) {
        this.handle = h;
        this.loadTime = System.currentTimeMillis();
        this.soundID = this.sPlayer.soundPoolSound.load(this.handle, priority, this.soundPoolLoadListener);
        Log_DEBUG("SoundPool load handle: " + ((int) this.handle) + " and ID: " + this.soundID);
        return this.soundID;
    }

    public void load(short h, CRunApp app) {
        this.handle = h;
        this.application = app;
        this.mode = 0;
        if (MMFRuntime.inst.assetsAvailable) {
            this.mode = 1;
        } else if (MMFRuntime.inst.obbAvailable) {
            this.mode = 2;
        }
    }

    private void setPreparedAndLoaded() {
        this.bPrepared = true;
        this.bLoaded = true;
    }

    private void initSoundsFlags() {
        this.bPaused = true;
        this.bGPaused = false;
        this.bPrepared = false;
        this.bLoaded = false;
        this.bPlaying = false;
        this.mSoundPool = this.sPlayer.soundPoolSound.getSoundPool();
    }

    public void resetSoundPool() {
        this.mSoundPool = this.sPlayer.soundPoolSound.getSoundPool();
    }

    private void removeSound() {
        this.sPlayer.removeChannel(this.assignedChannel);
    }

    public void setLoopCount(int count) {
        this.nLoops = Math.max(count, 0);
    }

    public void setUninterruptible(boolean bFlag) {
        this.bUninterruptible = bFlag;
    }

    public void DoUpdateStreamId(int streamId) {
        this.streamID = streamId;
        this.bLoaded = true;
        this.bPrepared = true;
        if (this.streamID <= 0) {
            this.bToPlay = true;
            this.bLoaded = false;
            this.sPlayer.soundPoolSound.setOnLoadListener(this.handle, this.soundPoolLoadListener);
        }
    }

    public void DoUpdateSoundId(int sndId) {
        this.soundID = sndId;
    }

    public void start(int channel) {
        this.assignedChannel = channel;
        this.bPrepared = false;
        this.bToPlay = false;
        final float[] volumes = getVolumes(this.volume);
        if (this.soundID == -1) {
            Log_DEBUG("MediaSound " + this.soundName + " with handle: " + ((int) this.handle) + " on channel " + (this.assignedChannel + 1));
            this.mediaSound = new MediaSound(this.sPlayer.attributes, this.sPlayer.audioFocusFusion, this.mode);
            setPreparedAndLoaded();
            if (this.mediaSound != null) {
                this.mediaSound.setOnMediaSoundCompletionListener(new MediaSound.MediaSoundListener() { // from class: Banks.CSound$$ExternalSyntheticLambda6
                    @Override // Banks.MediaSound.MediaSoundListener
                    public final void OnMediaSoundCompletion() {
                        this.f$0.m11lambda$start$5$BanksCSound();
                    }
                });
                this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m12lambda$start$6$BanksCSound(volumes);
                    }
                });
            } else {
                this.bPrepared = false;
            }
        } else {
            this.streamRate = getRate();
            this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m13lambda$start$7$BanksCSound(volumes);
                }
            });
        }
        this.bPaused = false;
        this.bPlaying = true;
    }

    /* JADX INFO: renamed from: lambda$start$5$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m11lambda$start$5$BanksCSound() {
        removeSound();
        this.bPlaying = false;
    }

    /* JADX INFO: renamed from: lambda$start$6$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m12lambda$start$6$BanksCSound(float[] volumes) {
        this.mediaSound.setSoundSettings(this.handle, this.filename, volumes, this.nLoops);
        this.mediaSound.start();
        CSoundPlayer cSoundPlayer = this.sPlayer;
        int i = this.sPlayer.maxMediaSound;
        CSoundPlayer cSoundPlayer2 = this.sPlayer;
        int i2 = cSoundPlayer2.actMediaSound + 1;
        cSoundPlayer2.actMediaSound = i2;
        cSoundPlayer.maxMediaSound = Math.max(i, i2);
    }

    /* JADX INFO: renamed from: lambda$start$7$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m13lambda$start$7$BanksCSound(float[] volumes) {
        int streamId = this.mSoundPool.play(this.soundID, volumes[0], volumes[1], 1, this.nLoops <= 0 ? -1 : this.nLoops - 1, this.streamRate);
        DoUpdateStreamId(streamId);
        this.setPostKiller.run();
        if (this.frequency != this.origFrequency) {
            updatePitch();
        }
        Log_DEBUG("Sound in channel #:" + (this.assignedChannel + 1) + " is handle: " + ((int) this.handle) + " had a streamID: " + streamId + " and soundID: " + this.soundID);
        this.streamAtStart = this.nLoops == 0 ? -1L : System.currentTimeMillis();
        this.streamAtPause = this.nLoops == 0 ? -1 : 0;
        CSoundPlayer cSoundPlayer = this.sPlayer;
        int i = this.sPlayer.maxSoundPool;
        CSoundPlayer cSoundPlayer2 = this.sPlayer;
        int i2 = cSoundPlayer2.actSoundPool + 1;
        cSoundPlayer2.actSoundPool = i2;
        cSoundPlayer.maxSoundPool = Math.max(i, i2);
    }

    public void stop() {
        this.bPlaying = false;
        this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m14lambda$stop$8$BanksCSound();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$stop$8$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m14lambda$stop$8$BanksCSound() {
        if (this.soundID == -1) {
            if (this.mediaSound != null) {
                this.mediaSound.stop();
                Log_DEBUG("Stopping ...");
                this.bPrepared = false;
                this.sPlayer.actMediaSound--;
                return;
            }
            return;
        }
        if ((this.flags & 255) == 0) {
            this.mHandlerOffPool.removeCallbacks(this.poolKiller);
            Log_DEBUG("Stopping streamID: " + this.streamID);
            if (this.streamID != -1) {
                this.mSoundPool.stop(this.streamID);
            }
            this.sPlayer.actSoundPool--;
        }
    }

    public boolean isPlaying() {
        return this.bPlaying;
    }

    public boolean isPaused() {
        return this.bPaused;
    }

    public void pause() {
        if (this.bPaused) {
            return;
        }
        this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2lambda$pause$9$BanksCSound();
            }
        });
        this.bPaused = true;
    }

    /* JADX INFO: renamed from: lambda$pause$9$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m2lambda$pause$9$BanksCSound() {
        if (this.soundID == -1) {
            if (this.mediaSound != null && this.bLoaded) {
                try {
                    this.mediaSound.pause();
                    return;
                } catch (IllegalStateException e) {
                    Log_DEBUG("illegal state when pausing channel:" + this.assignedChannel + " ...");
                    return;
                }
            }
            return;
        }
        if ((this.flags & 255) == 0) {
            if (this.streamID != -1) {
                this.mSoundPool.pause(this.streamID);
            }
            if (this.streamAtStart != -1) {
                this.streamAtPause = this.nLoops != 0 ? System.currentTimeMillis() : -1L;
            }
            this.mHandlerOffPool.removeCallbacks(this.poolKiller);
        }
    }

    public void resume() {
        if (!this.bPaused) {
            return;
        }
        if (this.soundID == -1) {
            if (this.mediaSound != null && this.bLoaded) {
                final float[] volumes = getVolumes(this.volume);
                this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda12
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m6lambda$resume$10$BanksCSound(volumes);
                    }
                });
            }
        } else if ((this.flags & 255) == 0) {
            if (this.streamID != -1) {
                this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda13
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m7lambda$resume$11$BanksCSound();
                    }
                });
            }
            if (this.streamAtPause != -1) {
                this.mHandlerOffPool.postDelayed(this.poolKiller, this.streamDuration - (this.streamAtPause - this.streamAtStart));
            }
        }
        this.bPaused = false;
    }

    /* JADX INFO: renamed from: lambda$resume$10$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m6lambda$resume$10$BanksCSound(float[] volumes) {
        this.mediaSound.setVolume(volumes);
        this.mediaSound.play();
    }

    /* JADX INFO: renamed from: lambda$resume$11$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m7lambda$resume$11$BanksCSound() {
        this.mSoundPool.resume(this.streamID);
    }

    public void pause2() {
        if (this.bPaused) {
            return;
        }
        if (this.soundID == -1) {
            if (this.mediaSound != null) {
                this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m3lambda$pause2$12$BanksCSound();
                    }
                });
            }
        } else if ((this.flags & 255) == 0) {
            if (this.streamID != -1) {
                this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m4lambda$pause2$13$BanksCSound();
                    }
                });
            }
            if (this.streamAtStart != -1) {
                this.mHandlerOffPool.removeCallbacks(this.poolKiller);
                this.streamAtPause = this.nLoops != 0 ? System.currentTimeMillis() : -1L;
            }
        }
        this.bGPaused = true;
        Log_DEBUG("pausing 2 ...");
    }

    /* JADX INFO: renamed from: lambda$pause2$12$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m3lambda$pause2$12$BanksCSound() {
        this.mediaSound.pause();
    }

    /* JADX INFO: renamed from: lambda$pause2$13$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m4lambda$pause2$13$BanksCSound() {
        this.mSoundPool.pause(this.streamID);
    }

    public void resume2() {
        if (!this.bGPaused) {
            return;
        }
        if (this.soundID == -1) {
            if (this.mediaSound != null && this.bLoaded) {
                final float[] volumes = getVolumes(this.volume);
                this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda14
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m8lambda$resume2$14$BanksCSound(volumes);
                    }
                });
            }
        } else if ((this.flags & 255) == 0) {
            if (!this.bPaused && this.streamID != -1) {
                this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda15
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m9lambda$resume2$15$BanksCSound();
                    }
                });
            }
            if (this.streamAtPause != -1) {
                this.mHandlerOffPool.postDelayed(this.poolKiller, this.streamDuration - (this.streamAtPause - this.streamAtStart));
            }
        }
        this.bGPaused = false;
        Log_DEBUG("resuming 2 ...");
    }

    /* JADX INFO: renamed from: lambda$resume2$14$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m8lambda$resume2$14$BanksCSound(float[] volumes) {
        this.mediaSound.setVolume(volumes);
        this.mediaSound.play();
    }

    /* JADX INFO: renamed from: lambda$resume2$15$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m9lambda$resume2$15$BanksCSound() {
        this.mSoundPool.resume(this.streamID);
    }

    public int getDuration() {
        if (this.soundID == -1) {
            try {
                if (this.mediaSound != null && this.bPrepared) {
                    return this.mediaSound.getDuration();
                }
                return this.length;
            } catch (IllegalStateException e) {
                Log_DEBUG("Set position but " + e);
            }
        }
        return this.length;
    }

    public void setPosition(final int position) {
        this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m10lambda$setPosition$16$BanksCSound(position);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setPosition$16$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m10lambda$setPosition$16$BanksCSound(int position) {
        if (this.soundID == -1) {
            this.position = -1;
            try {
                if (this.mediaSound != null) {
                    if (this.bPrepared) {
                        this.mediaSound.seekTo(position);
                    } else {
                        this.position = position;
                    }
                }
            } catch (IllegalStateException e) {
                Log_DEBUG("Set position but " + e);
            }
        }
    }

    public int getPosition() {
        if (this.soundID != -1) {
            return (this.flags & 255) == 0 ? -1 : 0;
        }
        try {
            if (this.mediaSound != null && this.bPrepared) {
                return this.mediaSound.getCurrentPosition();
            }
            return 0;
        } catch (IllegalStateException e) {
            Log_DEBUG("Checking the position but " + e);
            return 0;
        }
    }

    public void release() {
        this.sPlayer.runBg(new Runnable() { // from class: Banks.CSound$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m5lambda$release$17$BanksCSound();
            }
        });
        this.soundName = null;
        this.bPaused = false;
        this.bGPaused = false;
        this.bPrepared = false;
        this.bPlaying = false;
    }

    /* JADX INFO: renamed from: lambda$release$17$Banks-CSound, reason: not valid java name */
    /* synthetic */ void m5lambda$release$17$BanksCSound() {
        if (this.mediaSound != null) {
            Log_DEBUG("Release " + this.soundName + " ...");
            this.mediaSound.release();
            this.mediaSound = null;
        } else if ((this.flags & 255) == 0) {
            this.mHandlerOffPool.removeCallbacks(this.poolKiller);
            Log_DEBUG("Releasing streamID: " + this.streamID);
            if (this.streamID != -1) {
                this.mSoundPool.stop(this.streamID);
            }
            this.streamID = -1;
        }
    }

    public void tick() {
        if ((this.flags & 255) == 0 && this.streamID != -1 && this.streamAtStart != -1) {
            this.streamAtStart = -1L;
            Log_DEBUG("sound was tick and remove soundID: " + this.soundID + "...");
            this.sPlayer.removeChannel(this.assignedChannel);
        }
    }

    private void Log_DEBUG(String s) {
        if (MMFRuntime.inst.DEBUG) {
            Log.Log(s);
        }
    }
}
