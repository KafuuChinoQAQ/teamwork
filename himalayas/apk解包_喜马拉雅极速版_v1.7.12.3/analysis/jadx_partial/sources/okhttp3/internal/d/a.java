package okhttp3.internal.d;

import b.j;
import b.n;
import b.u;
import b.v;
import b.w;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.ad;
import okhttp3.internal.b.g;
import okhttp3.internal.c.h;
import okhttp3.internal.c.i;
import okhttp3.internal.c.k;
import okhttp3.s;
import okhttp3.t;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements okhttp3.internal.c.c {
    final x dLV;
    final b.e dNU;
    final b.d dNV;
    final g dOz;
    int state = 0;
    private long dOD = 262144;

    public a(x xVar, g gVar, b.e eVar, b.d dVar) {
        this.dLV = xVar;
        this.dOz = gVar;
        this.dNU = eVar;
        this.dNV = dVar;
    }

    @Override // okhttp3.internal.c.c
    public u a(aa aaVar, long j) {
        if ("chunked".equalsIgnoreCase(aaVar.ov("Transfer-Encoding"))) {
            return aEE();
        }
        if (j != -1) {
            return bY(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // okhttp3.internal.c.c
    public void cancel() {
        okhttp3.internal.b.c cVarAEs = this.dOz.aEs();
        if (cVarAEs != null) {
            cVarAEs.cancel();
        }
    }

    @Override // okhttp3.internal.c.c
    public void k(aa aaVar) throws IOException {
        b(aaVar.aDu(), i.a(aaVar, this.dOz.aEs().aCe().aBH().type()));
    }

    @Override // okhttp3.internal.c.c
    public ad i(ac acVar) throws IOException {
        this.dOz.dLY.f(this.dOz.dcx);
        String strOv = acVar.ov("Content-Type");
        if (!okhttp3.internal.c.e.n(acVar)) {
            return new h(strOv, 0L, n.c(bZ(0L)));
        }
        if ("chunked".equalsIgnoreCase(acVar.ov("Transfer-Encoding"))) {
            return new h(strOv, -1L, n.c(g(acVar.aCa().aBA())));
        }
        long j = okhttp3.internal.c.e.j(acVar);
        if (j != -1) {
            return new h(strOv, j, n.c(bZ(j)));
        }
        return new h(strOv, -1L, n.c(aEF()));
    }

    @Override // okhttp3.internal.c.c
    public void aEv() throws IOException {
        this.dNV.flush();
    }

    @Override // okhttp3.internal.c.c
    public void aEw() throws IOException {
        this.dNV.flush();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b(s sVar, String str) throws IOException {
        if (this.state != 0) {
            throw new IllegalStateException("state: " + this.state);
        }
        this.dNV.oZ(str).oZ("\r\n");
        int size = sVar.size();
        for (int i = 0; i < size; i++) {
            this.dNV.oZ(sVar.os(i)).oZ(": ").oZ(sVar.ot(i)).oZ("\r\n");
        }
        this.dNV.oZ("\r\n");
        this.state = 1;
    }

    @Override // okhttp3.internal.c.c
    public ac.a gD(boolean z) throws IOException {
        int i = this.state;
        if (i != 1 && i != 3) {
            throw new IllegalStateException("state: " + this.state);
        }
        try {
            k kVarOT = k.oT(aEC());
            ac.a aVarC = new ac.a().a(kVarOT.dHl).ov(kVarOT.code).oz(kVarOT.message).c(aED());
            if (z && kVarOT.code == 100) {
                return null;
            }
            if (kVarOT.code == 100) {
                this.state = 3;
                return aVarC;
            }
            this.state = 4;
            return aVarC;
        } catch (EOFException e2) {
            IOException iOException = new IOException("unexpected end of stream on " + this.dOz);
            iOException.initCause(e2);
            throw iOException;
        }
    }

    private String aEC() throws IOException {
        String strCh = this.dNU.ch(this.dOD);
        this.dOD -= (long) strCh.length();
        return strCh;
    }

    public s aED() throws IOException {
        s.a aVar = new s.a();
        while (true) {
            String strAEC = aEC();
            if (strAEC.length() != 0) {
                okhttp3.internal.a.dMB.a(aVar, strAEC);
            } else {
                return aVar.aCy();
            }
        }
    }

    public u aEE() {
        if (this.state != 1) {
            throw new IllegalStateException("state: " + this.state);
        }
        this.state = 2;
        return new b();
    }

    public u bY(long j) {
        if (this.state != 1) {
            throw new IllegalStateException("state: " + this.state);
        }
        this.state = 2;
        return new d(j);
    }

    public v bZ(long j) throws IOException {
        if (this.state != 4) {
            throw new IllegalStateException("state: " + this.state);
        }
        this.state = 5;
        return new e(j);
    }

    public v g(t tVar) throws IOException {
        if (this.state != 4) {
            throw new IllegalStateException("state: " + this.state);
        }
        this.state = 5;
        return new c(tVar);
    }

    public v aEF() throws IOException {
        if (this.state != 4) {
            throw new IllegalStateException("state: " + this.state);
        }
        g gVar = this.dOz;
        if (gVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.state = 5;
        gVar.aEt();
        return new f();
    }

    void a(j jVar) {
        w wVarAGd = jVar.aGd();
        jVar.a(w.dSP);
        wVarAGd.aGi();
        wVarAGd.aGh();
    }

    private final class d implements u {
        private boolean closed;
        private final j dOE;
        private long dOJ;

        d(long j) {
            this.dOE = new j(a.this.dNV.aDS());
            this.dOJ = j;
        }

        @Override // b.u
        public w aDS() {
            return this.dOE;
        }

        @Override // b.u
        public void b(b.c cVar, long j) throws IOException {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            okhttp3.internal.e.b(cVar.size(), 0L, j);
            if (j > this.dOJ) {
                throw new ProtocolException("expected " + this.dOJ + " bytes but received " + j);
            }
            a.this.dNV.b(cVar, j);
            this.dOJ -= j;
        }

        @Override // b.u, java.io.Flushable
        public void flush() throws IOException {
            if (this.closed) {
                return;
            }
            a.this.dNV.flush();
        }

        @Override // b.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            if (this.dOJ > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            a.this.a(this.dOE);
            a.this.state = 3;
        }
    }

    private final class b implements u {
        private boolean closed;
        private final j dOE;

        b() {
            this.dOE = new j(a.this.dNV.aDS());
        }

        @Override // b.u
        public w aDS() {
            return this.dOE;
        }

        @Override // b.u
        public void b(b.c cVar, long j) throws IOException {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            a.this.dNV.cn(j);
            a.this.dNV.oZ("\r\n");
            a.this.dNV.b(cVar, j);
            a.this.dNV.oZ("\r\n");
        }

        @Override // b.u, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (this.closed) {
                return;
            }
            a.this.dNV.flush();
        }

        @Override // b.u, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            a.this.dNV.oZ("0\r\n\r\n");
            a.this.a(this.dOE);
            a.this.state = 3;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.a$a, reason: collision with other inner class name */
    private abstract class AbstractC0330a implements v {
        protected boolean closed;
        protected final j dOE;
        protected long dOF;

        private AbstractC0330a() {
            this.dOE = new j(a.this.dNU.aDS());
            this.dOF = 0L;
        }

        @Override // b.v
        public w aDS() {
            return this.dOE;
        }

        @Override // b.v
        public long a(b.c cVar, long j) throws IOException {
            try {
                long jA = a.this.dNU.a(cVar, j);
                if (jA > 0) {
                    this.dOF += jA;
                }
                return jA;
            } catch (IOException e) {
                a(false, e);
                throw e;
            }
        }

        protected final void a(boolean z, IOException iOException) throws IOException {
            if (a.this.state == 6) {
                return;
            }
            if (a.this.state != 5) {
                throw new IllegalStateException("state: " + a.this.state);
            }
            a.this.a(this.dOE);
            a aVar = a.this;
            aVar.state = 6;
            if (aVar.dOz != null) {
                a.this.dOz.a(!z, a.this, this.dOF, iOException);
            }
        }
    }

    private class e extends AbstractC0330a {
        private long dOJ;

        e(long j) throws IOException {
            super();
            this.dOJ = j;
            if (this.dOJ == 0) {
                a(true, (IOException) null);
            }
        }

        @Override // okhttp3.internal.d.a.AbstractC0330a, b.v
        public long a(b.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.dOJ;
            if (j2 == 0) {
                return -1L;
            }
            long jA = super.a(cVar, Math.min(j2, j));
            if (jA == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, (IOException) protocolException);
                throw protocolException;
            }
            this.dOJ -= jA;
            if (this.dOJ == 0) {
                a(true, (IOException) null);
            }
            return jA;
        }

        @Override // b.v, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            if (this.dOJ != 0 && !okhttp3.internal.e.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, (IOException) null);
            }
            this.closed = true;
        }
    }

    private class c extends AbstractC0330a {
        private final t dGG;
        private long dOH;
        private boolean dOI;

        c(t tVar) {
            super();
            this.dOH = -1L;
            this.dOI = true;
            this.dGG = tVar;
        }

        @Override // okhttp3.internal.d.a.AbstractC0330a, b.v
        public long a(b.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            if (!this.dOI) {
                return -1L;
            }
            long j2 = this.dOH;
            if (j2 == 0 || j2 == -1) {
                aEG();
                if (!this.dOI) {
                    return -1L;
                }
            }
            long jA = super.a(cVar, Math.min(j, this.dOH));
            if (jA == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, (IOException) protocolException);
                throw protocolException;
            }
            this.dOH -= jA;
            return jA;
        }

        private void aEG() throws IOException {
            if (this.dOH != -1) {
                a.this.dNU.aFP();
            }
            try {
                this.dOH = a.this.dNU.aFN();
                String strTrim = a.this.dNU.aFP().trim();
                if (this.dOH < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.dOH + strTrim + "\"");
                }
                if (this.dOH == 0) {
                    this.dOI = false;
                    okhttp3.internal.c.e.a(a.this.dLV.aCY(), this.dGG, a.this.aED());
                    a(true, (IOException) null);
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // b.v, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            if (this.dOI && !okhttp3.internal.e.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, (IOException) null);
            }
            this.closed = true;
        }
    }

    private class f extends AbstractC0330a {
        private boolean dOK;

        f() {
            super();
        }

        @Override // okhttp3.internal.d.a.AbstractC0330a, b.v
        public long a(b.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            if (this.dOK) {
                return -1L;
            }
            long jA = super.a(cVar, j);
            if (jA != -1) {
                return jA;
            }
            this.dOK = true;
            a(true, (IOException) null);
            return -1L;
        }

        @Override // b.v, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            if (!this.dOK) {
                a(false, (IOException) null);
            }
            this.closed = true;
        }
    }
}
