package com.ximalaya.ting.android.host.manager.v;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static volatile c cfH;
    private static final byte[] cfI = new byte[0];
    private final BlockingQueue<Runnable> cfK = new LinkedBlockingQueue();
    private final List<Runnable> cfL = new ArrayList();
    private d cfJ = new d(1, 1, 30, TimeUnit.SECONDS, this.cfK, this.cfL);

    public static c XT() {
        if (cfH == null) {
            synchronized (cfI) {
                if (cfH == null) {
                    cfH = new c();
                }
            }
        }
        return cfH;
    }

    private c() {
        a(new d.a() { // from class: com.ximalaya.ting.android.host.manager.v.c.1
            @Override // com.ximalaya.ting.android.host.manager.v.d.a
            public void a(b bVar) {
            }

            @Override // com.ximalaya.ting.android.host.manager.v.d.a
            public void a(b bVar, boolean z) {
            }

            @Override // com.ximalaya.ting.android.host.manager.v.d.a
            public void b(b bVar) {
            }

            @Override // com.ximalaya.ting.android.host.manager.v.d.a
            public void c(b bVar) {
            }

            @Override // com.ximalaya.ting.android.host.manager.v.d.a
            public void d(b bVar) {
                if (((a) bVar) == null) {
                }
            }

            @Override // com.ximalaya.ting.android.host.manager.v.d.a
            public void e(b bVar) {
                a aVar = (a) bVar;
                if (aVar.XS()) {
                    synchronized (c.this.cfL) {
                        c.this.cfL.add(aVar);
                    }
                }
            }
        });
    }

    public void a(a aVar, boolean z) {
        synchronized (cfI) {
            this.cfJ.b(aVar, z);
        }
    }

    public void a(d.a aVar) {
        this.cfJ.a(aVar);
    }

    public d XU() {
        return this.cfJ;
    }
}
