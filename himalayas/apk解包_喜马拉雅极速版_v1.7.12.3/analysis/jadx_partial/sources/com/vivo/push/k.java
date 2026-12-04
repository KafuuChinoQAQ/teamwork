package com.vivo.push;

/* JADX INFO: loaded from: classes.dex */
final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f4327a;

    k(j jVar) {
        this.f4327a = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4327a.f4326b.onTransmissionMessage(this.f4327a.c.mContext, this.f4327a.f4325a);
    }
}
