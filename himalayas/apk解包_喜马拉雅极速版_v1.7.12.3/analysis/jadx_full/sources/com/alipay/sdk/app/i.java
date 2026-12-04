package com.alipay.sdk.app;

/* JADX INFO: loaded from: classes.dex */
class i implements com.alipay.sdk.i.f.a {
    final /* synthetic */ PayTask aBk;

    @Override // com.alipay.sdk.i.f.a
    public void a() {
    }

    i(PayTask payTask) {
        this.aBk = payTask;
    }

    @Override // com.alipay.sdk.i.f.a
    public void b() {
        this.aBk.dismissLoading();
    }
}
