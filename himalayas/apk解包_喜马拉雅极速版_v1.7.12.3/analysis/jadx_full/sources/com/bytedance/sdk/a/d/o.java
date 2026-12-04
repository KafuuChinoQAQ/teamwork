package com.bytedance.sdk.a.d;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f1292a;
    private final PriorityBlockingQueue<c<?>> aFI;
    private final PriorityBlockingQueue<c<?>> aFJ;
    private final com.bytedance.sdk.a.g.b aFK;
    private final com.bytedance.sdk.a.g.c aFL;
    private final com.bytedance.sdk.a.g.d aFM;
    private final l[] aFN;
    private g aFO;
    private final List<a> aFP;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<c<?>> f1293b;
    private final List<b> j;

    public interface a {
        void a(c<?> cVar, int i);
    }

    @Deprecated
    public interface b<T> {
        void a(c<T> cVar);
    }

    public o(com.bytedance.sdk.a.g.b bVar, com.bytedance.sdk.a.g.c cVar, int i, com.bytedance.sdk.a.g.d dVar) {
        this.f1292a = new AtomicInteger();
        this.f1293b = new HashSet();
        this.aFI = new PriorityBlockingQueue<>();
        this.aFJ = new PriorityBlockingQueue<>();
        this.j = new ArrayList();
        this.aFP = new ArrayList();
        this.aFK = bVar;
        this.aFL = cVar;
        this.aFN = new l[i];
        this.aFM = dVar;
    }

    public o(com.bytedance.sdk.a.g.b bVar, com.bytedance.sdk.a.g.c cVar, int i) {
        this(bVar, cVar, i, new j(new Handler(Looper.getMainLooper())));
    }

    public o(com.bytedance.sdk.a.g.b bVar, com.bytedance.sdk.a.g.c cVar) {
        this(bVar, cVar, 4);
    }

    public void a() {
        b();
        this.aFO = new g(this.aFI, this.aFJ, this.aFK, this.aFM);
        this.aFO.start();
        for (int i = 0; i < this.aFN.length; i++) {
            l lVar = new l(this.aFJ, this.aFL, this.aFK, this.aFM);
            this.aFN[i] = lVar;
            lVar.start();
        }
    }

    public void b() {
        g gVar = this.aFO;
        if (gVar != null) {
            gVar.a();
        }
        for (l lVar : this.aFN) {
            if (lVar != null) {
                lVar.a();
            }
        }
    }

    public int c() {
        return this.f1292a.incrementAndGet();
    }

    public <T> c<T> g(c<T> cVar) {
        f(cVar);
        cVar.setStartTime();
        cVar.setRequestQueue(this);
        synchronized (this.f1293b) {
            this.f1293b.add(cVar);
        }
        cVar.setSequence(c());
        cVar.addMarker("add-to-queue");
        a(cVar, 0);
        if (!cVar.shouldCache()) {
            this.aFJ.add(cVar);
            return cVar;
        }
        this.aFI.add(cVar);
        return cVar;
    }

    public <T> void f(c<T> cVar) {
        if (cVar == null || TextUtils.isEmpty(cVar.getUrl())) {
            return;
        }
        String url = cVar.getUrl();
        if (com.bytedance.sdk.a.a.uP() != null) {
            String strA = com.bytedance.sdk.a.a.uP().a(url);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            cVar.setUrl(strA);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    <T> void h(c<T> cVar) {
        synchronized (this.f1293b) {
            this.f1293b.remove(cVar);
        }
        synchronized (this.j) {
            Iterator<b> it = this.j.iterator();
            while (it.hasNext()) {
                it.next().a(cVar);
            }
        }
        a(cVar, 5);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    void a(c<?> cVar, int i) {
        synchronized (this.aFP) {
            Iterator<a> it = this.aFP.iterator();
            while (it.hasNext()) {
                it.next().a(cVar, i);
            }
        }
    }
}
