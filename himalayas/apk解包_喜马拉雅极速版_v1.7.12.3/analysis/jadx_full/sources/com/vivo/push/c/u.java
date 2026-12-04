package com.vivo.push.c;

import com.vivo.push.model.UPSNotificationMessage;

/* JADX INFO: loaded from: classes.dex */
final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ UPSNotificationMessage f4300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s f4301b;

    u(s sVar, UPSNotificationMessage uPSNotificationMessage) {
        this.f4301b = sVar;
        this.f4300a = uPSNotificationMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4301b.f4277b.onNotificationMessageClicked(this.f4301b.f4386a, this.f4300a);
    }
}
