package com.tencent.a.a.a;

import com.tencent.smtt.sdk.TbsListener;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int a(com.tencent.a.a.a.b.a aVar) {
        int i;
        int i2 = 0;
        int i3 = 0;
        int i4 = -1;
        do {
            int i5 = aVar.readByte() & 255;
            i2 |= (i5 & 127) << (i3 * 7);
            i4 <<= 7;
            i3++;
            i = i5 & TbsListener.ErrorCode.DOWNLOAD_INTERRUPT;
            if (i != 128) {
                break;
            }
        } while (i3 < 5);
        if (i != 128) {
            return ((i4 >> 1) & i2) != 0 ? i2 | i4 : i2;
        }
        throw new j("invalid LEB128 sequence");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int b(com.tencent.a.a.a.b.a aVar) {
        int i;
        int i2 = 0;
        int i3 = 0;
        do {
            int i4 = aVar.readByte() & 255;
            i2 |= (i4 & 127) << (i3 * 7);
            i3++;
            i = i4 & TbsListener.ErrorCode.DOWNLOAD_INTERRUPT;
            if (i != 128) {
                break;
            }
        } while (i3 < 5);
        if (i != 128) {
            return i2;
        }
        throw new j("invalid LEB128 sequence");
    }

    public static int c(com.tencent.a.a.a.b.a aVar) {
        return b(aVar) - 1;
    }

    public static int a(com.tencent.a.a.a.b.b bVar, int i) {
        int i2 = 0;
        int i3 = i;
        for (int i4 = i >>> 7; i4 != 0; i4 >>>= 7) {
            bVar.writeByte((byte) ((i3 & 127) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT));
            i2++;
            i3 = i4;
        }
        bVar.writeByte((byte) (i3 & 127));
        return i2 + 1;
    }

    public static int b(com.tencent.a.a.a.b.b bVar, int i) {
        return a(bVar, i + 1);
    }

    public static int c(com.tencent.a.a.a.b.b bVar, int i) {
        int i2 = i >> 7;
        int i3 = (Integer.MIN_VALUE & i) == 0 ? 0 : -1;
        int i4 = i;
        int i5 = i2;
        boolean z = true;
        int i6 = 0;
        while (z) {
            z = (i5 == i3 && (i5 & 1) == ((i4 >> 6) & 1)) ? false : true;
            bVar.writeByte((byte) ((i4 & 127) | (z ? TbsListener.ErrorCode.DOWNLOAD_INTERRUPT : 0)));
            i6++;
            i4 = i5;
            i5 >>= 7;
        }
        return i6;
    }
}
