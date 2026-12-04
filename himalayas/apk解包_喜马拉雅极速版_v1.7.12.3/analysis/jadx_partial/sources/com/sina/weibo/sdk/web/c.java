package com.sina.weibo.sdk.web;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    void AV();

    void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError);

    void b(WebView webView, int i, String str, String str2);

    void b(WebView webView, String str, Bitmap bitmap);

    boolean b(WebView webView, String str);

    void c(WebView webView, String str);
}
