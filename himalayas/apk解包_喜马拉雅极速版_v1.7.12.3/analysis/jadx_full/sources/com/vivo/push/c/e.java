package com.vivo.push.c;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f4284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.j f4285b;
    final /* synthetic */ d c;

    e(d dVar, String str, com.vivo.push.b.j jVar) {
        this.c = dVar;
        this.f4284a = str;
        this.f4285b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!TextUtils.isEmpty(this.f4284a)) {
            this.c.f4277b.onReceiveRegId(this.c.f4386a, this.f4284a);
        }
        this.c.f4277b.onBind(this.c.f4386a, this.f4285b.h(), this.f4285b.d());
    }
}
