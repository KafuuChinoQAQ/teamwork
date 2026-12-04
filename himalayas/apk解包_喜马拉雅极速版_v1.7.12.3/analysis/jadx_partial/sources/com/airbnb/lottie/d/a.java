package com.airbnb.lottie.d;

/* JADX INFO: loaded from: classes.dex */
public enum a {
    Json(".json"),
    Zip(".zip");

    public final String aAq;

    a(String str) {
        this.aAq = str;
    }

    public String tH() {
        return ".temp" + this.aAq;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.aAq;
    }
}
