package pl.droidsonroids.gif;

/* JADX INFO: loaded from: classes2.dex */
class b {
    private volatile boolean dTA;

    b() {
    }

    synchronized void set(boolean z) {
        try {
            if (z) {
                open();
            } else {
                close();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void open() {
        boolean z = this.dTA;
        this.dTA = true;
        if (!z) {
            notify();
        }
    }

    synchronized void close() {
        this.dTA = false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    synchronized void block() throws InterruptedException {
        while (!this.dTA) {
            wait();
        }
    }
}
