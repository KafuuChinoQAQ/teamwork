package com.huawei.hms.api;

import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.entity.core.DisconnectResp;

/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ResolveResult f2815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ HuaweiApiClientImpl.b f2816b;

    e(HuaweiApiClientImpl.b bVar, ResolveResult resolveResult) {
        this.f2816b = bVar;
        this.f2815a = resolveResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        HuaweiApiClientImpl.this.a((ResolveResult<DisconnectResp>) this.f2815a);
    }
}
