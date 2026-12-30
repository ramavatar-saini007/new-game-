package Extensions;

import Runtime.Log;
import Runtime.MMFRuntime;
import Services.CFile;
import Util.Base64;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.ConnectException;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManagerFactory;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes13.dex */
public class CRunGetThread extends Thread {
    static String CNHost = null;
    static final int GETCP_FROMAPP = 1;
    static final int GETCP_FROMWEBPAGE = 0;
    static final int GETCP_UTF8 = 2;
    static final int GETFLAG_CPMASK = 3;
    int CodePage;
    String Hosts;
    String Password;
    int Ports;
    int Timeout;
    String Username;
    boolean firstTime;
    int statusCode;
    URL url;
    boolean isHttps = false;
    int Flags = 0;
    boolean times = true;
    String text = "";
    volatile Boolean finished = false;
    volatile Boolean timeout = false;
    HashMap<String, String> postHeader = new HashMap<>();
    HashMap<String, String> postData = new HashMap<>();
    String charset = "UTF-8";
    int responseCode = 0;
    boolean fastTrack = false;

    public CRunGetThread() {
        this.firstTime = true;
        this.firstTime = true;
    }

    private String makePostDataString(HashMap<String, String> params) throws UnsupportedEncodingException {
        StringBuilder result = new StringBuilder();
        boolean first = true;
        for (Map.Entry<String, String> entry : params.entrySet()) {
            if (first) {
                first = false;
            } else {
                result.append(Typography.amp);
            }
            result.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
            result.append('=');
            result.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
        }
        return result.toString();
    }

    private String getContentTypeString(HttpURLConnection connection) {
        String contentType = connection.getContentType();
        String charset = CFile.charset;
        if (contentType == null) {
            return Charset.defaultCharset().name();
        }
        String[] values = contentType.split(";");
        for (String str : values) {
            String value = str.trim();
            if (value.toLowerCase().startsWith("charset=")) {
                charset = value.substring("charset=".length());
            }
        }
        if ("".equals(charset)) {
            return "UTF-8";
        }
        return charset;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00fc  */
    private String getContentAccordingCodePage(InputStream stream, String contentType) {
        boolean start_read;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        boolean start_read2 = true;
        try {
            byte[] chunk = new byte[4096];
            int nPos = 0;
            while (true) {
                try {
                    int bytesRead = stream.read(chunk);
                    if (bytesRead <= 0) {
                        break;
                    }
                    try {
                        outputStream.write(chunk, 0, bytesRead);
                        if (start_read2) {
                            start_read2 = false;
                            if (chunk[0] == 239 && chunk[1] == 187 && chunk[2] == 191) {
                                nPos = 3;
                                this.charset = "UTF-8";
                            }
                        }
                    } catch (IOException e) {
                        e = e;
                    }
                    e = e;
                } catch (IOException e2) {
                    e = e2;
                }
                if (MMFRuntime.isDebuggable) {
                    e.printStackTrace();
                }
                return this.text;
            }
            byte[] recvBytes = outputStream.toByteArray();
            outputStream.close();
            if (this.charset != null) {
                this.text = new String(recvBytes, nPos, recvBytes.length - nPos, this.charset);
                start_read = start_read2;
            } else {
                this.text = new String(recvBytes, nPos, recvBytes.length - nPos, StandardCharsets.ISO_8859_1);
                try {
                    if (this.text.contains("charset")) {
                        String textTmp = this.text;
                        int start = textTmp.indexOf("charset=", 1);
                        int end1 = textTmp.indexOf(">", start);
                        int end2 = textTmp.indexOf(" ", start);
                        int end3 = textTmp.indexOf(";", start);
                        try {
                            int end4 = textTmp.indexOf("/", start);
                            start_read = start_read2;
                            int end = Math.min(end1, Math.min(end2, Math.min(end3, end4)));
                            String charsetName = textTmp.substring(textTmp.indexOf("=", start), end).replace("\"", "");
                            this.charset = charsetName.replace("=", "");
                            this.text = new String(recvBytes, nPos, recvBytes.length - nPos, this.charset);
                        } catch (IOException e3) {
                            e = e3;
                            if (MMFRuntime.isDebuggable) {
                                e.printStackTrace();
                            }
                        }
                    } else {
                        start_read = start_read2;
                        if (contentType != null) {
                            this.text = new String(recvBytes, nPos, recvBytes.length - nPos, contentType);
                        } else {
                            this.text = new String(recvBytes, nPos, recvBytes.length - nPos, "UTF-8");
                        }
                    }
                } catch (IOException e4) {
                    e = e4;
                }
            }
        } catch (IOException e5) {
            e = e5;
        }
        return this.text;
    }

    static class LocalHostnameVerifier implements HostnameVerifier {
        boolean verified = false;

        LocalHostnameVerifier() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String hostname, SSLSession session) {
            Log.Log("verification: " + hostname + " " + session.getPeerHost());
            this.verified = true;
            return true;
        }
    }

    private void DoHttpURL() throws Exception {
        HttpURLConnection conn = (HttpURLConnection) this.url.openConnection();
        if (this.Timeout > 0) {
            conn.setReadTimeout(this.Timeout);
            conn.setConnectTimeout(this.Timeout);
        }
        conn.setDoInput(true);
        if (this.charset != null) {
            conn.setRequestProperty("Accept-Charset", this.charset);
        }
        HttpCookie cookie = new HttpCookie("lang", "us");
        cookie.setDomain(this.url.toString());
        cookie.setPath("/");
        cookie.setVersion(0);
        CookieManager cookieManager = new CookieManager();
        CookieHandler.setDefault(cookieManager);
        cookieManager.getCookieStore().add(new URI(this.url.toString()), cookie);
        if (this.url.getUserInfo() != null) {
            String basicAuth = "Basic " + new String(Base64.encode(this.url.getUserInfo().getBytes()));
            conn.setRequestProperty("Authorization", basicAuth);
        } else if (this.Username != null && this.Password != null && this.Username.length() > 0 && this.Password.length() > 0) {
            String userPassword = this.Username + ":" + this.Password;
            String encoding = Base64.encode(userPassword.getBytes());
            conn.setRequestProperty("Authorization", "Basic " + encoding);
        }
        if (this.postHeader != null && !this.postHeader.isEmpty()) {
            for (String field : this.postHeader.keySet()) {
                String newValue = this.postHeader.get(field);
                conn.addRequestProperty(field, newValue);
            }
        }
        if (this.postData != null && !this.postData.values().isEmpty()) {
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            OutputStream os = conn.getOutputStream();
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
            writer.write(makePostDataString(this.postData));
            writer.flush();
            writer.close();
            os.close();
        } else {
            conn.setRequestMethod("GET");
        }
        this.statusCode = conn.getResponseCode();
        this.text = getContentAccordingCodePage(conn.getInputStream(), getContentTypeString(conn));
        this.responseCode = this.statusCode;
        if (this.statusCode == 200) {
            this.times = false;
        }
        if (conn != null) {
            conn.disconnect();
        }
        this.finished = true;
    }

    private void DoHttpsURL() throws Exception {
        HttpsURLConnection conn = setUpHttpsConnection(this.url, null);
        if (this.Timeout > 0) {
            conn.setReadTimeout(this.Timeout);
            conn.setConnectTimeout(this.Timeout);
        }
        conn.setDoInput(true);
        if (this.charset != null) {
            conn.setRequestProperty("Accept-Charset", this.charset);
        }
        HttpCookie cookie = new HttpCookie("lang", "us");
        cookie.setDomain(this.url.toString());
        cookie.setPath("/");
        cookie.setVersion(0);
        CookieManager cookieManager = new CookieManager();
        CookieHandler.setDefault(cookieManager);
        cookieManager.getCookieStore().add(this.url.toURI(), cookie);
        if (this.url.getUserInfo() != null) {
            String basicAuth = "Basic " + new String(Base64.encode(this.url.getUserInfo().getBytes()));
            conn.setRequestProperty("Authorization", basicAuth);
        } else if (this.Username != null && this.Password != null && this.Username.length() > 0 && this.Password.length() > 0) {
            String userPassword = this.Username + ":" + this.Password;
            String encoding = Base64.encode(userPassword.getBytes());
            conn.setRequestProperty("Authorization", "Basic " + encoding);
        }
        String userPassword2 = CNHost;
        if (userPassword2.length() > 0) {
            HostnameVerifier defaultVerifier = new HostnameVerifier() { // from class: Extensions.CRunGetThread.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String hostname, SSLSession session) {
                    Log.Log("Host: " + hostname + " Session Host: " + session.getPeerHost() + " and CN Host: " + CRunGetThread.CNHost);
                    if (hostname.equalsIgnoreCase(CRunGetThread.CNHost)) {
                        return true;
                    }
                    HostnameVerifier hv = HttpsURLConnection.getDefaultHostnameVerifier();
                    return hv.verify(hostname, session);
                }
            };
            conn.setHostnameVerifier(defaultVerifier);
        }
        if (this.postHeader != null && !this.postHeader.isEmpty()) {
            for (String field : this.postHeader.keySet()) {
                String newValue = this.postHeader.get(field);
                conn.addRequestProperty(field, newValue);
            }
        }
        if (this.postData != null && !this.postData.values().isEmpty()) {
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            OutputStream os = conn.getOutputStream();
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
            writer.write(makePostDataString(this.postData));
            writer.flush();
            writer.close();
            os.close();
        } else {
            conn.setRequestMethod("GET");
        }
        this.statusCode = conn.getResponseCode();
        this.text = getContentAccordingCodePage(conn.getInputStream(), getContentTypeString(conn));
        this.responseCode = this.statusCode;
        if (this.statusCode != 200) {
            this.times = false;
        }
        if (conn != null) {
            conn.disconnect();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.responseCode = 0;
        this.statusCode = 0;
        try {
            try {
                switch (this.Flags & 3) {
                    case 0:
                        this.charset = null;
                        break;
                    case 1:
                        this.charset = ReverseCharset(this.CodePage);
                        break;
                    case 2:
                        this.charset = "UTF-8";
                        break;
                }
                if (this.isHttps) {
                    DoHttpsURL();
                } else {
                    DoHttpURL();
                }
            } catch (Exception e) {
                Log.Log("" + e.toString());
                if (e instanceof UnknownHostException) {
                    this.responseCode = 12007;
                    this.timeout = true;
                } else if (e instanceof SocketTimeoutException) {
                    this.responseCode = 408;
                    this.timeout = true;
                } else if (e instanceof SSLHandshakeException) {
                    this.responseCode = 12044;
                    this.timeout = true;
                } else if (e instanceof ConnectException) {
                    this.responseCode = 522;
                    this.timeout = true;
                } else if (e instanceof SSLPeerUnverifiedException) {
                    this.responseCode = TypedValues.Cycle.TYPE_ALPHA;
                    this.timeout = true;
                } else {
                    this.responseCode = this.statusCode;
                }
            }
        } finally {
            this.finished = true;
        }
    }

    private String ReverseCharset(int uCodePage) {
        if (uCodePage == 28591) {
            return CFile.charset;
        }
        if (uCodePage == 28592) {
            return "iso-8859-2";
        }
        if (uCodePage == 28593) {
            return "iso-8859-3";
        }
        if (uCodePage == 28594) {
            return "iso-8859-4";
        }
        if (uCodePage == 28595) {
            return "iso-8859-5";
        }
        if (uCodePage == 28596) {
            return "iso-8859-6";
        }
        if (uCodePage == 28597) {
            return "iso-8859-7";
        }
        if (uCodePage == 28598) {
            return "iso-8859-8";
        }
        if (uCodePage == 1251) {
            return "windows-1251";
        }
        if (uCodePage == 1252) {
            return "windows-1252";
        }
        if (uCodePage == 1253) {
            return "windows-1253";
        }
        if (uCodePage == 1254) {
            return "windows-1254";
        }
        if (uCodePage == 1255) {
            return "windows-1255";
        }
        if (uCodePage == 20936) {
            return "gb2312";
        }
        if (uCodePage == 936) {
            return "gbk";
        }
        if (uCodePage == 950) {
            return "big5";
        }
        if (uCodePage == 20866) {
            return "koi8-r";
        }
        if (uCodePage == 51932) {
            return "euc-jp";
        }
        if (uCodePage == 51949) {
            return "euc-kr";
        }
        if (uCodePage == 51936) {
            return "euc-cn";
        }
        if (uCodePage == 50222) {
            return "iso-2022-jp";
        }
        if (uCodePage == 50225) {
            return "iso-2022-kr";
        }
        if (uCodePage == 65001 || uCodePage == 0) {
            return CFile.charsetU8;
        }
        return null;
    }

    public static HttpsURLConnection setUpHttpsConnection(URL url, String file_cert) {
        CNHost = "";
        try {
            HttpsURLConnection urlConnection = (HttpsURLConnection) url.openConnection();
            SSLContext context = SSLContext.getInstance("TLS");
            if (file_cert != null) {
                File certFile = new File(new URI("file:///android_assets/" + file_cert));
                if (certFile.exists()) {
                    throw new IOException("file not found");
                }
                CertificateFactory cf = CertificateFactory.getInstance("X.509");
                InputStream caInput = new BufferedInputStream(MMFRuntime.inst.getAssets().open(file_cert));
                Certificate ca = cf.generateCertificate(caInput);
                System.out.println("ca=" + ((X509Certificate) ca).getSubjectDN());
                String keyStoreType = KeyStore.getDefaultType();
                KeyStore keyStore = KeyStore.getInstance(keyStoreType);
                keyStore.load(null, null);
                keyStore.setCertificateEntry(((X509Certificate) ca).getSubjectDN().getName(), ca);
                String tmfAlgorithm = TrustManagerFactory.getDefaultAlgorithm();
                TrustManagerFactory tmf = TrustManagerFactory.getInstance(tmfAlgorithm);
                tmf.init(keyStore);
                context.init(null, tmf.getTrustManagers(), null);
            } else {
                Certificate ca2 = GetIfCertExist(url.getHost());
                if (ca2 == null) {
                    context.init(null, null, new SecureRandom());
                } else {
                    String keyStoreType2 = KeyStore.getDefaultType();
                    KeyStore keyStore2 = KeyStore.getInstance(keyStoreType2);
                    keyStore2.load(null, null);
                    keyStore2.setCertificateEntry(((X509Certificate) ca2).getSubjectDN().getName(), ca2);
                    String tmfAlgorithm2 = TrustManagerFactory.getDefaultAlgorithm();
                    TrustManagerFactory tmf2 = TrustManagerFactory.getInstance(tmfAlgorithm2);
                    tmf2.init(keyStore2);
                    context.init(null, tmf2.getTrustManagers(), new SecureRandom());
                    CNHost = GetCNEasyWay(((X509Certificate) ca2).getSubjectX500Principal().getName());
                }
                urlConnection.setSSLSocketFactory(context.getSocketFactory());
            }
            return urlConnection;
        } catch (Exception ex) {
            Log.Log("Failed to establish SSL connection to server: " + ex.toString());
            return null;
        }
    }

    private static Certificate GetIfCertExist(String szHost) {
        try {
            KeyStore ks = KeyStore.getInstance("AndroidCAStore");
            if (ks == null) {
                return null;
            }
            ks.load(null, null);
            Enumeration<String> enumerationAliases = ks.aliases();
            while (enumerationAliases.hasMoreElements()) {
                String alias = enumerationAliases.nextElement();
                X509Certificate cert = (X509Certificate) ks.getCertificate(alias);
                Log.Log("Certificate: " + cert.getIssuerDN().getName());
                if (cert.getIssuerDN().getName().contains(szHost)) {
                    Certificate ca = ks.getCertificate(alias);
                    return ca;
                }
            }
            return null;
        } catch (IOException e) {
            if (!MMFRuntime.isDebuggable) {
                return null;
            }
            e.printStackTrace();
            return null;
        } catch (KeyStoreException e2) {
            if (!MMFRuntime.isDebuggable) {
                return null;
            }
            e2.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e3) {
            if (!MMFRuntime.isDebuggable) {
                return null;
            }
            e3.printStackTrace();
            return null;
        } catch (CertificateException e4) {
            if (!MMFRuntime.isDebuggable) {
                return null;
            }
            e4.printStackTrace();
            return null;
        }
    }

    private static String GetCNEasyWay(String subject) {
        String CN = "";
        String[] fields = subject.split(",");
        for (String field : fields) {
            String[] values = field.split("=");
            if (values[0].contentEquals("CN")) {
                CN = values[1];
            }
        }
        return CN;
    }
}
