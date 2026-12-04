package com.ximalaya.ting.android.framework.g;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public class y {
    public static ExecutorService fJ(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.ximalaya.ting.android.framework.g.y.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, str);
            }
        });
    }
}
