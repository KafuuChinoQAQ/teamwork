package com.vivo.push.util;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
final class e implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f4363a;

    e(String str) {
        this.f4363a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName(this.f4363a);
        thread.setDaemon(true);
        return thread;
    }
}
