package okhttp3.internal.h;

import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import okhttp3.y;

/* JADX INFO: loaded from: classes.dex */
class a extends f {
    private final Class<?> dRp;
    private final e<Socket> dRq;
    private final e<Socket> dRr;
    private final e<Socket> dRs;
    private final e<Socket> dRt;
    private final c dRu = c.aFu();

    a(Class<?> cls, e<Socket> eVar, e<Socket> eVar2, e<Socket> eVar3, e<Socket> eVar4) {
        this.dRp = cls;
        this.dRq = eVar;
        this.dRr = eVar2;
        this.dRs = eVar3;
        this.dRt = eVar4;
    }

    @Override // okhttp3.internal.h.f
    public void a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (!okhttp3.internal.e.a(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT == 26) {
                IOException iOException = new IOException("Exception in connect");
                iOException.initCause(e2);
                throw iOException;
            }
            throw e2;
        } catch (SecurityException e3) {
            IOException iOException2 = new IOException("Exception in connect");
            iOException2.initCause(e3);
            throw iOException2;
        }
    }

    @Override // okhttp3.internal.h.f
    public void a(SSLSocket sSLSocket, String str, List<y> list) {
        if (str != null) {
            this.dRq.b(sSLSocket, true);
            this.dRr.b(sSLSocket, str);
        }
        e<Socket> eVar = this.dRt;
        if (eVar == null || !eVar.bK(sSLSocket)) {
            return;
        }
        this.dRt.c(sSLSocket, bf(list));
    }

    @Override // okhttp3.internal.h.f
    @Nullable
    public String f(SSLSocket sSLSocket) {
        byte[] bArr;
        e<Socket> eVar = this.dRs;
        if (eVar == null || !eVar.bK(sSLSocket) || (bArr = (byte[]) this.dRs.c(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, okhttp3.internal.e.UTF_8);
    }

    @Override // okhttp3.internal.h.f
    public void b(int i, String str, @Nullable Throwable th) {
        int iMin;
        int i2 = i != 5 ? 3 : 5;
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int i3 = 0;
        int length = str.length();
        while (i3 < length) {
            int iIndexOf = str.indexOf(10, i3);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i3 + 4000);
                Log.println(i2, "OkHttp", str.substring(i3, iMin));
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i3 = iMin;
                }
            }
            i3 = iMin + 1;
        }
    }

    @Override // okhttp3.internal.h.f
    public Object oV(String str) {
        return this.dRu.oW(str);
    }

    @Override // okhttp3.internal.h.f
    public void g(String str, Object obj) {
        if (this.dRu.bJ(obj)) {
            return;
        }
        b(5, str, (Throwable) null);
    }

    @Override // okhttp3.internal.h.f
    public boolean isCleartextTrafficPermitted(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return a(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.isCleartextTrafficPermitted(str);
        } catch (IllegalAccessException e) {
            e = e;
            throw okhttp3.internal.e.c("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw okhttp3.internal.e.c("unable to determine cleartext support", e);
        } catch (InvocationTargetException e3) {
            e = e3;
            throw okhttp3.internal.e.c("unable to determine cleartext support", e);
        }
    }

    private boolean a(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return b(str, cls, obj);
        }
    }

    private boolean b(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.isCleartextTrafficPermitted(str);
        }
    }

    private static boolean aFr() {
        if (Security.getProvider("GMSCore_OpenSSL") != null) {
            return true;
        }
        try {
            Class.forName("android.net.Network");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // okhttp3.internal.h.f
    public okhttp3.internal.j.c b(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new C0332a(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.b(x509TrustManager);
        }
    }

    public static f aFs() {
        Class<?> cls;
        e eVar;
        e eVar2;
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            e eVar3 = new e(null, "setUseSessionTickets", Boolean.TYPE);
            e eVar4 = new e(null, "setHostname", String.class);
            if (aFr()) {
                e eVar5 = new e(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                eVar2 = new e(null, "setAlpnProtocols", byte[].class);
                eVar = eVar5;
            } else {
                eVar = null;
                eVar2 = null;
            }
            return new a(cls, eVar3, eVar4, eVar, eVar2);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    @Override // okhttp3.internal.h.f
    public okhttp3.internal.j.e c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.h.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    static final class C0332a extends okhttp3.internal.j.c {
        private final Object dRv;
        private final Method dRw;

        public int hashCode() {
            return 0;
        }

        C0332a(Object obj, Method method) {
            this.dRv = obj;
            this.dRw = method;
        }

        @Override // okhttp3.internal.j.c
        public List<Certificate> e(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.dRw.invoke(this.dRv, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }

        public boolean equals(Object obj) {
            return obj instanceof C0332a;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class c {
        private final Method dRA;
        private final Method dRB;
        private final Method dRz;

        c(Method method, Method method2, Method method3) {
            this.dRz = method;
            this.dRA = method2;
            this.dRB = method3;
        }

        Object oW(String str) {
            Method method = this.dRz;
            if (method != null) {
                try {
                    Object objInvoke = method.invoke(null, new Object[0]);
                    this.dRA.invoke(objInvoke, str);
                    return objInvoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        boolean bJ(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.dRB.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        static c aFu() throws NoSuchMethodException {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                Method method4 = cls.getMethod("get", new Class[0]);
                method2 = cls.getMethod("open", String.class);
                method = cls.getMethod("warnIfOpen", new Class[0]);
                method3 = method4;
            } catch (Exception unused) {
                method = null;
                method2 = null;
            }
            return new c(method3, method2, method);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class b implements okhttp3.internal.j.e {
        private final X509TrustManager dRx;
        private final Method dRy;

        b(X509TrustManager x509TrustManager, Method method) {
            this.dRy = method;
            this.dRx = x509TrustManager;
        }

        @Override // okhttp3.internal.j.e
        public X509Certificate c(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.dRy.invoke(this.dRx, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException e) {
                throw okhttp3.internal.e.c("unable to get issues and signature", e);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.dRx.equals(bVar.dRx) && this.dRy.equals(bVar.dRy);
        }

        public int hashCode() {
            return this.dRx.hashCode() + (this.dRy.hashCode() * 31);
        }
    }

    @Override // okhttp3.internal.h.f
    public SSLContext aFt() {
        boolean z = true;
        try {
            if (Build.VERSION.SDK_INT < 16 || Build.VERSION.SDK_INT >= 22) {
                z = false;
            }
        } catch (NoClassDefFoundError unused) {
        }
        if (z) {
            try {
                return SSLContext.getInstance("TLSv1.2");
            } catch (NoSuchAlgorithmException unused2) {
            }
        }
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }
}
