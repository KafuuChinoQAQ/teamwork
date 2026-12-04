package com.bytedance.sdk.a.d;

import android.os.Process;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
class g extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f1271a = r.f1295a;
    private final BlockingQueue<c<?>> aFx;
    private final com.bytedance.sdk.a.g.b aFy;
    private final com.bytedance.sdk.a.g.d aFz;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BlockingQueue<c<?>> f1272b;
    private volatile boolean f = false;
    private final a aFA = new a(this);

    public g(BlockingQueue<c<?>> blockingQueue, BlockingQueue<c<?>> blockingQueue2, com.bytedance.sdk.a.g.b bVar, com.bytedance.sdk.a.g.d dVar) {
        this.f1272b = blockingQueue;
        this.aFx = blockingQueue2;
        this.aFy = bVar;
        this.aFz = dVar;
    }

    public void a() {
        this.f = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (f1271a) {
            r.f("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.aFy.a();
        while (true) {
            try {
                b();
            } catch (InterruptedException unused) {
                if (this.f) {
                    Thread.currentThread().interrupt();
                    return;
                }
                r.h("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    private void b() throws InterruptedException {
        a(this.f1272b.take());
    }

    void a(final c<?> cVar) throws InterruptedException {
        cVar.addMarker("cache-queue-take");
        cVar.a(1);
        try {
            try {
                if (cVar.isCanceled()) {
                    cVar.a("cache-discard-canceled");
                    return;
                }
                com.bytedance.sdk.a.g.b.a aVarAV = this.aFy.aV(cVar.getCacheKey());
                if (aVarAV == null) {
                    cVar.addMarker("cache-miss");
                    if (!this.aFA.d(cVar)) {
                        this.aFx.put(cVar);
                    }
                    return;
                }
                if (aVarAV.a()) {
                    cVar.addMarker("cache-hit-expired");
                    cVar.setCacheEntry(aVarAV);
                    if (!this.aFA.d(cVar)) {
                        this.aFx.put(cVar);
                    }
                    return;
                }
                cVar.addMarker("cache-hit");
                p<?> pVarA = cVar.a(new m(aVarAV.f1310b, aVarAV.h));
                cVar.addMarker("cache-hit-parsed");
                if (aVarAV.b()) {
                    cVar.addMarker("cache-hit-refresh-needed");
                    cVar.setCacheEntry(aVarAV);
                    pVarA.d = true;
                    if (this.aFA.d(cVar)) {
                        this.aFz.a(cVar, pVarA);
                    } else {
                        this.aFz.a(cVar, pVarA, new Runnable() { // from class: com.bytedance.sdk.a.d.g.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    g.this.aFx.put(cVar);
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                }
                            }
                        });
                    }
                } else {
                    this.aFz.a(cVar, pVarA);
                }
            } catch (Throwable th) {
                r.a(th, "CacheDispatcher Unhandled Throwable %s", th.toString());
                this.aFz.a(cVar, new com.bytedance.sdk.a.f.a(th));
            }
        } finally {
            cVar.a(2);
        }
    }

    private static class a implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, List<c<?>>> f1273a = new HashMap();
        private final g aFB;

        a(g gVar) {
            this.aFB = gVar;
        }

        @Override // com.bytedance.sdk.a.d.c.a
        public void a(c<?> cVar, p<?> pVar) {
            List<c<?>> listRemove;
            if (pVar.aFQ == null || pVar.aFQ.a()) {
                a(cVar);
                return;
            }
            String cacheKey = cVar.getCacheKey();
            synchronized (this) {
                listRemove = this.f1273a.remove(cacheKey);
            }
            if (listRemove != null) {
                if (r.f1295a) {
                    r.f("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(listRemove.size()), cacheKey);
                }
                Iterator<c<?>> it = listRemove.iterator();
                while (it.hasNext()) {
                    this.aFB.aFz.a(it.next(), pVar);
                }
            }
        }

        @Override // com.bytedance.sdk.a.d.c.a
        public synchronized void a(c<?> cVar) {
            String cacheKey = cVar.getCacheKey();
            List<c<?>> listRemove = this.f1273a.remove(cacheKey);
            if (listRemove != null && !listRemove.isEmpty()) {
                if (r.f1295a) {
                    r.f("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(listRemove.size()), cacheKey);
                }
                c<?> cVarRemove = listRemove.remove(0);
                this.f1273a.put(cacheKey, listRemove);
                cVarRemove.a(this);
                try {
                    this.aFB.aFx.put(cVarRemove);
                } catch (InterruptedException e) {
                    r.h("Couldn't add request to queue. %s", e.toString());
                    Thread.currentThread().interrupt();
                    this.aFB.a();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized boolean d(c<?> cVar) {
            String cacheKey = cVar.getCacheKey();
            if (this.f1273a.containsKey(cacheKey)) {
                List<c<?>> arrayList = this.f1273a.get(cacheKey);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                cVar.addMarker("waiting-for-response");
                arrayList.add(cVar);
                this.f1273a.put(cacheKey, arrayList);
                if (r.f1295a) {
                    r.g("Request for cacheKey=%s is in flight, putting on hold.", cacheKey);
                }
                return true;
            }
            this.f1273a.put(cacheKey, null);
            cVar.a(this);
            if (r.f1295a) {
                r.g("new request, sending to network %s", cacheKey);
            }
            return false;
        }
    }
}
