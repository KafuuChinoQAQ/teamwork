package com.tencent.a.a.a;

import com.tencent.smtt.sdk.TbsListener;
import java.io.UTFDataFormatException;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String a(com.tencent.a.a.a.b.a aVar, char[] cArr) throws UTFDataFormatException {
        int i = 0;
        while (true) {
            char c = (char) (aVar.readByte() & 255);
            if (c == 0) {
                return new String(cArr, 0, i);
            }
            cArr[i] = c;
            if (c < 128) {
                i++;
            } else if ((c & 224) == 192) {
                int i2 = aVar.readByte() & 255;
                if ((i2 & 192) != 128) {
                    throw new UTFDataFormatException("bad second byte");
                }
                cArr[i] = (char) (((c & 31) << 6) | (i2 & 63));
                i++;
            } else if ((c & 240) == 224) {
                int i3 = aVar.readByte() & 255;
                int i4 = aVar.readByte() & 255;
                if ((i3 & 192) != 128 || (i4 & 192) != 128) {
                    throw new UTFDataFormatException("bad second or third byte");
                }
                cArr[i] = (char) (((c & 15) << 12) | ((i3 & 63) << 6) | (i4 & 63));
                i++;
            } else {
                throw new UTFDataFormatException("bad byte");
            }
        }
    }

    public static long e(String str, boolean z) throws UTFDataFormatException {
        int length = str.length();
        long j = 0;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            j = (cCharAt == 0 || cCharAt > 127) ? cCharAt <= 2047 ? j + 2 : j + 3 : j + 1;
            if (z && j > 65535) {
                throw new UTFDataFormatException("String more than 65535 UTF bytes long");
            }
        }
        return j;
    }

    public static void c(byte[] bArr, int i, String str) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != 0 && cCharAt <= 127) {
                bArr[i] = (byte) cCharAt;
                i++;
            } else if (cCharAt <= 2047) {
                int i3 = i + 1;
                bArr[i] = (byte) (((cCharAt >> 6) & 31) | 192);
                i = i3 + 1;
                bArr[i3] = (byte) ((cCharAt & '?') | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            } else {
                int i4 = i + 1;
                bArr[i] = (byte) (((cCharAt >> '\f') & 15) | TbsListener.ErrorCode.EXCEED_INCR_UPDATE);
                int i5 = i4 + 1;
                bArr[i4] = (byte) (((cCharAt >> 6) & 63) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                bArr[i5] = (byte) ((cCharAt & '?') | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                i = i5 + 1;
            }
        }
    }

    public static byte[] ez(String str) throws UTFDataFormatException {
        byte[] bArr = new byte[(int) e(str, true)];
        c(bArr, 0, str);
        return bArr;
    }
}
