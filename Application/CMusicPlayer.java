package Application;

import Banks.CMusic;

/* JADX INFO: loaded from: classes4.dex */
public class CMusicPlayer {
    CRunApp app;
    boolean bOn = true;
    CMusic music = null;

    public CMusicPlayer(CRunApp a) {
        this.app = a;
    }

    public void play(short handle, int nLoops) {
        CMusic m = this.app.musicBank.getMusicFromHandle(handle);
        if (m == null) {
            return;
        }
        if (m == this.music) {
            this.music.stop();
        }
        this.music = m;
        this.music.setLoopCount(nLoops);
        this.music.start();
    }

    public void play(String filename, int nLoops) {
        try {
            this.music = new CMusic(this, filename);
            this.music.setLoopCount(nLoops);
            this.music.start();
        } catch (Throwable th) {
            this.music = null;
        }
    }

    public void stopAllMusics() {
        this.app.musicBank.unLoad();
    }

    public void stop() {
        if (this.music != null) {
            this.music.stop();
            this.music = null;
        }
    }

    public void pause() {
        if (this.music != null) {
            this.music.pause();
        }
    }

    public void resume() {
        if (this.music != null) {
            this.music.start();
        }
    }

    public boolean isMusicPlaying() {
        if (this.music != null) {
            return this.music.isPlaying();
        }
        return false;
    }

    public boolean isMusicPaused() {
        if (this.music != null) {
            return this.music.isPaused();
        }
        return false;
    }

    public boolean isMusicPlaying(short handle) {
        if (this.music != null && this.music.handle == handle) {
            return this.music.isPlaying();
        }
        return false;
    }

    public void removeMusic(CMusic music) {
    }
}
