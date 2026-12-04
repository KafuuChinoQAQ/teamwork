package com.airbnb.lottie.a.b;

import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class p<K, A> extends a<K, A> {
    private final com.airbnb.lottie.g.b<A> awW;

    @Override // com.airbnb.lottie.a.b.a
    float sf() {
        return 1.0f;
    }

    public p(com.airbnb.lottie.g.c<A> cVar) {
        super(Collections.emptyList());
        this.awW = new com.airbnb.lottie.g.b<>();
        a(cVar);
    }

    @Override // com.airbnb.lottie.a.b.a
    public void rJ() {
        if (this.awB != null) {
            super.rJ();
        }
    }

    @Override // com.airbnb.lottie.a.b.a
    public A getValue() {
        return this.awB.b(0.0f, 0.0f, null, null, getProgress(), getProgress(), getProgress());
    }

    @Override // com.airbnb.lottie.a.b.a
    A a(com.airbnb.lottie.g.a<K> aVar, float f) {
        return getValue();
    }
}
