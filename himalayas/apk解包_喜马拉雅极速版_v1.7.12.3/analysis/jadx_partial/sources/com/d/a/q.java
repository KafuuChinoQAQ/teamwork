package com.d.a;

/* JADX INFO: loaded from: classes.dex */
public enum q {
    NO_CACHE(1),
    NO_STORE(2),
    OFFLINE(4);

    final int index;

    public static boolean gl(int i) {
        return (i & NO_CACHE.index) == 0;
    }

    public static boolean gm(int i) {
        return (i & NO_STORE.index) == 0;
    }

    public static boolean gn(int i) {
        return (i & OFFLINE.index) != 0;
    }

    q(int i) {
        this.index = i;
    }
}
