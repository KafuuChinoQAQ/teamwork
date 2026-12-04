package com.sdk.base.framework.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private int c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f3023a = System.currentTimeMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f3024b = new c();
    private String d = "";

    public final String a() {
        return this.d;
    }

    public final void a(int i) {
        this.c = i;
    }

    public final void a(String str) {
        this.d = str;
    }

    public final int b() {
        return this.c;
    }

    public final c c() {
        return this.f3024b;
    }

    public final String toString() {
        return "MobileLog{time=" + this.f3023a + ", status=" + this.f3024b + '}';
    }
}
