package com.bytedance.sdk.a.d;

import android.os.Handler;
import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
class j implements com.bytedance.sdk.a.g.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f1282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f1283b = Executors.newCachedThreadPool();
    private com.bytedance.sdk.a.c.c aFC = com.bytedance.sdk.a.c.f.uW();

    public j(final Handler handler) {
        this.f1282a = new Executor() { // from class: com.bytedance.sdk.a.d.j.1
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    private Executor e(c<?> cVar) {
        return (cVar == null || cVar.isResponseOnMain()) ? this.f1282a : this.f1283b;
    }

    @Override // com.bytedance.sdk.a.g.d
    public void a(c<?> cVar, p<?> pVar) {
        a(cVar, pVar, null);
        com.bytedance.sdk.a.c.c cVar2 = this.aFC;
        if (cVar2 != null) {
            cVar2.a(cVar, pVar);
        }
    }

    @Override // com.bytedance.sdk.a.g.d
    public void a(c<?> cVar, p<?> pVar, Runnable runnable) {
        cVar.markDelivered();
        cVar.addMarker("post-response");
        e(cVar).execute(new a(cVar, pVar, runnable));
        com.bytedance.sdk.a.c.c cVar2 = this.aFC;
        if (cVar2 != null) {
            cVar2.a(cVar, pVar);
        }
    }

    @Override // com.bytedance.sdk.a.g.d
    public void a(c<?> cVar, com.bytedance.sdk.a.f.a aVar) {
        cVar.addMarker("post-error");
        e(cVar).execute(new a(cVar, p.c(aVar), null));
        com.bytedance.sdk.a.c.c cVar2 = this.aFC;
        if (cVar2 != null) {
            cVar2.a(cVar, aVar);
        }
    }

    private static class a implements Runnable {
        private final c aEY;
        private final Runnable aFE;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p f1285b;

        public a(c cVar, p pVar, Runnable runnable) {
            this.aEY = cVar;
            this.f1285b = pVar;
            this.aFE = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.aEY.isCanceled()) {
                this.aEY.a("canceled-at-delivery");
                return;
            }
            this.f1285b.g = this.aEY.getExtra();
            this.f1285b.x(SystemClock.elapsedRealtime() - this.aEY.getStartTime());
            this.f1285b.y(this.aEY.getNetDuration());
            if (this.f1285b.a()) {
                try {
                    this.aEY.a(this.f1285b);
                } catch (Throwable unused) {
                }
            } else {
                try {
                    this.aEY.deliverError(this.f1285b);
                } catch (Throwable unused2) {
                }
            }
            if (this.f1285b.d) {
                this.aEY.addMarker("intermediate-response");
            } else {
                this.aEY.a("done");
            }
            Runnable runnable = this.aFE;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Throwable unused3) {
                }
            }
        }
    }
}
