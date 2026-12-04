package com.huawei.hms.update.a;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f2913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f2914b;
    final /* synthetic */ int c;
    final /* synthetic */ File d;
    final /* synthetic */ l e;

    n(l lVar, int i, int i2, int i3, File file) {
        this.e = lVar;
        this.f2913a = i;
        this.f2914b = i2;
        this.c = i3;
        this.d = file;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.e.f2910a.a(this.f2913a, this.f2914b, this.c, this.d);
    }
}
