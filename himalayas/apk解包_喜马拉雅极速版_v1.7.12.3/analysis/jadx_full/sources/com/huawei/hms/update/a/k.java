package com.huawei.hms.update.a;

/* JADX INFO: loaded from: classes.dex */
class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.huawei.hms.update.a.a.b f2908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.huawei.hms.update.a.a.c f2909b;
    final /* synthetic */ i c;

    k(i iVar, com.huawei.hms.update.a.a.b bVar, com.huawei.hms.update.a.a.c cVar) {
        this.c = iVar;
        this.f2908a = bVar;
        this.f2909b = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.f2905a.a(i.c(this.f2908a), this.f2909b);
    }
}
