package com.alipay.sdk.b;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f1149a;
    final /* synthetic */ a aBF;

    b(a aVar, Context context) {
        this.aBF = aVar;
        this.f1149a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.alipay.sdk.e.b bVarAf = new com.alipay.sdk.e.a.b().af(this.f1149a);
            if (bVarAf != null) {
                this.aBF.b(bVarAf.b());
                this.aBF.i();
            }
        } catch (Throwable th) {
            com.alipay.sdk.i.d.a(th);
        }
    }
}
