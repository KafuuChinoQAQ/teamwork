package com.ximalaya.ting.android.opensdk.httputil.util;

import com.coloros.mcssdk.mode.Message;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends InputStream {
    private long bah;
    private long bai;
    private long baj;
    private boolean bak;
    private int bal;
    private final InputStream in;
    private long vy;

    public b(InputStream inputStream) {
        this(inputStream, Message.MESSAGE_BASE);
    }

    public b(InputStream inputStream, int i) {
        this(inputStream, i, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
    }

    private b(InputStream inputStream, int i, int i2) {
        this.baj = -1L;
        this.bak = true;
        this.bal = -1;
        this.in = inputStream.markSupported() ? inputStream : new BufferedInputStream(inputStream, i);
        this.bal = i2;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.baj = gi(i);
    }

    public long gi(int i) {
        long j = this.vy + ((long) i);
        if (this.bai < j) {
            I(j);
        }
        return this.vy;
    }

    public void br(boolean z) {
        this.bak = z;
    }

    private void I(long j) {
        try {
            if (this.bah < this.vy && this.vy <= this.bai) {
                this.in.reset();
                this.in.mark((int) (j - this.bah));
                d(this.bah, this.vy);
            } else {
                this.bah = this.vy;
                this.in.mark((int) (j - this.vy));
            }
            this.bai = j;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to mark: " + e);
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        J(this.baj);
    }

    public void J(long j) throws IOException {
        if (this.vy <= this.bai && j >= this.bah) {
            this.in.reset();
            d(this.bah, j);
            this.vy = j;
            return;
        }
        throw new IOException("Cannot reset");
    }

    private void d(long j, long j2) throws IOException {
        while (j < j2) {
            long jSkip = this.in.skip(j2 - j);
            if (jSkip == 0) {
                if (read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j += jSkip;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (!this.bak) {
            long j = this.vy + 1;
            long j2 = this.bai;
            if (j > j2) {
                I(j2 + ((long) this.bal));
            }
        }
        int i = this.in.read();
        if (i != -1) {
            this.vy++;
        }
        return i;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        if (!this.bak) {
            long j = this.vy;
            if (((long) bArr.length) + j > this.bai) {
                I(j + ((long) bArr.length) + ((long) this.bal));
            }
        }
        int i = this.in.read(bArr);
        if (i != -1) {
            this.vy += (long) i;
        }
        return i;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (!this.bak) {
            long j = this.vy;
            long j2 = i2;
            if (j + j2 > this.bai) {
                I(j + j2 + ((long) this.bal));
            }
        }
        int i3 = this.in.read(bArr, i, i2);
        if (i3 != -1) {
            this.vy += (long) i3;
        }
        return i3;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        if (!this.bak) {
            long j2 = this.vy;
            if (j2 + j > this.bai) {
                I(j2 + j + ((long) this.bal));
            }
        }
        long jSkip = this.in.skip(j);
        this.vy += jSkip;
        return jSkip;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.in.close();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.in.markSupported();
    }
}
