package com.xiaomi.push.service.receivers;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4945a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ NetworkStatusReceiver f951a;

    a(NetworkStatusReceiver networkStatusReceiver, Context context) {
        this.f951a = networkStatusReceiver;
        this.f4945a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f951a.a(this.f4945a);
    }
}
