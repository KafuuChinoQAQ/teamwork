package com.cmcm.cmgame.utils;

import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class h {

    public interface a extends Runnable {
        String a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(Throwable th) {
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ScheduledThreadPoolExecutor f2619a = h.yB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ScheduledThreadPoolExecutor yA() {
        return b.f2619a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ScheduledThreadPoolExecutor yB() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(3) { // from class: com.cmcm.cmgame.utils.h.1
            @Override // java.util.concurrent.ThreadPoolExecutor
            protected void afterExecute(Runnable runnable, Throwable th) {
                if (th == null && (runnable instanceof Future)) {
                    try {
                        ((Future) runnable).get();
                    } catch (ExecutionException e) {
                        h.h(e.getCause());
                    } catch (Exception e2) {
                        h.h(e2.getCause());
                    }
                }
            }
        };
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(false);
        return scheduledThreadPoolExecutor;
    }

    public static void a(a aVar) {
        a(aVar, com.umeng.commonsdk.proguard.c.d);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.cmcm.cmgame.utils.h$2] */
    private static void a(final a aVar, final long j) {
        new Thread() { // from class: com.cmcm.cmgame.utils.h.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                FutureTask futureTask = new FutureTask(new Callable<String>() { // from class: com.cmcm.cmgame.utils.h.2.1
                    @Override // java.util.concurrent.Callable
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public String call() {
                        if (aVar == null) {
                            return "success";
                        }
                        aVar.run();
                        return "success";
                    }
                });
                h.yA().execute(futureTask);
                try {
                    futureTask.get(j, TimeUnit.MILLISECONDS);
                    Log.d("gamesdk_ThreadPool", aVar.a() + " run success");
                } catch (InterruptedException unused) {
                } catch (ExecutionException e) {
                    h.h(e.getCause());
                } catch (TimeoutException unused2) {
                    Log.e("gamesdk_ThreadPool", aVar.a() + " timeout");
                }
            }
        }.start();
    }
}
