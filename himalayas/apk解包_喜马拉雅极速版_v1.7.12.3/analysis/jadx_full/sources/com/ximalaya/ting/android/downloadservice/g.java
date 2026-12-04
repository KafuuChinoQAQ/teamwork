package com.ximalaya.ting.android.downloadservice;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private ThreadPoolExecutor aUW;

    public g(BlockingQueue<Runnable> blockingQueue) {
        this.aUW = new ThreadPoolExecutor(1, 10, 1L, TimeUnit.SECONDS, blockingQueue, new ThreadFactory() { // from class: com.ximalaya.ting.android.downloadservice.g.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "download-track");
            }
        }, new ThreadPoolExecutor.AbortPolicy());
    }

    public synchronized boolean h(Runnable runnable) {
        try {
            this.aUW.execute(runnable);
        } catch (RejectedExecutionException unused) {
            return false;
        }
        return true;
    }

    public void shutdown() {
        this.aUW.shutdown();
    }
}
