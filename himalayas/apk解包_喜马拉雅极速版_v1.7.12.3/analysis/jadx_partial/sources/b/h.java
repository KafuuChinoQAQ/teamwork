package b;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements u {
    private final u dSq;

    public h(u uVar) {
        if (uVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.dSq = uVar;
    }

    @Override // b.u
    public void b(c cVar, long j) throws IOException {
        this.dSq.b(cVar, j);
    }

    @Override // b.u, java.io.Flushable
    public void flush() throws IOException {
        this.dSq.flush();
    }

    @Override // b.u
    public w aDS() {
        return this.dSq.aDS();
    }

    @Override // b.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.dSq.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.dSq.toString() + ")";
    }
}
