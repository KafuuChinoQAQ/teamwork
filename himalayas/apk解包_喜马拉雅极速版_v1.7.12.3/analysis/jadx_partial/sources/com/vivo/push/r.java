package com.vivo.push;

/* JADX INFO: loaded from: classes.dex */
final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.b f4345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f4346b;
    final /* synthetic */ p c;

    r(p pVar, com.vivo.push.b.b bVar, String str) {
        this.c = pVar;
        this.f4345a = bVar;
        this.f4346b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a(this.f4345a);
        this.c.d(this.f4346b);
    }
}
