package okhttp3;

import com.vivo.push.util.VivoPushException;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public class x implements Cloneable, e.a {

    @Nullable
    final c baA;
    final List<u> boX;
    final o dGH;
    final SocketFactory dGI;
    final b dGJ;
    final List<y> dGK;
    final List<k> dGL;

    @Nullable
    final Proxy dGM;
    final SSLSocketFactory dGN;
    final g dGO;
    final okhttp3.internal.j.c dHE;
    final n dLB;
    final List<u> dLC;
    final p.a dLD;
    final m dLE;
    final b dLF;
    final j dLG;
    final boolean dLH;
    final boolean dLI;
    final boolean dLJ;
    final int dLK;
    final int dLL;
    final int dLM;
    final int dLN;
    final HostnameVerifier hostnameVerifier;

    @Nullable
    final okhttp3.internal.a.f internalCache;
    final ProxySelector proxySelector;
    final int readTimeout;
    static final List<y> dLz = okhttp3.internal.e.q(y.HTTP_2, y.HTTP_1_1);
    static final List<k> dLA = okhttp3.internal.e.q(k.dKn, k.dKp);

    static {
        okhttp3.internal.a.dMB = new okhttp3.internal.a() { // from class: okhttp3.x.1
            @Override // okhttp3.internal.a
            public void a(s.a aVar, String str) {
                aVar.oe(str);
            }

            @Override // okhttp3.internal.a
            public void a(s.a aVar, String str, String str2) {
                aVar.bv(str, str2);
            }

            @Override // okhttp3.internal.a
            public boolean a(j jVar, okhttp3.internal.b.c cVar) {
                return jVar.b(cVar);
            }

            @Override // okhttp3.internal.a
            public okhttp3.internal.b.c a(j jVar, okhttp3.a aVar, okhttp3.internal.b.g gVar, ae aeVar) {
                return jVar.a(aVar, gVar, aeVar);
            }

            @Override // okhttp3.internal.a
            public boolean a(okhttp3.a aVar, okhttp3.a aVar2) {
                return aVar.a(aVar2);
            }

            @Override // okhttp3.internal.a
            public Socket a(j jVar, okhttp3.a aVar, okhttp3.internal.b.g gVar) {
                return jVar.a(aVar, gVar);
            }

            @Override // okhttp3.internal.a
            public void b(j jVar, okhttp3.internal.b.c cVar) {
                jVar.a(cVar);
            }

            @Override // okhttp3.internal.a
            public okhttp3.internal.b.d a(j jVar) {
                return jVar.dKh;
            }

            @Override // okhttp3.internal.a
            public int a(ac.a aVar) {
                return aVar.code;
            }

            @Override // okhttp3.internal.a
            public void a(k kVar, SSLSocket sSLSocket, boolean z) {
                kVar.a(sSLSocket, z);
            }

            @Override // okhttp3.internal.a
            public boolean a(IllegalArgumentException illegalArgumentException) {
                return illegalArgumentException.getMessage().startsWith("Invalid URL host");
            }

            @Override // okhttp3.internal.a
            @Nullable
            public IOException c(e eVar, @Nullable IOException iOException) {
                return ((z) eVar).c(iOException);
            }
        };
    }

    public x() {
        this(new a());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    x(a aVar) {
        this.dLB = aVar.dLB;
        this.dGM = aVar.dGM;
        this.dGK = aVar.dGK;
        this.dGL = aVar.dGL;
        this.boX = okhttp3.internal.e.aZ(aVar.boX);
        this.dLC = okhttp3.internal.e.aZ(aVar.dLC);
        this.dLD = aVar.dLD;
        this.proxySelector = aVar.proxySelector;
        this.dLE = aVar.dLE;
        this.baA = aVar.baA;
        this.internalCache = aVar.internalCache;
        this.dGI = aVar.dGI;
        Iterator<k> it = this.dGL.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z = z || it.next().aCg();
        }
        if (aVar.dGN != null || !z) {
            this.dGN = aVar.dGN;
            this.dHE = aVar.dHE;
        } else {
            X509TrustManager x509TrustManagerADQ = okhttp3.internal.e.aDQ();
            this.dGN = a(x509TrustManagerADQ);
            this.dHE = okhttp3.internal.j.c.d(x509TrustManagerADQ);
        }
        if (this.dGN != null) {
            okhttp3.internal.h.f.aFx().a(this.dGN);
        }
        this.hostnameVerifier = aVar.hostnameVerifier;
        this.dGO = aVar.dGO.a(this.dHE);
        this.dGJ = aVar.dGJ;
        this.dLF = aVar.dLF;
        this.dLG = aVar.dLG;
        this.dGH = aVar.dGH;
        this.dLH = aVar.dLH;
        this.dLI = aVar.dLI;
        this.dLJ = aVar.dLJ;
        this.dLK = aVar.dLK;
        this.dLL = aVar.dLL;
        this.readTimeout = aVar.readTimeout;
        this.dLM = aVar.dLM;
        this.dLN = aVar.dLN;
        if (this.boX.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.boX);
        }
        if (this.dLC.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.dLC);
        }
    }

    private static SSLSocketFactory a(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextAFt = okhttp3.internal.h.f.aFx().aFt();
            sSLContextAFt.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContextAFt.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw okhttp3.internal.e.c("No System TLS", e);
        }
    }

    public int aCW() {
        return this.dLK;
    }

    public int aCS() {
        return this.dLL;
    }

    public int aCT() {
        return this.readTimeout;
    }

    public int aCU() {
        return this.dLM;
    }

    public int aCX() {
        return this.dLN;
    }

    @Nullable
    public Proxy aBH() {
        return this.dGM;
    }

    public ProxySelector aBG() {
        return this.proxySelector;
    }

    public m aCY() {
        return this.dLE;
    }

    @Nullable
    public c aCZ() {
        return this.baA;
    }

    okhttp3.internal.a.f aDa() {
        c cVar = this.baA;
        return cVar != null ? cVar.internalCache : this.internalCache;
    }

    public o aBB() {
        return this.dGH;
    }

    public SocketFactory aBC() {
        return this.dGI;
    }

    public SSLSocketFactory aBI() {
        return this.dGN;
    }

    public HostnameVerifier aBJ() {
        return this.hostnameVerifier;
    }

    public g aBK() {
        return this.dGO;
    }

    public b aDb() {
        return this.dLF;
    }

    public b aBD() {
        return this.dGJ;
    }

    public j aDc() {
        return this.dLG;
    }

    public boolean aDd() {
        return this.dLH;
    }

    public boolean aDe() {
        return this.dLI;
    }

    public boolean aDf() {
        return this.dLJ;
    }

    public n aDg() {
        return this.dLB;
    }

    public List<y> aBE() {
        return this.dGK;
    }

    public List<k> aBF() {
        return this.dGL;
    }

    public List<u> aDh() {
        return this.boX;
    }

    public List<u> aDi() {
        return this.dLC;
    }

    public p.a aDj() {
        return this.dLD;
    }

    @Override // okhttp3.e.a
    public e g(aa aaVar) {
        return z.a(this, aaVar, false);
    }

    public a aDk() {
        return new a(this);
    }

    public static final class a {

        @Nullable
        c baA;
        final List<u> boX;
        o dGH;
        SocketFactory dGI;
        b dGJ;
        List<y> dGK;
        List<k> dGL;

        @Nullable
        Proxy dGM;

        @Nullable
        SSLSocketFactory dGN;
        g dGO;

        @Nullable
        okhttp3.internal.j.c dHE;
        n dLB;
        final List<u> dLC;
        p.a dLD;
        m dLE;
        b dLF;
        j dLG;
        boolean dLH;
        boolean dLI;
        boolean dLJ;
        int dLK;
        int dLL;
        int dLM;
        int dLN;
        HostnameVerifier hostnameVerifier;

        @Nullable
        okhttp3.internal.a.f internalCache;
        ProxySelector proxySelector;
        int readTimeout;

        public a() {
            this.boX = new ArrayList();
            this.dLC = new ArrayList();
            this.dLB = new n();
            this.dGK = x.dLz;
            this.dGL = x.dLA;
            this.dLD = p.a(p.dKL);
            this.proxySelector = ProxySelector.getDefault();
            if (this.proxySelector == null) {
                this.proxySelector = new okhttp3.internal.i.a();
            }
            this.dLE = m.dKD;
            this.dGI = SocketFactory.getDefault();
            this.hostnameVerifier = okhttp3.internal.j.d.dRY;
            this.dGO = g.dHC;
            this.dGJ = b.dGP;
            this.dLF = b.dGP;
            this.dLG = new j();
            this.dGH = o.dKK;
            this.dLH = true;
            this.dLI = true;
            this.dLJ = true;
            this.dLK = 0;
            this.dLL = VivoPushException.REASON_CODE_ACCESS;
            this.readTimeout = VivoPushException.REASON_CODE_ACCESS;
            this.dLM = VivoPushException.REASON_CODE_ACCESS;
            this.dLN = 0;
        }

        a(x xVar) {
            this.boX = new ArrayList();
            this.dLC = new ArrayList();
            this.dLB = xVar.dLB;
            this.dGM = xVar.dGM;
            this.dGK = xVar.dGK;
            this.dGL = xVar.dGL;
            this.boX.addAll(xVar.boX);
            this.dLC.addAll(xVar.dLC);
            this.dLD = xVar.dLD;
            this.proxySelector = xVar.proxySelector;
            this.dLE = xVar.dLE;
            this.internalCache = xVar.internalCache;
            this.baA = xVar.baA;
            this.dGI = xVar.dGI;
            this.dGN = xVar.dGN;
            this.dHE = xVar.dHE;
            this.hostnameVerifier = xVar.hostnameVerifier;
            this.dGO = xVar.dGO;
            this.dGJ = xVar.dGJ;
            this.dLF = xVar.dLF;
            this.dLG = xVar.dLG;
            this.dGH = xVar.dGH;
            this.dLH = xVar.dLH;
            this.dLI = xVar.dLI;
            this.dLJ = xVar.dLJ;
            this.dLK = xVar.dLK;
            this.dLL = xVar.dLL;
            this.readTimeout = xVar.readTimeout;
            this.dLM = xVar.dLM;
            this.dLN = xVar.dLN;
        }

        public a b(long j, TimeUnit timeUnit) {
            this.dLL = okhttp3.internal.e.a("timeout", j, timeUnit);
            return this;
        }

        public a c(long j, TimeUnit timeUnit) {
            this.readTimeout = okhttp3.internal.e.a("timeout", j, timeUnit);
            return this;
        }

        public a d(long j, TimeUnit timeUnit) {
            this.dLM = okhttp3.internal.e.a("timeout", j, timeUnit);
            return this;
        }

        public a a(@Nullable Proxy proxy) {
            this.dGM = proxy;
            return this;
        }

        public a a(@Nullable c cVar) {
            this.baA = cVar;
            this.internalCache = null;
            return this;
        }

        public a a(o oVar) {
            if (oVar == null) {
                throw new NullPointerException("dns == null");
            }
            this.dGH = oVar;
            return this;
        }

        public a a(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier == null) {
                throw new NullPointerException("hostnameVerifier == null");
            }
            this.hostnameVerifier = hostnameVerifier;
            return this;
        }

        public a a(b bVar) {
            if (bVar == null) {
                throw new NullPointerException("authenticator == null");
            }
            this.dLF = bVar;
            return this;
        }

        public a b(b bVar) {
            if (bVar == null) {
                throw new NullPointerException("proxyAuthenticator == null");
            }
            this.dGJ = bVar;
            return this;
        }

        public a b(j jVar) {
            if (jVar == null) {
                throw new NullPointerException("connectionPool == null");
            }
            this.dLG = jVar;
            return this;
        }

        public a gA(boolean z) {
            this.dLI = z;
            return this;
        }

        public a gB(boolean z) {
            this.dLJ = z;
            return this;
        }

        public a a(n nVar) {
            if (nVar == null) {
                throw new IllegalArgumentException("dispatcher == null");
            }
            this.dLB = nVar;
            return this;
        }

        public a aY(List<y> list) {
            ArrayList arrayList = new ArrayList(list);
            if (!arrayList.contains(y.H2_PRIOR_KNOWLEDGE) && !arrayList.contains(y.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            }
            if (arrayList.contains(y.H2_PRIOR_KNOWLEDGE) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            }
            if (arrayList.contains(y.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
            }
            if (arrayList.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            arrayList.remove(y.SPDY_3);
            this.dGK = Collections.unmodifiableList(arrayList);
            return this;
        }

        public List<u> aDh() {
            return this.boX;
        }

        public a c(u uVar) {
            if (uVar == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.boX.add(uVar);
            return this;
        }

        public List<u> aDi() {
            return this.dLC;
        }

        public a d(u uVar) {
            if (uVar == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.dLC.add(uVar);
            return this;
        }

        public x aDl() {
            return new x(this);
        }
    }
}
