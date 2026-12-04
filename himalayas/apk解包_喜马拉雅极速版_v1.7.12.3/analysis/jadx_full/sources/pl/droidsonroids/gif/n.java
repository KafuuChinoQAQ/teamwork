package pl.droidsonroids.gif;

/* JADX INFO: loaded from: classes2.dex */
abstract class n implements Runnable {
    final c dUL;

    abstract void aGK();

    n(c cVar) {
        this.dUL = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.dUL.isRecycled()) {
                return;
            }
            aGK();
        } catch (Throwable th) {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
            }
            throw th;
        }
    }
}
