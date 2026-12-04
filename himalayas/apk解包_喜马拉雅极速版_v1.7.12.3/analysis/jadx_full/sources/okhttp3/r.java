package okhttp3;

import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    private final af dKT;
    private final h dKU;
    private final List<Certificate> dKV;
    private final List<Certificate> dKW;

    private r(af afVar, h hVar, List<Certificate> list, List<Certificate> list2) {
        this.dKT = afVar;
        this.dKU = hVar;
        this.dKV = list;
        this.dKW = list2;
    }

    public static r a(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        List listEmptyList;
        List listEmptyList2;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if ("SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
        h hVarNY = h.nY(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        af afVarOB = af.oB(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            peerCertificates = null;
        }
        if (peerCertificates != null) {
            listEmptyList = okhttp3.internal.e.q(peerCertificates);
        } else {
            listEmptyList = Collections.emptyList();
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listEmptyList2 = okhttp3.internal.e.q(localCertificates);
        } else {
            listEmptyList2 = Collections.emptyList();
        }
        return new r(afVarOB, hVarNY, listEmptyList, listEmptyList2);
    }

    public static r a(af afVar, h hVar, List<Certificate> list, List<Certificate> list2) {
        if (afVar == null) {
            throw new NullPointerException("tlsVersion == null");
        }
        if (hVar == null) {
            throw new NullPointerException("cipherSuite == null");
        }
        return new r(afVar, hVar, okhttp3.internal.e.aZ(list), okhttp3.internal.e.aZ(list2));
    }

    public af aCr() {
        return this.dKT;
    }

    public h aCs() {
        return this.dKU;
    }

    public List<Certificate> aCt() {
        return this.dKV;
    }

    public List<Certificate> aCu() {
        return this.dKW;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.dKT.equals(rVar.dKT) && this.dKU.equals(rVar.dKU) && this.dKV.equals(rVar.dKV) && this.dKW.equals(rVar.dKW);
    }

    public int hashCode() {
        return ((((((527 + this.dKT.hashCode()) * 31) + this.dKU.hashCode()) * 31) + this.dKV.hashCode()) * 31) + this.dKW.hashCode();
    }
}
