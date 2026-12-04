package okhttp3;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Closeable, Flushable {
    private int Ln;
    private int bug;
    final okhttp3.internal.a.d dGQ;
    int dGR;
    int dGS;
    private int dGT;
    final okhttp3.internal.a.f internalCache;

    public c(File file, long j) {
        this(file, j, okhttp3.internal.g.a.dRo);
    }

    c(File file, long j, okhttp3.internal.g.a aVar) {
        this.internalCache = new okhttp3.internal.a.f() { // from class: okhttp3.c.1
            @Override // okhttp3.internal.a.f
            public ac e(aa aaVar) throws IOException {
                return c.this.e(aaVar);
            }

            @Override // okhttp3.internal.a.f
            public okhttp3.internal.a.b c(ac acVar) throws IOException {
                return c.this.c(acVar);
            }

            @Override // okhttp3.internal.a.f
            public void f(aa aaVar) throws IOException {
                c.this.f(aaVar);
            }

            @Override // okhttp3.internal.a.f
            public void a(ac acVar, ac acVar2) {
                c.this.a(acVar, acVar2);
            }

            @Override // okhttp3.internal.a.f
            public void aBL() {
                c.this.aBL();
            }

            @Override // okhttp3.internal.a.f
            public void a(okhttp3.internal.a.c cVar) {
                c.this.a(cVar);
            }
        };
        this.dGQ = okhttp3.internal.a.d.a(aVar, file, 201105, 2, j);
    }

    public static String a(t tVar) {
        return b.f.pa(tVar.toString()).aFW().aFZ();
    }

    @Nullable
    ac e(aa aaVar) {
        try {
            okhttp3.internal.a.d.c cVarOJ = this.dGQ.oJ(a(aaVar.aBA()));
            if (cVarOJ == null) {
                return null;
            }
            try {
                C0329c c0329c = new C0329c(cVarOJ.ox(0));
                ac acVarA = c0329c.a(cVarOJ);
                if (c0329c.a(aaVar, acVarA)) {
                    return acVarA;
                }
                okhttp3.internal.e.b(acVarA.aDE());
                return null;
            } catch (IOException unused) {
                okhttp3.internal.e.b(cVarOJ);
                return null;
            }
        } catch (IOException unused2) {
            return null;
        }
    }

    @Nullable
    okhttp3.internal.a.b c(ac acVar) {
        okhttp3.internal.a.d.a aVarOK;
        String strADt = acVar.aCa().aDt();
        if (okhttp3.internal.c.f.oO(acVar.aCa().aDt())) {
            try {
                f(acVar.aCa());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!strADt.equals("GET") || okhttp3.internal.c.e.k(acVar)) {
            return null;
        }
        C0329c c0329c = new C0329c(acVar);
        try {
            aVarOK = this.dGQ.oK(a(acVar.aCa().aBA()));
            if (aVarOK == null) {
                return null;
            }
            try {
                c0329c.b(aVarOK);
                return new a(aVarOK);
            } catch (IOException unused2) {
                a(aVarOK);
                return null;
            }
        } catch (IOException unused3) {
            aVarOK = null;
        }
    }

    void f(aa aaVar) throws IOException {
        this.dGQ.oL(a(aaVar.aBA()));
    }

    void a(ac acVar, ac acVar2) {
        okhttp3.internal.a.d.a aVarAEf;
        C0329c c0329c = new C0329c(acVar2);
        try {
            aVarAEf = ((b) acVar.aDE()).dHc.aEf();
            if (aVarAEf != null) {
                try {
                    c0329c.b(aVarAEf);
                    aVarAEf.commit();
                } catch (IOException unused) {
                    a(aVarAEf);
                }
            }
        } catch (IOException unused2) {
            aVarAEf = null;
        }
    }

    private void a(@Nullable okhttp3.internal.a.d.a aVar) {
        if (aVar != null) {
            try {
                aVar.abort();
            } catch (IOException unused) {
            }
        }
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.dGQ.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.dGQ.close();
    }

    synchronized void a(okhttp3.internal.a.c cVar) {
        this.bug++;
        if (cVar.dNb != null) {
            this.dGT++;
        } else if (cVar.dMn != null) {
            this.Ln++;
        }
    }

    synchronized void aBL() {
        this.Ln++;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private final class a implements okhttp3.internal.a.b {
        private final okhttp3.internal.a.d.a dGV;
        private b.u dGW;
        private b.u dGX;
        boolean dGY;

        a(final okhttp3.internal.a.d.a aVar) {
            this.dGV = aVar;
            this.dGW = aVar.ow(1);
            this.dGX = new b.h(this.dGW) { // from class: okhttp3.c.a.1
                @Override // b.h, b.u, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    synchronized (c.this) {
                        if (a.this.dGY) {
                            return;
                        }
                        a.this.dGY = true;
                        c.this.dGR++;
                        super.close();
                        aVar.commit();
                    }
                }
            };
        }

        @Override // okhttp3.internal.a.b
        public void abort() {
            synchronized (c.this) {
                if (this.dGY) {
                    return;
                }
                this.dGY = true;
                c.this.dGS++;
                okhttp3.internal.e.b(this.dGW);
                try {
                    this.dGV.abort();
                } catch (IOException unused) {
                }
            }
        }

        @Override // okhttp3.internal.a.b
        public b.u aBM() {
            return this.dGX;
        }
    }

    /* JADX INFO: renamed from: okhttp3.c$c, reason: collision with other inner class name */
    private static final class C0329c {
        private static final String dHh = okhttp3.internal.h.f.aFx().getPrefix() + "-Sent-Millis";
        private static final String dHi = okhttp3.internal.h.f.aFx().getPrefix() + "-Received-Millis";
        private final int code;
        private final s dHj;
        private final String dHk;
        private final y dHl;
        private final s dHm;

        @Nullable
        private final r dHn;
        private final long dHo;
        private final long dHp;
        private final String message;
        private final String url;

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        C0329c(b.v vVar) throws IOException {
            af afVarOB;
            try {
                b.e eVarC = b.n.c(vVar);
                this.url = eVarC.aFP();
                this.dHk = eVarC.aFP();
                s.a aVar = new s.a();
                int iA = c.a(eVarC);
                for (int i = 0; i < iA; i++) {
                    aVar.oe(eVarC.aFP());
                }
                this.dHj = aVar.aCy();
                okhttp3.internal.c.k kVarOT = okhttp3.internal.c.k.oT(eVarC.aFP());
                this.dHl = kVarOT.dHl;
                this.code = kVarOT.code;
                this.message = kVarOT.message;
                s.a aVar2 = new s.a();
                int iA2 = c.a(eVarC);
                for (int i2 = 0; i2 < iA2; i2++) {
                    aVar2.oe(eVarC.aFP());
                }
                String str = aVar2.get(dHh);
                String str2 = aVar2.get(dHi);
                aVar2.of(dHh);
                aVar2.of(dHi);
                this.dHo = str != null ? Long.parseLong(str) : 0L;
                this.dHp = str2 != null ? Long.parseLong(str2) : 0L;
                this.dHm = aVar2.aCy();
                if (aBN()) {
                    String strAFP = eVarC.aFP();
                    if (strAFP.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strAFP + "\"");
                    }
                    h hVarNY = h.nY(eVarC.aFP());
                    List<Certificate> listB = b(eVarC);
                    List<Certificate> listB2 = b(eVarC);
                    if (!eVarC.aFH()) {
                        afVarOB = af.oB(eVarC.aFP());
                    } else {
                        afVarOB = af.SSL_3_0;
                    }
                    this.dHn = r.a(afVarOB, hVarNY, listB, listB2);
                } else {
                    this.dHn = null;
                }
                vVar.close();
            } catch (Throwable th) {
                vVar.close();
                throw th;
            }
        }

        C0329c(ac acVar) {
            this.url = acVar.aCa().aBA().toString();
            this.dHj = okhttp3.internal.c.e.m(acVar);
            this.dHk = acVar.aCa().aDt();
            this.dHl = acVar.aDC();
            this.code = acVar.aDD();
            this.message = acVar.message();
            this.dHm = acVar.aDu();
            this.dHn = acVar.aCf();
            this.dHo = acVar.aDJ();
            this.dHp = acVar.aDK();
        }

        public void b(okhttp3.internal.a.d.a aVar) throws IOException {
            b.d dVarB = b.n.b(aVar.ow(0));
            dVarB.oZ(this.url).oY(10);
            dVarB.oZ(this.dHk).oY(10);
            dVarB.co(this.dHj.size()).oY(10);
            int size = this.dHj.size();
            for (int i = 0; i < size; i++) {
                dVarB.oZ(this.dHj.os(i)).oZ(": ").oZ(this.dHj.ot(i)).oY(10);
            }
            dVarB.oZ(new okhttp3.internal.c.k(this.dHl, this.code, this.message).toString()).oY(10);
            dVarB.co(this.dHm.size() + 2).oY(10);
            int size2 = this.dHm.size();
            for (int i2 = 0; i2 < size2; i2++) {
                dVarB.oZ(this.dHm.os(i2)).oZ(": ").oZ(this.dHm.ot(i2)).oY(10);
            }
            dVarB.oZ(dHh).oZ(": ").co(this.dHo).oY(10);
            dVarB.oZ(dHi).oZ(": ").co(this.dHp).oY(10);
            if (aBN()) {
                dVarB.oY(10);
                dVarB.oZ(this.dHn.aCs().aCd()).oY(10);
                a(dVarB, this.dHn.aCt());
                a(dVarB, this.dHn.aCu());
                dVarB.oZ(this.dHn.aCr().aCd()).oY(10);
            }
            dVarB.close();
        }

        private boolean aBN() {
            return this.url.startsWith("https://");
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        private List<Certificate> b(b.e eVar) throws IOException {
            int iA = c.a(eVar);
            if (iA == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iA);
                for (int i = 0; i < iA; i++) {
                    String strAFP = eVar.aFP();
                    b.c cVar = new b.c();
                    cVar.e(b.f.pc(strAFP));
                    arrayList.add(certificateFactory.generateCertificate(cVar.aFI()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        private void a(b.d dVar, List<Certificate> list) throws IOException {
            try {
                dVar.co(list.size()).oY(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    dVar.oZ(b.f.F(list.get(i).getEncoded()).aFV()).oY(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        public boolean a(aa aaVar, ac acVar) {
            return this.url.equals(aaVar.aBA().toString()) && this.dHk.equals(aaVar.aDt()) && okhttp3.internal.c.e.a(acVar, this.dHj, aaVar);
        }

        public ac a(okhttp3.internal.a.d.c cVar) {
            String str = this.dHm.get("Content-Type");
            String str2 = this.dHm.get("Content-Length");
            return new ac.a().i(new aa.a().ox(this.url).a(this.dHk, (ab) null).b(this.dHj).aDB()).a(this.dHl).ov(this.code).oz(this.message).c(this.dHm).a(new b(cVar, str, str2)).a(this.dHn).bW(this.dHo).bX(this.dHp).aDL();
        }
    }

    static int a(b.e eVar) throws IOException {
        try {
            long jAFM = eVar.aFM();
            String strAFP = eVar.aFP();
            if (jAFM >= 0 && jAFM <= 2147483647L && strAFP.isEmpty()) {
                return (int) jAFM;
            }
            throw new IOException("expected an int but was \"" + jAFM + strAFP + "\"");
        } catch (NumberFormatException e) {
            throw new IOException(e.getMessage());
        }
    }

    private static class b extends ad {

        @Nullable
        private final String contentType;
        final okhttp3.internal.a.d.c dHc;
        private final b.e dHd;

        @Nullable
        private final String dHe;

        b(final okhttp3.internal.a.d.c cVar, String str, String str2) {
            this.dHc = cVar;
            this.contentType = str;
            this.dHe = str2;
            this.dHd = b.n.c(new b.i(cVar.ox(1)) { // from class: okhttp3.c.b.1
                @Override // b.i, b.v, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    cVar.close();
                    super.close();
                }
            });
        }

        @Override // okhttp3.ad
        public v Jy() {
            String str = this.contentType;
            if (str != null) {
                return v.ot(str);
            }
            return null;
        }

        @Override // okhttp3.ad
        public long contentLength() {
            try {
                if (this.dHe != null) {
                    return Long.parseLong(this.dHe);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // okhttp3.ad
        public b.e Jz() {
            return this.dHd;
        }
    }
}
