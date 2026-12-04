package com.vivo.push.c;

import com.vivo.push.model.UPSNotificationMessage;

/* JADX INFO: loaded from: classes.dex */
final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ UPSNotificationMessage f4302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s f4303b;

    v(s sVar, UPSNotificationMessage uPSNotificationMessage) {
        this.f4303b = sVar;
        this.f4302a = uPSNotificationMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4303b.f4277b.onNotificationMessageClicked(this.f4303b.f4386a, this.f4302a);
    }
}
