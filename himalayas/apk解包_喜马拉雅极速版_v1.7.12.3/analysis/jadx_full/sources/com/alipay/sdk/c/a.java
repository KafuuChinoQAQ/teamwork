package com.alipay.sdk.c;

import com.tencent.smtt.sdk.TbsListener;
import com.umeng.commonsdk.proguard.ap;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final byte[] i = new byte[TbsListener.ErrorCode.DOWNLOAD_INTERRUPT];
    private static final char[] aBI = new char[64];

    private static boolean a(char c) {
        return c == ' ' || c == '\r' || c == '\n' || c == '\t';
    }

    private static boolean b(char c) {
        return c == '=';
    }

    static {
        int i2;
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < 128; i5++) {
            i[i5] = -1;
        }
        for (int i6 = 90; i6 >= 65; i6--) {
            i[i6] = (byte) (i6 - 65);
        }
        int i7 = TbsListener.ErrorCode.DOWNLOAD_HAS_COPY_TBS_ERROR;
        while (true) {
            i2 = 26;
            if (i7 < 97) {
                break;
            }
            i[i7] = (byte) ((i7 - 97) + 26);
            i7--;
        }
        int i8 = 57;
        while (true) {
            i3 = 52;
            if (i8 < 48) {
                break;
            }
            i[i8] = (byte) ((i8 - 48) + 52);
            i8--;
        }
        byte[] bArr = i;
        bArr[43] = 62;
        bArr[47] = 63;
        for (int i9 = 0; i9 <= 25; i9++) {
            aBI[i9] = (char) (i9 + 65);
        }
        int i10 = 0;
        while (i2 <= 51) {
            aBI[i2] = (char) (i10 + 97);
            i2++;
            i10++;
        }
        while (i3 <= 61) {
            aBI[i3] = (char) (i4 + 48);
            i3++;
            i4++;
        }
        char[] cArr = aBI;
        cArr[62] = '+';
        cArr[63] = '/';
    }

    private static boolean c(char c) {
        return c < 128 && i[c] != -1;
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length * 8;
        if (length == 0) {
            return "";
        }
        int i2 = length % 24;
        int i3 = length / 24;
        char[] cArr = new char[(i2 != 0 ? i3 + 1 : i3) * 4];
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < i3) {
            int i7 = i5 + 1;
            byte b2 = bArr[i5];
            int i8 = i7 + 1;
            byte b3 = bArr[i7];
            int i9 = i8 + 1;
            byte b4 = bArr[i8];
            byte b5 = (byte) (b3 & ap.m);
            byte b6 = (byte) (b2 & 3);
            byte b7 = (byte) ((b2 & (-128)) == 0 ? b2 >> 2 : (b2 >> 2) ^ 192);
            byte b8 = (byte) ((b3 & (-128)) == 0 ? b3 >> 4 : (b3 >> 4) ^ 240);
            int i10 = (b4 & (-128)) == 0 ? b4 >> 6 : (b4 >> 6) ^ 252;
            int i11 = i6 + 1;
            char[] cArr2 = aBI;
            cArr[i6] = cArr2[b7];
            int i12 = i11 + 1;
            cArr[i11] = cArr2[(b6 << 4) | b8];
            int i13 = i12 + 1;
            cArr[i12] = cArr2[(b5 << 2) | ((byte) i10)];
            cArr[i13] = cArr2[b4 & 63];
            i4++;
            i6 = i13 + 1;
            i5 = i9;
        }
        if (i2 == 8) {
            byte b9 = bArr[i5];
            byte b10 = (byte) (b9 & 3);
            int i14 = (b9 & (-128)) == 0 ? b9 >> 2 : (b9 >> 2) ^ 192;
            int i15 = i6 + 1;
            char[] cArr3 = aBI;
            cArr[i6] = cArr3[(byte) i14];
            int i16 = i15 + 1;
            cArr[i15] = cArr3[b10 << 4];
            cArr[i16] = '=';
            cArr[i16 + 1] = '=';
        } else if (i2 == 16) {
            byte b11 = bArr[i5];
            byte b12 = bArr[i5 + 1];
            byte b13 = (byte) (b12 & ap.m);
            byte b14 = (byte) (b11 & 3);
            byte b15 = (byte) ((b11 & (-128)) == 0 ? b11 >> 2 : (b11 >> 2) ^ 192);
            int i17 = (b12 & (-128)) == 0 ? b12 >> 4 : (b12 >> 4) ^ 240;
            int i18 = i6 + 1;
            char[] cArr4 = aBI;
            cArr[i6] = cArr4[b15];
            int i19 = i18 + 1;
            cArr[i18] = cArr4[((byte) i17) | (b14 << 4)];
            cArr[i19] = cArr4[b13 << 2];
            cArr[i19 + 1] = '=';
        }
        return new String(cArr);
    }

    public static byte[] a(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int iA = a(charArray);
        if (iA % 4 != 0) {
            return null;
        }
        int i2 = iA / 4;
        if (i2 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i2 * 3];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < i2 - 1) {
            int i6 = i4 + 1;
            char c = charArray[i4];
            if (c(c)) {
                int i7 = i6 + 1;
                char c2 = charArray[i6];
                if (c(c2)) {
                    int i8 = i7 + 1;
                    char c3 = charArray[i7];
                    if (c(c3)) {
                        int i9 = i8 + 1;
                        char c4 = charArray[i8];
                        if (c(c4)) {
                            byte[] bArr2 = i;
                            byte b2 = bArr2[c];
                            byte b3 = bArr2[c2];
                            byte b4 = bArr2[c3];
                            byte b5 = bArr2[c4];
                            int i10 = i5 + 1;
                            bArr[i5] = (byte) ((b2 << 2) | (b3 >> 4));
                            int i11 = i10 + 1;
                            bArr[i10] = (byte) (((b3 & ap.m) << 4) | ((b4 >> 2) & 15));
                            i5 = i11 + 1;
                            bArr[i11] = (byte) ((b4 << 6) | b5);
                            i3++;
                            i4 = i9;
                        }
                    }
                }
            }
            return null;
        }
        int i12 = i4 + 1;
        char c5 = charArray[i4];
        if (c(c5)) {
            int i13 = i12 + 1;
            char c6 = charArray[i12];
            if (c(c6)) {
                byte[] bArr3 = i;
                byte b6 = bArr3[c5];
                byte b7 = bArr3[c6];
                int i14 = i13 + 1;
                char c7 = charArray[i13];
                char c8 = charArray[i14];
                if (!c(c7) || !c(c8)) {
                    if (b(c7) && b(c8)) {
                        if ((b7 & ap.m) != 0) {
                            return null;
                        }
                        int i15 = i3 * 3;
                        byte[] bArr4 = new byte[i15 + 1];
                        System.arraycopy(bArr, 0, bArr4, 0, i15);
                        bArr4[i5] = (byte) ((b6 << 2) | (b7 >> 4));
                        return bArr4;
                    }
                    if (b(c7) || !b(c8)) {
                        return null;
                    }
                    byte b8 = i[c7];
                    if ((b8 & 3) != 0) {
                        return null;
                    }
                    int i16 = i3 * 3;
                    byte[] bArr5 = new byte[i16 + 2];
                    System.arraycopy(bArr, 0, bArr5, 0, i16);
                    bArr5[i5] = (byte) ((b6 << 2) | (b7 >> 4));
                    bArr5[i5 + 1] = (byte) (((b8 >> 2) & 15) | ((b7 & ap.m) << 4));
                    return bArr5;
                }
                byte[] bArr6 = i;
                byte b9 = bArr6[c7];
                byte b10 = bArr6[c8];
                int i17 = i5 + 1;
                bArr[i5] = (byte) ((b6 << 2) | (b7 >> 4));
                bArr[i17] = (byte) (((b7 & ap.m) << 4) | ((b9 >> 2) & 15));
                bArr[i17 + 1] = (byte) (b10 | (b9 << 6));
                return bArr;
            }
        }
        return null;
    }

    private static int a(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (!a(cArr[i3])) {
                cArr[i2] = cArr[i3];
                i2++;
            }
        }
        return i2;
    }
}
