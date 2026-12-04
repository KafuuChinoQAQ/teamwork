package okhttp3.internal.f;

import java.io.IOException;
import okhttp3.aa;

/* JADX INFO: loaded from: classes2.dex */
final class a extends c {
    final b.c dQS = new b.c();
    long baf = -1;

    a(long j) {
        a(this.dQS, j);
    }

    @Override // okhttp3.internal.f.c, okhttp3.ab
    public long contentLength() throws IOException {
        return this.baf;
    }

    @Override // okhttp3.internal.f.c
    public aa m(aa aaVar) throws IOException {
        if (aaVar.ov("Content-Length") != null) {
            return aaVar;
        }
        aFq().close();
        this.baf = this.dQS.size();
        return aaVar.aDx().oy("Transfer-Encoding").bz("Content-Length", Long.toString(this.dQS.size())).aDB();
    }

    @Override // okhttp3.ab
    public void a(b.d dVar) throws IOException {
        this.dQS.a(dVar.aFF(), 0L, this.dQS.size());
    }
}
