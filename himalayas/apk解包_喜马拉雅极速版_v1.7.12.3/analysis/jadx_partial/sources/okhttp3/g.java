package okhttp3;

import com.xiaomi.mipush.sdk.Constants;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final g dHC = new a().aCc();
    private final Set<b> dHD;

    @Nullable
    private final okhttp3.internal.j.c dHE;

    g(Set<b> set, @Nullable okhttp3.internal.j.c cVar) {
        this.dHD = set;
        this.dHE = cVar;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (okhttp3.internal.e.e(this.dHE, gVar.dHE) && this.dHD.equals(gVar.dHD)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        okhttp3.internal.j.c cVar = this.dHE;
        return ((cVar != null ? cVar.hashCode() : 0) * 31) + this.dHD.hashCode();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void f(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<b> listNX = nX(str);
        if (listNX.isEmpty()) {
            return;
        }
        okhttp3.internal.j.c cVar = this.dHE;
        if (cVar != null) {
            list = cVar.e(list, str);
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i);
            int size2 = listNX.size();
            b.f fVarB = null;
            b.f fVarA = null;
            for (int i2 = 0; i2 < size2; i2++) {
                b bVar = listNX.get(i2);
                if (bVar.dHI.equals("sha256/")) {
                    if (fVarB == null) {
                        fVarB = b(x509Certificate);
                    }
                    if (bVar.dHJ.equals(fVarB)) {
                        return;
                    }
                } else if (bVar.dHI.equals("sha1/")) {
                    if (fVarA == null) {
                        fVarA = a(x509Certificate);
                    }
                    if (bVar.dHJ.equals(fVarA)) {
                        return;
                    }
                } else {
                    throw new AssertionError("unsupported hashAlgorithm: " + bVar.dHI);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            X509Certificate x509Certificate2 = (X509Certificate) list.get(i3);
            sb.append("\n    ");
            sb.append(a((Certificate) x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        int size4 = listNX.size();
        for (int i4 = 0; i4 < size4; i4++) {
            b bVar2 = listNX.get(i4);
            sb.append("\n    ");
            sb.append(bVar2);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    List<b> nX(String str) {
        List<b> listEmptyList = Collections.emptyList();
        for (b bVar : this.dHD) {
            if (bVar.matches(str)) {
                if (listEmptyList.isEmpty()) {
                    listEmptyList = new ArrayList<>();
                }
                listEmptyList.add(bVar);
            }
        }
        return listEmptyList;
    }

    g a(@Nullable okhttp3.internal.j.c cVar) {
        return okhttp3.internal.e.e(this.dHE, cVar) ? this : new g(this.dHD, cVar);
    }

    public static String a(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + b((X509Certificate) certificate).aFV();
    }

    static b.f a(X509Certificate x509Certificate) {
        return b.f.F(x509Certificate.getPublicKey().getEncoded()).aFX();
    }

    static b.f b(X509Certificate x509Certificate) {
        return b.f.F(x509Certificate.getPublicKey().getEncoded()).aFY();
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class b {
        final String dHG;
        final String dHH;
        final String dHI;
        final b.f dHJ;

        boolean matches(String str) {
            if (this.dHG.startsWith("*.")) {
                int iIndexOf = str.indexOf(46);
                if ((str.length() - iIndexOf) - 1 == this.dHH.length()) {
                    String str2 = this.dHH;
                    if (str.regionMatches(false, iIndexOf + 1, str2, 0, str2.length())) {
                        return true;
                    }
                }
                return false;
            }
            return str.equals(this.dHH);
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.dHG.equals(bVar.dHG) && this.dHI.equals(bVar.dHI) && this.dHJ.equals(bVar.dHJ)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((527 + this.dHG.hashCode()) * 31) + this.dHI.hashCode()) * 31) + this.dHJ.hashCode();
        }

        public String toString() {
            return this.dHI + this.dHJ.aFV();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        private final List<b> dHF = new ArrayList();

        public g aCc() {
            return new g(new LinkedHashSet(this.dHF), null);
        }
    }
}
