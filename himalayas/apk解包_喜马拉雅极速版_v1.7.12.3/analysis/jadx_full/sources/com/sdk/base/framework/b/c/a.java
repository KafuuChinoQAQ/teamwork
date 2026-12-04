package com.sdk.base.framework.b.c;

/* JADX INFO: loaded from: classes.dex */
final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a<T> f2985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2986b = false;
    private k<?> c;

    a(T t) {
        a(t);
    }

    public final int a() {
        return this.c.f2999a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(T t) {
        if (t == 0) {
            this.c = null;
        } else if (!(t instanceof k)) {
            this.c = new k<>(b.f2987a, t);
        } else {
            this.c = (k) t;
            this.f2986b = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.sdk.base.framework.b.c.k, com.sdk.base.framework.b.c.k<?>] */
    public final T b() {
        ?? r0 = (T) this.c;
        if (r0 == 0) {
            return null;
        }
        return this.f2986b ? r0 : (T) r0.f3000b;
    }
}
