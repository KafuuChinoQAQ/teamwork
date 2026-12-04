package com.bytedance.tea.crash.a;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {
    private final c aGf;
    private volatile boolean c = false;
    private Runnable d = new Runnable() { // from class: com.bytedance.tea.crash.a.d.1
        @Override // java.lang.Runnable
        public void run() {
            d.this.c = false;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f2358a = a();

    d(c cVar) {
        this.aGf = cVar;
        com.bytedance.tea.crash.e.g.a(2L);
        com.bytedance.tea.crash.e.f.vp().a(4500L, this.d);
        com.bytedance.tea.crash.e.f.vp().a(5000L, this, 40, 5000L);
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int i;
        if (this.c) {
            return;
        }
        if (b()) {
            i = 200;
            str = "/data/anr/traces.txt";
        } else {
            str = null;
            i = 100;
        }
        if (this.aGf.a(i, str, 25)) {
            this.c = true;
        }
    }

    private long a() {
        File file = new File("/data/anr/traces.txt");
        if (file.exists()) {
            return file.lastModified();
        }
        return 0L;
    }

    private boolean b() {
        File file = new File("/data/anr/traces.txt");
        return file.exists() && file.canRead();
    }
}
