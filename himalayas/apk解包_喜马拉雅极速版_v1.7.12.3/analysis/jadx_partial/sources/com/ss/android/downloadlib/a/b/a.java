package com.ss.android.downloadlib.a.b;

/* JADX INFO: loaded from: classes.dex */
public class a extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3164b;
    private final String c;

    public a(int i) {
        this(i, 0);
    }

    public a(int i, int i2) {
        this(i, i2, null);
    }

    public a(int i, int i2, String str) {
        this.f3163a = i;
        this.f3164b = i2;
        this.c = str;
    }

    public int a() {
        return this.f3163a;
    }

    public int b() {
        return this.f3164b;
    }

    public String c() {
        return this.c;
    }
}
