package okhttp3.internal.a;

import b.n;
import b.v;
import b.w;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.ad;
import okhttp3.internal.c.h;
import okhttp3.s;
import okhttp3.u;
import okhttp3.y;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements u {
    final f dMV;

    public a(f fVar) {
        this.dMV = fVar;
    }

    @Override // okhttp3.u
    public ac a(u.a aVar) throws IOException {
        f fVar = this.dMV;
        ac acVarE = fVar != null ? fVar.e(aVar.aCa()) : null;
        c cVarADT = new c.a(System.currentTimeMillis(), aVar.aCa(), acVarE).aDT();
        aa aaVar = cVarADT.dNb;
        ac acVar = cVarADT.dMn;
        f fVar2 = this.dMV;
        if (fVar2 != null) {
            fVar2.a(cVarADT);
        }
        if (acVarE != null && acVar == null) {
            okhttp3.internal.e.b(acVarE.aDE());
        }
        if (aaVar == null && acVar == null) {
            return new ac.a().i(aVar.aCa()).a(y.HTTP_1_1).ov(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED).oz("Unsatisfiable Request (only-if-cached)").a(okhttp3.internal.e.dMF).bW(-1L).bX(System.currentTimeMillis()).aDL();
        }
        if (aaVar == null) {
            return acVar.aDF().e(h(acVar)).aDL();
        }
        try {
            ac acVarH = aVar.h(aaVar);
            if (acVarH == null && acVarE != null) {
                okhttp3.internal.e.b(acVarE.aDE());
            }
            if (acVar != null) {
                if (acVarH.aDD() == 304) {
                    ac acVarADL = acVar.aDF().c(a(acVar.aDu(), acVarH.aDu())).bW(acVarH.aDJ()).bX(acVarH.aDK()).e(h(acVar)).d(h(acVarH)).aDL();
                    acVarH.aDE().close();
                    this.dMV.aBL();
                    this.dMV.a(acVar, acVarADL);
                    return acVarADL;
                }
                okhttp3.internal.e.b(acVar.aDE());
            }
            ac acVarADL2 = acVarH.aDF().e(h(acVar)).d(h(acVarH)).aDL();
            if (this.dMV != null) {
                if (okhttp3.internal.c.e.n(acVarADL2) && c.a(acVarADL2, aaVar)) {
                    return a(this.dMV.c(acVarADL2), acVarADL2);
                }
                if (okhttp3.internal.c.f.oO(aaVar.aDt())) {
                    try {
                        this.dMV.f(aaVar);
                    } catch (IOException unused) {
                    }
                }
            }
            return acVarADL2;
        } catch (Throwable th) {
            if (acVarE != null) {
                okhttp3.internal.e.b(acVarE.aDE());
            }
            throw th;
        }
    }

    private static ac h(ac acVar) {
        return (acVar == null || acVar.aDE() == null) ? acVar : acVar.aDF().a((ad) null).aDL();
    }

    private ac a(final b bVar, ac acVar) throws IOException {
        b.u uVarABM;
        if (bVar == null || (uVarABM = bVar.aBM()) == null) {
            return acVar;
        }
        final b.e eVarJz = acVar.aDE().Jz();
        final b.d dVarB = n.b(uVarABM);
        return acVar.aDF().a(new h(acVar.ov("Content-Type"), acVar.aDE().contentLength(), n.c(new v() { // from class: okhttp3.internal.a.a.1
            boolean dMW;

            @Override // b.v
            public long a(b.c cVar, long j) throws IOException {
                try {
                    long jA = eVarJz.a(cVar, j);
                    if (jA == -1) {
                        if (!this.dMW) {
                            this.dMW = true;
                            dVarB.close();
                        }
                        return -1L;
                    }
                    cVar.a(dVarB.aFF(), cVar.size() - jA, jA);
                    dVarB.aFT();
                    return jA;
                } catch (IOException e) {
                    if (!this.dMW) {
                        this.dMW = true;
                        bVar.abort();
                    }
                    throw e;
                }
            }

            @Override // b.v
            public w aDS() {
                return eVarJz.aDS();
            }

            @Override // b.v, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (!this.dMW && !okhttp3.internal.e.a(this, 100, TimeUnit.MILLISECONDS)) {
                    this.dMW = true;
                    bVar.abort();
                }
                eVarJz.close();
            }
        }))).aDL();
    }

    private static s a(s sVar, s sVar2) {
        s.a aVar = new s.a();
        int size = sVar.size();
        for (int i = 0; i < size; i++) {
            String strOs = sVar.os(i);
            String strOt = sVar.ot(i);
            if ((!"Warning".equalsIgnoreCase(strOs) || !strOt.startsWith("1")) && (oH(strOs) || !oG(strOs) || sVar2.get(strOs) == null)) {
                okhttp3.internal.a.dMB.a(aVar, strOs, strOt);
            }
        }
        int size2 = sVar2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            String strOs2 = sVar2.os(i2);
            if (!oH(strOs2) && oG(strOs2)) {
                okhttp3.internal.a.dMB.a(aVar, strOs2, sVar2.ot(i2));
            }
        }
        return aVar.aCy();
    }

    static boolean oG(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    static boolean oH(String str) {
        return "Content-Length".equalsIgnoreCase(str) || "Content-Encoding".equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }
}
