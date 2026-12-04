package okhttp3;

import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    private static final h[] dKk = {h.dJW, h.dJX, h.dJY, h.dJZ, h.dKa, h.dJI, h.dJM, h.dJJ, h.dJN, h.dJT, h.dJS};
    private static final h[] dKl = {h.dJW, h.dJX, h.dJY, h.dJZ, h.dKa, h.dJI, h.dJM, h.dJJ, h.dJN, h.dJT, h.dJS, h.dJt, h.dJu, h.dIR, h.dIS, h.dIp, h.dIt, h.dHT};
    public static final k dKm = new a(true).a(dKk).a(af.TLS_1_3, af.TLS_1_2).gz(true).aCk();
    public static final k dKn = new a(true).a(dKl).a(af.TLS_1_3, af.TLS_1_2, af.TLS_1_1, af.TLS_1_0).gz(true).aCk();
    public static final k dKo = new a(true).a(dKl).a(af.TLS_1_0).gz(true).aCk();
    public static final k dKp = new a(false).aCk();
    final boolean dKq;
    final boolean dKr;

    @Nullable
    final String[] dKs;

    @Nullable
    final String[] dKt;

    k(a aVar) {
        this.dKq = aVar.dKq;
        this.dKs = aVar.dKs;
        this.dKt = aVar.dKt;
        this.dKr = aVar.dKr;
    }

    public boolean aCg() {
        return this.dKq;
    }

    @Nullable
    public List<h> aCh() {
        String[] strArr = this.dKs;
        if (strArr != null) {
            return h.k(strArr);
        }
        return null;
    }

    @Nullable
    public List<af> aCi() {
        String[] strArr = this.dKt;
        if (strArr != null) {
            return af.k(strArr);
        }
        return null;
    }

    public boolean aCj() {
        return this.dKr;
    }

    void a(SSLSocket sSLSocket, boolean z) {
        k kVarB = b(sSLSocket, z);
        String[] strArr = kVarB.dKt;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = kVarB.dKs;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    private k b(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        if (this.dKs != null) {
            enabledCipherSuites = okhttp3.internal.e.a(h.dHK, sSLSocket.getEnabledCipherSuites(), this.dKs);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.dKt != null) {
            enabledProtocols = okhttp3.internal.e.a(okhttp3.internal.e.aRm, sSLSocket.getEnabledProtocols(), this.dKt);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int iA = okhttp3.internal.e.a(h.dHK, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && iA != -1) {
            enabledCipherSuites = okhttp3.internal.e.c(enabledCipherSuites, supportedCipherSuites[iA]);
        }
        return new a(this).l(enabledCipherSuites).m(enabledProtocols).aCk();
    }

    public boolean c(SSLSocket sSLSocket) {
        if (!this.dKq) {
            return false;
        }
        if (this.dKt == null || okhttp3.internal.e.b(okhttp3.internal.e.aRm, this.dKt, sSLSocket.getEnabledProtocols())) {
            return this.dKs == null || okhttp3.internal.e.b(h.dHK, this.dKs, sSLSocket.getEnabledCipherSuites());
        }
        return false;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        k kVar = (k) obj;
        boolean z = this.dKq;
        if (z != kVar.dKq) {
            return false;
        }
        return !z || (Arrays.equals(this.dKs, kVar.dKs) && Arrays.equals(this.dKt, kVar.dKt) && this.dKr == kVar.dKr);
    }

    public int hashCode() {
        if (this.dKq) {
            return ((((527 + Arrays.hashCode(this.dKs)) * 31) + Arrays.hashCode(this.dKt)) * 31) + (!this.dKr ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.dKq) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + (this.dKs != null ? aCh().toString() : "[all enabled]") + ", tlsVersions=" + (this.dKt != null ? aCi().toString() : "[all enabled]") + ", supportsTlsExtensions=" + this.dKr + ")";
    }

    public static final class a {
        boolean dKq;
        boolean dKr;

        @Nullable
        String[] dKs;

        @Nullable
        String[] dKt;

        a(boolean z) {
            this.dKq = z;
        }

        public a(k kVar) {
            this.dKq = kVar.dKq;
            this.dKs = kVar.dKs;
            this.dKt = kVar.dKt;
            this.dKr = kVar.dKr;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        public a a(h... hVarArr) {
            if (!this.dKq) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[hVarArr.length];
            for (int i = 0; i < hVarArr.length; i++) {
                strArr[i] = hVarArr[i].dKb;
            }
            return l(strArr);
        }

        public a l(String... strArr) {
            if (!this.dKq) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.dKs = (String[]) strArr.clone();
            return this;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        public a a(af... afVarArr) {
            if (!this.dKq) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[afVarArr.length];
            for (int i = 0; i < afVarArr.length; i++) {
                strArr[i] = afVarArr[i].dKb;
            }
            return m(strArr);
        }

        public a m(String... strArr) {
            if (!this.dKq) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.dKt = (String[]) strArr.clone();
            return this;
        }

        public a gz(boolean z) {
            if (!this.dKq) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.dKr = z;
            return this;
        }

        public k aCk() {
            return new k(this);
        }
    }
}
