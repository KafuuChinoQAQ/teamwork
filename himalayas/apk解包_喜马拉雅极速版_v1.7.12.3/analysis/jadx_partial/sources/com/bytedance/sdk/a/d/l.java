package com.bytedance.sdk.a.d;

import android.annotation.TargetApi;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
class l extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue<c<?>> f1289a;
    private final com.bytedance.sdk.a.g.c aFF;
    private final com.bytedance.sdk.a.g.b aFG;
    private final com.bytedance.sdk.a.g.d aFH;
    private volatile boolean e = false;

    public l(BlockingQueue<c<?>> blockingQueue, com.bytedance.sdk.a.g.c cVar, com.bytedance.sdk.a.g.b bVar, com.bytedance.sdk.a.g.d dVar) {
        this.f1289a = blockingQueue;
        this.aFF = cVar;
        this.aFG = bVar;
        this.aFH = dVar;
    }

    public void a() {
        this.e = true;
        interrupt();
    }

    @TargetApi(14)
    private void f(c<?> cVar) {
        if (Build.VERSION.SDK_INT >= 14) {
            TrafficStats.setThreadStatsTag(cVar.getTrafficStatsTag());
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                b();
            } catch (InterruptedException unused) {
                if (this.e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                r.h("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    private void b() throws InterruptedException {
        a(this.f1289a.take());
    }

    void a(c<?> cVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        cVar.a(3);
        try {
            try {
                cVar.addMarker("network-queue-take");
                if (cVar.isCanceled()) {
                    cVar.a("network-discard-cancelled");
                    cVar.e();
                    return;
                }
                f(cVar);
                m mVarC = this.aFF.c(cVar);
                cVar.setNetDuration(mVarC.f);
                cVar.addMarker("network-http-complete");
                if (mVarC.e && cVar.hasHadResponseDelivered()) {
                    cVar.a("not-modified");
                    cVar.e();
                    return;
                }
                p<?> pVarA = cVar.a(mVarC);
                cVar.setNetDuration(mVarC.f);
                cVar.addMarker("network-parse-complete");
                if (cVar.shouldCache() && pVarA.aFQ != null) {
                    this.aFG.a(cVar.getCacheKey(), pVarA.aFQ);
                    cVar.addMarker("network-cache-written");
                }
                cVar.markDelivered();
                this.aFH.a(cVar, pVarA);
                cVar.b(pVarA);
            } catch (com.bytedance.sdk.a.f.a e) {
                e.z(SystemClock.elapsedRealtime() - jElapsedRealtime);
                a(cVar, e);
                cVar.e();
            } catch (Exception e2) {
                r.a(e2, "Unhandled exception %s", e2.toString());
                com.bytedance.sdk.a.f.a aVar = new com.bytedance.sdk.a.f.a(e2);
                aVar.z(SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.aFH.a(cVar, aVar);
                cVar.e();
            } catch (Throwable th) {
                r.a(th, "NetworkDispatcher Unhandled throwable %s", th.toString());
                com.bytedance.sdk.a.f.a aVar2 = new com.bytedance.sdk.a.f.a(th);
                aVar2.z(SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.aFH.a(cVar, aVar2);
                cVar.e();
            }
        } finally {
            cVar.a(4);
        }
    }

    private void a(c<?> cVar, com.bytedance.sdk.a.f.a aVar) {
        this.aFH.a(cVar, cVar.a(aVar));
    }
}
