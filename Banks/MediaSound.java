package Banks;

import Application.AudioFocusFusion;
import Application.CSoundPlayer;
import Runtime.Log;
import Runtime.MMFRuntime;
import Services.CServices;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class MediaSound implements MediaPlayer.OnCompletionListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener {
    public static final int ASSET_MODE = 1;
    public static final int OBB_MODE = 2;
    public static final int STATE_LOADING = 4;
    public static final int STATE_PAUSED = 2;
    public static final int STATE_PLAYING = 1;
    public static final int STATE_PREPARED = 5;
    public static final int STATE_STOP = 3;
    public static final int STATE_TOBEPLAY = 6;
    private AudioFocusFusion audioFocusFusion;
    private AssetFileDescriptor fd;
    private int handle;
    private MediaSoundListener mediaSoundListener;
    private int mode;
    private final MediaPlayer[] mps;
    private int nLoops;
    private MediaPlayer playing;
    private int remLoops;
    private int state;
    private Uri uri;
    private float[] volumes;

    public interface MediaSoundListener {
        void OnMediaSoundCompletion();
    }

    public MediaSound() {
        this.state = 3;
        this.mps = new MediaPlayer[2];
        this.mps[0] = new MediaPlayer();
        this.mps[0].setOnErrorListener(this);
        this.mps[0].setOnPreparedListener(this);
        this.mps[0].setOnCompletionListener(this);
        this.mps[1] = new MediaPlayer();
        this.mps[1].setOnErrorListener(this);
        this.mps[1].setOnPreparedListener(this);
        this.mps[1].setOnCompletionListener(this);
    }

    public MediaSound(AudioAttributes audioAttributes, AudioFocusFusion audioFocusFusion, int mode) {
        this.state = 3;
        this.mps = new MediaPlayer[2];
        this.mediaSoundListener = null;
        this.audioFocusFusion = audioFocusFusion;
        if (CSoundPlayer.ENABLED_AUDIOFOCUS) {
            this.audioFocusFusion.requestAudioFocus();
        }
        this.mode = mode;
        this.mps[0] = new MediaPlayer();
        this.mps[0].setAudioAttributes(audioAttributes);
        this.mps[0].setOnErrorListener(this);
        this.mps[0].setOnPreparedListener(this);
        this.mps[0].setOnCompletionListener(this);
        this.mps[1] = new MediaPlayer();
        this.mps[1].setAudioAttributes(audioAttributes);
        this.mps[1].setOnErrorListener(this);
        this.mps[1].setOnPreparedListener(this);
        this.mps[1].setOnCompletionListener(this);
    }

    public void setSoundSettings(int handle, String filename, float[] vol, int loops) {
        this.volumes = vol;
        this.handle = handle;
        this.nLoops = loops;
        this.remLoops = loops;
        if (filename == null) {
            if ((this.mode & 1) == 0) {
                if ((this.mode & 2) == 0) {
                    if (this.fd != null) {
                        try {
                            this.fd.close();
                            this.fd = null;
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    int resourceId = MMFRuntime.inst.getResourceID(String.format(Locale.US, "raw/s%04d", Integer.valueOf(handle)));
                    this.fd = MMFRuntime.inst.getResources().openRawResourceFd(resourceId);
                    return;
                }
                this.fd = MMFRuntime.inst.getSoundFromOBB(String.format(Locale.US, "res/raw/s%04d", Integer.valueOf(handle)));
                return;
            }
            this.fd = MMFRuntime.inst.getSoundFromAssets(String.format(Locale.US, "s%04d", Integer.valueOf(handle)));
            return;
        }
        if (filename.contains("/")) {
            if (filename.startsWith("http") || filename.startsWith("rtsp:") || filename.startsWith("file:")) {
                this.uri = Uri.parse(filename);
                return;
            }
            if (!filename.contains("content:")) {
                this.uri = CServices.filenameToURI(filename);
                if (this.uri == null) {
                    Log.Log("Can't open file");
                    return;
                }
                return;
            }
            this.uri = Uri.parse(filename);
            return;
        }
        try {
            this.fd = MMFRuntime.inst.getResources().getAssets().openFd(filename);
        } catch (IOException e2) {
            Log.Log("Can't open file");
        }
    }

    public void start() {
        try {
            initMediaPlayer(this.mps[0]);
            this.state = 5;
            if (this.nLoops != 1) {
                this.state = 4;
                initMediaPlayer(this.mps[1]);
                this.state = 5;
                if (this.mps[0] != null && this.mps[1] != null) {
                    this.mps[0].setNextMediaPlayer(this.mps[1]);
                }
            }
            if (this.mps[0] != null) {
                this.playing = this.mps[0];
                if (this.state == 5) {
                    this.playing.start();
                    this.state = 1;
                }
                Log.DEBUG("Starting with loops: " + this.nLoops);
            }
        } catch (Exception e) {
            Log.DEBUG("Starting problem: " + Arrays.toString(e.getStackTrace()));
            if (this.mps[0] != null) {
                this.mps[0].release();
            }
            if (this.mps[1] != null) {
                this.mps[1].release();
            }
        }
    }

    private void initMediaPlayer(MediaPlayer mp) throws Exception {
        MediaPlayer mp2;
        if (mp.isPlaying()) {
            mp.stop();
        }
        mp.reset();
        if (this.fd != null) {
            mp2 = mp;
            mp2.setDataSource(this.fd.getFileDescriptor(), this.fd.getStartOffset(), this.fd.getDeclaredLength());
        } else {
            mp2 = mp;
            if (this.uri != null) {
                if (this.uri.getScheme() != null && (this.uri.getScheme().startsWith("http") || this.uri.getScheme().startsWith("rtsp:"))) {
                    mp2.setDataSource(String.valueOf(this.uri));
                } else {
                    mp2.setDataSource(MMFRuntime.inst, this.uri);
                }
            }
        }
        mp2.setOnPreparedListener(this);
        mp2.setVolume(this.volumes[0], this.volumes[1]);
        mp2.prepare();
    }

    public boolean isPlaying() {
        return this.state != 3;
    }

    public void play() {
        try {
            if (this.state == 2 || (this.state == 5 && this.playing != null)) {
                if (CSoundPlayer.ENABLED_AUDIOFOCUS) {
                    this.audioFocusFusion.requestAudioFocus();
                }
                this.playing.start();
                this.playing.setVolume(this.volumes[0], this.volumes[1]);
                Log.DEBUG("Playing - handle: " + this.handle + " with volume " + this.volumes[0] + " - " + this.volumes[1]);
                this.state = 1;
            }
        } catch (IllegalStateException e) {
            Log.DEBUG("illegal state when about to play");
        }
    }

    public void pause() throws RuntimeException {
        if (this.state == 1 && this.playing != null) {
            if (this.playing.isPlaying()) {
                this.playing.pause();
                Log.DEBUG("pausing");
            }
            this.state = 2;
        }
    }

    public void release() {
        for (int i = 0; i < 2; i++) {
            try {
                if (this.mps[i] != null) {
                    if (this.mps[i].isPlaying()) {
                        this.mps[i].stop();
                    }
                    this.mps[i].reset();
                    this.mps[i].release();
                    this.mps[i] = null;
                    Log.DEBUG("releasing id: " + i);
                }
            } catch (IllegalArgumentException | IllegalStateException | NullPointerException e) {
                Log.DEBUG("illegal state when releasing");
            }
        }
        if (this.fd != null) {
            try {
                this.fd.close();
                this.fd = null;
            } catch (IOException e2) {
                Log.Log("Releasing " + e2);
            }
        }
        this.state = 3;
    }

    public int getState() {
        return this.state;
    }

    public void stop() {
        try {
            if (this.state == 1 && this.playing != null) {
                if (this.playing.isPlaying()) {
                    this.playing.stop();
                }
                Log.DEBUG("stop");
            }
        } catch (IllegalStateException | NullPointerException e) {
            Log.DEBUG("illegal state when stopping");
        }
        this.state = 3;
    }

    public void reset() {
        try {
            if (this.state != 3 && this.playing != null) {
                if (this.playing.isPlaying()) {
                    this.playing.stop();
                }
                this.playing.reset();
                Log.DEBUG("resetting");
            }
        } catch (IllegalStateException | NullPointerException e) {
            Log.DEBUG("illegal state when resetting");
        }
        this.state = 3;
    }

    public void setVolume(float[] volumes) {
        if (volumes[0] == this.volumes[0] && volumes[1] == this.volumes[1]) {
            return;
        }
        this.volumes = volumes;
        if (this.state != 3) {
            try {
                if (this.playing != null) {
                    this.playing.setVolume(this.volumes[0], this.volumes[1]);
                }
            } catch (IllegalStateException | NullPointerException e) {
                Log.DEBUG("illegal state when setting volume");
            }
        }
    }

    public int getDuration() throws RuntimeException {
        if (this.state != 3 && this.playing != null) {
            return this.playing.getDuration();
        }
        return -1;
    }

    public int getCurrentPosition() throws RuntimeException {
        if (this.state == 3 || this.playing == null) {
            return 0;
        }
        int position = this.playing.getCurrentPosition();
        return position;
    }

    public void seekTo(int position) {
        if (this.state != 3) {
            try {
                if (this.playing == null) {
                    return;
                }
                Method m = this.playing.getClass().getMethod("seekTo", Long.class, Integer.class);
                m.invoke(this.playing, Long.valueOf(position), 3);
            } catch (Exception e) {
                try {
                    this.playing.seekTo(position);
                } catch (IllegalStateException e2) {
                    Log.DEBUG("illegal state when seeking");
                }
            }
        }
    }

    public void setLoops(int loop) {
        this.nLoops = loop;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        Log.DEBUG("Completed ...");
        if (this.nLoops != 0) {
            int i = this.remLoops - 1;
            this.remLoops = i;
            if (i == 0) {
                this.mediaSoundListener.OnMediaSoundCompletion();
                return;
            }
        }
        this.playing = this.mps[0] == mp ? this.mps[1] : this.mps[0];
        if (this.playing == null) {
            return;
        }
        try {
            initMediaPlayer(mp);
            this.playing.setVolume(this.volumes[0], this.volumes[1]);
            this.playing.setNextMediaPlayer(mp);
        } catch (Exception e) {
            this.mediaSoundListener.OnMediaSoundCompletion();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int what, int extra) {
        String szWhat;
        String szExtra;
        switch (what) {
            case 1:
                szWhat = "MEDIA_ERROR_UNKNOWN";
                break;
            case 100:
                szWhat = "MEDIA_ERROR_SERVER_DIED";
                break;
            default:
                szWhat = "NOT DEFINED";
                break;
        }
        switch (extra) {
            case -1010:
                szExtra = "MEDIA_ERROR_UNSUPPORTED";
                break;
            case -1007:
                szExtra = "MEDIA_ERROR_MALFORMED";
                break;
            case -1004:
                szExtra = "MEDIA_ERROR_IO";
                break;
            case -110:
                szExtra = "MEDIA_ERROR_TIMED_OUT";
                break;
            default:
                szExtra = "NOT DEFINED";
                break;
        }
        Log.DEBUG("Error: " + szWhat + " (" + what + "), " + szExtra + " (" + extra + ") and handle " + this.handle + " ...");
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        Log.DEBUG("Prepared ...");
    }

    public void setOnMediaSoundCompletionListener(MediaSoundListener msl) {
        this.mediaSoundListener = msl;
    }
}
