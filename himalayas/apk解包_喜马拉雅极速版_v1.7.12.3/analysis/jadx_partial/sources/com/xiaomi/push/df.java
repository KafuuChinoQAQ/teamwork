package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
class df extends al.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    al.b f4584a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ dd f256a;

    df(dd ddVar) {
        this.f256a = ddVar;
    }

    @Override // com.xiaomi.push.al.b
    public void b() {
        dd.b bVar = (dd.b) this.f256a.f244a.peek();
        if (bVar == null || !bVar.a()) {
            return;
        }
        if (this.f256a.f244a.remove(bVar)) {
            this.f4584a = bVar;
        }
        al.b bVar2 = this.f4584a;
        if (bVar2 != null) {
            bVar2.b();
        }
    }

    @Override // com.xiaomi.push.al.b
    /* JADX INFO: renamed from: c */
    public void mo192c() {
        al.b bVar = this.f4584a;
        if (bVar != null) {
            bVar.mo192c();
        }
    }
}
