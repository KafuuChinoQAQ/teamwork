package b;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class w {
    public static final w dSP = new w() { // from class: b.w.1
        @Override // b.w
        public void aGj() throws IOException {
        }

        @Override // b.w
        public w cp(long j) {
            return this;
        }

        @Override // b.w
        public w e(long j, TimeUnit timeUnit) {
            return this;
        }
    };
    private boolean dSQ;
    private long dSR;
    private long dSS;

    public w e(long j, TimeUnit timeUnit) {
        if (j >= 0) {
            if (timeUnit == null) {
                throw new IllegalArgumentException("unit == null");
            }
            this.dSS = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException("timeout < 0: " + j);
    }

    public long aGe() {
        return this.dSS;
    }

    public boolean aGf() {
        return this.dSQ;
    }

    public long aGg() {
        if (!this.dSQ) {
            throw new IllegalStateException("No deadline");
        }
        return this.dSR;
    }

    public w cp(long j) {
        this.dSQ = true;
        this.dSR = j;
        return this;
    }

    public w aGh() {
        this.dSS = 0L;
        return this;
    }

    public w aGi() {
        this.dSQ = false;
        return this;
    }

    public void aGj() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.dSQ && this.dSR - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public final void bL(Object obj) throws InterruptedIOException {
        try {
            boolean zAGf = aGf();
            long jAGe = aGe();
            long jNanoTime = 0;
            if (!zAGf && jAGe == 0) {
                obj.wait();
                return;
            }
            long jNanoTime2 = System.nanoTime();
            if (zAGf && jAGe != 0) {
                jAGe = Math.min(jAGe, aGg() - jNanoTime2);
            } else if (zAGf) {
                jAGe = aGg() - jNanoTime2;
            }
            if (jAGe > 0) {
                long j = jAGe / 1000000;
                Long.signum(j);
                obj.wait(j, (int) (jAGe - (1000000 * j)));
                jNanoTime = System.nanoTime() - jNanoTime2;
            }
            if (jNanoTime >= jAGe) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }
}
