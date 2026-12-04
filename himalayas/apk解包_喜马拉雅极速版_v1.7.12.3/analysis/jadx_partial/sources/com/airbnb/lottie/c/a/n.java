package com.airbnb.lottie.c.a;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class n<V, O> implements m<V, O> {
    final List<com.airbnb.lottie.g.a<V>> awA;

    n(V v) {
        this(Collections.singletonList(new com.airbnb.lottie.g.a(v)));
    }

    n(List<com.airbnb.lottie.g.a<V>> list) {
        this.awA = list;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.awA.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.awA.toArray()));
        }
        return sb.toString();
    }
}
