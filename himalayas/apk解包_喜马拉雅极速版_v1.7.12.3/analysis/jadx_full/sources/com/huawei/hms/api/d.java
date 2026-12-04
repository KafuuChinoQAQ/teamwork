package com.huawei.hms.api;

import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.entity.core.ConnectResp;

/* JADX INFO: loaded from: classes.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ResolveResult f2813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ HuaweiApiClientImpl.a f2814b;

    d(HuaweiApiClientImpl.a aVar, ResolveResult resolveResult) {
        this.f2814b = aVar;
        this.f2813a = resolveResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        HuaweiApiClientImpl.this.b((ResolveResult<ConnectResp>) this.f2813a);
    }
}
