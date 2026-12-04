package com.vivo.push.c;

/* JADX INFO: loaded from: classes.dex */
final class af implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.j f4282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ae f4283b;

    af(ae aeVar, com.vivo.push.b.j jVar) {
        this.f4283b = aeVar;
        this.f4282a = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4283b.f4277b.onUnBind(this.f4283b.f4386a, this.f4282a.h(), this.f4282a.d());
    }
}
