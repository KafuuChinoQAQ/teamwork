package okhttp3.internal.b;

import b.n;
import b.v;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import okhttp3.aa;
import okhttp3.ab;
import okhttp3.ac;
import okhttp3.ae;
import okhttp3.i;
import okhttp3.j;
import okhttp3.k;
import okhttp3.p;
import okhttp3.r;
import okhttp3.t;
import okhttp3.u;
import okhttp3.x;
import okhttp3.y;

/* JADX INFO: loaded from: classes.dex */
public final class c extends okhttp3.internal.e.g.b implements i {
    private y dHl;
    private r dHn;
    private final j dLG;
    private final ae dNQ;
    private Socket dNR;
    private Socket dNS;
    private okhttp3.internal.e.g dNT;
    private b.e dNU;
    private b.d dNV;
    public boolean dNW;
    public int dNX;
    public int dNY = 1;
    public final List<Reference<g>> dNZ = new ArrayList();
    public long dOa = Long.MAX_VALUE;

    public c(j jVar, ae aeVar) {
        this.dLG = jVar;
        this.dNQ = aeVar;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0131  */
    /* JADX WARN: Code duplicated, block: B:56:0x0138  */
    /* JADX WARN: Code duplicated, block: B:58:0x013d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[LOOP:0: B:73:0x0088->B:79:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a(int i, int i2, int i3, int i4, boolean z, okhttp3.e eVar, p pVar) throws Throwable {
        if (this.dHl != null) {
            throw new IllegalStateException("already connected");
        }
        List<k> listABF = this.dNQ.aDN().aBF();
        b bVar = new b(listABF);
        if (this.dNQ.aDN().aBI() == null) {
            if (!listABF.contains(k.dKp)) {
                throw new e(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strACE = this.dNQ.aDN().aBA().aCE();
            if (!okhttp3.internal.h.f.aFx().isCleartextTrafficPermitted(strACE)) {
                throw new e(new UnknownServiceException("CLEARTEXT communication to " + strACE + " not permitted by network security policy"));
            }
        } else if (this.dNQ.aDN().aBE().contains(y.H2_PRIOR_KNOWLEDGE)) {
            throw new e(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        e eVar2 = null;
        while (true) {
            try {
                if (this.dNQ.aDP()) {
                    a(i, i2, i3, eVar, pVar);
                    if (this.dNR == null) {
                        break;
                    }
                } else {
                    try {
                        a(i, i2, eVar, pVar);
                    } catch (IOException e) {
                        e = e;
                        okhttp3.internal.e.b(this.dNS);
                        okhttp3.internal.e.b(this.dNR);
                        this.dNS = null;
                        this.dNR = null;
                        this.dNU = null;
                        this.dNV = null;
                        this.dHn = null;
                        this.dHl = null;
                        this.dNT = null;
                        pVar.a(eVar, this.dNQ.aDO(), this.dNQ.aBH(), null, e);
                        if (eVar2 == null) {
                            eVar2 = new e(e);
                        } else {
                            eVar2.f(e);
                        }
                        if (z) {
                            if (bVar.e(e)) {
                                throw eVar2;
                            }
                        } else {
                            throw eVar2;
                        }
                    }
                }
                try {
                    a(bVar, i4, eVar, pVar);
                    pVar.a(eVar, this.dNQ.aDO(), this.dNQ.aBH(), this.dHl);
                    break;
                } catch (IOException e2) {
                    e = e2;
                    okhttp3.internal.e.b(this.dNS);
                    okhttp3.internal.e.b(this.dNR);
                    this.dNS = null;
                    this.dNR = null;
                    this.dNU = null;
                    this.dNV = null;
                    this.dHn = null;
                    this.dHl = null;
                    this.dNT = null;
                    pVar.a(eVar, this.dNQ.aDO(), this.dNQ.aBH(), null, e);
                    if (eVar2 == null) {
                        eVar2 = new e(e);
                    } else {
                        eVar2.f(e);
                    }
                    if (z) {
                        if (bVar.e(e)) {
                            throw eVar2;
                        }
                    } else {
                        throw eVar2;
                    }
                }
            } catch (IOException e3) {
                e = e3;
            }
        }
        if (this.dNQ.aDP() && this.dNR == null) {
            throw new e(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        if (this.dNT != null) {
            synchronized (this.dLG) {
                this.dNY = this.dNT.aEQ();
            }
        }
    }

    private void a(int i, int i2, int i3, okhttp3.e eVar, p pVar) throws IOException {
        aa aaVarAEg = aEg();
        t tVarABA = aaVarAEg.aBA();
        for (int i4 = 0; i4 < 21; i4++) {
            a(i, i2, eVar, pVar);
            aaVarAEg = a(i2, i3, aaVarAEg, tVarABA);
            if (aaVarAEg == null) {
                return;
            }
            okhttp3.internal.e.b(this.dNR);
            this.dNR = null;
            this.dNV = null;
            this.dNU = null;
            pVar.a(eVar, this.dNQ.aDO(), this.dNQ.aBH(), null);
        }
    }

    private void a(int i, int i2, okhttp3.e eVar, p pVar) throws IOException {
        Socket socketCreateSocket;
        Proxy proxyABH = this.dNQ.aBH();
        okhttp3.a aVarADN = this.dNQ.aDN();
        if (proxyABH.type() == Proxy.Type.DIRECT || proxyABH.type() == Proxy.Type.HTTP) {
            socketCreateSocket = aVarADN.aBC().createSocket();
        } else {
            socketCreateSocket = new Socket(proxyABH);
        }
        this.dNR = socketCreateSocket;
        pVar.a(eVar, this.dNQ.aDO(), proxyABH);
        this.dNR.setSoTimeout(i2);
        try {
            okhttp3.internal.h.f.aFx().a(this.dNR, this.dNQ.aDO(), i);
            try {
                this.dNU = n.c(n.d(this.dNR));
                this.dNV = n.b(n.c(this.dNR));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.dNQ.aDO());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    private void a(b bVar, int i, okhttp3.e eVar, p pVar) throws Throwable {
        if (this.dNQ.aDN().aBI() == null) {
            if (this.dNQ.aDN().aBE().contains(y.H2_PRIOR_KNOWLEDGE)) {
                this.dNS = this.dNR;
                this.dHl = y.H2_PRIOR_KNOWLEDGE;
                oy(i);
                return;
            } else {
                this.dNS = this.dNR;
                this.dHl = y.HTTP_1_1;
                return;
            }
        }
        pVar.b(eVar);
        a(bVar);
        pVar.a(eVar, this.dHn);
        if (this.dHl == y.HTTP_2) {
            oy(i);
        }
    }

    private void oy(int i) throws IOException {
        this.dNS.setSoTimeout(0);
        this.dNT = new okhttp3.internal.e.g.a(true).a(this.dNS, this.dNQ.aDN().aBA().aCE(), this.dNU, this.dNV).a(this).oL(i).aET();
        this.dNT.start();
    }

    private void a(b bVar) throws Throwable {
        SSLSocket sSLSocket;
        y yVarOu;
        okhttp3.a aVarADN = this.dNQ.aDN();
        try {
            try {
                sSLSocket = (SSLSocket) aVarADN.aBI().createSocket(this.dNR, aVarADN.aBA().aCE(), aVarADN.aBA().aCF(), true);
                try {
                    k kVarD = bVar.d(sSLSocket);
                    if (kVarD.aCj()) {
                        okhttp3.internal.h.f.aFx().a(sSLSocket, aVarADN.aBA().aCE(), aVarADN.aBE());
                    }
                    sSLSocket.startHandshake();
                    SSLSession session = sSLSocket.getSession();
                    r rVarA = r.a(session);
                    if (!aVarADN.aBJ().verify(aVarADN.aBA().aCE(), session)) {
                        X509Certificate x509Certificate = (X509Certificate) rVarA.aCt().get(0);
                        throw new SSLPeerUnverifiedException("Hostname " + aVarADN.aBA().aCE() + " not verified:\n    certificate: " + okhttp3.g.a((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + okhttp3.internal.j.d.d(x509Certificate));
                    }
                    aVarADN.aBK().f(aVarADN.aBA().aCE(), rVarA.aCt());
                    String strF = kVarD.aCj() ? okhttp3.internal.h.f.aFx().f(sSLSocket) : null;
                    this.dNS = sSLSocket;
                    this.dNU = n.c(n.d(this.dNS));
                    this.dNV = n.b(n.c(this.dNS));
                    this.dHn = rVarA;
                    if (strF != null) {
                        yVarOu = y.ou(strF);
                    } else {
                        yVarOu = y.HTTP_1_1;
                    }
                    this.dHl = yVarOu;
                    if (sSLSocket != null) {
                        okhttp3.internal.h.f.aFx().g(sSLSocket);
                    }
                } catch (AssertionError e) {
                    e = e;
                    if (!okhttp3.internal.e.a(e)) {
                        throw e;
                    }
                    throw new IOException(e);
                } catch (Throwable th) {
                    th = th;
                    if (sSLSocket != null) {
                        okhttp3.internal.h.f.aFx().g(sSLSocket);
                    }
                    okhttp3.internal.e.b((Socket) sSLSocket);
                    throw th;
                }
            } catch (AssertionError e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            sSLSocket = null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private aa a(int i, int i2, aa aaVar, t tVar) throws IOException {
        String str = "CONNECT " + okhttp3.internal.e.a(tVar, true) + " HTTP/1.1";
        while (true) {
            okhttp3.internal.d.a aVar = new okhttp3.internal.d.a(null, null, this.dNU, this.dNV);
            this.dNU.aDS().e(i, TimeUnit.MILLISECONDS);
            this.dNV.aDS().e(i2, TimeUnit.MILLISECONDS);
            aVar.b(aaVar.aDu(), str);
            aVar.aEw();
            ac acVarADL = aVar.gD(false).i(aaVar).aDL();
            long j = okhttp3.internal.c.e.j(acVarADL);
            if (j == -1) {
                j = 0;
            }
            v vVarBZ = aVar.bZ(j);
            okhttp3.internal.e.b(vVarBZ, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            vVarBZ.close();
            int iADD = acVarADL.aDD();
            if (iADD == 200) {
                if (this.dNU.aFF().aFH() && this.dNV.aFF().aFH()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iADD == 407) {
                aa aaVarA = this.dNQ.aDN().aBD().a(this.dNQ, acVarADL);
                if (aaVarA == null) {
                    throw new IOException("Failed to authenticate with proxy");
                }
                if ("close".equalsIgnoreCase(acVarADL.ov("Connection"))) {
                    return aaVarA;
                }
                aaVar = aaVarA;
            } else {
                throw new IOException("Unexpected response code for CONNECT: " + acVarADL.aDD());
            }
        }
    }

    private aa aEg() throws IOException {
        aa aaVarADB = new aa.a().c(this.dNQ.aDN().aBA()).a("CONNECT", (ab) null).bz("Host", okhttp3.internal.e.a(this.dNQ.aDN().aBA(), true)).bz("Proxy-Connection", "Keep-Alive").bz("User-Agent", okhttp3.internal.f.aDR()).aDB();
        aa aaVarA = this.dNQ.aDN().aBD().a(this.dNQ, new ac.a().i(aaVarADB).a(y.HTTP_1_1).ov(TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5).oz("Preemptive Authenticate").a(okhttp3.internal.e.dMF).bW(-1L).bX(-1L).bC("Proxy-Authenticate", "OkHttp-Preemptive").aDL());
        return aaVarA != null ? aaVarA : aaVarADB;
    }

    public boolean a(okhttp3.a aVar, @Nullable ae aeVar) {
        if (this.dNZ.size() >= this.dNY || this.dNW || !okhttp3.internal.a.dMB.a(this.dNQ.aDN(), aVar)) {
            return false;
        }
        if (aVar.aBA().aCE().equals(aCe().aDN().aBA().aCE())) {
            return true;
        }
        if (this.dNT == null || aeVar == null || aeVar.aBH().type() != Proxy.Type.DIRECT || this.dNQ.aBH().type() != Proxy.Type.DIRECT || !this.dNQ.aDO().equals(aeVar.aDO()) || aeVar.aDN().aBJ() != okhttp3.internal.j.d.dRY || !d(aVar.aBA())) {
            return false;
        }
        try {
            aVar.aBK().f(aVar.aBA().aCE(), aCf().aCt());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean d(t tVar) {
        if (tVar.aCF() != this.dNQ.aDN().aBA().aCF()) {
            return false;
        }
        if (tVar.aCE().equals(this.dNQ.aDN().aBA().aCE())) {
            return true;
        }
        return this.dHn != null && okhttp3.internal.j.d.dRY.a(tVar.aCE(), (X509Certificate) this.dHn.aCt().get(0));
    }

    public okhttp3.internal.c.c a(x xVar, u.a aVar, g gVar) throws SocketException {
        okhttp3.internal.e.g gVar2 = this.dNT;
        if (gVar2 != null) {
            return new okhttp3.internal.e.f(xVar, aVar, gVar, gVar2);
        }
        this.dNS.setSoTimeout(aVar.aCT());
        this.dNU.aDS().e(aVar.aCT(), TimeUnit.MILLISECONDS);
        this.dNV.aDS().e(aVar.aCU(), TimeUnit.MILLISECONDS);
        return new okhttp3.internal.d.a(xVar, gVar, this.dNU, this.dNV);
    }

    @Override // okhttp3.i
    public ae aCe() {
        return this.dNQ;
    }

    public void cancel() {
        okhttp3.internal.e.b(this.dNR);
    }

    public Socket socket() {
        return this.dNS;
    }

    public boolean gC(boolean z) {
        if (this.dNS.isClosed() || this.dNS.isInputShutdown() || this.dNS.isOutputShutdown()) {
            return false;
        }
        okhttp3.internal.e.g gVar = this.dNT;
        if (gVar != null) {
            return !gVar.isShutdown();
        }
        if (z) {
            try {
                int soTimeout = this.dNS.getSoTimeout();
                try {
                    this.dNS.setSoTimeout(1);
                    if (this.dNU.aFH()) {
                        this.dNS.setSoTimeout(soTimeout);
                        return false;
                    }
                    this.dNS.setSoTimeout(soTimeout);
                    return true;
                } catch (Throwable th) {
                    this.dNS.setSoTimeout(soTimeout);
                    throw th;
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // okhttp3.internal.e.g.b
    public void a(okhttp3.internal.e.i iVar) throws IOException {
        iVar.b(okhttp3.internal.e.b.REFUSED_STREAM);
    }

    @Override // okhttp3.internal.e.g.b
    public void a(okhttp3.internal.e.g gVar) {
        synchronized (this.dLG) {
            this.dNY = gVar.aEQ();
        }
    }

    @Override // okhttp3.i
    public r aCf() {
        return this.dHn;
    }

    public boolean aEh() {
        return this.dNT != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.dNQ.aDN().aBA().aCE());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(this.dNQ.aDN().aBA().aCF());
        sb.append(", proxy=");
        sb.append(this.dNQ.aBH());
        sb.append(" hostAddress=");
        sb.append(this.dNQ.aDO());
        sb.append(" cipherSuite=");
        r rVar = this.dHn;
        sb.append(rVar != null ? rVar.aCs() : "none");
        sb.append(" protocol=");
        sb.append(this.dHl);
        sb.append('}');
        return sb.toString();
    }
}
