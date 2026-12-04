package com.ximalaya.ting.android.hybridview.h;

import android.util.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static ExecutorService cIX;

    private static synchronized void akE() {
        if (cIX == null || cIX.isShutdown()) {
            cIX = Executors.newFixedThreadPool(4);
        }
    }

    public static synchronized void execute(Runnable runnable) {
        Log.i("ThreadPool", "execute:" + runnable.getClass().getName());
        akE();
        cIX.execute(runnable);
    }
}
