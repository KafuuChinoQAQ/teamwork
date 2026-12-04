package com.alipay.sdk.widget;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
class l extends j.a {
    final /* synthetic */ WebViewWindow aCK;
    final /* synthetic */ j aCL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l(j jVar, WebViewWindow webViewWindow) {
        super(jVar, null);
        this.aCL = jVar;
        this.aCK = webViewWindow;
    }

    @Override // com.alipay.sdk.widget.j.a, android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.aCK.a();
        this.aCL.v = false;
    }
}
