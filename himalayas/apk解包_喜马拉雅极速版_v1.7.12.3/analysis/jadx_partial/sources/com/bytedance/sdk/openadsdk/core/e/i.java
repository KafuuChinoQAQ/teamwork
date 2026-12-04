package com.bytedance.sdk.openadsdk.core.e;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1667b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;

    private i(a aVar) {
        this.f1666a = aVar.f;
        this.f1667b = aVar.e;
        this.c = aVar.d;
        this.d = aVar.c;
        this.e = aVar.f1669b;
        this.f = aVar.f1668a;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f1668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f1669b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private int j;

        public a a(long j) {
            this.f1668a = j;
            return this;
        }

        public a b(long j) {
            this.f1669b = j;
            return this;
        }

        public a a(int i) {
            this.c = i;
            return this;
        }

        public a b(int i) {
            this.d = i;
            return this;
        }

        public a c(int i) {
            this.e = i;
            return this;
        }

        public a d(int i) {
            this.f = i;
            return this;
        }

        public a e(int i) {
            this.g = i;
            return this;
        }

        public a f(int i) {
            this.h = i;
            return this;
        }

        public a g(int i) {
            this.i = i;
            return this;
        }

        public a h(int i) {
            this.j = i;
            return this;
        }

        public i a() {
            return new i(this);
        }
    }
}
