package okhttp3.internal.e;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    static final b.f dPt = b.f.pa("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    private static final String[] dPu = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    static final String[] dPv = new String[64];
    static final String[] dPw = new String[256];

    static {
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = dPw;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = okhttp3.internal.e.format("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = dPv;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i3 : iArr) {
            dPv[i3 | 8] = dPv[i3] + "|PADDED";
        }
        String[] strArr3 = dPv;
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        for (int i4 : new int[]{4, 32, 36}) {
            for (int i5 : iArr) {
                int i6 = i5 | i4;
                dPv[i6] = dPv[i5] + '|' + dPv[i4];
                dPv[i6 | 8] = dPv[i5] + '|' + dPv[i4] + "|PADDED";
            }
        }
        while (true) {
            String[] strArr4 = dPv;
            if (i >= strArr4.length) {
                return;
            }
            if (strArr4[i] == null) {
                strArr4[i] = dPw[i];
            }
            i++;
        }
    }

    private e() {
    }

    static IllegalArgumentException k(String str, Object... objArr) {
        throw new IllegalArgumentException(okhttp3.internal.e.format(str, objArr));
    }

    static IOException l(String str, Object... objArr) throws IOException {
        throw new IOException(okhttp3.internal.e.format(str, objArr));
    }

    static String a(boolean z, int i, int i2, byte b2, byte b3) {
        String[] strArr = dPu;
        String str = b2 < strArr.length ? strArr[b2] : okhttp3.internal.e.format("0x%02x", Byte.valueOf(b2));
        String strC = c(b2, b3);
        Object[] objArr = new Object[5];
        objArr[0] = z ? "<<" : ">>";
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(i2);
        objArr[3] = str;
        objArr[4] = strC;
        return okhttp3.internal.e.format("%s 0x%08x %5d %-13s %s", objArr);
    }

    static String c(byte b2, byte b3) {
        if (b3 == 0) {
            return "";
        }
        switch (b2) {
            case 2:
            case 3:
            case 7:
            case 8:
                return dPw[b3];
            case 4:
            case 6:
                return b3 == 1 ? "ACK" : dPw[b3];
            case 5:
            default:
                String[] strArr = dPv;
                String str = b3 < strArr.length ? strArr[b3] : dPw[b3];
                if (b2 != 5 || (b3 & 4) == 0) {
                    return (b2 != 0 || (b3 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                }
                return str.replace("HEADERS", "PUSH_PROMISE");
        }
    }
}
