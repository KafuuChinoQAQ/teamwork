package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
final class ac implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4418a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Intent f55a;

    ac(Context context, Intent intent) {
        this.f4418a = context;
        this.f55a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f4418a.startService(this.f55a);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m17a(e.getMessage());
        }
    }
}
