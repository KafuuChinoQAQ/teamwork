package b;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class a extends w {
    private static final long dRZ = TimeUnit.SECONDS.toMillis(60);
    private static final long dSa = TimeUnit.MILLISECONDS.toNanos(dRZ);

    @Nullable
    static a dSb;
    private boolean dSc;

    @Nullable
    private a dSd;
    private long dSe;

    protected void aDr() {
    }

    public final void enter() {
        if (this.dSc) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jAGe = aGe();
        boolean zAGf = aGf();
        if (jAGe != 0 || zAGf) {
            this.dSc = true;
            a(this, jAGe, zAGf);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static synchronized void a(a aVar, long j, boolean z) {
        if (dSb == null) {
            dSb = new a();
            new C0037a().start();
        }
        long jNanoTime = System.nanoTime();
        if (j != 0 && z) {
            aVar.dSe = Math.min(j, aVar.aGg() - jNanoTime) + jNanoTime;
        } else if (j != 0) {
            aVar.dSe = j + jNanoTime;
        } else if (z) {
            aVar.dSe = aVar.aGg();
        } else {
            throw new AssertionError();
        }
        long jCc = aVar.cc(jNanoTime);
        a aVar2 = dSb;
        while (aVar2.dSd != null && jCc >= aVar2.dSd.cc(jNanoTime)) {
            aVar2 = aVar2.dSd;
        }
        aVar.dSd = aVar2.dSd;
        aVar2.dSd = aVar;
        if (aVar2 == dSb) {
            a.class.notify();
        }
    }

    public final boolean aFD() {
        if (!this.dSc) {
            return false;
        }
        this.dSc = false;
        return a(this);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static synchronized boolean a(a aVar) {
        for (a aVar2 = dSb; aVar2 != null; aVar2 = aVar2.dSd) {
            if (aVar2.dSd == aVar) {
                aVar2.dSd = aVar.dSd;
                aVar.dSd = null;
                return false;
            }
        }
        return true;
    }

    private long cc(long j) {
        return this.dSe - j;
    }

    public final u a(final u uVar) {
        return new u() { // from class: b.a.1
            @Override // b.u
            public void b(c cVar, long j) throws IOException {
                x.b(cVar.size, 0L, j);
                while (true) {
                    long j2 = 0;
                    if (j <= 0) {
                        return;
                    }
                    r rVar = cVar.dSl;
                    while (j2 < 65536) {
                        j2 += (long) (rVar.limit - rVar.pos);
                        if (j2 >= j) {
                            j2 = j;
                            break;
                        }
                        rVar = rVar.dSK;
                    }
                    a.this.enter();
                    try {
                        try {
                            uVar.b(cVar, j2);
                            j -= j2;
                            a.this.gH(true);
                        } catch (IOException e) {
                            throw a.this.j(e);
                        }
                    } catch (Throwable th) {
                        a.this.gH(false);
                        throw th;
                    }
                }
            }

            @Override // b.u, java.io.Flushable
            public void flush() throws IOException {
                a.this.enter();
                try {
                    try {
                        uVar.flush();
                        a.this.gH(true);
                    } catch (IOException e) {
                        throw a.this.j(e);
                    }
                } catch (Throwable th) {
                    a.this.gH(false);
                    throw th;
                }
            }

            @Override // b.u, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                a.this.enter();
                try {
                    try {
                        uVar.close();
                        a.this.gH(true);
                    } catch (IOException e) {
                        throw a.this.j(e);
                    }
                } catch (Throwable th) {
                    a.this.gH(false);
                    throw th;
                }
            }

            @Override // b.u
            public w aDS() {
                return a.this;
            }

            public String toString() {
                return "AsyncTimeout.sink(" + uVar + ")";
            }
        };
    }

    public final v a(final v vVar) {
        return new v() { // from class: b.a.2
            @Override // b.v
            public long a(c cVar, long j) throws IOException {
                a.this.enter();
                try {
                    try {
                        long jA = vVar.a(cVar, j);
                        a.this.gH(true);
                        return jA;
                    } catch (IOException e) {
                        throw a.this.j(e);
                    }
                } catch (Throwable th) {
                    a.this.gH(false);
                    throw th;
                }
            }

            @Override // b.v, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    try {
                        vVar.close();
                        a.this.gH(true);
                    } catch (IOException e) {
                        throw a.this.j(e);
                    }
                } catch (Throwable th) {
                    a.this.gH(false);
                    throw th;
                }
            }

            @Override // b.v
            public w aDS() {
                return a.this;
            }

            public String toString() {
                return "AsyncTimeout.source(" + vVar + ")";
            }
        };
    }

    final void gH(boolean z) throws IOException {
        if (aFD() && z) {
            throw i(null);
        }
    }

    final IOException j(IOException iOException) throws IOException {
        return !aFD() ? iOException : i(iOException);
    }

    protected IOException i(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: renamed from: b.a$a, reason: collision with other inner class name */
    private static final class C0037a extends Thread {
        C0037a() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
        
            r1.aDr();
         */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<b.a> r0 = b.a.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                b.a r1 = b.a.aFE()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                b.a r2 = b.a.dSb     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                b.a.dSb = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.aDr()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.InterruptedException -> L0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: b.a.C0037a.run():void");
        }
    }

    @Nullable
    static a aFE() throws InterruptedException {
        a aVar = dSb.dSd;
        if (aVar == null) {
            long jNanoTime = System.nanoTime();
            a.class.wait(dRZ);
            if (dSb.dSd != null || System.nanoTime() - jNanoTime < dSa) {
                return null;
            }
            return dSb;
        }
        long jCc = aVar.cc(System.nanoTime());
        if (jCc > 0) {
            long j = jCc / 1000000;
            a.class.wait(j, (int) (jCc - (1000000 * j)));
            return null;
        }
        dSb.dSd = aVar.dSd;
        aVar.dSd = null;
        return aVar;
    }
}
