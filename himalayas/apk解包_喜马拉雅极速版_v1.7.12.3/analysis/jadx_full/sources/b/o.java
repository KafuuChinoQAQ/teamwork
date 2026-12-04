package b;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    final long dSB;
    boolean dSC;
    boolean dSD;
    final c dQS = new c();
    private final u dSE = new a();
    private final v dSF = new b();

    public o(long j) {
        if (j < 1) {
            throw new IllegalArgumentException("maxBufferSize < 1: " + j);
        }
        this.dSB = j;
    }

    public final v aGr() {
        return this.dSF;
    }

    public final u aGs() {
        return this.dSE;
    }

    final class a implements u {
        final w dRg = new w();

        a() {
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // b.u
        public void b(c cVar, long j) throws IOException {
            synchronized (o.this.dQS) {
                if (o.this.dSC) {
                    throw new IllegalStateException("closed");
                }
                while (j > 0) {
                    if (o.this.dSD) {
                        throw new IOException("source is closed");
                    }
                    long size = o.this.dSB - o.this.dQS.size();
                    if (size == 0) {
                        this.dRg.bL(o.this.dQS);
                    } else {
                        long jMin = Math.min(size, j);
                        o.this.dQS.b(cVar, jMin);
                        j -= jMin;
                        o.this.dQS.notifyAll();
                    }
                }
            }
        }

        @Override // b.u, java.io.Flushable
        public void flush() throws IOException {
            synchronized (o.this.dQS) {
                if (o.this.dSC) {
                    throw new IllegalStateException("closed");
                }
                if (o.this.dSD && o.this.dQS.size() > 0) {
                    throw new IOException("source is closed");
                }
            }
        }

        @Override // b.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (o.this.dQS) {
                if (o.this.dSC) {
                    return;
                }
                if (o.this.dSD && o.this.dQS.size() > 0) {
                    throw new IOException("source is closed");
                }
                o.this.dSC = true;
                o.this.dQS.notifyAll();
            }
        }

        @Override // b.u
        public w aDS() {
            return this.dRg;
        }
    }

    final class b implements v {
        final w dRg = new w();

        b() {
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // b.v
        public long a(c cVar, long j) throws IOException {
            synchronized (o.this.dQS) {
                if (o.this.dSD) {
                    throw new IllegalStateException("closed");
                }
                while (o.this.dQS.size() == 0) {
                    if (o.this.dSC) {
                        return -1L;
                    }
                    this.dRg.bL(o.this.dQS);
                }
                long jA = o.this.dQS.a(cVar, j);
                o.this.dQS.notifyAll();
                return jA;
            }
        }

        @Override // b.v, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (o.this.dQS) {
                o.this.dSD = true;
                o.this.dQS.notifyAll();
            }
        }

        @Override // b.v
        public w aDS() {
            return this.dRg;
        }
    }
}
