package com.ximalaya.ting.android.host.manager.v;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private BlockingQueue<Runnable> cfK;
    private int cfN;
    private int cfO;
    private int cfP;
    private TimeUnit cfQ;
    private ThreadPoolExecutor cfR;
    private List<Runnable> cfS;
    private List<Runnable> cfT;
    private List<a> cfU = new ArrayList();

    public interface a {
        void a(b bVar);

        void a(b bVar, boolean z);

        void b(b bVar);

        void c(b bVar);

        void d(b bVar);

        void e(b bVar);
    }

    protected d(int i, int i2, int i3, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, List<Runnable> list) {
        this.cfN = 3;
        this.cfO = 3;
        this.cfP = 30;
        this.cfQ = TimeUnit.SECONDS;
        this.cfS = new ArrayList(this.cfN);
        this.cfN = i;
        this.cfO = i2;
        this.cfP = i3;
        this.cfQ = timeUnit;
        this.cfK = blockingQueue;
        this.cfT = list;
        this.cfK.clear();
        setup();
    }

    private void setup() {
        this.cfR = new ThreadPoolExecutor(this.cfN, this.cfO, this.cfP, this.cfQ, this.cfK, new ThreadFactory() { // from class: com.ximalaya.ting.android.host.manager.v.d.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "Download");
            }
        });
        this.cfR.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: com.ximalaya.ting.android.host.manager.v.d.2
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                synchronized (d.this.cfT) {
                    try {
                        if (runnable == null) {
                            return;
                        }
                        if (d.this.cfT != null) {
                            d.this.cfT.add(runnable);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    public void f(b bVar) {
        synchronized (this.cfS) {
            this.cfS.add(bVar);
        }
    }

    public void g(b bVar) {
        synchronized (this.cfS) {
            this.cfS.remove(bVar);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b(b bVar, boolean z) {
        b bVar2;
        if (bVar == null || this.cfS.contains(bVar) || this.cfK.contains(bVar)) {
            return;
        }
        synchronized (this.cfU) {
            Iterator<a> it = this.cfU.iterator();
            while (it.hasNext()) {
                it.next().a(bVar, z);
            }
        }
        synchronized (this.cfT) {
            if (this.cfT.contains(bVar)) {
                this.cfT.remove(bVar);
            }
        }
        if (z) {
            synchronized (this.cfK) {
                if (this.cfK.size() < this.cfN) {
                    this.cfR.execute(bVar);
                } else {
                    ArrayList arrayList = new ArrayList(this.cfK.size());
                    arrayList.addAll(this.cfK);
                    this.cfK.clear();
                    synchronized (this.cfS) {
                        bVar2 = (b) this.cfS.get(0);
                        for (int i = 1; i < this.cfS.size(); i++) {
                            b bVar3 = (b) this.cfS.get(i);
                            if (bVar3.FL < bVar2.FL) {
                                bVar2 = bVar3;
                            }
                        }
                    }
                    bVar.mE = 1;
                    this.cfR.execute(bVar);
                    bVar2.stop();
                    this.cfR.execute(bVar2);
                    this.cfK.addAll(arrayList);
                }
            }
            return;
        }
        bVar.mE = 1;
        this.cfR.execute(bVar);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void h(b bVar) {
        synchronized (this.cfU) {
            Iterator<a> it = this.cfU.iterator();
            while (it.hasNext()) {
                it.next().b(bVar);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void i(b bVar) {
        synchronized (this.cfU) {
            Iterator<a> it = this.cfU.iterator();
            while (it.hasNext()) {
                it.next().c(bVar);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void j(b bVar) {
        synchronized (this.cfU) {
            Iterator<a> it = this.cfU.iterator();
            while (it.hasNext()) {
                it.next().e(bVar);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void k(b bVar) {
        synchronized (this.cfU) {
            Iterator<a> it = this.cfU.iterator();
            while (it.hasNext()) {
                it.next().d(bVar);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void l(b bVar) {
        synchronized (this.cfU) {
            Iterator<a> it = this.cfU.iterator();
            while (it.hasNext()) {
                it.next().a(bVar);
            }
        }
    }

    public void a(a aVar) {
        synchronized (this.cfU) {
            this.cfU.add(aVar);
        }
    }
}
