package com.xiaomi.clientreport.manager;

import com.xiaomi.push.bd;

/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f4400a;

    c(a aVar) {
        this.f4400a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f4400a.f35a.execute(new bd(this.f4400a.f30a, this.f4400a.f33a));
    }
}
