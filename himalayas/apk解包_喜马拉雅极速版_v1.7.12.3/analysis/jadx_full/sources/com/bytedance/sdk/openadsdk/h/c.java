package com.bytedance.sdk.openadsdk.h;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f2132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2133b;
    private final long c;

    public long a(int i) {
        if (i <= 0) {
            return this.f2132a;
        }
        return Math.min(this.f2132a + (this.f2133b * ((long) i)), this.c);
    }
}
