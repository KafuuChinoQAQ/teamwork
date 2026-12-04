package com.vivo.push.util;

import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f4361a = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f4362b = Math.max(2, Math.min(f4361a - 1, 4));
    private static final int c = (f4361a * 2) + 1;
    private static ExecutorService d = a("COMMON_THREAD");

    public static ExecutorService a(String str) {
        return new ThreadPoolExecutor(f4362b, c, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT), new e(str), new ThreadPoolExecutor.DiscardPolicy());
    }
}
