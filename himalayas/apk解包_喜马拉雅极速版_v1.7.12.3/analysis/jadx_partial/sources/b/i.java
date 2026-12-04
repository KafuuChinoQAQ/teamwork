package b;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements v {
    private final v dSr;

    public i(v vVar) {
        if (vVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.dSr = vVar;
    }

    public final v aGc() {
        return this.dSr;
    }

    @Override // b.v
    public long a(c cVar, long j) throws IOException {
        return this.dSr.a(cVar, j);
    }

    @Override // b.v
    public w aDS() {
        return this.dSr.aDS();
    }

    @Override // b.v, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.dSr.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.dSr.toString() + ")";
    }
}
