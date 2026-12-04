package b;

import com.tencent.smtt.sdk.TbsListener;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d, e, Cloneable, ByteChannel {
    private static final byte[] dSk = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    @Nullable
    r dSl;
    long size;

    @Override // b.d, b.e
    public c aFF() {
        return this;
    }

    @Override // b.d
    /* JADX INFO: renamed from: aFG, reason: merged with bridge method [inline-methods] */
    public c aFT() {
        return this;
    }

    @Override // b.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // b.d, b.u, java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final long size() {
        return this.size;
    }

    @Override // b.e
    public boolean aFH() {
        return this.size == 0;
    }

    @Override // b.e
    public void cd(long j) throws EOFException {
        if (this.size < j) {
            throw new EOFException();
        }
    }

    @Override // b.e
    public InputStream aFI() {
        return new InputStream() { // from class: b.c.1
            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                if (c.this.size > 0) {
                    return c.this.readByte() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) {
                return c.this.read(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(c.this.size, 2147483647L);
            }

            public String toString() {
                return c.this + ".inputStream()";
            }
        };
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final c a(c cVar, long j, long j2) {
        if (cVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        x.b(this.size, j, j2);
        if (j2 == 0) {
            return this;
        }
        cVar.size += j2;
        r rVar = this.dSl;
        while (j >= rVar.limit - rVar.pos) {
            j -= (long) (rVar.limit - rVar.pos);
            rVar = rVar.dSK;
        }
        while (j2 > 0) {
            r rVarAGt = rVar.aGt();
            rVarAGt.pos = (int) (((long) rVarAGt.pos) + j);
            rVarAGt.limit = Math.min(rVarAGt.pos + ((int) j2), rVarAGt.limit);
            r rVar2 = cVar.dSl;
            if (rVar2 == null) {
                rVarAGt.dSL = rVarAGt;
                rVarAGt.dSK = rVarAGt;
                cVar.dSl = rVarAGt;
            } else {
                rVar2.dSL.a(rVarAGt);
            }
            j2 -= (long) (rVarAGt.limit - rVarAGt.pos);
            rVar = rVar.dSK;
            j = 0;
        }
        return this;
    }

    public final long aFJ() {
        long j = this.size;
        if (j == 0) {
            return 0L;
        }
        r rVar = this.dSl.dSL;
        return (rVar.limit >= 8192 || !rVar.dSJ) ? j : j - ((long) (rVar.limit - rVar.pos));
    }

    @Override // b.e
    public byte readByte() {
        if (this.size == 0) {
            throw new IllegalStateException("size == 0");
        }
        r rVar = this.dSl;
        int i = rVar.pos;
        int i2 = rVar.limit;
        int i3 = i + 1;
        byte b2 = rVar.data[i];
        this.size--;
        if (i3 == i2) {
            this.dSl = rVar.aGu();
            s.b(rVar);
        } else {
            rVar.pos = i3;
        }
        return b2;
    }

    public final byte ce(long j) {
        x.b(this.size, j, 1L);
        long j2 = this.size;
        if (j2 - j > j) {
            r rVar = this.dSl;
            while (true) {
                long j3 = rVar.limit - rVar.pos;
                if (j >= j3) {
                    j -= j3;
                    rVar = rVar.dSK;
                } else {
                    return rVar.data[rVar.pos + ((int) j)];
                }
            }
        } else {
            long j4 = j - j2;
            r rVar2 = this.dSl;
            do {
                rVar2 = rVar2.dSL;
                j4 += (long) (rVar2.limit - rVar2.pos);
            } while (j4 < 0);
            return rVar2.data[rVar2.pos + ((int) j4)];
        }
    }

    @Override // b.e
    public short readShort() {
        if (this.size < 2) {
            throw new IllegalStateException("size < 2: " + this.size);
        }
        r rVar = this.dSl;
        int i = rVar.pos;
        int i2 = rVar.limit;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = rVar.data;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        this.size -= 2;
        if (i4 == i2) {
            this.dSl = rVar.aGu();
            s.b(rVar);
        } else {
            rVar.pos = i4;
        }
        return (short) i5;
    }

    @Override // b.e
    public int readInt() {
        if (this.size < 4) {
            throw new IllegalStateException("size < 4: " + this.size);
        }
        r rVar = this.dSl;
        int i = rVar.pos;
        int i2 = rVar.limit;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = rVar.data;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.size -= 4;
        if (i8 == i2) {
            this.dSl = rVar.aGu();
            s.b(rVar);
        } else {
            rVar.pos = i8;
        }
        return i9;
    }

    @Override // b.e
    public short aFK() {
        return x.h(readShort());
    }

    @Override // b.e
    public int aFL() {
        return x.pb(readInt());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // b.e
    public long aFM() {
        long j = 0;
        if (this.size == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i = 0;
        long j2 = -7;
        boolean z = false;
        boolean z2 = false;
        do {
            r rVar = this.dSl;
            byte[] bArr = rVar.data;
            int i2 = rVar.pos;
            int i3 = rVar.limit;
            while (i2 < i3) {
                byte b2 = bArr[i2];
                if (b2 >= 48 && b2 <= 57) {
                    int i4 = 48 - b2;
                    if (j < -922337203685477580L || (j == -922337203685477580L && i4 < j2)) {
                        c cVarOY = new c().co(j).oY(b2);
                        if (!z) {
                            cVarOY.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + cVarOY.aFO());
                    }
                    j = (j * 10) + ((long) i4);
                } else {
                    if (b2 != 45 || i != 0) {
                        if (i != 0) {
                            z2 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + Integer.toHexString(b2));
                    }
                    j2--;
                    z = true;
                }
                i2++;
                i++;
            }
            if (i2 == i3) {
                this.dSl = rVar.aGu();
                s.b(rVar);
            } else {
                rVar.pos = i2;
            }
            if (z2) {
                break;
            }
        } while (this.dSl != null);
        this.size -= (long) i;
        return z ? j : -j;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // b.e
    public long aFN() {
        int i;
        if (this.size == 0) {
            throw new IllegalStateException("size == 0");
        }
        boolean z = false;
        long j = 0;
        int i2 = 0;
        do {
            r rVar = this.dSl;
            byte[] bArr = rVar.data;
            int i3 = rVar.pos;
            int i4 = rVar.limit;
            while (i3 < i4) {
                byte b2 = bArr[i3];
                if (b2 >= 48 && b2 <= 57) {
                    i = b2 - 48;
                } else if (b2 >= 97 && b2 <= 102) {
                    i = (b2 - 97) + 10;
                } else {
                    if (b2 < 65 || b2 > 70) {
                        if (i2 != 0) {
                            z = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b2));
                    }
                    i = (b2 - 65) + 10;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new c().cn(j).oY(b2).aFO());
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.dSl = rVar.aGu();
                s.b(rVar);
            } else {
                rVar.pos = i3;
            }
            if (z) {
                break;
            }
        } while (this.dSl != null);
        this.size -= (long) i2;
        return j;
    }

    public f aEP() {
        return new f(aFQ());
    }

    @Override // b.e
    public f cf(long j) throws EOFException {
        return new f(cj(j));
    }

    public String aFO() {
        try {
            return a(this.size, x.UTF_8);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public String cg(long j) throws EOFException {
        return a(j, x.UTF_8);
    }

    @Override // b.e
    public String b(Charset charset) {
        try {
            return a(this.size, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public String a(long j, Charset charset) throws EOFException {
        x.b(this.size, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        r rVar = this.dSl;
        if (((long) rVar.pos) + j > rVar.limit) {
            return new String(cj(j), charset);
        }
        String str = new String(rVar.data, rVar.pos, (int) j, charset);
        rVar.pos = (int) (((long) rVar.pos) + j);
        this.size -= j;
        if (rVar.pos == rVar.limit) {
            this.dSl = rVar.aGu();
            s.b(rVar);
        }
        return str;
    }

    @Override // b.e
    public String aFP() throws EOFException {
        return ch(Long.MAX_VALUE);
    }

    @Override // b.e
    public String ch(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return ci(jA);
        }
        if (j2 < size() && ce(j2 - 1) == 13 && ce(j2) == 10) {
            return ci(j2);
        }
        c cVar = new c();
        a(cVar, 0L, Math.min(32L, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j) + " content=" + cVar.aEP().aFZ() + (char) 8230);
    }

    String ci(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (ce(j2) == 13) {
                String strCg = cg(j2);
                ck(2L);
                return strCg;
            }
        }
        String strCg2 = cg(j);
        ck(1L);
        return strCg2;
    }

    @Override // b.e
    public byte[] aFQ() {
        try {
            return cj(this.size);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // b.e
    public byte[] cj(long j) throws EOFException {
        x.b(this.size, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // b.e
    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    public int read(byte[] bArr, int i, int i2) {
        x.b(bArr.length, i, i2);
        r rVar = this.dSl;
        if (rVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, rVar.limit - rVar.pos);
        System.arraycopy(rVar.data, rVar.pos, bArr, i, iMin);
        rVar.pos += iMin;
        this.size -= (long) iMin;
        if (rVar.pos == rVar.limit) {
            this.dSl = rVar.aGu();
            s.b(rVar);
        }
        return iMin;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        r rVar = this.dSl;
        if (rVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), rVar.limit - rVar.pos);
        byteBuffer.put(rVar.data, rVar.pos, iMin);
        rVar.pos += iMin;
        this.size -= (long) iMin;
        if (rVar.pos == rVar.limit) {
            this.dSl = rVar.aGu();
            s.b(rVar);
        }
        return iMin;
    }

    public final void clear() {
        try {
            ck(this.size);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // b.e
    public void ck(long j) throws EOFException {
        while (j > 0) {
            r rVar = this.dSl;
            if (rVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, rVar.limit - this.dSl.pos);
            long j2 = iMin;
            this.size -= j2;
            j -= j2;
            this.dSl.pos += iMin;
            if (this.dSl.pos == this.dSl.limit) {
                r rVar2 = this.dSl;
                this.dSl = rVar2.aGu();
                s.b(rVar2);
            }
        }
    }

    @Override // b.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c e(f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        fVar.a(this);
        return this;
    }

    @Override // b.d
    /* JADX INFO: renamed from: oY, reason: merged with bridge method [inline-methods] */
    public c oZ(String str) {
        return x(str, 0, str.length());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public c x(String str, int i, int i2) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                r rVarOT = oT(1);
                byte[] bArr = rVarOT.data;
                int i3 = rVarOT.limit - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt;
                while (i4 < iMin) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) cCharAt2;
                    i4++;
                }
                int i5 = (i3 + i4) - rVarOT.limit;
                rVarOT.limit += i5;
                this.size += (long) i5;
                i = i4;
            } else if (cCharAt < 2048) {
                oY((cCharAt >> 6) | 192);
                oY((cCharAt & '?') | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                i++;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                oY((cCharAt >> '\f') | TbsListener.ErrorCode.EXCEED_INCR_UPDATE);
                oY(((cCharAt >> 6) & 63) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                oY((cCharAt & '?') | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                i++;
            } else {
                int i6 = i + 1;
                char cCharAt3 = i6 < i2 ? str.charAt(i6) : (char) 0;
                if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                    oY(63);
                    i = i6;
                } else {
                    int i7 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                    oY((i7 >> 18) | 240);
                    oY(((i7 >> 12) & 63) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                    oY(((i7 >> 6) & 63) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                    oY((i7 & 63) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                    i += 2;
                }
            }
        }
        return this;
    }

    public c oO(int i) {
        if (i < 128) {
            oY(i);
        } else if (i < 2048) {
            oY((i >> 6) | 192);
            oY((i & 63) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                oY(63);
            } else {
                oY((i >> 12) | TbsListener.ErrorCode.EXCEED_INCR_UPDATE);
                oY(((i >> 6) & 63) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                oY((i & 63) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            }
        } else if (i <= 1114111) {
            oY((i >> 18) | 240);
            oY(((i >> 12) & 63) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            oY(((i >> 6) & 63) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            oY((i & 63) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    public c a(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 <= str.length()) {
            if (charset == null) {
                throw new IllegalArgumentException("charset == null");
            }
            if (charset.equals(x.UTF_8)) {
                return x(str, i, i2);
            }
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            return h(bytes, 0, bytes.length);
        }
        throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
    }

    @Override // b.d
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public c E(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        return h(bArr, 0, bArr.length);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // b.d
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public c h(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        x.b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            r rVarOT = oT(1);
            int iMin = Math.min(i3 - i, 8192 - rVarOT.limit);
            System.arraycopy(bArr, i, rVarOT.data, rVarOT.limit, iMin);
            i += iMin;
            rVarOT.limit += iMin;
        }
        this.size += j;
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            r rVarOT = oT(1);
            int iMin = Math.min(i, 8192 - rVarOT.limit);
            byteBuffer.get(rVarOT.data, rVarOT.limit, iMin);
            i -= iMin;
            rVarOT.limit += iMin;
        }
        this.size += (long) iRemaining;
        return iRemaining;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // b.d
    public long b(v vVar) throws IOException {
        if (vVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jA = vVar.a(this, 8192L);
            if (jA == -1) {
                return j;
            }
            j += jA;
        }
    }

    @Override // b.d
    /* JADX INFO: renamed from: oP, reason: merged with bridge method [inline-methods] */
    public c oY(int i) {
        r rVarOT = oT(1);
        byte[] bArr = rVarOT.data;
        int i2 = rVarOT.limit;
        rVarOT.limit = i2 + 1;
        bArr[i2] = (byte) i;
        this.size++;
        return this;
    }

    @Override // b.d
    /* JADX INFO: renamed from: oQ, reason: merged with bridge method [inline-methods] */
    public c oX(int i) {
        r rVarOT = oT(2);
        byte[] bArr = rVarOT.data;
        int i2 = rVarOT.limit;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        rVarOT.limit = i3 + 1;
        this.size += 2;
        return this;
    }

    @Override // b.d
    /* JADX INFO: renamed from: oR, reason: merged with bridge method [inline-methods] */
    public c oW(int i) {
        r rVarOT = oT(4);
        byte[] bArr = rVarOT.data;
        int i2 = rVarOT.limit;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        rVarOT.limit = i5 + 1;
        this.size += 4;
        return this;
    }

    @Override // b.d
    /* JADX INFO: renamed from: oS, reason: merged with bridge method [inline-methods] */
    public c oV(int i) {
        return oW(x.pb(i));
    }

    @Override // b.d
    /* JADX INFO: renamed from: cl, reason: merged with bridge method [inline-methods] */
    public c co(long j) {
        if (j == 0) {
            return oY(48);
        }
        boolean z = false;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return oZ("-9223372036854775808");
            }
            z = true;
        }
        if (j < 100000000) {
            if (j < 10000) {
                if (j >= 100) {
                    i = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i = 2;
                }
            } else if (j < 1000000) {
                i = j < 100000 ? 5 : 6;
            } else {
                i = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                i = j < 1000000000 ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else {
                i = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i = j < 10000000000000000L ? 16 : 17;
        } else {
            i = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        r rVarOT = oT(i);
        byte[] bArr = rVarOT.data;
        int i2 = rVarOT.limit + i;
        while (j != 0) {
            i2--;
            bArr[i2] = dSk[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        rVarOT.limit += i;
        this.size += (long) i;
        return this;
    }

    @Override // b.d
    /* JADX INFO: renamed from: cm, reason: merged with bridge method [inline-methods] */
    public c cn(long j) {
        if (j == 0) {
            return oY(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        r rVarOT = oT(iNumberOfTrailingZeros);
        byte[] bArr = rVarOT.data;
        int i = rVarOT.limit;
        for (int i2 = (rVarOT.limit + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = dSk[(int) (15 & j)];
            j >>>= 4;
        }
        rVarOT.limit += iNumberOfTrailingZeros;
        this.size += (long) iNumberOfTrailingZeros;
        return this;
    }

    r oT(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        r rVar = this.dSl;
        if (rVar == null) {
            this.dSl = s.aGw();
            r rVar2 = this.dSl;
            rVar2.dSL = rVar2;
            rVar2.dSK = rVar2;
            return rVar2;
        }
        r rVar3 = rVar.dSL;
        return (rVar3.limit + i > 8192 || !rVar3.dSJ) ? rVar3.a(s.aGw()) : rVar3;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // b.u
    public void b(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (cVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        x.b(cVar.size, 0L, j);
        while (j > 0) {
            if (j < cVar.dSl.limit - cVar.dSl.pos) {
                r rVar = this.dSl;
                r rVar2 = rVar != null ? rVar.dSL : null;
                if (rVar2 != null && rVar2.dSJ) {
                    if ((((long) rVar2.limit) + j) - ((long) (rVar2.dSI ? 0 : rVar2.pos)) <= 8192) {
                        cVar.dSl.a(rVar2, (int) j);
                        cVar.size -= j;
                        this.size += j;
                        return;
                    }
                }
                cVar.dSl = cVar.dSl.oZ((int) j);
            }
            r rVar3 = cVar.dSl;
            long j2 = rVar3.limit - rVar3.pos;
            cVar.dSl = rVar3.aGu();
            r rVar4 = this.dSl;
            if (rVar4 == null) {
                this.dSl = rVar3;
                r rVar5 = this.dSl;
                rVar5.dSL = rVar5;
                rVar5.dSK = rVar5;
            } else {
                rVar4.dSL.a(rVar3).aGv();
            }
            cVar.size -= j2;
            this.size += j2;
            j -= j2;
        }
    }

    @Override // b.v
    public long a(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        long j2 = this.size;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        cVar.b(this, j);
        return j;
    }

    @Override // b.e
    public long l(byte b2) {
        return a(b2, 0L, Long.MAX_VALUE);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public long a(byte b2, long j, long j2) {
        r rVar;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.size), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.size;
        if (j2 <= j4) {
            j4 = j2;
        }
        if (j == j4 || (rVar = this.dSl) == null) {
            return -1L;
        }
        long j5 = this.size;
        if (j5 - j >= j) {
            while (true) {
                j5 = j3;
                j3 = ((long) (rVar.limit - rVar.pos)) + j5;
                if (j3 >= j) {
                    break;
                }
                rVar = rVar.dSK;
            }
        } else {
            while (j5 > j) {
                rVar = rVar.dSL;
                j5 -= (long) (rVar.limit - rVar.pos);
            }
        }
        while (j5 < j4) {
            byte[] bArr = rVar.data;
            int iMin = (int) Math.min(rVar.limit, (((long) rVar.pos) + j4) - j5);
            for (int i = (int) ((((long) rVar.pos) + j) - j5); i < iMin; i++) {
                if (bArr[i] == b2) {
                    return ((long) (i - rVar.pos)) + j5;
                }
            }
            j = ((long) (rVar.limit - rVar.pos)) + j5;
            rVar = rVar.dSK;
            j5 = j;
        }
        return -1L;
    }

    @Override // b.e
    public boolean a(long j, f fVar) {
        return a(j, fVar, 0, fVar.size());
    }

    public boolean a(long j, f fVar, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.size - j < i2 || fVar.size() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (ce(((long) i3) + j) != fVar.getByte(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // b.u
    public w aDS() {
        return w.dSP;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j = this.size;
        if (j != cVar.size) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        r rVar = this.dSl;
        r rVar2 = cVar.dSl;
        int i = rVar.pos;
        int i2 = rVar2.pos;
        while (j2 < this.size) {
            long jMin = Math.min(rVar.limit - i, rVar2.limit - i2);
            int i3 = i2;
            int i4 = i;
            int i5 = 0;
            while (i5 < jMin) {
                int i6 = i4 + 1;
                int i7 = i3 + 1;
                if (rVar.data[i4] != rVar2.data[i3]) {
                    return false;
                }
                i5++;
                i4 = i6;
                i3 = i7;
            }
            if (i4 == rVar.limit) {
                rVar = rVar.dSK;
                i = rVar.pos;
            } else {
                i = i4;
            }
            if (i3 == rVar2.limit) {
                rVar2 = rVar2.dSK;
                i2 = rVar2.pos;
            } else {
                i2 = i3;
            }
            j2 += jMin;
        }
        return true;
    }

    public int hashCode() {
        r rVar = this.dSl;
        if (rVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = rVar.limit;
            for (int i3 = rVar.pos; i3 < i2; i3++) {
                i = (i * 31) + rVar.data[i3];
            }
            rVar = rVar.dSK;
        } while (rVar != this.dSl);
        return i;
    }

    public String toString() {
        return aFS().toString();
    }

    /* JADX INFO: renamed from: aFR, reason: merged with bridge method [inline-methods] */
    public c clone() {
        c cVar = new c();
        if (this.size == 0) {
            return cVar;
        }
        cVar.dSl = this.dSl.aGt();
        r rVar = cVar.dSl;
        rVar.dSL = rVar;
        rVar.dSK = rVar;
        r rVar2 = this.dSl;
        while (true) {
            rVar2 = rVar2.dSK;
            if (rVar2 != this.dSl) {
                cVar.dSl.dSL.a(rVar2.aGt());
            } else {
                cVar.size = this.size;
                return cVar;
            }
        }
    }

    public final f aFS() {
        long j = this.size;
        if (j > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.size);
        }
        return oU((int) j);
    }

    public final f oU(int i) {
        if (i == 0) {
            return f.dSn;
        }
        return new t(this, i);
    }
}
