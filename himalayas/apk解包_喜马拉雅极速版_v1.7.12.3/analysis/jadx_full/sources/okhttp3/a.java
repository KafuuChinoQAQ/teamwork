package okhttp3;

import com.xiaomi.mipush.sdk.Constants;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    final t dGG;
    final o dGH;
    final SocketFactory dGI;
    final b dGJ;
    final List<y> dGK;
    final List<k> dGL;

    @Nullable
    final Proxy dGM;

    @Nullable
    final SSLSocketFactory dGN;

    @Nullable
    final g dGO;

    @Nullable
    final HostnameVerifier hostnameVerifier;
    final ProxySelector proxySelector;

    public a(String str, int i, o oVar, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable g gVar, b bVar, @Nullable Proxy proxy, List<y> list, List<k> list2, ProxySelector proxySelector) {
        this.dGG = new t.a().ol(sSLSocketFactory != null ? "https" : "http").oo(str).ou(i).aCP();
        if (oVar == null) {
            throw new NullPointerException("dns == null");
        }
        this.dGH = oVar;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.dGI = socketFactory;
        if (bVar == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.dGJ = bVar;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.dGK = okhttp3.internal.e.aZ(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.dGL = okhttp3.internal.e.aZ(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.proxySelector = proxySelector;
        this.dGM = proxy;
        this.dGN = sSLSocketFactory;
        this.hostnameVerifier = hostnameVerifier;
        this.dGO = gVar;
    }

    public t aBA() {
        return this.dGG;
    }

    public o aBB() {
        return this.dGH;
    }

    public SocketFactory aBC() {
        return this.dGI;
    }

    public b aBD() {
        return this.dGJ;
    }

    public List<y> aBE() {
        return this.dGK;
    }

    public List<k> aBF() {
        return this.dGL;
    }

    public ProxySelector aBG() {
        return this.proxySelector;
    }

    @Nullable
    public Proxy aBH() {
        return this.dGM;
    }

    @Nullable
    public SSLSocketFactory aBI() {
        return this.dGN;
    }

    @Nullable
    public HostnameVerifier aBJ() {
        return this.hostnameVerifier;
    }

    @Nullable
    public g aBK() {
        return this.dGO;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.dGG.equals(aVar.dGG) && a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((((((527 + this.dGG.hashCode()) * 31) + this.dGH.hashCode()) * 31) + this.dGJ.hashCode()) * 31) + this.dGK.hashCode()) * 31) + this.dGL.hashCode()) * 31) + this.proxySelector.hashCode()) * 31;
        Proxy proxy = this.dGM;
        int iHashCode2 = (iHashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.dGN;
        int iHashCode3 = (iHashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.hostnameVerifier;
        int iHashCode4 = (iHashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        g gVar = this.dGO;
        return iHashCode4 + (gVar != null ? gVar.hashCode() : 0);
    }

    boolean a(a aVar) {
        return this.dGH.equals(aVar.dGH) && this.dGJ.equals(aVar.dGJ) && this.dGK.equals(aVar.dGK) && this.dGL.equals(aVar.dGL) && this.proxySelector.equals(aVar.proxySelector) && okhttp3.internal.e.e(this.dGM, aVar.dGM) && okhttp3.internal.e.e(this.dGN, aVar.dGN) && okhttp3.internal.e.e(this.hostnameVerifier, aVar.hostnameVerifier) && okhttp3.internal.e.e(this.dGO, aVar.dGO) && aBA().aCF() == aVar.aBA().aCF();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.dGG.aCE());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(this.dGG.aCF());
        if (this.dGM != null) {
            sb.append(", proxy=");
            sb.append(this.dGM);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.proxySelector);
        }
        sb.append("}");
        return sb.toString();
    }
}
