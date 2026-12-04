package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class m<T> {
    public static Executor avj = Executors.newCachedThreadPool();
    private Thread avk;
    private final Set<i<T>> avl;
    private final Set<i<Throwable>> avm;
    private final FutureTask<l<T>> avn;
    private volatile l<T> avo;
    private final Handler handler;

    public m(Callable<l<T>> callable) {
        this(callable, false);
    }

    m(Callable<l<T>> callable, boolean z) {
        this.avl = new LinkedHashSet(1);
        this.avm = new LinkedHashSet(1);
        this.handler = new Handler(Looper.getMainLooper());
        this.avo = null;
        this.avn = new FutureTask<>(callable);
        if (z) {
            try {
                a(callable.call());
                return;
            } catch (Throwable th) {
                a(new l<>(th));
                return;
            }
        }
        avj.execute(this.avn);
        rK();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(l<T> lVar) {
        if (this.avo != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.avo = lVar;
        rJ();
    }

    public synchronized m<T> a(i<T> iVar) {
        if (this.avo != null && this.avo.getValue() != null) {
            iVar.onResult(this.avo.getValue());
        }
        this.avl.add(iVar);
        rK();
        return this;
    }

    public synchronized m<T> b(i<T> iVar) {
        this.avl.remove(iVar);
        rL();
        return this;
    }

    public synchronized m<T> c(i<Throwable> iVar) {
        if (this.avo != null && this.avo.getException() != null) {
            iVar.onResult(this.avo.getException());
        }
        this.avm.add(iVar);
        rK();
        return this;
    }

    public synchronized m<T> d(i<Throwable> iVar) {
        this.avm.remove(iVar);
        rL();
        return this;
    }

    private void rJ() {
        this.handler.post(new Runnable() { // from class: com.airbnb.lottie.m.1
            @Override // java.lang.Runnable
            public void run() {
                if (m.this.avo == null || m.this.avn.isCancelled()) {
                    return;
                }
                l lVar = m.this.avo;
                if (lVar.getValue() != null) {
                    m.this.aF(lVar.getValue());
                } else {
                    m.this.g(lVar.getException());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aF(T t) {
        Iterator it = new ArrayList(this.avl).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onResult(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Throwable th) {
        ArrayList arrayList = new ArrayList(this.avm);
        if (arrayList.isEmpty()) {
            Log.w("LOTTIE", "Lottie encountered an error but no failure listener was added.", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((i) it.next()).onResult(th);
        }
    }

    private synchronized void rK() {
        if (!rM() && this.avo == null) {
            this.avk = new Thread("LottieTaskObserver") { // from class: com.airbnb.lottie.m.2
                private boolean avq = false;

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    while (!isInterrupted() && !this.avq) {
                        if (m.this.avn.isDone()) {
                            try {
                                m.this.a((l) m.this.avn.get());
                            } catch (InterruptedException | ExecutionException e) {
                                m.this.a(new l(e));
                            }
                            this.avq = true;
                            m.this.rL();
                        }
                    }
                }
            };
            this.avk.start();
            d.aq("Starting TaskObserver thread");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void rL() {
        if (rM()) {
            if (this.avl.isEmpty() || this.avo != null) {
                this.avk.interrupt();
                this.avk = null;
                d.aq("Stopping TaskObserver thread");
            }
        }
    }

    private boolean rM() {
        Thread thread = this.avk;
        return thread != null && thread.isAlive();
    }
}
