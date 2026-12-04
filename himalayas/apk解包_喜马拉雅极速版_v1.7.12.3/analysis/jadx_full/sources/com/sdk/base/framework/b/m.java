package com.sdk.base.framework.b;

/* JADX INFO: loaded from: classes.dex */
public final class m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f3017b;
    private final boolean c;

    public m(int i, T t, boolean z) {
        this.f3016a = i;
        this.f3017b = t;
        this.c = z;
    }

    public final int a() {
        return this.f3016a;
    }

    public final T b() {
        return this.f3017b;
    }

    public final String toString() {
        return "{code:" + this.f3016a + ", response:" + this.f3017b + ", resultFormCache:" + this.c + "}";
    }
}
