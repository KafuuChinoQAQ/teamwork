package com.bytedance.sdk.a.f;

import com.bytedance.sdk.a.d.m;

/* JADX INFO: loaded from: classes.dex */
public class a extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f1307a;
    public final m aFZ;

    public a() {
        this.aFZ = null;
    }

    public a(m mVar) {
        this.aFZ = mVar;
    }

    public a(String str) {
        super(str);
        this.aFZ = null;
    }

    public a(Throwable th) {
        super(th);
        this.aFZ = null;
    }

    public void z(long j) {
        this.f1307a = j;
    }
}
