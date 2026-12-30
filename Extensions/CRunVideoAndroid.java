package Extensions;

import Actions.CActExtension;
import Conditions.CCndExtension;
import Expressions.CValue;
import RunLoop.CCreateObjectInfo;
import Runtime.MMFRuntime;
import Runtime.PermissionsResultAction;
import Runtime.SurfaceView;
import Services.CBinaryFile;
import Services.CServices;
import Services.CustomProgressDialog;
import android.content.Context;
import android.content.res.AssetManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.webkit.URLUtil;
import android.widget.MediaController;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import androidx.core.content.FileProvider;
import androidx.core.view.ViewCompat;
import com.google.android.material.card.MaterialCardViewHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Locale;

/* JADX INFO: loaded from: classes13.dex */
public class CRunVideoAndroid extends CRunViewExtension {
    public static final int ACTBCOLOR = 13;
    public static final int ACTGOBEG = 8;
    public static final int ACTGOEND = 7;
    public static final int ACTHEIGHT = 10;
    public static final int ACTHIDE = 12;
    public static final int ACTMUTE = 14;
    public static final int ACTPAUSE = 5;
    public static final int ACTPLAY = 2;
    public static final int ACTRESUME = 3;
    public static final int ACTSEEKTO = 6;
    public static final int ACTSETBAR = 18;
    public static final int ACTSETVOLUME = 16;
    public static final int ACTSHOW = 11;
    public static final int ACTSTOP = 4;
    public static final int ACTUNMUTE = 15;
    public static final int ACTVIDEOFILE = 1;
    public static final int ACTVIDEORESC = 17;
    public static final int ACTVIDEOURL = 0;
    public static final int ACTWIDTH = 9;
    public static final int CNDISPLAYING = 4;
    public static final int CNDONEND = 1;
    public static final int CNDONERROR = 5;
    public static final int CNDONPOSITION = 2;
    public static final int CNDONPREPARED = 6;
    public static final int CNDONSTART = 0;
    public static final int CNDONTAP = 3;
    public static final int CND_LAST = 7;
    public static final int EXPERROR = 0;
    public static final int EXPGETFILE = 3;
    public static final int EXPGETHEIGHT = 9;
    public static final int EXPGETPOSHMS = 2;
    public static final int EXPGETPOSITION = 1;
    public static final int EXPGETURL = 4;
    public static final int EXPGETVHEIGHT = 6;
    public static final int EXPGETVIDDUR = 7;
    public static final int EXPGETVWIDTH = 5;
    public static final int EXPGETWIDTH = 8;
    private static final int INTERVAL = 500;
    private RelativeLayout VidLayout;
    private int barTimeout;
    private boolean enabled_perms;
    private int interval;
    private VideoView mVideoView;
    private mMediaController mediaController;
    private MediaPlayer mediaPlayer;
    private FileOutputStream out;
    private boolean was_mediaController;
    private CustomProgressDialog dialog = null;
    private int VidColor = 0;
    private int VidProgress = 0;
    private long VidPosition = 0;
    private long VidDuration = 0;
    private int stopPosition = 0;
    private float volume = 1.0f;
    private int VidWidth = 0;
    private int VidHeight = 0;
    private int androidapi = 0;
    private String mPath = null;
    private boolean wasplaying = false;
    private boolean onpause = false;
    private boolean once = false;
    public int VidError = 0;
    public int VidType = -1;
    final String AUTHORITY = MMFRuntime.packageName;
    final String CONTENT_URI_STRING = "content://" + this.AUTHORITY;
    final String RESOURCE_URI_STRING = "android.resource://" + this.AUTHORITY;
    private final Runnable onEveryIntervalSecond = new Runnable() { // from class: Extensions.CRunVideoAndroid.1
        @Override // java.lang.Runnable
        public void run() {
            if (CRunVideoAndroid.this.mVideoView != null) {
                CRunVideoAndroid.this.checkVideoStatus();
                CRunVideoAndroid.this.mVideoView.postDelayed(CRunVideoAndroid.this.onEveryIntervalSecond, 500L);
            }
        }
    };
    private CValue expRet = new CValue(0);

    /* JADX INFO: Access modifiers changed from: private */
    public void checkVideoStatus() {
        this.VidPosition = this.mVideoView.getCurrentPosition();
        this.VidHeight = this.mVideoView.getHeight();
        this.VidWidth = this.mVideoView.getWidth();
        this.VidDuration = this.mVideoView.getDuration();
        if (this.VidPosition <= 15 && !this.once) {
            this.once = true;
            this.ho.pushEvent(0, 0);
            Log.d("VideoAndroid", "Video is at Start");
        }
        if (this.VidPosition > 10) {
            this.once = false;
        }
        this.wasplaying = this.mVideoView.isPlaying();
    }

    public class mMediaController extends MediaController {
        public mMediaController(Context context, AttributeSet attrs) {
            super(context, attrs);
        }

        public mMediaController(Context context, boolean useFastForward) {
            super(context, useFastForward);
        }

        public mMediaController(Context context) {
            super(context);
        }

        @Override // android.widget.MediaController
        public void show(int timeout) {
            super.show(timeout);
        }

        @Override // android.widget.MediaController
        public void hide() {
            super.hide();
        }

        @Override // android.widget.MediaController, android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent event) {
            return super.dispatchKeyEvent(event);
        }
    }

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return 7;
    }

    @Override // Extensions.CRunViewExtension
    public void createRunView(CBinaryFile file, CCreateObjectInfo cob, int version) {
        String check_Permission;
        this.ho.hoImgWidth = file.readShort();
        this.ho.hoImgHeight = file.readShort();
        this.barTimeout = 0;
        this.VidLayout = new RelativeLayout(this.ho.getControlsContext());
        this.VidLayout.setGravity(17);
        this.VidLayout.setBackgroundColor(0);
        RelativeLayout.LayoutParams VidLayoutParms = new RelativeLayout.LayoutParams(-2, -2);
        this.VidLayout.setLayoutParams(VidLayoutParms);
        this.mVideoView = new VideoView(this.ho.getControlsContext()) { // from class: Extensions.CRunVideoAndroid.2
            @Override // android.widget.VideoView, android.view.View, android.view.KeyEvent.Callback
            public boolean onKeyDown(int keyCode, KeyEvent event) {
                return SurfaceView.inst.onKeyDown(keyCode, event);
            }

            @Override // android.view.View, android.view.KeyEvent.Callback
            public boolean onKeyUp(int keyCode, KeyEvent event) {
                return SurfaceView.inst.onKeyUp(keyCode, event);
            }

            @Override // android.widget.VideoView, android.view.View
            public boolean onTouchEvent(MotionEvent event) {
                if (event.getAction() == 0) {
                    CRunVideoAndroid.this.ho.pushEvent(3, 0);
                    if (!CRunVideoAndroid.this.mVideoView.isPlaying()) {
                        CRunVideoAndroid.this.mVideoView.seekTo((int) CRunVideoAndroid.this.VidPosition);
                        if (CRunVideoAndroid.this.was_mediaController) {
                            if (CRunVideoAndroid.this.barTimeout != 0) {
                                CRunVideoAndroid.this.mediaController.show(CRunVideoAndroid.this.barTimeout + 1);
                                CRunVideoAndroid.this.was_mediaController = false;
                            }
                        } else {
                            CRunVideoAndroid.this.mediaController.hide();
                            CRunVideoAndroid.this.mVideoView.setMediaController(null);
                            CRunVideoAndroid.this.was_mediaController = false;
                        }
                    } else {
                        CRunVideoAndroid.this.VidPosition = CRunVideoAndroid.this.mVideoView.getCurrentPosition();
                        if (CRunVideoAndroid.this.barTimeout != 0) {
                            CRunVideoAndroid.this.mediaController.show(0);
                            CRunVideoAndroid.this.was_mediaController = true;
                        }
                    }
                } else {
                    SurfaceView.inst.onTouchEvent(event);
                }
                return false;
            }
        };
        if (this.mVideoView != null) {
            RelativeLayout.LayoutParams VidLayoutParmsIn = new RelativeLayout.LayoutParams(-1, -1);
            this.VidLayout.addView(this.mVideoView, VidLayoutParmsIn);
            this.mVideoView.setZOrderOnTop(true);
            this.mVideoView.setBackgroundColor(0);
            this.mediaController = new mMediaController(this.ho.getControlsContext());
            this.mediaController.setMediaPlayer(this.mVideoView);
            this.mediaController.setAnchorView(this.VidLayout);
            setView(this.VidLayout);
            this.mVideoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: Extensions.CRunVideoAndroid.3
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mPlayer) {
                    if (CRunVideoAndroid.this.dialog != null && CRunVideoAndroid.this.dialog.isShowing()) {
                        CRunVideoAndroid.this.dialog.hideProgressDialog();
                    }
                    CRunVideoAndroid.this.mediaPlayer = mPlayer;
                    CRunVideoAndroid.this.once = false;
                    if (CRunVideoAndroid.this.barTimeout != 0) {
                        CRunVideoAndroid.this.mVideoView.setMediaController(CRunVideoAndroid.this.mediaController);
                        CRunVideoAndroid.this.mediaController.show(CRunVideoAndroid.this.barTimeout + 1);
                        CRunVideoAndroid.this.was_mediaController = true;
                    } else {
                        CRunVideoAndroid.this.mediaController.hide();
                        CRunVideoAndroid.this.mVideoView.setMediaController(null);
                        CRunVideoAndroid.this.was_mediaController = false;
                    }
                    CRunVideoAndroid.this.ho.generateEvent(6, 0);
                    if (!CRunVideoAndroid.this.onpause) {
                        CRunVideoAndroid.this.mVideoView.start();
                    }
                }
            });
            this.mVideoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: Extensions.CRunVideoAndroid.4
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mp) {
                    CRunVideoAndroid.this.VidPosition = CRunVideoAndroid.this.mVideoView.getCurrentPosition();
                    CRunVideoAndroid.this.ho.pushEvent(1, 0);
                    Log.d("VideoAndroid", "Video is at End");
                }
            });
            this.mVideoView.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: Extensions.CRunVideoAndroid.5
                @Override // android.media.MediaPlayer.OnErrorListener
                public boolean onError(MediaPlayer mp, int err, int extra) {
                    String szWhat;
                    String szExtra;
                    if (CRunVideoAndroid.this.dialog != null && CRunVideoAndroid.this.dialog.isShowing()) {
                        CRunVideoAndroid.this.dialog.hideProgressDialog();
                    }
                    if (CRunVideoAndroid.this.mediaPlayer == null) {
                        CRunVideoAndroid.this.mediaPlayer = mp;
                    }
                    CRunVideoAndroid.this.VidError = err;
                    switch (err) {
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
                    Log.d("VideoAndroid", "Error: " + szWhat + ", " + szExtra + " ...");
                    CRunVideoAndroid.this.ho.pushEvent(5, 0);
                    return true;
                }
            });
            this.mVideoView.requestLayout();
            this.mVideoView.invalidate();
            this.mVideoView.requestFocus();
            this.mediaController.requestFocus();
            this.mVideoView.setMediaController(null);
            this.mVideoView.postDelayed(this.onEveryIntervalSecond, 500L);
        }
        this.enabled_perms = false;
        if (Build.VERSION.SDK_INT < 33) {
            check_Permission = "android.permission.READ_EXTERNAL_STORAGE";
        } else {
            check_Permission = "android.permission.READ_MEDIA_VIDEO";
        }
        this.enabled_perms = MMFRuntime.inst.hasPermissionGranted(check_Permission);
        if (this.dialog == null) {
            this.dialog = new CustomProgressDialog(MMFRuntime.inst, "");
        }
    }

    @Override // Extensions.CRunViewExtension, Extensions.CRunExtension
    public void destroyRunObject(boolean bFast) {
        setView(null);
        this.VidLayout.removeAllViews();
        this.mVideoView.stopPlayback();
        this.mediaController = null;
        this.mVideoView = null;
        this.VidLayout = null;
        this.once = false;
    }

    @Override // Extensions.CRunExtension
    public void pauseRunObject() {
        Log.d("VideoAndroid", "onPause called");
        this.stopPosition = this.mVideoView.getCurrentPosition();
        this.mVideoView.pause();
    }

    @Override // Extensions.CRunViewExtension, Extensions.CRunExtension
    public void continueRunObject() {
        Log.d("VideoAndroid", "onResume called");
        this.mVideoView.seekTo(this.stopPosition);
        this.mVideoView.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playVideo() {
        Uri uri;
        try {
            if (this.mVideoView == null) {
                throw new RuntimeException("No Video Window ...");
            }
            this.mVideoView.setVisibility(4);
            this.VidError = 0;
            this.wasplaying = false;
            String path = this.mPath.toString();
            Log.v("VideoAndroid", "path: " + path);
            if (path.isEmpty()) {
                this.VidError = MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION;
                this.ho.pushEvent(5, 0);
                return;
            }
            Uri uri2 = Uri.parse(path);
            File lfile = new File(path);
            if (this.mVideoView != null) {
                if (URLUtil.isNetworkUrl(path) && this.VidType == 1) {
                    this.dialog.showProgressDialog();
                    this.mVideoView.setVideoURI(uri2);
                } else if (URLUtil.isContentUrl(path) || (CServices.allowReadFileMode(path) && lfile.canRead())) {
                    this.mVideoView.setVideoPath(path);
                } else if (0 == 0) {
                    if (this.VidType == 3) {
                        if (MMFRuntime.inst.obbAvailable) {
                            Uri.parse(this.CONTENT_URI_STRING + "/res/raw/" + lfile.getName());
                        } else if (MMFRuntime.inst.assetsAvailable) {
                            File file = new File(MMFRuntime.inst.getExternalCacheDir(), path);
                            if (!file.exists()) {
                                this.dialog.showProgressDialog();
                                if (MMFRuntime.inst.inputAssetFileToCache(path, file)) {
                                    this.dialog.hideProgressDialog();
                                    return;
                                }
                                this.dialog.hideProgressDialog();
                            }
                            this.mVideoView.setVideoPath(MMFRuntime.inst.getExternalCacheDir().getAbsolutePath() + "/" + path);
                        } else if (URLUtil.isAssetUrl(path)) {
                            String path2 = Uri.parse(path).getLastPathSegment();
                            try {
                                AssetManager am = MMFRuntime.inst.getAssets();
                                InputStream is = am.open(lfile.getName());
                                if (is != null) {
                                    is.close();
                                    File file2 = new File(MMFRuntime.inst.getExternalCacheDir(), path2);
                                    if (!file2.exists()) {
                                        this.dialog.showProgressDialog();
                                        if (MMFRuntime.inst.inputAssetFileToCache(path2, file2)) {
                                            this.dialog.hideProgressDialog();
                                            return;
                                        }
                                        this.dialog.hideProgressDialog();
                                    }
                                    this.mVideoView.setVideoPath(MMFRuntime.inst.getExternalCacheDir().getAbsolutePath() + "/" + path2);
                                }
                            } catch (IOException e) {
                            }
                        } else {
                            String name = lfile.getName().replaceFirst("[.][^.]+$", "");
                            try {
                                AssetManager am2 = MMFRuntime.inst.getAssets();
                                InputStream is2 = am2.open(lfile.getName());
                                if (is2 != null) {
                                    is2.close();
                                    File file3 = new File(MMFRuntime.inst.getExternalCacheDir(), path);
                                    if (!file3.exists()) {
                                        this.dialog.showProgressDialog();
                                        if (MMFRuntime.inst.inputAssetFileToCache(path, file3)) {
                                            this.dialog.hideProgressDialog();
                                            return;
                                        }
                                        this.dialog.hideProgressDialog();
                                    }
                                    this.mVideoView.setVideoPath(MMFRuntime.inst.getExternalCacheDir().getAbsolutePath() + "/" + path);
                                }
                            } catch (IOException e2) {
                                e2.printStackTrace();
                                Uri uri3 = Uri.parse(this.RESOURCE_URI_STRING + "/raw/" + name);
                                this.mVideoView.setVideoURI(uri3);
                            }
                        }
                    } else if (this.VidType == 2 && lfile.exists()) {
                        Uri uri4 = CServices.getUriFromFile(MMFRuntime.inst, lfile);
                        if (uri4 == null && lfile.getParent() != null) {
                            uri = FileProvider.getUriForFile(MMFRuntime.inst, MMFRuntime.inst.getPackageName() + ".provider", lfile);
                        } else {
                            uri = uri4;
                        }
                        this.mVideoView.setVideoURI(uri);
                    }
                }
            }
            this.mVideoView.setVisibility(0);
            this.mVideoView.requestFocus();
            this.mVideoView.forceLayout();
            this.mVideoView.postDelayed(this.onEveryIntervalSecond, 500L);
        } catch (Exception e3) {
            if (this.dialog != null) {
                this.dialog.hideProgressDialog();
            }
            Log.e("VideoAndroid", "error: " + e3.getMessage(), e3);
            this.VidError = 100;
            this.ho.pushEvent(5, 0);
            if (this.mVideoView != null) {
                this.mVideoView.stopPlayback();
            }
        }
    }

    private String getDataSource(String path) throws IOException {
        if (!URLUtil.isNetworkUrl(path)) {
            return path;
        }
        URL url = new URL(path);
        URLConnection cn = url.openConnection();
        cn.connect();
        InputStream stream = cn.getInputStream();
        if (stream == null) {
            throw new RuntimeException("Stream is null");
        }
        File temp = File.createTempFile("VideoPlayTemp", "dat");
        temp.deleteOnExit();
        String tempPath = temp.getAbsolutePath();
        this.out = new FileOutputStream(temp);
        byte[] buf = new byte[4096];
        while (true) {
            int numread = stream.read(buf);
            if (numread > 0) {
                this.out.write(buf, 0, numread);
            } else {
                try {
                    break;
                } catch (IOException ex) {
                    Log.e("VideoAndroid", "error: " + ex.getMessage(), ex);
                    this.VidError = 200;
                    this.ho.pushEvent(5, 0);
                }
            }
        }
        stream.close();
        return tempPath;
    }

    @Override // Extensions.CRunExtension
    public boolean condition(int num, CCndExtension cnd) {
        switch (num) {
            case 0:
                return cndOnStart(cnd);
            case 1:
                return cndOnEnd(cnd);
            case 2:
                return cndOnPosition(cnd);
            case 3:
                return cndOnTap(cnd);
            case 4:
                return cndIsPlaying(cnd);
            case 5:
                return cndOnError(cnd);
            case 6:
                return cndOnPrepared(cnd);
            default:
                return false;
        }
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
        switch (num) {
            case 0:
                actVideoURL(act);
                break;
            case 1:
                actVideoFile(act);
                break;
            case 2:
                actPlay(act);
                break;
            case 3:
                actResume(act);
                break;
            case 4:
                actStop(act);
                break;
            case 5:
                actPause(act);
                break;
            case 6:
                actSeekTo(act);
                break;
            case 7:
                actGoEnd(act);
                break;
            case 8:
                actGoBeg(act);
                break;
            case 9:
                actWidth(act);
                break;
            case 10:
                actHeight(act);
                break;
            case 11:
                actShow(act);
                break;
            case 12:
                actHide(act);
                break;
            case 13:
                actBckColor(act);
                break;
            case 14:
                actMute(act);
                break;
            case 15:
                actUnmute(act);
                break;
            case 16:
                actSetVolume(act);
                break;
            case 17:
                actVideoResource(act);
                break;
            case 18:
                actSetBar(act);
                break;
        }
    }

    @Override // Extensions.CRunExtension
    public CValue expression(int num) {
        switch (num) {
            case 0:
                return expError();
            case 1:
                return expGetPosition();
            case 2:
                return expGetPosHMS();
            case 3:
                return expGetFile();
            case 4:
                return expGetURL();
            case 5:
                return expGetVideoWidth();
            case 6:
                return expGetVideoHeight();
            case 7:
                return expGetDuration();
            case 8:
                return expGetWidth();
            case 9:
                return expGetHeight();
            default:
                return null;
        }
    }

    private boolean cndOnStart(CCndExtension cnd) {
        return true;
    }

    private boolean cndOnEnd(CCndExtension cnd) {
        return true;
    }

    private boolean cndOnPosition(CCndExtension cnd) {
        int position = (int) (cnd.getParamExpFloat(this.rh, 0) * 1000.0f);
        return this.mVideoView != null && Math.abs(this.mVideoView.getCurrentPosition() - position) < 50;
    }

    private boolean cndOnTap(CCndExtension cnd) {
        return true;
    }

    private boolean cndIsPlaying(CCndExtension cnd) {
        if (this.mVideoView == null) {
            return false;
        }
        return this.mVideoView.isPlaying();
    }

    private boolean cndOnError(CCndExtension cnd) {
        return true;
    }

    private boolean cndOnPrepared(CCndExtension cnd) {
        return true;
    }

    private void actVideoURL(CActExtension act) {
        String param0 = act.getParamExpString(this.rh, 0);
        if (param0.length() > 0) {
            this.mPath = param0;
            this.VidType = 1;
        }
    }

    private void actVideoFile(CActExtension act) {
        String param0 = act.getParamExpString(this.rh, 0);
        if (param0.length() > 0) {
            this.mPath = param0;
            this.VidType = 2;
        }
    }

    private void actPlay(CActExtension act) {
        if (this.mVideoView != null) {
            this.onpause = false;
            if (!CServices.canFusionRead(this.mPath)) {
                if (this.mPath != null && this.mPath.contains(Environment.getExternalStorageDirectory().toString())) {
                    MMFRuntime.inst.askForPermission(Build.VERSION.SDK_INT < 33 ? new String[]{"android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.READ_MEDIA_VIDEO"}, new PermissionsResultAction() { // from class: Extensions.CRunVideoAndroid.6
                        @Override // Runtime.PermissionsResultAction
                        public void onGranted() {
                            CRunVideoAndroid.this.playVideo();
                        }

                        @Override // Runtime.PermissionsResultAction
                        public void onDenied(String permission) {
                            Log.d("VideoAndroid", "Read storage permission non granted... ");
                        }
                    });
                    return;
                } else {
                    playVideo();
                    return;
                }
            }
            playVideo();
        }
    }

    private void actResume(CActExtension act) {
        if (this.mVideoView != null) {
            this.onpause = false;
            this.mVideoView.start();
        }
    }

    private void actStop(CActExtension act) {
        if (this.mVideoView != null) {
            this.mVideoView.pause();
            this.mVideoView.seekTo(0);
        }
    }

    private void actPause(CActExtension act) {
        if (this.mVideoView != null) {
            this.VidPosition = this.mVideoView.getCurrentPosition();
            this.onpause = true;
            this.mVideoView.pause();
        }
    }

    private void actSeekTo(CActExtension act) {
        int param0 = act.getParamExpression(this.rh, 0);
        if (this.mVideoView != null && param0 >= 0) {
            this.mVideoView.seekTo(param0 * 1000);
            if (param0 == 0) {
                this.once = false;
            }
        }
    }

    private void actGoEnd(CActExtension act) {
        if (this.mVideoView != null) {
            this.mVideoView.seekTo(this.mVideoView.getDuration() - 100);
        }
    }

    private void actGoBeg(CActExtension act) {
        if (this.mVideoView != null) {
            this.wasplaying = this.mVideoView.isPlaying();
            this.mVideoView.pause();
            this.mVideoView.seekTo(0);
            this.once = false;
            if (this.wasplaying) {
                this.mVideoView.resume();
            }
        }
    }

    private void actWidth(CActExtension act) {
        int param0 = act.getParamExpression(this.rh, 0);
        if (param0 >= 0) {
            setViewWidth(param0);
        }
    }

    private void actHeight(CActExtension act) {
        int param0 = act.getParamExpression(this.rh, 0);
        if (param0 >= 0) {
            setViewHeight(param0);
        }
    }

    private void actShow(CActExtension act) {
        if (this.mVideoView != null) {
            this.mVideoView.setVisibility(0);
        }
    }

    private void actHide(CActExtension act) {
        if (this.mVideoView != null) {
            this.mVideoView.setVisibility(4);
        }
    }

    private void actBckColor(CActExtension act) {
        int param0 = act.getParamColour(this.rh, 0);
        if (param0 >= 0) {
            this.VidColor = ViewCompat.MEASURED_STATE_MASK + param0;
        }
        if (this.mVideoView != null) {
            this.VidLayout.setBackgroundColor(this.VidColor);
            this.mVideoView.setBackgroundColor(this.VidColor);
        }
    }

    private void actMute(CActExtension act) {
        if (this.mVideoView != null && this.mediaPlayer != null) {
            this.mediaPlayer.setVolume(0.0f, 0.0f);
        }
    }

    private void actUnmute(CActExtension act) {
        if (this.mVideoView != null && this.mediaPlayer != null) {
            this.mediaPlayer.setVolume(this.volume, this.volume);
        }
    }

    private void actSetVolume(CActExtension act) {
        int param0 = act.getParamExpression(this.rh, 0);
        if (this.mVideoView != null && this.mediaPlayer != null && param0 >= 0) {
            this.volume = (param0 <= 100 ? param0 : 100) / 100.0f;
            this.mediaPlayer.setVolume(this.volume, this.volume);
        }
    }

    private void actVideoResource(CActExtension act) {
        String param0 = act.getParamExpString(this.rh, 0);
        if (param0.length() > 0) {
            this.mPath = param0;
            this.VidType = 3;
        }
    }

    private void actSetBar(CActExtension act) {
        this.barTimeout = act.getParamExpression(this.rh, 0) * 1000;
        if (this.barTimeout < 0) {
            this.barTimeout = -1;
        }
        if (this.mediaController != null) {
            if (this.barTimeout != 0) {
                this.mVideoView.setMediaController(this.mediaController);
                this.mediaController.show(this.barTimeout + 1);
                this.was_mediaController = true;
            } else {
                this.mediaController.hide();
                this.mVideoView.setMediaController(null);
                this.was_mediaController = false;
            }
        }
    }

    private CValue expError() {
        this.expRet.forceInt(this.VidError);
        return this.expRet;
    }

    private CValue expGetPosition() {
        this.expRet.forceInt(Math.round(this.VidPosition / 1000.0f));
        return this.expRet;
    }

    private CValue expGetPosHMS() {
        int param0 = this.ho.getExpParam().getInt();
        int hours = 0;
        int mins = 0;
        int secs = 0;
        if (param0 > 0) {
            hours = param0 / 3600;
            mins = (param0 % 3600) / 60;
            secs = param0 % 60;
        }
        String hms = String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(hours), Integer.valueOf(mins), Integer.valueOf(secs));
        this.expRet.forceString(hms);
        return this.expRet;
    }

    private CValue expGetFile() {
        this.expRet.forceString("");
        if (this.mPath != null) {
            this.expRet.forceString(this.mPath);
        }
        return this.expRet;
    }

    private CValue expGetURL() {
        this.expRet.forceString("");
        if (this.mPath != null) {
            this.expRet.forceString(this.mPath);
        }
        return this.expRet;
    }

    private CValue expGetVideoWidth() {
        this.expRet.forceInt(0);
        if (this.mVideoView != null) {
            this.expRet.forceInt(this.VidWidth);
        }
        return this.expRet;
    }

    private CValue expGetVideoHeight() {
        this.expRet.forceInt(0);
        if (this.mVideoView != null) {
            this.expRet.forceInt(this.VidHeight);
        }
        return this.expRet;
    }

    private CValue expGetDuration() {
        this.expRet.forceInt(0);
        if (this.mVideoView != null) {
            this.expRet.forceInt(Math.round(this.VidDuration / 1000.0f));
        }
        return this.expRet;
    }

    private CValue expGetWidth() {
        this.expRet.forceInt(0);
        if (this.view != null) {
            this.expRet.forceInt(this.ho.hoImgWidth);
        }
        return this.expRet;
    }

    private CValue expGetHeight() {
        this.expRet.forceInt(0);
        if (this.view != null) {
            this.expRet.forceInt(this.ho.hoImgHeight);
        }
        return this.expRet;
    }
}
