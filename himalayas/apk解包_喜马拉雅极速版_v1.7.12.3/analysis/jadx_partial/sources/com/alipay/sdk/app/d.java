package com.alipay.sdk.app;

import android.app.Activity;
import android.webkit.SslErrorHandler;

/* JADX INFO: loaded from: classes.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f1139a;
    final /* synthetic */ SslErrorHandler aBn;
    final /* synthetic */ c aBo;

    d(c cVar, Activity activity, SslErrorHandler sslErrorHandler) {
        this.aBo = cVar;
        this.f1139a = activity;
        this.aBn = sslErrorHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.alipay.sdk.widget.e.a(this.f1139a, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，可能存在风险，请选择是否继续？", "继续", new e(this), "退出", new f(this));
    }
}
