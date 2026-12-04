package com.huawei.hms.api;

import com.huawei.hms.core.aidl.ResponseHeader;
import com.huawei.hms.core.aidl.f;
import com.huawei.hms.support.api.client.BundleResult;
import com.huawei.hms.support.api.client.ResultCallback;

/* JADX INFO: loaded from: classes.dex */
class c extends com.huawei.hms.core.aidl.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ResultCallback f2811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ HuaweiApiClientImpl f2812b;

    c(HuaweiApiClientImpl huaweiApiClientImpl, ResultCallback resultCallback) {
        this.f2812b = huaweiApiClientImpl;
        this.f2811a = resultCallback;
    }

    @Override // com.huawei.hms.core.aidl.d
    public void a(com.huawei.hms.core.aidl.b bVar) {
        if (bVar != null) {
            f fVarA = com.huawei.hms.core.aidl.a.a(bVar.c());
            ResponseHeader responseHeader = new ResponseHeader();
            fVarA.a(bVar.f2841b, responseHeader);
            this.f2811a.onResult(new BundleResult(responseHeader.getStatusCode(), bVar.a()));
            return;
        }
        this.f2811a.onResult(new BundleResult(-1, null));
    }
}
