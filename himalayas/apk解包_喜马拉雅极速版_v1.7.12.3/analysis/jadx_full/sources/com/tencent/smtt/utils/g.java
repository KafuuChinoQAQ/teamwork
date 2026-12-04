package com.tencent.smtt.utils;

/* JADX INFO: loaded from: classes.dex */
class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f3845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e f3846b;

    g(e eVar, int i) {
        this.f3846b = eVar;
        this.f3845a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f3846b.e.setText("已下载" + this.f3845a + "%");
    }
}
