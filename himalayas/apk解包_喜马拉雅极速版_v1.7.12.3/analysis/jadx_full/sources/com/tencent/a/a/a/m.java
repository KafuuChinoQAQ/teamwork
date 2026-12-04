package com.tencent.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static void a(com.tencent.a.a.a.b.b bVar, int i, long j) {
        int iNumberOfLeadingZeros = ((65 - Long.numberOfLeadingZeros((j >> 63) ^ j)) + 7) >> 3;
        bVar.writeByte(i | ((iNumberOfLeadingZeros - 1) << 5));
        while (iNumberOfLeadingZeros > 0) {
            bVar.writeByte((byte) j);
            j >>= 8;
            iNumberOfLeadingZeros--;
        }
    }

    public static void b(com.tencent.a.a.a.b.b bVar, int i, long j) {
        int iNumberOfLeadingZeros = 64 - Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros == 0) {
            iNumberOfLeadingZeros = 1;
        }
        int i2 = (iNumberOfLeadingZeros + 7) >> 3;
        bVar.writeByte(i | ((i2 - 1) << 5));
        while (i2 > 0) {
            bVar.writeByte((byte) j);
            j >>= 8;
            i2--;
        }
    }

    public static void c(com.tencent.a.a.a.b.b bVar, int i, long j) {
        int iNumberOfTrailingZeros = 64 - Long.numberOfTrailingZeros(j);
        if (iNumberOfTrailingZeros == 0) {
            iNumberOfTrailingZeros = 1;
        }
        int i2 = (iNumberOfTrailingZeros + 7) >> 3;
        long j2 = j >> (64 - (i2 * 8));
        bVar.writeByte(i | ((i2 - 1) << 5));
        while (i2 > 0) {
            bVar.writeByte((byte) j2);
            j2 >>= 8;
            i2--;
        }
    }

    public static int a(com.tencent.a.a.a.b.a aVar, int i) {
        int i2 = 0;
        for (int i3 = i; i3 >= 0; i3--) {
            i2 = (i2 >>> 8) | ((aVar.readByte() & 255) << 24);
        }
        return i2 >> ((3 - i) * 8);
    }

    public static int a(com.tencent.a.a.a.b.a aVar, int i, boolean z) {
        int i2 = 0;
        if (z) {
            while (i >= 0) {
                i2 = ((aVar.readByte() & 255) << 24) | (i2 >>> 8);
                i--;
            }
            return i2;
        }
        for (int i3 = i; i3 >= 0; i3--) {
            i2 = (i2 >>> 8) | ((aVar.readByte() & 255) << 24);
        }
        return i2 >>> ((3 - i) * 8);
    }

    public static long b(com.tencent.a.a.a.b.a aVar, int i) {
        long j = 0;
        for (int i2 = i; i2 >= 0; i2--) {
            j = (j >>> 8) | ((((long) aVar.readByte()) & 255) << 56);
        }
        return j >> ((7 - i) * 8);
    }

    public static long b(com.tencent.a.a.a.b.a aVar, int i, boolean z) {
        long j = 0;
        if (z) {
            while (i >= 0) {
                j = (j >>> 8) | ((((long) aVar.readByte()) & 255) << 56);
                i--;
            }
            return j;
        }
        for (int i2 = i; i2 >= 0; i2--) {
            j = (j >>> 8) | ((((long) aVar.readByte()) & 255) << 56);
        }
        return j >>> ((7 - i) * 8);
    }
}
