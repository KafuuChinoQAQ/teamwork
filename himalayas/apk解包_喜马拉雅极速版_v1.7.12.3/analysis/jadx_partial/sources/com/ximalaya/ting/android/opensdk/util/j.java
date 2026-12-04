package com.ximalaya.ting.android.opensdk.util;

import android.os.AsyncTask;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class j<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {
    private static final int KEEP_ALIVE_SECONDS = 30;
    public static final ThreadPoolExecutor MY_THREAD_POOL_EXECUTOR;
    public static String TAG = "MyAsyncTask";
    private static final BlockingQueue<Runnable> mPoolWorkQueue = new LinkedBlockingQueue();
    private static final ThreadFactory mThreadFactory = new ThreadFactory() { // from class: com.ximalaya.ting.android.opensdk.util.j.1
        private final AtomicInteger mCount = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "MyAsyncTask #" + this.mCount.getAndIncrement());
        }
    };
    private static final int CPU_COUNT = Runtime.getRuntime().availableProcessors();
    private static final int CORE_POOL_SIZE = Math.max(2, Math.min(CPU_COUNT - 1, 4));
    private static final int MAXIMUM_POOL_SIZE = (CPU_COUNT * 2) + 1;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(CORE_POOL_SIZE, MAXIMUM_POOL_SIZE, 30L, TimeUnit.SECONDS, mPoolWorkQueue, mThreadFactory);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        MY_THREAD_POOL_EXECUTOR = threadPoolExecutor;
    }

    public final j<Params, Progress, Result> o(Params... paramsArr) {
        com.ximalaya.ting.android.xmutil.d.i("MyAsyncTask", "MyAsyncTask --- myexec " + this);
        apE();
        executeOnExecutor(MY_THREAD_POOL_EXECUTOR, paramsArr);
        return this;
    }

    public static void execute(Runnable runnable) {
        apE();
        MY_THREAD_POOL_EXECUTOR.execute(runnable);
    }

    public static void b(Runnable runnable, boolean z) {
        apE();
        if (MY_THREAD_POOL_EXECUTOR.getQueue().size() < 10 || !z) {
            execute(runnable);
        }
    }

    private static void apE() {
        ThreadPoolExecutor threadPoolExecutor = MY_THREAD_POOL_EXECUTOR;
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            throw new RuntimeException("MY_THREAD_POOL_EXECUTOR is shutdown by unknown reason MY_THREAD_POOL_EXECUTOR:" + MY_THREAD_POOL_EXECUTOR);
        }
    }

    public static String apF() {
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        if (allStackTraces == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Thread thread : allStackTraces.keySet()) {
            if (thread != null) {
                sb.append("thread id: " + thread.getId() + ", name: " + thread.getName() + ", state:" + thread.getState() + ", priority:" + thread.getPriority());
                sb.append("\n");
                StackTraceElement[] stackTrace = thread.getStackTrace();
                if (stackTrace != null) {
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        sb.append("\t");
                        sb.append(stackTraceElement);
                        sb.append("\n");
                    }
                }
            }
        }
        return sb.toString();
    }
}
