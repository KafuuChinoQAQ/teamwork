package com.ss.android.b.a.a;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.ss.android.a.a.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3134b;
    private boolean c;
    private boolean d;
    private boolean e;
    private int f;
    private Object g;
    private boolean h;
    private int i;

    public a() {
    }

    private a(C0124a c0124a) {
        this.f3133a = c0124a.f3135a;
        this.f3134b = c0124a.f3136b;
        this.c = c0124a.c;
        this.d = c0124a.d;
        this.e = c0124a.e;
        this.f = c0124a.f;
        this.g = c0124a.g;
        this.h = c0124a.h;
        this.i = c0124a.i;
    }

    @Override // com.ss.android.a.a.b.a
    public int a() {
        return this.f3133a;
    }

    @Override // com.ss.android.a.a.b.a
    public int b() {
        return this.f3134b;
    }

    @Override // com.ss.android.a.a.b.a
    public boolean c() {
        return this.c;
    }

    @Override // com.ss.android.a.a.b.a
    public boolean d() {
        return this.d;
    }

    /* JADX INFO: renamed from: com.ss.android.b.a.a.a$a, reason: collision with other inner class name */
    public static final class C0124a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3136b;
        private boolean c;
        private boolean d;
        private boolean e;
        private int f;
        private Object g;
        private boolean h;
        private int i;

        public C0124a gu(int i) {
            this.f3135a = i;
            return this;
        }

        public C0124a gv(int i) {
            this.f3136b = i;
            return this;
        }

        public C0124a bz(boolean z) {
            this.c = z;
            return this;
        }

        public C0124a bA(boolean z) {
            this.d = z;
            return this;
        }

        public C0124a bB(boolean z) {
            this.e = z;
            return this;
        }

        public C0124a aW(Object obj) {
            this.g = obj;
            return this;
        }

        public C0124a bC(boolean z) {
            this.h = z;
            return this;
        }

        public a Co() {
            return new a(this);
        }
    }
}
