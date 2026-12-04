package com.xiaomi.mipush.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
final class ad implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4419a;

    ad(Context context) {
        this.f4419a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        MessageHandleService.c(this.f4419a);
    }
}
