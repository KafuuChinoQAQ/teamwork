package com.sina.util.dnscache.f;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static a aXK;
    private static ExecutorService aXL;
    private static final Object lock = new Object();

    public static a AG() {
        if (aXK == null) {
            synchronized (lock) {
                if (aXK == null) {
                    aXK = new a();
                    aXL = new ThreadPoolExecutor(1, 100, 120L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC0120a(), new ThreadPoolExecutor.DiscardPolicy());
                }
            }
        }
        return aXK;
    }

    public void execute(Runnable runnable) {
        ExecutorService executorService = aXL;
        if (executorService != null && !executorService.isShutdown()) {
            aXL.execute(runnable);
        } else {
            new Thread(runnable).start();
        }
    }

    /* JADX INFO: renamed from: com.sina.util.dnscache.f.a$a, reason: collision with other inner class name */
    static class ThreadFactoryC0120a implements ThreadFactory {
        private static final AtomicInteger aXM = new AtomicInteger(1);
        private final ThreadGroup aXN;
        private final AtomicInteger aXO = new AtomicInteger(1);
        private final String aXP;

        ThreadFactoryC0120a() {
            SecurityManager securityManager = System.getSecurityManager();
            this.aXN = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.aXP = "RealTimeThreadPool-" + aXM.getAndIncrement() + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.aXN, runnable, this.aXP + this.aXO.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }
}
