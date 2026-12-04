package com.xiaomi.clientreport.manager;

import com.xiaomi.push.ba;

/* JADX INFO: loaded from: classes.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f4401a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ba f36a;

    d(a aVar, ba baVar) {
        this.f4401a = aVar;
        this.f36a = baVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f36a.run();
    }
}
