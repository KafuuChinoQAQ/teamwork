package com.alipay.sdk.widget;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
class m extends j.a {
    final /* synthetic */ WebViewWindow aCK;
    final /* synthetic */ j aCM;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1174b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(j jVar, WebViewWindow webViewWindow, String str) {
        super(jVar, null);
        this.aCM = jVar;
        this.aCK = webViewWindow;
        this.f1174b = str;
    }

    @Override // com.alipay.sdk.widget.j.a, android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.aCM.removeView(this.aCK);
        this.aCM.aCG.a(this.f1174b);
        this.aCM.v = false;
    }
}
