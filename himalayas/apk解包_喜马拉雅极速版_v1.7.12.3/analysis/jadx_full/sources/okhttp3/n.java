package okhttp3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    static final /* synthetic */ boolean XH = !n.class.desiredAssertionStatus();

    @Nullable
    private ExecutorService aXL;

    @Nullable
    private Runnable dKG;
    private int dKE = 64;
    private int dKF = 5;
    private final Deque<z.a> dKH = new ArrayDeque();
    private final Deque<z.a> dKI = new ArrayDeque();
    private final Deque<z> dKJ = new ArrayDeque();

    public n(ExecutorService executorService) {
        this.aXL = executorService;
    }

    public n() {
    }

    public synchronized ExecutorService aCl() {
        if (this.aXL == null) {
            this.aXL = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), okhttp3.internal.e.o("OkHttp Dispatcher", false));
        }
        return this.aXL;
    }

    public void oq(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("max < 1: " + i);
        }
        synchronized (this) {
            this.dKE = i;
        }
        aCm();
    }

    public void or(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("max < 1: " + i);
        }
        synchronized (this) {
            this.dKF = i;
        }
        aCm();
    }

    void a(z.a aVar) {
        synchronized (this) {
            this.dKH.add(aVar);
        }
        aCm();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private boolean aCm() {
        int i;
        boolean z;
        if (!XH && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<z.a> it = this.dKH.iterator();
            while (it.hasNext()) {
                z.a next = it.next();
                if (this.dKI.size() >= this.dKE) {
                    break;
                }
                if (b(next) < this.dKF) {
                    it.remove();
                    arrayList.add(next);
                    this.dKI.add(next);
                }
            }
            z = aCp() > 0;
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((z.a) arrayList.get(i)).e(aCl());
        }
        return z;
    }

    private int b(z.a aVar) {
        int i = 0;
        for (z.a aVar2 : this.dKI) {
            if (!aVar2.aDs().dMa && aVar2.aCE().equals(aVar.aCE())) {
                i++;
            }
        }
        return i;
    }

    synchronized void a(z zVar) {
        this.dKJ.add(zVar);
    }

    void c(z.a aVar) {
        a(this.dKI, aVar);
    }

    void b(z zVar) {
        a(this.dKJ, zVar);
    }

    private <T> void a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.dKG;
        }
        if (aCm() || runnable == null) {
            return;
        }
        runnable.run();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized List<e> aCn() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<z.a> it = this.dKH.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().aDs());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized List<e> aCo() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.dKJ);
        Iterator<z.a> it = this.dKI.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().aDs());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public synchronized int aCp() {
        return this.dKI.size() + this.dKJ.size();
    }
}
