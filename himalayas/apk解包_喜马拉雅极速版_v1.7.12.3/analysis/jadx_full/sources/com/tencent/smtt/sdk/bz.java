package com.tencent.smtt.sdk;

/* JADX INFO: loaded from: classes.dex */
class bz extends android.webkit.WebView.VisualStateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ WebView.b f3781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ WebView f3782b;

    bz(WebView webView, WebView.b bVar) {
        this.f3782b = webView;
        this.f3781a = bVar;
    }

    @Override // android.webkit.WebView.VisualStateCallback
    public void onComplete(long j) {
        this.f3781a.a(j);
    }
}
