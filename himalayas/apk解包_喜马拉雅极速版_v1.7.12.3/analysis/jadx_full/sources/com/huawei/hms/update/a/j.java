package com.huawei.hms.update.a;

/* JADX INFO: loaded from: classes.dex */
class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.huawei.hms.update.a.a.b f2906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ i f2907b;

    j(i iVar, com.huawei.hms.update.a.a.b bVar) {
        this.f2907b = iVar;
        this.f2906a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f2907b.f2905a.a(i.c(this.f2906a));
    }
}
