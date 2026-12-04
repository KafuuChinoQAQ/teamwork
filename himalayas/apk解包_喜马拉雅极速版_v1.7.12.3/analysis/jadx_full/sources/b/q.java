package b;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
final class q implements e {
    boolean closed;
    public final c dQS = new c();
    public final v dSF;

    q(v vVar) {
        if (vVar == null) {
            throw new NullPointerException("source == null");
        }
        this.dSF = vVar;
    }

    @Override // b.e
    public c aFF() {
        return this.dQS;
    }

    @Override // b.v
    public long a(c cVar, long j) throws IOException {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (this.dQS.size == 0 && this.dSF.a(this.dQS, 8192L) == -1) {
            return -1L;
        }
        return this.dQS.a(cVar, Math.min(j, this.dQS.size));
    }

    @Override // b.e
    public boolean aFH() throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        return this.dQS.aFH() && this.dSF.a(this.dQS, 8192L) == -1;
    }

    @Override // b.e
    public void cd(long j) throws IOException {
        if (!cq(j)) {
            throw new EOFException();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean cq(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (this.dQS.size < j) {
            if (this.dSF.a(this.dQS, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // b.e
    public byte readByte() throws IOException {
        cd(1L);
        return this.dQS.readByte();
    }

    @Override // b.e
    public f cf(long j) throws IOException {
        cd(j);
        return this.dQS.cf(j);
    }

    @Override // b.e
    public byte[] aFQ() throws IOException {
        this.dQS.b(this.dSF);
        return this.dQS.aFQ();
    }

    @Override // b.e
    public byte[] cj(long j) throws IOException {
        cd(j);
        return this.dQS.cj(j);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // b.e
    public void readFully(byte[] bArr) throws IOException {
        try {
            cd(bArr.length);
            this.dQS.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (this.dQS.size > 0) {
                c cVar = this.dQS;
                int i2 = cVar.read(bArr, i, (int) cVar.size);
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
            throw e;
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        if (this.dQS.size == 0 && this.dSF.a(this.dQS, 8192L) == -1) {
            return -1;
        }
        return this.dQS.read(byteBuffer);
    }

    @Override // b.e
    public String b(Charset charset) throws IOException {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        this.dQS.b(this.dSF);
        return this.dQS.b(charset);
    }

    @Override // b.e
    public String aFP() throws IOException {
        return ch(Long.MAX_VALUE);
    }

    @Override // b.e
    public String ch(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return this.dQS.ci(jA);
        }
        if (j2 < Long.MAX_VALUE && cq(j2) && this.dQS.ce(j2 - 1) == 13 && cq(1 + j2) && this.dQS.ce(j2) == 10) {
            return this.dQS.ci(j2);
        }
        c cVar = new c();
        c cVar2 = this.dQS;
        cVar2.a(cVar, 0L, Math.min(32L, cVar2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.dQS.size(), j) + " content=" + cVar.aEP().aFZ() + (char) 8230);
    }

    @Override // b.e
    public short readShort() throws IOException {
        cd(2L);
        return this.dQS.readShort();
    }

    @Override // b.e
    public short aFK() throws IOException {
        cd(2L);
        return this.dQS.aFK();
    }

    @Override // b.e
    public int readInt() throws IOException {
        cd(4L);
        return this.dQS.readInt();
    }

    @Override // b.e
    public int aFL() throws IOException {
        cd(4L);
        return this.dQS.aFL();
    }

    @Override // b.e
    public long aFM() throws IOException {
        cd(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!cq(i2)) {
                break;
            }
            byte bCe = this.dQS.ce(i);
            if ((bCe < 48 || bCe > 57) && !(i == 0 && bCe == 45)) {
                if (i != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(bCe)));
            }
            i = i2;
        }
        return this.dQS.aFM();
    }

    @Override // b.e
    public long aFN() throws IOException {
        cd(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!cq(i2)) {
                break;
            }
            byte bCe = this.dQS.ce(i);
            if ((bCe < 48 || bCe > 57) && ((bCe < 97 || bCe > 102) && (bCe < 65 || bCe > 70))) {
                if (i != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bCe)));
            }
            i = i2;
        }
        return this.dQS.aFN();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // b.e
    public void ck(long j) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            if (this.dQS.size == 0 && this.dSF.a(this.dQS, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.dQS.size());
            this.dQS.ck(jMin);
            j -= jMin;
        }
    }

    @Override // b.e
    public long l(byte b2) throws IOException {
        return a(b2, 0L, Long.MAX_VALUE);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public long a(byte b2, long j, long j2) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        while (j < j2) {
            long jA = this.dQS.a(b2, j, j2);
            if (jA != -1) {
                return jA;
            }
            long j3 = this.dQS.size;
            if (j3 >= j2 || this.dSF.a(this.dQS, 8192L) == -1) {
                return -1L;
            }
            j = Math.max(j, j3);
        }
        return -1L;
    }

    @Override // b.e
    public boolean a(long j, f fVar) throws IOException {
        return a(j, fVar, 0, fVar.size());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean a(long j, f fVar, int i, int i2) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || i < 0 || i2 < 0 || fVar.size() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            long j2 = ((long) i3) + j;
            if (!cq(1 + j2) || this.dQS.ce(j2) != fVar.getByte(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // b.e
    public InputStream aFI() {
        return new InputStream() { // from class: b.q.1
            @Override // java.io.InputStream
            public int read() throws IOException {
                if (q.this.closed) {
                    throw new IOException("closed");
                }
                if (q.this.dQS.size == 0 && q.this.dSF.a(q.this.dQS, 8192L) == -1) {
                    return -1;
                }
                return q.this.dQS.readByte() & 255;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                if (q.this.closed) {
                    throw new IOException("closed");
                }
                x.b(bArr.length, i, i2);
                if (q.this.dQS.size == 0 && q.this.dSF.a(q.this.dQS, 8192L) == -1) {
                    return -1;
                }
                return q.this.dQS.read(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public int available() throws IOException {
                if (q.this.closed) {
                    throw new IOException("closed");
                }
                return (int) Math.min(q.this.dQS.size, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                q.this.close();
            }

            public String toString() {
                return q.this + ".inputStream()";
            }
        };
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.closed;
    }

    @Override // b.v, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.dSF.close();
        this.dQS.clear();
    }

    @Override // b.v
    public w aDS() {
        return this.dSF.aDS();
    }

    public String toString() {
        return "buffer(" + this.dSF + ")";
    }
}
