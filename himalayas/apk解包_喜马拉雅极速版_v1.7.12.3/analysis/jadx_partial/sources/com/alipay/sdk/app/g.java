package com.alipay.sdk.app;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f1140a;

    g(Activity activity) {
        this.f1140a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1140a.finish();
    }
}
