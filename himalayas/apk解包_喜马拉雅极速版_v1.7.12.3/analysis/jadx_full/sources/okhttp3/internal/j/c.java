package okhttp3.internal.j;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.h.f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public abstract List<Certificate> e(List<Certificate> list, String str) throws SSLPeerUnverifiedException;

    public static c d(X509TrustManager x509TrustManager) {
        return f.aFx().b(x509TrustManager);
    }
}
