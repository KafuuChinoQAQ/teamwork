package com.cm.base.infoc.e;

/* JADX INFO: loaded from: classes.dex */
final class d {
    static final boolean[] aLq = new boolean[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f2523b = new int[0];
    static final long[] aDS = new long[0];
    static final Object[] aLn = new Object[0];

    static int e(int[] iArr, int i, int i2) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return i4 ^ (-1);
    }
}
