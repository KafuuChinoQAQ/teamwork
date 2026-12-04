package com.bytedance.sdk.a.d;

import android.text.TextUtils;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public class k implements com.bytedance.sdk.a.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f1286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SSLSocketFactory f1287b;

    public interface b {
        String a(String str);
    }

    private static boolean a(int i, int i2) {
        return (i == 4 || (100 <= i2 && i2 < 200) || i2 == 204 || i2 == 304) ? false : true;
    }

    protected boolean a(HttpURLConnection httpURLConnection) {
        return false;
    }

    public k() {
        this(null);
    }

    public k(b bVar) {
        this(bVar, null);
    }

    public k(b bVar, SSLSocketFactory sSLSocketFactory) {
        this.f1286a = bVar;
        this.f1287b = sSLSocketFactory;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.sdk.a.g.a
    public com.bytedance.sdk.a.d.b performRequest(c<?> cVar, Map<String, String> map) throws IOException, com.bytedance.sdk.a.f.a {
        String strA;
        String url = cVar.getUrl();
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(cVar.getUserAgent())) {
            map2.put("User-Agent", cVar.getUserAgent());
        }
        map2.putAll(map);
        map2.putAll(cVar.getHeaders());
        b bVar = this.f1286a;
        if (bVar != null) {
            strA = bVar.a(url);
            if (strA == null) {
                throw new IOException("URL blocked by rewriter: " + url);
            }
        } else {
            strA = url;
        }
        HttpURLConnection httpURLConnectionA = a(new URL(strA), cVar);
        try {
            for (String str : map2.keySet()) {
                httpURLConnectionA.setRequestProperty(str, (String) map2.get(str));
            }
            a(httpURLConnectionA, cVar);
            int responseCode = httpURLConnectionA.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if (!a(cVar.getMethod(), responseCode)) {
                com.bytedance.sdk.a.d.b bVar2 = new com.bytedance.sdk.a.d.b(responseCode, a(httpURLConnectionA.getHeaderFields()));
                httpURLConnectionA.disconnect();
                return bVar2;
            }
            return new com.bytedance.sdk.a.d.b(responseCode, a(httpURLConnectionA.getHeaderFields()), httpURLConnectionA.getContentLength(), new a(httpURLConnectionA));
        } catch (Throwable th) {
            if (0 == 0) {
                httpURLConnectionA.disconnect();
            }
            throw th;
        }
    }

    static List<com.bytedance.sdk.a.d.a> a(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    arrayList.add(new com.bytedance.sdk.a.d.a(entry.getKey(), it.next()));
                }
            }
        }
        return arrayList;
    }

    static class a extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HttpURLConnection f1288a;

        a(HttpURLConnection httpURLConnection) {
            super(k.c(httpURLConnection));
            this.f1288a = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this.f1288a.disconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputStream c(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    protected HttpURLConnection a(URL url) throws IOException {
        HttpURLConnection httpURLConnection;
        if (url == null) {
            return null;
        }
        String host = url.getHost();
        String strA = com.bytedance.sdk.a.a.aEz != null ? com.bytedance.sdk.a.a.aEz.a(host) : null;
        if (!TextUtils.isEmpty(strA)) {
            try {
                httpURLConnection = (HttpURLConnection) new URL(url.toString().replaceFirst(host, strA)).openConnection();
                httpURLConnection.setRequestProperty("Host", host);
                if (httpURLConnection == null) {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                }
            } catch (Exception unused) {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
        } else {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        }
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return httpURLConnection;
    }

    private HttpURLConnection a(URL url, c<?> cVar) throws IOException {
        HttpURLConnection httpURLConnectionA = a(url);
        a(cVar);
        int timeoutMs = cVar.getTimeoutMs();
        httpURLConnectionA.setConnectTimeout(timeoutMs);
        httpURLConnectionA.setReadTimeout(timeoutMs);
        httpURLConnectionA.setUseCaches(false);
        httpURLConnectionA.setDoInput(true);
        if ("https".equals(url.getProtocol())) {
            if (a(httpURLConnectionA)) {
                r.g("connection verify by inner", new Object[0]);
            } else {
                SSLSocketFactory sSLSocketFactory = this.f1287b;
                if (sSLSocketFactory == null) {
                    com.bytedance.sdk.a.e.b.a();
                } else {
                    ((HttpsURLConnection) httpURLConnectionA).setSSLSocketFactory(sSLSocketFactory);
                }
            }
        }
        return httpURLConnectionA;
    }

    private void a(c<?> cVar) {
        if (cVar != null) {
            cVar.setIpAddrStr(b(cVar));
        }
    }

    private String b(c<?> cVar) {
        if (cVar == null || cVar.getUrl() == null) {
            return "";
        }
        try {
            return InetAddress.getByName(new URL(cVar.getUrl()).getHost()).getHostAddress();
        } catch (Exception unused) {
            return "";
        }
    }

    static void a(HttpURLConnection httpURLConnection, c<?> cVar) throws IOException, com.bytedance.sdk.a.f.b {
        switch (cVar.getMethod()) {
            case -1:
                byte[] postBody = cVar.getPostBody();
                if (postBody != null) {
                    httpURLConnection.setRequestMethod("POST");
                    a(httpURLConnection, cVar, postBody);
                    return;
                }
                return;
            case 0:
                httpURLConnection.setRequestMethod("GET");
                return;
            case 1:
                httpURLConnection.setRequestMethod("POST");
                b(httpURLConnection, cVar);
                return;
            case 2:
                httpURLConnection.setRequestMethod("PUT");
                b(httpURLConnection, cVar);
                return;
            case 3:
                httpURLConnection.setRequestMethod("DELETE");
                return;
            case 4:
                httpURLConnection.setRequestMethod("HEAD");
                return;
            case 5:
                httpURLConnection.setRequestMethod("OPTIONS");
                return;
            case 6:
                httpURLConnection.setRequestMethod("TRACE");
                return;
            case 7:
                httpURLConnection.setRequestMethod("PATCH");
                b(httpURLConnection, cVar);
                return;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }

    private static void b(HttpURLConnection httpURLConnection, c<?> cVar) throws IOException, com.bytedance.sdk.a.f.b {
        byte[] body = cVar.getBody();
        if (body != null) {
            a(httpURLConnection, cVar, body);
        }
    }

    private static void a(HttpURLConnection httpURLConnection, c<?> cVar, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
            httpURLConnection.setRequestProperty("Content-Type", cVar.getBodyContentType());
        }
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        dataOutputStream.write(bArr);
        dataOutputStream.close();
    }
}
