package com.tencent.smtt.sdk;

/* JADX INFO: loaded from: classes.dex */
class bs extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ WebView f3771a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bs(WebView webView, String str) {
        super(str);
        this.f3771a = webView;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        this.f3771a.tbsWebviewDestroy(false);
    }
}
