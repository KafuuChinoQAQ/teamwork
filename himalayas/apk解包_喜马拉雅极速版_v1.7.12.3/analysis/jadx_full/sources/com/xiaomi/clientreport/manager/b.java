package com.xiaomi.clientreport.manager;

import com.xiaomi.push.bd;

/* JADX INFO: loaded from: classes.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f4399a;

    b(a aVar) {
        this.f4399a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f4399a.f35a.execute(new bd(this.f4399a.f30a, this.f4399a.f32a));
    }
}
