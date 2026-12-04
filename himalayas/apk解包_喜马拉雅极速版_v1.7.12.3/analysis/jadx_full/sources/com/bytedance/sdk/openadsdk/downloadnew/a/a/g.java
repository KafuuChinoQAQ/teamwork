package com.bytedance.sdk.openadsdk.downloadnew.a.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes.dex */
public class g implements com.ss.android.socialbase.downloader.h.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final WeakReference<Context> f2022a;

    public g(Context context) {
        this.f2022a = new WeakReference<>(context);
    }

    @Override // com.ss.android.socialbase.downloader.h.f
    public com.ss.android.socialbase.downloader.h.e a(int i, String str, List<com.ss.android.socialbase.downloader.f.e> list) throws IOException {
        final int responseCode;
        final HttpURLConnection httpURLConnectionA = a(str, list);
        if (httpURLConnectionA == null || (responseCode = httpURLConnectionA.getResponseCode()) < 200 || responseCode >= 300) {
            return null;
        }
        final Map<String, String> mapA = a(httpURLConnectionA);
        InputStream inputStream = httpURLConnectionA.getInputStream();
        String contentEncoding = httpURLConnectionA.getContentEncoding();
        final InputStream gZIPInputStream = (TextUtils.isEmpty(contentEncoding) || !contentEncoding.contains("gzip")) ? inputStream : new GZIPInputStream(inputStream);
        return new com.ss.android.socialbase.downloader.h.e() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.g.1
            @Override // com.ss.android.socialbase.downloader.h.c
            public void c() {
            }

            @Override // com.ss.android.socialbase.downloader.h.e
            public InputStream a() {
                return gZIPInputStream;
            }

            @Override // com.ss.android.socialbase.downloader.h.c
            public String a(String str2) {
                return (String) mapA.get(str2);
            }

            @Override // com.ss.android.socialbase.downloader.h.c
            public int b() {
                return responseCode;
            }

            @Override // com.ss.android.socialbase.downloader.h.e
            public void d() {
                try {
                    httpURLConnectionA.disconnect();
                } catch (Exception unused) {
                }
            }
        };
    }

    private HttpURLConnection a(String str, List<com.ss.android.socialbase.downloader.f.e> list) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("https")) {
                a.a();
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setRequestProperty("accept", "*/*");
                httpURLConnection.setRequestProperty("connection", "Keep-Alive");
                if (list != null && !list.isEmpty()) {
                    for (com.ss.android.socialbase.downloader.f.e eVar : list) {
                        httpURLConnection.setRequestProperty(eVar.a(), eVar.b());
                    }
                }
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                return ((responseCode < 200 || responseCode >= 300) && responseCode >= 300 && responseCode < 400) ? a(httpURLConnection.getHeaderField("Location"), list) : httpURLConnection;
            } catch (Exception unused) {
                return httpURLConnection;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    private Map<String, String> a(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        int size = httpURLConnection.getHeaderFields().size();
        for (int i = 0; i < size; i++) {
            map.put(httpURLConnection.getHeaderFieldKey(i), httpURLConnection.getHeaderField(i));
        }
        return map;
    }

    static class a {
        public static void a() {
            HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.g.a.1
                @Override // javax.net.ssl.HostnameVerifier
                @SuppressLint({"BadHostnameVerifier"})
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
            HttpsURLConnection.setDefaultSSLSocketFactory(new h());
        }
    }
}
