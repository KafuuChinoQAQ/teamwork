package com.tencent.smtt.sdk;

import android.graphics.Picture;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;

/* JADX INFO: loaded from: classes.dex */
class bw implements IX5WebViewBase.PictureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ WebView.PictureListener f3778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ WebView f3779b;

    bw(WebView webView, WebView.PictureListener pictureListener) {
        this.f3779b = webView;
        this.f3778a = pictureListener;
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewBase.PictureListener
    public void onNewPicture(IX5WebViewBase iX5WebViewBase, Picture picture, boolean z) {
        this.f3779b.a(iX5WebViewBase);
        this.f3778a.onNewPicture(this.f3779b, picture);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewBase.PictureListener
    public void onNewPictureIfHaveContent(IX5WebViewBase iX5WebViewBase, Picture picture) {
    }
}
