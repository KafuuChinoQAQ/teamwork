package com.bytedance.embedapplog.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f1206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1207b = 0;
    private boolean c;

    abstract boolean a();

    abstract long b();

    abstract boolean d();

    abstract String e();

    abstract long[] uu();

    c(Context context) {
        this.f1206a = context;
    }

    void f() {
        this.c = true;
    }

    boolean g() {
        return this.c;
    }

    final long h() {
        boolean zD;
        long jB;
        if (!(!a() || com.bytedance.embedapplog.util.d.a(this.f1206a))) {
            return 60000L;
        }
        long jB2 = b();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jB2 > 1000 + jCurrentTimeMillis) {
            return jB2 - jCurrentTimeMillis;
        }
        try {
            zD = d();
        } catch (Exception e) {
            com.bytedance.embedapplog.util.h.a(e);
            zD = false;
        }
        if (zD) {
            this.f1207b = 0;
            jB = b() - System.currentTimeMillis();
        } else {
            long[] jArrUu = uu();
            int i = this.f1207b;
            this.f1207b = i + 1;
            jB = jArrUu[i % jArrUu.length];
        }
        com.bytedance.embedapplog.util.h.d(e() + " worked:" + zD + " " + jB, null);
        return jB;
    }
}
