package android.arch.a.a;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class b extends c {
    private final Object bc = new Object();
    private ExecutorService bd = Executors.newFixedThreadPool(2);
    private volatile Handler be;

    @Override // android.arch.a.a.c
    public void c(Runnable runnable) {
        this.bd.execute(runnable);
    }

    @Override // android.arch.a.a.c
    public void d(Runnable runnable) {
        if (this.be == null) {
            synchronized (this.bc) {
                if (this.be == null) {
                    this.be = new Handler(Looper.getMainLooper());
                }
            }
        }
        this.be.post(runnable);
    }

    @Override // android.arch.a.a.c
    public boolean ad() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
