package b;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class p implements d {
    boolean closed;
    public final c dQS = new c();
    public final u dSE;

    p(u uVar) {
        if (uVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.dSE = uVar;
    }

    @Override // b.d, b.e
    public c aFF() {
        return this.dQS;
    }

    @Override // b.u
    public void b(c cVar, long j) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        this.dQS.b(cVar, j);
        aFT();
    }

    @Override // b.d
    public d e(f fVar) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        this.dQS.e(fVar);
        return aFT();
    }

    @Override // b.d
    public d oZ(String str) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        this.dQS.oZ(str);
        return aFT();
    }

    @Override // b.d
    public d E(byte[] bArr) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        this.dQS.E(bArr);
        return aFT();
    }

    @Override // b.d
    public d h(byte[] bArr, int i, int i2) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        this.dQS.h(bArr, i, i2);
        return aFT();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.dQS.write(byteBuffer);
        aFT();
        return iWrite;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // b.d
    public long b(v vVar) throws IOException {
        if (vVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jA = vVar.a(this.dQS, 8192L);
            if (jA == -1) {
                return j;
            }
            j += jA;
            aFT();
        }
    }

    @Override // b.d
    public d oY(int i) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        this.dQS.oY(i);
        return aFT();
    }

    @Override // b.d
    public d oX(int i) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        this.dQS.oX(i);
        return aFT();
    }

    @Override // b.d
    public d oW(int i) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        this.dQS.oW(i);
        return aFT();
    }

    @Override // b.d
    public d oV(int i) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        this.dQS.oV(i);
        return aFT();
    }

    @Override // b.d
    public d co(long j) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        this.dQS.co(j);
        return aFT();
    }

    @Override // b.d
    public d cn(long j) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        this.dQS.cn(j);
        return aFT();
    }

    @Override // b.d
    public d aFT() throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        long jAFJ = this.dQS.aFJ();
        if (jAFJ > 0) {
            this.dSE.b(this.dQS, jAFJ);
        }
        return this;
    }

    @Override // b.d, b.u, java.io.Flushable
    public void flush() throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (this.dQS.size > 0) {
            u uVar = this.dSE;
            c cVar = this.dQS;
            uVar.b(cVar, cVar.size);
        }
        this.dSE.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.closed;
    }

    @Override // b.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.closed) {
            return;
        }
        Throwable th = null;
        try {
            if (this.dQS.size > 0) {
                this.dSE.b(this.dQS, this.dQS.size);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.dSE.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.closed = true;
        if (th != null) {
            x.u(th);
        }
    }

    @Override // b.u
    public w aDS() {
        return this.dSE.aDS();
    }

    public String toString() {
        return "buffer(" + this.dSE + ")";
    }
}
