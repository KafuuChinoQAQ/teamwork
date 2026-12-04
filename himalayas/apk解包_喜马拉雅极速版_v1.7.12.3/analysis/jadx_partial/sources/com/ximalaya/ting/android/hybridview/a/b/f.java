package com.ximalaya.ting.android.hybridview.a.b;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class f<T> implements RunnableFuture<T> {
    private RunnableFuture<T> cGo;
    private c cGp;

    public f(RunnableFuture<T> runnableFuture, c cVar) {
        this.cGo = runnableFuture;
        this.cGp = cVar;
    }

    public c ajI() {
        return this.cGp;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        this.cGo.run();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.cGo.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.cGo.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.cGo.isDone();
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        return this.cGo.get();
    }

    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.cGo.get(j, timeUnit);
    }
}
