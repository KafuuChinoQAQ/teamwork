package com.vivo.push.c;

/* JADX INFO: loaded from: classes.dex */
final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.m f4290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ k f4291b;

    l(k kVar, com.vivo.push.b.m mVar) {
        this.f4291b = kVar;
        this.f4290a = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4291b.f4277b.onListTags(this.f4291b.f4386a, this.f4290a.h(), this.f4290a.d(), this.f4290a.g());
    }
}
