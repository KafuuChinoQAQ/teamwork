package com.tencent.a.a.b.a;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a {
    private short[] bmO;

    public i(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("initSize < 0");
        }
        this.bmO = new short[i];
    }

    public short[] GP() {
        int iGN = GN();
        short[] sArr = this.bmO;
        if (iGN == sArr.length) {
            return sArr;
        }
        short[] sArr2 = new short[iGN];
        System.arraycopy(sArr, 0, sArr2, 0, iGN);
        return sArr2;
    }

    public void f(short s) {
        iz(1);
        this.bmO[GN()] = s;
        ij(1);
    }

    public void c(short s, short s2) {
        f(s);
        f(s2);
    }

    public void a(short s, short s2, short s3) {
        f(s);
        f(s2);
        f(s3);
    }

    public void a(short s, short s2, short s3, short s4, short s5) {
        f(s);
        f(s2);
        f(s3);
        f(s4);
        f(s5);
    }

    public void writeInt(int i) {
        f((short) i);
        f((short) (i >> 16));
    }

    public void writeLong(long j) {
        f((short) j);
        f((short) (j >> 16));
        f((short) (j >> 32));
        f((short) (j >> 48));
    }

    public void write(byte[] bArr) {
        boolean z = true;
        int i = 0;
        for (byte b2 : bArr) {
            if (z) {
                i = b2 & 255;
                z = false;
            } else {
                int i2 = (b2 << 8) | i;
                f((short) i2);
                i = i2;
                z = true;
            }
        }
        if (z) {
            return;
        }
        f((short) i);
    }

    public void a(short[] sArr) {
        for (short s : sArr) {
            f(s);
        }
    }

    public void l(int[] iArr) {
        for (int i : iArr) {
            writeInt(i);
        }
    }

    public void b(long[] jArr) {
        for (long j : jArr) {
            writeLong(j);
        }
    }

    private void iz(int i) {
        int iGN = GN();
        short[] sArr = this.bmO;
        if (sArr.length - iGN < i) {
            short[] sArr2 = new short[sArr.length + (sArr.length >> 1)];
            System.arraycopy(sArr, 0, sArr2, 0, iGN);
            this.bmO = sArr2;
        }
    }
}
