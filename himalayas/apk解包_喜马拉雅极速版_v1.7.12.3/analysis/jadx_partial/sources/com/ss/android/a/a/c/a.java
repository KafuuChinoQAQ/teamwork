package com.ss.android.a.a.c;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3117b;
    public String c;
    public String d;
    public String e;

    public a(C0123a c0123a) {
        this.f3117b = "";
        this.f3116a = c0123a.f3118a;
        this.f3117b = c0123a.f3119b;
        this.c = c0123a.c;
        this.d = c0123a.d;
        this.e = c0123a.e;
    }

    /* JADX INFO: renamed from: com.ss.android.a.a.c.a$a, reason: collision with other inner class name */
    public static class C0123a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3119b;
        private String c;
        private String d;
        private String e;

        public C0123a db(String str) {
            this.f3118a = str;
            return this;
        }

        public C0123a dc(String str) {
            this.f3119b = str;
            return this;
        }

        public C0123a dd(String str) {
            this.d = str;
            return this;
        }

        public C0123a de(String str) {
            this.e = str;
            return this;
        }

        public a Cl() {
            return new a(this);
        }
    }
}
