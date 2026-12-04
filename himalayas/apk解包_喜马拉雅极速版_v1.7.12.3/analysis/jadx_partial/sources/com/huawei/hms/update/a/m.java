package com.huawei.hms.update.a;

/* JADX INFO: loaded from: classes.dex */
class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f2911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.huawei.hms.update.a.a.c f2912b;
    final /* synthetic */ l c;

    m(l lVar, int i, com.huawei.hms.update.a.a.c cVar) {
        this.c = lVar;
        this.f2911a = i;
        this.f2912b = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.f2910a.a(this.f2911a, this.f2912b);
    }
}
