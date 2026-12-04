package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;

/* JADX INFO: loaded from: classes.dex */
class bt implements android.webkit.WebView.FindListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ IX5WebViewBase.FindListener f3772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ WebView f3773b;

    bt(WebView webView, IX5WebViewBase.FindListener findListener) {
        this.f3773b = webView;
        this.f3772a = findListener;
    }

    @Override // android.webkit.WebView.FindListener
    public void onFindResultReceived(int i, int i2, boolean z) {
        this.f3772a.onFindResultReceived(i, i2, z);
    }
}
