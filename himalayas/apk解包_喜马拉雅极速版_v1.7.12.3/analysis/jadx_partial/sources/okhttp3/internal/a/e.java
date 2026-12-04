package okhttp3.internal.a;

import b.h;
import b.u;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class e extends h {
    private boolean dNM;

    protected void d(IOException iOException) {
    }

    e(u uVar) {
        super(uVar);
    }

    @Override // b.h, b.u
    public void b(b.c cVar, long j) throws IOException {
        if (this.dNM) {
            cVar.ck(j);
            return;
        }
        try {
            super.b(cVar, j);
        } catch (IOException e) {
            this.dNM = true;
            d(e);
        }
    }

    @Override // b.h, b.u, java.io.Flushable
    public void flush() throws IOException {
        if (this.dNM) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.dNM = true;
            d(e);
        }
    }

    @Override // b.h, b.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.dNM) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.dNM = true;
            d(e);
        }
    }
}
