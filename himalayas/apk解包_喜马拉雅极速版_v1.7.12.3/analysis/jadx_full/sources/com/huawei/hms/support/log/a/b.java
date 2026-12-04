package com.huawei.hms.support.log.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f2879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2880b;
    final /* synthetic */ a.C0116a c;

    b(a.C0116a c0116a, Context context, String str) {
        this.c = c0116a;
        this.f2879a = context;
        this.f2880b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.f2877a.a(this.f2879a, this.f2880b);
    }
}
