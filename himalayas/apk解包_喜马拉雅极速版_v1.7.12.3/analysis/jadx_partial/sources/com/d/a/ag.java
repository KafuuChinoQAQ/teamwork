package com.d.a;

import android.content.Context;
import android.net.Uri;
import android.net.http.HttpResponseCache;
import android.os.Build;
import com.ximalaya.ting.android.loginservice.ILoginResultCode;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class ag implements j {
    static volatile Object bbS;
    private final Context context;
    private static final Object lock = new Object();
    private static final ThreadLocal<StringBuilder> bbT = new ThreadLocal<StringBuilder>() { // from class: com.d.a.ag.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: By, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public ag(Context context) {
        this.context = context.getApplicationContext();
    }

    protected HttpURLConnection l(Uri uri) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri.toString()).openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(ILoginResultCode.ACCOUNT_FROZE);
        return httpURLConnection;
    }

    @Override // com.d.a.j
    public j.a a(Uri uri, int i) throws IOException {
        String string;
        if (Build.VERSION.SDK_INT >= 14) {
            be(this.context);
        }
        HttpURLConnection httpURLConnectionL = l(uri);
        httpURLConnectionL.setUseCaches(true);
        if (i != 0) {
            if (q.gn(i)) {
                string = "only-if-cached,max-age=2147483647";
            } else {
                StringBuilder sb = bbT.get();
                sb.setLength(0);
                if (!q.gl(i)) {
                    sb.append("no-cache");
                }
                if (!q.gm(i)) {
                    if (sb.length() > 0) {
                        sb.append(',');
                    }
                    sb.append("no-store");
                }
                string = sb.toString();
            }
            httpURLConnectionL.setRequestProperty("Cache-Control", string);
        }
        int responseCode = httpURLConnectionL.getResponseCode();
        if (responseCode >= 300) {
            httpURLConnectionL.disconnect();
            throw new j.b(responseCode + " " + httpURLConnectionL.getResponseMessage(), i, responseCode);
        }
        return new j.a(httpURLConnectionL.getInputStream(), ah.cX(httpURLConnectionL.getHeaderField("X-Android-Response-Source")), httpURLConnectionL.getHeaderFieldInt("Content-Length", -1));
    }

    @Override // com.d.a.j
    public void shutdown() {
        if (Build.VERSION.SDK_INT < 14 || bbS == null) {
            return;
        }
        a.aU(bbS);
    }

    private static void be(Context context) {
        if (bbS == null) {
            try {
                synchronized (lock) {
                    try {
                        if (bbS == null) {
                            bbS = a.bf(context);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    private static class a {
        static Object bf(Context context) throws IOException {
            File fileBh = ah.bh(context);
            HttpResponseCache installed = HttpResponseCache.getInstalled();
            return installed == null ? HttpResponseCache.install(fileBh, ah.u(fileBh)) : installed;
        }

        static void aU(Object obj) {
            try {
                ((HttpResponseCache) obj).close();
            } catch (IOException unused) {
            }
        }
    }
}
