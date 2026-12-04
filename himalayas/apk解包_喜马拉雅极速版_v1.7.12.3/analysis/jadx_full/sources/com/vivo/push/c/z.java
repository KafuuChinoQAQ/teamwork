package com.vivo.push.c;

/* JADX INFO: loaded from: classes.dex */
final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.r f4308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y f4309b;

    z(y yVar, com.vivo.push.b.r rVar) {
        this.f4309b = yVar;
        this.f4308a = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4309b.f4277b.onPublish(this.f4309b.f4386a, this.f4308a.h(), this.f4308a.g());
    }
}
