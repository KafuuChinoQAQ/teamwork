package okhttp3;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    static final /* synthetic */ boolean XH = !j.class.desiredAssertionStatus();
    private static final Executor dKc = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), okhttp3.internal.e.o("OkHttp ConnectionPool", true));
    private final int dKd;
    private final long dKe;
    private final Runnable dKf;
    private final Deque<okhttp3.internal.b.c> dKg;
    final okhttp3.internal.b.d dKh;
    boolean dKi;

    public j() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public j(int i, long j, TimeUnit timeUnit) {
        this.dKf = new Runnable() { // from class: okhttp3.j.1
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    long jBV = j.this.bV(System.nanoTime());
                    if (jBV == -1) {
                        return;
                    }
                    if (jBV > 0) {
                        long j2 = jBV / 1000000;
                        long j3 = jBV - (1000000 * j2);
                        synchronized (j.this) {
                            try {
                                j.this.wait(j2, (int) j3);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }
            }
        };
        this.dKg = new ArrayDeque();
        this.dKh = new okhttp3.internal.b.d();
        this.dKd = i;
        this.dKe = timeUnit.toNanos(j);
        if (j > 0) {
            return;
        }
        throw new IllegalArgumentException("keepAliveDuration <= 0: " + j);
    }

    @Nullable
    okhttp3.internal.b.c a(a aVar, okhttp3.internal.b.g gVar, ae aeVar) {
        if (!XH && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (okhttp3.internal.b.c cVar : this.dKg) {
            if (cVar.a(aVar, aeVar)) {
                gVar.a(cVar, true);
                return cVar;
            }
        }
        return null;
    }

    @Nullable
    Socket a(a aVar, okhttp3.internal.b.g gVar) {
        if (!XH && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (okhttp3.internal.b.c cVar : this.dKg) {
            if (cVar.a(aVar, null) && cVar.aEh() && cVar != gVar.aEs()) {
                return gVar.d(cVar);
            }
        }
        return null;
    }

    void a(okhttp3.internal.b.c cVar) {
        if (!XH && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.dKi) {
            this.dKi = true;
            dKc.execute(this.dKf);
        }
        this.dKg.add(cVar);
    }

    boolean b(okhttp3.internal.b.c cVar) {
        if (!XH && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (cVar.dNW || this.dKd == 0) {
            this.dKg.remove(cVar);
            return true;
        }
        notifyAll();
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    long bV(long j) {
        synchronized (this) {
            long j2 = Long.MIN_VALUE;
            okhttp3.internal.b.c cVar = null;
            int i = 0;
            int i2 = 0;
            for (okhttp3.internal.b.c cVar2 : this.dKg) {
                if (a(cVar2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - cVar2.dOa;
                    if (j3 > j2) {
                        cVar = cVar2;
                        j2 = j3;
                    }
                }
            }
            if (j2 < this.dKe && i <= this.dKd) {
                if (i > 0) {
                    return this.dKe - j2;
                }
                if (i2 > 0) {
                    return this.dKe;
                }
                this.dKi = false;
                return -1L;
            }
            this.dKg.remove(cVar);
            okhttp3.internal.e.b(cVar.socket());
            return 0L;
        }
    }

    private int a(okhttp3.internal.b.c cVar, long j) {
        List<Reference<okhttp3.internal.b.g>> list = cVar.dNZ;
        int i = 0;
        while (i < list.size()) {
            Reference<okhttp3.internal.b.g> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                okhttp3.internal.h.f.aFx().g("A connection to " + cVar.aCe().aDN().aBA() + " was leaked. Did you forget to close a response body?", ((okhttp3.internal.b.g.a) reference).dOl);
                list.remove(i);
                cVar.dNW = true;
                if (list.isEmpty()) {
                    cVar.dOa = j - this.dKe;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
