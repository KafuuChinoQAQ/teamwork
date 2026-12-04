package com.vivo.push.c;

import com.vivo.push.model.UPSNotificationMessage;

/* JADX INFO: loaded from: classes.dex */
final class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ UPSNotificationMessage f4304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s f4305b;

    w(s sVar, UPSNotificationMessage uPSNotificationMessage) {
        this.f4305b = sVar;
        this.f4304a = uPSNotificationMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4305b.f4277b.onNotificationMessageClicked(this.f4305b.f4386a, this.f4304a);
    }
}
