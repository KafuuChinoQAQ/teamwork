package okhttp3.internal.h;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.x;
import okhttp3.y;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final f dRN = aFz();
    private static final Logger logger = Logger.getLogger(x.class.getName());

    public void a(SSLSocket sSLSocket, @Nullable String str, List<y> list) {
    }

    public void a(SSLSocketFactory sSLSocketFactory) {
    }

    @Nullable
    public String f(SSLSocket sSLSocket) {
        return null;
    }

    public void g(SSLSocket sSLSocket) {
    }

    public String getPrefix() {
        return "OkHttp";
    }

    public boolean isCleartextTrafficPermitted(String str) {
        return true;
    }

    public static f aFx() {
        return dRN;
    }

    public void a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    public void b(int i, String str, @Nullable Throwable th) {
        logger.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public Object oV(String str) {
        if (logger.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public void g(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        b(5, str, (Throwable) obj);
    }

    public static List<String> be(List<y> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            y yVar = list.get(i);
            if (yVar != y.HTTP_1_0) {
                arrayList.add(yVar.toString());
            }
        }
        return arrayList;
    }

    public okhttp3.internal.j.c b(X509TrustManager x509TrustManager) {
        return new okhttp3.internal.j.a(c(x509TrustManager));
    }

    public static boolean aFy() {
        if ("conscrypt".equals(System.getProperty("okhttp.platform"))) {
            return true;
        }
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    private static f aFz() {
        b bVarAFv;
        f fVarAFs = a.aFs();
        if (fVarAFs != null) {
            return fVarAFs;
        }
        if (aFy() && (bVarAFv = b.aFv()) != null) {
            return bVarAFv;
        }
        c cVarAFw = c.aFw();
        if (cVarAFw != null) {
            return cVarAFw;
        }
        f fVarAFs2 = d.aFs();
        return fVarAFs2 != null ? fVarAFs2 : new f();
    }

    static byte[] bf(List<y> list) {
        b.c cVar = new b.c();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            y yVar = list.get(i);
            if (yVar != y.HTTP_1_0) {
                cVar.oY(yVar.toString().length());
                cVar.oZ(yVar.toString());
            }
        }
        return cVar.aFQ();
    }

    public SSLContext aFt() {
        if ("1.7".equals(System.getProperty("java.specification.version"))) {
            try {
                return SSLContext.getInstance("TLSv1.2");
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    public okhttp3.internal.j.e c(X509TrustManager x509TrustManager) {
        return new okhttp3.internal.j.b(x509TrustManager.getAcceptedIssuers());
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
