package android.arch.a.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class a extends c {
    private static volatile a aX;
    private static final Executor ba = new Executor() { // from class: android.arch.a.a.a.1
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.ac().d(runnable);
        }
    };
    private static final Executor bb = new Executor() { // from class: android.arch.a.a.a.2
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.ac().c(runnable);
        }
    };
    private c aZ = new b();
    private c aY = this.aZ;

    private a() {
    }

    public static a ac() {
        if (aX != null) {
            return aX;
        }
        synchronized (a.class) {
            if (aX == null) {
                aX = new a();
            }
        }
        return aX;
    }

    @Override // android.arch.a.a.c
    public void c(Runnable runnable) {
        this.aY.c(runnable);
    }

    @Override // android.arch.a.a.c
    public void d(Runnable runnable) {
        this.aY.d(runnable);
    }

    @Override // android.arch.a.a.c
    public boolean ad() {
        return this.aY.ad();
    }
}
