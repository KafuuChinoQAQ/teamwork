package okhttp3.internal.f;

import b.n;
import b.o;
import java.io.IOException;
import okhttp3.internal.c.l;

/* JADX INFO: loaded from: classes2.dex */
final class d extends c implements l {
    private final o dRn = new o(8192);

    d(long j) {
        a(n.b(this.dRn.aGs()), j);
    }

    @Override // okhttp3.ab
    public void a(b.d dVar) throws IOException {
        b.c cVar = new b.c();
        while (this.dRn.aGr().a(cVar, 8192L) != -1) {
            dVar.b(cVar, cVar.size());
        }
    }
}
