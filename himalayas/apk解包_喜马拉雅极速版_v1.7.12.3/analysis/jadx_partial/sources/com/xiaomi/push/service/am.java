package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes.dex */
class am implements al.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ al.b f4879a;

    am(al.b bVar) {
        this.f4879a = bVar;
    }

    @Override // com.xiaomi.push.service.al.b.a
    public void a(al.c cVar, al.c cVar2, int i) {
        if (cVar2 == al.c.binding) {
            this.f4879a.f878a.a(this.f4879a.f877a, 60000L);
        } else {
            this.f4879a.f878a.b(this.f4879a.f877a);
        }
    }
}
