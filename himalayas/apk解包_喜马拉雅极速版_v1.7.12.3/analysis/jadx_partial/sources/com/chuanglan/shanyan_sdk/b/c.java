package com.chuanglan.shanyan_sdk.b;

import android.annotation.SuppressLint;
import android.content.Context;
import com.chuanglan.shanyan_sdk.c.o;
import com.chuanglan.shanyan_sdk.c.q;
import com.coloros.mcssdk.mode.CommandMessage;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f2429b;
    private Context c;

    c(String str, Context context) {
        this.f2428a = null;
        this.f2429b = null;
        this.f2428a = str;
        this.c = context;
        this.f2429b = new HashMap();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x012d A[Catch: Exception -> 0x0134, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0134, blocks: (B:39:0x00e8, B:66:0x012d), top: B:97:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private void a(f fVar, Map<String, String> map, b bVar, Boolean bool, String str, int i, int i2) throws Throwable {
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream2;
        OutputStream outputStream3;
        OutputStream outputStream4 = null;
        outputStream4 = null;
        outputStream4 = null;
        outputStream4 = null;
        outputStream4 = null;
        outputStream4 = null;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(this.f2428a).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(i);
                    httpURLConnection.setReadTimeout(i2);
                    d(httpURLConnection);
                    if (fVar == f.GET) {
                        httpURLConnection.setRequestMethod("GET");
                        outputStream3 = null;
                    } else if (bool.booleanValue()) {
                        httpURLConnection.setRequestMethod("POST");
                        byte[] bArrL = l(map);
                        String strA = com.chuanglan.shanyan_sdk.c.d.a();
                        String strSubstring = strA.substring(0, 16);
                        String strSubstring2 = strA.substring(16);
                        String strSubstring3 = str.substring(1);
                        String strSubstring4 = str.substring(0, 1);
                        String strA2 = o.a(strA.getBytes(), o.a(strSubstring3));
                        byte[] bArrA = com.chuanglan.shanyan_sdk.c.b.a(bArrL, strSubstring, strSubstring2);
                        httpURLConnection.setRequestProperty("Content-Type", "application/json");
                        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
                        httpURLConnection.setRequestProperty("Data-Key", strSubstring4 + strA2);
                        httpURLConnection.setRequestProperty(CommandMessage.SDK_VERSION, "2.3.0.0");
                        if (com.chuanglan.shanyan_sdk.c.f.a(strA2)) {
                            bVar.a(new byte[0]);
                            if (httpURLConnection != null) {
                                try {
                                    httpURLConnection.disconnect();
                                    return;
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                            return;
                        }
                        outputStream2 = httpURLConnection.getOutputStream();
                        try {
                            outputStream2.write(bArrA);
                            outputStream4 = outputStream2;
                            outputStream3 = null;
                        } catch (Exception e2) {
                            e = e2;
                            outputStream = null;
                            httpURLConnection2 = httpURLConnection;
                            try {
                                bVar.a(e.toString(), e.getClass().getName());
                                if (httpURLConnection2 != null) {
                                    try {
                                        httpURLConnection2.disconnect();
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                if (outputStream2 != null) {
                                    try {
                                        outputStream2.flush();
                                        outputStream2.close();
                                    } catch (Exception e4) {
                                        e4.printStackTrace();
                                    }
                                }
                                if (outputStream != null) {
                                    return;
                                }
                                outputStream.flush();
                                outputStream.close();
                            } catch (Throwable th) {
                                th = th;
                                httpURLConnection = httpURLConnection2;
                                outputStream4 = outputStream2;
                                if (httpURLConnection != null) {
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Exception e5) {
                                        e5.printStackTrace();
                                    }
                                }
                                if (outputStream4 != null) {
                                    try {
                                        outputStream4.flush();
                                        outputStream4.close();
                                    } catch (Exception e6) {
                                        e6.printStackTrace();
                                    }
                                }
                                if (outputStream == null) {
                                    throw th;
                                }
                                try {
                                    outputStream.flush();
                                    outputStream.close();
                                    throw th;
                                } catch (Exception e7) {
                                    e7.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            outputStream = null;
                            outputStream4 = outputStream2;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            if (outputStream4 != null) {
                                outputStream4.flush();
                                outputStream4.close();
                            }
                            if (outputStream == null) {
                                throw th;
                            }
                            outputStream.flush();
                            outputStream.close();
                            throw th;
                        }
                    } else {
                        httpURLConnection.setRequestMethod("POST");
                        byte[] bArrK = k(map);
                        httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                        httpURLConnection.setRequestProperty("Content-Length", Integer.toString(bArrK.length));
                        outputStream3 = httpURLConnection.getOutputStream();
                        try {
                            outputStream3.write(bArrK);
                        } catch (Exception e8) {
                            e = e8;
                            outputStream = outputStream3;
                            outputStream2 = outputStream4;
                            httpURLConnection2 = httpURLConnection;
                            bVar.a(e.toString(), e.getClass().getName());
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            if (outputStream2 != null) {
                                outputStream2.flush();
                                outputStream2.close();
                            }
                            if (outputStream != null) {
                                return;
                            }
                            outputStream.flush();
                            outputStream.close();
                        } catch (Throwable th3) {
                            th = th3;
                            outputStream = outputStream3;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            if (outputStream4 != null) {
                                outputStream4.flush();
                                outputStream4.close();
                            }
                            if (outputStream == null) {
                                throw th;
                            }
                            outputStream.flush();
                            outputStream.close();
                            throw th;
                        }
                    }
                    bVar.d(httpURLConnection);
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Exception e9) {
                            e9.printStackTrace();
                        }
                    }
                    if (outputStream4 != null) {
                        try {
                            outputStream4.flush();
                            outputStream4.close();
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                    if (outputStream3 != null) {
                        outputStream3.flush();
                        outputStream3.close();
                    }
                } catch (Exception e11) {
                    e = e11;
                    outputStream2 = null;
                    outputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    outputStream = null;
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        } catch (Exception e13) {
            e = e13;
            outputStream2 = null;
            outputStream = null;
        } catch (Throwable th5) {
            th = th5;
            outputStream = null;
            httpURLConnection = null;
        }
    }

    private void a(HttpsURLConnection httpsURLConnection) {
        for (Map.Entry<String, String> entry : this.f2429b.entrySet()) {
            httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0137 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x015f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0144 A[Catch: Exception -> 0x014b, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x014b, blocks: (B:42:0x00ff, B:69:0x0144), top: B:98:0x0001 }] */
    private void b(f fVar, Map<String, String> map, b bVar, Boolean bool, String str, int i, int i2) throws Throwable {
        OutputStream outputStream;
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream2;
        OutputStream outputStream3;
        OutputStream outputStream4 = null;
        outputStream4 = null;
        outputStream4 = null;
        outputStream4 = null;
        outputStream4 = null;
        outputStream4 = null;
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            try {
                httpsURLConnection = (HttpsURLConnection) new URL(this.f2428a).openConnection();
                try {
                    if (com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals((String) q.b(this.c, "ssl", "1"))) {
                        b(httpsURLConnection);
                    }
                    httpsURLConnection.setConnectTimeout(i);
                    httpsURLConnection.setReadTimeout(i2);
                    a(httpsURLConnection);
                    if (fVar == f.GET) {
                        httpsURLConnection.setRequestMethod("GET");
                        outputStream3 = null;
                    } else if (bool.booleanValue()) {
                        httpsURLConnection.setRequestMethod("POST");
                        byte[] bArrL = l(map);
                        String strA = com.chuanglan.shanyan_sdk.c.d.a();
                        String strSubstring = strA.substring(0, 16);
                        String strSubstring2 = strA.substring(16);
                        String strSubstring3 = str.substring(1);
                        String strSubstring4 = str.substring(0, 1);
                        String strA2 = o.a(strA.getBytes(), o.a(strSubstring3));
                        byte[] bArrA = com.chuanglan.shanyan_sdk.c.b.a(bArrL, strSubstring, strSubstring2);
                        httpsURLConnection.setRequestProperty("Content-Type", "application/json");
                        httpsURLConnection.setRequestProperty("Content-Encoding", "gzip");
                        httpsURLConnection.setRequestProperty("Data-Key", strSubstring4 + strA2);
                        httpsURLConnection.setRequestProperty(CommandMessage.SDK_VERSION, "2.3.0.0");
                        if (com.chuanglan.shanyan_sdk.c.f.a(strA2)) {
                            bVar.a(new byte[0]);
                            if (httpsURLConnection != null) {
                                try {
                                    httpsURLConnection.disconnect();
                                    return;
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                            return;
                        }
                        outputStream2 = httpsURLConnection.getOutputStream();
                        try {
                            outputStream2.write(bArrA);
                            outputStream4 = outputStream2;
                            outputStream3 = null;
                        } catch (Exception e2) {
                            e = e2;
                            outputStream = null;
                            httpsURLConnection2 = httpsURLConnection;
                            try {
                                bVar.a(e.toString(), e.getClass().getName());
                                if (httpsURLConnection2 != null) {
                                    try {
                                        httpsURLConnection2.disconnect();
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                if (outputStream2 != null) {
                                    try {
                                        outputStream2.flush();
                                        outputStream2.close();
                                    } catch (Exception e4) {
                                        e4.printStackTrace();
                                    }
                                }
                                if (outputStream != null) {
                                    return;
                                }
                                outputStream.flush();
                                outputStream.close();
                            } catch (Throwable th) {
                                th = th;
                                httpsURLConnection = httpsURLConnection2;
                                outputStream4 = outputStream2;
                                if (httpsURLConnection != null) {
                                    try {
                                        httpsURLConnection.disconnect();
                                    } catch (Exception e5) {
                                        e5.printStackTrace();
                                    }
                                }
                                if (outputStream4 != null) {
                                    try {
                                        outputStream4.flush();
                                        outputStream4.close();
                                    } catch (Exception e6) {
                                        e6.printStackTrace();
                                    }
                                }
                                if (outputStream == null) {
                                    throw th;
                                }
                                try {
                                    outputStream.flush();
                                    outputStream.close();
                                    throw th;
                                } catch (Exception e7) {
                                    e7.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            outputStream = null;
                            outputStream4 = outputStream2;
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                            if (outputStream4 != null) {
                                outputStream4.flush();
                                outputStream4.close();
                            }
                            if (outputStream == null) {
                                throw th;
                            }
                            outputStream.flush();
                            outputStream.close();
                            throw th;
                        }
                    } else {
                        httpsURLConnection.setRequestMethod("POST");
                        byte[] bArrK = k(map);
                        httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                        httpsURLConnection.setRequestProperty("Content-Length", Integer.toString(bArrK.length));
                        outputStream3 = httpsURLConnection.getOutputStream();
                        try {
                            outputStream3.write(bArrK);
                        } catch (Exception e8) {
                            e = e8;
                            outputStream = outputStream3;
                            outputStream2 = outputStream4;
                            httpsURLConnection2 = httpsURLConnection;
                            bVar.a(e.toString(), e.getClass().getName());
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                            if (outputStream2 != null) {
                                outputStream2.flush();
                                outputStream2.close();
                            }
                            if (outputStream != null) {
                                return;
                            }
                            outputStream.flush();
                            outputStream.close();
                        } catch (Throwable th3) {
                            th = th3;
                            outputStream = outputStream3;
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                            if (outputStream4 != null) {
                                outputStream4.flush();
                                outputStream4.close();
                            }
                            if (outputStream == null) {
                                throw th;
                            }
                            outputStream.flush();
                            outputStream.close();
                            throw th;
                        }
                    }
                    bVar.a(httpsURLConnection);
                    if (httpsURLConnection != null) {
                        try {
                            httpsURLConnection.disconnect();
                        } catch (Exception e9) {
                            e9.printStackTrace();
                        }
                    }
                    if (outputStream4 != null) {
                        try {
                            outputStream4.flush();
                            outputStream4.close();
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                    if (outputStream3 != null) {
                        outputStream3.flush();
                        outputStream3.close();
                    }
                } catch (Exception e11) {
                    e = e11;
                    outputStream2 = null;
                    outputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    outputStream = null;
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        } catch (Exception e13) {
            e = e13;
            outputStream2 = null;
            outputStream = null;
        } catch (Throwable th5) {
            th = th5;
            outputStream = null;
            httpsURLConnection = null;
        }
    }

    private static void b(HttpsURLConnection httpsURLConnection) {
        try {
            TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.chuanglan.shanyan_sdk.b.c.1
                @Override // javax.net.ssl.X509TrustManager
                @SuppressLint({"TrustAllX509TrustManager"})
                public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
                }

                @Override // javax.net.ssl.X509TrustManager
                @SuppressLint({"TrustAllX509TrustManager"})
                public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
                }

                @Override // javax.net.ssl.X509TrustManager
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            }};
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
            HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() { // from class: com.chuanglan.shanyan_sdk.b.c.2
                @Override // javax.net.ssl.HostnameVerifier
                @SuppressLint({"BadHostnameVerifier"})
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
        } catch (Exception unused) {
        }
    }

    private void d(HttpURLConnection httpURLConnection) {
        for (Map.Entry<String, String> entry : this.f2429b.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    private byte[] k(Map<String, String> map) {
        if (map == null) {
            return new byte[0];
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(URLEncoder.encode(entry.getKey(), "utf-8"));
            sb.append("=");
            sb.append(URLEncoder.encode(entry.getValue(), "utf-8"));
            sb.append("&");
        }
        return (sb.length() > 0 ? sb.substring(0, sb.length() - 1) : sb.toString()).getBytes("utf-8");
    }

    private byte[] l(Map<String, String> map) {
        return map == null ? new byte[0] : com.chuanglan.shanyan_sdk.c.b.b(new JSONObject(map).toString());
    }

    void a(f fVar, Map<String, String> map, b bVar, Boolean bool, String str) throws Throwable {
        Integer num = (Integer) q.b(this.c, "initTimeOut", 4);
        if (num == null) {
            num = 4;
        }
        int iIntValue = (num.intValue() * 1000) / 2;
        int iIntValue2 = (num.intValue() * 1000) / 2;
        if (this.f2428a.startsWith("https")) {
            b(fVar, map, bVar, bool, str, iIntValue, iIntValue2);
        } else {
            a(fVar, map, bVar, bool, str, iIntValue, iIntValue2);
        }
    }

    public void a(Map<String, String> map, b bVar, Boolean bool, String str) throws Throwable {
        a(f.POST, map, bVar, bool, str);
    }
}
