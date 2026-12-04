package com.vivo.push.c;

/* JADX INFO: loaded from: classes.dex */
final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.n f4292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f4293b;

    n(m mVar, com.vivo.push.b.n nVar) {
        this.f4293b = mVar;
        this.f4292a = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4293b.f4277b.onLog(this.f4293b.f4386a, this.f4292a.d(), this.f4292a.e(), this.f4292a.f());
    }
}
