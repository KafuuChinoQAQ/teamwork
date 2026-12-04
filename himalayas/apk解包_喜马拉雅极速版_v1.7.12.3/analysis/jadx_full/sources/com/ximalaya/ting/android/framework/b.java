package com.ximalaya.ting.android.framework;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class b implements Thread.UncaughtExceptionHandler {
    private Thread.UncaughtExceptionHandler brs;
    private volatile boolean brt;
    private Context mContext;

    /* JADX INFO: loaded from: classes2.dex */
    private static class a {
        private static b bru = new b();
    }

    public static b Ir() {
        return a.bru;
    }

    public boolean Is() {
        return this.brt;
    }

    public void cI(boolean z) {
        this.brt = z;
    }

    private b() {
    }

    public void init(Context context) {
        this.mContext = context;
        this.brs = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (!Is()) {
            if (com.ximalaya.ting.android.framework.a.b(th, thread)) {
                return;
            }
            d.Iu().bR(this.mContext);
            if (thread != null && th != null && com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                com.ximalaya.ting.android.framework.a.a(this.mContext, thread, th);
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.brs;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
                return;
            } else {
                System.exit(0);
                return;
            }
        }
        this.brs.uncaughtException(thread, th);
    }
}
