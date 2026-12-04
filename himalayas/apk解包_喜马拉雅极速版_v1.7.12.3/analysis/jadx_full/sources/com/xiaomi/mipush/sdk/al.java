package com.xiaomi.mipush.sdk;

import com.xiaomi.push.hk;

/* JADX INFO: loaded from: classes.dex */
class al implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MiTinyDataClient.a.C0181a f4424a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ hk f57a;

    al(MiTinyDataClient.a.C0181a c0181a, hk hkVar) {
        this.f4424a = c0181a;
        this.f57a = hkVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f4424a.f50a.add(this.f57a);
        this.f4424a.a();
    }
}
