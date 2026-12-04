package okhttp3.internal.f;

import b.w;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import okhttp3.aa;
import okhttp3.ab;
import okhttp3.v;

/* JADX INFO: loaded from: classes2.dex */
abstract class c extends ab {
    boolean closed;
    private w dRg;
    private long dRh;
    private OutputStream dRi;

    @Override // okhttp3.ab
    public final v Jy() {
        return null;
    }

    public aa m(aa aaVar) throws IOException {
        return aaVar;
    }

    c() {
    }

    protected void a(final b.d dVar, final long j) {
        this.dRg = dVar.aDS();
        this.dRh = j;
        this.dRi = new OutputStream() { // from class: okhttp3.internal.f.c.1
            private long dRj;

            @Override // java.io.OutputStream
            public void write(int i) throws IOException {
                write(new byte[]{(byte) i}, 0, 1);
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                if (c.this.closed) {
                    throw new IOException("closed");
                }
                long j2 = j;
                if (j2 != -1 && this.dRj + ((long) i2) > j2) {
                    throw new ProtocolException("expected " + j + " bytes but received " + this.dRj + i2);
                }
                this.dRj += (long) i2;
                try {
                    dVar.h(bArr, i, i2);
                } catch (InterruptedIOException e) {
                    throw new SocketTimeoutException(e.getMessage());
                }
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                if (c.this.closed) {
                    return;
                }
                dVar.flush();
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                c.this.closed = true;
                long j2 = j;
                if (j2 != -1 && this.dRj < j2) {
                    throw new ProtocolException("expected " + j + " bytes but received " + this.dRj);
                }
                dVar.close();
            }
        };
    }

    public final OutputStream aFq() {
        return this.dRi;
    }

    public final w aDS() {
        return this.dRg;
    }

    public final boolean isClosed() {
        return this.closed;
    }

    @Override // okhttp3.ab
    public long contentLength() throws IOException {
        return this.dRh;
    }
}
