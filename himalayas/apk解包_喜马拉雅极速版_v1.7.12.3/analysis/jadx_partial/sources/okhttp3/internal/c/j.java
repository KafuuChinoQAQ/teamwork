package okhttp3.internal.c;

import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.aa;
import okhttp3.ab;
import okhttp3.ac;
import okhttp3.ad;
import okhttp3.ae;
import okhttp3.p;
import okhttp3.t;
import okhttp3.u;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements u {
    private final x dLV;
    private final boolean dMa;
    private Object dOl;
    private volatile boolean dOr;
    private volatile okhttp3.internal.b.g dOz;

    public j(x xVar, boolean z) {
        this.dLV = xVar;
        this.dMa = z;
    }

    public void cancel() {
        this.dOr = true;
        okhttp3.internal.b.g gVar = this.dOz;
        if (gVar != null) {
            gVar.cancel();
        }
    }

    public boolean isCanceled() {
        return this.dOr;
    }

    public void bI(Object obj) {
        this.dOl = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // okhttp3.u
    public ac a(u.a aVar) throws IOException {
        aa aaVarACa = aVar.aCa();
        g gVar = (g) aVar;
        okhttp3.e eVarAEA = gVar.aEA();
        p pVarAEB = gVar.aEB();
        okhttp3.internal.b.g gVar2 = new okhttp3.internal.b.g(this.dLV.aDc(), f(aaVarACa.aBA()), eVarAEA, pVarAEB, this.dOl);
        this.dOz = gVar2;
        ac acVar = null;
        int i = 0;
        while (!this.dOr) {
            try {
                try {
                    ac acVarA = gVar.a(aaVarACa, gVar2, null, null);
                    if (acVar != null) {
                        acVarA = acVarA.aDF().f(acVar.aDF().a((ad) null).aDL()).aDL();
                    }
                    try {
                        aa aaVarA = a(acVarA, gVar2.aCe());
                        if (aaVarA == null) {
                            gVar2.release();
                            return acVarA;
                        }
                        okhttp3.internal.e.b(acVarA.aDE());
                        int i2 = i + 1;
                        if (i2 > 20) {
                            gVar2.release();
                            throw new ProtocolException("Too many follow-up requests: " + i2);
                        }
                        if (aaVarA.aDv() instanceof l) {
                            gVar2.release();
                            throw new HttpRetryException("Cannot retry streamed HTTP body", acVarA.aDD());
                        }
                        if (!a(acVarA, aaVarA.aBA())) {
                            gVar2.release();
                            gVar2 = new okhttp3.internal.b.g(this.dLV.aDc(), f(aaVarA.aBA()), eVarAEA, pVarAEB, this.dOl);
                            this.dOz = gVar2;
                        } else if (gVar2.aEq() != null) {
                            throw new IllegalStateException("Closing the body of " + acVarA + " didn't close its backing stream. Bad interceptor?");
                        }
                        acVar = acVarA;
                        aaVarACa = aaVarA;
                        i = i2;
                    } catch (IOException e) {
                        gVar2.release();
                        throw e;
                    }
                } catch (IOException e2) {
                    if (!a(e2, gVar2, !(e2 instanceof okhttp3.internal.e.a), aaVarACa)) {
                        throw e2;
                    }
                } catch (okhttp3.internal.b.e e3) {
                    if (!a(e3.aEj(), gVar2, false, aaVarACa)) {
                        throw e3.aEi();
                    }
                }
            } catch (Throwable th) {
                gVar2.g(null);
                gVar2.release();
                throw th;
            }
        }
        gVar2.release();
        throw new IOException("Canceled");
    }

    private okhttp3.a f(t tVar) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifierABJ;
        okhttp3.g gVarABK;
        if (tVar.aBN()) {
            SSLSocketFactory sSLSocketFactoryABI = this.dLV.aBI();
            hostnameVerifierABJ = this.dLV.aBJ();
            sSLSocketFactory = sSLSocketFactoryABI;
            gVarABK = this.dLV.aBK();
        } else {
            sSLSocketFactory = null;
            hostnameVerifierABJ = null;
            gVarABK = null;
        }
        return new okhttp3.a(tVar.aCE(), tVar.aCF(), this.dLV.aBB(), this.dLV.aBC(), sSLSocketFactory, hostnameVerifierABJ, gVarABK, this.dLV.aBD(), this.dLV.aBH(), this.dLV.aBE(), this.dLV.aBF(), this.dLV.aBG());
    }

    private boolean a(IOException iOException, okhttp3.internal.b.g gVar, boolean z, aa aaVar) {
        gVar.g(iOException);
        if (this.dLV.aDf()) {
            return !(z && (aaVar.aDv() instanceof l)) && a(iOException, z) && gVar.aEu();
        }
        return false;
    }

    private boolean a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return (iOException instanceof SocketTimeoutException) && !z;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private aa a(ac acVar, ae aeVar) throws IOException {
        String strOv;
        t tVarOi;
        Proxy proxyABH;
        if (acVar == null) {
            throw new IllegalStateException();
        }
        int iADD = acVar.aDD();
        String strADt = acVar.aCa().aDt();
        switch (iADD) {
            case 300:
            case 301:
            case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY /* 302 */:
            case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER /* 303 */:
                break;
            case TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE /* 307 */:
            case TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_NULL /* 308 */:
                if (!strADt.equals("GET") && !strADt.equals("HEAD")) {
                    return null;
                }
                break;
            case 401:
                return this.dLV.aDb().a(aeVar, acVar);
            case TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5 /* 407 */:
                if (aeVar != null) {
                    proxyABH = aeVar.aBH();
                } else {
                    proxyABH = this.dLV.aBH();
                }
                if (proxyABH.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                return this.dLV.aBD().a(aeVar, acVar);
            case TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH /* 408 */:
                if (!this.dLV.aDf() || (acVar.aCa().aDv() instanceof l)) {
                    return null;
                }
                if ((acVar.aDI() == null || acVar.aDI().aDD() != 408) && a(acVar, 0) <= 0) {
                    return acVar.aCa();
                }
                return null;
            case TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_SUCCESS /* 503 */:
                if ((acVar.aDI() == null || acVar.aDI().aDD() != 503) && a(acVar, Integer.MAX_VALUE) == 0) {
                    return acVar.aCa();
                }
                return null;
            default:
                return null;
        }
        if (!this.dLV.aDe() || (strOv = acVar.ov("Location")) == null || (tVarOi = acVar.aCa().aBA().oi(strOv)) == null) {
            return null;
        }
        if (!tVarOi.aCB().equals(acVar.aCa().aBA().aCB()) && !this.dLV.aDd()) {
            return null;
        }
        aa.a aVarADx = acVar.aCa().aDx();
        if (f.oQ(strADt)) {
            boolean zOR = f.oR(strADt);
            if (f.oS(strADt)) {
                aVarADx.a("GET", (ab) null);
            } else {
                aVarADx.a(strADt, zOR ? acVar.aCa().aDv() : null);
            }
            if (!zOR) {
                aVarADx.oy("Transfer-Encoding");
                aVarADx.oy("Content-Length");
                aVarADx.oy("Content-Type");
            }
        }
        if (!a(acVar, tVarOi)) {
            aVarADx.oy("Authorization");
        }
        return aVarADx.c(tVarOi).aDB();
    }

    private int a(ac acVar, int i) {
        String strOv = acVar.ov("Retry-After");
        if (strOv == null) {
            return i;
        }
        if (strOv.matches("\\d+")) {
            return Integer.valueOf(strOv).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private boolean a(ac acVar, t tVar) {
        t tVarABA = acVar.aCa().aBA();
        return tVarABA.aCE().equals(tVar.aCE()) && tVarABA.aCF() == tVar.aCF() && tVarABA.aCB().equals(tVar.aCB());
    }
}
