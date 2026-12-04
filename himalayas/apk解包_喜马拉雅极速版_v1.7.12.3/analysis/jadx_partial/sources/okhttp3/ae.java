package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class ae {
    final Proxy dGM;
    final a dMt;
    final InetSocketAddress dMu;

    public ae(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.dMt = aVar;
        this.dGM = proxy;
        this.dMu = inetSocketAddress;
    }

    public a aDN() {
        return this.dMt;
    }

    public Proxy aBH() {
        return this.dGM;
    }

    public InetSocketAddress aDO() {
        return this.dMu;
    }

    public boolean aDP() {
        return this.dMt.dGN != null && this.dGM.type() == Proxy.Type.HTTP;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof ae) {
            ae aeVar = (ae) obj;
            if (aeVar.dMt.equals(this.dMt) && aeVar.dGM.equals(this.dGM) && aeVar.dMu.equals(this.dMu)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.dMt.hashCode()) * 31) + this.dGM.hashCode()) * 31) + this.dMu.hashCode();
    }

    public String toString() {
        return "Route{" + this.dMu + "}";
    }
}
