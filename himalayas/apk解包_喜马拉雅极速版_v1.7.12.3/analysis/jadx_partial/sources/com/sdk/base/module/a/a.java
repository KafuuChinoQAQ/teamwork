package com.sdk.base.module.a;

import android.content.Context;
import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.d.f;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3079a = "com.sdk.base.module.a.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Boolean f3080b = Boolean.valueOf(f.f3030b);
    private static a c;
    private Context d;

    private a(Context context) {
        this.d = context;
    }

    public static a a(Context context) {
        if (c == null) {
            synchronized (a.class) {
                c = new a(context);
            }
        }
        return c;
    }

    public final void a(String str, String str2) {
        com.sdk.base.framework.g.b.a.a(this.d, "public_key", str2);
        if (c.b(str).booleanValue()) {
            com.sdk.base.framework.g.b.a.a(this.d, "api_key", str);
        }
        com.sdk.base.framework.a.a.a().a(this.d);
        TrustManager[] trustManagerArr = {new b()};
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
        } catch (Exception e) {
            c.b(f3079a, e.toString(), f3080b);
        }
    }
}
