package okhttp3.internal;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements Runnable {
    protected final String name;

    protected abstract void execute();

    public c(String str, Object... objArr) {
        this.name = e.format(str, objArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.name);
        try {
            execute();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
