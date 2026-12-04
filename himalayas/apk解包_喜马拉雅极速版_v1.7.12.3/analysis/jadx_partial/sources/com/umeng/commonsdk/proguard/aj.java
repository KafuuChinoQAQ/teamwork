package com.umeng.commonsdk.proguard;

/* JADX INFO: loaded from: classes.dex */
public class aj extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f4081a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4082b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    private static final long h = 1;
    protected int g;

    public aj() {
        this.g = 0;
    }

    public aj(int i) {
        this.g = 0;
        this.g = i;
    }

    public aj(int i, String str) {
        super(str);
        this.g = 0;
        this.g = i;
    }

    public aj(String str) {
        super(str);
        this.g = 0;
    }

    public aj(int i, Throwable th) {
        super(th);
        this.g = 0;
        this.g = i;
    }

    public aj(Throwable th) {
        super(th);
        this.g = 0;
    }

    public aj(String str, Throwable th) {
        super(str, th);
        this.g = 0;
    }

    public aj(int i, String str, Throwable th) {
        super(str, th);
        this.g = 0;
        this.g = i;
    }

    public int a() {
        return this.g;
    }
}
