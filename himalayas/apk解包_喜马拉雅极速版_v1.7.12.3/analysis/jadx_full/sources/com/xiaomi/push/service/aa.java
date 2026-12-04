package com.xiaomi.push.service;

import android.app.NotificationManager;

/* JADX INFO: loaded from: classes.dex */
final class aa extends com.xiaomi.push.ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f4857a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ NotificationManager f861a;

    aa(int i, NotificationManager notificationManager) {
        this.f4857a = i;
        this.f861a = notificationManager;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return this.f4857a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f861a.cancel(this.f4857a);
    }
}
