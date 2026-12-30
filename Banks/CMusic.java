package Banks;

import Application.CMusicPlayer;
import Application.CRunApp;
import Runtime.Log;
import Runtime.MMFRuntime;
import Services.CServices;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.webkit.URLUtil;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class CMusic implements MediaPlayer.OnCompletionListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener {
    public CRunApp application;
    public boolean bPaused;
    boolean bPrepared;
    public boolean bUninterruptible;
    public String filename;
    public short handle;
    public CMusicPlayer mPlayer;
    public MediaPlayer mediaPlayer;
    public int nLoops;
    public int resID;
    public Uri uri;

    public CMusic(CMusicPlayer m) {
        this.handle = (short) -1;
        this.bUninterruptible = false;
        this.mediaPlayer = null;
        this.bPaused = false;
        this.mPlayer = m;
    }

    public CMusic(CMusicPlayer m, String filename) throws Exception {
        this.handle = (short) -1;
        this.bUninterruptible = false;
        this.mediaPlayer = null;
        this.bPaused = false;
        this.mPlayer = m;
        this.resID = 0;
        try {
            if (URLUtil.isNetworkUrl(filename)) {
                this.mediaPlayer = new MediaPlayer();
                this.mediaPlayer.setDataSource(filename);
            } else if (URLUtil.isAssetUrl(filename)) {
                if (MMFRuntime.inst.obbAvailable) {
                    AssetManager am = MMFRuntime.inst.getAssets();
                    AssetFileDescriptor afd = am.openFd(filename);
                    this.mediaPlayer = new MediaPlayer();
                    this.mediaPlayer.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
                } else {
                    Uri urx = Uri.parse(filename);
                    AssetFileDescriptor afd2 = MMFRuntime.inst.getAssets().openFd(urx.getLastPathSegment());
                    this.mediaPlayer = new MediaPlayer();
                    this.mediaPlayer.setDataSource(afd2.getFileDescriptor(), afd2.getStartOffset(), afd2.getLength());
                    afd2.close();
                }
            } else if (Build.VERSION.SDK_INT < 29) {
                FileInputStream fis = new FileInputStream(filename);
                this.mediaPlayer = new MediaPlayer();
                this.mediaPlayer.setDataSource(fis.getFD());
            } else {
                File lfile = new File(filename);
                Uri uri = CServices.getUriFromFile(MMFRuntime.inst, lfile);
                uri = uri == null ? FileProvider.getUriForFile(MMFRuntime.inst, MMFRuntime.packageName + ".provider", lfile) : uri;
                this.mediaPlayer = new MediaPlayer();
                this.mediaPlayer.setDataSource(MMFRuntime.inst.getApplicationContext(), uri);
            }
        } catch (IOException e) {
            Log.Log("Error loading music: " + e);
            this.mediaPlayer = null;
        } catch (IllegalArgumentException e2) {
            Log.Log("Error loading music: " + e2);
            this.mediaPlayer = null;
        } catch (IllegalStateException e3) {
            Log.Log("Error loading music: " + e3);
            this.mediaPlayer = null;
        } catch (SecurityException e4) {
            Log.Log("Error loading music: " + e4);
            this.mediaPlayer = null;
        }
        this.mediaPlayer.setOnErrorListener(this);
        this.mediaPlayer.setOnCompletionListener(this);
        this.mediaPlayer.setOnPreparedListener(this);
        this.mediaPlayer.prepareAsync();
    }

    public void load(short h, CRunApp app) {
        this.handle = h;
        this.application = app;
        if (this.handle != -1 && !MMFRuntime.inst.obbAvailable && !MMFRuntime.inst.assetsAvailable) {
            this.resID = MMFRuntime.inst.getResourceID(String.format(Locale.US, "raw/m%04d", Short.valueOf(this.handle)));
        }
        reload();
    }

    public void reload() {
        if (this.mediaPlayer != null) {
            this.mediaPlayer.release();
        }
        this.mediaPlayer = null;
        this.bPaused = true;
        this.bPrepared = false;
        try {
            this.mediaPlayer = new MediaPlayer();
            if (this.mediaPlayer != null) {
                if (this.uri == null) {
                    if (this.resID != 0) {
                        AssetFileDescriptor afd = MMFRuntime.inst.getApplicationContext().getResources().openRawResourceFd(this.resID);
                        this.mediaPlayer.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getDeclaredLength());
                        afd.close();
                    }
                } else {
                    this.mediaPlayer.setDataSource(MMFRuntime.inst.getApplicationContext(), this.uri);
                }
            }
            this.mediaPlayer.setOnErrorListener(this);
            this.mediaPlayer.setOnCompletionListener(this);
            this.mediaPlayer.setOnPreparedListener(this);
            this.mediaPlayer.prepareAsync();
        } catch (IOException e) {
            Log.Log("Error loading music: " + e);
            this.mediaPlayer = null;
        } catch (IllegalArgumentException e2) {
            Log.Log("Error loading music: " + e2);
            this.mediaPlayer = null;
        } catch (IllegalStateException e3) {
            Log.Log("Error loading music: " + e3);
            this.mediaPlayer = null;
        } catch (SecurityException e4) {
            Log.Log("Error loading music: " + e4);
            this.mediaPlayer = null;
        }
    }

    public void setLoopCount(int count) {
        this.nLoops = count;
    }

    public void start() {
        if (this.mediaPlayer != null && this.bPrepared) {
            this.mediaPlayer.start();
            this.bPaused = false;
        }
    }

    public void stop() {
        if (this.mediaPlayer != null) {
            this.mediaPlayer.reset();
            this.mediaPlayer.release();
            this.mediaPlayer = null;
            reload();
        }
    }

    public boolean isPlaying() {
        return this.mediaPlayer != null && this.mediaPlayer.isPlaying();
    }

    public void pause() {
        if (this.mediaPlayer != null && this.mediaPlayer.isPlaying()) {
            this.mediaPlayer.pause();
            this.bPaused = true;
        }
    }

    public boolean isPaused() {
        return this.bPaused;
    }

    public void release() {
        if (this.mediaPlayer != null) {
            this.mediaPlayer.reset();
            this.mediaPlayer.release();
            this.mediaPlayer = null;
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        this.mediaPlayer.reset();
        this.mediaPlayer.release();
        reload();
        if (this.nLoops > 0) {
            this.nLoops--;
            if (this.nLoops == 0) {
                this.mPlayer.removeMusic(this);
            } else {
                this.mediaPlayer.start();
            }
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        this.bPrepared = true;
        if (!this.bPaused) {
            mp.start();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int what, int extra) {
        this.bPrepared = false;
        release();
        return false;
    }
}
