package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
class fw implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ft f4677a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f417a;

    fw(ft ftVar, String str) {
        this.f4677a = ftVar;
        this.f417a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        cu.a().a(this.f417a, true);
    }
}
