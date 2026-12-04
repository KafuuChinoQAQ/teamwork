package b;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public interface e extends v, ReadableByteChannel {
    boolean a(long j, f fVar) throws IOException;

    c aFF();

    boolean aFH() throws IOException;

    InputStream aFI();

    short aFK() throws IOException;

    int aFL() throws IOException;

    long aFM() throws IOException;

    long aFN() throws IOException;

    String aFP() throws IOException;

    byte[] aFQ() throws IOException;

    String b(Charset charset) throws IOException;

    void cd(long j) throws IOException;

    f cf(long j) throws IOException;

    String ch(long j) throws IOException;

    byte[] cj(long j) throws IOException;

    void ck(long j) throws IOException;

    long l(byte b2) throws IOException;

    byte readByte() throws IOException;

    void readFully(byte[] bArr) throws IOException;

    int readInt() throws IOException;

    short readShort() throws IOException;
}
