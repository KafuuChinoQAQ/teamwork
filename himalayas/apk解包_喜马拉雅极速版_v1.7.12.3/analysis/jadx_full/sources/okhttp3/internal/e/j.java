package okhttp3.internal.e;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
final class j implements Closeable {
    private static final Logger logger = Logger.getLogger(e.class.getName());
    private boolean closed;
    private final b.d dNV;
    private final boolean dPF;
    private final b.c dQF = new b.c();
    final d.b dQH = new d.b(this.dQF);
    private int dQG = 16384;

    j(b.d dVar, boolean z) {
        this.dNV = dVar;
        this.dPF = z;
    }

    public synchronized void aFh() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (this.dPF) {
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(okhttp3.internal.e.format(">> CONNECTION %s", e.dPt.aFZ()));
            }
            this.dNV.E(e.dPt.toByteArray());
            this.dNV.flush();
        }
    }

    public synchronized void a(m mVar) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.dQG = mVar.oN(this.dQG);
        if (mVar.aFl() != -1) {
            this.dQH.oH(mVar.aFl());
        }
        a(0, 0, (byte) 4, (byte) 1);
        this.dNV.flush();
    }

    public synchronized void a(int i, int i2, List<c> list) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.dQH.bc(list);
        long size = this.dQF.size();
        int iMin = (int) Math.min(this.dQG - 4, size);
        long j = iMin;
        a(i, iMin + 4, (byte) 5, size == j ? (byte) 4 : (byte) 0);
        this.dNV.oW(i2 & Integer.MAX_VALUE);
        this.dNV.b(this.dQF, j);
        if (size > j) {
            s(i, size - j);
        }
    }

    public synchronized void flush() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.dNV.flush();
    }

    public synchronized void b(boolean z, int i, int i2, List<c> list) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        a(z, i, list);
    }

    public synchronized void d(int i, b bVar) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (bVar.dOW == -1) {
            throw new IllegalArgumentException();
        }
        a(i, 4, (byte) 3, (byte) 0);
        this.dNV.oW(bVar.dOW);
        this.dNV.flush();
    }

    public int aFi() {
        return this.dQG;
    }

    public synchronized void a(boolean z, int i, b.c cVar, int i2) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        a(i, z ? (byte) 1 : (byte) 0, cVar, i2);
    }

    void a(int i, byte b2, b.c cVar, int i2) throws IOException {
        a(i, i2, (byte) 0, b2);
        if (i2 > 0) {
            this.dNV.b(cVar, i2);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void b(m mVar) throws IOException {
        int i;
        if (this.closed) {
            throw new IOException("closed");
        }
        int i2 = 0;
        a(0, mVar.size() * 6, (byte) 4, (byte) 0);
        while (i2 < 10) {
            if (mVar.isSet(i2)) {
                if (i2 == 4) {
                    i = 3;
                } else {
                    i = i2 == 7 ? 4 : i2;
                }
                this.dNV.oX(i);
                this.dNV.oW(mVar.get(i2));
            }
            i2++;
        }
        this.dNV.flush();
    }

    public synchronized void c(boolean z, int i, int i2) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
        this.dNV.oW(i);
        this.dNV.oW(i2);
        this.dNV.flush();
    }

    public synchronized void a(int i, b bVar, byte[] bArr) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (bVar.dOW == -1) {
            throw e.k("errorCode.httpCode == -1", new Object[0]);
        }
        a(0, bArr.length + 8, (byte) 7, (byte) 0);
        this.dNV.oW(i);
        this.dNV.oW(bVar.dOW);
        if (bArr.length > 0) {
            this.dNV.E(bArr);
        }
        this.dNV.flush();
    }

    public synchronized void r(int i, long j) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw e.k("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        }
        a(i, 4, (byte) 8, (byte) 0);
        this.dNV.oW((int) j);
        this.dNV.flush();
    }

    public void a(int i, int i2, byte b2, byte b3) throws IOException {
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.a(false, i, i2, b2, b3));
        }
        int i3 = this.dQG;
        if (i2 > i3) {
            throw e.k("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw e.k("reserved bit set: %s", Integer.valueOf(i));
        }
        a(this.dNV, i2);
        this.dNV.oY(b2 & 255);
        this.dNV.oY(b3 & 255);
        this.dNV.oW(i & Integer.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.closed = true;
        this.dNV.close();
    }

    private static void a(b.d dVar, int i) throws IOException {
        dVar.oY((i >>> 16) & 255);
        dVar.oY((i >>> 8) & 255);
        dVar.oY(i & 255);
    }

    private void s(int i, long j) throws IOException {
        while (j > 0) {
            int iMin = (int) Math.min(this.dQG, j);
            long j2 = iMin;
            j -= j2;
            a(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.dNV.b(this.dQF, j2);
        }
    }

    void a(boolean z, int i, List<c> list) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.dQH.bc(list);
        long size = this.dQF.size();
        int iMin = (int) Math.min(this.dQG, size);
        long j = iMin;
        byte b2 = size == j ? (byte) 4 : (byte) 0;
        if (z) {
            b2 = (byte) (b2 | 1);
        }
        a(i, iMin, (byte) 1, b2);
        this.dNV.b(this.dQF, j);
        if (size > j) {
            s(i, size - j);
        }
    }
}
