package com.sdk.base.framework.b;

import android.annotation.SuppressLint;
import android.content.Context;
import com.sdk.base.module.manager.SDKManager;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: classes.dex */
public class h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3010a = "h";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f3011b = com.sdk.base.framework.d.f.f3030b;
    private static String c = UUID.randomUUID().toString();
    private static final HostnameVerifier d = new i();
    private Context e;
    private l<T> f;

    public h(Context context, l<T> lVar) {
        this.e = context;
        this.f = lVar;
    }

    private ByteArrayOutputStream a(l<T> lVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (lVar != null) {
            try {
                String strB = l.b(this.f.f());
                if (lVar.e().contains("/dro/log/v1.0/log")) {
                    strB = lVar.f().toString();
                }
                ArrayList<File> arrayListC = lVar.c();
                if (arrayListC == null || arrayListC.size() <= 0) {
                    byteArrayOutputStream.write(strB.getBytes("utf-8"));
                } else {
                    byteArrayOutputStream.write(("--" + c + "\r\n").getBytes("utf-8"));
                    byteArrayOutputStream.write("Content-Disposition: form-data; name=\"params\"".getBytes("utf-8"));
                    byteArrayOutputStream.write("\r\n\r\n".getBytes("utf-8"));
                    byteArrayOutputStream.write(strB.getBytes("utf-8"));
                    byteArrayOutputStream.write("\r\n".getBytes("utf-8"));
                    for (int i = 0; i < arrayListC.size(); i++) {
                        File file = arrayListC.get(i);
                        if (file != null) {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            String name = file.getName();
                            byteArrayOutputStream.write(("--" + c + "\r\n").getBytes("utf-8"));
                            byteArrayOutputStream.write(("Content-Disposition: form-data; name=\"" + name + "\"; filename=\"" + name + "\"\r\n").getBytes("utf-8"));
                            byteArrayOutputStream.write("Content-Type: application/octet-stream\r\n".getBytes("utf-8"));
                            byteArrayOutputStream.write("Content-Transfer-Encoding: binary\r\n\r\n".getBytes("utf-8"));
                            byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
                            while (true) {
                                int i2 = fileInputStream.read(bArr);
                                if (i2 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i2);
                            }
                            byteArrayOutputStream.write(("\r\n--" + c + "--\r\n").getBytes("utf-8"));
                            byteArrayOutputStream.flush();
                            fileInputStream.close();
                        }
                    }
                }
            } catch (Exception e) {
                com.sdk.base.framework.g.g.b.b(e.toString());
                com.sdk.base.framework.b.a.c.b(f3010a, e.toString(), Boolean.valueOf(f3011b));
            }
        }
        return byteArrayOutputStream;
    }

    private static boolean b(String str) {
        return (!SDKManager.isIsStrong() || str.contains("/api/netm/v1.0/qhbt") || str.contains("/api/netm/v1.0/qhbv") || str.contains("/dro/netm/v1.0/gmctc") || str.contains("/st/api/v1.0/ses")) ? false : true;
    }

    public final String a() {
        try {
            if (this.f != null) {
                String strA = this.f.a();
                String strE = this.f.e();
                if (strA.equals(k.f3012a.k)) {
                    String strB = l.b(this.f.f());
                    if (!com.sdk.base.framework.b.a.c.b(strB).booleanValue()) {
                        return strE;
                    }
                    return strE + "?" + strB;
                }
                l<T> lVar = this.f;
                if (!com.sdk.base.framework.b.a.c.b((String) null).booleanValue()) {
                    return strE;
                }
                return strE + "?unikey=" + ((String) null);
            }
        } catch (Exception e) {
            com.sdk.base.framework.b.a.c.b(f3010a, e.getMessage(), Boolean.valueOf(f3011b));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0095 A[RETURN] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @SuppressLint({"DefaultLocale"})
    public final HttpURLConnection a(String str) {
        HttpURLConnection httpURLConnectionA;
        HttpURLConnection httpURLConnection;
        a aVar;
        com.sdk.base.framework.g.h.c cVarA;
        com.sdk.base.framework.g.h.c.c.a();
        try {
            CookieHandler.setDefault(new CookieManager());
            HttpURLConnection httpURLConnection2 = null;
            if (com.sdk.base.framework.b.a.c.b(str).booleanValue()) {
                URL url = new URL(str);
                int iA = com.sdk.base.framework.g.h.b.a(this.e, (ArrayList<String>) null).a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!b(str) || iA == com.sdk.base.framework.g.h.c.f3058b.a()) {
                    httpURLConnectionA = null;
                } else {
                    int iB = com.sdk.base.framework.g.a.a.b();
                    if (iB < 23) {
                        String strE = this.f.e();
                        if (b(strE)) {
                            ArrayList arrayList = new ArrayList();
                            if (com.sdk.base.framework.b.a.c.b(strE).booleanValue()) {
                                arrayList.add(strE);
                            }
                            cVarA = com.sdk.base.framework.g.h.b.a(this.e, (ArrayList<String>) arrayList);
                        } else {
                            cVarA = com.sdk.base.framework.g.h.b.a(this.e, (ArrayList<String>) null);
                        }
                        iA = cVarA.a();
                        if (iB <= 21 || iA == com.sdk.base.framework.g.h.c.f3058b.a()) {
                            httpURLConnectionA = null;
                        } else {
                            aVar = new a(this.e, url);
                        }
                        if (httpURLConnectionA == null) {
                            return null;
                        }
                    } else {
                        aVar = new a(this.e, url);
                    }
                    httpURLConnectionA = aVar.a();
                    if (httpURLConnectionA == null) {
                        return null;
                    }
                }
                if (httpURLConnectionA == null) {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                } else {
                    httpURLConnection = httpURLConnectionA;
                    if (iA == com.sdk.base.framework.g.h.c.f3057a.a()) {
                        iA = 2;
                        httpURLConnection = httpURLConnectionA;
                    }
                }
                String protocol = url.getProtocol();
                HttpURLConnection httpURLConnection3 = httpURLConnection;
                if (com.sdk.base.framework.b.a.c.b(protocol).booleanValue()) {
                    httpURLConnection3 = httpURLConnection;
                    if ("https".equals(protocol.toLowerCase(Locale.getDefault()))) {
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
                        TrustManager[] trustManagerArr = {new j()};
                        try {
                            SSLContext sSLContext = SSLContext.getInstance("TLS");
                            sSLContext.init(null, trustManagerArr, new SecureRandom());
                            HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
                            httpsURLConnection.setHostnameVerifier(d);
                            httpURLConnection3 = httpsURLConnection;
                        } catch (Exception e) {
                            com.sdk.base.framework.b.a.c.b(f3010a, e.toString(), Boolean.valueOf(f3011b));
                            throw new Exception("maybe not support https");
                        }
                    }
                }
                httpURLConnection2 = httpURLConnection3;
                com.sdk.base.framework.b.a.c.a(f3010a, "HttpURLConnection consumption: " + (System.currentTimeMillis() - jCurrentTimeMillis), Boolean.valueOf(f3011b));
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setConnectTimeout(30000);
                httpURLConnection2.setReadTimeout(30000);
                httpURLConnection2.setInstanceFollowRedirects(false);
                if (com.sdk.base.framework.g.h.g.c == this.f.b()) {
                    httpURLConnection2.setInstanceFollowRedirects(false);
                }
                httpURLConnection2.setRequestProperty("user-agent", com.sdk.base.framework.g.e.a.a(this.e));
                StringBuilder sb = new StringBuilder();
                sb.append(iA);
                httpURLConnection2.setRequestProperty("netType", sb.toString());
                httpURLConnection2.setRequestProperty(com.umeng.commonsdk.proguard.e.w, "android");
                HashMap<String, Object> mapI = this.f.i();
                if (mapI != null && mapI.size() > 0) {
                    for (Map.Entry<String, Object> entry : mapI.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(value);
                        httpURLConnection2.setRequestProperty(key, sb2.toString());
                    }
                }
            }
            return httpURLConnection2;
        } catch (Exception e2) {
            com.sdk.base.framework.g.g.b.b(e2.toString());
            com.sdk.base.framework.b.a.c.b(f3010a, e2.toString(), Boolean.valueOf(f3011b));
            throw e2;
        }
    }

    public final HttpURLConnection a(HttpURLConnection httpURLConnection) throws IOException {
        String str;
        String str2;
        if (httpURLConnection != null) {
            l<T> lVar = this.f;
            if (lVar == null || !lVar.d()) {
                str = "Content-Type";
                str2 = "application/x-www-form-urlencoded";
            } else {
                str = "Content-Type";
                str2 = "multipart/form-data; boundary=" + c;
            }
            httpURLConnection.setRequestProperty(str, str2);
            httpURLConnection.setRequestProperty("Charset", "UTF-8");
            httpURLConnection.setRequestProperty("connection", "keep-alive");
            if (this.f != null) {
                if (k.f3013b.k.equals(this.f.a())) {
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.connect();
                    ByteArrayOutputStream byteArrayOutputStreamA = a(this.f);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    new String(byteArrayOutputStreamA.toByteArray(), Charset.defaultCharset());
                    outputStream.write(byteArrayOutputStreamA.toByteArray());
                } else {
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.connect();
                }
            }
        }
        return httpURLConnection;
    }

    public final l<T> b() {
        return this.f;
    }

    public final void c() {
        this.f.a(k.f3012a.toString());
    }
}
