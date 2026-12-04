package com.ximalaya.ting.android.patch.a;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private ThreadPoolExecutor aUW;

    public c(BlockingQueue<Runnable> blockingQueue) {
        this.aUW = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, blockingQueue, new ThreadPoolExecutor.AbortPolicy()) { // from class: com.ximalaya.ting.android.patch.a.c.1
            @Override // java.util.concurrent.ThreadPoolExecutor
            protected void beforeExecute(Thread thread, Runnable runnable) {
                com.ximalaya.ting.android.xmutil.d.i("BundleWorkThreadPool", "beforeExecute" + runnable.toString());
            }

            @Override // java.util.concurrent.ThreadPoolExecutor
            protected void afterExecute(Runnable runnable, Throwable th) {
                com.ximalaya.ting.android.xmutil.d.i("BundleWorkThreadPool", "afterExecute" + runnable.toString());
                if (runnable instanceof a) {
                    a aVar = (a) runnable;
                    if (aVar.cTg) {
                        c.this.h(aVar);
                    }
                }
            }
        };
        this.aUW.allowCoreThreadTimeOut(true);
    }

    public synchronized boolean h(Runnable runnable) {
        try {
            this.aUW.execute(runnable);
        } catch (RejectedExecutionException unused) {
            return false;
        }
        return true;
    }
}
