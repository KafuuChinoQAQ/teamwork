package com.tencent.a.a.a.b;

import com.tencent.smtt.export.external.interfaces.ISelectionInterface;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static int b(byte b2, byte b3) {
        if (b2 == b3) {
            return 0;
        }
        return (b2 & 255) < (b3 & 255) ? -1 : 1;
    }

    public static int b(short s, short s2) {
        if (s == s2) {
            return 0;
        }
        return (s & ISelectionInterface.HELD_NOTHING) < (s2 & ISelectionInterface.HELD_NOTHING) ? -1 : 1;
    }

    public static int bm(int i, int i2) {
        if (i == i2) {
            return 0;
        }
        return (((long) i) & 4294967295L) < (((long) i2) & 4294967295L) ? -1 : 1;
    }

    public static int bn(int i, int i2) {
        if (i == i2) {
            return 0;
        }
        return i < i2 ? -1 : 1;
    }

    public static int d(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        if (length < length2) {
            return -1;
        }
        if (length > length2) {
            return 1;
        }
        for (int i = 0; i < length; i++) {
            int iB = b(bArr[i], bArr2[i]);
            if (iB != 0) {
                return iB;
            }
        }
        return 0;
    }

    public static int a(short[] sArr, short[] sArr2) {
        int length = sArr.length;
        int length2 = sArr2.length;
        if (length < length2) {
            return -1;
        }
        if (length > length2) {
            return 1;
        }
        for (int i = 0; i < length; i++) {
            int iB = b(sArr[i], sArr2[i]);
            if (iB != 0) {
                return iB;
            }
        }
        return 0;
    }

    public static int a(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int length2 = iArr2.length;
        if (length < length2) {
            return -1;
        }
        if (length > length2) {
            return 1;
        }
        for (int i = 0; i < length; i++) {
            int iBm = bm(iArr[i], iArr2[i]);
            if (iBm != 0) {
                return iBm;
            }
        }
        return 0;
    }

    public static int b(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int length2 = iArr2.length;
        if (length < length2) {
            return -1;
        }
        if (length > length2) {
            return 1;
        }
        for (int i = 0; i < length; i++) {
            int iBn = bn(iArr[i], iArr2[i]);
            if (iBn != 0) {
                return iBn;
            }
        }
        return 0;
    }

    public static <T extends Comparable<T>> int a(T[] tArr, T[] tArr2) {
        int length = tArr.length;
        int length2 = tArr2.length;
        if (length < length2) {
            return -1;
        }
        if (length > length2) {
            return 1;
        }
        for (int i = 0; i < length; i++) {
            int iCompareTo = tArr[i].compareTo(tArr2[i]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return 0;
    }
}
