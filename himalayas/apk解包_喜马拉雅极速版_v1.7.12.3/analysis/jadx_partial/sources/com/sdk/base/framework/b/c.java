package com.sdk.base.framework.b;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f2983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f2984b = System.currentTimeMillis();

    public c(a aVar, long j) {
        this.f2983a = 1500L;
        this.f2983a = 2000L;
    }

    public final boolean a() {
        return System.currentTimeMillis() - this.f2984b > this.f2983a;
    }
}
