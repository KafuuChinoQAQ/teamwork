package com.sdk.base.framework.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2974a = "com.sdk.base.framework.b.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f2975b = Boolean.valueOf(com.sdk.base.framework.d.f.f3030b);
    private static ConnectivityManager.NetworkCallback d;
    private HttpURLConnection c;

    public a(Context context, URL url) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12);
            builder.addTransportType(0);
            NetworkRequest networkRequestBuild = builder.build();
            d = new b(this, url);
            connectivityManager.requestNetwork(networkRequestBuild, d);
        } catch (Exception e) {
            com.sdk.base.framework.b.a.c.b(f2974a, e.toString(), f2975b);
        }
    }

    public final HttpURLConnection a() {
        c cVar = new c(this, 2000L);
        while (!cVar.a()) {
            HttpURLConnection httpURLConnection = this.c;
            if (httpURLConnection != null) {
                return httpURLConnection;
            }
        }
        return null;
    }
}
