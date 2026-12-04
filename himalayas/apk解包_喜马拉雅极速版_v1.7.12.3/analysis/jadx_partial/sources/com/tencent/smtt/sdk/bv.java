package com.tencent.smtt.sdk;

import android.graphics.Picture;

/* JADX INFO: loaded from: classes.dex */
class bv implements android.webkit.WebView.PictureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ WebView.PictureListener f3776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ WebView f3777b;

    bv(WebView webView, WebView.PictureListener pictureListener) {
        this.f3777b = webView;
        this.f3776a = pictureListener;
    }

    @Override // android.webkit.WebView.PictureListener
    public void onNewPicture(android.webkit.WebView webView, Picture picture) {
        this.f3777b.a(webView);
        this.f3776a.onNewPicture(this.f3777b, picture);
    }
}
