package com.airbnb.lottie.c;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private static final g axA = new g();
    private final android.support.v4.f.g<String, com.airbnb.lottie.e> axB = new android.support.v4.f.g<>(10485760);

    public static g sv() {
        return axA;
    }

    g() {
    }

    public com.airbnb.lottie.e aD(String str) {
        if (str == null) {
            return null;
        }
        return this.axB.get(str);
    }

    public void a(String str, com.airbnb.lottie.e eVar) {
        if (str == null) {
            return;
        }
        this.axB.put(str, eVar);
    }
}
