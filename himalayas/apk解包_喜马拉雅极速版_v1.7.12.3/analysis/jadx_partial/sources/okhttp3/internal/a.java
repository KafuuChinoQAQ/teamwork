package okhttp3.internal;

import java.io.IOException;
import java.net.Socket;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.ac;
import okhttp3.ae;
import okhttp3.internal.b.g;
import okhttp3.j;
import okhttp3.k;
import okhttp3.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static a dMB;

    public abstract int a(ac.a aVar);

    public abstract Socket a(j jVar, okhttp3.a aVar, g gVar);

    public abstract okhttp3.internal.b.c a(j jVar, okhttp3.a aVar, g gVar, ae aeVar);

    public abstract okhttp3.internal.b.d a(j jVar);

    public abstract void a(k kVar, SSLSocket sSLSocket, boolean z);

    public abstract void a(s.a aVar, String str);

    public abstract void a(s.a aVar, String str, String str2);

    public abstract boolean a(IllegalArgumentException illegalArgumentException);

    public abstract boolean a(okhttp3.a aVar, okhttp3.a aVar2);

    public abstract boolean a(j jVar, okhttp3.internal.b.c cVar);

    public abstract void b(j jVar, okhttp3.internal.b.c cVar);

    @Nullable
    public abstract IOException c(okhttp3.e eVar, @Nullable IOException iOException);
}
