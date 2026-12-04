package com.airbnb.lottie.g;

/* JADX INFO: loaded from: classes.dex */
public class c<T> {
    private com.airbnb.lottie.a.b.a<?, ?> aBd;
    private final b<T> awW;
    protected T value;

    public c() {
        this.awW = new b<>();
        this.value = null;
    }

    public c(T t) {
        this.awW = new b<>();
        this.value = null;
        this.value = t;
    }

    public T a(b<T> bVar) {
        return this.value;
    }

    public final T b(float f, float f2, T t, T t2, float f3, float f4, float f5) {
        return a(this.awW.a(f, f2, t, t2, f3, f4, f5));
    }

    public final void b(com.airbnb.lottie.a.b.a<?, ?> aVar) {
        this.aBd = aVar;
    }
}
