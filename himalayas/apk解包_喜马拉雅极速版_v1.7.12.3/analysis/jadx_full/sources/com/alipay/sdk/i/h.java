package com.alipay.sdk.i;

import com.alipay.sdk.app.AlipayResultActivity;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
class h implements AlipayResultActivity.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CountDownLatch f1166a;
    final /* synthetic */ f aCs;

    h(f fVar, CountDownLatch countDownLatch) {
        this.aCs = fVar;
        this.f1166a = countDownLatch;
    }

    @Override // com.alipay.sdk.app.AlipayResultActivity.a
    public void a(int i, String str, String str2) {
        this.aCs.i = com.alipay.sdk.app.k.a(i, str, str2);
        this.f1166a.countDown();
    }
}
