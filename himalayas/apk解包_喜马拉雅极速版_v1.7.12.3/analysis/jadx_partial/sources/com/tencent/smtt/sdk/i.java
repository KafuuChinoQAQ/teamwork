package com.tencent.smtt.sdk;

/* JADX INFO: loaded from: classes.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f3797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f3798b;

    i(h hVar, boolean z) {
        this.f3798b = hVar;
        this.f3797a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f3798b.c.onReceiveValue(Boolean.valueOf(this.f3797a));
    }
}
