package com.bytedance.sdk.openadsdk.h;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
abstract class a implements k {
    private static final AtomicLong m = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile com.bytedance.sdk.openadsdk.h.a.a f2104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.bytedance.sdk.openadsdk.h.b.c f2105b;
    protected com.bytedance.sdk.openadsdk.h.d.a e;
    protected volatile List<i.b> f;
    protected volatile String g;
    protected volatile String h;
    protected volatile i i;
    protected volatile l j;
    protected final AtomicInteger c = new AtomicInteger();
    protected final AtomicLong d = new AtomicLong();
    protected volatile boolean k = false;
    public final long l = m.incrementAndGet();
    private final AtomicInteger n = new AtomicInteger(0);
    private int o = -1;

    protected void a(Boolean bool, String str, Throwable th) {
    }

    public a(com.bytedance.sdk.openadsdk.h.a.a aVar, com.bytedance.sdk.openadsdk.h.b.c cVar) {
        this.f2104a = aVar;
        this.f2105b = cVar;
    }

    public void a() {
        this.n.compareAndSet(0, 1);
    }

    public boolean b() {
        return this.n.get() == 1;
    }

    protected void c() {
        this.n.compareAndSet(0, 2);
    }

    public boolean d() {
        return this.n.get() == 2;
    }

    protected void e() throws com.bytedance.sdk.openadsdk.h.c.a {
        if (b()) {
            throw new com.bytedance.sdk.openadsdk.h.c.a();
        }
    }

    protected com.bytedance.sdk.openadsdk.h.e.a a(l.a aVar, int i, int i2, String str) throws IOException, com.bytedance.sdk.a.f.a {
        com.bytedance.sdk.openadsdk.h.e.b bVarB = com.bytedance.sdk.openadsdk.h.e.c.a().b();
        com.bytedance.sdk.openadsdk.h.e.f fVar = new com.bytedance.sdk.openadsdk.h.e.f();
        HashMap map = new HashMap();
        fVar.f2152b = aVar.f2195a;
        fVar.f2151a = 0;
        if ("HEAD".equalsIgnoreCase(str)) {
            fVar.f2151a = 4;
        }
        List<i.b> list = this.f;
        if (list != null && !list.isEmpty()) {
            for (i.b bVar : list) {
                if (!"Range".equalsIgnoreCase(bVar.f2187a) && !"Connection".equalsIgnoreCase(bVar.f2187a) && !"Proxy-Connection".equalsIgnoreCase(bVar.f2187a) && !"Host".equalsIgnoreCase(bVar.f2187a)) {
                    map.put(bVar.f2187a, bVar.f2188b);
                }
            }
        }
        String strA = com.bytedance.sdk.openadsdk.h.g.d.a(i, i2);
        if (strA != null) {
            map.put("Range", strA);
        }
        if (e.f) {
            map.put("Cache-Control", "no-cache");
        }
        d dVarC = d.c();
        f fVarA = f.a();
        boolean z = this.i == null;
        c cVarA = z ? dVarC.a() : fVarA.b();
        c cVarB = z ? dVarC.b() : fVarA.c();
        if (cVarA != null || cVarB != null) {
            if (cVarA != null) {
                fVar.c = cVarA.a(aVar.f2196b);
            }
            if (cVarB != null) {
                fVar.d = cVarB.a(aVar.f2196b);
            }
        }
        fVar.e = map;
        if (this.k) {
            this.k = false;
            return null;
        }
        return bVarB.a(fVar);
    }

    protected int f() {
        if (this.i != null) {
            return this.i.c.f2185a;
        }
        return this.f2104a instanceof com.bytedance.sdk.openadsdk.h.a.b ? 1 : 0;
    }

    protected boolean g() {
        return f() == 1;
    }

    protected void a(int i, int i2) {
        if (i <= 0 || i2 < 0) {
            return;
        }
        int i3 = e.g;
        int iF = f();
        if (i3 == 1 || (i3 == 2 && iF == 1)) {
            int i4 = (int) ((i2 / i) * 100.0f);
            if (i4 > 100) {
                i4 = 100;
            }
            synchronized (this) {
                if (i4 <= this.o) {
                    return;
                }
                this.o = i4;
                com.bytedance.sdk.openadsdk.h.g.d.b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.e != null) {
                            a.this.e.a(a.this.j, a.this.o);
                        }
                    }
                });
            }
        }
    }
}
