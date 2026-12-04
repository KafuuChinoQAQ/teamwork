package com.tencent.smtt.sdk;

/* JADX INFO: loaded from: classes.dex */
class bx extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ WebView f3780a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bx(WebView webView, String str) {
        super(str);
        this.f3780a = webView;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        try {
            this.f3780a.a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
