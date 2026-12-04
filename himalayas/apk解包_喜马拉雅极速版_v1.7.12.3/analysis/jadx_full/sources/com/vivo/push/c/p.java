package com.vivo.push.c;

import com.vivo.push.model.UnvarnishedMessage;

/* JADX INFO: loaded from: classes.dex */
final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnvarnishedMessage f4294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ o f4295b;

    p(o oVar, UnvarnishedMessage unvarnishedMessage) {
        this.f4295b = oVar;
        this.f4294a = unvarnishedMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4295b.f4277b.onTransmissionMessage(this.f4295b.f4386a, this.f4294a);
    }
}
