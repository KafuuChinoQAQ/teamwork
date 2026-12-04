package com.pgl.a.a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.vivo.push.util.VivoPushException;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.security.SecureRandom;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    private static HostnameVerifier aUB = new c();
    private Handler aUA;
    private HandlerThread aUz;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2948b;
    private String c;
    private int d;
    private int e;
    private byte[] f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2947a = "";
    private int g = -1;
    private byte[] h = null;
    private int i = VivoPushException.REASON_CODE_ACCESS;
    private int j = 1;
    private int k = 0;
    private boolean l = false;
    private boolean o = false;
    private HttpURLConnection aUC = null;

    public b(Context context, String str) {
        str = (str == null || str.length() <= 0) ? "" : str;
        this.f2948b = context;
        this.c = str;
    }

    private void a(int i) throws ProtocolException {
        String str;
        switch (i) {
            case 1:
                str = "POST";
                break;
            case 2:
            default:
                str = "GET";
                break;
            case 3:
                str = "PUT";
                break;
            case 4:
                str = "DELETE";
                break;
            case 5:
                str = "HEAD";
                break;
            case 6:
                str = "TRACE";
                break;
        }
        this.aUC.setRequestMethod(str);
    }

    private void a(int i, int i2, byte[] bArr) {
        this.d = i;
        this.e = i2;
        this.f = bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d9  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean a() {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        HttpURLConnection httpURLConnection2;
        boolean z = false;
        try {
            try {
                URL url = new URL(this.f2947a);
                if (this.o) {
                    TrustManager[] trustManagerArr = {new d()};
                    SSLContext sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, trustManagerArr, new SecureRandom());
                    HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
                    httpURLConnection = (HttpURLConnection) url.openConnection(Proxy.NO_PROXY);
                } else {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                }
                this.aUC = httpURLConnection;
                if ("https".equals(url.getProtocol().toLowerCase())) {
                    ((HttpsURLConnection) this.aUC).setHostnameVerifier(aUB);
                }
                this.aUC.setConnectTimeout(this.i);
                this.aUC.setReadTimeout(this.i);
                a(this.d);
                b(this.e);
                if (this.f != null && this.f.length > 0) {
                    this.aUC.setDoOutput(true);
                    OutputStream outputStream = this.aUC.getOutputStream();
                    outputStream.write(this.f);
                    outputStream.flush();
                    outputStream.close();
                }
                this.aUC.connect();
                try {
                    this.g = this.aUC.getResponseCode();
                    inputStream = this.aUC.getInputStream();
                    try {
                        this.h = c(inputStream);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable unused) {
                    inputStream = null;
                }
                httpURLConnection2 = this.aUC;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                    this.aUC = null;
                }
                z = true;
            } catch (Throwable th2) {
                th2.printStackTrace();
                HttpURLConnection httpURLConnection3 = this.aUC;
                if (httpURLConnection3 != null) {
                    httpURLConnection3.disconnect();
                    this.aUC = null;
                }
            }
            if (z) {
                b(this.g, this.h);
            }
            return z;
        } catch (Throwable th3) {
            HttpURLConnection httpURLConnection4 = this.aUC;
            if (httpURLConnection4 != null) {
                httpURLConnection4.disconnect();
                this.aUC = null;
            }
            throw th3;
        }
    }

    private void b(int i) {
        String str;
        HttpURLConnection httpURLConnection;
        String str2;
        StringBuilder sb;
        switch (i) {
            case 1:
                str = "application/json; charset=utf-8";
                break;
            case 2:
                str = "application/octet-stream";
                break;
            default:
                str = "";
                break;
        }
        if (str.length() > 0) {
            this.aUC.addRequestProperty("Content-Type", str);
        }
        this.aUC.addRequestProperty("Cookie", "sessionid=" + this.c);
        try {
            String language = Locale.getDefault().getLanguage();
            if (language.equalsIgnoreCase("zh")) {
                httpURLConnection = this.aUC;
                str2 = "Accept-Language";
                sb = new StringBuilder();
                sb.append(Locale.getDefault().toString());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(language);
                sb.append(";q=0.9");
            } else {
                httpURLConnection = this.aUC;
                str2 = "Accept-Language";
                sb = new StringBuilder();
                sb.append(Locale.getDefault().toString());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(language);
                sb.append(";q=0.9,en-US;q=0.6,en;q=0.4");
            }
            httpURLConnection.addRequestProperty(str2, sb.toString());
        } catch (Throwable unused) {
        }
    }

    private byte[] c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
        while (true) {
            int i = inputStream.read(bArr, 0, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            if (i <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    static /* synthetic */ int g(b bVar) {
        int i = bVar.k;
        bVar.k = i + 1;
        return i;
    }

    public synchronized void b(int i, int i2, byte[] bArr) {
        if (this.l) {
            return;
        }
        this.j = 2;
        a(i, i2, bArr);
        this.l = true;
        this.k = 0;
        this.aUz = new HandlerThread("request");
        this.aUz.start();
        this.aUA = new Handler(this.aUz.getLooper(), new Handler.Callback() { // from class: com.pgl.a.a.b.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (b.this.k >= b.this.j) {
                    b.this.l = false;
                    b.this.k = 0;
                    b.this.aUz.quit();
                    return false;
                }
                if (!b.this.a()) {
                    b.this.aUA.sendEmptyMessageDelayed(1, b.this.i * 1);
                    b.g(b.this);
                    return false;
                }
                b.this.l = false;
                b.this.k = 0;
                b.this.aUz.quit();
                return true;
            }
        });
        this.aUA.sendEmptyMessage(1);
    }

    public abstract boolean b(int i, byte[] bArr);
}
