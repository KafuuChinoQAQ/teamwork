package com.vivo.push.model;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4334a;
    private String d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4335b = -1;
    private int c = -1;
    private boolean e = false;
    private boolean f = false;

    public b(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalAccessError("PushPackageInfo need a non-null pkgName.");
        }
        this.f4334a = str;
    }

    public final String a() {
        return this.f4334a;
    }

    public final long b() {
        return this.f4335b;
    }

    public final void a(long j) {
        this.f4335b = j;
    }

    public final boolean c() {
        return this.e;
    }

    public final void a(boolean z) {
        this.e = z;
    }

    public final boolean d() {
        return this.f;
    }

    public final void b(boolean z) {
        this.f = z;
    }

    public final void a(int i) {
        this.c = i;
    }

    public final void a(String str) {
        this.d = str;
    }

    public final String toString() {
        return "PushPackageInfo{mPackageName=" + this.f4334a + ", mPushVersion=" + this.f4335b + ", mPackageVersion=" + this.c + ", mInBlackList=" + this.e + ", mPushEnable=" + this.f + "}";
    }
}
