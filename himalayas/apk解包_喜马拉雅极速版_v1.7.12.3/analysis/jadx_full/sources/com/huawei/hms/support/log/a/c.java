package com.huawei.hms.support.log.a;

/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f2882b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;
    final /* synthetic */ a.C0116a e;

    c(a.C0116a c0116a, String str, int i, String str2, String str3) {
        this.e = c0116a;
        this.f2881a = str;
        this.f2882b = i;
        this.c = str2;
        this.d = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.e.f2877a.a(this.f2881a, this.f2882b, this.c, this.d);
    }
}
