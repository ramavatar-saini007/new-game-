package Application;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import androidx.work.WorkRequest;

/* JADX INFO: loaded from: classes4.dex */
public class AudioFocusFusion implements AudioManager.OnAudioFocusChangeListener {
    private static final int DUCK_DURATION = 250;
    private static final int FS_FOCUS_GAIN_TYPE = 1;
    private static final int FS_STREAM_TYPE = 3;
    private static final String TAG = "MMFRuntime";
    private boolean audioFocus;
    private final AudioManager audioManager;
    private AudioFocusListener audiofocusListener;
    private final MediaController controller;
    private final Handler handler = new Handler();
    private final MediaSession mediaSession;
    private final AudioFocusRequest request;
    private static int DUCK_AUDIO_TO = 0;
    private static int DUCK_AUDIO_AT = 0;

    public interface AudioFocusListener {
        void callback(boolean z);
    }

    public AudioFocusFusion(Context context, AudioAttributes attributes) {
        this.mediaSession = new MediaSession(context, "AudioFusion");
        this.controller = new MediaController(context, this.mediaSession.getSessionToken());
        this.audioManager = (AudioManager) context.getSystemService("audio");
        if (Build.VERSION.SDK_INT >= 26) {
            this.request = new AudioFocusRequest.Builder(1).setFocusGain(1).setAudioAttributes(attributes).setAcceptsDelayedFocusGain(true).setWillPauseWhenDucked(true).setOnAudioFocusChangeListener(this).build();
        } else {
            this.request = null;
        }
        DUCK_AUDIO_TO = (int) (getMaxVolume() * 0.1f);
        DUCK_AUDIO_AT = getVolume();
        this.audioFocus = false;
    }

    public void setAudioFocusListener(AudioFocusListener afl) {
        this.audiofocusListener = afl;
    }

    public void dispose() {
        if (this.mediaSession != null) {
            this.mediaSession.release();
        }
        abandonAudioFocus();
    }

    public boolean requestAudioFocus() {
        int result;
        if (Build.VERSION.SDK_INT >= 26) {
            result = this.audioManager.requestAudioFocus(this.request);
        } else {
            result = this.audioManager.requestAudioFocus(this, 3, 1);
        }
        return result == 1;
    }

    public void abandonAudioFocus() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.audioManager.abandonAudioFocusRequest(this.request);
        } else {
            this.audioManager.abandonAudioFocus(this);
        }
        this.audioFocus = false;
    }

    public int getVolume() {
        return this.audioManager.getStreamVolume(3);
    }

    public int getMaxVolume() {
        return this.audioManager.getStreamMaxVolume(3);
    }

    public void setVolume(int volume) {
        this.audioManager.setStreamVolume(3, volume, 0);
    }

    public boolean getAudioFocus() {
        return this.audioFocus;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int focusChange) {
        Log.d("MMFRuntime", "A change in audio focus was detected with focus: " + focusChange);
        switch (focusChange) {
            case -3:
                onAudioFocusLossCanDuck();
                break;
            case -2:
                onAudioFocusLoss();
                break;
            case -1:
                this.controller.getTransportControls().pause();
                this.handler.postDelayed(new Runnable() { // from class: Application.AudioFocusFusion.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AudioFocusFusion.this.controller.getTransportControls().stop();
                    }
                }, WorkRequest.MIN_BACKOFF_MILLIS);
                break;
            case 1:
                onAudioFocusGain();
                break;
        }
    }

    private void onAudioFocusGain() {
        Log.d("MMFRuntime", "audio focus change to gain ...");
        animateAudio(DUCK_AUDIO_TO, DUCK_AUDIO_AT);
        this.audioFocus = true;
        if (this.audiofocusListener != null) {
            this.audiofocusListener.callback(true);
        }
    }

    private void onAudioFocusLoss() {
        Log.d("MMFRuntime", "audio focus change to loss ...");
        this.audioFocus = false;
        abandonAudioFocus();
        if (this.audiofocusListener != null) {
            this.audiofocusListener.callback(false);
        }
    }

    private void onAudioFocusLossCanDuck() {
        Log.d("MMFRuntime", "audio focus change to loss can duck ...");
        DUCK_AUDIO_AT = getVolume();
        animateAudio(DUCK_AUDIO_AT, DUCK_AUDIO_TO);
    }

    private void animateAudio(final int from, final int to) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(from, to);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: Application.AudioFocusFusion.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                AudioFocusFusion.this.setVolume(from);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                AudioFocusFusion.this.setVolume(to);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                AudioFocusFusion.this.setVolume(to);
            }
        });
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Application.AudioFocusFusion.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                AudioFocusFusion.this.setVolume(((Integer) animation.getAnimatedValue()).intValue());
            }
        });
        valueAnimator.start();
    }
}
