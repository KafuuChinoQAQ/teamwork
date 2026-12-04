package com.umeng.commonsdk.proguard;

/* JADX INFO: loaded from: classes.dex */
public class ax extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f4093a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4094b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    private static final long g = 1;
    protected int f;

    public ax() {
        this.f = 0;
    }

    public ax(int i) {
        this.f = 0;
        this.f = i;
    }

    public ax(int i, String str) {
        super(str);
        this.f = 0;
        this.f = i;
    }

    public ax(String str) {
        super(str);
        this.f = 0;
    }

    public ax(int i, Throwable th) {
        super(th);
        this.f = 0;
        this.f = i;
    }

    public ax(Throwable th) {
        super(th);
        this.f = 0;
    }

    public ax(String str, Throwable th) {
        super(str, th);
        this.f = 0;
    }

    public ax(int i, String str, Throwable th) {
        super(str, th);
        this.f = 0;
        this.f = i;
    }

    public int a() {
        return this.f;
    }
}
