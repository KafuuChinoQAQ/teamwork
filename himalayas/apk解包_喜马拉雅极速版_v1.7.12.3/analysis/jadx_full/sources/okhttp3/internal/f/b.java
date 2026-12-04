package okhttp3.internal.f;

import com.xiaomi.mipush.sdk.Constants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketPermission;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.Permission;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.e;
import okhttp3.f;
import okhttp3.internal.c.k;
import okhttp3.n;
import okhttp3.r;
import okhttp3.s;
import okhttp3.t;
import okhttp3.u;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends HttpURLConnection implements f {
    public static final String dQT = okhttp3.internal.h.f.aFx().getPrefix() + "-Selected-Protocol";
    public static final String dQU = okhttp3.internal.h.f.aFx().getPrefix() + "-Response-Source";
    private static final Set<String> dQV = new LinkedHashSet(Arrays.asList("OPTIONS", "GET", "HEAD", "POST", "PUT", "DELETE", "TRACE", "PATCH"));
    Proxy dGM;
    private s dHm;
    r dHn;
    x dLV;
    private boolean dMb;
    ac dMm;
    private final a dQW;
    private s.a dQX;
    okhttp3.internal.d dQY;
    private long dQZ;
    private ac dRa;
    private Throwable dRb;
    boolean dRc;
    e dcx;
    private final Object lock;

    public b(URL url, x xVar) {
        super(url);
        this.dQW = new a();
        this.dQX = new s.a();
        this.dQZ = -1L;
        this.lock = new Object();
        this.dRc = true;
        this.dLV = xVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.net.URLConnection
    public void connect() throws IOException {
        if (this.dMb) {
            return;
        }
        e eVarAFo = aFo();
        this.dMb = true;
        eVarAFo.a(this);
        synchronized (this.lock) {
            while (this.dRc && this.dRa == null && this.dRb == null) {
                try {
                    this.lock.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException();
                }
            }
            if (this.dRb != null) {
                throw t(this.dRb);
            }
        }
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        if (this.dcx == null) {
            return;
        }
        this.dQW.proceed();
        this.dcx.cancel();
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        try {
            ac acVarGG = gG(true);
            if (!okhttp3.internal.c.e.n(acVarGG) || acVarGG.aDD() < 400) {
                return null;
            }
            return acVarGG.aDE().byteStream();
        } catch (IOException unused) {
            return null;
        }
    }

    private s aFn() throws IOException {
        if (this.dHm == null) {
            ac acVarGG = gG(true);
            this.dHm = acVarGG.aDu().aCw().bu(dQT, acVarGG.aDC().toString()).bu(dQU, p(acVarGG)).aCy();
        }
        return this.dHm;
    }

    private static String p(ac acVar) {
        if (acVar.aDG() == null) {
            if (acVar.aDH() == null) {
                return "NONE";
            }
            return "CACHE " + acVar.aDD();
        }
        if (acVar.aDH() == null) {
            return "NETWORK " + acVar.aDD();
        }
        return "CONDITIONAL_CACHE " + acVar.aDG().aDD();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i) {
        try {
            s sVarAFn = aFn();
            if (i >= 0 && i < sVarAFn.size()) {
                return sVarAFn.ot(i);
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        String string;
        try {
            if (str == null) {
                string = k.o(gG(true)).toString();
            } else {
                string = aFn().get(str);
            }
            return string;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i) {
        try {
            s sVarAFn = aFn();
            if (i >= 0 && i < sVarAFn.size()) {
                return sVarAFn.os(i);
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        try {
            return okhttp3.internal.b.a(aFn(), k.o(gG(true)).toString());
        } catch (IOException unused) {
            return Collections.emptyMap();
        }
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        if (this.connected) {
            throw new IllegalStateException("Cannot access request header fields after connection is set");
        }
        return okhttp3.internal.b.a(this.dQX.aCy(), null);
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        if (!this.doInput) {
            throw new ProtocolException("This protocol does not support input");
        }
        ac acVarGG = gG(false);
        if (acVarGG.aDD() >= 400) {
            throw new FileNotFoundException(this.url.toString());
        }
        return acVarGG.aDE().byteStream();
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        c cVar = (c) aFo().aCa().aDv();
        if (cVar == null) {
            throw new ProtocolException("method does not support a request body: " + this.method);
        }
        if (cVar instanceof d) {
            connect();
            this.dQW.proceed();
        }
        if (cVar.isClosed()) {
            throw new ProtocolException("cannot write request body after response has been read");
        }
        return cVar.aFq();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() throws IOException {
        int iOg;
        URL url = getURL();
        String host = url.getHost();
        if (url.getPort() != -1) {
            iOg = url.getPort();
        } else {
            iOg = t.og(url.getProtocol());
        }
        if (usingProxy()) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress) this.dLV.aBH().address();
            host = inetSocketAddress.getHostName();
            iOg = inetSocketAddress.getPort();
        }
        return new SocketPermission(host + Constants.COLON_SEPARATOR + iOg, "connect, resolve");
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        if (str == null) {
            return null;
        }
        return this.dQX.get(str);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i) {
        this.dLV = this.dLV.aDk().b(i, TimeUnit.MILLISECONDS).aDl();
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z) {
        this.dLV = this.dLV.aDk().gA(z).aDl();
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.dLV.aDe();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.dLV.aCS();
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i) {
        this.dLV = this.dLV.aDk().c(i, TimeUnit.MILLISECONDS).aDl();
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.dLV.aCT();
    }

    private e aFo() throws IOException {
        c aVar;
        e eVar = this.dcx;
        if (eVar != null) {
            return eVar;
        }
        boolean z = true;
        this.connected = true;
        if (this.doOutput) {
            if (this.method.equals("GET")) {
                this.method = "POST";
            } else if (!okhttp3.internal.c.f.oQ(this.method)) {
                throw new ProtocolException(this.method + " does not support writing");
            }
        }
        if (this.dQX.get("User-Agent") == null) {
            this.dQX.bu("User-Agent", aFp());
        }
        if (okhttp3.internal.c.f.oQ(this.method)) {
            if (this.dQX.get("Content-Type") == null) {
                this.dQX.bu("Content-Type", "application/x-www-form-urlencoded");
            }
            long j = -1;
            if (this.dQZ == -1 && this.chunkLength <= 0) {
                z = false;
            }
            String str = this.dQX.get("Content-Length");
            long j2 = this.dQZ;
            if (j2 != -1) {
                j = j2;
            } else if (str != null) {
                j = Long.parseLong(str);
            }
            if (z) {
                aVar = new d(j);
            } else {
                aVar = new okhttp3.internal.f.a(j);
            }
            aVar.aDS().e(this.dLV.aCU(), TimeUnit.MILLISECONDS);
        } else {
            aVar = null;
        }
        try {
            aa aaVarADB = new aa.a().c(t.ok(getURL().toString())).b(this.dQX.aCy()).a(this.method, aVar).aDB();
            okhttp3.internal.d dVar = this.dQY;
            if (dVar != null) {
                dVar.d(aaVarADB.aBA().aCz());
            }
            x.a aVarADk = this.dLV.aDk();
            aVarADk.aDh().clear();
            aVarADk.aDh().add(C0331b.dRf);
            aVarADk.aDi().clear();
            aVarADk.aDi().add(this.dQW);
            aVarADk.a(new n(this.dLV.aDg().aCl()));
            if (!getUseCaches()) {
                aVarADk.a((okhttp3.c) null);
            }
            e eVarG = aVarADk.aDl().g(aaVarADB);
            this.dcx = eVarG;
            return eVarG;
        } catch (IllegalArgumentException e) {
            if (okhttp3.internal.a.dMB.a(e)) {
                UnknownHostException unknownHostException = new UnknownHostException();
                unknownHostException.initCause(e);
                throw unknownHostException;
            }
            MalformedURLException malformedURLException = new MalformedURLException();
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    private String aFp() {
        String property = System.getProperty("http.agent");
        return property != null ? oU(property) : okhttp3.internal.f.aDR();
    }

    private static String oU(String str) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt > 31 && iCodePointAt < 127) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                b.c cVar = new b.c();
                cVar.x(str, 0, iCharCount);
                cVar.oO(63);
                while (true) {
                    iCharCount += Character.charCount(iCodePointAt);
                    if (iCharCount < length) {
                        iCodePointAt = str.codePointAt(iCharCount);
                        cVar.oO((iCodePointAt <= 31 || iCodePointAt >= 127) ? 63 : iCodePointAt);
                    } else {
                        return cVar.aFO();
                    }
                }
            }
        }
        return str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private ac gG(boolean z) throws IOException {
        synchronized (this.lock) {
            if (this.dRa != null) {
                return this.dRa;
            }
            if (this.dRb != null) {
                if (!z || this.dMm == null) {
                    throw t(this.dRb);
                }
                return this.dMm;
            }
            e eVarAFo = aFo();
            this.dQW.proceed();
            c cVar = (c) eVarAFo.aCa().aDv();
            if (cVar != null) {
                cVar.aFq().close();
            }
            if (this.dMb) {
                synchronized (this.lock) {
                    while (this.dRa == null && this.dRb == null) {
                        try {
                            try {
                                this.lock.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                this.dMb = true;
                try {
                    a(eVarAFo, eVarAFo.aCb());
                } catch (IOException e) {
                    a(eVarAFo, e);
                }
            }
            synchronized (this.lock) {
                if (this.dRb != null) {
                    throw t(this.dRb);
                }
                if (this.dRa == null) {
                    throw new AssertionError();
                }
                return this.dRa;
            }
        }
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        if (this.dGM != null) {
            return true;
        }
        Proxy proxyABH = this.dLV.aBH();
        return (proxyABH == null || proxyABH.type() == Proxy.Type.DIRECT) ? false : true;
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        return gG(true).message();
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        return gG(true).aDD();
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        if (this.connected) {
            throw new IllegalStateException("Cannot set request property after connection is made");
        }
        if (str == null) {
            throw new NullPointerException("field == null");
        }
        if (str2 == null) {
            okhttp3.internal.h.f.aFx().b(5, "Ignoring header " + str + " because its value was null.", null);
            return;
        }
        this.dQX.bw(str, str2);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j) {
        super.setIfModifiedSince(j);
        if (this.ifModifiedSince != 0) {
            this.dQX.bw("If-Modified-Since", okhttp3.internal.c.d.format(new Date(this.ifModifiedSince)));
        } else {
            this.dQX.of("If-Modified-Since");
        }
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        if (this.connected) {
            throw new IllegalStateException("Cannot add request property after connection is made");
        }
        if (str == null) {
            throw new NullPointerException("field == null");
        }
        if (str2 == null) {
            okhttp3.internal.h.f.aFx().b(5, "Ignoring header " + str + " because its value was null.", null);
            return;
        }
        this.dQX.bu(str, str2);
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) throws ProtocolException {
        if (!dQV.contains(str)) {
            throw new ProtocolException("Expected one of " + dQV + " but was " + str);
        }
        this.method = str;
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i) {
        setFixedLengthStreamingMode(i);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(long j) {
        if (((HttpURLConnection) this).connected) {
            throw new IllegalStateException("Already connected");
        }
        if (this.chunkLength > 0) {
            throw new IllegalStateException("Already in chunked mode");
        }
        if (j < 0) {
            throw new IllegalArgumentException("contentLength < 0");
        }
        this.dQZ = j;
        ((HttpURLConnection) this).fixedContentLength = (int) Math.min(j, 2147483647L);
    }

    @Override // okhttp3.f
    public void a(e eVar, IOException iOException) {
        synchronized (this.lock) {
            boolean z = iOException instanceof C0331b;
            IOException cause = iOException;
            if (z) {
                cause = iOException.getCause();
            }
            this.dRb = cause;
            this.lock.notifyAll();
        }
    }

    @Override // okhttp3.f
    public void a(e eVar, ac acVar) {
        synchronized (this.lock) {
            this.dRa = acVar;
            this.dHn = acVar.aCf();
            this.url = acVar.aCa().aBA().aCz();
            this.lock.notifyAll();
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.f.b$b, reason: collision with other inner class name */
    static final class C0331b extends IOException {
        static final u dRf = new u() { // from class: okhttp3.internal.f.b.b.1
            @Override // okhttp3.u
            public ac a(u.a aVar) throws IOException {
                try {
                    return aVar.h(aVar.aCa());
                } catch (Error | RuntimeException e) {
                    throw new C0331b(e);
                }
            }
        };

        C0331b(Throwable th) {
            super(th);
        }
    }

    private static IOException t(Throwable th) throws IOException {
        if (th instanceof IOException) {
            throw ((IOException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        throw new AssertionError();
    }

    final class a implements u {
        private boolean dRd;

        a() {
        }

        public void proceed() {
            synchronized (b.this.lock) {
                this.dRd = true;
                b.this.lock.notifyAll();
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // okhttp3.u
        public ac a(u.a aVar) throws IOException {
            aa aaVarACa = aVar.aCa();
            if (b.this.dQY != null) {
                b.this.dQY.d(aaVarACa.aBA().aCz());
            }
            synchronized (b.this.lock) {
                b.this.dRc = false;
                b.this.dGM = aVar.aCR().aCe().aBH();
                b.this.dHn = aVar.aCR().aCf();
                b.this.lock.notifyAll();
                while (!this.dRd) {
                    try {
                        b.this.lock.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
            }
            if (aaVarACa.aDv() instanceof c) {
                aaVarACa = ((c) aaVarACa.aDv()).m(aaVarACa);
            }
            ac acVarH = aVar.h(aaVarACa);
            synchronized (b.this.lock) {
                b.this.dMm = acVarH;
                b.this.url = acVarH.aCa().aBA().aCz();
            }
            return acVarH;
        }
    }
}
