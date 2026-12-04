package com.ss.android.downloadlib;

import android.content.Context;
import com.ss.android.downloadlib.a.k;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private static volatile g bdC;
    private com.ss.android.b.a.a bdF;
    private e bdE = f.CT();
    private com.ss.android.a.a.a bdD = new d();
    private long e = System.currentTimeMillis();

    public static g bp(Context context) {
        if (bdC == null) {
            synchronized (g.class) {
                if (bdC == null) {
                    bdC = new g(context);
                }
            }
        }
        return bdC;
    }

    private g(Context context) {
        b(context);
    }

    private void b(Context context) {
        k.a(context);
        com.ss.android.socialbase.downloader.downloader.f.bq(k.a());
        com.ss.android.socialbase.appdownloader.c.Da().a(k.a(), "misc_config", new com.ss.android.downloadlib.c.c(), new com.ss.android.downloadlib.c.b(context), new b());
    }

    public com.ss.android.a.a.a CU() {
        return this.bdD;
    }

    public long b() {
        return this.e;
    }

    public void c() {
        this.e = System.currentTimeMillis();
    }

    public com.ss.android.b.a.a CV() {
        if (this.bdF == null) {
            this.bdF = a.Cs();
        }
        return this.bdF;
    }

    private e CW() {
        return this.bdE;
    }

    public void a(Context context, int i, com.ss.android.a.a.b.d dVar, com.ss.android.a.a.b.c cVar) {
        CW().a(context, i, dVar, cVar);
    }

    public void a(String str, long j, int i, com.ss.android.a.a.b.b bVar, com.ss.android.a.a.b.a aVar) {
        CW().a(str, j, i, bVar, aVar);
    }

    public void a(String str, long j, int i) {
        CW().a(str, j, i);
    }

    public void a(String str, int i) {
        CW().a(str, i);
    }

    public void a(String str, boolean z) {
        CW().a(str, z);
    }

    public void a(com.ss.android.a.a.b.a.a aVar) {
        CW().a(aVar);
    }

    public String e() {
        return k.k();
    }

    public void f() {
        c.CP().c();
    }
}
