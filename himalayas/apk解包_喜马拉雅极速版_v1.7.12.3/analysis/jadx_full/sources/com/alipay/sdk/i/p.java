package com.alipay.sdk.i;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f1169a;

    p(Activity activity) {
        this.f1169a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1169a.finish();
    }
}
