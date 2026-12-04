package com.xiaomi.clientreport.manager;

import com.xiaomi.push.bb;

/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f4402a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ bb f37a;

    e(a aVar, bb bbVar) {
        this.f4402a = aVar;
        this.f37a = bbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f37a.run();
    }
}
