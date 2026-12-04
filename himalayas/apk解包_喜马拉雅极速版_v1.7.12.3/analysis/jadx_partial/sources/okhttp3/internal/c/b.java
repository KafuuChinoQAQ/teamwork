package okhttp3.internal.c;

import b.n;
import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.u;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements u {
    private final boolean dMa;

    public b(boolean z) {
        this.dMa = z;
    }

    @Override // okhttp3.u
    public ac a(u.a aVar) throws IOException {
        ac acVarADL;
        g gVar = (g) aVar;
        c cVarAEz = gVar.aEz();
        okhttp3.internal.b.g gVarAEy = gVar.aEy();
        okhttp3.internal.b.c cVar = (okhttp3.internal.b.c) gVar.aCR();
        aa aaVarACa = gVar.aCa();
        long jCurrentTimeMillis = System.currentTimeMillis();
        gVar.aEB().c(gVar.aEA());
        cVarAEz.k(aaVarACa);
        gVar.aEB().a(gVar.aEA(), aaVarACa);
        ac.a aVarGD = null;
        if (f.oQ(aaVarACa.aDt()) && aaVarACa.aDv() != null) {
            if ("100-continue".equalsIgnoreCase(aaVarACa.ov("Expect"))) {
                cVarAEz.aEv();
                gVar.aEB().e(gVar.aEA());
                aVarGD = cVarAEz.gD(true);
            }
            if (aVarGD == null) {
                gVar.aEB().d(gVar.aEA());
                a aVar2 = new a(cVarAEz.a(aaVarACa, aaVarACa.aDv().contentLength()));
                b.d dVarB = n.b(aVar2);
                aaVarACa.aDv().a(dVarB);
                dVarB.close();
                gVar.aEB().a(gVar.aEA(), aVar2.dOt);
            } else if (!cVar.aEh()) {
                gVarAEy.aEt();
            }
        }
        cVarAEz.aEw();
        if (aVarGD == null) {
            gVar.aEB().e(gVar.aEA());
            aVarGD = cVarAEz.gD(false);
        }
        ac acVarADL2 = aVarGD.i(aaVarACa).a(gVarAEy.aEs().aCf()).bW(jCurrentTimeMillis).bX(System.currentTimeMillis()).aDL();
        int iADD = acVarADL2.aDD();
        if (iADD == 100) {
            acVarADL2 = cVarAEz.gD(false).i(aaVarACa).a(gVarAEy.aEs().aCf()).bW(jCurrentTimeMillis).bX(System.currentTimeMillis()).aDL();
            iADD = acVarADL2.aDD();
        }
        gVar.aEB().b(gVar.aEA(), acVarADL2);
        if (this.dMa && iADD == 101) {
            acVarADL = acVarADL2.aDF().a(okhttp3.internal.e.dMF).aDL();
        } else {
            acVarADL = acVarADL2.aDF().a(cVarAEz.i(acVarADL2)).aDL();
        }
        if ("close".equalsIgnoreCase(acVarADL.aCa().ov("Connection")) || "close".equalsIgnoreCase(acVarADL.ov("Connection"))) {
            gVarAEy.aEt();
        }
        if ((iADD != 204 && iADD != 205) || acVarADL.aDE().contentLength() <= 0) {
            return acVarADL;
        }
        throw new ProtocolException("HTTP " + iADD + " had non-zero Content-Length: " + acVarADL.aDE().contentLength());
    }

    static final class a extends b.h {
        long dOt;

        a(b.u uVar) {
            super(uVar);
        }

        @Override // b.h, b.u
        public void b(b.c cVar, long j) throws IOException {
            super.b(cVar, j);
            this.dOt += j;
        }
    }
}
