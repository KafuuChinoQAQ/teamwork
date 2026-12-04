package b;

import java.io.IOException;
import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes.dex */
public final class g implements u {
    private boolean closed;
    private final d dNV;
    private final Deflater dSp;

    g(d dVar, Deflater deflater) {
        if (dVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (deflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.dNV = dVar;
        this.dSp = deflater;
    }

    @Override // b.u
    public void b(c cVar, long j) throws IOException {
        x.b(cVar.size, 0L, j);
        while (j > 0) {
            r rVar = cVar.dSl;
            int iMin = (int) Math.min(j, rVar.limit - rVar.pos);
            this.dSp.setInput(rVar.data, rVar.pos, iMin);
            gI(false);
            long j2 = iMin;
            cVar.size -= j2;
            rVar.pos += iMin;
            if (rVar.pos == rVar.limit) {
                cVar.dSl = rVar.aGu();
                s.b(rVar);
            }
            j -= j2;
        }
    }

    @IgnoreJRERequirement
    private void gI(boolean z) throws IOException {
        r rVarOT;
        int iDeflate;
        c cVarAFF = this.dNV.aFF();
        while (true) {
            rVarOT = cVarAFF.oT(1);
            if (z) {
                iDeflate = this.dSp.deflate(rVarOT.data, rVarOT.limit, 8192 - rVarOT.limit, 2);
            } else {
                iDeflate = this.dSp.deflate(rVarOT.data, rVarOT.limit, 8192 - rVarOT.limit);
            }
            if (iDeflate > 0) {
                rVarOT.limit += iDeflate;
                cVarAFF.size += (long) iDeflate;
                this.dNV.aFT();
            } else if (this.dSp.needsInput()) {
                break;
            }
        }
        if (rVarOT.pos == rVarOT.limit) {
            cVarAFF.dSl = rVarOT.aGu();
            s.b(rVarOT);
        }
    }

    @Override // b.u, java.io.Flushable
    public void flush() throws IOException {
        gI(true);
        this.dNV.flush();
    }

    void aGb() throws IOException {
        this.dSp.finish();
        gI(false);
    }

    @Override // b.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.closed) {
            return;
        }
        Throwable th = null;
        try {
            aGb();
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

    @Override // b.u
    public w aDS() {
        return this.dNV.aDS();
    }

    public String toString() {
        return "DeflaterSink(" + this.dNV + ")";
    }
}
