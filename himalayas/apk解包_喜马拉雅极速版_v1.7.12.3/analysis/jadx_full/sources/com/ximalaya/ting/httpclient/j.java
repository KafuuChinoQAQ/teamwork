package com.ximalaya.ting.httpclient;

/* JADX INFO: loaded from: classes2.dex */
public class j implements Runnable {
    private final Runnable aVv;
    public final f dbW;

    public j(f fVar, Runnable runnable) {
        this.dbW = fVar;
        this.aVv = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.dbW.tag) {
            if (this.dbW.isCanceled()) {
                return;
            }
            this.aVv.run();
        }
    }
}
