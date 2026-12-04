package com.google.gson.b;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static <T> T as(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    public static void bh(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }
}
