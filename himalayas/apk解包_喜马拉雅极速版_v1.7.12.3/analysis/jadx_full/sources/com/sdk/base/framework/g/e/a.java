package com.sdk.base.framework.g.e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.sdk.base.framework.d.f;
import com.sdk.base.framework.g.h.c;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3050a = "com.sdk.base.framework.g.e.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Boolean f3051b = Boolean.valueOf(f.f3030b);

    static {
        c.c.a();
    }

    @SuppressLint({"DefaultLocale", "NewApi"})
    public static String a(Context context) {
        String strB;
        if (context != null) {
            try {
                strB = b(context);
            } catch (Throwable th) {
                com.sdk.base.framework.b.a.c.b(f3050a, th.getMessage(), f3051b);
                strB = null;
            }
        } else {
            strB = null;
        }
        return TextUtils.isEmpty(strB) ? "Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko) Version/4.0 %sSafari/533.1" : strB;
    }

    public static boolean a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return false;
        }
        String headerField = httpURLConnection.getHeaderField("Accept-Ranges");
        if (com.sdk.base.framework.b.a.c.b(headerField).booleanValue()) {
            return "bytes".equals(headerField);
        }
        if (com.sdk.base.framework.b.a.c.b(httpURLConnection.getHeaderField("Content-Range")).booleanValue()) {
            return headerField.startsWith("bytes");
        }
        return false;
    }

    private static String b(Context context) {
        String defaultUserAgent;
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                defaultUserAgent = WebSettings.getDefaultUserAgent(context);
            } catch (Exception unused) {
                defaultUserAgent = System.getProperty("http.agent");
            }
        } else {
            defaultUserAgent = System.getProperty("http.agent");
        }
        StringBuilder sb = new StringBuilder();
        int length = defaultUserAgent.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = defaultUserAgent.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static String b(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return null;
        }
        try {
            String headerField = httpURLConnection.getHeaderField("Content-Disposition");
            if (!com.sdk.base.framework.b.a.c.b(headerField).booleanValue()) {
                return null;
            }
            String str = new String(headerField.getBytes("ISO-8859-1"), "GBK");
            if (com.sdk.base.framework.b.a.c.b(str).booleanValue()) {
                return str.substring(str.indexOf(34) + 1, str.lastIndexOf("\""));
            }
            return null;
        } catch (Throwable th) {
            com.sdk.base.framework.b.a.c.b(f3050a, th.getMessage(), f3051b);
            return null;
        }
    }
}
