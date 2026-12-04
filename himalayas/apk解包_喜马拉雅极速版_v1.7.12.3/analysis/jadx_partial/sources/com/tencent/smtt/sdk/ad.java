package com.tencent.smtt.sdk;

import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class ad implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ WebView.WebViewTransport f3693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Message f3694b;
    final /* synthetic */ SystemWebChromeClient c;

    ad(SystemWebChromeClient systemWebChromeClient, WebView.WebViewTransport webViewTransport, Message message) {
        this.c = systemWebChromeClient;
        this.f3693a = webViewTransport;
        this.f3694b = message;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebView webView = this.f3693a.getWebView();
        if (webView != null) {
            ((android.webkit.WebView.WebViewTransport) this.f3694b.obj).setWebView(webView.b());
        }
        this.f3694b.sendToTarget();
    }
}
