package com.vivo.push.c;

import com.vivo.push.model.UPSNotificationMessage;

/* JADX INFO: loaded from: classes.dex */
final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ UPSNotificationMessage f4298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s f4299b;

    t(s sVar, UPSNotificationMessage uPSNotificationMessage) {
        this.f4299b = sVar;
        this.f4298a = uPSNotificationMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4299b.f4277b.onNotificationMessageClicked(this.f4299b.f4386a, this.f4298a);
    }
}
