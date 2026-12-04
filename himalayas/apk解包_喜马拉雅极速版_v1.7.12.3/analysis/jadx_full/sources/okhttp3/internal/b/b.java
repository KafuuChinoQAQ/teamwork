package okhttp3.internal.b;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;
import okhttp3.k;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private final List<k> dGL;
    private int dNN = 0;
    private boolean dNO;
    private boolean dNP;

    public b(List<k> list) {
        this.dGL = list;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public k d(SSLSocket sSLSocket) throws IOException {
        k kVar;
        int i = this.dNN;
        int size = this.dGL.size();
        while (true) {
            if (i >= size) {
                kVar = null;
                break;
            }
            kVar = this.dGL.get(i);
            if (kVar.c(sSLSocket)) {
                this.dNN = i + 1;
                break;
            }
            i++;
        }
        if (kVar == null) {
            throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.dNP + ", modes=" + this.dGL + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
        }
        this.dNO = e(sSLSocket);
        okhttp3.internal.a.dMB.a(kVar, sSLSocket, this.dNP);
        return kVar;
    }

    public boolean e(IOException iOException) {
        this.dNP = true;
        if (!this.dNO || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z = iOException instanceof SSLHandshakeException;
        if ((z && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return z || (iOException instanceof SSLProtocolException) || (iOException instanceof SSLException);
    }

    private boolean e(SSLSocket sSLSocket) {
        for (int i = this.dNN; i < this.dGL.size(); i++) {
            if (this.dGL.get(i).c(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
