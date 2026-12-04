package com.ss.android.socialbase.downloader.downloader;

import android.content.Context;
import com.ss.android.socialbase.downloader.c.ac;
import com.ss.android.socialbase.downloader.c.ag;
import com.ss.android.socialbase.downloader.c.w;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static volatile f bgr;

    private f() {
    }

    public static synchronized void a(g gVar) {
        if (gVar == null) {
            return;
        }
        if (bgr == null) {
            bgr = gVar.Ec();
        } else {
            b.a(gVar);
        }
    }

    f(g gVar) {
        b.a(gVar);
    }

    public static f bq(Context context) {
        if (bgr == null) {
            synchronized (f.class) {
                if (bgr == null) {
                    b.a(context);
                    bgr = new f();
                }
            }
        }
        return bgr;
    }

    public static com.ss.android.socialbase.downloader.f.d br(Context context) {
        bq(context);
        return new com.ss.android.socialbase.downloader.f.d();
    }

    public void a(int i) {
        c.DR().d(i);
    }

    public void b(int i) {
        c.DR().e(i);
    }

    public void c(int i) {
        c.DR().g(i);
    }

    public boolean d(int i) {
        return c.DR().gD(i);
    }

    public void e(int i) {
        c.DR().h(i);
    }

    public void a() {
        c.DR().c();
    }

    public void a(List<String> list) {
        c.DR().a(list);
    }

    public boolean gD(int i) {
        return c.DR().gN(i);
    }

    public com.ss.android.socialbase.downloader.f.c gV(int i) {
        return c.DR().gK(i);
    }

    public com.ss.android.socialbase.downloader.f.c D(String str, String str2) {
        return c.DR().C(str, str2);
    }

    public ag gW(int i) {
        return c.DR().gO(i);
    }

    public List<com.ss.android.socialbase.downloader.f.c> a(String str) {
        return c.DR().a(str);
    }

    public void i(int i) {
        c.DR().gQ(i);
    }

    public void j(int i) {
        c.DR().gR(i);
    }

    @Deprecated
    public void k(int i) {
        c.DR().a(i, null, com.ss.android.socialbase.downloader.a.h.MAIN, true);
    }

    @Deprecated
    public void a(int i, ac acVar) {
        if (acVar == null) {
            return;
        }
        c.DR().b(i, acVar, com.ss.android.socialbase.downloader.a.h.MAIN, true);
    }

    public boolean c(com.ss.android.socialbase.downloader.f.c cVar) {
        return c.DR().c(cVar);
    }

    public List<com.ss.android.socialbase.downloader.f.c> ea(String str) {
        return c.DR().ea(str);
    }

    public List<com.ss.android.socialbase.downloader.f.c> eb(String str) {
        return c.DR().eb(str);
    }

    public w gX(int i) {
        return c.DR().gU(i);
    }
}
