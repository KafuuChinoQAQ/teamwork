package com.vivo.push;

/* JADX INFO: loaded from: classes.dex */
final class q implements IPushActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p.a f4343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ p f4344b;

    q(p pVar, p.a aVar) {
        this.f4344b = pVar;
        this.f4343a = aVar;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i) {
        if (i != 0) {
            this.f4344b.l = null;
            this.f4344b.k.c("APP_TOKEN");
            return;
        }
        Object[] objArrB = this.f4343a.b();
        if (objArrB == null || objArrB.length == 0) {
            com.vivo.push.util.o.a("PushClientManager", "bind app result is null");
        } else {
            this.f4344b.a((String) this.f4343a.b()[0]);
        }
    }
}
