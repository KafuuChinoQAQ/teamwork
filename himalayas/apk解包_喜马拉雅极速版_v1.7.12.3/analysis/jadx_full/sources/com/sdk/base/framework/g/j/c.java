package com.sdk.base.framework.g.j;

import com.sdk.base.framework.d.f;
import com.umeng.commonsdk.proguard.ap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f3067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f3068b;

    static {
        c.class.getName();
        Boolean.valueOf(f.f3030b);
        f3067a = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        f3068b = new byte[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 63, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, 0, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, ap.k, ap.l, ap.m, ap.n, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};
    }

    private c() {
    }

    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(((bArr.length - 1) / 3) << 6);
        int i = 0;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = i2 % 3;
            int i4 = 16 - (i3 << 3);
            i |= (bArr[i2] << i4) & (255 << i4);
            if (i3 == 2 || i2 == bArr.length - 1) {
                stringBuffer.append(f3067a[(16515072 & i) >>> 18]);
                stringBuffer.append(f3067a[(258048 & i) >>> 12]);
                stringBuffer.append(f3067a[(i & 4032) >>> 6]);
                stringBuffer.append(f3067a[i & 63]);
                i = 0;
            }
        }
        if (bArr.length % 3 > 0) {
            stringBuffer.setCharAt(stringBuffer.length() - 1, '=');
        }
        if (bArr.length % 3 == 1) {
            stringBuffer.setCharAt(stringBuffer.length() - 2, '=');
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static byte[] a(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length % 4 != 0) {
            throw new IllegalArgumentException("Base64 string length must be 4*n");
        }
        if (str.length() == 0) {
            return new byte[0];
        }
        int i = str.charAt(length + (-1)) == '=' ? 1 : 0;
        if (str.charAt(length - 2) == '=') {
            i++;
        }
        int i2 = ((length / 4) * 3) - i;
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < length; i3 += 4) {
            int i4 = (i3 / 4) * 3;
            char cCharAt = str.charAt(i3);
            char cCharAt2 = str.charAt(i3 + 1);
            char cCharAt3 = str.charAt(i3 + 2);
            char cCharAt4 = str.charAt(i3 + 3);
            byte[] bArr2 = f3068b;
            int i5 = (bArr2[cCharAt] << 18) | (bArr2[cCharAt2] << 12) | (bArr2[cCharAt3] << 6) | bArr2[cCharAt4];
            bArr[i4] = (byte) ((i5 >> 16) & 255);
            if (i3 < length - 4) {
                bArr[i4 + 1] = (byte) ((i5 >> 8) & 255);
                bArr[i4 + 2] = (byte) i5;
            } else {
                int i6 = i4 + 1;
                if (i6 < i2) {
                    bArr[i6] = (byte) ((i5 >> 8) & 255);
                }
                int i7 = i4 + 2;
                if (i7 < i2) {
                    bArr[i7] = (byte) i5;
                }
            }
        }
        return bArr;
    }
}
