package b;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public interface d extends u, WritableByteChannel {
    d E(byte[] bArr) throws IOException;

    c aFF();

    d aFT() throws IOException;

    long b(v vVar) throws IOException;

    d cn(long j) throws IOException;

    d co(long j) throws IOException;

    d e(f fVar) throws IOException;

    @Override // b.u, java.io.Flushable
    void flush() throws IOException;

    d h(byte[] bArr, int i, int i2) throws IOException;

    d oV(int i) throws IOException;

    d oW(int i) throws IOException;

    d oX(int i) throws IOException;

    d oY(int i) throws IOException;

    d oZ(String str) throws IOException;
}
