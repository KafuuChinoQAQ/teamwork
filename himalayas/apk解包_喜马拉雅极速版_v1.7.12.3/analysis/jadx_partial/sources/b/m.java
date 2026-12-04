package b;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class m implements v {
    private boolean closed;
    private final e dNU;
    private final Inflater dSu;
    private int dSw;

    m(e eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.dNU = eVar;
        this.dSu = inflater;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // b.v
    public long a(c cVar, long j) throws IOException {
        boolean zAGo;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            zAGo = aGo();
            try {
                r rVarOT = cVar.oT(1);
                int iInflate = this.dSu.inflate(rVarOT.data, rVarOT.limit, (int) Math.min(j, 8192 - rVarOT.limit));
                if (iInflate > 0) {
                    rVarOT.limit += iInflate;
                    long j2 = iInflate;
                    cVar.size += j2;
                    return j2;
                }
                if (!this.dSu.finished() && !this.dSu.needsDictionary()) {
                }
                aGp();
                if (rVarOT.pos != rVarOT.limit) {
                    return -1L;
                }
                cVar.dSl = rVarOT.aGu();
                s.b(rVarOT);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!zAGo);
        throw new EOFException("source exhausted prematurely");
    }

    public final boolean aGo() throws IOException {
        if (!this.dSu.needsInput()) {
            return false;
        }
        aGp();
        if (this.dSu.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.dNU.aFH()) {
            return true;
        }
        r rVar = this.dNU.aFF().dSl;
        this.dSw = rVar.limit - rVar.pos;
        this.dSu.setInput(rVar.data, rVar.pos, this.dSw);
        return false;
    }

    private void aGp() throws IOException {
        int i = this.dSw;
        if (i == 0) {
            return;
        }
        int remaining = i - this.dSu.getRemaining();
        this.dSw -= remaining;
        this.dNU.ck(remaining);
    }

    @Override // b.v
    public w aDS() {
        return this.dNU.aDS();
    }

    @Override // b.v, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.dSu.end();
        this.closed = true;
        this.dNU.close();
    }
}
