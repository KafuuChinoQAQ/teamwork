package com.sdk.base.framework.b.b;

import com.sdk.base.framework.d.f;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Boolean f2982a = Boolean.valueOf(f.f3030b);

    public static String a(HttpURLConnection httpURLConnection, c cVar, String str) {
        StringBuilder sb;
        if (httpURLConnection != null) {
            long jA = 0;
            try {
                long contentLength = httpURLConnection.getContentLength();
                if (cVar != null && !cVar.a(contentLength, 0L, true)) {
                    return null;
                }
                sb = new StringBuilder();
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), str));
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                        sb.append('\n');
                        jA += com.sdk.base.framework.b.a.c.a(line, str);
                        if (cVar != null && !cVar.a(contentLength, jA, false)) {
                            break;
                        }
                    }
                    long j = jA;
                    if (cVar != null) {
                        cVar.a(contentLength, j, true);
                    }
                } catch (Exception e) {
                    e = e;
                    com.sdk.base.framework.b.a.c.b("StringDownloadHandler", e.getMessage(), f2982a);
                }
            } catch (Exception e2) {
                e = e2;
                sb = null;
            }
            com.sdk.base.framework.b.a.c.b("StringDownloadHandler", e.getMessage(), f2982a);
        } else {
            sb = null;
        }
        if (sb == null) {
            return null;
        }
        return sb.toString().trim();
    }
}
