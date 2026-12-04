package com.tencent.smtt.sdk;

import android.os.Message;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;

/* JADX INFO: loaded from: classes.dex */
class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ WebView.WebViewTransport f3815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Message f3816b;
    final /* synthetic */ u c;

    v(u uVar, WebView.WebViewTransport webViewTransport, Message message) {
        this.c = uVar;
        this.f3815a = webViewTransport;
        this.f3816b = message;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebView webView = this.f3815a.getWebView();
        if (webView != null) {
            ((IX5WebViewBase.WebViewTransport) this.f3816b.obj).setWebView(webView.c());
        }
        this.f3816b.sendToTarget();
    }
}
