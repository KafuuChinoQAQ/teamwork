package com.alipay.sdk.app;

/* JADX INFO: loaded from: classes.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1141a;
    final /* synthetic */ H5PayCallback aBq;
    final /* synthetic */ PayTask aBr;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f1142b;

    h(PayTask payTask, String str, boolean z, H5PayCallback h5PayCallback) {
        this.aBr = payTask;
        this.f1141a = str;
        this.f1142b = z;
        this.aBq = h5PayCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.aBq.onPayResult(this.aBr.h5Pay(this.f1141a, this.f1142b));
    }
}
