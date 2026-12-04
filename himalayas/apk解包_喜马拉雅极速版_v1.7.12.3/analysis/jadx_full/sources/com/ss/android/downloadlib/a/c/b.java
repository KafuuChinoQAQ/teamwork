package com.ss.android.downloadlib.a.c;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f3167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3168b;
    private String c;
    private boolean d;

    public long a() {
        return this.f3167a;
    }

    public long b() {
        return this.f3168b;
    }

    public String c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public b(a aVar) {
        this.f3167a = aVar.f3169a;
        this.f3168b = aVar.f3170b;
        this.c = aVar.c;
        this.d = aVar.d;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f3169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f3170b;
        public String c;
        public boolean d;

        public a S(long j) {
            this.f3169a = j;
            return this;
        }

        public a T(long j) {
            this.f3170b = j;
            return this;
        }

        public a dO(String str) {
            this.c = str;
            return this;
        }

        public a bN(boolean z) {
            this.d = z;
            return this;
        }

        public b Cx() {
            return new b(this);
        }
    }
}
