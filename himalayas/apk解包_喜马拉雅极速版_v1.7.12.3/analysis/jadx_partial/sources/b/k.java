package b;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes.dex */
public final class k implements u {
    private boolean closed;
    private final CRC32 crc = new CRC32();
    private final d dNV;
    private final Deflater dSp;
    private final g dSt;

    public k(u uVar) {
        if (uVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        this.dSp = new Deflater(-1, true);
        this.dNV = n.b(uVar);
        this.dSt = new g(this.dNV, this.dSp);
        aGk();
    }

    @Override // b.u
    public void b(c cVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return;
        }
        c(cVar, j);
        this.dSt.b(cVar, j);
    }

    @Override // b.u, java.io.Flushable
    public void flush() throws IOException {
        this.dSt.flush();
    }

    @Override // b.u
    public w aDS() {
        return this.dNV.aDS();
    }

    @Override // b.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.closed) {
            return;
        }
        Throwable th = null;
        try {
            this.dSt.aGb();
            aGl();
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.dSp.end();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        try {
            this.dNV.close();
        } catch (Throwable th4) {
            if (th == null) {
                th = th4;
            }
        }
        this.closed = true;
        if (th != null) {
            x.u(th);
        }
    }

    private void aGk() {
        c cVarAFF = this.dNV.aFF();
        cVarAFF.oX(8075);
        cVarAFF.oY(8);
        cVarAFF.oY(0);
        cVarAFF.oW(0);
        cVarAFF.oY(0);
        cVarAFF.oY(0);
    }

    private void aGl() throws IOException {
        this.dNV.oV((int) this.crc.getValue());
        this.dNV.oV((int) this.dSp.getBytesRead());
    }

    private void c(c cVar, long j) {
        r rVar = cVar.dSl;
        while (j > 0) {
            int iMin = (int) Math.min(j, rVar.limit - rVar.pos);
            this.crc.update(rVar.data, rVar.pos, iMin);
            j -= (long) iMin;
            rVar = rVar.dSK;
        }
    }
}
