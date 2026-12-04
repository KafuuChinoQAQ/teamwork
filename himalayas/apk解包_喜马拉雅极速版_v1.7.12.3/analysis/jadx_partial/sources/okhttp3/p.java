package okhttp3;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static final p dKL = new p() { // from class: okhttp3.p.1
    };

    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        p h(e eVar);
    }

    public void a(e eVar) {
    }

    public void a(e eVar, long j) {
    }

    public void a(e eVar, String str) {
    }

    public void a(e eVar, String str, List<InetAddress> list) {
    }

    public void a(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
    }

    public void a(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable y yVar) {
    }

    public void a(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable y yVar, IOException iOException) {
    }

    public void a(e eVar, aa aaVar) {
    }

    public void a(e eVar, i iVar) {
    }

    public void a(e eVar, @Nullable r rVar) {
    }

    public void b(e eVar) {
    }

    public void b(e eVar, long j) {
    }

    public void b(e eVar, IOException iOException) {
    }

    public void b(e eVar, ac acVar) {
    }

    public void b(e eVar, i iVar) {
    }

    public void c(e eVar) {
    }

    public void d(e eVar) {
    }

    public void e(e eVar) {
    }

    public void f(e eVar) {
    }

    public void g(e eVar) {
    }

    static a a(p pVar) {
        return new a() { // from class: okhttp3.p.2
            @Override // okhttp3.p.a
            public p h(e eVar) {
                return p.this;
            }
        };
    }
}
