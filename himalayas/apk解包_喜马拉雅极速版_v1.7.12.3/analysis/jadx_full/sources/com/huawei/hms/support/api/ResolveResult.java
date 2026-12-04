package com.huawei.hms.support.api;

import com.huawei.hms.support.api.client.Result;

/* JADX INFO: loaded from: classes.dex */
public class ResolveResult<T> extends Result {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f2844a;

    public ResolveResult() {
        this.f2844a = null;
    }

    public ResolveResult(T t) {
        this.f2844a = t;
    }

    public T getValue() {
        return this.f2844a;
    }
}
