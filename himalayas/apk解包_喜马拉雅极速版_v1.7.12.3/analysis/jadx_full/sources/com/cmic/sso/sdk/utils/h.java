package com.cmic.sso.sdk.utils;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static h f2757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f2758b;
    private b c;

    public interface a {
        void a();
    }

    public interface b {
        void a();
    }

    public static h a() {
        if (f2757a == null) {
            synchronized (h.class) {
                if (f2757a == null) {
                    f2757a = new h();
                }
            }
        }
        return f2757a;
    }

    public void a(a aVar) {
        this.f2758b = aVar;
    }

    public void a(b bVar) {
        this.c = bVar;
    }

    public a b() {
        return this.f2758b;
    }

    public b c() {
        return this.c;
    }

    public void d() {
        if (this.f2758b != null) {
            this.f2758b = null;
        }
    }

    public void e() {
        if (this.c != null) {
            this.c = null;
        }
    }
}
