package com.huawei.hms.support.api.client;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class BundleResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f2851b;

    public BundleResult(int i, Bundle bundle) {
        this.f2850a = i;
        this.f2851b = bundle;
    }

    public int getResultCode() {
        return this.f2850a;
    }

    public Bundle getRspBody() {
        return this.f2851b;
    }

    public void setResultCode(int i) {
        this.f2850a = i;
    }

    public void setRspBody(Bundle bundle) {
        this.f2851b = bundle;
    }
}
