package com.vivo.push;

/* JADX INFO: loaded from: classes.dex */
final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.b f4355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f4356b;
    final /* synthetic */ p c;

    t(p pVar, com.vivo.push.b.b bVar, String str) {
        this.c = pVar;
        this.f4355a = bVar;
        this.f4356b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a(this.f4355a);
        this.c.d(this.f4356b);
    }
}
