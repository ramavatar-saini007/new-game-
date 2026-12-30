package Extensions;

import Actions.CActExtension;
import Conditions.CCndExtension;
import Expressions.CValue;
import RunLoop.CCreateObjectInfo;
import Services.CBinaryFile;
import android.os.SystemClock;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.HashMap;

/* JADX INFO: loaded from: classes13.dex */
public class CRunGet extends CRunExtension {
    private int Timeout;
    private int flag;
    private URL mURL;
    private HashMap<String, String> postData;
    private HashMap<String, String> postHeader;
    private int responseCode;
    private String sURL;
    private long start;
    private CRunGetThread thread;
    private Boolean usePost;
    private String response = "";
    private String mHeader = "";
    private String mUser = "";
    private String mPassword = "";
    private String mUserAgent = "";
    private CValue expRet = new CValue(0);

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return 3;
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        this.usePost = false;
        this.postHeader = new HashMap<>();
        this.postData = new HashMap<>();
        try {
            this.flag = file.readInt();
        } catch (Exception e) {
            this.flag = 0;
        }
        this.Timeout = 45000;
        return true;
    }

    @Override // Extensions.CRunExtension
    public void destroyRunObject(boolean bFast) {
        if (this.thread != null) {
            this.thread = null;
        }
    }

    @Override // Extensions.CRunExtension
    public int handleRunObject() {
        if (this.thread != null) {
            this.responseCode = this.thread.responseCode;
            if (this.thread.timeout.booleanValue()) {
                this.ho.generateEvent(2, 0);
            }
            if (this.thread.finished.booleanValue()) {
                System.out.println("Timer tell me in msecs: " + (SystemClock.currentThreadTimeMillis() - this.start));
                this.response = this.thread.text;
                if (!this.thread.timeout.booleanValue()) {
                    this.ho.generateEvent(0, 0);
                }
                this.thread = null;
            }
        }
        return 0;
    }

    @Override // Extensions.CRunExtension
    public boolean condition(int num, CCndExtension cnd) {
        switch (num) {
            case 0:
                return true;
            case 1:
                return this.thread != null;
            case 2:
                return true;
            default:
                return false;
        }
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
        switch (num) {
            case 0:
                if (this.thread == null) {
                    try {
                        this.start = SystemClock.currentThreadTimeMillis();
                        this.thread = new CRunGetThread();
                        this.thread.Flags = this.flag;
                        this.thread.CodePage = this.ho.hoAdRunHeader.rhApp.codePage;
                        this.sURL = act.getParamExpString(this.rh, 0);
                        this.mURL = new URL(this.sURL);
                        this.thread.Hosts = this.mURL.getHost();
                        this.thread.Ports = this.mURL.getPort();
                        if (this.mURL.getUserInfo() != null) {
                            String UserInfo = this.mURL.getUserInfo();
                            String[] Login = UserInfo.split(":");
                            this.thread.Username = Login[0];
                            this.thread.Password = Login[1];
                            this.mURL = new URL(this.mURL.getProtocol(), this.mURL.getHost(), this.mURL.getPort(), this.mURL.getFile());
                        } else if (this.mUser.length() > 0) {
                            this.thread.Username = this.mUser;
                            if (this.mPassword.length() > 0) {
                                this.thread.Password = this.mPassword;
                            } else {
                                this.thread.Password = null;
                            }
                        } else {
                            this.thread.Username = null;
                            this.thread.Password = null;
                        }
                        if (!this.mURL.getProtocol().toLowerCase().equals("https")) {
                            this.thread.isHttps = false;
                        } else {
                            this.thread.isHttps = true;
                        }
                        this.thread.Timeout = this.Timeout;
                        if (this.mUserAgent.length() != 0) {
                            this.postHeader.put("user-agent", this.mUserAgent);
                        } else {
                            this.postHeader.put("user-agent", "Fusion");
                        }
                        if (this.usePost.booleanValue()) {
                            this.postHeader.put("Content-Type", "application/x-www-form-urlencoded");
                            if (this.mHeader.length() > 0) {
                                for (String str : this.mHeader.split("[\\r\\n]+")) {
                                    String[] fields = str.split(":");
                                    this.postHeader.put(fields[0].trim(), fields[1].trim());
                                }
                            }
                            this.thread.postHeader = (HashMap) this.postHeader.clone();
                            this.thread.postData = (HashMap) this.postData.clone();
                            this.thread.url = this.mURL;
                            this.thread.start();
                            this.usePost = false;
                            this.postData.clear();
                            this.postHeader.clear();
                        } else {
                            if (this.mHeader.length() > 0) {
                                String[] lines = this.mHeader.split("[\\r\\n]+");
                                for (String str2 : lines) {
                                    String[] fields2 = str2.split(":");
                                    this.postHeader.put(fields2[0].trim(), fields2[1].trim());
                                }
                            }
                            this.postData.clear();
                            this.thread.postHeader = (HashMap) this.postHeader.clone();
                            this.thread.url = this.mURL;
                            this.thread.start();
                            this.postHeader.clear();
                        }
                    } catch (RuntimeException e) {
                        this.response = "";
                        this.responseCode = -1;
                        this.thread.finished = true;
                        return;
                    } catch (MalformedURLException e2) {
                        this.response = "";
                        this.responseCode = -1;
                        this.thread.finished = true;
                        return;
                    }
                    break;
                }
                break;
            case 1:
                this.usePost = true;
                String name = act.getParamExpString(this.rh, 0);
                String value = act.getParamExpString(this.rh, 1);
                this.postData.put(name, value);
                break;
            case 2:
                this.mHeader = act.getParamExpString(this.rh, 0);
                break;
            case 3:
                this.mUser = act.getParamExpString(this.rh, 0);
                break;
            case 4:
                this.mPassword = act.getParamExpString(this.rh, 0);
                break;
            case 5:
                this.Timeout = act.getParamExpression(this.rh, 0);
                break;
            case 6:
                this.mUserAgent = act.getParamExpString(this.rh, 0);
                break;
        }
    }

    @Override // Extensions.CRunExtension
    public CValue expression(int num) {
        switch (num) {
            case 0:
                this.expRet.forceString(this.response);
                return this.expRet;
            case 1:
                this.expRet.forceString("");
                try {
                    this.expRet.forceString(URLEncoder.encode(this.ho.getExpParam().getString(), "UTF-8"));
                    break;
                } catch (UnsupportedEncodingException e) {
                }
                return this.expRet;
            case 2:
                this.expRet.forceInt(this.responseCode);
                return this.expRet;
            default:
                return new CValue(0);
        }
    }

    public class InterruptThread implements Runnable {
        URLConnection con;
        Thread parent;
        int timeout;

        public InterruptThread(Thread parent, URLConnection con, int timeout) {
            this.parent = parent;
            this.con = con;
            this.timeout = timeout;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(this.timeout);
            } catch (InterruptedException e) {
            }
            System.out.println("Timer thread forcing parent to quit connection");
            ((HttpURLConnection) this.con).disconnect();
            System.out.println("Timer thread closed connection held by parent, exiting");
        }
    }
}
