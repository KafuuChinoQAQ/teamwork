package okhttp3.internal.e;

import b.v;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.ad;
import okhttp3.s;
import okhttp3.u;
import okhttp3.x;
import okhttp3.y;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements okhttp3.internal.c.c {
    private static final List<String> dPx = okhttp3.internal.e.q("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    private static final List<String> dPy = okhttp3.internal.e.q("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    private final y dHl;
    final okhttp3.internal.b.g dOz;
    private final g dPA;
    private i dPB;
    private final u.a dPz;

    public f(x xVar, u.a aVar, okhttp3.internal.b.g gVar, g gVar2) {
        y yVar;
        this.dPz = aVar;
        this.dOz = gVar;
        this.dPA = gVar2;
        if (xVar.aBE().contains(y.H2_PRIOR_KNOWLEDGE)) {
            yVar = y.H2_PRIOR_KNOWLEDGE;
        } else {
            yVar = y.HTTP_2;
        }
        this.dHl = yVar;
    }

    @Override // okhttp3.internal.c.c
    public b.u a(aa aaVar, long j) {
        return this.dPB.aFb();
    }

    @Override // okhttp3.internal.c.c
    public void k(aa aaVar) throws IOException {
        if (this.dPB != null) {
            return;
        }
        this.dPB = this.dPA.l(l(aaVar), aaVar.aDv() != null);
        this.dPB.aEY().e(this.dPz.aCT(), TimeUnit.MILLISECONDS);
        this.dPB.aEZ().e(this.dPz.aCU(), TimeUnit.MILLISECONDS);
    }

    @Override // okhttp3.internal.c.c
    public void aEv() throws IOException {
        this.dPA.flush();
    }

    @Override // okhttp3.internal.c.c
    public void aEw() throws IOException {
        this.dPB.aFb().close();
    }

    @Override // okhttp3.internal.c.c
    public ac.a gD(boolean z) throws IOException {
        ac.a aVarA = a(this.dPB.aEX(), this.dHl);
        if (z && okhttp3.internal.a.dMB.a(aVarA) == 100) {
            return null;
        }
        return aVarA;
    }

    public static List<c> l(aa aaVar) {
        s sVarADu = aaVar.aDu();
        ArrayList arrayList = new ArrayList(sVarADu.size() + 4);
        arrayList.add(new c(c.dPa, aaVar.aDt()));
        arrayList.add(new c(c.dPb, okhttp3.internal.c.i.e(aaVar.aBA())));
        String strOv = aaVar.ov("Host");
        if (strOv != null) {
            arrayList.add(new c(c.dPd, strOv));
        }
        arrayList.add(new c(c.dPc, aaVar.aBA().aCB()));
        int size = sVarADu.size();
        for (int i = 0; i < size; i++) {
            b.f fVarPa = b.f.pa(sVarADu.os(i).toLowerCase(Locale.US));
            if (!dPx.contains(fVarPa.aFU())) {
                arrayList.add(new c(fVarPa, sVarADu.ot(i)));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static ac.a a(s sVar, y yVar) throws IOException {
        s.a aVar = new s.a();
        int size = sVar.size();
        okhttp3.internal.c.k kVarOT = null;
        for (int i = 0; i < size; i++) {
            String strOs = sVar.os(i);
            String strOt = sVar.ot(i);
            if (strOs.equals(":status")) {
                kVarOT = okhttp3.internal.c.k.oT("HTTP/1.1 " + strOt);
            } else if (!dPy.contains(strOs)) {
                okhttp3.internal.a.dMB.a(aVar, strOs, strOt);
            }
        }
        if (kVarOT == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        return new ac.a().a(yVar).ov(kVarOT.code).oz(kVarOT.message).c(aVar.aCy());
    }

    @Override // okhttp3.internal.c.c
    public ad i(ac acVar) throws IOException {
        this.dOz.dLY.f(this.dOz.dcx);
        return new okhttp3.internal.c.h(acVar.ov("Content-Type"), okhttp3.internal.c.e.j(acVar), b.n.c(new a(this.dPB.aFa())));
    }

    @Override // okhttp3.internal.c.c
    public void cancel() {
        i iVar = this.dPB;
        if (iVar != null) {
            iVar.c(b.CANCEL);
        }
    }

    class a extends b.i {
        long dOF;
        boolean dPC;

        a(v vVar) {
            super(vVar);
            this.dPC = false;
            this.dOF = 0L;
        }

        @Override // b.i, b.v
        public long a(b.c cVar, long j) throws IOException {
            try {
                long jA = aGc().a(cVar, j);
                if (jA > 0) {
                    this.dOF += jA;
                }
                return jA;
            } catch (IOException e) {
                h(e);
                throw e;
            }
        }

        @Override // b.i, b.v, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            h(null);
        }

        private void h(IOException iOException) {
            if (this.dPC) {
                return;
            }
            this.dPC = true;
            f.this.dOz.a(false, f.this, this.dOF, iOException);
        }
    }
}
