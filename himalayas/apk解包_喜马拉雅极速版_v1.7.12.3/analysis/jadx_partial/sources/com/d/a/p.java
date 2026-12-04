package com.d.a;

/* JADX INFO: loaded from: classes.dex */
public enum p {
    NO_CACHE(1),
    NO_STORE(2);

    final int index;

    static boolean gj(int i) {
        return (i & NO_CACHE.index) == 0;
    }

    static boolean gk(int i) {
        return (i & NO_STORE.index) == 0;
    }

    p(int i) {
        this.index = i;
    }
}
